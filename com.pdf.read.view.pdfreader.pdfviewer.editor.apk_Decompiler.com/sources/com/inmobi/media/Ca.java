package com.inmobi.media;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6574eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONObject;

public final class Ca {
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4338b;
    public final int c;
    public boolean d;
    public final D6 e;
    public final Fb f;
    public final List g = Collections.synchronizedList(new ArrayList());
    public final ConcurrentHashMap h = new ConcurrentHashMap();
    public final AtomicBoolean i = new AtomicBoolean(false);
    public String j = "";
    public final AtomicInteger k = new AtomicInteger(0);

    public Ca(Context context, double d2, B6 b6, long j2, int i2, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(b6, "logLevel");
        this.a = context;
        this.f4338b = j2;
        this.c = i2;
        this.d = z;
        this.e = new D6(b6);
        this.f = new Fb(d2);
    }

    public final void a(B6 b6, String str, String str2) {
        C8255OooO0o0.OooOOO0(b6, "logLevel");
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        if (!this.i.get()) {
            SimpleDateFormat simpleDateFormat = E6.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scope", b6.name());
            jSONObject.put("timestamp", E6.a.format(new Date()));
            jSONObject.put("tag", str);
            jSONObject.put("data", str2);
            M6.a.submit(new C3429HISPj7KHQ7(this, 18, b6, jSONObject));
        }
    }

    public final void b() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.getAndSet(true)) {
            M6.a.submit(new C6574eyd3OXAZgV(this, 0));
        }
    }

    public final String c() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        synchronized (this.h) {
            try {
                for (Map.Entry entry : this.h.entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        jSONObject.put("vitals", jSONObject2);
        jSONObject.put("log", d());
        String jSONObject3 = jSONObject.toString();
        C8255OooO0o0.OooOO0o(jSONObject3, "toString(...)");
        return jSONObject3;
    }

    public final JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        List list = this.g;
        C8255OooO0o0.OooOO0o(list, "logData");
        synchronized (list) {
            try {
                List<JSONObject> list2 = this.g;
                C8255OooO0o0.OooOO0o(list2, "logData");
                for (JSONObject put : list2) {
                    jSONArray.put(put);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONArray;
    }

    public static final void b(Ca ca) {
        C8255OooO0o0.OooOOO0(ca, "this$0");
        Objects.toString(ca.i);
        ScheduledExecutorService scheduledExecutorService = M6.a;
        if (Result.m4394exceptionOrNullimpl(L6.a(new Ba(ca, true))) != null) {
            try {
                Result.m4391constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        }
    }

    public static final void a(Ca ca, B6 b6, JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(ca, "this$0");
        C8255OooO0o0.OooOOO0(b6, "$logLevel");
        C8255OooO0o0.OooOOO0(jSONObject, "$data");
        try {
            D6 d6 = ca.e;
            d6.getClass();
            int ordinal = d6.a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new NoWhenBranchMatchedException();
                        } else if (b6 != B6.STATE) {
                            return;
                        }
                    } else if (b6 != B6.ERROR) {
                        if (b6 != B6.STATE) {
                            return;
                        }
                    }
                } else if (!(b6 == B6.DEBUG || b6 == B6.ERROR || b6 == B6.STATE)) {
                    return;
                }
            }
            ca.g.add(jSONObject);
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a() {
        Objects.toString(this.i);
        if ((this.d || this.f.a()) && !this.i.get()) {
            M6.a.submit(new C6574eyd3OXAZgV(this, 1));
        }
    }

    public static final void a(Ca ca) {
        C8255OooO0o0.OooOOO0(ca, "this$0");
        ca.k.getAndIncrement();
        Objects.toString(ca.i);
        ScheduledExecutorService scheduledExecutorService = M6.a;
        if (Result.m4394exceptionOrNullimpl(L6.a(new Ba(ca, false))) != null) {
            try {
                Result.m4391constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        }
    }
}
