
package com.tarush.dpi_backend.service;

import com.tarush.dpi_backend.entity.SecurityRule;
import com.tarush.dpi_backend.repository.SecurityRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SecurityRuleService {

    private final SecurityRuleRepository securityRuleRepository;

    public SecurityRuleService(SecurityRuleRepository securityRuleRepository) {
        this.securityRuleRepository = securityRuleRepository;
    }

    public SecurityRule createRule(SecurityRule rule) {
        return securityRuleRepository.save(rule);
    }

    public List<SecurityRule> getAllRules() {
        return securityRuleRepository.findAll();
    }

    public Optional<SecurityRule> getRuleById(Integer id) {
        return securityRuleRepository.findById(id);
    }

}
