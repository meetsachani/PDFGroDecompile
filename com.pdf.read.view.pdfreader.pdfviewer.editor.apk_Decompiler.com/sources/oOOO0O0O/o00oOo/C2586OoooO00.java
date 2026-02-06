package oOOO0O0O.o00Ooo;

import androidx.compose.material.C0329Oooo0oO;
import androidx.compose.material.C0333OoooO00;
import androidx.compose.material.ModalBottomSheetValue;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o0000O0O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.OoooO00  reason: case insensitive filesystem */
public final class C2586OoooO00 extends C0333OoooO00 {
    private final boolean isSkipHalfExpanded;
    private final HISPj7KHQ7 nestedScrollConnection;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2586OoooO00(ModalBottomSheetValue modalBottomSheetValue, C0832DxDJysLV5r dxDJysLV5r, boolean z, Function1 function1) {
        super(modalBottomSheetValue, dxDJysLV5r, function1);
        C8255OooO0o0.OooOOO0(modalBottomSheetValue, "initialValue");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        C8255OooO0o0.OooOOO0(function1, "confirmStateChange");
        this.isSkipHalfExpanded = z;
        if (!z || modalBottomSheetValue != ModalBottomSheetValue.HalfExpanded) {
            this.nestedScrollConnection = new C0329Oooo0oO(this);
            return;
        }
        throw new IllegalArgumentException("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.".toString());
    }

    public final HISPj7KHQ7 OooOo0O() {
        return this.nestedScrollConnection;
    }

    public final boolean OooOo0o() {
        return this.isSkipHalfExpanded;
    }
}
