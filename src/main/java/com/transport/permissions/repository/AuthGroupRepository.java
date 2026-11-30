package com.transport.permissions.repository;

import com.transport.liby.repository.BaseJpaRepository;
import com.transport.permissions.entity.AuthGroup;
import org.springframework.data.jpa.domain.Specification;

public interface AuthGroupRepository extends BaseJpaRepository<AuthGroup> {

    default Specification<AuthGroup> nameIs(String name) {
        return (root, cq, cb) -> cb.equal(cb.lower(root.get("name")), name.toLowerCase());
    }

    default Specification<AuthGroup> nameLike(String query) {
        return (root, cq, cb) -> cb.like(cb.lower(root.get("name")), "%" + query.toLowerCase() + "%");
    }

    default Specification<AuthGroup> descriptionLike(String query) {
        return (root, cq, cb) -> cb.like(cb.lower(root.get("description")), "%" + query.toLowerCase() + "%");
    }
}
