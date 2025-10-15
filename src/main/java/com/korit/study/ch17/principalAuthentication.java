package com.korit.study.ch17;

public class principalAuthentication extends AbstractAuthentication{
    public principalAuthentication(User user) {
        super(user);

    }
    public boolean containsAuthority(String role){
        for(GrantedAuthority authority : getAuthorities()){
            if(authority.getAuthority().replaceAll("ROLL_","").equalsIgnoreCase(role))
            {return true;}// replaceAll 표준화 시킬때 사용 특정 문자열을 찾아서 공백으로 바꾸셈
        }
        return false;
    }


    @Override
    public void checkAuthority() {
        System.out.println("권한[");
        for(GrantedAuthority authority : getAuthorities()){
            System.out.println(authority.getAuthority()+" ");
        }
        System.out.println("]");

    }

    @Override
    public String getUsername() {
        return super.getUser().getUsername();
    }

    @Override
    public String getPassword() {
        return super.getUser().getPassword();
    }

    @Override
    public GrantedAuthority[] getAuthorities() {
        return new GrantedAuthority[0];
    }

    @Override
    public GrantedAuthority[] getAuthority() {
        GrantedAuthority [] authorities = new GrantedAuthority[super.getUser().getRoles().length];
        for(int i = 0; i < super.getUser().getRoles().length; i++){
            authorities[i] = new SimpleGrantedAuthority( super.getUser().getRoles()[i]);

        }
        return authorities;
    }
}
