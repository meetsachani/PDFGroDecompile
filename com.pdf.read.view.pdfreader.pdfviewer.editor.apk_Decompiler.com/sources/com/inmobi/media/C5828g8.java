package com.inmobi.media;

import android.media.MediaPlayer;
import kotlin.Unit;

/* renamed from: com.inmobi.media.g8  reason: case insensitive filesystem */
public final class C5828g8 extends MediaPlayer {
    public static final Object d = new Object();
    public static C5828g8 e;
    public static int f;
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f4500b;
    public C5828g8 c;

    public final void a() {
        if (3 != this.a) {
            synchronized (d) {
                try {
                    int i = f;
                    if (i < 5) {
                        this.c = e;
                        e = this;
                        f = i + 1;
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
