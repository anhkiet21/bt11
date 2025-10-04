package com.example.demo.controller; // Thay thế bằng package thực tế của bạn

import java.util.List; // Giả sử Customer là một lớp mô hình (model)

import org.springframework.http.ResponseEntity; // Cần thiết nếu Customer sử dụng @Builder
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Customer;

/**
 * Controller xử lý các yêu cầu liên quan đến Customer. Sử dụng bảo mật cấp độ
 * phương thức (@PreAuthorize).
 */
@RestController
@EnableMethodSecurity // Kích hoạt bảo mật cấp độ phương thức (cần trong lớp CẤU HÌNH, không phải Controller, nhưng giữ lại như code gốc)
public class CustomerController {

    // Danh sách mẫu (Mock Data)
    private final List<Customer> customers = List.of(
            Customer.builder().id("001").name("Nguyễn Hữu Trung").email("trunghspkt@gmail.com").build(),
            Customer.builder().id("002").name("Hữu Trung").email("trunghuu@gmail.com").build()
    );

    /**
     * Endpoint công khai (Public) - Không yêu cầu xác thực. URL: GET /hello
     */
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("hello is Guest");
    }

    /**
     * Endpoint yêu cầu quyền ADMIN. URL: GET /customer/all
     */
    @GetMapping("/customer/all")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')") // CHỈ người dùng có quyền ROLE_ADMIN mới được truy cập
    public ResponseEntity<List<Customer>> getCustomerList() {
        // Thực tế sẽ gọi Service để lấy dữ liệu từ DB
        return ResponseEntity.ok(this.customers);
    }

    /**
     * Endpoint yêu cầu quyền USER. URL: GET /customer/{id}
     */
    @GetMapping("/customer/{id}")
    @PreAuthorize("hasAuthority('ROLE_USER')") // CHỈ người dùng có quyền ROLE_USER mới được truy cập
    public ResponseEntity<Customer> getCustomerList(@PathVariable("id") String id) {

        // Logic lọc đơn giản: Tìm khách hàng theo ID
        List<Customer> filteredCustomers = this.customers.stream()
                .filter(customer -> customer.getId().equals(id))
                .toList();

        if (filteredCustomers.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Trả về khách hàng đầu tiên tìm thấy
        return ResponseEntity.ok(filteredCustomers.get(0));
    }

    // Lưu ý: Lớp Customer phải được định nghĩa với Lombok @Builder và @Data để code này hoạt động.
}

// -------------------------------------------------------------
// *PHỤ LỤC: Lớp Customer (giả định)
// -------------------------------------------------------------
/*
package com.example.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Customer {
    private String id;
    private String name;
    private String email;
}
 */
