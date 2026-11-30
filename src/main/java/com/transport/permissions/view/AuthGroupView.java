package com.transport.permissions.view;

import com.transport.liby.view.BaseView;
import com.transport.permissions.entity.AuthGroup;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AuthGroupView extends BaseView<AuthGroup> {

    public AuthGroupView(AuthGroup entity) {
        super(entity);
    }

    public String getName() {
        return entity.getName();
    }

    public String getDescription() {
        return entity.getDescription();
    }

    public boolean getIsEditable() {
        return entity.isEditable();
    }

    public Integer getPermissionsCount() {
        if (entity.getAuthGroupPermissions() != null) {
            return entity.getAuthGroupPermissions().size();
        }
        return 0;
    }

    public List<PermissionView> getPermissions() {
        List<PermissionView> permViews = List.of();
        if (entity.getAuthGroupPermissions() != null) {
            var grpPerms = new ArrayList<>(entity.getAuthGroupPermissions());
            grpPerms.sort(Comparator.comparing(o -> o.getPermission().getPermissionName()));

            permViews = grpPerms.stream()
                    .map(grpPerm -> new PermissionView(grpPerm.getPermission()))
                    .toList();
        }
        return permViews;
    }
}
