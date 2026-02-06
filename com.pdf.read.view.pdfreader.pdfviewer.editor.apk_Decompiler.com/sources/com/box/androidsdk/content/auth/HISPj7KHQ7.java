package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.models.BoxSession;
import java.util.Locale;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000Oo.eyd3OXAZgV;
import oOOO0O0O.o0O000o0.Wja3o2vx62;

public final class HISPj7KHQ7 extends oOOO0O0O.o0O000O.HISPj7KHQ7 {
    public HISPj7KHQ7(BoxSession boxSession) {
        super(boxSession);
        this.Wja3o2vx62 = "https://api.box.com";
    }

    public final String HISPj7KHQ7() {
        BoxSession boxSession = this.HISPj7KHQ7;
        return (boxSession == null || boxSession.f() == null || boxSession.f().f() == null) ? super.HISPj7KHQ7() : C0810OooO0o.OooO0o("https://api.", boxSession.f().f());
    }

    public final BoxApiAuthentication$BoxRevokeAuthRequest eyd3OXAZgV(String str, String str2, String str3) {
        Locale locale = Locale.ENGLISH;
        BoxApiAuthentication$BoxRevokeAuthRequest boxApiAuthentication$BoxRevokeAuthRequest = new BoxApiAuthentication$BoxRevokeAuthRequest(this.HISPj7KHQ7, C2371HISPj7KHQ7.OyIbF7L6XB(HISPj7KHQ7(), "/oauth2/revoke"), str, str2, str3);
        boxApiAuthentication$BoxRevokeAuthRequest.a((Wja3o2vx62) new eyd3OXAZgV(boxApiAuthentication$BoxRevokeAuthRequest, 0));
        return boxApiAuthentication$BoxRevokeAuthRequest;
    }
}
