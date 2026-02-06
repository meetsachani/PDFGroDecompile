package oOOO0O0O.oO00ooo0;

import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.o0Oooo.C5437BsUTWEAMAI;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00ooo0.OooO00o  reason: case insensitive filesystem */
public final class C7646OooO00o {
    public final /* synthetic */ OooO0OO HISPj7KHQ7;

    public C7646OooO00o(OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = oooO0OO;
    }

    public final void HISPj7KHQ7(o0OO00O o0oo00o, byte[] bArr) {
        C7767Wja3o2vx62.SJowARcXwM();
        try {
            String str = RemoteSettings.FORWARD_SLASH_STRING + this.HISPj7KHQ7.method.Wja3o2vx62();
            if (bArr != null) {
                this.HISPj7KHQ7.useGet = true;
                str = str + "?" + C5437BsUTWEAMAI.Wja3o2vx62().BsUTWEAMAI(bArr);
            }
            synchronized (this.HISPj7KHQ7.state.lock) {
                OooO0O0.OooOoOO(this.HISPj7KHQ7.state, o0oo00o, str);
            }
            C7767Wja3o2vx62.cWbN6pumKk();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }
}
