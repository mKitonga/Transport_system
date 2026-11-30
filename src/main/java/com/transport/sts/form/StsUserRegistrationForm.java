package com.transport.sts.form;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class StsUserRegistrationForm extends StsUserEditForm {
    private Set<String> authGroupIds;
}
