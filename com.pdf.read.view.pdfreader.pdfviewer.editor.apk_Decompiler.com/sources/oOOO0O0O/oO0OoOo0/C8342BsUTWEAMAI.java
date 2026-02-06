package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8342BsUTWEAMAI {
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater notCompletedCount$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(C8342BsUTWEAMAI.class, "notCompletedCount$volatile");
    /* access modifiers changed from: private */
    @NotNull
    public final C8370OooOoO0[] deferreds;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C8342BsUTWEAMAI(C8370OooOoO0[] oooOoO0Arr) {
        this.deferreds = oooOoO0Arr;
        this.notCompletedCount$volatile = oooOoO0Arr.length;
    }

    public final Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        int length = this.deferreds.length;
        C8411eyd3OXAZgV[] eyd3oxazgvArr = new C8411eyd3OXAZgV[length];
        for (int i = 0; i < length; i++) {
            OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) this.deferreds[i];
            oyIbF7L6XB.start();
            C8411eyd3OXAZgV eyd3oxazgv2 = new C8411eyd3OXAZgV(this, oooO0O0);
            eyd3oxazgv2.o0000OO = oyIbF7L6XB.OooOOOo(false, true, eyd3oxazgv2);
            Unit unit = Unit.INSTANCE;
            eyd3oxazgvArr[i] = eyd3oxazgv2;
        }
        C8343DxDJysLV5r dxDJysLV5r = new C8343DxDJysLV5r(eyd3oxazgvArr);
        for (int i2 = 0; i2 < length; i2++) {
            eyd3oxazgvArr[i2].OooO0o(dxDJysLV5r);
        }
        if (oooO0O0.OooOOOO()) {
            dxDJysLV5r.R7N8DF4OVS();
        } else {
            oooO0O0.cWbN6pumKk(dxDJysLV5r);
        }
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }
}
