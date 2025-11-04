package com.filehub.client.usermanagement.model;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class UserIpModel {

    String userEmail;

    String userIp;

}
