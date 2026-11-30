package com.transport.permissions.service;

import com.transport.liby.exception.CommonRuntimeException;
import com.transport.liby.exception.ExceptionType;
import com.transport.liby.form.RemarksForm;
import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.form.AuthGroupEditForm;
import com.transport.permissions.form.AuthGroupRegistrationForm;
import com.transport.permissions.repository.AuthGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthGroupEditService extends BaseJpaRepoEditService<AuthGroup, AuthGroupRepository> {
    private AuthGroupPermissionEditService authGroupPermissionEditService;
    private List<AuthGroupDeletionListener> authGroupDeletionListeners;

    public AuthGroup create(AuthGroupRegistrationForm form) {
        AuthGroup authGroup = new AuthGroup();
        authGroup.setName(form.getName());
        authGroup.setDescription(form.getDescription());
        authGroup.setEditable(true);
        authGroup.setCreatedByEntityId(form.getSessionUserId());

        authGroup = save(authGroup, form.getSessionUserId());

        authGroupPermissionEditService.registerAuthGroupPermissions(
                authGroup,
                List.copyOf(form.getPermissionIds()),
                form.getSessionUserId()
        );
        return authGroup;
    }

    public void delete(RemarksForm form, String authGroupId) {
        AuthGroup authGroup = findByEntityId(authGroupId);
        delete(authGroup, form.getSessionUserId());

        authGroupPermissionEditService.deleteAuthGroupGroupPermissionByAuthGroup(authGroup);
        if (authGroupDeletionListeners != null) {
            authGroupDeletionListeners.forEach(listener -> listener.onAuthGroupDeletion(authGroup));
        }
    }

    public AuthGroup edit(AuthGroupEditForm form, String authGroupId) {
        var spec = repository.notDeleted()
                .and(repository.nameIs(form.getName()))
                .and(repository.entityIdNot(authGroupId));

        boolean exists = repository.exists(spec);
        if (exists) {
            throw new CommonRuntimeException(ExceptionType.BAD_REQUEST, "error.duplicate.name");
        }

        AuthGroup authGroup = findByEntityId(authGroupId);
        authGroup.setName(form.getName());
        authGroup.setDescription(form.getDescription());
        authGroup = save(authGroup, form.getSessionUserId());

        authGroupPermissionEditService.deleteAuthGroupGroupPermissionByAuthGroup(authGroup);
        authGroupPermissionEditService.registerAuthGroupPermissions(
                authGroup,
                List.copyOf(form.getPermissionIds()),
                form.getSessionUserId()
        );
        return authGroup;
    }

    @Autowired
    public void setAuthGroupPermissionEditService(AuthGroupPermissionEditService service) {
        this.authGroupPermissionEditService = service;
    }

    @Autowired(required = false)
    public void setAuthGroupDeletionListeners(List<AuthGroupDeletionListener> listeners) {
        this.authGroupDeletionListeners = listeners;
    }
}
