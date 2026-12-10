
package com.airline.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CrudService {

    public <T, ID> List<T> getAll(JpaRepository<T, ID> repository) {
        return repository.findAll();
    }

    public <T, ID> T getById(JpaRepository<T, ID> repository, ID id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Record not found"));
    }

    public <T, ID> T save(JpaRepository<T, ID> repository, T entity) {
        return repository.save(entity);
    }

    public <T, ID> void delete(JpaRepository<T, ID> repository, ID id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Record not found");
        }

        repository.deleteById(id);
    }
}
