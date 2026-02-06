package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import java.util.Locale;
import java.util.concurrent.Callable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.HISPj7KHQ7;
import oOOO0O0O.o0O000Oo.SJowARcXwM;

public final class Wja3o2vx62 implements Callable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ BoxSession o0000OO0;

    public Wja3o2vx62(String str, BoxSession boxSession) {
        this.o0000OO0 = boxSession;
        this.o0000OO = str;
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
    public final Object call() {
        BoxSession boxSession = this.o0000OO0;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(boxSession);
        String t = boxSession.t();
        String u = boxSession.u();
        Locale locale = Locale.ENGLISH;
        BoxApiAuthentication$BoxCreateAuthRequest boxApiAuthentication$BoxCreateAuthRequest = new BoxApiAuthentication$BoxCreateAuthRequest(boxSession, C2371HISPj7KHQ7.OyIbF7L6XB(hISPj7KHQ7.HISPj7KHQ7(), "/oauth2/token"), this.o0000OO, t, u);
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
        BoxAuthentication$BoxAuthenticationInfo.a(boxAuthentication$BoxAuthenticationInfo, boxSession.f());
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo2 = (BoxAuthentication$BoxAuthenticationInfo) boxApiAuthentication$BoxCreateAuthRequest.f();
        boxAuthentication$BoxAuthenticationInfo.b(boxAuthentication$BoxAuthenticationInfo2.b());
        boxAuthentication$BoxAuthenticationInfo.c(boxAuthentication$BoxAuthenticationInfo2.c());
        boxAuthentication$BoxAuthenticationInfo.a(boxAuthentication$BoxAuthenticationInfo2.d());
        boxAuthentication$BoxAuthenticationInfo.b(Long.valueOf(System.currentTimeMillis()));
        boxAuthentication$BoxAuthenticationInfo.a((BoxUser) new HISPj7KHQ7(new BoxSession(boxSession.b(), boxAuthentication$BoxAuthenticationInfo, null)).DxDJysLV5r().f());
        SJowARcXwM.DxDJysLV5r().BsUTWEAMAI(boxAuthentication$BoxAuthenticationInfo, boxSession.b());
        return boxAuthentication$BoxAuthenticationInfo;
    }
}
