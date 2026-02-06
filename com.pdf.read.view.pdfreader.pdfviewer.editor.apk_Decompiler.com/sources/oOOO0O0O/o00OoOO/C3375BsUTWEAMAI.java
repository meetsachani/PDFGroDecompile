package oOOO0O0O.o00ooOO;

import android.webkit.WebView;
import com.applovin.impl.b8;
import com.inmobi.media.C5927n2;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00ooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final /* synthetic */ class C3375BsUTWEAMAI implements Runnable {
    public final /* synthetic */ WebView o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3375BsUTWEAMAI(WebView webView, int i) {
        this.o0000OO0 = i;
        this.o0000OO = webView;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                b8.a(this.o0000OO);
                return;
            case 1:
                this.o0000OO.destroy();
                return;
            case 2:
                this.o0000OO.setVisibility(0);
                return;
            case 3:
                Wja3o2vx62.cWbN6pumKk(this.o0000OO);
                return;
            default:
                C5927n2.a(this.o0000OO);
                return;
        }
    }
}
