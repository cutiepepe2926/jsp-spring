package com.example.jsp.chap01;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

// TODO: /hello 요청을 처리하는 서블릿
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        //TODO: 서블릿 코드 작성
        System.out.println("hello서블렛 실행됨");

        // 적절한 서버 코드를 수정하고, 요청과 응답처리를 할 수 있음
        String uri = request.getRequestURI();
        System.out.println(uri);
        // 클라이언트에서 보낸 파라미터를 받을수 있다
        String name = request.getParameter("name"); //화면에서 보낸 input 태그의 name값이 들어감
        System.out.println("파라미터값:"+name);
        String id = request.getParameter("id");
        System.out.println("아이디값:"+id);

        //응답
        // 응답에 대한 데이터 타입, 인코딩 형식을 작성할 때 contetn-type이라고 합니다.
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<h3>서블릿에서 응답보낸 html입니다.</h3>");
        out.println("<h3>문자열로 작성하기 참 힘들다!</h3>");
    }

    
}


