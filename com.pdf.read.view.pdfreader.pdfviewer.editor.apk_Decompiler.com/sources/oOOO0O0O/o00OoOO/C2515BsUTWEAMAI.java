package oOOO0O0O.o00OoOo;

import com.facebook.appevents.UserDataStore;
import com.grow.common.utilities.debug.model.PlacementOpportunity;
import com.grow.common.utilities.debug.placement.PlacementTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

/* renamed from: oOOO0O0O.o00OoOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C2515BsUTWEAMAI implements Function1 {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2515BsUTWEAMAI(String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
    }

    public final Object invoke(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                C2628Wja3o2vx62 wja3o2vx62 = (C2628Wja3o2vx62) obj;
                C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
                wja3o2vx62.OooO0Oo(this.o0000OO);
                return Unit.INSTANCE;
            case 1:
                return PlacementTracker.recordAdFailure$lambda$6(this.o0000OO, (PlacementOpportunity) obj);
            default:
                String str = (String) obj;
                C8255OooO0o0.OooOOO0(str, "it");
                boolean o0000Ooo = OooOO0.o0000Ooo(str);
                String str2 = this.o0000OO;
                return o0000Ooo ? str.length() < str2.length() ? str2 : str : C2371HISPj7KHQ7.OyIbF7L6XB(str2, str);
        }
    }
}
