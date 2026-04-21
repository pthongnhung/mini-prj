package org.example.btthss10.model;

//Form Đăng ký mượn (Chức năng cốt lõi).
// //Sinh viên click vào một thiết bị/phòng để mở form đăng ký.
// Form yêu cầu các thông tin:

//Họ và tên sinh viên
//Mã sinh viên
//Email liên hệ
//Số lượng thiết bị muốn mượn (Nếu mượn phòng Lab thì mặc định là 1)
//Ngày dự kiến nhận thiết bị / Ngày sử dụng phòng
//Ngày dự kiến trả
//Lý do mượn (Textarea)
//Có thể tuỳ biến thêm ( sẽ được điểm cộng )

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class BorrowRequest {

    @NotBlank(message = "Không được để trống tên")
    private String fullName;

    @Pattern(regexp = "^[A-Z]{2}\\d+$", message = "Mã SV sai định dạng")
    private String studentCode;

    @Email(message = "Email không hợp lệ")
    private String email;

    @Min(value = 1, message = "Số lượng phải > 0")
    private int quantity;

    @Future(message = "Ngày nhận phải là tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotBlank(message = "Phải nhập lý do")
    private String reason;

    public LocalDate getStartDate() {
        return startDate;
    }



    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}