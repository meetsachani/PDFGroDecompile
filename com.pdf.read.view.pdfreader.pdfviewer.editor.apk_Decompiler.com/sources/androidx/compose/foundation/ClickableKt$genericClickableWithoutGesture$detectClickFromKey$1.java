package androidx.compose.foundation;

import android.view.KeyEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000O0.Wja3o2vx62;
import oOOO0O0O.o0000O0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ClickableKt$genericClickableWithoutGesture$detectClickFromKey$1 extends Lambda implements Function1<Wja3o2vx62, Boolean> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onClick;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$genericClickableWithoutGesture$detectClickFromKey$1(boolean z, Function0<Unit> function0) {
        super(1);
        this.$enabled = z;
        this.$onClick = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m48invokeZmokQxo(((Wja3o2vx62) obj).HISPj7KHQ7());
    }

    /* renamed from: invoke-ZmokQxo  reason: not valid java name */
    public final Boolean m48invokeZmokQxo(KeyEvent keyEvent) {
        boolean z;
        int OooO;
        C8255OooO0o0.OooOOO0(keyEvent, "it");
        if (this.$enabled) {
            int i = DxDJysLV5r.HISPj7KHQ7;
            if (DxDJysLV5r.OooOO0o(keyEvent) == eyd3OXAZgV.KeyUp && ((OooO = (int) (DxDJysLV5r.OooO(keyEvent) >> 32)) == 23 || OooO == 66 || OooO == 160)) {
                this.$onClick.invoke();
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
