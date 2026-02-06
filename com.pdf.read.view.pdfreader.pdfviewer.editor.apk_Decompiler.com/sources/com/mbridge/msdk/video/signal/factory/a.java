package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.b;
import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.e;
import com.mbridge.msdk.video.signal.impl.h;
import com.mbridge.msdk.video.signal.j;

public class a implements IJSFactory {
    protected b a;

    /* renamed from: b  reason: collision with root package name */
    protected d f6230b;
    protected j c;
    protected g d;
    protected f e;
    protected i f;
    protected c g;

    public b getActivityProxy() {
        if (this.a == null) {
            this.a = new com.mbridge.msdk.video.signal.impl.b();
        }
        return this.a;
    }

    public i getIJSRewardVideoV1() {
        if (this.f == null) {
            this.f = new com.mbridge.msdk.video.signal.impl.g();
        }
        return this.f;
    }

    public c getJSBTModule() {
        if (this.g == null) {
            this.g = new com.mbridge.msdk.video.signal.impl.c();
        }
        return this.g;
    }

    public d getJSCommon() {
        if (this.f6230b == null) {
            this.f6230b = new com.mbridge.msdk.video.signal.impl.d();
        }
        return this.f6230b;
    }

    public f getJSContainerModule() {
        if (this.e == null) {
            this.e = new e();
        }
        return this.e;
    }

    public g getJSNotifyProxy() {
        if (this.d == null) {
            this.d = new com.mbridge.msdk.video.signal.impl.f();
        }
        return this.d;
    }

    public j getJSVideoModule() {
        if (this.c == null) {
            this.c = new h();
        }
        return this.c;
    }
}
