<#import "template.ftl" as layout>
<@layout.registrationLayout displayInfo=false; section>

    <#if section = "header">
        Forgot password?
    <#elseif section = "form">

        <form action="${url.loginAction}" method="post">

            <input
                    type="text"
                    name="username"
                    placeholder="Email or username"
                    value="${(auth.attemptedUsername!'')}" />

            <#if messagesPerField.existsError('username')>
                <div class="error">
                    ${kcSanitize(messagesPerField.get('username'))?no_esc}
                </div>
            </#if>

            <input
                    type="submit"
                    value="Reset password"
                    class="btn-primary"/>

        </form>

        <div style="margin-top:20px; text-align:center; opacity:0.7;">
            Enter your email and we’ll send you instructions to reset your password.
        </div>

        <div class="auth-link">
            <a href="${url.loginUrl}">← Back to login</a>
        </div>

    </#if>

</@layout.registrationLayout>