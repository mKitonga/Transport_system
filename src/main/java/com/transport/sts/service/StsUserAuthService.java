package com.transport.sts.service;

import com.transport.permissions.entity.Permission;
import com.transport.permissions.service.AuthGroupPermissionReadService;
import com.transport.sts.entity.StsUser;
import com.transport.sts.repository.StsUserRepository;
import com.transport.user.entity.UserStatus;
import com.transport.user.entity.UserType;
import com.transport.user.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StsUserAuthService extends UserAuthService<StsUser, StsUserRepository> {
    private StsUserAuthGroupReadService stsUserAuthGroupReadService;
    private AuthGroupPermissionReadService authGroupPermissionReadService;

    @Override
    public List<String> getUserPermissions(StsUser user) {
        List<String> permNames = List.of();
        if (user.getUserStatus() == UserStatus.ACTIVE) {
            var authGroups = stsUserAuthGroupReadService.findAuthGroupsByStsUser(user);
            var perms = authGroupPermissionReadService.findPermissionsByAuthGroups(authGroups);
            permNames = perms.stream().map(Permission::getPermissionName).toList();
        }
        return permNames;
    }

    @Override
    public UserType getUserType() {
        return UserType.STS_USER;
    }

    @Override
    protected StsUser getNewUser() {
        return new StsUser();
    }

    @Autowired
    public void setStsUserAuthGroupReadService(StsUserAuthGroupReadService service) {
        this.stsUserAuthGroupReadService = service;
    }

    @Autowired
    public void setAuthGroupPermissionReadService(AuthGroupPermissionReadService service) {
        this.authGroupPermissionReadService = service;
    }
}
