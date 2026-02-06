package oOOO0O0O.o000oOoO;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import oOOO0O0O.o000OOo0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o000oOoO.OooO0oO  reason: case insensitive filesystem */
public final class C1658OooO0oO {
    private static final int ACTIVITY_HEIGHT_MAX = 2;
    private static final int ACTIVITY_SIDE_SHEET_DECORATION_TYPE_MAX = 3;
    private static final int ACTIVITY_SIDE_SHEET_POSITION_MAX = 2;
    private static final int ACTIVITY_SIDE_SHEET_ROUNDED_CORNERS_POSITION_MAX = 2;
    private static final int CLOSE_BUTTON_POSITION_MAX = 2;
    private static final int COLOR_SCHEME_MAX = 2;
    private static final String EXTRA_USER_OPT_OUT_FROM_CUSTOM_TABS = "android.support.customtabs.extra.user_opt_out";
    private static final String HTTP_ACCEPT_LANGUAGE = "Accept-Language";
    private static final int MAX_TOOLBAR_CORNER_RADIUS_DP = 16;
    private static final int MAX_TOOLBAR_ITEMS = 5;
    private static final int SHARE_STATE_MAX = 2;
    public final Intent HISPj7KHQ7;
    public final Bundle Wja3o2vx62;

    public C1658OooO0oO(Intent intent, Bundle bundle) {
        this.HISPj7KHQ7 = intent;
        this.Wja3o2vx62 = bundle;
    }

    public final void HISPj7KHQ7(Context context, Uri uri) {
        Intent intent = this.HISPj7KHQ7;
        intent.setData(uri);
        Wja3o2vx62.startActivity(context, intent, this.Wja3o2vx62);
    }
}
