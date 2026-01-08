package com.gmail.merikbest2015.userservice.constants;

public class PathConstants {
    public static final String API_V1 = "/api/v1";

    public static final String API_V1_AUTH = API_V1 + "/auth";
    public static final String API_V1_REGISTRATION = API_V1 + "/registration";
    public static final String API_V1_USERS = API_V1 + "/users";

    public static final String LOGIN = "/login";
    public static final String FORGOT_EMAIL = "/forgot/{email}";
    public static final String RESET = "/reset";
    public static final String CODE = "/{code}";
    public static final String RESET_CODE = RESET + CODE;
    public static final String ACTIVATE_CODE = "/activate" + CODE;
    public static final String EDIT_PASSWORD = "/edit/password";

    public static final String USER_BY_ID = "/{userId}";
    public static final String USER_ALL = "/all";
    public static final String INTERNAL = "/internal";
    public static final String BY_EMAIL = "/by-email";
    public static final String VALIDATE_TOKEN = "/validate-token";
}
