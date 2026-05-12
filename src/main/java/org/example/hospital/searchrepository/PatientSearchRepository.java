package org.example.hospital.searchrepository;

import org.example.hospital.document.PatientDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface PatientSearchRepository
        extends ElasticsearchRepository<PatientDocument, String> {

    List<PatientDocument> findByNameContaining(String name);
}