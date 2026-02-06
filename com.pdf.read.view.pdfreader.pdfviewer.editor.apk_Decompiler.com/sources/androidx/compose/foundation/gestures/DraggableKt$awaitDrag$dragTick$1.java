package androidx.compose.foundation.gestures;

import androidx.core.app.NotificationCompat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0926cWbN6pumKk;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O.SJowARcXwM;
import oOOO0O0O.o0000O.cWbN6pumKk;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;

final class DraggableKt$awaitDrag$dragTick$1 extends Lambda implements Function1<C1415OooO0oO, Unit> {
    final /* synthetic */ C8526OooO0oo $channel;
    final /* synthetic */ Orientation $orientation;
    final /* synthetic */ boolean $reverseDirection;
    final /* synthetic */ cWbN6pumKk $velocityTracker;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DraggableKt$awaitDrag$dragTick$1(cWbN6pumKk cwbn6pumkk, Orientation orientation, C8526OooO0oo oooO0oo, boolean z) {
        super(1);
        this.$velocityTracker = cwbn6pumkk;
        this.$orientation = orientation;
        this.$channel = oooO0oo;
        this.$reverseDirection = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1415OooO0oO) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, NotificationCompat.CATEGORY_EVENT);
        SJowARcXwM.HISPj7KHQ7(this.$velocityTracker, oooO0oO);
        long OoooO0O = C4651Wja3o2vx62.OoooO0O(oooO0oO, false);
        float cWbN6pumKk = this.$orientation == Orientation.Vertical ? eyd3OXAZgV.cWbN6pumKk(OoooO0O) : eyd3OXAZgV.R7N8DF4OVS(OoooO0O);
        oooO0oO.HISPj7KHQ7();
        C8526OooO0oo oooO0oo = this.$channel;
        if (this.$reverseDirection) {
            cWbN6pumKk *= (float) -1;
        }
        oooO0oo.SJowARcXwM(new C0926cWbN6pumKk(oooO0oO.BsUTWEAMAI(), cWbN6pumKk));
    }
}
