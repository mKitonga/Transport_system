package com.transport.sts.repository;

import com.transport.liby.repository.BaseJpaRepository;
import com.transport.permissions.entity.AuthGroup;
import com.transport.sts.entity.StsUser;
import com.transport.sts.entity.StsUserAuthGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StsUserAuthGroupRepository extends BaseJpaRepository<StsUserAuthGroup> {

    List<StsUserAuthGroup> findByStsUser(StsUser stsUser);

    List<StsUserAuthGroup> findByAuthGroup(AuthGroup authGroup);

    Page<StsUserAuthGroup> findByAuthGroup(AuthGroup authGroup, Pageable pageable);
}
