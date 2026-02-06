package com.inmobi.media;

import java.io.File;

public final class J3 {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f4368b;
    public boolean c;
    public I3 d;
    public final /* synthetic */ L3 e;

    public J3(L3 l3, String str) {
        this.e = l3;
        this.a = str;
        this.f4368b = new long[l3.h];
    }

    public final File a(int i) {
        File file = this.e.a;
        return new File(file, this.a + "." + i);
    }

    public final File b(int i) {
        File file = this.e.a;
        return new File(file, this.a + "." + i + ".tmp");
    }
}
