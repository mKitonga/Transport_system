package com.transport.sts.controller;

import com.transport.liby.form.RemarksForm;
import com.transport.liby.service.Message;
import com.transport.liby.view.EntityApiResponse;
import com.transport.liby.view.PagedEntityApiResponse;
import com.transport.sts.entity.StsUser;
import com.transport.sts.form.StsUserEditForm;
import com.transport.sts.form.StsUserFetchForm;
import com.transport.sts.form.StsUserRegistrationForm;
import com.transport.sts.service.StsUserAuthGroupReadService;
import com.transport.sts.service.StsUserEditService;
import com.transport.sts.validator.RequiredStsUserStatus;
import com.transport.sts.view.StsUserAuthView;
import com.transport.user.entity.UserStatus;
import com.transport.user.service.StsUserReadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

import static com.transport.liby.service.SystemConfig.STS_USER_BASE_URL;

@RestController
@RequestMapping(STS_USER_BASE_URL + "/sts-users")
@Validated
public class StsUserManagementController {
    private StsUserEditService stsUserEditService;
    private StsUserReadService stsUserReadService;
    private StsUserAuthGroupReadService stsUserAuthGroupReadService;

    @PreAuthorize("hasAuthority('REGISTER_STS_USER')")
    @PostMapping("register")
    public EntityApiResponse<StsUserAuthView> register(
            @RequestBody @Valid StsUserRegistrationForm form,
            Authentication auth,
            Locale locale) {
        form.setSessionUserId(auth.getName());
        StsUser stsUser = stsUserEditService.register(form);
        return new EntityApiResponse<>(
                Message.get("user.registration.success", locale),
                stsUserReadService.getStsUserAuthView(stsUser)
        );
    }

    @PreAuthorize("hasAuthority('EDIT_STS_USER')")
    @PostMapping("edit/{stsUserId}")
    public EntityApiResponse<StsUserAuthView> edit(
            @PathVariable String stsUserId,
            @RequestBody @Valid StsUserEditForm form,
            Authentication auth,
            Locale locale) {
        form.setSessionUserId(auth.getName());
        StsUser stsUser = stsUserEditService.edit(stsUserId, form);
        return new EntityApiResponse<>(
                Message.get("user.edit.success", locale),
                stsUserReadService.getStsUserAuthView(stsUser)
        );
    }

    @PreAuthorize("hasAuthority('SUSPEND_STS_USER')")
    @PostMapping("suspend/{stsUserId}")
    public EntityApiResponse<StsUserAuthView> suspend(
            @PathVariable
            @RequiredStsUserStatus(
                    statuses = {UserStatus.ACTIVE},
                    message = "error.user.not.active"
            )
            String stsUserId,
            @RequestBody @Valid RemarksForm form,
            Authentication auth,
            Locale locale) {
        form.setSessionUserId(auth.getName());
        StsUser user = stsUserEditService.suspend(stsUserId, form);
        return new EntityApiResponse<>(
                Message.get("user.suspension.success", locale),
                stsUserReadService.getStsUserAuthView(user)
        );
    }

    @PreAuthorize("hasAuthority('ACTIVATE_STS_USER')")
    @PostMapping("activate/{id}")
    public EntityApiResponse<StsUserAuthView> activate(
            @PathVariable("id")
            @RequiredStsUserStatus(
                    statuses = {UserStatus.PENDING_APPROVAL, UserStatus.SUSPENDED},
                    message = "error.operation.not.allowed"
            )
            String stsUserId,
            @RequestBody @Valid RemarksForm form,
            Authentication auth,
            Locale locale) {
        form.setSessionUserId(auth.getName());
        StsUser user = stsUserEditService.activate(stsUserId, form);
        return new EntityApiResponse<>(
                Message.get("user.activation.success", locale),
                stsUserReadService.getStsUserAuthView(user)
        );
    }

    @PreAuthorize("hasAuthority('VIEW_STS_USER')")
    @GetMapping("list")
    public PagedEntityApiResponse<StsUserAuthView> listUsers(
            @RequestParam(value = "query", required = false) String query,
            @RequestParam(value = "status", required = false) UserStatus status,
            @RequestParam(value = "pageNum", required = false, defaultValue = "0") Integer pageNum,
            @RequestParam(value = "pageSize", required = false, defaultValue = "100") Integer pageSize) {

        var form = new StsUserFetchForm();
        form.setQuery(query);
        form.setUserStatus(status);
        form.setPageNum(pageNum);
        form.setPageSize(pageSize);

        Page<StsUser> page = stsUserReadService.listUsers(form);
        var views = page.stream()
                .map(stsUserReadService::getStsUserAuthView)
                .toList();

        return new PagedEntityApiResponse<>(page, views);
    }

    @GetMapping(value = "list", params = {"authGroupId"})
    public PagedEntityApiResponse<StsUserAuthView> listUsersByAuthGroup(
            @RequestParam(value = "authGroupId") String authGroupId,
            @RequestParam(value = "pageNum", required = false, defaultValue = "0") Integer pageNum,
            @RequestParam(value = "pageSize", required = false, defaultValue = "100") Integer pageSize) {

        var form = new com.transport.liby.form.BaseFetchForm();
        form.setPageNum(pageNum);
        form.setPageSize(pageSize);

        var page = stsUserAuthGroupReadService.listByAuthGroup(form, authGroupId);
        var views = page.stream()
                .map(userAuthGrp -> stsUserReadService.getStsUserAuthView(userAuthGrp.getStsUser()))
                .toList();

        return new PagedEntityApiResponse<>(page, views);
    }

    @GetMapping("fetch")
    public EntityApiResponse<StsUserAuthView> fetch(@RequestParam(value = "id") String userEntityId) {
        StsUser user = stsUserEditService.findByEntityId(userEntityId);
        return new EntityApiResponse<>(stsUserReadService.getStsUserAuthView(user));
    }

    @Autowired
    public void setStsUserEditService(StsUserEditService stsUserEditService) {
        this.stsUserEditService = stsUserEditService;
    }

    @Autowired
    public void setStsUserReadService(StsUserReadService stsUserReadService) {
        this.stsUserReadService = stsUserReadService;
    }

    @Autowired
    public void setStsUserAuthGroupReadService(StsUserAuthGroupReadService stsUserAuthGroupReadService) {
        this.stsUserAuthGroupReadService = stsUserAuthGroupReadService;
    }
}
