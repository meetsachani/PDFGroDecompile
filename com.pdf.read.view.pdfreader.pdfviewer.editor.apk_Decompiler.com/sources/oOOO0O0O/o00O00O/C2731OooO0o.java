package oOOO0O0O.o00o00o;

import android.webkit.SafeBrowsingResponse;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;

/* renamed from: oOOO0O0O.o00o00o.OooO0o  reason: case insensitive filesystem */
public final class C2731OooO0o {
    private SafeBrowsingResponseBoundaryInterface mBoundaryInterface;
    private SafeBrowsingResponse mFrameworksImpl;

    public C2731OooO0o(SafeBrowsingResponse safeBrowsingResponse) {
        this.mFrameworksImpl = safeBrowsingResponse;
    }

    public final void HISPj7KHQ7() {
        C2738OooOOO.eyd3OXAZgV.getClass();
        if (this.mFrameworksImpl == null) {
            this.mFrameworksImpl = C2740OooOOOO.HISPj7KHQ7.HISPj7KHQ7(Proxy.getInvocationHandler(this.mBoundaryInterface));
        }
        C2745OyIbF7L6XB.BsUTWEAMAI(this.mFrameworksImpl, true);
    }

    public C2731OooO0o(InvocationHandler invocationHandler) {
        this.mBoundaryInterface = (SafeBrowsingResponseBoundaryInterface) Wja3o2vx62.OooO0o0(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }
}
