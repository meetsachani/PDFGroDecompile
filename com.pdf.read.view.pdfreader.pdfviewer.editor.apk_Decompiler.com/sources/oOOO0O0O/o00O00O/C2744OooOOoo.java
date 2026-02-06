package oOOO0O0O.o00o00o;

import android.webkit.SafeBrowsingResponse;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* renamed from: oOOO0O0O.o00o00o.OooOOoo  reason: case insensitive filesystem */
public final class C2744OooOOoo {
    private final WebkitToCompatConverterBoundaryInterface mImpl;

    public C2744OooOOoo(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.mImpl = webkitToCompatConverterBoundaryInterface;
    }

    public final SafeBrowsingResponse HISPj7KHQ7(InvocationHandler invocationHandler) {
        return (SafeBrowsingResponse) this.mImpl.convertSafeBrowsingResponse(invocationHandler);
    }

    public final WebMessagePort Wja3o2vx62(InvocationHandler invocationHandler) {
        return (WebMessagePort) this.mImpl.convertWebMessagePort(invocationHandler);
    }

    public final WebResourceError eyd3OXAZgV(InvocationHandler invocationHandler) {
        return (WebResourceError) this.mImpl.convertWebResourceError(invocationHandler);
    }
}
