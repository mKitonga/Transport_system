package com.transport.permissions.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.transport.liby.entity.BaseJpaEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "auth_group_permission", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"auth_group_id", "permission_id"})
})
@Getter
@Setter
public class AuthGroupPermission extends BaseJpaEntity {

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auth_group_id")
    private AuthGroup authGroup;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_id")
    private Permission permission;
}
