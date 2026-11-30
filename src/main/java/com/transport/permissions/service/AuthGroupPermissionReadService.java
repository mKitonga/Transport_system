package com.transport.permissions.service;

import com.transport.liby.service.BaseJpaRepoReadService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.entity.AuthGroupPermission;
import com.transport.permissions.entity.Permission;
import com.transport.permissions.form.FetchPermissionForm;
import com.transport.permissions.repository.AuthGroupPermissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthGroupPermissionReadService extends BaseJpaRepoReadService<AuthGroupPermission, AuthGroupPermissionRepository> {
    private AuthGroupReadService authGroupReadService;

    public Page<AuthGroupPermission> listAuthGroupPermissions(FetchPermissionForm form) {
        var authGroup = authGroupReadService.findByEntityId(form.getAuthGroupId());
        Specification<AuthGroupPermission> spec = repository.notDeleted()
                .and(repository.authGroupIdIn(List.of(authGroup)));
        return repository.findAll(spec, repository.defaultPageable(form));
    }

    public List<Permission> findPermissionsByAuthGroups(List<AuthGroup> authGroups) {
        if (authGroups == null || authGroups.isEmpty()) {
            return List.of();
        }
        Specification<AuthGroupPermission> spec = repository.notDeleted()
                .and(repository.authGroupIdIn(authGroups));
        List<AuthGroupPermission> authGroupPermissions = repository.findAll(spec);
        return authGroupPermissions.stream().map(AuthGroupPermission::getPermission).toList();
    }

    @Autowired
    public void setAuthGroupReadService(AuthGroupReadService service) {
        this.authGroupReadService = service;
    }
}
