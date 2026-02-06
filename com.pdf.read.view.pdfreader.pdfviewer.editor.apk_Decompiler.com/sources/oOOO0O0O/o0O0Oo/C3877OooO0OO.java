package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.an;
import com.dropbox.core.e.g.aq;
import com.dropbox.core.f;
import com.dropbox.core.n;
import oOOO0O0O.o0O0o0O.OooO00o;
import oOOO0O0O.o0O0o0O.OooO0OO;
import oOOO0O0O.o0O0o0OO.C3836OooO00o;
import oOOO0O0O.o0O0o0o.C3856eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0O0oO.OooO0OO  reason: case insensitive filesystem */
public final class C3877OooO0OO extends OooO00o {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3877OooO0OO(C3836OooO00o oooO00o, C3856eyd3OXAZgV eyd3oxazgv, C3856eyd3OXAZgV eyd3oxazgv2, String str, int i) {
        super(oooO00o, eyd3oxazgv, eyd3oxazgv2, str);
        this.o0000OO0 = i;
    }

    public final f Wja3o2vx62(n nVar) {
        switch (this.o0000OO0) {
            case 0:
                return new aq("2/files/upload_session/append_v2", nVar.b(), nVar.c(), (OooO) nVar.a());
            case 1:
                return new an("2/files/upload_session/finish", nVar.b(), nVar.c(), (C3881OooO0oO) nVar.a());
            default:
                String b2 = nVar.b();
                OooO0OO c = nVar.c();
                return new f(b2, c, "Unexpected error response for \"upload_session/start\":" + nVar.a());
        }
    }
}
