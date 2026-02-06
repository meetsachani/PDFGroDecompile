package com.facebook.internal;

import android.content.Intent;
import android.util.Pair;
import com.facebook.CallbackManager;
import com.five_corp.ad.AdLoader$LoadBannerAdCallback;
import com.five_corp.ad.h;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o00O000.C1889Oooo0OO;
import oOOO0O0O.o00O000.C1891Oooo0o0;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.o0OOOoOo.C4095OooO0o0;
import oOOO0O0O.o0OOOoOo.C4099OooOOOo;
import oOOO0O0O.o0OOo00.OooO00o;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4207o00oO0o;
import oOOO0O0O.o0OOo0O.o00oO0O;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements HISPj7KHQ7, C1908OooO0Oo, h, C4136HISPj7KHQ7, OooOO0O {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ BsUTWEAMAI(int i, Object obj, Object obj2, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
    }

    public void HISPj7KHQ7(Object obj) {
        CallbackManager callbackManager = (CallbackManager) this.o0000OOO;
        int i = this.o0000OO;
        Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.o0000OOo;
        Pair pair = (Pair) obj;
        C8255OooO0o0.OooOOO0(ref$ObjectRef, "$launcher");
        if (callbackManager == null) {
            callbackManager = new CallbackManagerImpl();
        }
        Object obj2 = pair.first;
        C8255OooO0o0.OooOO0o(obj2, "result.first");
        callbackManager.onActivityResult(i, ((Number) obj2).intValue(), (Intent) pair.second);
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) ref$ObjectRef.element;
        if (dxDJysLV5r != null) {
            synchronized (dxDJysLV5r) {
                dxDJysLV5r.eyd3OXAZgV();
                ref$ObjectRef.element = null;
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public void a(oOOO0O0O.o0OO.DxDJysLV5r dxDJysLV5r) {
        oOOO0O0O.o0OO0Ooo.BsUTWEAMAI bsUTWEAMAI = (oOOO0O0O.o0OO0Ooo.BsUTWEAMAI) this.o0000OOO;
        bsUTWEAMAI.getClass();
        ((AdLoader$LoadBannerAdCallback) this.o0000OOo).onLoad(new OyIbF7L6XB(bsUTWEAMAI.HISPj7KHQ7, bsUTWEAMAI.eyd3OXAZgV, dxDJysLV5r, this.o0000OO));
    }

    public Object execute() {
        ((OooO00o) this.o0000OOO).workScheduler.Wja3o2vx62((C4095OooO0o0) ((C4099OooOOOo) this.o0000OOo), this.o0000OO + 1);
        return null;
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 1:
                C1889Oooo0OO oooo0OO = (C1889Oooo0OO) obj;
                oooo0OO.getClass();
                oooo0OO.OooO00o((C1891Oooo0o0) this.o0000OOO, (C1891Oooo0o0) this.o0000OOo, this.o0000OO);
                return;
            default:
                C4207o00oO0o o00oo0o = (C4207o00oO0o) obj;
                o00oo0o.getClass();
                o00oo0o.OooO0Oo((o00oO0O) this.o0000OOO, (o00oO0O) this.o0000OOo, this.o0000OO);
                return;
        }
    }

    public /* synthetic */ BsUTWEAMAI(CallbackManager callbackManager, int i, Ref$ObjectRef ref$ObjectRef) {
        this.o0000OO0 = 0;
        this.o0000OOO = callbackManager;
        this.o0000OO = i;
        this.o0000OOo = ref$ObjectRef;
    }

    public /* synthetic */ BsUTWEAMAI(Object obj, Object obj2, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = i;
    }
}
