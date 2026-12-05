
package com.tarush.dpi_backend.repository;

import com.tarush.dpi_backend.entity.SecurityRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SecurityRuleRepository extends JpaRepository<SecurityRule, Integer> {
    Optional<SecurityRule> findByRuleName(String ruleName);
}
