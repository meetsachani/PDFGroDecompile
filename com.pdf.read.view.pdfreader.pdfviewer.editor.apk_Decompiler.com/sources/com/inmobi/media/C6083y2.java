package com.inmobi.media;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.webkit.WebResourceResponse;
import android.widget.RelativeLayout;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.InputStream;
import java.util.Map;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import org.json.JSONArray;
import org.slf4j.Marker;

/* renamed from: com.inmobi.media.y2  reason: case insensitive filesystem */
public abstract class C6083y2 {
    public static final boolean a(String str) {
        return str != null && str.length() > 0;
    }

    public static final int b(float f) {
        try {
            return C8275HISPj7KHQ7.OoooOO0(f);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final int c(float f) {
        try {
            return (int) (f / N3.b());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final boolean a(JSONArray jSONArray) {
        C8255OooO0o0.OooOOO0(jSONArray, "<this>");
        return jSONArray.length() == 0;
    }

    public static final int a(int i) {
        try {
            return (int) (((float) i) / N3.b());
        } catch (Exception unused) {
            return i;
        }
    }

    public static final float a(float f) {
        return ((float) C8275HISPj7KHQ7.OoooOO0(f * 10.0f)) / 10.0f;
    }

    public static final Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(intentFilter, "filter");
        if (E3.a.B()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002f A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(android.content.Context r3) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            com.inmobi.media.E3 r0 = com.inmobi.media.E3.a
            boolean r0 = r0.D()
            r1 = 0
            if (r0 == 0) goto L_0x0030
            android.content.pm.PackageManager r0 = r3.getPackageManager()     // Catch:{ Exception -> 0x002a }
            java.lang.String r3 = r3.getPackageName()     // Catch:{ Exception -> 0x002a }
            android.content.pm.PackageManager$PackageInfoFlags r2 = android.content.pm.PackageManager.PackageInfoFlags.of(0)     // Catch:{ Exception -> 0x002a }
            android.content.pm.PackageInfo r3 = r0.getPackageInfo(r3, r2)     // Catch:{ Exception -> 0x002a }
            java.lang.String r0 = "getPackageInfo(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r0)     // Catch:{ Exception -> 0x002a }
            android.content.pm.ApplicationInfo r3 = r3.applicationInfo     // Catch:{ Exception -> 0x002a }
            if (r3 == 0) goto L_0x002a
            int r3 = r3.targetSdkVersion     // Catch:{ Exception -> 0x002a }
            goto L_0x002b
        L_0x002a:
            r3 = -1
        L_0x002b:
            r0 = 35
            if (r3 < r0) goto L_0x0030
            r1 = 1
        L_0x0030:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6083y2.a(android.content.Context):boolean");
    }

    public static final WebResourceResponse a(InputStream inputStream, String str) {
        C8255OooO0o0.OooOOO0(inputStream, "<this>");
        C8255OooO0o0.OooOOO0(str, "mimeType");
        Map eyd3OXAZgV = C8190OooOoO0.eyd3OXAZgV(new Pair("Access-Control-Allow-Origin", Marker.ANY_MARKER));
        if (E3.G()) {
            return new WebResourceResponse(str, C.UTF8_NAME, 200, "OK", eyd3OXAZgV, inputStream);
        }
        return new WebResourceResponse(str, C.UTF8_NAME, inputStream);
    }

    public static final void a(Od od, RelativeLayout.LayoutParams layoutParams, I9 i9) {
        C8255OooO0o0.OooOOO0(od, "<this>");
        C8255OooO0o0.OooOOO0(layoutParams, "layoutParams");
        C8255OooO0o0.OooOOO0(i9, d9.h.n);
        Nd nd = (Nd) od.a.get(i9);
        int i = nd != null ? nd.a : 0;
        Nd nd2 = (Nd) od.a.get(i9);
        int i2 = nd2 != null ? nd2.c : 0;
        Nd nd3 = (Nd) od.a.get(i9);
        layoutParams.setMargins(i, 0, i2, nd3 != null ? nd3.d : 0);
    }
}
