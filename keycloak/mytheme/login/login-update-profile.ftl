<#import "template.ftl" as layout>
<@layout.registrationLayout displayInfo=false; section>

    <#if section = "header">
        Complete your profile ✍️
    <#elseif section = "form">

        <form action="${url.loginAction}" method="post">

            <!-- EMAIL -->
            <input
                    name="email"
                    value="${(user.email!'')}"
                    placeholder="Email" />

            <!-- FIRST NAME -->
            <input
                    name="firstName"
                    value="${(user.firstName!'')}"
                    placeholder="First name" />

            <!-- LAST NAME -->
            <input
                    name="lastName"
                    value="${(user.lastName!'')}"
                    placeholder="Last name" />

            <!-- DATE OF BIRTH -->
            <input
                    type="date"
                    name="user.attributes.dateOfBirth"
                    value="${(user.attributes.dateOfBirth!'')}" />

            <input
                    type="submit"
                    value="Continue"
                    class="btn-primary"/>

        </form>

    </#if>

</@layout.registrationLayout>