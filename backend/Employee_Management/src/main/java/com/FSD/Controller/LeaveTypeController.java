package com.FSD.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.FSD.Entity.LeaveTypeEntity;
import com.FSD.Repository.LeaveTypeRepository;

@RestController
@RequestMapping("/api/leave-types")
public class LeaveTypeController {

    @Autowired
    private LeaveTypeRepository leaveTypeRepository;

    // 1. GET ALL LEAVE TYPES
    @GetMapping
    public List<LeaveTypeEntity> getAllLeaveTypes() {
        return leaveTypeRepository.findAll();
    }

    // 2. CREATE NEW LEAVE TYPE
    @PostMapping
    public LeaveTypeEntity createLeaveType(@RequestBody LeaveTypeEntity leaveType) {
        return leaveTypeRepository.save(leaveType);
    }

    // 3. PARTIAL UPDATE LEAVE TYPE
    @PatchMapping("/{id}")
    public ResponseEntity<LeaveTypeEntity> patchLeaveType(@PathVariable Long id, @RequestBody LeaveTypeEntity details) {
        Optional<LeaveTypeEntity> opt = leaveTypeRepository.findById(id);
        if (opt.isPresent()) {
            LeaveTypeEntity lt = opt.get();
            if (details.getTypeName() != null) {
                lt.setTypeName(details.getTypeName());
            }
            return ResponseEntity.ok(leaveTypeRepository.save(lt));
        }
        return ResponseEntity.notFound().build();
    }

    // 4. DELETE LEAVE TYPE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLeaveType(@PathVariable Long id) {
        if (!leaveTypeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        leaveTypeRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}