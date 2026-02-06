package com.ironsource;

import com.ironsource.mediationsdk.metadata.a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

public final class ev {
    @NotNull
    public static final ev a = new ev();

    private ev() {
    }

    private final JSONArray a() {
        ConcurrentHashMap<String, List<String>> d = qv.a.d();
        if (d.containsKey(a.f)) {
            return new JSONArray(d.get(a.f));
        }
        return null;
    }

    public final void b() {
        a(this, ac.TEST_SUITE_LAUNCH_TS, (Integer) null, (String) null, 6, (Object) null);
    }

    public final void c() {
        a(this, ac.TEST_SUITE_OPENED_SUCCESSFULLY, (Integer) null, (String) null, 6, (Object) null);
    }

    public final void d() {
        a(this, ac.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY, (Integer) null, (String) null, 6, (Object) null);
    }

    public final void a(int i) {
        a(ac.TEST_SUITE_FAILED_TO_OPEN, Integer.valueOf(i), (String) null);
    }

    private final void a(ac acVar, Integer num, String str) {
        qv qvVar = qv.a;
        JSONObject a2 = qvVar.a(false);
        if (num != null) {
            a2.put(IronSourceConstants.EVENTS_ERROR_CODE, num.intValue());
            JSONArray a3 = a();
            if (a3 != null) {
                a2.put(a.f, a3);
            }
        }
        if (str != null) {
            a2.put("reason", str);
        }
        qvVar.a(acVar, a2);
    }

    public static /* synthetic */ void a(ev evVar, ac acVar, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        evVar.a(acVar, num, str);
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorReason");
        a(ac.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD, Integer.valueOf(IronSourceConstants.errorCode_TEST_SUITE_WEB_CONTROLLER_NOT_LOADED), str);
    }
}
