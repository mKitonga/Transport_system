package com.transport.sts.controller;

import com.transport.liby.service.Message;
import com.transport.liby.view.EntityApiResponse;
import com.transport.permissions.view.AuthGroupView;
import com.transport.sts.entity.StsUser;
import com.transport.sts.form.UpdateStsUserAuthGroupForm;
import com.transport.sts.service.StsUserAuthGroupReadService;
import com.transport.sts.service.StsUserEditService;
import com.transport.sts.view.StsUserAuthView;
import com.transport.user.service.StsUserReadService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;

import static com.transport.liby.service.SystemConfig.STS_USER_BASE_URL;

@RestController
@RequestMapping(STS_USER_BASE_URL + "/sts-users/auth-groups")
public class StsUserAuthGroupController {
    private StsUserEditService stsUserEditService;
    private StsUserReadService stsUserReadService;
    private StsUserAuthGroupReadService stsUserAuthGroupReadService;

    @PreAuthorize("hasAuthority('EDIT_STS_USER_AUTH_GROUP')")
    @PostMapping("edit/{stsUserId}")
    public EntityApiResponse<StsUserAuthView> updatePermissions(
            @PathVariable String stsUserId,
            @RequestBody @Valid UpdateStsUserAuthGroupForm form,
            Authentication auth,
            Locale locale) {
        form.setSessionUserId(auth.getName());
        StsUser stsUser = stsUserEditService.updateStsUserAuthGroups(form, stsUserId);

        return new EntityApiResponse<>(
                Message.get("user.permissions.update.success", locale),
                stsUserReadService.getStsUserAuthView(stsUser)
        );
    }

    @GetMapping("list/{stsUserId}")
    public EntityApiResponse<List<AuthGroupView>> list(@PathVariable String stsUserId) {
        var user = stsUserEditService.findByEntityId(stsUserId);
        var authGroups = stsUserAuthGroupReadService.findAuthGroupsByStsUser(user);
        var views = new HashSet<>(authGroups).stream().map(AuthGroupView::new).toList();
        return new EntityApiResponse<>(views);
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
    public void setStsUserAuthGroupReadService(StsUserAuthGroupReadService service) {
        this.stsUserAuthGroupReadService = service;
    }
}
