package com.ironsource;

import android.util.Log;
import android.util.Pair;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class lc {
    private static final String e = "EventsTracker";
    private kf a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public fc f4889b;
    private dg c;
    private ExecutorService d;

    public class a implements Runnable {
        final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        public void run() {
            try {
                ir irVar = new ir();
                ArrayList<Pair<String, String>> d = lc.this.f4889b.d();
                if (ko.f4878b.equals(lc.this.f4889b.e())) {
                    irVar = zg.b(lc.this.f4889b.b(), this.a, d);
                } else if (ko.a.equals(lc.this.f4889b.e())) {
                    irVar = zg.a(lc.this.f4889b.b(), this.a, d);
                }
                lc lcVar = lc.this;
                lcVar.a("response status code: " + irVar.a);
            } catch (Exception e) {
                q9.d().a((Throwable) e);
            }
        }
    }

    public lc(fc fcVar, kf kfVar) {
        if (fcVar == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        } else if (fcVar.c() != null) {
            this.f4889b = fcVar;
            this.a = kfVar;
            this.c = fcVar.c();
            this.d = Executors.newSingleThreadExecutor();
        } else {
            throw new InvalidParameterException("Null formatter not supported ");
        }
    }

    private void b(String str) {
        this.d.submit(new a(str));
    }

    /* access modifiers changed from: private */
    public void a(String str) {
        if (this.f4889b.f()) {
            Log.d(e, str);
        }
    }

    public void a(String str, Map<String, Object> map) {
        Locale locale = Locale.ENGLISH;
        a(C0810OooO0o.OooO0oo(str, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, map.toString()));
        if (this.f4889b.a() && !str.isEmpty()) {
            HashMap OooO0oo = C3038OoooO.OooO0oo("eventname", str);
            a((Map<String, Object>) OooO0oo, this.a.a());
            a((Map<String, Object>) OooO0oo, map);
            b(this.c.a(OooO0oo));
        }
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
        }
    }
}
