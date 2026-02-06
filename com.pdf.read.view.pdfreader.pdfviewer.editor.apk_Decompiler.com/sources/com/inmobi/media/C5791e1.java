package com.inmobi.media;

import android.content.Context;
import com.facebook.login.R7N8DF4OVS;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: com.inmobi.media.e1  reason: case insensitive filesystem */
public abstract class C5791e1 {
    public static AppSetIdInfo a;

    static {
        b();
    }

    public static final void a(Function1 function1, Object obj) {
        C8255OooO0o0.OooOOO0(function1, "$tmp0");
        function1.invoke(obj);
    }

    public static void b() {
        Context d = Kb.d();
        if (d != null && a()) {
            AppSetIdClient client = AppSet.getClient(d);
            C8255OooO0o0.OooOO0o(client, "getClient(...)");
            Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
            C8255OooO0o0.OooOO0o(appSetIdInfo, "getAppSetIdInfo(...)");
            appSetIdInfo.addOnSuccessListener(new R7N8DF4OVS(C5776d1.a));
        }
    }

    public static boolean a() {
        try {
            C8256OooO0oO.Wja3o2vx62(AppSetIdInfo.class).getSimpleName();
            C8256OooO0oO.Wja3o2vx62(Task.class).getSimpleName();
            return true;
        } catch (NoClassDefFoundError unused) {
            return false;
        }
    }
}
