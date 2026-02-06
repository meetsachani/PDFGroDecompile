package com.bytedance.sdk.component.Da;

public abstract class Da implements Comparable<Da>, Runnable {
    private int Is = 5;
    private String vDE;

    public Da(String str, int i) {
        this.Is = i == 0 ? 5 : i;
        this.vDE = str;
    }

    public String getName() {
        return this.vDE;
    }

    public int getPriority() {
        return this.Is;
    }

    public void setPriority(int i) {
        this.Is = i;
    }

    public int compareTo(Da da) {
        if (getPriority() < da.getPriority()) {
            return 1;
        }
        return getPriority() >= da.getPriority() ? -1 : 0;
    }

    public Da(String str) {
        this.vDE = str;
    }
}
