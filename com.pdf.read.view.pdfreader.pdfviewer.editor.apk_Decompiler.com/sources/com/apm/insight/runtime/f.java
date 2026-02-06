package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.a;
import com.apm.insight.c;
import com.apm.insight.l.c;
import com.apm.insight.l.j;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.vungle.ads.internal.signals.SignalManager;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

public final class f {
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, Long> f3238b = null;
    private int c = 50;
    private int d = 100;

    public f(Context context) {
        this.a = context;
        this.f3238b = b();
        this.c = a.a(this.c, "custom_event_settings", "npth_simple_setting", "crash_limit_issue");
        this.d = a.a(this.d, "custom_event_settings", "npth_simple_setting", "crash_limit_all");
    }

    private HashMap<String, Long> b() {
        File h = j.h(this.a);
        HashMap<String, Long> hashMap = new HashMap<>();
        hashMap.put("time", Long.valueOf(System.currentTimeMillis()));
        try {
            JSONArray a2 = com.apm.insight.l.f.a(h.getAbsolutePath());
            if (a.a(a2)) {
                return hashMap;
            }
            Long decode = Long.decode(a2.optString(0, (String) null));
            if (System.currentTimeMillis() - decode.longValue() > SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                File g = j.g(this.a);
                h.renameTo(new File(g, String.valueOf(System.currentTimeMillis())));
                String[] list = g.list();
                if (list != null && list.length > 5) {
                    Arrays.sort(list);
                    new File(g, list[0]).delete();
                }
                return hashMap;
            }
            hashMap.put("time", decode);
            for (int i = 1; i < a2.length(); i++) {
                String[] split = a2.optString(i, "").split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                if (split.length == 2) {
                    hashMap.put(split[0], Long.decode(split[1]));
                }
            }
            return hashMap;
        } catch (IOException unused) {
        } catch (Throwable th) {
            c.a();
            j.a(th, "NPTH_CATCH");
        }
    }

    public final void a() {
        HashMap<String, Long> hashMap = this.f3238b;
        Long remove = hashMap.remove("time");
        if (remove == null) {
            c.a();
            j.a(new RuntimeException("err times, no time"), "NPTH_CATCH");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(remove);
        sb.append(10);
        for (Map.Entry next : hashMap.entrySet()) {
            sb.append((String) next.getKey());
            sb.append(' ');
            sb.append(next.getValue());
            sb.append(10);
        }
        try {
            com.apm.insight.l.f.a(j.h(this.a), sb.toString(), false);
        } catch (IOException unused) {
        }
    }

    public final boolean a(String str) {
        if (str == null) {
            str = "default";
        }
        return c.AnonymousClass1.a(this.f3238b, str, 1L).longValue() < ((long) this.c) && c.AnonymousClass1.a(this.f3238b, "all", 1L).longValue() < ((long) this.d);
    }
}
