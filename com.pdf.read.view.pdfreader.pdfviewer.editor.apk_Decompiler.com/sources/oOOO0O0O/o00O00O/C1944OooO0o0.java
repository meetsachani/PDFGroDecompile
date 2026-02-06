package oOOO0O0O.o00O00o;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import oOOO0O0O.o00O000.C1905Ooooo0o;
import oOOO0O0O.o00O00o0.C1961OooO0o0;
import oOOO0O0O.o0OOo0O.C4146OooO0o;
import oOOO0O0O.o0OOo0OO.OooO00o;
import oOOO0O0O.o0Ooo0oO.C5382OooOo;

/* renamed from: oOOO0O0O.o00O00o.OooO0o0  reason: case insensitive filesystem */
public final /* synthetic */ class C1944OooO0o0 implements C5382OooOo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1944OooO0o0(int i) {
        this.o0000OO0 = i;
    }

    public final Object get() {
        switch (this.o0000OO0) {
            case 0:
                return C1945OooO0oO.HISPj7KHQ7();
            case 1:
                return new C1961OooO0o0();
            case 2:
                return new C4146OooO0o();
            case 3:
                return OooO00o.HISPj7KHQ7();
            case 4:
                throw new IllegalStateException();
            default:
                try {
                    Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    Object invoke = cls.getMethod(InAppPurchaseConstants.METHOD_BUILD, (Class[]) null).invoke(cls.getConstructor((Class[]) null).newInstance((Object[]) null), (Object[]) null);
                    invoke.getClass();
                    return (C1905Ooooo0o) invoke;
                } catch (Exception e) {
                    throw new IllegalStateException(e);
                }
        }
    }
}
