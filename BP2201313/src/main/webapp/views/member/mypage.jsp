<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>마이페이지 | YJ Store</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/user.css">
</head>
<body>

<!-- 헤더 -->
<div class="top-header">YJ Store</div>

<!-- 마이페이지 박스 -->
<div class="mypage-container">
    <h2 class="mypage-title">마이페이지</h2>

    <div class="mypage-info">
        <p><strong>아이디:</strong> ${member.userId}</p>
        <p><strong>이름:</strong> ${member.userName}</p>
        <p><strong>이메일:</strong> ${member.email}</p>
        <p><strong>권한:</strong> ${member.role}</p>
    </div>

    <a href="${pageContext.request.contextPath}/logout.do" class="btn-primary">
        로그아웃
    </a>
</div>

</body>
</html>
