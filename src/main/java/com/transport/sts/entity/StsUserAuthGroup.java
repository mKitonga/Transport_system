package com.transport.sts.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.transport.liby.entity.BaseJpaEntity;
import com.transport.permissions.entity.AuthGroup;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sts_user_auth_group", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"sts_user_id", "auth_group_id"})
})
@Getter
@Setter
public class StsUserAuthGroup extends BaseJpaEntity {

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sts_user_id")
    private StsUser stsUser;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_group_id")
    private AuthGroup authGroup;
}
