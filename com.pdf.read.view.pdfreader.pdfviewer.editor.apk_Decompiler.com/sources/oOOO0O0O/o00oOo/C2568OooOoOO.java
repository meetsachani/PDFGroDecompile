package oOOO0O0O.o00Ooo;

import androidx.compose.animation.core.HISPj7KHQ7;
import com.artifex.sonui.editor.R;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0837OooO0OO;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.Ooooo00.C0843OooOO0;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.OooooOO.C0939R7N8DF4OVS;
import oOOO0O0O.OooooOO.C0940SJowARcXwM;
import oOOO0O0O.OooooOO.C0941Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00Ooo.OooOoOO  reason: case insensitive filesystem */
public abstract class C2568OooOoOO {
    private static final C0866Oooo00o DefaultIncomingSpec = new C0866Oooo00o((int) R.styleable.AppCompatTheme_windowNoTitle, C0843OooOO0.HISPj7KHQ7(), 2);
    private static final C0866Oooo00o DefaultOutgoingSpec = new C0866Oooo00o(150, (C0842OooO0oo) new C0837OooO0OO(0.4f, 0.6f), 2);
    private static final C0866Oooo00o HoveredOutgoingSpec = new C0866Oooo00o((int) R.styleable.AppCompatTheme_windowNoTitle, (C0842OooO0oo) new C0837OooO0OO(0.4f, 0.6f), 2);

    public static final Object HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, float f, C0931OooO00o oooO00o, C0931OooO00o oooO00o2, C9872eyd3OXAZgV eyd3oxazgv) {
        C0866Oooo00o oooo00o = null;
        if (oooO00o2 != null) {
            if (oooO00o2 instanceof C0935OooO0o) {
                oooo00o = DefaultIncomingSpec;
            } else if (oooO00o2 instanceof C0941Wja3o2vx62) {
                oooo00o = DefaultIncomingSpec;
            } else if (oooO00o2 instanceof C0940SJowARcXwM) {
                oooo00o = DefaultIncomingSpec;
            } else if (oooO00o2 instanceof C0939R7N8DF4OVS) {
                oooo00o = DefaultIncomingSpec;
            }
        } else if (oooO00o != null) {
            if (oooO00o instanceof C0935OooO0o) {
                oooo00o = DefaultOutgoingSpec;
            } else if (oooO00o instanceof C0941Wja3o2vx62) {
                oooo00o = DefaultOutgoingSpec;
            } else if (oooO00o instanceof C0940SJowARcXwM) {
                oooo00o = HoveredOutgoingSpec;
            } else if (oooO00o instanceof C0939R7N8DF4OVS) {
                oooo00o = DefaultOutgoingSpec;
            }
        }
        C0866Oooo00o oooo00o2 = oooo00o;
        if (oooo00o2 != null) {
            Object BsUTWEAMAI = HISPj7KHQ7.BsUTWEAMAI(hISPj7KHQ7, new C1482DxDJysLV5r(f), oooo00o2, (Float) null, (Function1) null, eyd3oxazgv, 12);
            return BsUTWEAMAI == CoroutineSingletons.COROUTINE_SUSPENDED ? BsUTWEAMAI : Unit.INSTANCE;
        }
        Object OooO0Oo = hISPj7KHQ7.OooO0Oo(new C1482DxDJysLV5r(f), eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }
}
