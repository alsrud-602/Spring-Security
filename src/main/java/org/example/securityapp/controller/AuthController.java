package org.example.securityapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.securityapp.controller.dto.UserRequest;
import org.example.securityapp.core.Resp;
import org.example.securityapp.domain.user.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;


@RequiredArgsConstructor
@RestController
public class AuthController {

    private final UserService userService;

    /**
     * username=ssar&password=1234&email=ssar@nate.com
     * { "username":"ssar", "password":1234, "email":"ssar@nate.com"}
     */
    @PostMapping("/join")
    public Resp<?> join(@RequestBody UserRequest.Join reqDto) { // json 으로 데이터를 받을려면 클래스로 받아야한다.
        userService.회원가입(reqDto);
        return new Resp<>();
    }

    @PostMapping("/login")
    public Resp<?> login(@RequestBody UserRequest.Login reqDto) {
       String accessToken =  userService.로그인(reqDto);
        return new Resp<>(accessToken);
    }
}






