package oOOO0O0O.o00OoOoo;

import com.google.firebase.messaging.Constants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.ListBuilder;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.o00OoOOo.C2511SJowARcXwM;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00OoOoo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2537Wja3o2vx62 {
    private static final String[] FTS_OPTIONS = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    public static final List HISPj7KHQ7(C2511SJowARcXwM sJowARcXwM) {
        int OooO0OO = C8252OooO0OO.OooO0OO(sJowARcXwM, "id");
        int OooO0OO2 = C8252OooO0OO.OooO0OO(sJowARcXwM, "seq");
        int OooO0OO3 = C8252OooO0OO.OooO0OO(sJowARcXwM, Constants.MessagePayloadKeys.FROM);
        int OooO0OO4 = C8252OooO0OO.OooO0OO(sJowARcXwM, "to");
        ListBuilder OooOo0o = C8368OooOo0o.OooOo0o();
        while (sJowARcXwM.OooO0O0()) {
            OooOo0o.add(new C2535HISPj7KHQ7((int) sJowARcXwM.getLong(OooO0OO), (int) sJowARcXwM.getLong(OooO0OO2), sJowARcXwM.DxDJysLV5r(OooO0OO3), sJowARcXwM.DxDJysLV5r(OooO0OO4)));
        }
        return OooOO0.o0000o0O(OooOo0o.build());
    }

    public static final C2533BsUTWEAMAI Wja3o2vx62(C2509HISPj7KHQ7 hISPj7KHQ7, String str, boolean z) {
        C2511SJowARcXwM eyd3OXAZgV = hISPj7KHQ7.o0000("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int OooO0OO = C8252OooO0OO.OooO0OO(eyd3OXAZgV, "seqno");
            int OooO0OO2 = C8252OooO0OO.OooO0OO(eyd3OXAZgV, BidResponsedEx.KEY_CID);
            int OooO0OO3 = C8252OooO0OO.OooO0OO(eyd3OXAZgV, "name");
            int OooO0OO4 = C8252OooO0OO.OooO0OO(eyd3OXAZgV, CampaignEx.JSON_KEY_DESC);
            if (!(OooO0OO == -1 || OooO0OO2 == -1 || OooO0OO3 == -1)) {
                if (OooO0OO4 != -1) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    while (eyd3OXAZgV.OooO0O0()) {
                        if (((int) eyd3OXAZgV.getLong(OooO0OO2)) >= 0) {
                            int i = (int) eyd3OXAZgV.getLong(OooO0OO);
                            String DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r(OooO0OO3);
                            String str2 = eyd3OXAZgV.getLong(OooO0OO4) > 0 ? "DESC" : "ASC";
                            linkedHashMap.put(Integer.valueOf(i), DxDJysLV5r);
                            linkedHashMap2.put(Integer.valueOf(i), str2);
                        }
                    }
                    Iterable<Map.Entry> o0000o0o = OooOO0.o0000o0o(linkedHashMap.entrySet(), new OyIbF7L6XB(8));
                    ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(o0000o0o, 10));
                    for (Map.Entry value : o0000o0o) {
                        arrayList.add((String) value.getValue());
                    }
                    List o0000oo0 = OooOO0.o0000oo0(arrayList);
                    Iterable<Map.Entry> o0000o0o2 = OooOO0.o0000o0o(linkedHashMap2.entrySet(), new OyIbF7L6XB(9));
                    ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(o0000o0o2, 10));
                    for (Map.Entry value2 : o0000o0o2) {
                        arrayList2.add((String) value2.getValue());
                    }
                    C2533BsUTWEAMAI bsUTWEAMAI = new C2533BsUTWEAMAI(str, o0000oo0, OooOO0.o0000oo0(arrayList2), z);
                    C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV, (Throwable) null);
                    return bsUTWEAMAI;
                }
            }
            C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV, (Throwable) null);
            return null;
        } catch (Throwable th) {
            C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV, th);
            throw th;
        }
    }
}
