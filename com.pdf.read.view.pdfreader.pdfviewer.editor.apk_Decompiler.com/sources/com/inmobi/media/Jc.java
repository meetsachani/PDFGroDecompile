package com.inmobi.media;

import com.facebook.appevents.Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

public final class Jc {
    public static final Jc a = new Jc();

    /* renamed from: b  reason: collision with root package name */
    public static T0 f4369b;

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005e A[Catch:{  }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void e() {
        /*
            android.content.Context r0 = com.inmobi.media.Kb.d()     // Catch:{  }
            if (r0 == 0) goto L_0x0067
            com.inmobi.media.T0 r1 = new com.inmobi.media.T0     // Catch:{  }
            r1.<init>()     // Catch:{  }
            java.lang.Class<com.google.android.gms.ads.identifier.AdvertisingIdClient> r2 = com.google.android.gms.ads.identifier.AdvertisingIdClient.class
            oOOO0O0O.oO0oOO0O.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.Wja3o2vx62(r2)     // Catch:{ Exception -> 0x0067 }
            r2.getSimpleName()     // Catch:{ Exception -> 0x0067 }
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r0 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r0)     // Catch:{  }
            java.lang.String r2 = "getAdvertisingIdInfo(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)     // Catch:{  }
            java.lang.String r2 = r0.getId()     // Catch:{  }
            r1.a((java.lang.String) r2)     // Catch:{  }
            boolean r0 = r0.isLimitAdTrackingEnabled()     // Catch:{  }
            r1.a((boolean) r0)     // Catch:{  }
            f4369b = r1     // Catch:{  }
            java.lang.Boolean r0 = com.inmobi.media.C5770ca.f4474b     // Catch:{  }
            if (r0 == 0) goto L_0x0036
            boolean r0 = r0.booleanValue()     // Catch:{  }
            goto L_0x005b
        L_0x0036:
            android.content.Context r0 = com.inmobi.media.Kb.d()     // Catch:{  }
            r1 = 0
            if (r0 == 0) goto L_0x0053
            java.util.concurrent.ConcurrentHashMap r2 = com.inmobi.media.C5796e6.f4488b     // Catch:{  }
            java.lang.String r2 = "user_info_store"
            com.inmobi.media.e6 r0 = com.inmobi.media.C5781d6.a(r0, r2)     // Catch:{  }
            java.lang.String r2 = "user_age_restricted"
            android.content.SharedPreferences r0 = r0.a     // Catch:{  }
            boolean r0 = r0.getBoolean(r2, r1)     // Catch:{  }
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch:{  }
            com.inmobi.media.C5770ca.f4474b = r0     // Catch:{  }
        L_0x0053:
            java.lang.Boolean r0 = com.inmobi.media.C5770ca.f4474b     // Catch:{  }
            if (r0 == 0) goto L_0x005c
            boolean r0 = r0.booleanValue()     // Catch:{  }
        L_0x005b:
            r1 = r0
        L_0x005c:
            if (r1 == 0) goto L_0x0067
            com.inmobi.media.T0 r0 = f4369b     // Catch:{  }
            if (r0 != 0) goto L_0x0063
            goto L_0x0067
        L_0x0063:
            r1 = 0
            r0.a((java.lang.String) r1)     // Catch:{  }
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Jc.e():void");
    }

    public static final void f() {
        e();
    }

    public final void a() {
        try {
            e();
            d();
        } catch (Exception unused) {
        }
    }

    @Nullable
    public final T0 b() {
        return f4369b;
    }

    @Nullable
    public final Boolean c() {
        T0 t0 = f4369b;
        if (t0 != null) {
            return t0.c();
        }
        return null;
    }

    public final void d() {
        String a2;
        try {
            T0 t0 = f4369b;
            if (t0 != null && (a2 = t0.a()) != null) {
                I6.a((byte) 2, "Jc", "Publisher device Id is ".concat(a2));
            }
        } catch (Exception unused) {
        }
    }

    public final void a(boolean z) {
        T0 t0 = f4369b;
        if (t0 != null) {
            if (z) {
                t0.a((String) null);
            } else if (t0.a() == null) {
                Kb.a((Runnable) new Wja3o2vx62(29));
            }
        }
    }
}
