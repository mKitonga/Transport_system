package com.transport.permissions.service;

import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.entity.AuthGroupPermission;
import com.transport.permissions.entity.Permission;
import com.transport.permissions.repository.AuthGroupPermissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthGroupPermissionEditService extends BaseJpaRepoEditService<AuthGroupPermission, AuthGroupPermissionRepository> {
    private PermissionReadService permissionReadService;

    public void registerAuthGroupPermissions(AuthGroup authGroup, List<String> permissionIds, String createdById) {
        List<Permission> perms = permissionReadService.findByIds(permissionIds);
        List<AuthGroupPermission> permGroups = new ArrayList<>();

        for (Permission perm : perms) {
            AuthGroupPermission authGrpPerm = new AuthGroupPermission();
            authGrpPerm.setAuthGroup(authGroup);
            authGrpPerm.setPermission(perm);
            authGrpPerm.setCreatedByEntityId(createdById);
            permGroups.add(authGrpPerm);
        }
        save(permGroups, createdById);
    }

    public void deleteAuthGroupGroupPermissionByAuthGroup(AuthGroup authGroup) {
        Specification<AuthGroupPermission> spec = repository.notDeleted()
                .and(repository.authGroupIdIn(List.of(authGroup)));
        List<AuthGroupPermission> existing = repository.findAll(spec);
        existing.forEach(p -> delete(p, "SYSTEM"));
    }

    @Autowired
    public void setPermissionReadService(PermissionReadService permissionReadService) {
        this.permissionReadService = permissionReadService;
    }
}
