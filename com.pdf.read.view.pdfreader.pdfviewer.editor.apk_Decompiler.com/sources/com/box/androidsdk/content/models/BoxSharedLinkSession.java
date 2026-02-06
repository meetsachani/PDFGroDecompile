package com.box.androidsdk.content.models;

public class BoxSharedLinkSession extends BoxSession {
    String mPassword;
    String mSharedLink;

    public String w() {
        return this.mSharedLink;
    }

    public String x() {
        return this.mPassword;
    }
}
