package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import com.pgl.ssdk.ces.a;
import com.pgl.ssdk.ces.b;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public class f1 {
    public static int a = 504;

    /* renamed from: b  reason: collision with root package name */
    public static String f6830b = null;
    public static String c = "";
    static boolean d;
    private static long e;
    private static Context f;

    public static void a(Context context, String str) {
        if (f == null) {
            f = context;
        }
        int i = a;
        if (i != 102 && i != 202 && i != 200) {
            e = System.currentTimeMillis();
            d = false;
            f6830b = str;
            a = 102;
            r0.b(new o0(context, Sdk$SDKError.Reason.MRAID_ERROR_VALUE, (Object[]) null));
        }
    }

    public static void b() {
        Context context = f;
        if (context != null) {
            r0.b(new o0(context, Sdk$SDKError.Reason.MRAID_ERROR_VALUE, (Object[]) null));
            a = 102;
            b.h().a();
            z.a();
        }
    }

    public static synchronized String a() {
        String str;
        synchronized (f1.class) {
            try {
                if (TextUtils.isEmpty(c)) {
                    c = (String) a.meta(303, f, (Object) null);
                }
                str = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public static synchronized Object a(byte[] bArr) {
        synchronized (f1.class) {
            if (bArr == null) {
                return null;
            }
            Object meta = a.meta(Sdk$SDKError.Reason.INVALID_IFA_STATUS_VALUE, f, bArr);
            return meta;
        }
    }
}
