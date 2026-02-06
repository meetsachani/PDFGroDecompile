package com.inmobi.media;

import android.util.SparseArray;
import kotlin.enums.HISPj7KHQ7;

public enum B1 {
    d("UNKNOWN"),
    e("PLAYING");
    

    /* renamed from: b  reason: collision with root package name */
    public static final A1 f4332b = null;
    public static final SparseArray c = null;
    public final int a;

    static {
        int i;
        B1[] b1Arr;
        HISPj7KHQ7.HISPj7KHQ7(b1Arr);
        f4332b = new A1();
        c = new SparseArray();
        for (B1 b1 : values()) {
            c.put(b1.a, b1);
        }
    }

    /* access modifiers changed from: public */
    B1(String str) {
        this.a = r2;
    }
}
