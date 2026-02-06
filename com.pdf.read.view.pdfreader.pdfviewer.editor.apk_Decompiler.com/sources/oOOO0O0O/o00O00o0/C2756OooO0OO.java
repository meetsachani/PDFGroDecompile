package oOOO0O0O.o00o00o0;

import android.net.Uri;
import android.webkit.WebView;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.Set;
import oOOO0O0O.o00o00o.C2726OooO;
import oOOO0O0O.o00o00o.C2738OooOOO;
import oOOO0O0O.o00o00o.C2741OooOOOo;
import oOOO0O0O.oOOO0OO0.HISPj7KHQ7;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o00o00o0.OooO0OO  reason: case insensitive filesystem */
public abstract class C2756OooO0OO {
    private static final Uri EMPTY_URI = Uri.parse("");
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Uri WILDCARD_URI = Uri.parse(Marker.ANY_MARKER);

    public static void DxDJysLV5r(WebView webView, String str) {
        if (C2738OooOOO.R7N8DF4OVS.eyd3OXAZgV()) {
            ((WebViewProviderBoundaryInterface) Wja3o2vx62(webView).o0000OO).removeWebMessageListener(str);
            return;
        }
        throw C2738OooOOO.HISPj7KHQ7();
    }

    public static void HISPj7KHQ7(WebView webView, String str, Set set, C2755OooO0O0 oooO0O0) {
        if (C2738OooOOO.R7N8DF4OVS.eyd3OXAZgV()) {
            eyd3OXAZgV Wja3o2vx62 = Wja3o2vx62(webView);
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(new C2726OooO(oooO0O0));
            ((WebViewProviderBoundaryInterface) Wja3o2vx62.o0000OO).addWebMessageListener(str, (String[]) set.toArray(new String[0]), hISPj7KHQ7);
            return;
        }
        throw C2738OooOOO.HISPj7KHQ7();
    }

    public static eyd3OXAZgV Wja3o2vx62(WebView webView) {
        WebViewProviderBoundaryInterface createWebView = C2741OooOOOo.HISPj7KHQ7.createWebView(webView);
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV();
        eyd3oxazgv.o0000OO = createWebView;
        return eyd3oxazgv;
    }

    public static String eyd3OXAZgV() {
        if (C2738OooOOO.SJowARcXwM.eyd3OXAZgV()) {
            return C2741OooOOOo.HISPj7KHQ7.getStatics().getVariationsHeader();
        }
        throw C2738OooOOO.HISPj7KHQ7();
    }
}
