package com.applovin.impl;

import com.applovin.impl.h3;
import com.applovin.impl.i3;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.facebook.gamingservices.Wja3o2vx62;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00OOO.eyd3OXAZgV;

public final class j3 {

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap f3333b = new HashMap();
    private static final HashMap c = new HashMap();
    private static final HashMap d = new HashMap();
    private final k a;

    public j3(k kVar) {
        this.a = kVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long a(Long l, Long l2) {
        return l;
    }

    private void b(h3 h3Var, i3 i3Var, h3.a aVar) {
        HashMap hashMap;
        if (a(h3Var, i3Var, aVar)) {
            String b2 = i3Var.b();
            HashMap a2 = a(i3Var.a());
            synchronized (a2) {
                try {
                    if (a2.containsKey(b2)) {
                        hashMap = (HashMap) a2.get(b2);
                    } else {
                        HashMap hashMap2 = new HashMap();
                        a2.put(b2, hashMap2);
                        hashMap = hashMap2;
                    }
                    hashMap.put(h3Var, aVar.a(hashMap.get(h3Var)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void a(h3 h3Var, i3 i3Var) {
        b(h3Var, i3Var, new eyd3OXAZgV(12));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long a(Long l) {
        long j = 1;
        if (l != null) {
            j = 1 + l.longValue();
        }
        return Long.valueOf(j);
    }

    public void a(h3 h3Var, i3 i3Var, Long l) {
        b(h3Var, i3Var, new Wja3o2vx62(l, 24));
    }

    public Map a(h3 h3Var, i3.a aVar) {
        HashMap a2 = a(aVar);
        HashMap hashMap = new HashMap();
        synchronized (a2) {
            try {
                for (String str : a2.keySet()) {
                    hashMap.put(str, ((HashMap) a2.get(str)).get(h3Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return hashMap;
    }

    private HashMap a(i3.a aVar) {
        if (aVar == i3.a.AD_UNIT_ID) {
            return f3333b;
        }
        if (aVar == i3.a.AD_FORMAT) {
            return c;
        }
        return d;
    }

    private boolean a(h3 h3Var, i3 i3Var, h3.a aVar) {
        if (h3Var == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().b("MediationStatsManager", "Failed to update stat, no stat provided");
            }
            return false;
        } else if (i3Var == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().b("MediationStatsManager", "Failed to update stat, no dimension key provided");
            }
            return false;
        } else if (aVar != null) {
            return true;
        } else {
            this.a.O();
            if (o.a()) {
                this.a.O().b("MediationStatsManager", "Failed to update stat, no stat updater provided");
            }
            return false;
        }
    }
}
