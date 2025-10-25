package com.community.jobapp.dto;

import jakarta.validation.constraints.NotBlank;

public class UserRequest {

    @NotBlank
    private String nickname;

    @NotBlank
    private String phone;

    @NotBlank
    private String city;

    private boolean verified;

    private boolean premiumMember;

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isPremiumMember() {
        return premiumMember;
    }

    public void setPremiumMember(boolean premiumMember) {
        this.premiumMember = premiumMember;
    }
}
