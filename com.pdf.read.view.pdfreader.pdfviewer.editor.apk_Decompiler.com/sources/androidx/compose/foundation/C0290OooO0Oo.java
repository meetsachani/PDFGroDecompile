package androidx.compose.foundation;

import androidx.compose.foundation.gestures.DxDJysLV5r;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.saveable.cWbN6pumKk;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.foundation.OooO0Oo  reason: case insensitive filesystem */
public final class C0290OooO0Oo implements C0918OooOO0O {
    /* access modifiers changed from: private */
    public static final C1439BsUTWEAMAI Saver;
    private C3036Oooo0oO _maxValueState;
    /* access modifiers changed from: private */
    public float accumulator;
    private final C0933OooO0OO internalInteractionSource = new C0934OooO0Oo();
    private final C0918OooOO0O scrollableState;
    private final C3036Oooo0oO value$delegate;

    static {
        ScrollState$Companion$Saver$1 scrollState$Companion$Saver$1 = ScrollState$Companion$Saver$1.INSTANCE;
        ScrollState$Companion$Saver$2 scrollState$Companion$Saver$2 = ScrollState$Companion$Saver$2.INSTANCE;
        int i = cWbN6pumKk.HISPj7KHQ7;
        Saver = new Wja3o2vx62(15, (Object) scrollState$Companion$Saver$1, (Object) scrollState$Companion$Saver$2);
    }

    public C0290OooO0Oo(int i) {
        Integer valueOf = Integer.valueOf(i);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.value$delegate = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this._maxValueState = BsUTWEAMAI.cWbN6pumKk(Integer.MAX_VALUE, oooo00o);
        this.scrollableState = new DxDJysLV5r(new ScrollState$scrollableState$1(this));
    }

    public final Object HISPj7KHQ7(MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object HISPj7KHQ7 = this.scrollableState.HISPj7KHQ7(mutatePriority, function2, eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }

    public final void OooO00o(int i) {
        this._maxValueState.setValue(Integer.valueOf(i));
        if (OyIbF7L6XB() > i) {
            OooO0O0(i);
        }
    }

    public final void OooO0O0(int i) {
        this.value$delegate.setValue(Integer.valueOf(i));
    }

    public final int OyIbF7L6XB() {
        return ((Number) this.value$delegate.getValue()).intValue();
    }

    public final int SJowARcXwM() {
        return ((Number) this._maxValueState.getValue()).intValue();
    }

    public final float Wja3o2vx62(float f) {
        return this.scrollableState.Wja3o2vx62(f);
    }

    public final C0933OooO0OO cWbN6pumKk() {
        return this.internalInteractionSource;
    }

    public final boolean eyd3OXAZgV() {
        return this.scrollableState.eyd3OXAZgV();
    }
}
