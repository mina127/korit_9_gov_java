package com.korit.study.ch17;

import java.security.Principal;

public class AuthenticationMain {


    public static void main(String[] args) {
        String [] roles = {"ROLE_USER","ROLE_ADMIN"};
        User user = new User("test","1234",roles);
        principalAuthentication principal = new principalAuthentication(user);
        principal.checkAuthority();
        System.out.println(principal.containsAuthority("admin2"));
    }
}
