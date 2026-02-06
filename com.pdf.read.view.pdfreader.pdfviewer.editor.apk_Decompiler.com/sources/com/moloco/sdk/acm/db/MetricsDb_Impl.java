package com.moloco.sdk.acm.db;

import android.content.Context;
import androidx.room.Wja3o2vx62;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00OoOO0.C2482OooOoo;
import oOOO0O0O.o00OoOo0.C2530Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2622DxDJysLV5r;
import oOOO0O0O.o00Ooo0o.C2629cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class MetricsDb_Impl extends MetricsDb {
    public volatile SJowARcXwM eyd3OXAZgV;

    public final Map OooO() {
        HashMap hashMap = new HashMap();
        hashMap.put(SJowARcXwM.class, Collections.emptyList());
        return hashMap;
    }

    public final List OooO0O0(LinkedHashMap linkedHashMap) {
        return Arrays.asList(new C2530Wja3o2vx62[0]);
    }

    public final Set OooO0oo() {
        return new HashSet();
    }

    public final SJowARcXwM OooOo0o() {
        SJowARcXwM sJowARcXwM;
        if (this.eyd3OXAZgV != null) {
            return this.eyd3OXAZgV;
        }
        synchronized (this) {
            try {
                if (this.eyd3OXAZgV == null) {
                    this.eyd3OXAZgV = new SJowARcXwM(this);
                }
                sJowARcXwM = this.eyd3OXAZgV;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sJowARcXwM;
    }

    public final C2629cWbN6pumKk OyIbF7L6XB(C2465DxDJysLV5r dxDJysLV5r) {
        C2482OooOoo oooOoo = new C2482OooOoo(dxDJysLV5r, new Wja3o2vx62(this), "b1f78eccdc6d7153084e9120766fe56b", "82d5e07fb1fc98c9c5bfa339c0f04693");
        Context context = dxDJysLV5r.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context, "context");
        C2622DxDJysLV5r dxDJysLV5r2 = new C2622DxDJysLV5r(context);
        dxDJysLV5r2.DxDJysLV5r(dxDJysLV5r.Wja3o2vx62);
        dxDJysLV5r2.eyd3OXAZgV(oooOoo);
        return dxDJysLV5r.eyd3OXAZgV.OooOOOO(dxDJysLV5r2.Wja3o2vx62());
    }

    public final Wja3o2vx62 SJowARcXwM() {
        return new Wja3o2vx62(this, new HashMap(0), new HashMap(0), "events");
    }
}
