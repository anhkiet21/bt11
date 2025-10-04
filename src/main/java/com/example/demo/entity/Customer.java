package com.example.demo.entity; // Thay thế bằng package thực tế của bạn

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Lớp Model/POJO đại diện cho thông tin Khách hàng. Sử dụng Lombok để tự động
 * hóa các phương thức boilerplate.
 */
@Data // Tự động tạo getter, setter, equals(), hashCode()
@AllArgsConstructor // Tự động tạo constructor với TẤT CẢ các trường
@NoArgsConstructor // Tự động tạo constructor RỖNG
@ToString // Tự động tạo phương thức toString()
@Builder // Tự động tạo Builder pattern để xây dựng đối tượng linh hoạt
public class Customer {

    private String id;
    private String name;
    private String phoneNumber;
    private String email;
}
