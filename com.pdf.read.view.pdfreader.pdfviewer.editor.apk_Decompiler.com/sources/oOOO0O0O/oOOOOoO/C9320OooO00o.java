package oOOO0O0O.oOOOOoo;

import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;

/* renamed from: oOOO0O0O.oOOOOoo.OooO00o  reason: case insensitive filesystem */
public final class C9320OooO00o implements C9353Oooo00O {
    private String email;
    private String name;
    private String sdkGuid;

    public C9320OooO00o(C9380OyIbF7L6XB oyIbF7L6XB, String str) {
        if (C7545DxDJysLV5r.eyd3OXAZgV(str)) {
            this.sdkGuid = "";
            C7543eyd3OXAZgV.OyIbF7L6XB("ApiAnonymousIdentity", "SdkGuid cannot be null or empty.", new Object[0]);
        } else {
            this.sdkGuid = str;
        }
        if (oyIbF7L6XB == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB("ApiAnonymousIdentity", "Identity is null.", new Object[0]);
            return;
        }
        this.email = oyIbF7L6XB.HISPj7KHQ7();
        this.name = oyIbF7L6XB.Wja3o2vx62();
    }
}
