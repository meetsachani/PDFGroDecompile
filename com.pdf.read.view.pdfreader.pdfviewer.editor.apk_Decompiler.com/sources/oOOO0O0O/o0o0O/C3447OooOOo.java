package oOOO0O0O.o0O0o;

import com.airbnb.lottie.parser.moshi.Wja3o2vx62;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o0.OooO0OO;

/* renamed from: oOOO0O0O.o0O0o.OooOOo  reason: case insensitive filesystem */
public abstract class C3447OooOOo {
    private static final C3214HISPj7KHQ7 NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("nm", CampaignEx.JSON_KEY_AD_R, "hd");

    public static OooO0OO HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk) {
        boolean z = false;
        String str = null;
        C3276Wja3o2vx62 wja3o2vx622 = null;
        while (wja3o2vx62.OooO0oo()) {
            int Oooo00O = wja3o2vx62.Oooo00O(NAMES);
            if (Oooo00O == 0) {
                str = wja3o2vx62.OooOo0o();
            } else if (Oooo00O == 1) {
                wja3o2vx622 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, true);
            } else if (Oooo00O != 2) {
                wja3o2vx62.Oooo0o();
            } else {
                z = wja3o2vx62.OooOOO();
            }
        }
        if (z) {
            return null;
        }
        return new OooO0OO(str, wja3o2vx622);
    }
}
