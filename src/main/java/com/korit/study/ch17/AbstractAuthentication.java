package com.korit.study.ch17;

public abstract class AbstractAuthentication implements UserDetails{
 //바보 멍청이자리
    private User user;
    public AbstractAuthentication(){}


    public User getUser() {
        return user;
    }

    public AbstractAuthentication(User user){
        this.user = user;
    }
    public void auth(){
        System.out.println("인증을 합니다");
    }
    public abstract void checkAuthority();


    public abstract GrantedAuthority[] getAuthority();
}
