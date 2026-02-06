package oOOO0O0O.o0O0o;

import com.airbnb.lottie.parser.moshi.HISPj7KHQ7;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0.C3226OooO0o0;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;

public abstract class OooOO0 {
    public static final C3214HISPj7KHQ7 HISPj7KHQ7 = C3214HISPj7KHQ7.HISPj7KHQ7(CampaignEx.JSON_KEY_AD_K);

    public static ArrayList HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, C3203cWbN6pumKk cwbn6pumkk, float f, C3453OooOoO0 oooOoO0, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (hISPj7KHQ7.OooOoOO() == JsonReader$Token.STRING) {
            cwbn6pumkk.HISPj7KHQ7("Lottie doesn't support expressions.");
            return arrayList;
        }
        hISPj7KHQ7.DxDJysLV5r();
        while (hISPj7KHQ7.OooO0oo()) {
            if (hISPj7KHQ7.Oooo00O(HISPj7KHQ7) != 0) {
                hISPj7KHQ7.Oooo0o();
            } else if (hISPj7KHQ7.OooOoOO() == JsonReader$Token.BEGIN_ARRAY) {
                hISPj7KHQ7.eyd3OXAZgV();
                if (hISPj7KHQ7.OooOoOO() == JsonReader$Token.NUMBER) {
                    arrayList.add(OooO.Wja3o2vx62(hISPj7KHQ7, cwbn6pumkk, f, oooOoO0, false, z));
                } else {
                    while (hISPj7KHQ7.OooO0oo()) {
                        arrayList.add(OooO.Wja3o2vx62(hISPj7KHQ7, cwbn6pumkk, f, oooOoO0, true, z));
                    }
                }
                hISPj7KHQ7.OyIbF7L6XB();
            } else {
                arrayList.add(OooO.Wja3o2vx62(hISPj7KHQ7, cwbn6pumkk, f, oooOoO0, false, z));
            }
        }
        hISPj7KHQ7.OooO0O0();
        Wja3o2vx62(arrayList);
        return arrayList;
    }

    public static void Wja3o2vx62(ArrayList arrayList) {
        int i;
        Object obj;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            C3312HISPj7KHQ7 hISPj7KHQ7 = (C3312HISPj7KHQ7) arrayList.get(i2);
            i2++;
            C3312HISPj7KHQ7 hISPj7KHQ72 = (C3312HISPj7KHQ7) arrayList.get(i2);
            hISPj7KHQ7.cWbN6pumKk = Float.valueOf(hISPj7KHQ72.R7N8DF4OVS);
            if (hISPj7KHQ7.Wja3o2vx62 == null && (obj = hISPj7KHQ72.HISPj7KHQ7) != null) {
                hISPj7KHQ7.Wja3o2vx62 = obj;
                if (hISPj7KHQ7 instanceof C3226OooO0o0) {
                    ((C3226OooO0o0) hISPj7KHQ7).SJowARcXwM();
                }
            }
        }
        C3312HISPj7KHQ7 hISPj7KHQ73 = (C3312HISPj7KHQ7) arrayList.get(i);
        if ((hISPj7KHQ73.HISPj7KHQ7 == null || hISPj7KHQ73.Wja3o2vx62 == null) && arrayList.size() > 1) {
            arrayList.remove(hISPj7KHQ73);
        }
    }
}
