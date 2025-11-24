<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>YJ Store</title>

    <!-- CSS 불러오기 -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/header.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/views/css/footer.css">
</head>

<body>

<!-- 헤더 포함 -->
<%@ include file="/views/common/header.jsp" %>

<!-- 메인 이미지 -->
<div class="main-image-box">
    <img src="${pageContext.request.contextPath}/images/yju_main.jpg" class="main-image">
</div>

<!-- 상품 목록 -->
<div class="view-products">
    <a href="${pageContext.request.contextPath}/product/list.do">상품 목록 보러가기 →</a>
</div>

<!-- 푸터 포함 -->
<%@ include file="/views/common/footer.jsp" %>

</body>
</html>
