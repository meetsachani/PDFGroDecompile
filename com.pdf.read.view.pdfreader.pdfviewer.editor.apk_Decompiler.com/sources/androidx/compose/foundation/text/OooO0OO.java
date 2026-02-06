package androidx.compose.foundation.text;

import androidx.compose.ui.draw.HISPj7KHQ7;
import androidx.compose.ui.input.pointer.BsUTWEAMAI;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o00O0O.OooO00o;
import oOOO0O0O.o00Oo0.C2362SJowARcXwM;
import oOOO0O0O.o00Oo0.C2364cWbN6pumKk;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.o00Oo0.OooOO0;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.internal.http2.Settings;

public final class OooO0OO implements C3055OoooooO {
    private final OooO0O0 coreModifiers;
    private final OooOOO0 measurePolicy = new OooO0O0(this);
    public oOOO0O0O.o00O0O.OooO0OO o0000OO0;
    private OooO0O0 selectionModifiers;
    /* access modifiers changed from: private */
    public OooO selectionRegistrar;
    private OooO0O0 semanticsModifier;
    private final C0301OooO0oO state;

    public OooO0OO(C0301OooO0oO oooO0oO) {
        this.state = oooO0oO;
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        this.coreModifiers = eyd3OXAZgV.OooOOo(HISPj7KHQ7.HISPj7KHQ7(C8252OooO0OO.OooOOO(oyIbF7L6XB, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (C1113Oooo0o) null, false, Settings.DEFAULT_INITIAL_WINDOW_SIZE), new TextController$drawTextAndSelectionBehind$1(this)), new TextController$coreModifiers$1(this));
        this.semanticsModifier = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB, false, new TextController$createSemanticsModifierFor$1(oooO0oO.OyIbF7L6XB().OyIbF7L6XB(), this));
        this.selectionModifiers = oyIbF7L6XB;
    }

    public static final boolean BsUTWEAMAI(OooO0OO oooO0OO, long j, long j2) {
        OooOO0O eyd3OXAZgV = oooO0OO.state.eyd3OXAZgV();
        if (eyd3OXAZgV == null) {
            return false;
        }
        int length = eyd3OXAZgV.OyIbF7L6XB().OooO00o().BsUTWEAMAI().length();
        int OooOO0o = eyd3OXAZgV.OooOO0o(j);
        int OooOO0o2 = eyd3OXAZgV.OooOO0o(j2);
        int i = length - 1;
        return (OooOO0o >= i && OooOO0o2 >= i) || (OooOO0o < 0 && OooOO0o2 < 0);
    }

    public final void DxDJysLV5r() {
        OooO oooO;
        C2362SJowARcXwM R7N8DF4OVS = this.state.R7N8DF4OVS();
        if (R7N8DF4OVS != null && (oooO = this.selectionRegistrar) != null) {
            ((OooOO0) oooO).OooOO0O(R7N8DF4OVS);
        }
    }

    public final void HISPj7KHQ7() {
        OooO oooO = this.selectionRegistrar;
        if (oooO != null) {
            C0301OooO0oO oooO0oO = this.state;
            C2364cWbN6pumKk cwbn6pumkk = new C2364cWbN6pumKk(oooO0oO.cWbN6pumKk(), new TextController$onRemembered$1$1(this), new TextController$onRemembered$1$2(this));
            ((OooOO0) oooO).OooOO0(cwbn6pumkk);
            oooO0oO.OooO0o0(cwbn6pumkk);
        }
    }

    public final void OooO00o(OooO oooO) {
        this.selectionRegistrar = oooO;
        OooO0O0 oooO0O0 = OyIbF7L6XB.o0000OO0;
        if (oooO != null) {
            if (oOOO0O0O.o00O0O.OooOO0O.HISPj7KHQ7()) {
                oOOO0O0O.o00O0O.OyIbF7L6XB oyIbF7L6XB = new oOOO0O0O.o00O0O.OyIbF7L6XB(this, oooO);
                this.o0000OO0 = oyIbF7L6XB;
                oooO0O0 = BsUTWEAMAI.eyd3OXAZgV(oooO0O0, oyIbF7L6XB, new TextController$update$2(this, (C9872eyd3OXAZgV<? super TextController$update$2>) null));
            } else {
                OooO00o oooO00o = new OooO00o(this, oooO);
                oooO0O0 = androidx.compose.ui.input.pointer.HISPj7KHQ7.HISPj7KHQ7(BsUTWEAMAI.eyd3OXAZgV(oooO0O0, oooO00o, new TextController$update$3(oooO00o, (C9872eyd3OXAZgV<? super TextController$update$3>) null)), oOOO0O0O.o00O0O.OooOO0.HISPj7KHQ7());
            }
        }
        this.selectionModifiers = oooO0O0;
    }

    public final void OyIbF7L6XB(oOOO0O0O.o00O0O.OooO0O0 oooO0O0) {
        if (this.state.OyIbF7L6XB() != oooO0O0) {
            this.state.OooO0oO(oooO0O0);
            this.semanticsModifier = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(OyIbF7L6XB.o0000OO0, false, new TextController$createSemanticsModifierFor$1(this.state.OyIbF7L6XB().OyIbF7L6XB(), this));
        }
    }

    public final OooOOO0 R7N8DF4OVS() {
        return this.measurePolicy;
    }

    public final C0301OooO0oO SJowARcXwM() {
        return this.state;
    }

    public final void Wja3o2vx62() {
        OooO oooO;
        C2362SJowARcXwM R7N8DF4OVS = this.state.R7N8DF4OVS();
        if (R7N8DF4OVS != null && (oooO = this.selectionRegistrar) != null) {
            ((OooOO0) oooO).OooOO0O(R7N8DF4OVS);
        }
    }

    public final OooO0O0 cWbN6pumKk() {
        return this.coreModifiers.OoooO0O(this.semanticsModifier).OoooO0O(this.selectionModifiers);
    }
}
