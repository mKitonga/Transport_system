package com.transport.sts.service;

import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.service.AuthGroupReadService;
import com.transport.sts.entity.StsUser;
import com.transport.sts.entity.StsUserAuthGroup;
import com.transport.sts.repository.StsUserAuthGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class StsUserAuthGroupEditService extends BaseJpaRepoEditService<StsUserAuthGroup, StsUserAuthGroupRepository> {
    private AuthGroupReadService authGroupReadService;

    public void registerUserToAuthGroup(StsUser stsUser, Set<String> authGroupIds, String createdById) {
        var previousAuthGroups = repository.findByStsUser(stsUser);
        previousAuthGroups.forEach(item -> delete(item, createdById));

        if (authGroupIds != null && !authGroupIds.isEmpty()) {
            addUserToAuthGroup(stsUser, authGroupIds, createdById);
        }
    }

    private List<AuthGroup> addUserToAuthGroup(StsUser stsUser, Set<String> authGroupIds, String createdById) {
        var authGroups = authGroupReadService.findByIds(new ArrayList<>(authGroupIds));
        List<StsUserAuthGroup> userAuthGroups = new ArrayList<>();
        for (AuthGroup authGroup : authGroups) {
            StsUserAuthGroup userAuthGroup = new StsUserAuthGroup();
            userAuthGroup.setStsUser(stsUser);
            userAuthGroup.setAuthGroup(authGroup);
            userAuthGroup.setCreatedByEntityId(createdById);
            userAuthGroups.add(userAuthGroup);
        }
        save(userAuthGroups, createdById);
        return authGroups;
    }

    @Autowired
    public void setAuthGroupReadService(AuthGroupReadService service) {
        this.authGroupReadService = service;
    }
}
