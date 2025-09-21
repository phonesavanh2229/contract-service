package com.contractEmployee.contractEmployee.rep;

import com.contractEmployee.contractEmployee.entity.Contract;
import com.contractEmployee.contractEmployee.entity.ContractStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository สำหรับจัดการข้อมูล Contract
 */
@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {

    /**
     * ดึง contract ทั้งหมดของพนักงานตาม employeeId
     */
    List<Contract> findByEmployeeId(Long employeeId);

    /**
     * ตรวจสอบว่าพนักงานมี contract ที่อยู่ในสถานะที่กำหนดอยู่หรือไม่
     */
    boolean existsByEmployeeIdAndStatus(Long employeeId, ContractStatus status);

    /**
     * นับจำนวน contract ตามสถานะ
     */
    long countByStatus(ContractStatus status);

    /**
     * นับจำนวน contract ตามสถานะ และวันสิ้นสุดระหว่างช่วงวันที่กำหนด
     */
    long countByStatusAndEndDateBetween(ContractStatus status, LocalDate start, LocalDate end);

    /**
     * ดึง contract ตามสถานะ
     */
    List<Contract> findByStatus(ContractStatus status);

    /**
     * ดึง contract ตามสถานะและวันสิ้นสุดระหว่างช่วงวันที่กำหนด
     */
    List<Contract> findByStatusAndEndDateBetween(ContractStatus status, LocalDate start, LocalDate end);
}
