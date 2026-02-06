package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Kb {
    public static final Kb a = new Kb();

    /* renamed from: b  reason: collision with root package name */
    public static Context f4375b = null;
    public static String c = "";
    public static String d;
    public static final AtomicBoolean e = new AtomicBoolean();
    public static final C8218SJowARcXwM f = HISPj7KHQ7.Wja3o2vx62(Jb.a);
    public static boolean g;
    public static final ExecutorService h = Executors.newSingleThreadExecutor(new C5960p5("Kb"));
    public static int i;

    @Nullable
    public static final String b() {
        return d;
    }

    public static /* synthetic */ void c() {
    }

    @Nullable
    public static final Context d() {
        return f4375b;
    }

    public static /* synthetic */ void e() {
    }

    @NotNull
    public static final C5842h7 f() {
        return (C5842h7) f.getValue();
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void j() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r1 != null) goto L_0x001d;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String k() {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = c
            int r1 = r1.length()
            if (r1 != 0) goto L_0x004f
            android.content.Context r1 = f4375b
            if (r1 == 0) goto L_0x0015
            android.content.Context r1 = r1.getApplicationContext()     // Catch:{ Exception -> 0x0013 }
            goto L_0x0016
        L_0x0013:
            r1 = move-exception
            goto L_0x001f
        L_0x0015:
            r1 = 0
        L_0x0016:
            java.lang.String r1 = android.webkit.WebSettings.getDefaultUserAgent(r1)     // Catch:{ Exception -> 0x0013 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ Exception -> 0x0013 }
        L_0x001d:
            r0 = r1
            goto L_0x004d
        L_0x001f:
            com.inmobi.media.Uc r2 = new com.inmobi.media.Uc     // Catch:{ Uc -> 0x0029, Exception -> 0x004d }
            java.lang.String r1 = r1.getMessage()     // Catch:{ Uc -> 0x0029, Exception -> 0x004d }
            r2.<init>(r1)     // Catch:{ Uc -> 0x0029, Exception -> 0x004d }
            throw r2     // Catch:{ Uc -> 0x0029, Exception -> 0x004d }
        L_0x0029:
            r1 = move-exception
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r2 = new com.inmobi.media.d2
            r2.<init>(r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r2)
            java.lang.String r1 = "http.agent"
            java.lang.String r1 = java.lang.System.getProperty(r1)     // Catch:{ Exception -> 0x003f }
            if (r1 != 0) goto L_0x001d
            goto L_0x004d
        L_0x003f:
            r1 = move-exception
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r1 = com.inmobi.media.C5765c5.a(r1, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r1)
        L_0x004d:
            c = r0
        L_0x004f:
            java.lang.String r0 = c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Kb.k():java.lang.String");
    }

    public static /* synthetic */ void l() {
    }

    public static final boolean m() {
        return e.get();
    }

    public static /* synthetic */ void n() {
    }

    public static final boolean o() {
        return g;
    }

    public static /* synthetic */ void p() {
    }

    public static final boolean q() {
        return i == 2;
    }

    public static /* synthetic */ void r() {
    }

    public static final void u() {
        f4375b = null;
        d = null;
        i = 0;
    }

    public final void a(int i2) {
        i = i2;
    }

    @Nullable
    public final String h() {
        Context context = f4375b;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        return C5781d6.a(context, "coppa_store").a.getString("im_accid", (String) null);
    }

    public final int i() {
        return i;
    }

    public final void s() {
        d = null;
        f4375b = null;
        i = 3;
    }

    public final void t() {
        i = 2;
    }

    public static final void a(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, "runnable");
        h.submit(runnable);
    }

    public static final void b(boolean z) {
        g = z;
    }

    public static final void c(@Nullable Context context) {
        f4375b = context;
    }

    public static final void a(boolean z) {
        e.set(z);
        if (z) {
            f().b(new C5747b2(101, 6, (String) null));
        } else {
            f().b(new C5747b2(102, 6, (String) null));
        }
    }

    public static final boolean b(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "accountId");
        i = 1;
        f4375b = context.getApplicationContext();
        e.set(true);
        d = str;
        return true;
    }

    public static final void c(@Nullable String str) {
        d = str;
    }

    public final void a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            C6001s4.a(b(context));
        } catch (Exception unused) {
        }
    }

    @NotNull
    public final File b(@Nullable Context context) {
        return new File(context != null ? context.getFilesDir() : null, "im_cached_content");
    }

    public final void a() {
        Context context = f4375b;
        if (context != null) {
            File b2 = b(context);
            if (!b2.mkdir()) {
                b2.isDirectory();
            }
        }
    }

    public final void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "primaryAccountId");
        Context context = f4375b;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6.a(C5781d6.a(context, "coppa_store"), "im_accid", str, false, 4, (Object) null);
        }
    }

    public final boolean a(@Nullable Context context, @Nullable String str) {
        if (context == null || str == null) {
            return false;
        }
        context.getPackageManager();
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr == null) {
                return false;
            }
            for (String OooO0o : strArr) {
                if (C8255OooO0o0.OooO0o(OooO0o, str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static final void a(@Nullable Context context, @NotNull Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        C8255OooO0o0.OooOOO0(activityLifecycleCallbacks, "lifecycleCallbacks");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public final void a(@NotNull Context context, @NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    @NotNull
    public final File a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        a();
        File b2 = b(f4375b);
        int length = str.length() / 2;
        String substring = str.substring(0, length);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(String.valueOf(substring.hashCode() & Integer.MAX_VALUE));
        String substring2 = str.substring(length);
        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
        OooOO0O.append(substring2.hashCode() & Integer.MAX_VALUE);
        return new File(b2, OooOO0O.toString());
    }
}
