package com.transport.permissions.validator;

import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.repository.AuthGroupRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class UniqueAuthGroupNameValidator extends BaseJpaRepoEditService<AuthGroup, AuthGroupRepository>
        implements ConstraintValidator<UniqueAuthGroupName, String> {

    @Override
    public boolean isValid(String authGroupName, ConstraintValidatorContext context) {
        if (authGroupName == null) {
            return false;
        }
        String cleanedAuthGroupName = authGroupName.trim()
                .replaceAll(" +", " ")
                .toLowerCase();

        Specification<AuthGroup> spec = repository.notDeleted()
                .and(repository.nameIs(cleanedAuthGroupName));

        return !repository.exists(spec);
    }
}
