package com.nickmous.beanstash.repository;

import com.nickmous.beanstash.entity.AuditLog;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface AuditLogRepository extends CrudRepository<AuditLog, Long> {

    List<AuditLog> findByRecordId(String recordId);
}
