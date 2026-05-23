package com.erp.microfinance.service;

import com.erp.microfinance.exception.ResourceNotFoundException;
import com.erp.microfinance.model.LoanApplication;
import com.erp.microfinance.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository repository;

    public LoanApplicationService(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<LoanApplication> getAll() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    @Transactional(readOnly = true)
    public LoanApplication getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Заявка не найдена: " + id));
    }

    @Transactional
    public LoanApplication create(LoanApplication application) {
        application.setId(null);
        return repository.save(application);
    }

    @Transactional
    public LoanApplication update(Long id, LoanApplication source) {
        LoanApplication target = getById(id);
        target.setFirstName(source.getFirstName());
        target.setLastName(source.getLastName());
        target.setIdentityNumber(source.getIdentityNumber());
        target.setGender(source.getGender());
        target.setCountry(source.getCountry());
        target.setAge(source.getAge());
        target.setAmount(source.getAmount());
        target.setTermMonths(source.getTermMonths());
        target.setStatus(source.getStatus());
        return repository.save(target);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Заявка не найдена: " + id);
        }
        repository.deleteById(id);
    }
}
