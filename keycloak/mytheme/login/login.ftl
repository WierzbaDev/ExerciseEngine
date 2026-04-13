<#import "template.ftl" as layout>
<@layout.registrationLayout displayInfo=false; section>

    <#if section = "header">
        Welcome back 👋
    <#elseif section = "form">

        <form action="${url.loginAction}" method="post">

<#--            <#if message?has_content>-->
<#--                <div class="custom-alert ${message.type}">-->
<#--                    ${kcSanitize(message.summary)?no_esc}-->
<#--                </div>-->
<#--            </#if>-->

            <input
                    type="text"
                    name="username"
                    placeholder="Username"
                    autofocus />

            <input
                    type="password"
                    name="password"
                    placeholder="Password" />


            <input
                    type="submit"
                    value="Sign in"
                    class="btn-primary"/>

        </form>

        <#if social.providers??>
            <div class="social-section">
                <div class="divider">or</div>

                <#list social.providers as p>
                    <a href="${p.loginUrl}" class="social-btn ${p.alias}">

                        <#if p.alias == "google">
                            <img src="${url.resourcesPath}/img/google.svg" alt="Continue with Google" />
                        <#elseif p.alias == "apple">
                            <img src="${url.resourcesPath}/img/apple.svg" alt="Sign in with Apple" />
                        </#if>

                    </a>
                </#list>
            </div>
        </#if>

        <div style="text-align:right; margin-top:8px;">
            <a href="${url.loginResetCredentialsUrl}" class="forgot-link">
                Forgot password?
            </a>
        </div>

        <div class="auth-link">
            No account?
            <a href="${url.registrationUrl}">Create one</a>
        </div>

    </#if>

</@layout.registrationLayout>