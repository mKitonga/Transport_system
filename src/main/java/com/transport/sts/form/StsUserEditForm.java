package com.transport.sts.form;

import com.transport.user.entity.UserType;
import com.transport.user.form.userEditForm;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StsUserEditForm extends userEditForm {

    public StsUserEditForm() {
        setUserType(UserType.STS_USER);
    }
}
