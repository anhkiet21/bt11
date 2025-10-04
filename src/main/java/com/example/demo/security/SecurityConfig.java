package com.example.demo.config; // Thay thế bằng package thực tế của bạn

import com.example.demo.repository.UserInfoRepository;
import com.example.demo.service.UserInfoService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Kích hoạt tính năng bảo mật web của Spring Security
@EnableMethodSecurity // (Tùy chọn) Kích hoạt bảo mật cấp độ phương thức (ví dụ: @PreAuthorize)
public class SecurityConfig {

    // Dependency Injection qua constructor sẽ tốt hơn, nhưng giữ @Autowired trên field như code gốc
    private final UserInfoRepository repository;

    private final JwtUtil jwtUtil;

    @Autowired
    public SecurityConfig(UserDetailsService uds, JwtUtil jwtUtil) {
        this.userDetailsService = uds;
        this.jwtUtil = jwtUtil;
    }

    //
    // 1. Tạo Bean UserDetailsService
    //
    @Bean
    public UserDetailsService userDetailsService() {
        // Trả về lớp dịch vụ tùy chỉnh mà chúng ta đã viết
        return new UserInfoService(repository);
    }

    //
    // 2. Tạo Bean PasswordEncoder
    //
    @Bean
    public PasswordEncoder passwordEncoder() {
        // Sử dụng BCrypt để mã hóa/giải mã mật khẩu
        return new BCryptPasswordEncoder();
    }

    //
    // 3. Tạo Bean AuthenticationProvider
    //
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();

        // Đặt UserDetailsService (để tìm kiếm người dùng)
        authenticationProvider.setUserDetailsService(userDetailsService());

        // Đặt PasswordEncoder (để so sánh mật khẩu)
        authenticationProvider.setPasswordEncoder(passwordEncoder());

        return authenticationProvider;
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {

        // 1. Tạo người dùng 'admin'
        UserDetails admin = User.withUsername("trung")
                .password(encoder.encode("123")) // Mật khẩu "123" được mã hóa
                .roles("ADMIN") // Gán vai trò ADMIN
                .build();

        // 2. Tạo người dùng 'user'
        UserDetails user = User.withUsername("user")
                .password(encoder.encode("123")) // Mật khẩu "123" được mã hóa
                .roles("USER") // Gán vai trò USER
                .build();

        // Trả về InMemoryUserDetailsManager chứa danh sách người dùng đã tạo
        return new InMemoryUserDetailsManager(admin, user);
    }

    //
    // 4. Định cấu hình Bộ lọc Bảo mật (Security Filter Chain) - Spring Security 6+
    //
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                // Cho phép truy cập Swagger UI + docs mà không cần đăng nhập
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll()
                .requestMatchers("/user/new").permitAll()
                .requestMatchers("/customer/**").authenticated()
                .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .build();
    }

}
