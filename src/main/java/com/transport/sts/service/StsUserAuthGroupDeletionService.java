package com.transport.sts.service;

import com.transport.liby.service.BaseJpaRepoEditService;
import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.service.AuthGroupDeletionListener;
import com.transport.sts.entity.StsUserAuthGroup;
import com.transport.sts.repository.StsUserAuthGroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StsUserAuthGroupDeletionService
        extends BaseJpaRepoEditService<StsUserAuthGroup, StsUserAuthGroupRepository>
        implements AuthGroupDeletionListener {

    @Override
    public void onAuthGroupDeletion(AuthGroup authGroup) {
        List<StsUserAuthGroup> userAuthGroups = repository.findByAuthGroup(authGroup);
        userAuthGroups.forEach(item -> delete(item, "SYSTEM"));
    }
}
