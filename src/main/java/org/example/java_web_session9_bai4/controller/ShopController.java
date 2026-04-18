package org.example.java_web_session9_bai4.controller;

import org.example.java_web_session9_bai4.dto.ShopRegisterDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("shopForm")
public class ShopController {

    // Tạo object ban đầu
    @ModelAttribute("shopForm")
    public ShopRegisterDTO initForm() {
        return new ShopRegisterDTO();
    }

    //bước 1
    @GetMapping("/step1")
    public String step1() {
        return "step1";
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("shopForm") ShopRegisterDTO form) {
        return "redirect:/register/step2";
    }

    //bước 2
    @GetMapping("/step2")
    public String step2() {
        return "step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("shopForm") ShopRegisterDTO form) {
        return "redirect:/register/step3";
    }

    //bước 3
    @GetMapping("/step3")
    public String step3() {
        return "step3";
    }

    @PostMapping("/finish")
    public String finish(
            @ModelAttribute("shopForm") ShopRegisterDTO form,
            SessionStatus sessionStatus) {

        sessionStatus.setComplete();

        return "redirect:/success";
    }
}


//Phần 1 – 2 giải pháp mang dữ liệu qua 3 bước
//* Giải pháp 1: <input type="hidden"> (đẩy qua lại Client)
//Cách làm:
// - Bước 1 -> submit form -> bước 2
// - Bước 2: nhét lại dữ liệu bước 1 vào các field:
//<input type="hidden" name="fullName" th:value="${dto.fullName}">
// - Lặp lại đến bước 3
//=> data đi vòng qua browser mỗi lần submit

//* Giải pháp 2: @SessionAttributes (giữ ở Server)
//Cách làm:
// - Gắn annotation trên Controller: @SessionAttributes("shopForm")
// - Spring tự lưu object vào Session
// - Các bước chỉ cần bind lại object đó
//=> data nằm server -> không lộ ra client

//Phần 2 : So sánh
//- Hidden input
//+ Bảo mật: F12 vẫn sửa được
//+ Dễ code
//+ Không tốn RAM Server
//+ Không phù hợp khi xử lí dữ liệu lớn

//- Session (@SessionAttributes)
//+ Bảo mật: client không thấy được
//+ Độ phức tạp trung bình
//+ Có thể gây phình RAM
//+ Phù hợp với dữ liệu lớn

// => Nếu dữ liệu nhạy cảm / dài / nhiều bước -> dùng Session
//Nhưng phải dọn rác Session để tránh tràn RAM

