<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: user
  Date: 25. 10. 24.
  Time: 오후 2:48
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>

</head>
<body>
<%--${msg}--%>

<%--
jsp에서 자바 코드를 사용하려면 <% %>을 써야하는데, 너무 더러워지니깐
자바의 제어문이나 값을 바로 받아서 사용할 수 있게 해주는 jstl 구문이 존재함
--%>

<%--<%--%>
<%--    // 솔직히 불편함 ㅇㅈ?--%>
<%--    String msg = (String)request.getAttribute("msg");--%>

<%--%><br>--%>

<%--EL문법, 심플함, 그러나 아직도 불편함--%>

<%--${msg}<br>--%>
<%--${isMember}<br>--%>
<%--${list}<br>--%>
<%--<%--%>
<%--    boolean isMember = (boolean)request.getAttribute("isMember");--%>
<%--%>--%>
<%--<% if(isMember) {%>--%>
<%--회원만사용가능한 컨텐츠 입니다.--%>
<%--<% } %>--%>

<%--jstl태그, 심플 and 편리--%>
<c:if test="${isMember}">
    회원만 사용 가능한 컨텐츠 입니다.
</c:if>

<%--<% List<String> list = (List)request.getAttribute("list");%>--%>
<%--<% for(String s : list) { %>--%>
<%--<%=s%>--%>
<%--<% } %>--%>

<c:forEach var="s" items="${list}">
    ${s}
</c:forEach>

<c:forEach var="i" begin="1" end="10" step="1">
    ${i}
</c:forEach>
<br>
<h3>forEach문으로 구구단 2~9단 출력하기</h3>
<c:forEach var="i" begin="2" end="9" step="1">
    <c:forEach var="j" begin="1" end="9" step="1">
        ${i} x ${j} = ${i*j} <br>
    </c:forEach>

</c:forEach>
</body>
</html>
