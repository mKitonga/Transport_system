package com.transport.permissions.service;

import com.transport.permissions.entity.AuthGroup;

public interface AuthGroupDeletionListener {
    void onAuthGroupDeletion(AuthGroup authGroup);
}
