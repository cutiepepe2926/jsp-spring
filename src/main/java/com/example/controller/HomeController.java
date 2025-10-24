package com.example.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/")
    public String home() {
        System.out.println("home컨트롤러 실행됨");

        //return "../home";
        return "home";
    }

    @RequestMapping("/jstl")
    public String jstl(HttpServletRequest req, HttpServletResponse res) {
        req.setAttribute("msg","컨틀로러에서 보낸 jstl메세지");
        req.setAttribute("isMember",true);
        List<String> list = Arrays.asList("a","b","c");
        req.setAttribute("list",list);
        return "jstl";
    }
}
