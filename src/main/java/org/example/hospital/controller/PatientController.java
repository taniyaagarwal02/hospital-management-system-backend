package org.example.hospital.controller;

import jakarta.validation.Valid;
import org.example.hospital.dto.PatientDTO;
import org.example.hospital.model.Patient;
import org.example.hospital.service.PatientService;
import org.springframework.web.bind.annotation.*;
import org.example.hospital.document.PatientDocument;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public Patient addPatient(@Valid @RequestBody PatientDTO dto) {
        return patientService.addPatient(dto);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id, @Valid @RequestBody PatientDTO dto) {
        return patientService.updatePatient(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        return patientService.deletePatient(id);
    }
    @GetMapping("/search")
    public List<PatientDocument> searchPatients(@RequestParam String name) {
        return patientService.searchPatients(name);
    }
}