package oOOO0O0O.oOo0000O;

import com.google.common.base.BsUTWEAMAI;
import java.util.Map;
import oOOO0O0O.oO00ooOo.C7604OooooO0;
import oOOO0O0O.oO00ooOo.C7617o000000o;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.C7629ooOO;
import oOOO0O0O.oO00ooOo.o00O0O;

/* renamed from: oOOO0O0O.oOo0000O.o000OooO  reason: case insensitive filesystem */
public final class C9686o000OooO extends o00O0O {
    public static final boolean HISPj7KHQ7 = (!BsUTWEAMAI.eyd3OXAZgV(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")) && Boolean.parseBoolean(System.getenv("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST")));
    private static final String SHUFFLE_ADDRESS_LIST_KEY = "shuffleAddressList";

    public C7617o000000o BsUTWEAMAI(Map map) {
        try {
            return new C7617o000000o((Object) new C9677o000Oo(C9659o0000Ooo.Wja3o2vx62(SHUFFLE_ADDRESS_LIST_KEY, map)));
        } catch (RuntimeException e) {
            C7622o0000oO OooO0O0 = C7622o0000oO.OooO00o.OooO0O0(e);
            return new C7617o000000o(OooO0O0.OooO0OO("Failed parsing configuration for " + Wja3o2vx62()));
        }
    }

    public boolean DxDJysLV5r() {
        return true;
    }

    public final C7629ooOO HISPj7KHQ7(C7604OooooO0 oooooO0) {
        return HISPj7KHQ7 ? new C9679o000Oo0O(oooooO0) : new C9685o000Ooo0(oooooO0);
    }

    public String Wja3o2vx62() {
        return "pick_first";
    }

    public int eyd3OXAZgV() {
        return 5;
    }
}
