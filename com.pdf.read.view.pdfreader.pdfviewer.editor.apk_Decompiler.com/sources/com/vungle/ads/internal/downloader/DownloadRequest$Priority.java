package com.vungle.ads.internal.downloader;

public enum DownloadRequest$Priority {
    CRITICAL(-2147483647),
    HIGHEST(0),
    HIGH(1),
    LOWEST(Integer.MAX_VALUE);
    
    private final int priority;

    private DownloadRequest$Priority(int i) {
        this.priority = i;
    }

    public final int getPriority() {
        return this.priority;
    }
}
