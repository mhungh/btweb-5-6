<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="activeNav" value="sql" scope="request"/>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>SQL gateway | How to JDBC</title>
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=JetBrains+Mono:wght@400;500&family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap">
        <link rel="stylesheet" href="<c:url value='/styles/main.css'/>" type="text/css"/>
    </head>
    <body>
        <%@ include file="/WEB-INF/jspf/header.jspf" %>

        <main class="page">
            <section class="intro intro--wide">
                <h1>SQL gateway</h1>
                <p class="lead">Type a SQL statement and run it against the database.</p>
            </section>

            <c:if test="${sqlStatement == null}">
                <c:set var="sqlStatement" value="SELECT * FROM users"/>
            </c:if>

            <section class="card">
                <form action="<c:url value='/sqlGateway'/>" method="post" class="form">
                    <input type="hidden" name="action" value="execute">

                    <label for="sqlStatement">SQL statement</label>
                    <textarea id="sqlStatement" name="sqlStatement" class="editor" rows="7"
                              spellcheck="false" autocapitalize="off"><c:out value="${sqlStatement}"/></textarea>

                    <div class="actions">
                        <button type="submit" class="btn btn--primary">Execute</button>
                        <span class="actions__hint">Examples:</span>
                        <button type="button" class="chip" data-sql="SELECT * FROM users">All users</button>
                        <button type="button" class="chip" data-sql="SELECT COUNT(*) AS total FROM users">Count users</button>
                        <button type="button" class="chip" data-sql="SELECT * FROM users ORDER BY last_name, first_name">Sort by name</button>
                    </div>
                </form>
            </section>

            <section class="card">
                <h2>Result</h2>
                <c:choose>
                    <c:when test="${empty sqlResult}">
                        <p class="empty">Nothing to show yet. Run a statement to see its result here.</p>
                    </c:when>
                    <c:otherwise>
                        ${sqlResult}
                    </c:otherwise>
                </c:choose>
            </section>
        </main>

        <script>
            document.querySelectorAll('.chip[data-sql]').forEach(function (chip) {
                chip.addEventListener('click', function () {
                    var editor = document.getElementById('sqlStatement');
                    editor.value = chip.getAttribute('data-sql');
                    editor.focus();
                });
            });
        </script>
    </body>
</html>
