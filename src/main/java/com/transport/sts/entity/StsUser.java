package com.transport.sts.entity;

import com.transport.User.entity.User;
import com.transport.user.entity.UserType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "sts_users")
@Getter
@Setter
public class StsUser extends User {

    public StsUser() {
        setUserType(UserType.STS_USER);
    }

    @Override
    public UserType getUserType() {
        return UserType.STS_USER;
    }

    @Override
    public String getUserTypeStr() {
        return "STS User";
    }
}
