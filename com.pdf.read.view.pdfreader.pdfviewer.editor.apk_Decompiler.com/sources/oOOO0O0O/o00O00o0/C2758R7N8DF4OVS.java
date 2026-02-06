package oOOO0O0O.o00o00o0;

import android.content.Context;
import android.util.Log;
import android.webkit.WebResourceResponse;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o00o00o.C2728OooO0O0;

/* renamed from: oOOO0O0O.o00o00o0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2758R7N8DF4OVS {
    private C2728OooO0O0 mAssetHelper;

    public C2758R7N8DF4OVS(Context context) {
        this.mAssetHelper = new C2728OooO0O0(context);
    }

    public final WebResourceResponse HISPj7KHQ7(String str) {
        try {
            return new WebResourceResponse(C2728OooO0O0.HISPj7KHQ7(str), (String) null, this.mAssetHelper.Wja3o2vx62(str));
        } catch (IOException e) {
            Log.e("WebViewAssetLoader", "Error opening asset path: " + str, e);
            return new WebResourceResponse((String) null, (String) null, (InputStream) null);
        }
    }
}
