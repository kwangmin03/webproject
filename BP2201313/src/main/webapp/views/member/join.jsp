<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>회원가입 | YJ Store</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/user.css">
</head>
<body>

<!-- 상단 헤더 -->
<div class="top-header">YJ Store</div>

<!-- 회원가입 박스 -->
<div class="form-container">
    <h2 class="form-title">회원가입</h2>

    <form method="post" action="${pageContext.request.contextPath}/member/join.do">

        <div class="input-group">
            <label>아이디</label>
            <input type="text" name="userid" required>
        </div>

        <div class="input-group">
            <label>비밀번호</label>
            <input type="password" name="userpw" required>
        </div>

        <div class="input-group">
            <label>이름</label>
            <input type="text" name="username" required>
        </div>

        <div class="input-group">
            <label>이메일</label>
            <input type="email" name="email" required>
        </div>

        <button class="btn-primary">회원가입</button>

    </form>
</div>

</body>
</html>