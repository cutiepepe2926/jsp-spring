package com.example.jsp.chap03;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.*;

public class SimpleController implements HandlerController {

    @Override
    public String execute(HttpServletRequest request, HttpServletResponse response) {
        System.out.println("SimpleController 실행됨");

        Date today = new  Date();

        // 비즈니스 로직 처리
        String message = String.valueOf(today);

        // request에 데이터 저장
        request.setAttribute("message", message);

        // 결과 페이지 경로 반환
        return "simple.jsp";
    }
}
