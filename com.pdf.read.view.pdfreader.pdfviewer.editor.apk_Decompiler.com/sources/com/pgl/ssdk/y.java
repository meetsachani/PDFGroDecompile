package com.pgl.ssdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.input.InputManager;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import org.json.JSONException;
import org.json.JSONObject;

public class y {
    private static int a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static int f6847b = 0;
    private static int c = 0;
    private static int d = 0;
    private static int e = 0;
    private static int f = 0;
    private static boolean g = false;
    private static InputManager h;

    public static class a implements Runnable {
        final /* synthetic */ Context a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6848b;

        public a(Context context, int i) {
            this.a = context;
            this.f6848b = i;
        }

        public void run() {
            InputManager a2 = y.b(this.a);
            if (a2 != null) {
                InputDevice inputDevice = a2.getInputDevice(this.f6848b);
                y.h();
                if (inputDevice == null) {
                    y.b();
                    y.c();
                    y.c("nihc");
                } else if (inputDevice.isVirtual()) {
                    y.d();
                    y.e();
                    y.c("vihc");
                } else if (Build.VERSION.SDK_INT >= 29 && inputDevice.isExternal()) {
                    y.f();
                    y.g();
                    y.c("eihc");
                }
            }
        }
    }

    public static /* synthetic */ int b() {
        int i = c;
        c = i + 1;
        return i;
    }

    public static /* synthetic */ int c() {
        int i = f;
        f = i + 1;
        return i;
    }

    public static /* synthetic */ int d() {
        int i = a;
        a = i + 1;
        return i;
    }

    public static /* synthetic */ int e() {
        int i = d;
        d = i + 1;
        return i;
    }

    public static /* synthetic */ int f() {
        int i = f6847b;
        f6847b = i + 1;
        return i;
    }

    public static /* synthetic */ int g() {
        int i = e;
        e = i + 1;
        return i;
    }

    /* access modifiers changed from: private */
    public static void h() {
        if (!g) {
            try {
                SharedPreferences a2 = x0.a(z.b());
                if (a2 != null) {
                    f = a2.getInt("nihc", 0);
                    e = a2.getInt("eihc", 0);
                    d = a2.getInt("vihc", 0);
                    g = true;
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int b(java.lang.String r2) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            r1 = -1
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            h()
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case 100415: goto L_0x004e;
                case 109064: goto L_0x0043;
                case 116752: goto L_0x0038;
                case 3113119: goto L_0x002d;
                case 3381238: goto L_0x0022;
                case 3619566: goto L_0x0017;
                default: goto L_0x0015;
            }
        L_0x0015:
            r2 = r1
            goto L_0x0058
        L_0x0017:
            java.lang.String r0 = "vihc"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0020
            goto L_0x0015
        L_0x0020:
            r2 = 5
            goto L_0x0058
        L_0x0022:
            java.lang.String r0 = "nihc"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x002b
            goto L_0x0015
        L_0x002b:
            r2 = 4
            goto L_0x0058
        L_0x002d:
            java.lang.String r0 = "eihc"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0036
            goto L_0x0015
        L_0x0036:
            r2 = 3
            goto L_0x0058
        L_0x0038:
            java.lang.String r0 = "vic"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0041
            goto L_0x0015
        L_0x0041:
            r2 = 2
            goto L_0x0058
        L_0x0043:
            java.lang.String r0 = "nic"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x004c
            goto L_0x0015
        L_0x004c:
            r2 = 1
            goto L_0x0058
        L_0x004e:
            java.lang.String r0 = "eic"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L_0x0057
            goto L_0x0015
        L_0x0057:
            r2 = 0
        L_0x0058:
            switch(r2) {
                case 0: goto L_0x006b;
                case 1: goto L_0x0068;
                case 2: goto L_0x0065;
                case 3: goto L_0x0062;
                case 4: goto L_0x005f;
                case 5: goto L_0x005c;
                default: goto L_0x005b;
            }
        L_0x005b:
            return r1
        L_0x005c:
            int r2 = d
            return r2
        L_0x005f:
            int r2 = f
            return r2
        L_0x0062:
            int r2 = e
            return r2
        L_0x0065:
            int r2 = a
            return r2
        L_0x0068:
            int r2 = c
            return r2
        L_0x006b:
            int r2 = f6847b
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.y.b(java.lang.String):int");
    }

    /* access modifiers changed from: private */
    public static void c(String str) {
        try {
            SharedPreferences a2 = x0.a(z.b());
            if (a2 != null) {
                a2.edit().putInt(str, a2.getInt(str, 0) + 1).apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(MotionEvent motionEvent, Context context) {
        if (motionEvent != null && context != null) {
            if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
                r0.b(new a(context, motionEvent.getDeviceId()));
            }
        }
    }

    public static void a(JSONObject jSONObject) {
        h();
        try {
            jSONObject.put("vihc", d);
            jSONObject.put("eihc", e);
            jSONObject.put("nihc", f);
            jSONObject.put("vic", a);
            jSONObject.put("nic", c);
            jSONObject.put("eic", f6847b);
        } catch (JSONException unused) {
        }
    }

    /* access modifiers changed from: private */
    public static InputManager b(Context context) {
        if (h == null) {
            h = (InputManager) context.getSystemService("input");
        }
        return h;
    }
}
