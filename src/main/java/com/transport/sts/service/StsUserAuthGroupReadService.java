package com.transport.sts.service;

import com.transport.liby.form.BaseFetchForm;
import com.transport.liby.service.BaseJpaRepoReadService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.service.AuthGroupReadService;
import com.transport.sts.entity.StsUser;
import com.transport.sts.entity.StsUserAuthGroup;
import com.transport.sts.repository.StsUserAuthGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StsUserAuthGroupReadService extends BaseJpaRepoReadService<StsUserAuthGroup, StsUserAuthGroupRepository> {
    private AuthGroupReadService authGroupReadService;

    public List<StsUserAuthGroup> findByStsUser(StsUser stsUser) {
        return repository.findByStsUser(stsUser);
    }

    public List<AuthGroup> findAuthGroupsByStsUser(StsUser stsUser) {
        var userGroups = findByStsUser(stsUser);
        return userGroups.stream().map(StsUserAuthGroup::getAuthGroup).toList();
    }

    public Page<StsUserAuthGroup> listByAuthGroup(BaseFetchForm form, String authGroupId) {
        var authGroup = authGroupReadService.findByEntityId(authGroupId);
        var pageable = repository.defaultPageable(form);
        return repository.findByAuthGroup(authGroup, pageable);
    }

    @Autowired
    public void setAuthGroupReadService(AuthGroupReadService service) {
        this.authGroupReadService = service;
    }
}
