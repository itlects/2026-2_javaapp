package edu.javaapp.member;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class WebSecurity {
    @Bean
    SecurityFilterChain web(HttpSecurity http) throws Exception {
        // 수업용: 로그인은 두지 않고 모든 화면을 연다. CSRF 보호는 기본값으로 켜 둔다.
        return http.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
                .build();
    }

    @Bean
    InMemoryUserDetailsManager noUsers() {
        // 사용자 계정이 없으므로 기본 계정과 임시 비밀번호를 만들지 않게 한다.
        return new InMemoryUserDetailsManager();
    }
}
