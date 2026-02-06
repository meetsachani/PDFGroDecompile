package com.ironsource;

import android.util.Log;
import com.ironsource.hs;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
import java.util.Map;

public class th {

    /* renamed from: b  reason: collision with root package name */
    private static th f5256b;
    private lc a;

    private th() {
    }

    private static th a() {
        if (f5256b == null) {
            f5256b = new th();
        }
        return f5256b;
    }

    public static void a(fc fcVar, rh rhVar) {
        if (fcVar != null) {
            try {
                a().a = new lc(fcVar, rhVar);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
                IronLog.INTERNAL.error(e.toString());
            }
        }
    }

    public static void a(hs.a aVar) {
        a(aVar, (Map<String, Object>) new HashMap());
    }

    public static void a(hs.a aVar, Map<String, Object> map) {
        lc lcVar = a().a;
        if (lcVar == null) {
            Log.d(dc.a, dc.U);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f4824b));
        }
        lcVar.a(aVar.a, map);
    }
}
