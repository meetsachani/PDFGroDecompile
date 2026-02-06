package com.tiktok;

public enum TikTokBusinessSdk$LogLevel {
    NONE,
    INFO,
    WARN,
    DEBUG;

    public boolean log() {
        return this != NONE;
    }
}
