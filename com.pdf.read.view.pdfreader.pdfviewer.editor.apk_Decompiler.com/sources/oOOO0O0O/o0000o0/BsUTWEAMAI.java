package oOOO0O0O.o0000O0;

import android.view.KeyEvent;
import androidx.compose.ui.focus.DxDJysLV5r;
import androidx.compose.ui.input.key.HISPj7KHQ7;
import androidx.compose.ui.node.R7N8DF4OVS;
import com.ironsource.e9;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O.OooOOO0;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.OooOo00;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI implements Wja3o2vx62, eyd3OXAZgV, OooOo00 {
    private DxDJysLV5r focusModifier;
    private androidx.compose.ui.node.BsUTWEAMAI layoutNode;
    private final Function1<Wja3o2vx62, Boolean> onKeyEvent;
    private final Function1<Wja3o2vx62, Boolean> onPreviewKeyEvent;
    private BsUTWEAMAI parent;

    public BsUTWEAMAI(Function1 function1, Function1 function12) {
        this.onKeyEvent = function1;
        this.onPreviewKeyEvent = function12;
    }

    public final boolean OooO0O0(KeyEvent keyEvent) {
        DxDJysLV5r Wja3o2vx62;
        androidx.compose.ui.node.BsUTWEAMAI o0ooOoO;
        C8255OooO0o0.OooOOO0(keyEvent, "keyEvent");
        DxDJysLV5r dxDJysLV5r = this.focusModifier;
        if (!(dxDJysLV5r == null || (Wja3o2vx62 = OooOOO0.Wja3o2vx62(dxDJysLV5r)) == null)) {
            R7N8DF4OVS OooOOOo = Wja3o2vx62.OooOOOo();
            BsUTWEAMAI bsUTWEAMAI = null;
            if (!(OooOOOo == null || (o0ooOoO = OooOOOo.o0ooOoO()) == null)) {
                oOOO0O0O.o0ooOO0.BsUTWEAMAI OooOOO0 = Wja3o2vx62.OooOOO0();
                int OooO0Oo = OooOOO0.OooO0Oo();
                if (OooO0Oo > 0) {
                    Object[] OooO0OO = OooOOO0.OooO0OO();
                    int i = 0;
                    do {
                        BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) OooO0OO[i];
                        if (C8255OooO0o0.OooO0o(bsUTWEAMAI2.R7N8DF4OVS(), o0ooOoO)) {
                            if (bsUTWEAMAI != null) {
                                androidx.compose.ui.node.BsUTWEAMAI R7N8DF4OVS = bsUTWEAMAI2.R7N8DF4OVS();
                                BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAI;
                                while (true) {
                                    if (!bsUTWEAMAI3.equals(bsUTWEAMAI2)) {
                                        bsUTWEAMAI3 = bsUTWEAMAI3.SJowARcXwM();
                                        if (bsUTWEAMAI3 != null) {
                                            if (!C8255OooO0o0.OooO0o(bsUTWEAMAI3.R7N8DF4OVS(), R7N8DF4OVS)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                            bsUTWEAMAI = bsUTWEAMAI2;
                        }
                        i++;
                    } while (i < OooO0Oo);
                }
                if (bsUTWEAMAI == null) {
                    bsUTWEAMAI = Wja3o2vx62.OooOOOO();
                }
            }
            if (bsUTWEAMAI != null) {
                if (bsUTWEAMAI.OooO0o0(keyEvent)) {
                    return true;
                }
                return bsUTWEAMAI.OooO0Oo(keyEvent);
            }
        }
        throw new IllegalStateException("KeyEvent can't be processed because this key input node is not active.".toString());
    }

    public final boolean OooO0Oo(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, "keyEvent");
        Function1<Wja3o2vx62, Boolean> function1 = this.onKeyEvent;
        Boolean invoke = function1 != null ? function1.invoke(new Wja3o2vx62(keyEvent)) : null;
        if (C8255OooO0o0.OooO0o(invoke, Boolean.TRUE)) {
            return invoke.booleanValue();
        }
        BsUTWEAMAI bsUTWEAMAI = this.parent;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI.OooO0Oo(keyEvent);
        }
        return false;
    }

    public final boolean OooO0o0(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, "keyEvent");
        BsUTWEAMAI bsUTWEAMAI = this.parent;
        Boolean valueOf = bsUTWEAMAI != null ? Boolean.valueOf(bsUTWEAMAI.OooO0o0(keyEvent)) : null;
        if (C8255OooO0o0.OooO0o(valueOf, Boolean.TRUE)) {
            return valueOf.booleanValue();
        }
        Function1<Wja3o2vx62, Boolean> function1 = this.onPreviewKeyEvent;
        if (function1 != null) {
            return function1.invoke(new Wja3o2vx62(keyEvent)).booleanValue();
        }
        return false;
    }

    public final void OooO0oo(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, e9.f);
        this.layoutNode = ((R7N8DF4OVS) oooO0Oo).o0ooOoO();
    }

    public final void OoooOO0(oOOO0O0O.o0000OOO.DxDJysLV5r dxDJysLV5r) {
        oOOO0O0O.o0ooOO0.BsUTWEAMAI OooOOO0;
        oOOO0O0O.o0ooOO0.BsUTWEAMAI OooOOO02;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "scope");
        DxDJysLV5r dxDJysLV5r2 = this.focusModifier;
        if (!(dxDJysLV5r2 == null || (OooOOO02 = dxDJysLV5r2.OooOOO0()) == null)) {
            OooOOO02.OooO(this);
        }
        DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) dxDJysLV5r.R7N8DF4OVS(androidx.compose.ui.focus.BsUTWEAMAI.eyd3OXAZgV());
        this.focusModifier = dxDJysLV5r3;
        if (!(dxDJysLV5r3 == null || (OooOOO0 = dxDJysLV5r3.OooOOO0()) == null)) {
            OooOOO0.Wja3o2vx62(this);
        }
        this.parent = (BsUTWEAMAI) dxDJysLV5r.R7N8DF4OVS(HISPj7KHQ7.HISPj7KHQ7());
    }

    public final androidx.compose.ui.node.BsUTWEAMAI R7N8DF4OVS() {
        return this.layoutNode;
    }

    public final BsUTWEAMAI SJowARcXwM() {
        return this.parent;
    }

    public final oOOO0O0O.o0000OOO.BsUTWEAMAI getKey() {
        return HISPj7KHQ7.HISPj7KHQ7();
    }

    public final Object getValue() {
        return this;
    }
}
