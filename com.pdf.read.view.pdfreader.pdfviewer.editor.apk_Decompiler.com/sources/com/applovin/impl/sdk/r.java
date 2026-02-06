package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import com.applovin.impl.e4;
import com.applovin.impl.l4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.eyd3OXAZgV.HISPj7KHQ7;
import oOOO0O0O.eyd3OXAZgV.Wja3o2vx62;
import oOOO0O0O.eyd3OXAZgV.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3398OooOoo0;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import org.json.JSONArray;

public class r {
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f3529b;
    private final Set c = new HashSet();
    private final Object d = new Object();
    private final MeasurementManager e;
    /* access modifiers changed from: private */
    public final AtomicReference f = new AtomicReference(new JSONArray());
    private final d g = new d(this, (a) null);
    private final eyd3OXAZgV h;

    public class a implements OutcomeReceiver {
        public a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    public class b implements OutcomeReceiver {
        public b() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    public class c implements OutcomeReceiver {
        public c() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    public class d implements OutcomeReceiver {
        private d() {
        }

        public void a(Wja3o2vx62 wja3o2vx62) {
            throw null;
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            C2371HISPj7KHQ7.OooOo00(obj);
            a((Wja3o2vx62) null);
        }

        public /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            String str;
            Long l = (Long) r.this.a.a(l4.C6);
            boolean z = l.longValue() == -1;
            r.this.a.O();
            if (o.a()) {
                o O = r.this.a.O();
                StringBuilder sb = new StringBuilder("Failed to retrieve topics");
                if (z) {
                    str = "";
                } else {
                    str = ", retrying in " + l + " ms";
                }
                sb.append(str);
                O.a("PrivacySandboxService", sb.toString(), exc);
            }
            if (!z) {
                r.this.b(((Boolean) r.this.a.a(l4.E6)).booleanValue(), l.longValue());
            }
        }
    }

    public r(k kVar) {
        this.a = kVar;
        this.f3529b = kVar.q0().a();
        Context o = k.o();
        this.e = oOOO0O0O.o.Wja3o2vx62.OooO0o(o.getSystemService(oOOO0O0O.o.Wja3o2vx62.OooO0oo()));
        C2371HISPj7KHQ7.OooOo00(o.getSystemService(eyd3OXAZgV.class));
        if (((Boolean) kVar.a(l4.A6)).booleanValue()) {
            b(((Boolean) kVar.a(l4.D6)).booleanValue(), 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, long j) {
    }

    private boolean c(String str) {
        synchronized (this.d) {
            try {
                if (this.c.contains(str)) {
                    return false;
                }
                this.c.add(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(List list) {
        a("register impression", (Runnable) new C3419BsUTWEAMAI(6, this, list));
    }

    public void b(List list, InputEvent inputEvent) {
        a("register click", (Runnable) new C3429HISPj7KHQ7(this, 4, list, inputEvent));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        if (list != null && !list.isEmpty() && this.e != null && e4.e(k.D0)) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Registering impression...");
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.e.registerSource(Uri.parse((String) it2.next()), (InputEvent) null, this.f3529b, new a());
            }
        }
    }

    public void b(String str) {
        a("register conversion trigger event", (Runnable) new C3419BsUTWEAMAI(7, this, str));
    }

    /* access modifiers changed from: private */
    public void b(boolean z, long j) {
        a("retrieve topics", (Runnable) new C3398OooOoo0(this, z, j, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(List list, InputEvent inputEvent) {
        if (list != null && !list.isEmpty() && this.e != null && e4.e(k.D0)) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Registering click...");
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                this.e.registerSource(Uri.parse((String) it2.next()), inputEvent, this.f3529b, new b());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (!TextUtils.isEmpty(str) && this.e != null && e4.e(k.D0)) {
            this.a.O();
            if (o.a()) {
                C3038OoooO.OooOOO0("Registering conversion: ", str, this.a.O(), "PrivacySandboxService");
            }
            this.e.registerTrigger(Uri.parse(str), this.f3529b, new c());
        }
    }

    public JSONArray a() {
        return (JSONArray) this.f.get();
    }

    private /* synthetic */ void a(HISPj7KHQ7 hISPj7KHQ7) {
        throw null;
    }

    private void a(String str, Runnable runnable) {
        try {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                o O2 = this.a.O();
                O2.a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (c(str)) {
                this.a.E().a("PrivacySandboxService", str, th);
            }
        }
    }
}
