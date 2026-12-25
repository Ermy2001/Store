<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

    <h1>User : ${sessionScope.user.username}</h1>

        <form action="/login.do" method="post">
            <input type="text" name="usernamr" value="${cookie.username.value}">
            <input type="text" name="password" value="${cookie.password.value}">

            <label>
                Remember Me <input type="checkbox" name = "rememberMe">
            </label>
            <input type="submit" value="login">
        </form>


</body>
</html>
