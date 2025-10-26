package com.filehub.client;

import com.filehub.client.usermanagement.model.UserIpModel;
import com.filehub.client.usermanagement.service.UserService;
import jakarta.persistence.Column;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

public class FMConstants {


    public static final String SERVER_IP = "http://192.168.77.85";
    public static final String SERVER_URL = "http://192.168.77.85:8082";
    public static final String SERVER_PORT = "8081";
    public static final String DOWNLOAD_PATH = "E:\\Downloads\\";

    public static final String SUCCESS = "Success";

    //ERRORS
    public static final String NO_USER_FOUND = "No user found";
    public static final String INTERNAL_SERVER_ERROR = "Internal server error";

}
