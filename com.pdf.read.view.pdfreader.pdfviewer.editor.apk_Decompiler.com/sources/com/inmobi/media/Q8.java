package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Q8 implements InvocationHandler {
    public final D7 a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4412b;
    public final WeakReference c;

    public Q8(Context context, ImageView imageView, D7 d7) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(imageView, "imageView");
        C8255OooO0o0.OooOOO0(d7, "imageAsset");
        this.a = d7;
        this.f4412b = new WeakReference(context);
        this.c = new WeakReference(imageView);
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String str;
        HashMap hashMap = C5784d9.c;
        Objects.toString(method);
        if ("onError".equalsIgnoreCase(method != null ? method.getName() : null)) {
            Context context = (Context) this.f4412b.get();
            ImageView imageView = (ImageView) this.c.get();
            D7 d7 = this.a;
            if (!(context == null || imageView == null)) {
                String str2 = d7.p;
                if ("cross_button".equalsIgnoreCase(d7.f4341b)) {
                    if (str2 != null) {
                        int length = str2.length() - 1;
                        int i = 0;
                        boolean z = false;
                        while (i <= length) {
                            boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                            if (!z) {
                                if (!z2) {
                                    z = true;
                                } else {
                                    i++;
                                }
                            } else if (!z2) {
                                break;
                            } else {
                                length--;
                            }
                        }
                        str = C5857i7.a(length, 1, str2, i);
                    } else {
                        str = null;
                    }
                    if (str == null || str.length() == 0) {
                        N8.a(context, imageView);
                    }
                }
            }
            d7.a("error", C3038OoooO.OooO0oo("[ERRORCODE]", "603"), (C5902l7) null, (C5810f5) null);
        }
        return null;
    }
}
