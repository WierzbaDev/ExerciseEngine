<#import "template.ftl" as layout>
<@layout.emailLayout>

    <div style="font-family:-apple-system,BlinkMacSystemFont,sans-serif;
background:#0b1220;
padding:40px;
color:white;
border-radius:16px;">

        <h2 style="color:#22d3ee;">Welcome back 👋</h2>

        <p>Verify your account to continue.</p>

        <div style="text-align:center; margin:30px 0;">
            <a href="${link}"
               style="background:linear-gradient(90deg,#22d3ee,#06b6d4);
           color:black;
           padding:14px 24px;
           border-radius:999px;
           text-decoration:none;
           font-weight:600;">
                Verify account
            </a>
        </div>

    </div>

</@layout.emailLayout>