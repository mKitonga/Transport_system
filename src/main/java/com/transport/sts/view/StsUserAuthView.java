package com.transport.sts.view;

import com.transport.permissions.entity.AuthGroup;
import com.transport.permissions.entity.Permission;
import com.transport.permissions.view.AuthGroupView;
import com.transport.permissions.view.PermissionView;
import com.transport.sts.entity.StsUser;
import com.transport.user.view.UserView;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Getter
@Setter
public class StsUserAuthView extends UserView<StsUser> {
    private List<Permission> permissions;
    private List<AuthGroup> authGroups;

    public StsUserAuthView(StsUser entity) {
        super(entity);
    }

    public List<AuthGroupView> getAuthGroups() {
        List<AuthGroupView> views = new ArrayList<>();
        if (this.authGroups != null) {
            views = authGroups.stream().map(AuthGroupView::new).toList();
        }
        return views;
    }

    public List<PermissionView> getPermissions() {
        List<PermissionView> views = new ArrayList<>();
        if (this.permissions != null) {
            var sortedPerms = new ArrayList<>(this.permissions);
            sortedPerms.sort(Comparator.comparing(Permission::getPermissionName));
            views = sortedPerms.stream().map(PermissionView::new).toList();
        }
        return views;
    }
}
