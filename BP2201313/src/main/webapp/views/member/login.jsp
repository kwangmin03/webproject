<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>로그인 | YJ Store</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/user.css">
</head>
<body>

<div class="top-header">YJ Store</div>

<div class="form-container">
    <h2 class="form-title">로그인</h2>

    <form method="post" action="${pageContext.request.contextPath}/login.do">

        <div class="input-group">
            <label>ID</label>
            <input type="text" name="id" required>
        </div>

        <div class="input-group">
            <label>비밀번호</label>
            <input type="password" name="pw" required>
        </div>

        <button class="btn-primary">로그인</button>
    </form>
</div>

</body>
</html>
