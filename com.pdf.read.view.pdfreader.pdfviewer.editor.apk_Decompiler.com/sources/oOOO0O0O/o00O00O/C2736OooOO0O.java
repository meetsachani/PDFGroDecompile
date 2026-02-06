package oOOO0O0O.o00o00o;

import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* renamed from: oOOO0O0O.o00o00o.OooOO0O  reason: case insensitive filesystem */
public final class C2736OooOO0O {
    private WebResourceErrorBoundaryInterface mBoundaryInterface;
    private WebResourceError mFrameworksImpl;

    public C2736OooOO0O(WebResourceError webResourceError) {
        this.mFrameworksImpl = webResourceError;
    }

    public final CharSequence HISPj7KHQ7() {
        C2738OooOOO.HISPj7KHQ7.getClass();
        if (this.mFrameworksImpl == null) {
            this.mFrameworksImpl = C2740OooOOOO.HISPj7KHQ7.eyd3OXAZgV(Proxy.getInvocationHandler(this.mBoundaryInterface));
        }
        return C2749cWbN6pumKk.BsUTWEAMAI(this.mFrameworksImpl);
    }

    public final int Wja3o2vx62() {
        C2738OooOOO.Wja3o2vx62.getClass();
        if (this.mFrameworksImpl == null) {
            this.mFrameworksImpl = C2740OooOOOO.HISPj7KHQ7.eyd3OXAZgV(Proxy.getInvocationHandler(this.mBoundaryInterface));
        }
        return C2749cWbN6pumKk.R7N8DF4OVS(this.mFrameworksImpl);
    }

    public C2736OooOO0O(InvocationHandler invocationHandler) {
        this.mBoundaryInterface = (WebResourceErrorBoundaryInterface) Wja3o2vx62.OooO0o0(WebResourceErrorBoundaryInterface.class, invocationHandler);
    }
}
