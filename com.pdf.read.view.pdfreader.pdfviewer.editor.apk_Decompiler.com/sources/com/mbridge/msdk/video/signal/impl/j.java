package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import com.mbridge.msdk.video.bt.component.d;
import com.mbridge.msdk.video.bt.module.MBridgeBTContainer;

public class j extends c {

    /* renamed from: b  reason: collision with root package name */
    private Activity f6234b;
    private MBridgeBTContainer c;

    public j(Activity activity, MBridgeBTContainer mBridgeBTContainer) {
        this.f6234b = activity;
        this.c = mBridgeBTContainer;
    }

    public void reactDeveloper(Object obj, String str) {
        super.reactDeveloper(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.c;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reactDeveloper(obj, str);
        }
    }

    public void reportUrls(Object obj, String str) {
        super.reportUrls(obj, str);
        MBridgeBTContainer mBridgeBTContainer = this.c;
        if (mBridgeBTContainer != null) {
            mBridgeBTContainer.reportUrls(obj, str);
        } else {
            d.c().c(obj, str);
        }
    }
}
