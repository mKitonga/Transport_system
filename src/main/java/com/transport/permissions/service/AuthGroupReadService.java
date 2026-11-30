package com.transport.permissions.service;

import com.transport.liby.service.BaseJpaRepoReadService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.form.FetchAuthGroupForm;
import com.transport.permissions.repository.AuthGroupRepository;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class AuthGroupReadService extends BaseJpaRepoReadService<AuthGroup, AuthGroupRepository> {

    public Page<AuthGroup> listGroups(FetchAuthGroupForm form) {
        Specification<AuthGroup> spec = repository.notDeleted();

        if (form.getQuery() != null && StringUtils.isNotBlank(form.getQuery())) {
            spec = spec.and(
                    repository.nameLike(form.getQuery())
                            .or(repository.descriptionLike(form.getQuery()))
            );
        }

        Pageable pageable = repository.defaultPageable(form);
        return repository.findAll(spec, pageable);
    }
}
