package com.example.demo.service; // Thay thế bằng package thực tế của bạn

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfo; // Import Entity UserInfo
import com.example.demo.repository.UserInfoRepository; // Import Repository

/**
 * Lớp Service xử lý logic nghiệp vụ liên quan đến User. Sử dụng Java Record để
 * khai báo Dependency Injection một cách ngắn gọn.
 */
@Service
public record UserService(
        UserInfoRepository repository,
        PasswordEncoder passwordEncoder
        ) {

    /**
     * Phương thức thêm người dùng mới vào cơ sở dữ liệu.
     *
     * @param userInfo Đối tượng UserInfo chứa thông tin người dùng.
     * @return Chuỗi thông báo kết quả.
     */
    public String addUser(UserInfo userInfo) {

        // 1. Mã hóa mật khẩu: KHÔNG BAO GIỜ lưu mật khẩu dưới dạng văn bản thuần
        String encodedPassword = passwordEncoder.encode(userInfo.getPassword());
        userInfo.setPassword(encodedPassword);

        // 2. Lưu UserInfo đã được cập nhật mật khẩu vào cơ sở dữ liệu
        repository.save(userInfo);

        return "Thêm user thành công!";
    }
}
