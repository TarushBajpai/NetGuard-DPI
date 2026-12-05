
package com.tarush.dpi_backend.repository;

import com.tarush.dpi_backend.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlertRepository extends JpaRepository<Alert, Integer> {

    List<Alert> findByCaptureSessionId(Integer id);

}
