package oOOO0O0O.o00OoOo;

import com.facebook.appevents.UserDataStore;
import com.grow.common.utilities.debug.model.PlacementPerformance;
import com.grow.common.utilities.debug.placement.PlacementTracker;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C2528eyd3OXAZgV implements Function1 {
    public final /* synthetic */ long o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2528eyd3OXAZgV(long j, int i) {
        this.o0000OO0 = i;
        this.o0000OO = j;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C2628Wja3o2vx62 wja3o2vx62 = (C2628Wja3o2vx62) obj;
                C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
                wja3o2vx62.o00000O(this.o0000OO);
                return null;
            default:
                return PlacementTracker.recordAdLoad$lambda$2(this.o0000OO, (PlacementPerformance) obj);
        }
    }
}
