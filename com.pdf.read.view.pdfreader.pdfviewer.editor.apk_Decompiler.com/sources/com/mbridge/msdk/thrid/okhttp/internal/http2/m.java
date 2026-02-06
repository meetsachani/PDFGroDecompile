package com.mbridge.msdk.thrid.okhttp.internal.http2;

import java.util.Arrays;
import okhttp3.internal.http2.Settings;

public final class m {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f5964b = new int[10];

    public void a() {
        this.a = 0;
        Arrays.fill(this.f5964b, 0);
    }

    public int b() {
        if ((this.a & 2) != 0) {
            return this.f5964b[1];
        }
        return -1;
    }

    public int c(int i) {
        return (this.a & 32) != 0 ? this.f5964b[5] : i;
    }

    public boolean d(int i) {
        return ((1 << i) & this.a) != 0;
    }

    public int b(int i) {
        return (this.a & 16) != 0 ? this.f5964b[4] : i;
    }

    public int c() {
        return (this.a & 128) != 0 ? this.f5964b[7] : Settings.DEFAULT_INITIAL_WINDOW_SIZE;
    }

    public int d() {
        return Integer.bitCount(this.a);
    }

    public m a(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f5964b;
            if (i < iArr.length) {
                this.a = (1 << i) | this.a;
                iArr[i] = i2;
            }
        }
        return this;
    }

    public int a(int i) {
        return this.f5964b[i];
    }

    public void a(m mVar) {
        for (int i = 0; i < 10; i++) {
            if (mVar.d(i)) {
                a(i, mVar.a(i));
            }
        }
    }
}
