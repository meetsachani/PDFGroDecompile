package com.pgl.ssdk;

import android.content.Context;
import com.pgl.ssdk.ces.a;

public class o0 implements Runnable {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private int f6839b;
    private Object[] c;

    public o0(Context context, int i, Object[] objArr) {
        this.a = context;
        this.f6839b = i;
        this.c = objArr;
    }

    public void run() {
        try {
            if (this.f6839b == 222) {
                k0.a(this.a).a();
            }
            byte[] bArr = (byte[]) a.meta(this.f6839b, this.a, this.c);
            if (bArr != null && bArr.length > 0) {
                new p0(this.a, this.f6839b).a(1, 2, bArr);
            }
        } catch (Throwable unused) {
        }
    }
}
