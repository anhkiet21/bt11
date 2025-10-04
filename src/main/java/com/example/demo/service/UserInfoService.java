package com.example.demo.service; // Thay thế bằng package thực tế của bạn

import com.example.demo.entity.UserInfo; // Import Entity UserInfo
import com.example.demo.security.UserInfoUserDetails; // Import lớp UserInfoDetails (phải tự định nghĩa)
import com.example.demo.repository.UserInfoRepository; // Import Repository đã định nghĩa

import java.util.Optional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service; // Thêm @Service để Spring quản lý

@Service // Đánh dấu đây là một lớp Dịch vụ (Service Component)
public class UserInfoService implements UserDetailsService {

    // Sử dụng Field Injection (như trong ảnh) hoặc Constructor Injection
    private final UserInfoRepository repository;

    // Constructor Injection (thường được ưu tiên hơn @Autowired trên field)
    public UserInfoService(UserInfoRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1. Tìm kiếm UserInfo trong DB bằng tên đăng nhập
        Optional<UserInfo> userInfo = repository.findByName(username);

        return userInfo.map(UserInfoUserDetails::new) // Nếu tìm thấy, ánh xạ sang UserInfoDetails
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username)); // Nếu không tìm thấy, ném ngoại lệ
    }
}
