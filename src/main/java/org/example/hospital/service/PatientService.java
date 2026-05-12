package org.example.hospital.service;
import org.example.hospital.dto.PatientDTO;
import org.example.hospital.exception.ResourceNotFoundException;
import org.example.hospital.model.Patient;
import org.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.example.hospital.document.PatientDocument;
import org.example.hospital.searchrepository.PatientSearchRepository;
import java.util.List;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientSearchRepository patientSearchRepository;
//    public PatientService(PatientRepository patientRepository) {
//        this.patientRepository = patientRepository;
//    }
    public PatientService(PatientRepository patientRepository,
                      PatientSearchRepository patientSearchRepository) {

    this.patientRepository = patientRepository;
    this.patientSearchRepository = patientSearchRepository;
}
    public Patient addPatient(PatientDTO dto) {

        Patient patient = new Patient();
        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setDisease(dto.getDisease());

//        return patientRepository.save(patient);

        Patient savedPatient = patientRepository.save(patient);

        PatientDocument document = new PatientDocument(
                savedPatient.getId().toString(),
                savedPatient.getName(),
                savedPatient.getAge(),
                savedPatient.getDisease()
        );

        patientSearchRepository.save(document);

        return savedPatient;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with id " + id));
    }

    public Patient updatePatient(Long id, PatientDTO dto) {

        Patient patient = getPatientById(id);

        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setDisease(dto.getDisease());

        return patientRepository.save(patient);
    }

    public String deletePatient(Long id) {
        patientRepository.deleteById(id);
        return "Patient deleted successfully";
    }
    public List<PatientDocument> searchPatients(String name) {
        return patientSearchRepository.findByNameContaining(name);
    }
}