<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="activeNav" value="join" scope="request"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Thanks for joining | How to JDBC</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=JetBrains+Mono:wght@400;500&family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap">
    <link rel="stylesheet" href="<c:url value='/styles/main.css'/>" type="text/css"/>
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="page page--narrow">
        <section class="card card--confirm">
            <svg class="check" viewBox="0 0 24 24" width="44" height="44" aria-hidden="true">
                <circle cx="12" cy="12" r="11" fill="currentColor"/>
                <path d="M7 12.5l3.3 3.3L17 9" fill="none" stroke="#fff" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"/>
            </svg>
            <h1>Thanks for joining our email list</h1>
            <p class="lead">Here is the information you entered:</p>

            <dl class="summary">
                <div><dt>Email</dt><dd><c:out value="${user.email}"/></dd></div>
                <div><dt>First name</dt><dd><c:out value="${user.firstName}"/></dd></div>
                <div><dt>Last name</dt><dd><c:out value="${user.lastName}"/></dd></div>
            </dl>

            <a class="btn btn--primary" href="<c:url value='/emailList'/>">Add another address</a>
        </section>
    </main>
</body>
</html>
