package com.transport.sts.form;

import com.transport.liby.form.SessionUserIdForm;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class UpdateStsUserAuthGroupForm extends SessionUserIdForm {
    private Set<String> authGroupIds;
}
