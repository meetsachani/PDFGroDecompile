package com.tiktok.util;

public enum TTConst$AutoEvents {
    InstallApp("InstallApp"),
    SecondDayRetention("2Dretention"),
    LaunchAPP("LaunchAPP");
    
    public String name;

    private TTConst$AutoEvents(String str) {
        this.name = str;
    }
}
