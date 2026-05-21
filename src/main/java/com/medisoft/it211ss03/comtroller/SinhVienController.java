package com.medisoft.it211ss03.comtroller;

import com.medisoft.it211ss03.model.SinhVien;
import com.medisoft.it211ss03.model.dto.response.ApiDataResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class SinhVienController {

    @GetMapping(value = "/sinhvien", produces = {"application/json", "application/xml"})
    public ApiDataResponse<List<SinhVien>> getSinhVien() {
        List<SinhVien> ds = Arrays.asList(
                new SinhVien("SV001", "Nguyen Van A", 8.5),
                new SinhVien("SV002", "Tran Thi B", 7.8),
                new SinhVien("SV003", "Le Van C", 9.0)
        );

        return new ApiDataResponse<>(
                true,
                "Danh sách sinh viên",
                ds,
                200
        );
    }
}
