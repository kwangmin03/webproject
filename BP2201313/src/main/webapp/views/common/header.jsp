<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page session="true" %>

<%
    String userId = (String) session.getAttribute("userId");
    String userName = (String) session.getAttribute("userName");
    String userRole = (String) session.getAttribute("userRole");
%>

<header class="header">

    <!-- 왼쪽 로고 -->
    <div class="header-left">
        <img src="${pageContext.request.contextPath}/images/yju_logo.png" class="logo-img">
    </div>

    <!-- 중앙 제목 -->
    <h1 class="header-title">
        <a href="${pageContext.request.contextPath}/index.jsp">YJ Store</a>
    </h1>

    <!-- 오른쪽 메뉴 -->
    <nav class="header-right">
        <% if (userId == null) { %>
            <!-- 로그인 전 -->
            <a href="${pageContext.request.contextPath}/views/member/login.jsp">로그인</a>
            <a href="${pageContext.request.contextPath}/views/member/join.jsp">회원가입</a>

        <% } else { %>
            <!-- 로그인 후 -->
            <span><%= userName %>님</span>
            <a href="${pageContext.request.contextPath}/member/mypage.do">마이페이지</a>

            <% if ("ADMIN".equals(userRole)) { %>
                <a href="${pageContext.request.contextPath}/product/form.do">상품 등록</a>
            <% } %>

            <a href="${pageContext.request.contextPath}/logout.do">로그아웃</a>
        <% } %>
    </nav>
</header>
