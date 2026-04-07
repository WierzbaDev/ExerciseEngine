package com.wierzbadev.exerciseengine.billing.infrastructure.subscriptionprovider;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.security.Signature;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.List;
import java.util.Map;

@Component
public class AppleJwsVerifier {

    private final ObjectMapper mapper = new ObjectMapper();

    public AppleJwsPayload verifyAndDecode(String jws) throws Exception {

        String[] parts = jws.split("\\.");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid JWS format");
        }

        String headerJson = decode(parts[0]);
        String payloadJson = decode(parts[1]);
        byte[] rawSignature = Base64.getUrlDecoder().decode(parts[2]);

        Map<String, Object> header = mapper.readValue(headerJson, Map.class);

        List<String> x5c = (List<String>) header.get("x5c");
        if (x5c == null || x5c.isEmpty()) {
            throw new SecurityException("Missing x5c certificate");
        }

        X509Certificate cert = parseCertificate(x5c.get(0));

        // VERIFY SIGNATURE (FIXED)
        Signature sig = Signature.getInstance("SHA256withECDSA");
        sig.initVerify(cert.getPublicKey());

        String signedData = parts[0] + "." + parts[1];
        sig.update(signedData.getBytes(StandardCharsets.UTF_8));

        byte[] derSignature = convertToDer(rawSignature);

        if (!sig.verify(derSignature)) {
            throw new SecurityException("Invalid signature");
        }

        return mapper.readValue(payloadJson, AppleJwsPayload.class);
    }

    private String decode(String part) {
        return new String(Base64.getUrlDecoder().decode(part), StandardCharsets.UTF_8);
    }

    private X509Certificate parseCertificate(String base64Cert) throws Exception {
        byte[] certBytes = Base64.getDecoder().decode(base64Cert);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        return (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(certBytes));
    }

    private byte[] convertToDer(byte[] rawSignature) {

        int len = rawSignature.length / 2;

        byte[] r = new byte[len];
        byte[] s = new byte[len];

        System.arraycopy(rawSignature, 0, r, 0, len);
        System.arraycopy(rawSignature, len, s, 0, len);

        return derEncode(r, s);
    }

    private byte[] derEncode(byte[] r, byte[] s) {

        r = stripLeadingZeros(r);
        s = stripLeadingZeros(s);

        if ((r[0] & 0x80) != 0) {
            r = prependZero(r);
        }

        if ((s[0] & 0x80) != 0) {
            s = prependZero(s);
        }

        int totalLength = 2 + r.length + 2 + s.length;

        byte[] der = new byte[2 + totalLength];

        int i = 0;
        der[i++] = 0x30;
        der[i++] = (byte) totalLength;

        der[i++] = 0x02;
        der[i++] = (byte) r.length;
        System.arraycopy(r, 0, der, i, r.length);
        i += r.length;

        der[i++] = 0x02;
        der[i++] = (byte) s.length;
        System.arraycopy(s, 0, der, i, s.length);

        return der;
    }

    private byte[] stripLeadingZeros(byte[] val) {
        int i = 0;
        while (i < val.length - 1 && val[i] == 0) i++;
        byte[] result = new byte[val.length - i];
        System.arraycopy(val, i, result, 0, result.length);
        return result;
    }

    private byte[] prependZero(byte[] val) {
        byte[] result = new byte[val.length + 1];
        System.arraycopy(val, 0, result, 1, val.length);
        return result;
    }
}