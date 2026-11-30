package com.transport.permissions.form;

import com.transport.liby.form.BaseFetchForm;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FetchPermissionForm extends BaseFetchForm {
    private String authGroupId;
}
