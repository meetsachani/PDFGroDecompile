package oOOO0O0O.Ooooo0o;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OOo.C1200OooO0oO;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo0o.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0899OyIbF7L6XB implements C0892OooO0oo {
    private final o00000O isFocused;
    private final o00000O isHovered;
    private final o00000O isPressed;

    public C0899OyIbF7L6XB(C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, C3036Oooo0oO oooo0oO3) {
        C8255OooO0o0.OooOOO0(oooo0oO, "isPressed");
        C8255OooO0o0.OooOOO0(oooo0oO2, "isHovered");
        C8255OooO0o0.OooOOO0(oooo0oO3, "isFocused");
        this.isPressed = oooo0oO;
        this.isHovered = oooo0oO2;
        this.isFocused = oooo0oO3;
    }

    public final void eyd3OXAZgV(C1200OooO0oO oooO0oO) {
        oooO0oO.DxDJysLV5r();
        if (((Boolean) this.isPressed.getValue()).booleanValue()) {
            C1286SJowARcXwM.OoooO00(oooO0oO, OooOO0O.OyIbF7L6XB(OooOO0O.Black, 0.3f), 0, oooO0oO.SJowARcXwM(), 0.0f, (C1093OooOO0o) null, 0, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        } else if (((Boolean) this.isHovered.getValue()).booleanValue() || ((Boolean) this.isFocused.getValue()).booleanValue()) {
            C1286SJowARcXwM.OoooO00(oooO0oO, OooOO0O.OyIbF7L6XB(OooOO0O.Black, 0.1f), 0, oooO0oO.SJowARcXwM(), 0.0f, (C1093OooOO0o) null, 0, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE);
        }
    }
}
