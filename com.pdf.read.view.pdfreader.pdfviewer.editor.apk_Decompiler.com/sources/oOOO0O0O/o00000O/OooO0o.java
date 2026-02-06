package oOOO0O0O.o00000O;

import androidx.compose.ui.focus.DxDJysLV5r;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class OooO0o {
    /* access modifiers changed from: private */
    public static final OooO0o Default = new OooO0o();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private final BsUTWEAMAI focusRequesterModifierLocals = new BsUTWEAMAI(new C1084OooO0oo[16]);

    public final BsUTWEAMAI Wja3o2vx62() {
        return this.focusRequesterModifierLocals;
    }

    public final void eyd3OXAZgV() {
        if (this.focusRequesterModifierLocals.OooO0oO()) {
            BsUTWEAMAI bsUTWEAMAI = this.focusRequesterModifierLocals;
            int OooO0Oo = bsUTWEAMAI.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
                int i = 0;
                do {
                    DxDJysLV5r OooO0O0 = ((C1084OooO0oo) OooO0OO[i]).OooO0O0();
                    if (OooO0O0 != null) {
                        C8259OooOO0O.o0OoOo0(OooO0O0);
                    }
                    i++;
                } while (i < OooO0Oo);
                return;
            }
            return;
        }
        throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
    }
}
