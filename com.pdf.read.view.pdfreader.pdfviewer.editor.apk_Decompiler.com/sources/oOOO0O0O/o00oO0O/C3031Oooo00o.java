package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.C0347OooO0o0;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o0OO00O.Wja3o2vx62;
import oOOO0O0O.o0ooOOo.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o00oO0o.Oooo00o  reason: case insensitive filesystem */
public final class C3031Oooo00o implements C9871cWbN6pumKk, oo0o0Oo, C3011OooOOO0 {
    public static final /* synthetic */ C3031Oooo00o o0000OO = new C3031Oooo00o(0);
    public static final C3031Oooo00o o0000OOO = new C3031Oooo00o(1);
    public static final C3031Oooo00o o0000OOo = new C3031Oooo00o(2);
    public static final C3031Oooo00o o0000Oo = new C3031Oooo00o(4);
    public static final C3031Oooo00o o0000Oo0 = new C3031Oooo00o(3);
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3031Oooo00o(int i) {
        this.o0000OO0 = i;
    }

    public static final void Wja3o2vx62(C3051OooooOO oooooOO) {
        Wja3o2vx62 wja3o2vx62;
        Wja3o2vx62 BsUTWEAMAI;
        C7031OooOo0o oooOo0o;
        int i = C0347OooO0o0.HISPj7KHQ7;
        do {
            wja3o2vx62 = (Wja3o2vx62) ((cWbN6pumKk) ((C7031OooOo0o) C0347OooO0o0._runningRecomposers).getValue());
            BsUTWEAMAI = wja3o2vx62.BsUTWEAMAI(oooooOO);
            if (wja3o2vx62 != BsUTWEAMAI) {
                oooOo0o = (C7031OooOo0o) C0347OooO0o0._runningRecomposers;
                oooOo0o.getClass();
            } else {
                return;
            }
        } while (!oooOo0o.OooO0o0(wja3o2vx62, BsUTWEAMAI));
    }

    public boolean HISPj7KHQ7(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return C8255OooO0o0.OooO0o(obj, obj2);
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
            default:
                return super.toString();
        }
    }
}
