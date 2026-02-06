package oOOO0O0O.o0O0o;

import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.airbnb.lottie.parser.moshi.Wja3o2vx62;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3226OooO0o0;
import oOOO0O0O.o00oo0Oo.C3266BsUTWEAMAI;
import oOOO0O0O.o00oo0Oo.C3272OooO0Oo;
import oOOO0O0O.o00oo0Oo.C3273OyIbF7L6XB;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

public abstract class HISPj7KHQ7 {
    private static final C3214HISPj7KHQ7 NAMES = C3214HISPj7KHQ7.HISPj7KHQ7(CampaignEx.JSON_KEY_AD_K, "x", "y");

    public static C3266BsUTWEAMAI HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk) {
        ArrayList arrayList = new ArrayList();
        if (wja3o2vx62.OooOoOO() == JsonReader$Token.BEGIN_ARRAY) {
            wja3o2vx62.eyd3OXAZgV();
            while (wja3o2vx62.OooO0oo()) {
                arrayList.add(new C3226OooO0o0(cwbn6pumkk, OooO.Wja3o2vx62(wja3o2vx62, cwbn6pumkk, C3320OooO0OO.eyd3OXAZgV(), R7N8DF4OVS.BsUTWEAMAI, wja3o2vx62.OooOoOO() == JsonReader$Token.BEGIN_OBJECT, false)));
            }
            wja3o2vx62.OyIbF7L6XB();
            OooOO0.Wja3o2vx62(arrayList);
        } else {
            arrayList.add(new C3312HISPj7KHQ7(C3444OooO0oo.Wja3o2vx62(wja3o2vx62, C3320OooO0OO.eyd3OXAZgV())));
        }
        return new C3266BsUTWEAMAI(arrayList);
    }

    public static C3272OooO0Oo Wja3o2vx62(Wja3o2vx62 wja3o2vx62, C3203cWbN6pumKk cwbn6pumkk) {
        wja3o2vx62.DxDJysLV5r();
        C3266BsUTWEAMAI bsUTWEAMAI = null;
        C3276Wja3o2vx62 wja3o2vx622 = null;
        boolean z = false;
        C3276Wja3o2vx62 wja3o2vx623 = null;
        while (wja3o2vx62.OooOoOO() != JsonReader$Token.END_OBJECT) {
            int Oooo00O = wja3o2vx62.Oooo00O(NAMES);
            if (Oooo00O != 0) {
                if (Oooo00O != 1) {
                    if (Oooo00O != 2) {
                        wja3o2vx62.Oooo0o0();
                        wja3o2vx62.Oooo0o();
                    } else if (wja3o2vx62.OooOoOO() == JsonReader$Token.STRING) {
                        wja3o2vx62.Oooo0o();
                    } else {
                        wja3o2vx622 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, true);
                    }
                } else if (wja3o2vx62.OooOoOO() == JsonReader$Token.STRING) {
                    wja3o2vx62.Oooo0o();
                } else {
                    wja3o2vx623 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0oO(wja3o2vx62, cwbn6pumkk, true);
                }
                z = true;
            } else {
                bsUTWEAMAI = HISPj7KHQ7(wja3o2vx62, cwbn6pumkk);
            }
        }
        wja3o2vx62.OooO0O0();
        if (z) {
            cwbn6pumkk.HISPj7KHQ7("Lottie doesn't support expressions.");
        }
        return bsUTWEAMAI != null ? bsUTWEAMAI : new C3273OyIbF7L6XB(wja3o2vx623, wja3o2vx622);
    }
}
