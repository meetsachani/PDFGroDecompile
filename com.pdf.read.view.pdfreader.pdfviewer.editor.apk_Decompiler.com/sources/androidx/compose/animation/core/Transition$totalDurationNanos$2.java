package androidx.compose.animation.core;

import java.util.ListIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.Oooo000;
import oOOO0O0O.o000000.OooOOO;

final class Transition$totalDurationNanos$2 extends Lambda implements Function0<Long> {
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transition$totalDurationNanos$2(cWbN6pumKk cwbn6pumkk) {
        super(0);
        this.this$0 = cwbn6pumkk;
    }

    public final Long invoke() {
        ListIterator listIterator = this.this$0._animations.listIterator();
        long j = 0;
        while (true) {
            OooOOO oooOOO = (OooOOO) listIterator;
            if (!oooOOO.hasNext()) {
                break;
            }
            j = Math.max(j, ((Oooo000) oooOOO.next()).Wja3o2vx62().DxDJysLV5r());
        }
        ListIterator listIterator2 = this.this$0._transitions.listIterator();
        while (true) {
            OooOOO oooOOO2 = (OooOOO) listIterator2;
            if (!oooOOO2.hasNext()) {
                return Long.valueOf(j);
            }
            j = Math.max(j, ((cWbN6pumKk) oooOOO2.next()).OooO0Oo());
        }
    }
}
