package org.example.securityapp.controller;

import org.example.securityapp.core.Resp;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController //데이터를 응답하는 서버
@RequestMapping("/admin")
public class AdminController {

    @GetMapping
    public Resp<?> adminMain() {
        return new Resp<>();  //responsebody를 붙이면 데이터를 보냄
    }
}