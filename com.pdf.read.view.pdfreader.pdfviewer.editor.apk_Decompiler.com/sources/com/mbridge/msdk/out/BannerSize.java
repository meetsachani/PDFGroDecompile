package com.mbridge.msdk.out;

import com.google.logging.type.LogSeverity;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.k0;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class BannerSize {
    public static final int DEV_SET_TYPE = 5;
    public static final int LARGE_TYPE = 1;
    public static final int MEDIUM_TYPE = 2;
    public static final int SMART_TYPE = 3;
    public static final int STANDARD_TYPE = 4;
    private int height;
    private int width;

    public BannerSize(int i, int i2, int i3) {
        if (i == 1) {
            this.height = 90;
            this.width = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else if (i == 2) {
            this.height = 250;
            this.width = LogSeverity.NOTICE_VALUE;
        } else if (i == 3) {
            setSmartMode();
        } else if (i == 4) {
            this.height = 50;
            this.width = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
        } else if (i == 5) {
            this.height = i3;
            this.width = i2;
        }
    }

    private void setSmartMode() {
        if (k0.m(c.m().d()) < 720) {
            this.height = 50;
            this.width = Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE;
            return;
        }
        this.height = 90;
        this.width = 728;
    }

    public int getHeight() {
        return this.height;
    }

    public int getWidth() {
        return this.width;
    }
}
