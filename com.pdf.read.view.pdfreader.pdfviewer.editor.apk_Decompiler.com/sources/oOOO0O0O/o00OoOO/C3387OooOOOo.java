package oOOO0O0O.o00ooOO;

import android.view.View;
import com.applovin.impl.adview.g;
import com.applovin.impl.r1;
import com.applovin.impl.r7;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: oOOO0O0O.o00ooOO.OooOOOo  reason: case insensitive filesystem */
public final /* synthetic */ class C3387OooOOOo implements Runnable {
    public final /* synthetic */ g o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Runnable o0000OOO;

    public /* synthetic */ C3387OooOOOo(g gVar, Runnable runnable, int i) {
        this.o0000OO0 = i;
        this.o0000OO = gVar;
        this.o0000OOO = runnable;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                AppLovinSdkUtils.runOnUiThread(new C3387OooOOOo(this.o0000OO, this.o0000OOO, 2));
                return;
            case 1:
                r1.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                r7.a((View) this.o0000OO, 400, (Runnable) new C3387OooOOOo(this.o0000OO, this.o0000OOO, 1));
                return;
        }
    }
}
