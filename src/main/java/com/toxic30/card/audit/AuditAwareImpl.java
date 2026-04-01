package com.toxic30.card.audit;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;
import java.util.Optional;

/*
AuditorAware is used for auditing — automatically tracking who created or modified an entity. 👩‍💻
It helps populate fields like:
createdBy
lastModifiedBy
createdDate
lastModifiedDate
Spring automatically fills these values when saving or updating records.
 */
@Component("auditAwareImpl")
public class AuditAwareImpl implements AuditorAware<String> {

    @Override
    public Optional<String> getCurrentAuditor() {
        return Optional.of("ACCOUNT_MS");
    }
}

