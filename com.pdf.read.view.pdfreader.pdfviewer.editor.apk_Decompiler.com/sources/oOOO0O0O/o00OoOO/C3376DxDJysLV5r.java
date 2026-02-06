package oOOO0O0O.o00ooOO;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* renamed from: oOOO0O0O.o00ooOO.DxDJysLV5r  reason: case insensitive filesystem */
public final /* synthetic */ class C3376DxDJysLV5r implements Runnable {
    public final /* synthetic */ WebView o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ String o0000OOO;

    public /* synthetic */ C3376DxDJysLV5r(WebView webView, String str, int i) {
        this.o0000OO0 = i;
        this.o0000OO = webView;
        this.o0000OOO = str;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.loadUrl(this.o0000OOO);
                return;
            default:
                this.o0000OO.evaluateJavascript(this.o0000OOO, (ValueCallback) null);
                return;
        }
    }
}
