<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="activeNav" value="join" scope="request"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Join our email list | How to JDBC</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=JetBrains+Mono:wght@400;500&family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap">
    <link rel="stylesheet" href="<c:url value='/styles/main.css'/>" type="text/css"/>
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <main class="page page--split">
        <section class="intro">
            <h1>Join our email list</h1>
            <p class="lead">Enter your name and email address and we will add you to the list. Each address can be used only once.</p>
        </section>

        <section class="card">
            <c:if test="${not empty message}">
                <p class="notice error" role="alert">${message}</p>
            </c:if>

            <form action="<c:url value='/emailList'/>" method="post" class="form">
                <input type="hidden" name="action" value="add">

                <div class="field">
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="<c:out value='${user.email}'/>"
                           autocomplete="email" required>
                </div>

                <div class="field-row">
                    <div class="field">
                        <label for="firstName">First name</label>
                        <input type="text" id="firstName" name="firstName" value="<c:out value='${user.firstName}'/>"
                               autocomplete="given-name" required>
                    </div>
                    <div class="field">
                        <label for="lastName">Last name</label>
                        <input type="text" id="lastName" name="lastName" value="<c:out value='${user.lastName}'/>"
                               autocomplete="family-name" required>
                    </div>
                </div>

                <button type="submit" class="btn btn--primary">Join now</button>
            </form>
        </section>
    </main>
</body>
</html>
