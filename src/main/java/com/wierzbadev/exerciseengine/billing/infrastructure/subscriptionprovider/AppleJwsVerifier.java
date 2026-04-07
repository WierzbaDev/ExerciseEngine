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
        byte[] signature = Base64.getUrlDecoder().decode(parts[2]);

        Map<String, Object> header = mapper.readValue(headerJson, Map.class);

        List<String> x5c = (List<String>) header.get("x5c");
        if (x5c == null || x5c.isEmpty()) {
            throw new SecurityException("Missing x5c certificate");
        }

        X509Certificate cert = parseCertificate(x5c.get(0));

        // verify signature
        Signature sig = Signature.getInstance("SHA256withECDSA");
        sig.initVerify(cert.getPublicKey());

        String signedData = parts[0] + "." + parts[1];
        sig.update(signedData.getBytes(StandardCharsets.UTF_8));

        if (!sig.verify(signature)) {
            throw new SecurityException("Invalid signature");
        }

        //AppleCertValidator.validate(cert);

        return mapper.readValue(payloadJson, AppleJwsPayload.class);
    }

    private String decode(String part) {
        return new String(Base64.getUrlDecoder().decode(part));
    }

    private X509Certificate parseCertificate(String base64Cert) throws Exception {
        byte[] certBytes = Base64.getDecoder().decode(base64Cert);
        CertificateFactory cf = CertificateFactory.getInstance("X.509");
        return (X509Certificate) cf.generateCertificate(new ByteArrayInputStream(certBytes));
    }
}