<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Simple 페이지</title>
</head>
<body>

<%

        // 이 페이지에 진입하기 위한 경로 /chap03/simple.do 요청 경로입니다.
        // 1. dispatcherservlet 에서 else if 문 추가
        // 2. HandlerController를 상속받는 SimpleController를 생성함
        // 3. SimpleController에서는 new Date()로 오늘 날짜를 구해서 저장
        // 4. simple.jsp 페이지에서 출력

%>
<p>메시지: <%= request.getAttribute("message") %></p>

</body>
</html>
