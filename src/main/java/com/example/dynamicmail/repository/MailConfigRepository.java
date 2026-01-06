package com.example.dynamicmail.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.dynamicmail.entity.MailConfiguration;

public interface MailConfigRepository extends JpaRepository<MailConfiguration, Long> {
    Optional<MailConfiguration> findByActiveTrue();
}
