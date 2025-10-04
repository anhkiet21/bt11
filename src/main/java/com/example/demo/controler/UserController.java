package com.example.demo.controller; // Thay thế bằng package thực tế của bạn

import com.example.demo.entity.UserInfo;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller xử lý các yêu cầu liên quan đến User.
 */
@RestController // Đánh dấu đây là một REST Controller, tự động chuyển đổi kết quả sang JSON/XML
@RequestMapping("/user") // Định nghĩa base URL cho tất cả các endpoint trong controller này
@RequiredArgsConstructor // Lombok: Tự động tạo constructor với các thuộc tính 'final'
public class UserController {

    // Dependency Injection: UserService được tiêm vào qua constructor tự động của Lombok
    private final UserService userService;

    /**
     * Endpoint để thêm người dùng mới (Đăng ký). URL: POST /user/new
     *
     * @param userInfo Đối tượng UserInfo được gửi từ request body (JSON/XML).
     * @return Chuỗi thông báo kết quả từ UserService.
     */
    @PostMapping("/new")
    public String addUser(@RequestBody UserInfo userInfo) {
        return userService.addUser(userInfo);
    }
}
