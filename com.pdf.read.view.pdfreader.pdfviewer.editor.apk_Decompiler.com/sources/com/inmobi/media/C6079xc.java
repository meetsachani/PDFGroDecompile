package com.inmobi.media;

import java.util.TimerTask;

/* renamed from: com.inmobi.media.xc  reason: case insensitive filesystem */
public final class C6079xc extends TimerTask {
    public final /* synthetic */ C6093yc a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ byte f4591b;

    public C6079xc(C6093yc ycVar, byte b2) {
        this.a = ycVar;
        this.f4591b = b2;
    }

    public final void run() {
        this.a.a(this.f4591b);
    }
}
