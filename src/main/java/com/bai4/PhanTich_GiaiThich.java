package com.bai4;

import org.hibernate.Hibernate;
import org.hibernate.annotations.processing.HQL;

import java.lang.annotation.Native;

public class PhanTich_GiaiThich {
}

//So sánh nhanh:
//Native Query viết theo bảng/cột DB (SELECT * FROM medicines WHERE expiry_date < CURDATE()), phụ thuộc chặt vào schema.
//HQL viết theo class/field Java (FROM Medicine m WHERE m.expiryDate < :today), phụ thuộc vào entity mapping.
//Native Query dễ “vỡ dây chuyền” khi đổi tên cột/bảng.
//HQL giảm rủi ro khi đổi cấu trúc DB vì chỉ cần cập nhật mapping trong entity (@Table, @Column), logic truy vấn HQL có thể giữ nguyên.
//Cả hai đều cần truyền tham số đúng cách; với HQL dùng named parameter (:today) giúp an toàn và rõ nghĩa.
//Vì sao HQL an toàn hơn khi DB đổi cấu hình?
//HQL thao tác trên mô hình đối tượng (Medicine.expiryDate) thay vì tên cột thật.
//Khi DB đổi expiry_date -> exp_date, bạn chỉ đổi trong @Column(name = "exp_date") ở entity Medicine; phần query HQL không cần sửa.
//ORM/
//Hibernate kiểm tra kiểu dữ liệu và ánh xạ object giúp giảm lỗi runtime do sai tên cột.
//Tách biệt tốt hơn giữa tầng nghiệp vụ Java và tầng lưu trữ DB.