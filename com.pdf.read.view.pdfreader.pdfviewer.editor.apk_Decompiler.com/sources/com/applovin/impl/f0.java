package com.applovin.impl;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.applovin.impl.adview.AppLovinWebViewBase;
import com.applovin.impl.sdk.o;
import java.util.concurrent.atomic.AtomicReference;

public abstract class f0 extends AppLovinWebViewBase {

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f3306b;
    private final AtomicReference a = new AtomicReference();

    public f0(Context context) {
        super(context);
        if (f3306b == null) {
            try {
                WebView.class.getDeclaredMethod("onTouchEvent", new Class[]{MotionEvent.class});
                f3306b = Boolean.TRUE;
            } catch (NoSuchMethodException unused) {
                o.h("AppLovinSdk", "WebView.onTouchEvent() not implemented");
                f3306b = Boolean.FALSE;
            }
        }
    }

    public boolean a() {
        return this.a.get() != null;
    }

    public MotionEvent getAndClearLastClickEvent() {
        return (MotionEvent) this.a.getAndSet((Object) null);
    }

    public MotionEvent getLastClickEvent() {
        return (MotionEvent) this.a.get();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.a.set(MotionEvent.obtain(motionEvent));
        if (f3306b.booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }
}
