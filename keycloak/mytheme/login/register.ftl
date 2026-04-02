<#import "template.ftl" as layout>
<@layout.registrationLayout displayInfo=false; section>

    <#if section = "header">
        Create account 🚀
    <#elseif section = "form">

        <form action="${url.registrationAction}" method="post" class="form-grid">

            <!-- FIRST NAME -->
            <input
                    name="firstName"
                    placeholder="First name"
                    type="text"
                    value="${(register.formData.firstName!'')}" />
            <#if messagesPerField.existsError('firstName')>
                <div class="error">${kcSanitize(messagesPerField.get('firstName'))?no_esc}</div>
            </#if>

            <!-- LAST NAME -->
            <input
                    name="lastName"
                    placeholder="Last name"
                    type="text"
                    value="${(register.formData.lastName!'')}" />
            <#if messagesPerField.existsError('lastName')>
                <div class="error">${kcSanitize(messagesPerField.get('lastName'))?no_esc}</div>
            </#if>

            <!-- USERNAME -->
            <input
                    name="username"
                    placeholder="Username"
                    type="text"
                    value="${(register.formData.username!'')}" />
            <#if messagesPerField.existsError('username')>
                <div class="error">${kcSanitize(messagesPerField.get('username'))?no_esc}</div>
            </#if>

            <!-- EMAIL -->
            <input
                    name="email"
                    placeholder="Email"
                    type="text"
                    value="${(register.formData.email!'')}" />
            <#if messagesPerField.existsError('email')>
                <div class="error">${kcSanitize(messagesPerField.get('email'))?no_esc}</div>
            </#if>

            <!-- PASSWORD -->
            <input
                    type="password"
                    name="password"
                    placeholder="Password" />

            <!-- CONFIRM PASSWORD -->
            <input
                    type="password"
                    name="password-confirm"
                    placeholder="Confirm password" />

            <#if messagesPerField.existsError('password')>
                <div class="error">${kcSanitize(messagesPerField.get('password'))?no_esc}</div>
            </#if>

            <!-- DATE OF BIRTH -->
            <input
                    type="date"
                    name="user.attributes.dateOfBirth"
                    value="${(register.formData['user.attributes.dateOfBirth']!'')}" />

            <#if messagesPerField.existsError('user.attributes.dateOfBirth')>
                <div class="error">
                    ${kcSanitize(messagesPerField.get('user.attributes.dateOfBirth'))?no_esc}
                </div>
            </#if>

            <input
                    type="submit"
                    value="Sign up"
                    class="btn-primary"/>

        </form>

        <div class="auth-link">
            Already have an account?
            <a href="${url.loginUrl}">Sign in</a>
        </div>

    </#if>

</@layout.registrationLayout>