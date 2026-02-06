package oOOO0O0O.o00ooo0;

import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinSdk;

/* renamed from: oOOO0O0O.o00ooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3431eyd3OXAZgV implements Runnable {
    public final /* synthetic */ k o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AppLovinSdk.SdkInitializationListener o0000OOO;

    public /* synthetic */ C3431eyd3OXAZgV(k kVar, AppLovinSdk.SdkInitializationListener sdkInitializationListener, int i) {
        this.o0000OO0 = i;
        this.o0000OO = kVar;
        this.o0000OOO = sdkInitializationListener;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.a(this.o0000OOO);
                return;
            default:
                this.o0000OO.b(this.o0000OOO);
                return;
        }
    }
}
