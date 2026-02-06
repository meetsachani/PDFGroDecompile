package oOOO0O0O.o00o00o0;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: oOOO0O0O.o00o00o0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C2757OyIbF7L6XB {
    private static final String TAG = "WebViewAssetLoader";
    private final List<C2759SJowARcXwM> mMatchers;

    public C2757OyIbF7L6XB(ArrayList arrayList) {
        this.mMatchers = arrayList;
    }

    public final WebResourceResponse HISPj7KHQ7(Uri uri) {
        C2758R7N8DF4OVS r7n8df4ovs;
        String str;
        Iterator<C2759SJowARcXwM> it2 = this.mMatchers.iterator();
        do {
            r7n8df4ovs = null;
            if (!it2.hasNext()) {
                return null;
            }
            C2759SJowARcXwM next = it2.next();
            next.getClass();
            boolean equals = uri.getScheme().equals("http");
            str = next.eyd3OXAZgV;
            if ((!equals || next.HISPj7KHQ7) && ((uri.getScheme().equals("http") || uri.getScheme().equals(TournamentShareDialogURIBuilder.scheme)) && uri.getAuthority().equals(next.Wja3o2vx62) && uri.getPath().startsWith(str))) {
                r7n8df4ovs = next.DxDJysLV5r;
                continue;
            }
        } while (r7n8df4ovs == null);
        return r7n8df4ovs.HISPj7KHQ7(uri.getPath().replaceFirst(str, ""));
    }
}
