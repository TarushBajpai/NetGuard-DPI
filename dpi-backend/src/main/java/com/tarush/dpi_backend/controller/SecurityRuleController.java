
package com.tarush.dpi_backend.controller;

import com.tarush.dpi_backend.entity.SecurityRule;
import com.tarush.dpi_backend.service.SecurityRuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rules")
public class SecurityRuleController {

    private final SecurityRuleService securityRuleService;

    public SecurityRuleController(SecurityRuleService securityRuleService) {
        this.securityRuleService = securityRuleService;
    }

    @PostMapping
    public SecurityRule createRule(@RequestBody SecurityRule rule) {
        return securityRuleService.createRule(rule);
    }

    @GetMapping
    public List<SecurityRule> getAllRules() {
        return securityRuleService.getAllRules();
    }

    @GetMapping("/{id}")
    public SecurityRule getRuleById(@PathVariable Integer id) {
        return securityRuleService.getRuleById(id).orElse(null);
    }
}
