package com.transport.permissions.form;

import com.transport.liby.form.SessionUserIdForm;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;

import java.util.Set;

@Getter
@Setter
public class AuthGroupEditForm extends SessionUserIdForm {

    @NotBlank(message = "error.empty.name")
    protected String name;

    @NotBlank(message = "error.invalid.description")
    private String description;

    @NotEmpty(message = "error.empty.permissions")
    private Set<String> permissionIds;

    public String getName() {
        if (name == null) {
            return null;
        }
        return StringUtils.capitalize(
                name.trim().replaceAll(" +", " ").toLowerCase()
        );
    }
}
