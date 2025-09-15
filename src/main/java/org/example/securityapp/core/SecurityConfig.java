package org.example.securityapp.core;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


// localhost:8080/use/aksdsfa
// localhost:8080/join-form
@Configuration
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder encodePwd() {
        return new BCryptPasswordEncoder();
    }

    // 시큐리티 컨텍스트 홀더에 세션 저장할 때 사용하는 클래스
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // h2 console은 iframe으로 동작하므로, 이 설정이 필요합니다.
        // 1. iframe gjdyd -> Mysql로 전환하면 삭제
        http.headers(headers -> headers
                .frameOptions(frameOptions -> frameOptions.sameOrigin())); // 시큐리티 때문에 h2-console에 접근 불가

        //2. csrf 비활성화 -> html 사용 안할꺼니까!
        http.csrf(csrf -> csrf.disable());

        // 3. 세션 비활성화(STATELESS) -> 키 전달 안해주고,집에갈때 락카를 비워버린다. 헬스장안에서는 쓸수있음
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        //4. 폼 로그인 비활성화(UsernamePasswordAutheticationFilter 발동을 막기)
        http.formLogin(form -> form.disable()); // /login으로 로그인 막기

        //5. HTTP Basic 인증 비활성화(BasicAuthenticationFilter 발동을 막기)
        http.httpBasic(basicLogin -> basicLogin.disable());

        //6. 커스텀 필터를 장착(인가 필터) -> 로그인은 컨트롤러에서 직접하기
        http.addFilterBefore(new JwtAuthorizationFilter(), UsernamePasswordAuthenticationFilter.class);

        //7. 예외처리 핸들러 등록((1)인증,인가가 완료되면 어떻게?  (2)예외가 발생하면 어떻게?)
        http.exceptionHandling(ex -> ex
                .authenticationEntryPoint(new Jwt401Handler())
                .accessDeniedHandler(new Jwt403Handler()));

        // /main 인증이 필요해, /admin ADMIN 권한이 필요해, / user USER 권한이 필요해
        http.authorizeHttpRequests(
                authorize -> authorize
                        .requestMatchers("/user/**").hasRole("USER")
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .anyRequest().permitAll()   // user/이외의 페이지는 허용,인증이 필요없는 주소
        );

        return http.build();
    }
}
