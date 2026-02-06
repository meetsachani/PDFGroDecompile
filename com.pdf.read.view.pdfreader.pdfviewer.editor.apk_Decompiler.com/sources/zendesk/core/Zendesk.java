package zendesk.core;

import android.content.Context;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOoo.C9321OooO0O0;
import oOOO0O0O.oOOOOoo.C9334OooOOOo;
import oOOO0O0O.oOOOOoo.C9348OooOooO;
import oOOO0O0O.oOOOOoo.C9353Oooo00O;
import oOOO0O0O.oOOOOoo.C9384cWbN6pumKk;
import oOOO0O0O.oOOOOoo.C9414o000Oo;
import oOOO0O0O.oOOOOoo.C9451o00oO0o;
import oOOO0O0O.oOOOOoo.C9452o00ooo;

public enum Zendesk {
    INSTANCE;
    
    private C9384cWbN6pumKk actionHandlerRegistry;
    private C9414o000Oo zendeskShadow;

    public static boolean checkConfig(Context context, String str, String str2, String str3) {
        if (context != null && C7545DxDJysLV5r.Wja3o2vx62(str, str2, str3)) {
            return true;
        }
        C7543eyd3OXAZgV.DxDJysLV5r("Zendesk", String.format("Invalid zendesk configuration provided | Context: %b | Url: %b | Application Id: %b | OauthClientId: %b", new Object[]{context, Boolean.valueOf(C7545DxDJysLV5r.HISPj7KHQ7(str)), Boolean.valueOf(C7545DxDJysLV5r.HISPj7KHQ7(str2)), Boolean.valueOf(C7545DxDJysLV5r.HISPj7KHQ7(str3))}), new Object[0]);
        return false;
    }

    public C9384cWbN6pumKk actionHandlerRegistry() {
        return this.actionHandlerRegistry;
    }

    public C9334OooOOOo coreModule() {
        return this.zendeskShadow.Wja3o2vx62();
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [java.lang.Object, oOOO0O0O.oOOOOoo.OooOoo] */
    public void init(Context context, String str, String str2, String str3) {
        checkConfig(context, str, str2, str3);
        C9321OooO0O0 oooO0O0 = new C9321OooO0O0(str2, str, str3);
        ? obj = new Object();
        obj.Wja3o2vx62(new C9451o00oO0o(context, oooO0O0));
        init(obj.HISPj7KHQ7(), oooO0O0);
    }

    public boolean isInitialized() {
        return this.zendeskShadow != null;
    }

    public void setIdentity(C9353Oooo00O oooo00O) {
        if (!isInitialized()) {
            C7543eyd3OXAZgV.DxDJysLV5r("Zendesk", "Cannot get set identity before SDK has been initialized. init() must be called before setIdentity(...).", new Object[0]);
        } else {
            this.zendeskShadow.DxDJysLV5r(oooo00O);
        }
    }

    public void init(C9452o00ooo o00ooo, C9321OooO0O0 oooO0O0) {
        C9414o000Oo o000oo = this.zendeskShadow;
        boolean z = o000oo != null;
        if (z) {
            o000oo.HISPj7KHQ7(oooO0O0);
        }
        C9414o000Oo HISPj7KHQ7 = ((C9348OooOooO) o00ooo).HISPj7KHQ7();
        HISPj7KHQ7.eyd3OXAZgV(oooO0O0, z);
        this.zendeskShadow = HISPj7KHQ7;
    }
}
