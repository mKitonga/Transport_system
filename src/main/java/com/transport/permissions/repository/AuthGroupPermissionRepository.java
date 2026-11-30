package com.transport.permissions.repository;

import com.transport.liby.repository.BaseJpaRepository;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.entity.AuthGroupPermission;
import org.springframework.data.jpa.domain.Specification;

import java.util.Collection;
import java.util.List;

public interface AuthGroupPermissionRepository extends BaseJpaRepository<AuthGroupPermission> {

    default Specification<AuthGroupPermission> authGroupIdIn(Collection<AuthGroup> authGroups) {
        return (root, cq, cb) -> root.get("authGroup").in(authGroups);
    }

    List<AuthGroupPermission> findByAuthGroup(AuthGroup authGroup);
}
