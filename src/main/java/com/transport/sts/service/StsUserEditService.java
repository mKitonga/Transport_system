package com.transport.sts.service;

import com.transport.liby.exception.CommonRuntimeException;
import com.transport.liby.exception.ExceptionType;
import com.transport.liby.form.RemarksForm;
import com.transport.sts.entity.StsUser;
import com.transport.sts.form.StsUserEditForm;
import com.transport.sts.form.StsUserRegistrationForm;
import com.transport.sts.form.UpdateStsUserAuthGroupForm;
import com.transport.sts.repository.StsUserRepository;
import com.transport.user.service.BaseUserEditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StsUserEditService extends BaseUserEditService<StsUser, StsUserRepository> {
    private StsUserAuthGroupEditService stsUserAuthGroupEditService;

    public StsUser register(StsUserRegistrationForm form) {
        var user = super.register(form);
        if (form.getAuthGroupIds() != null && !form.getAuthGroupIds().isEmpty()) {
            stsUserAuthGroupEditService.registerUserToAuthGroup(user, form.getAuthGroupIds(), form.getSessionUserId());
        }
        return user;
    }

    public StsUser updateStsUserAuthGroups(UpdateStsUserAuthGroupForm form, String stsUserId) {
        StsUser userToUpdate = findByEntityId(stsUserId);
        if (stsUserId.equals(form.getSessionUserId())) {
            throw new CommonRuntimeException(ExceptionType.FORBIDDEN, "error.operation.not.allowed");
        }
        if (!userToUpdate.isActive()) {
            throw new CommonRuntimeException(ExceptionType.BAD_REQUEST, "error.user.not.active");
        }
        stsUserAuthGroupEditService.registerUserToAuthGroup(userToUpdate, form.getAuthGroupIds(), form.getSessionUserId());
        return userToUpdate;
    }

    public StsUser edit(String stsUserId, StsUserEditForm form) {
        return super.edit(stsUserId, form);
    }

    public StsUser suspend(String userId, RemarksForm form) {
        if (userId.equals(form.getSessionUserId())) {
            throw new CommonRuntimeException(ExceptionType.FORBIDDEN, "error.operation.not.allowed");
        }
        return super.suspend(userId, form);
    }

    public StsUser activate(String userId, RemarksForm form) {
        return super.activate(userId, form);
    }

    @Override
    protected StsUser getNewUser() {
        return new StsUser();
    }

    @Autowired
    public void setStsUserAuthGroupEditService(StsUserAuthGroupEditService service) {
        this.stsUserAuthGroupEditService = service;
    }
}
