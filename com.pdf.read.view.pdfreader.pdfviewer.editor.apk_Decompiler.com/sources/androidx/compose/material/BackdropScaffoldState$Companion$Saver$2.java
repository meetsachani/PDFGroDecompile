package androidx.compose.material;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2608eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BackdropScaffoldState$Companion$Saver$2 extends Lambda implements Function1<BackdropValue, C2608eyd3OXAZgV> {
    final /* synthetic */ C0832DxDJysLV5r $animationSpec;
    final /* synthetic */ Function1<BackdropValue, Boolean> $confirmStateChange;
    final /* synthetic */ C0328Oooo0o0 $snackbarHostState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackdropScaffoldState$Companion$Saver$2(C0832DxDJysLV5r dxDJysLV5r, Function1<? super BackdropValue, Boolean> function1, C0328Oooo0o0 oooo0o0) {
        super(1);
        this.$animationSpec = dxDJysLV5r;
        this.$confirmStateChange = function1;
        this.$snackbarHostState = oooo0o0;
    }

    public final C2608eyd3OXAZgV invoke(BackdropValue backdropValue) {
        C8255OooO0o0.OooOOO0(backdropValue, "it");
        return new C2608eyd3OXAZgV(backdropValue, this.$animationSpec, this.$confirmStateChange, this.$snackbarHostState);
    }
}
