package oOOO0O0O.o00o00o;

import android.os.Looper;
import android.webkit.TracingConfig;
import android.webkit.TracingController;
import android.webkit.WebView;
import java.io.OutputStream;
import java.util.concurrent.Executor;
import oOOO0O0O.o00o00o0.C2760Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o00o.OooO00o  reason: case insensitive filesystem */
public abstract class C2727OooO00o {
    public static void BsUTWEAMAI(String str) {
        WebView.setDataDirectorySuffix(str);
    }

    public static boolean DxDJysLV5r(TracingController tracingController) {
        return tracingController.isTracing();
    }

    public static TracingController HISPj7KHQ7() {
        return TracingController.getInstance();
    }

    public static void R7N8DF4OVS(TracingController tracingController, C2760Wja3o2vx62 wja3o2vx62) {
        new TracingConfig.Builder();
        throw null;
    }

    public static ClassLoader Wja3o2vx62() {
        return WebView.getWebViewClassLoader();
    }

    public static boolean cWbN6pumKk(TracingController tracingController, OutputStream outputStream, Executor executor) {
        return tracingController.stop(outputStream, executor);
    }

    public static Looper eyd3OXAZgV(WebView webView) {
        return webView.getWebViewLooper();
    }
}
