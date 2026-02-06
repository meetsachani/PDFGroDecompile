package androidx.compose.ui.input.pointer;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.C1420OooOOo0;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.o000OO.OooOOO;
import oOOO0O0O.o000OO.OooOOO0;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o000OO.OooOo00;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8390OoooO0O;
import oOOO0O0O.oOo00OoO.C9866OooO00o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r extends OooOOO0 implements OooOOO, OooOOOO, C1491Wja3o2vx62 {
    private final /* synthetic */ C1491Wja3o2vx62 $$delegate_0;
    /* access modifiers changed from: private */
    public long boundsSize = C1488OyIbF7L6XB.Zero;
    private C8365OooOo0 coroutineScope = C8390OoooO0O.o0000OO0;
    /* access modifiers changed from: private */
    public OooO0O0 currentEvent = BsUTWEAMAI.EmptyPointerEvent;
    private final BsUTWEAMAI dispatchingPointerHandlers = new BsUTWEAMAI(new eyd3OXAZgV[16]);
    private boolean interceptOutOfBoundsChildEvents;
    private OooO0O0 lastPointerEvent;
    /* access modifiers changed from: private */
    public final BsUTWEAMAI pointerHandlers = new BsUTWEAMAI(new eyd3OXAZgV[16]);
    private final o00O0O viewConfiguration;

    public DxDJysLV5r(o00O0O o00o0o, C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(o00o0o, "viewConfiguration");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.viewConfiguration = o00o0o;
        this.$$delegate_0 = wja3o2vx62;
    }

    public final long OooO0Oo(long j) {
        return this.$$delegate_0.OooO0Oo(j);
    }

    public final int OooOo00(float f) {
        return this.$$delegate_0.OooOo00(f);
    }

    public final float OooOoO0(long j) {
        return this.$$delegate_0.OooOoO0(j);
    }

    public final boolean OooOoo0() {
        return this.interceptOutOfBoundsChildEvents;
    }

    public final float Oooo(float f) {
        return this.$$delegate_0.Oooo(f);
    }

    public final OooOOO0 Oooo0OO() {
        return this;
    }

    public final float Oooo0o(float f) {
        return this.$$delegate_0.Oooo0o(f);
    }

    public final float Oooo0o0(int i) {
        return this.$$delegate_0.Oooo0o0(i);
    }

    public final float Oooo0oo() {
        return this.$$delegate_0.Oooo0oo();
    }

    public final int OoooO(long j) {
        return this.$$delegate_0.OoooO(j);
    }

    public final long OoooOOo(long j) {
        return this.$$delegate_0.OoooOOo(j);
    }

    public final void Oooooo(OooO0O0 oooO0O0, PointerEventPass pointerEventPass, long j) {
        C8255OooO0o0.OooOOO0(oooO0O0, "pointerEvent");
        C8255OooO0o0.OooOOO0(pointerEventPass, "pass");
        this.boundsSize = j;
        if (pointerEventPass == PointerEventPass.Initial) {
            this.currentEvent = oooO0O0;
        }
        o00Ooo(oooO0O0, pointerEventPass);
        List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        int size = Wja3o2vx62.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!C4651Wja3o2vx62.OooO((C1415OooO0oO) Wja3o2vx62.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!(!z)) {
            oooO0O0 = null;
        }
        this.lastPointerEvent = oooO0O0;
    }

    public final void Oooooo0() {
        OooO0O0 oooO0O0 = this.lastPointerEvent;
        if (oooO0O0 != null) {
            List Wja3o2vx62 = oooO0O0.Wja3o2vx62();
            int size = Wja3o2vx62.size();
            for (int i = 0; i < size; i++) {
                if (!(!((C1415OooO0oO) Wja3o2vx62.get(i)).R7N8DF4OVS())) {
                    List Wja3o2vx622 = oooO0O0.Wja3o2vx62();
                    ArrayList arrayList = new ArrayList(Wja3o2vx622.size());
                    int size2 = Wja3o2vx622.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        C1415OooO0oO oooO0oO = (C1415OooO0oO) Wja3o2vx622.get(i2);
                        arrayList.add(new C1415OooO0oO(oooO0oO.DxDJysLV5r(), oooO0oO.OooO0O0(), oooO0oO.BsUTWEAMAI(), false, oooO0oO.OooO0O0(), oooO0oO.BsUTWEAMAI(), oooO0oO.R7N8DF4OVS(), oooO0oO.R7N8DF4OVS(), C1420OooOOo0.Touch, eyd3OXAZgV.Zero));
                    }
                    OooO0O0 oooO0O02 = new OooO0O0(arrayList);
                    this.currentEvent = oooO0O02;
                    o00Ooo(oooO0O02, PointerEventPass.Initial);
                    o00Ooo(oooO0O02, PointerEventPass.Main);
                    o00Ooo(oooO0O02, PointerEventPass.Final);
                    this.lastPointerEvent = null;
                    return;
                }
            }
        }
    }

    public final float R7N8DF4OVS() {
        return this.$$delegate_0.R7N8DF4OVS();
    }

    public final Object o00Oo0(Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(this, oooO0O0);
        synchronized (this.pointerHandlers) {
            this.pointerHandlers.Wja3o2vx62(eyd3oxazgv2);
            new C9866OooO00o(CoroutineSingletons.COROUTINE_SUSPENDED, C8275HISPj7KHQ7.Oooo0o0(C8275HISPj7KHQ7.OooOo00(function2, eyd3oxazgv2, eyd3oxazgv2))).resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
        oooO0O0.cWbN6pumKk(new SuspendingPointerInputFilter$awaitPointerEventScope$2$2(eyd3oxazgv2));
        return oooO0O0.OooO();
    }

    public final void o00Ooo(OooO0O0 oooO0O0, PointerEventPass pointerEventPass) {
        synchronized (this.pointerHandlers) {
            BsUTWEAMAI bsUTWEAMAI = this.dispatchingPointerHandlers;
            bsUTWEAMAI.DxDJysLV5r(bsUTWEAMAI.OooO0Oo(), this.pointerHandlers);
        }
        try {
            int i = OooOo00.HISPj7KHQ7[pointerEventPass.ordinal()];
            if (i == 1 || i == 2) {
                BsUTWEAMAI bsUTWEAMAI2 = this.dispatchingPointerHandlers;
                int OooO0Oo = bsUTWEAMAI2.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                    int i2 = 0;
                    do {
                        ((eyd3OXAZgV) OooO0OO[i2]).BsUTWEAMAI(oooO0O0, pointerEventPass);
                        i2++;
                    } while (i2 < OooO0Oo);
                }
            } else if (i == 3) {
                BsUTWEAMAI bsUTWEAMAI3 = this.dispatchingPointerHandlers;
                int OooO0Oo2 = bsUTWEAMAI3.OooO0Oo();
                if (OooO0Oo2 > 0) {
                    int i3 = OooO0Oo2 - 1;
                    Object[] OooO0OO2 = bsUTWEAMAI3.OooO0OO();
                    do {
                        ((eyd3OXAZgV) OooO0OO2[i3]).BsUTWEAMAI(oooO0O0, pointerEventPass);
                        i3--;
                    } while (i3 >= 0);
                }
            }
        } finally {
            this.dispatchingPointerHandlers.SJowARcXwM();
        }
    }

    public final C8365OooOo0 o00o0O() {
        return this.coroutineScope;
    }

    public final void o00oO0O() {
        this.interceptOutOfBoundsChildEvents = true;
    }

    public final void o00oO0o(C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "<set-?>");
        this.coroutineScope = oooOo0;
    }

    public final long o00ooo() {
        long OoooOOo = this.$$delegate_0.OoooOOo(this.viewConfiguration.eyd3OXAZgV());
        long OooooOO = OooooOO();
        return HISPj7KHQ7.SJowARcXwM(Math.max(0.0f, R7N8DF4OVS.cWbN6pumKk(OoooOOo) - ((float) ((int) (OooooOO >> 32)))) / 2.0f, Math.max(0.0f, R7N8DF4OVS.BsUTWEAMAI(OoooOOo) - ((float) ((int) (OooooOO & 4294967295L)))) / 2.0f);
    }

    public final o00O0O oo000o() {
        return this.viewConfiguration;
    }
}
