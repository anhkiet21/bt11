package com.example.demo.security; // Thay thế bằng package thực tế của bạn

import java.io.Serial; // Import Entity UserInfo
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.entity.UserInfo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Annotation Lombok cho getter/setter, constructor, v.v.
@Data
@AllArgsConstructor
@NoArgsConstructor
// Lớp này phải triển khai giao diện UserDetails của Spring Security
public class UserInfoUserDetails implements UserDetails {

    @Serial // Dùng cho serialVersionUID
    private static final long serialVersionUID = 1L;

    private String name;
    private String password;
    private List<GrantedAuthority> authorities;

    /**
     * Constructor Adapter/Wrapper: Chuyển đổi Entity UserInfo sang
     * UserInfoUserDetails.
     *
     * @param userInfo Entity UserInfo từ DB.
     */
    public UserInfoUserDetails(UserInfo userInfo) {
        this.name = userInfo.getName();
        this.password = userInfo.getPassword();

        // Chuyển đổi chuỗi "roles" (ví dụ: "ROLE_USER,ROLE_ADMIN") thành List<GrantedAuthority>
        this.authorities = Arrays.stream(userInfo.getRoles().split(","))
                .map(SimpleGrantedAuthority::new) // Tạo SimpleGrantedAuthority cho mỗi vai trò
                .collect(Collectors.toList());
    }

    //
    // Các phương thức triển khai từ giao diện UserDetails
    //
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return name; // Spring Security sử dụng phương thức này cho tên đăng nhập/tên người dùng
    }

    // Các phương thức kiểm tra trạng thái tài khoản
    @Override
    public boolean isAccountNonExpired() {
        return true; // Mặc định là true, nếu không có logic kiểm tra hết hạn tài khoản
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // Mặc định là true, nếu không có logic khóa tài khoản
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // Mặc định là true, nếu không có logic kiểm tra hết hạn mật khẩu
    }

    @Override
    public boolean isEnabled() {
        return true; // Mặc định là true, nếu không có logic vô hiệu hóa người dùng
    }
}
