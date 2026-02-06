package com.inmobi.media;

import com.facebook.internal.ServerProtocol;
import com.google.android.gms.measurement.AppMeasurement;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6555Oooo0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.g6  reason: case insensitive filesystem */
public final class C5826g6 implements O9 {
    public CrashConfig a;

    /* renamed from: b  reason: collision with root package name */
    public C5824g4 f4499b;
    public final C6086y5 c;
    public final C5811f6 d = new C5811f6(this);

    public C5826g6(CrashConfig crashConfig) {
        C8255OooO0o0.OooOOO0(crashConfig, "crashConfig");
        this.a = crashConfig;
        this.c = new C6086y5(crashConfig);
    }

    public final void a(C6072x5 x5Var) {
        C6044v5 c2 = Db.c();
        long eventTTL = this.a.getEventTTL();
        c2.getClass();
        c2.a("ts<?", new String[]{String.valueOf(System.currentTimeMillis() - (eventTTL * ((long) 1000)))});
        C6044v5 c3 = Db.c();
        c3.getClass();
        int a2 = (R1.a((R1) c3) + 1) - this.a.getMaxEventsToPersist();
        if (a2 > 0) {
            Db.c().a(a2);
        }
        Db.c().a((Object) x5Var);
    }

    public final void b(C6072x5 x5Var) {
        C8255OooO0o0.OooOOO0(x5Var, "incident");
        if (Xc.a(x5Var)) {
            CrashConfig.ANRConfig aNRConfig = this.a.getANRConfig();
            if ((x5Var instanceof C5746b1) && E3.a.z() && aNRConfig.getAppExitReason().getUseForReporting() && this.c.d.a()) {
                x5Var.a = "ANREvent";
                a(x5Var);
            } else if ((x5Var instanceof zd) && aNRConfig.getWatchdog().getUseForReporting() && this.c.c.a()) {
                a(x5Var);
            } else if (!(x5Var instanceof C5838h3)) {
                return;
            } else {
                if (this.a.getCrashConfig().getEnabled() && this.c.a.a()) {
                    a(x5Var);
                }
            }
            Xc.a.execute(new C6555Oooo0OO(this, 0));
        }
    }

    public final void c() {
        Xc.a.execute(new C6555Oooo0OO(this, 1));
        Kb.f().a(new int[]{2, 1, 152, 150, 151}, (Function1) this.d);
    }

    public static final void a(C5826g6 g6Var) {
        C8255OooO0o0.OooOOO0(g6Var, "this$0");
        g6Var.f4499b = new C5824g4(Db.c(), g6Var, g6Var.a.getEventConfig(), (Fa) null);
        C6044v5 c2 = Db.c();
        c2.getClass();
        if (R1.a((R1) c2) > 0) {
            g6Var.b();
        }
    }

    public final void a(C5777d2 d2Var) {
        C8255OooO0o0.OooOOO0(d2Var, "incident");
        if (this.a.getCatchConfig().getEnabled() && this.c.f4593b.a()) {
            Xc.a.execute(new C6530OooOO0o(11, (Object) this, (Object) d2Var));
        }
    }

    public static final void a(C5826g6 g6Var, C5777d2 d2Var) {
        C8255OooO0o0.OooOOO0(g6Var, "this$0");
        C8255OooO0o0.OooOOO0(d2Var, "$incident");
        g6Var.a((C6072x5) d2Var);
        g6Var.b();
    }

    public static final void b(C5826g6 g6Var) {
        C8255OooO0o0.OooOOO0(g6Var, "this$0");
        g6Var.b();
    }

    public final C5809f4 a() {
        int i;
        String str;
        int p = E3.a.p();
        int i2 = 1;
        if (p == 0) {
            i = this.a.getMobileConfig().a();
        } else if (p != 1) {
            i = this.a.getMobileConfig().a();
        } else {
            i = this.a.getWifiConfig().a();
        }
        ArrayList b2 = Db.c().b(i);
        if (b2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = b2.iterator();
        while (it2.hasNext()) {
            arrayList.add(Integer.valueOf(((C6072x5) it2.next()).c));
        }
        try {
            HashMap hashMap = new HashMap(E3.a.a(false));
            hashMap.put("im-accid", Kb.b());
            hashMap.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, "2.0.0");
            hashMap.put("component", AppMeasurement.CRASH_ORIGIN);
            hashMap.put("mk-version", Lb.a());
            hashMap.putAll(C5761c1.e);
            hashMap.put("tp", Lb.d());
            String f = Lb.f();
            if (f == null) {
                f = "";
            }
            hashMap.put("tpVer", f);
            JSONObject jSONObject = new JSONObject(hashMap);
            JSONArray jSONArray = new JSONArray();
            Iterator it3 = b2.iterator();
            while (it3.hasNext()) {
                C6072x5 x5Var = (C6072x5) it3.next();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("eventId", x5Var.e);
                jSONObject2.put("eventType", x5Var.a);
                String a2 = x5Var.a();
                int length = a2.length() - i2;
                int i3 = 0;
                boolean z = false;
                while (true) {
                    if (i3 > length) {
                        break;
                    }
                    boolean z2 = C8255OooO0o0.OooOOo(a2.charAt(!z ? i3 : length), 32) <= 0;
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i3++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (a2.subSequence(i3, length + 1).toString().length() > 0) {
                    jSONObject2.put("crash_report", x5Var.a());
                }
                jSONObject2.put("ts", x5Var.f4420b);
                jSONArray.put(jSONObject2);
                i2 = 1;
            }
            jSONObject.put(AppMeasurement.CRASH_ORIGIN, jSONArray);
            str = jSONObject.toString();
        } catch (JSONException unused) {
            str = null;
        }
        if (str != null) {
            return new C5809f4(arrayList, str);
        }
        return null;
    }

    public final void b() {
        Unit unit;
        C5779d4 eventConfig = this.a.getEventConfig();
        eventConfig.k = this.a.getUrl();
        C5824g4 g4Var = this.f4499b;
        if (g4Var != null) {
            g4Var.i = eventConfig;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f4499b = new C5824g4(Db.c(), this, eventConfig, (Fa) null);
        }
        C5824g4 g4Var2 = this.f4499b;
        if (g4Var2 != null) {
            C5779d4 d4Var = g4Var2.i;
            if (!g4Var2.f.get() && d4Var != null) {
                g4Var2.a(d4Var.c, false);
            }
        }
    }
}
