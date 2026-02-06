package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.moloco.sdk.internal.ilrd.C6863OooO0o0;
import com.moloco.sdk.internal.ilrd.C6864OooO0oO;
import com.moloco.sdk.internal.ilrd.OooO0O0;
import com.moloco.sdk.internal.ilrd.OooO0o;
import com.moloco.sdk.internal.ilrd.model.a;
import kotlin.HISPj7KHQ7;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8494OoooOo0;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class DxDJysLV5r implements OooO0O0 {
    public final C8218SJowARcXwM BsUTWEAMAI = HISPj7KHQ7.Wja3o2vx62(new b$c(this));
    public final C8218SJowARcXwM DxDJysLV5r = HISPj7KHQ7.Wja3o2vx62(new b$d(this));
    public final Context HISPj7KHQ7;
    public final C7031OooOo0o R7N8DF4OVS = C8503Oooooo0.HISPj7KHQ7(C6864OooO0oO.HISPj7KHQ7);
    public final C8365OooOo0 Wja3o2vx62;
    public final C7028OooOOoo cWbN6pumKk = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
    public final a eyd3OXAZgV = a.LEVELPLAY;

    public DxDJysLV5r(Context context, C8577R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = r7n8df4ovs;
    }

    public final a a() {
        return this.eyd3OXAZgV;
    }

    public final synchronized Object b() {
        Object obj;
        Object obj2;
        try {
            obj = Result.m4391constructorimpl(ImpressionDataListener.class);
        } catch (Throwable th) {
            throw th;
        }
        Throwable r0 = Result.m4394exceptionOrNullimpl(obj);
        if (r0 == null) {
            IronSource.addImpressionDataListener(new eyd3OXAZgV(this));
            obj2 = Result.m4391constructorimpl(Unit.INSTANCE);
        } else {
            obj2 = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r0));
        }
        Throwable r1 = Result.m4394exceptionOrNullimpl(obj2);
        if (r1 != null) {
            C7031OooOo0o oooOo0o = this.R7N8DF4OVS;
            C6863OooO0o0 oooO0o0 = new C6863OooO0o0(r1.toString());
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, oooO0o0);
        }
        if (Result.m4398isSuccessimpl(obj2)) {
            Unit unit = (Unit) obj2;
            C7031OooOo0o oooOo0o2 = this.R7N8DF4OVS;
            OooO0o oooO0o = OooO0o.HISPj7KHQ7;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, oooO0o);
        }
        return obj2;
    }

    public final C8494OoooOo0 c() {
        return (C8494OoooOo0) this.BsUTWEAMAI.getValue();
    }

    public final C8501OooooOo getState() {
        return (C8501OooooOo) this.DxDJysLV5r.getValue();
    }
}
