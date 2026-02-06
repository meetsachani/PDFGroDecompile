package oOOO0O0O.oO0OO00O;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.vungle.ads.LinkError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.net.URISyntaxException;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM {
    @NotNull
    public static final SJowARcXwM INSTANCE = new SJowARcXwM();
    @NotNull
    private static final String TAG = "ExternalRouter";

    private SJowARcXwM() {
    }

    private final Intent getIntentFromUrl(String str, boolean z) {
        Intent intent = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    intent = Intent.parseUri(str, 0);
                }
            } catch (URISyntaxException e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "url format is not correct " + e.getLocalizedMessage());
            }
        }
        if (intent != null && z) {
            intent.setFlags(268435456);
        }
        return intent;
    }

    public static final boolean launch(@Nullable String str, @Nullable String str2, @NotNull Context context, @Nullable C7753OooO0oO oooO0oO, @Nullable R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (!((str == null || str.length() == 0) && (str2 == null || str2.length() == 0))) {
            boolean z = !(context instanceof Activity);
            try {
                SJowARcXwM sJowARcXwM = INSTANCE;
                return DxDJysLV5r.Companion.startWhenForeground(context, sJowARcXwM.getIntentFromUrl(str, z), sJowARcXwM.getIntentFromUrl(str2, z), r7n8df4ovs);
            } catch (Exception e) {
                if (str == null || str.length() == 0) {
                    new LinkError(Sdk$SDKError.Reason.LINK_COMMAND_OPEN_FAILED, C0810OooO0o.OooO0o("Fail to open ", str2)).setLogEntry$vungle_ads_release(oooO0oO).logErrorNoReturnValue$vungle_ads_release();
                } else {
                    new LinkError(Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED, C0810OooO0o.OooO0o("Fail to open ", str)).setLogEntry$vungle_ads_release(oooO0oO).logErrorNoReturnValue$vungle_ads_release();
                }
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "Error while opening url" + e.getLocalizedMessage());
                oooO0oo.d(TAG, "Cannot open url " + str2);
            }
        }
        return false;
    }

    public static /* synthetic */ boolean launch$default(String str, String str2, Context context, C7753OooO0oO oooO0oO, R7N8DF4OVS r7n8df4ovs, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            oooO0oO = null;
        }
        if ((i & 16) != 0) {
            r7n8df4ovs = null;
        }
        return launch(str, str2, context, oooO0oO, r7n8df4ovs);
    }
}
