package oOOO0O0O.oOOOOoo;

import java.util.UUID;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import zendesk.core.AuthenticationType;

/* renamed from: oOOO0O0O.oOOOOoo.o00000oO  reason: case insensitive filesystem */
public final class C9389o00000oO implements C9351Oooo0 {
    private final C9325OooO0o0 identityStorage;

    public C9389o00000oO(C9325OooO0o0 oooO0o0) {
        this.identityStorage = oooO0o0;
    }

    public final Long BsUTWEAMAI() {
        return (Long) this.identityStorage.DxDJysLV5r(Long.class, "user_id");
    }

    public final C9316BsUTWEAMAI DxDJysLV5r() {
        return (C9316BsUTWEAMAI) this.identityStorage.DxDJysLV5r(C9316BsUTWEAMAI.class, "stored_token");
    }

    public final void HISPj7KHQ7() {
        this.identityStorage.clear();
    }

    public final void OooO00o(Long l) {
        if (l != null) {
            this.identityStorage.Wja3o2vx62(l, "user_id");
        }
    }

    public final String OooO0O0() {
        String uuid = UUID.randomUUID().toString();
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityStorage", "Generate new Blips BUID", new Object[0]);
        this.identityStorage.HISPj7KHQ7("blips_buid", uuid);
        return uuid;
    }

    public final void OyIbF7L6XB(String str) {
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityStorage", "Storing new UUID in preference store", new Object[0]);
        this.identityStorage.HISPj7KHQ7("uuid", str);
    }

    public final String R7N8DF4OVS() {
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityStorage", "Fetching UUID from preferences store", new Object[0]);
        String eyd3OXAZgV = this.identityStorage.eyd3OXAZgV("uuid");
        return C7545DxDJysLV5r.eyd3OXAZgV(eyd3OXAZgV) ? "" : eyd3OXAZgV;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.oOOOOoo.C9353Oooo00O r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r1 = "ZendeskIdentityStorage"
            if (r4 != 0) goto L_0x000d
            java.lang.String r4 = "identity is null, will not store the identity"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.DxDJysLV5r(r1, r4, r0)
            return
        L_0x000d:
            boolean r2 = r4 instanceof oOOO0O0O.oOOOOoo.C9380OyIbF7L6XB
            if (r2 == 0) goto L_0x001b
            java.lang.String r2 = "Storing anonymous identity"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.Wja3o2vx62(r1, r2, r0)
            zendesk.core.AuthenticationType r0 = zendesk.core.AuthenticationType.ANONYMOUS
            goto L_0x0028
        L_0x001b:
            boolean r2 = r4 instanceof oOOO0O0O.oOOOOoo.C9355Oooo0O0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            if (r2 == 0) goto L_0x002d
            java.lang.String r2 = "Storing jwt identity"
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.Wja3o2vx62(r1, r2, r0)
            zendesk.core.AuthenticationType r0 = zendesk.core.AuthenticationType.JWT
        L_0x0028:
            java.lang.String r0 = r0.getAuthenticationType()
            goto L_0x0033
        L_0x002d:
            java.lang.String r2 = "Unknown authentication type, identity will not be stored"
            oOOO0O0O.oO00ooO.C7543eyd3OXAZgV.DxDJysLV5r(r1, r2, r0)
            r0 = 0
        L_0x0033:
            if (r0 == 0) goto L_0x0043
            oOOO0O0O.oOOOOoo.OooO0o0 r1 = r3.identityStorage
            java.lang.String r2 = "zendesk-identity"
            r1.Wja3o2vx62(r4, r2)
            oOOO0O0O.oOOOOoo.OooO0o0 r4 = r3.identityStorage
            java.lang.String r1 = "zendesk-identity-type"
            r4.HISPj7KHQ7(r1, r0)
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOOOoo.C9389o00000oO.SJowARcXwM(oOOO0O0O.oOOOOoo.Oooo00O):void");
    }

    public final String Wja3o2vx62() {
        return this.identityStorage.eyd3OXAZgV("blips_buid");
    }

    public final void cWbN6pumKk(C9316BsUTWEAMAI bsUTWEAMAI) {
        this.identityStorage.Wja3o2vx62(bsUTWEAMAI, "stored_token");
    }

    public final C9353Oooo00O eyd3OXAZgV() {
        AuthenticationType authType;
        Class cls;
        C9325OooO0o0 oooO0o0;
        String eyd3OXAZgV = this.identityStorage.eyd3OXAZgV("zendesk-identity-type");
        if (C7545DxDJysLV5r.HISPj7KHQ7(eyd3OXAZgV) && (authType = AuthenticationType.getAuthType(eyd3OXAZgV)) != null) {
            int i = C9395o0000Ooo.HISPj7KHQ7[authType.ordinal()];
            if (i == 1) {
                C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityStorage", "Loading Jwt identity", new Object[0]);
                oooO0o0 = this.identityStorage;
                cls = C9355Oooo0O0.class;
            } else if (i == 2) {
                C7543eyd3OXAZgV.Wja3o2vx62("ZendeskIdentityStorage", "Loading Anonymous identity", new Object[0]);
                oooO0o0 = this.identityStorage;
                cls = C9380OyIbF7L6XB.class;
            }
            return (C9353Oooo00O) oooO0o0.DxDJysLV5r(cls, "zendesk-identity");
        }
        return null;
    }
}
