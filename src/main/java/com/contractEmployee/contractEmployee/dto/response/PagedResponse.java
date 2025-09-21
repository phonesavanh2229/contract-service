package com.contractEmployee.contractEmployee.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagedResponse<T> {
    private List<T> content;   // รายการข้อมูล
    private int page;          // หน้าปัจจุบัน
    private int size;          // จำนวนต่อหน้า
    private long totalElements;// จำนวนรวมทั้งหมด
    private int totalPages;    // จำนวนหน้าทั้งหมด
    private boolean last;      // เป็นหน้าสุดท้ายหรือไม่
}
