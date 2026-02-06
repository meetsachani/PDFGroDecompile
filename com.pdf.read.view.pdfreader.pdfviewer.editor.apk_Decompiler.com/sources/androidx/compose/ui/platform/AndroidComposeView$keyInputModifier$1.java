package androidx.compose.ui.platform;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.HISPj7KHQ7;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000O0.Wja3o2vx62;
import oOOO0O0O.o0000O0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidComposeView$keyInputModifier$1 extends Lambda implements Function1<Wja3o2vx62, Boolean> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidComposeView$keyInputModifier$1(eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.this$0 = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m195invokeZmokQxo(((Wja3o2vx62) obj).HISPj7KHQ7());
    }

    /* renamed from: invoke-ZmokQxo  reason: not valid java name */
    public final Boolean m195invokeZmokQxo(KeyEvent keyEvent) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(keyEvent, "it");
        this.this$0.getClass();
        long OooO = DxDJysLV5r.OooO(keyEvent);
        boolean z = true;
        if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.Tab)) {
            hISPj7KHQ7 = new HISPj7KHQ7(keyEvent.isShiftPressed() ? HISPj7KHQ7.Previous : HISPj7KHQ7.Next);
        } else if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.DirectionRight)) {
            hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.Right);
        } else if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.DirectionLeft)) {
            hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.Left);
        } else if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.DirectionUp)) {
            hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.Up);
        } else if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.DirectionDown)) {
            hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.Down);
        } else {
            if (oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.DirectionCenter) ? true : oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.Enter) ? true : oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.NumPadEnter)) {
                hISPj7KHQ7 = new HISPj7KHQ7(HISPj7KHQ7.In);
            } else {
                hISPj7KHQ7 = oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.Back) ? true : oOOO0O0O.o0000O0.HISPj7KHQ7.OooO0O0(OooO, oOOO0O0O.o0000O0.HISPj7KHQ7.Escape) ? new HISPj7KHQ7(HISPj7KHQ7.Out) : null;
            }
        }
        if (hISPj7KHQ7 != null) {
            if (DxDJysLV5r.OooOO0o(keyEvent) != eyd3OXAZgV.KeyDown) {
                z = false;
            }
            if (z) {
                return Boolean.valueOf(((androidx.compose.ui.focus.eyd3OXAZgV) this.this$0.getFocusManager()).BsUTWEAMAI(hISPj7KHQ7.OooO00o()));
            }
        }
        return Boolean.FALSE;
    }
}
