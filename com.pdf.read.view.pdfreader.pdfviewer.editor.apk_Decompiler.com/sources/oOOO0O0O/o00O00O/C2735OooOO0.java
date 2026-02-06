package oOOO0O0O.o00o00o;

import android.webkit.WebMessagePort;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import oOOO0O0O.o00o00o0.C2751BsUTWEAMAI;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.chromium.support_lib_boundary.WebMessagePortBoundaryInterface;

/* renamed from: oOOO0O0O.o00o00o.OooOO0  reason: case insensitive filesystem */
public final class C2735OooOO0 extends C2751BsUTWEAMAI {
    private WebMessagePortBoundaryInterface mBoundaryInterface;
    private WebMessagePort mFrameworksImpl;

    public C2735OooOO0(WebMessagePort webMessagePort) {
        this.mFrameworksImpl = webMessagePort;
    }

    public static WebMessagePort[] HISPj7KHQ7(C2751BsUTWEAMAI[] bsUTWEAMAIArr) {
        if (bsUTWEAMAIArr == null) {
            return null;
        }
        int length = bsUTWEAMAIArr.length;
        WebMessagePort[] webMessagePortArr = new WebMessagePort[length];
        for (int i = 0; i < length; i++) {
            C2735OooOO0 oooOO0 = bsUTWEAMAIArr[i];
            if (oooOO0.mFrameworksImpl == null) {
                oooOO0.mFrameworksImpl = C2740OooOOOO.HISPj7KHQ7.Wja3o2vx62(Proxy.getInvocationHandler(oooOO0.mBoundaryInterface));
            }
            webMessagePortArr[i] = oooOO0.mFrameworksImpl;
        }
        return webMessagePortArr;
    }

    public C2735OooOO0(InvocationHandler invocationHandler) {
        this.mBoundaryInterface = (WebMessagePortBoundaryInterface) Wja3o2vx62.OooO0o0(WebMessagePortBoundaryInterface.class, invocationHandler);
    }
}
