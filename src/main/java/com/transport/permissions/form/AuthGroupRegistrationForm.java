package com.transport.permissions.form;

import com.transport.permissions.validator.UniqueAuthGroupName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthGroupRegistrationForm extends AuthGroupEditForm {

    @UniqueAuthGroupName(message = "error.duplicate.name")
    @Override
    public String getName() {
        return super.getName();
    }
}
