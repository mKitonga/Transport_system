package com.transport.permissions.validator;

import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.repository.AuthGroupRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.stereotype.Service;

@Service
public class AuthGroupIsEditableValidator extends BaseJpaRepoEditService<AuthGroup, AuthGroupRepository>
        implements ConstraintValidator<AuthGroupIsEditable, String> {

    @Override
    public boolean isValid(String id, ConstraintValidatorContext context) {
        if (id == null) {
            return false;
        }
        return findByEntityId(id).isEditable();
    }
}
