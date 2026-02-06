package oOOO0O0O.o00o00o;

import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;
import oOOO0O0O.o00o00o0.C2751BsUTWEAMAI;
import oOOO0O0O.o00o00o0.C2752DxDJysLV5r;
import oOOO0O0O.o00o00o0.C2754OooO00o;
import oOOO0O0O.o00o00o0.C2762eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00o00o.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C2749cWbN6pumKk {
    public static CharSequence BsUTWEAMAI(WebResourceError webResourceError) {
        return webResourceError.getDescription();
    }

    public static C2762eyd3OXAZgV DxDJysLV5r(WebMessage webMessage) {
        C2751BsUTWEAMAI[] bsUTWEAMAIArr;
        String data = webMessage.getData();
        WebMessagePort[] ports = webMessage.getPorts();
        if (ports == null) {
            bsUTWEAMAIArr = null;
        } else {
            C2751BsUTWEAMAI[] bsUTWEAMAIArr2 = new C2751BsUTWEAMAI[ports.length];
            for (int i = 0; i < ports.length; i++) {
                bsUTWEAMAIArr2[i] = new C2735OooOO0(ports[i]);
            }
            bsUTWEAMAIArr = bsUTWEAMAIArr2;
        }
        return new C2762eyd3OXAZgV(data, bsUTWEAMAIArr);
    }

    public static void HISPj7KHQ7(WebMessagePort webMessagePort) {
        webMessagePort.close();
    }

    public static void OooO00o(WebView webView, WebMessage webMessage, Uri uri) {
        webView.postWebMessage(webMessage, uri);
    }

    public static void OooO0O0(WebSettings webSettings, boolean z) {
        webSettings.setOffscreenPreRaster(z);
    }

    public static void OooO0OO(WebMessagePort webMessagePort, C2752DxDJysLV5r dxDJysLV5r) {
        webMessagePort.setWebMessageCallback(new C2723BsUTWEAMAI(0));
    }

    public static void OooO0Oo(WebMessagePort webMessagePort, C2752DxDJysLV5r dxDJysLV5r, Handler handler) {
        webMessagePort.setWebMessageCallback(new C2723BsUTWEAMAI(1), handler);
    }

    public static void OyIbF7L6XB(WebView webView, long j, C2754OooO00o oooO00o) {
        webView.postVisualStateCallback(j, new WebView.VisualStateCallback());
    }

    public static int R7N8DF4OVS(WebResourceError webResourceError) {
        return webResourceError.getErrorCode();
    }

    public static void SJowARcXwM(WebMessagePort webMessagePort, WebMessage webMessage) {
        webMessagePort.postMessage(webMessage);
    }

    public static WebMessage Wja3o2vx62(C2762eyd3OXAZgV eyd3oxazgv) {
        return new WebMessage(eyd3oxazgv.HISPj7KHQ7(), C2735OooOO0.HISPj7KHQ7(eyd3oxazgv.Wja3o2vx62()));
    }

    public static boolean cWbN6pumKk(WebSettings webSettings) {
        return webSettings.getOffscreenPreRaster();
    }

    public static WebMessagePort[] eyd3OXAZgV(WebView webView) {
        return webView.createWebMessageChannel();
    }
}
