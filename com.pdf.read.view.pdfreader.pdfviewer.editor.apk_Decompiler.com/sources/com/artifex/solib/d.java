package com.artifex.solib;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.artifex.mupdf.fitz.Document;
import com.artifex.solib.r;

public class d extends k {

    /* renamed from: b  reason: collision with root package name */
    private static d f3671b;

    private d() {
    }

    public SOBitmap a(int i, int i2) {
        return new b(i, i2);
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public SODoc a(final String str, final l lVar, Context context) {
        final c cVar = new c(Looper.myLooper(), lVar, context);
        cVar.c();
        cVar.d().a((r.a) new r.a() {
            private boolean e = false;
            private boolean f = false;

            public void a() {
                Document c2 = c.c(str);
                if (c2 != null) {
                    this.e = true;
                    cVar.a(c2);
                    cVar.a(str);
                    if (c2.needsPassword()) {
                        this.f = true;
                    } else {
                        cVar.v();
                    }
                }
            }

            public void run() {
                if (!this.e) {
                    l lVar = lVar;
                    if (lVar != null) {
                        lVar.a(4, 0);
                    }
                } else if (this.f) {
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        lVar2.a(4096, 0);
                    }
                } else {
                    cVar.w();
                }
            }
        });
        return cVar;
    }

    public static d a(Activity activity) {
        if (f3671b == null) {
            Log.w("SOLib", "creating new SOLib");
            f3671b = new d();
            if (k.a == null) {
                k.a((Context) activity);
            }
        }
        return f3671b;
    }
}
