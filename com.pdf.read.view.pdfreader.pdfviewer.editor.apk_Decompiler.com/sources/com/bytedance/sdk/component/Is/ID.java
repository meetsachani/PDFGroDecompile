package com.bytedance.sdk.component.Is;

class ID extends Exception {
    int Is;

    public ID(int i) {
        this.Is = i;
    }

    public ID(int i, String str) {
        super(str);
        this.Is = i;
    }
}
