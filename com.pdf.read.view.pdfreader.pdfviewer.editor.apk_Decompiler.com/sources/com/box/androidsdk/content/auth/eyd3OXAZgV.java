package com.box.androidsdk.content.auth;

import android.content.Context;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.utils.HISPj7KHQ7;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000O.cWbN6pumKk;
import oOOO0O0O.o0O000Oo.BsUTWEAMAI;
import oOOO0O0O.o0O000Oo.R7N8DF4OVS;
import oOOO0O0O.o0O000Oo.SJowARcXwM;

public final class eyd3OXAZgV implements Callable {
    public final /* synthetic */ BoxAuthentication$BoxAuthenticationInfo o0000OO;
    public final /* synthetic */ BoxSession o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ SJowARcXwM o0000Oo;
    public final /* synthetic */ boolean o0000Oo0;

    public eyd3OXAZgV(SJowARcXwM sJowARcXwM, BoxSession boxSession, BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, String str, String str2, boolean z) {
        this.o0000Oo = sJowARcXwM;
        this.o0000OO0 = boxSession;
        this.o0000OO = boxAuthentication$BoxAuthenticationInfo;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = z;
    }

    /* JADX WARNING: type inference failed for: r5v15, types: [oOOO0O0O.o0O000O.HISPj7KHQ7, oOOO0O0O.o0O000O.BsUTWEAMAI] */
    public final Object call() {
        String str = this.o0000OOO;
        BoxSession boxSession = this.o0000OO0;
        boxSession.g();
        SJowARcXwM sJowARcXwM = this.o0000Oo;
        sJowARcXwM.getClass();
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = this.o0000OO;
        String c = boxAuthentication$BoxAuthenticationInfo.c() != null ? boxAuthentication$BoxAuthenticationInfo.c() : "";
        String t = boxSession.t() != null ? boxSession.t() : cWbN6pumKk.HISPj7KHQ7;
        String u = boxSession.u() != null ? boxSession.u() : cWbN6pumKk.Wja3o2vx62;
        boolean cWbN6pumKk = HISPj7KHQ7.cWbN6pumKk(t);
        String str2 = this.o0000OOo;
        if (cWbN6pumKk || HISPj7KHQ7.cWbN6pumKk(u)) {
            throw SJowARcXwM.HISPj7KHQ7(sJowARcXwM, boxSession, new BoxException("client id or secret not specified", 400, "{\"error\": \"bad_request\",\n  \"error_description\": \"client id or secret not specified\"}", (Throwable) null), boxAuthentication$BoxAuthenticationInfo, str2);
        }
        BoxSession boxSession2 = this.o0000OO0;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(boxSession2);
        Locale locale = Locale.ENGLISH;
        try {
            BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo2 = (BoxAuthentication$BoxAuthenticationInfo) new BoxApiAuthentication$BoxRefreshAuthRequest(boxSession2, C2371HISPj7KHQ7.OyIbF7L6XB(hISPj7KHQ7.HISPj7KHQ7(), "/oauth2/token"), c, t, u).f();
            if (boxAuthentication$BoxAuthenticationInfo2 != null) {
                boxAuthentication$BoxAuthenticationInfo2.b(Long.valueOf(System.currentTimeMillis()));
            }
            BoxAuthentication$BoxAuthenticationInfo.a(boxSession.f(), boxAuthentication$BoxAuthenticationInfo2);
            if (!this.o0000Oo0) {
                boxSession.g();
            } else {
                boxAuthentication$BoxAuthenticationInfo.a((BoxUser) new oOOO0O0O.o0O000O.HISPj7KHQ7(boxSession).DxDJysLV5r().f());
            }
            sJowARcXwM.OooO0o0(boxSession.b()).put(boxAuthentication$BoxAuthenticationInfo.g().b(), boxAuthentication$BoxAuthenticationInfo2);
            R7N8DF4OVS OyIbF7L6XB = sJowARcXwM.OyIbF7L6XB();
            ConcurrentHashMap OooO0O0 = sJowARcXwM.d;
            Context b2 = boxSession.b();
            OyIbF7L6XB.getClass();
            R7N8DF4OVS.eyd3OXAZgV(OooO0O0, b2);
            Iterator it2 = sJowARcXwM.c.iterator();
            while (it2.hasNext()) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) ((WeakReference) it2.next()).get();
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.a(boxAuthentication$BoxAuthenticationInfo2);
                }
            }
            if (!boxSession.e().equals(boxAuthentication$BoxAuthenticationInfo.g().b())) {
                boxSession.a(boxAuthentication$BoxAuthenticationInfo, (Exception) new BoxException("Session User Id has changed!"));
            }
            sJowARcXwM.e.remove(str);
            return boxAuthentication$BoxAuthenticationInfo;
        } catch (BoxException e) {
            sJowARcXwM.e.remove(str);
            throw SJowARcXwM.HISPj7KHQ7(sJowARcXwM, boxSession, e, boxAuthentication$BoxAuthenticationInfo, str2);
        }
    }
}
