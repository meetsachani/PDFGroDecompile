package oOOO0O0O.o00Ooo;

import androidx.compose.material.BackdropValue;
import androidx.compose.material.C0328Oooo0o0;
import androidx.compose.material.C0329Oooo0oO;
import androidx.compose.material.C0333OoooO00;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o0000O0O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2608eyd3OXAZgV extends C0333OoooO00 {
    private final HISPj7KHQ7 nestedScrollConnection = new C0329Oooo0oO(this);
    private final C0328Oooo0o0 snackbarHostState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2608eyd3OXAZgV(BackdropValue backdropValue, C0832DxDJysLV5r dxDJysLV5r, Function1 function1, C0328Oooo0o0 oooo0o0) {
        super(backdropValue, dxDJysLV5r, function1);
        C8255OooO0o0.OooOOO0(backdropValue, "initialValue");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animationSpec");
        C8255OooO0o0.OooOOO0(function1, "confirmStateChange");
        C8255OooO0o0.OooOOO0(oooo0o0, "snackbarHostState");
        this.snackbarHostState = oooo0o0;
    }

    public final HISPj7KHQ7 OooOo0O() {
        return this.nestedScrollConnection;
    }

    public final C0328Oooo0o0 OooOo0o() {
        return this.snackbarHostState;
    }
}
