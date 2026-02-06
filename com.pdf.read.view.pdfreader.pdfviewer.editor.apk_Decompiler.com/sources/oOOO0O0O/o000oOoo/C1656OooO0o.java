package oOOO0O0O.o000oOoO;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import oOOO0O0O.o000OOO.DxDJysLV5r;

/* renamed from: oOOO0O0O.o000oOoO.OooO0o  reason: case insensitive filesystem */
public final class C1656OooO0o {
    private ArrayList<Bundle> mActionButtons;
    private ActivityOptions mActivityOptions;
    private SparseArray<Bundle> mColorSchemeParamBundles;
    private final C1650HISPj7KHQ7 mDefaultColorSchemeBuilder = new Object();
    private Bundle mDefaultColorSchemeBundle;
    private boolean mInstantAppsEnabled = true;
    private final Intent mIntent = new Intent("android.intent.action.VIEW");
    private ArrayList<Bundle> mMenuItems;
    private boolean mShareIdentity;
    private int mShareState = 0;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o000oOoO.HISPj7KHQ7, java.lang.Object] */
    public C1656OooO0o() {
    }

    public final void BsUTWEAMAI() {
        this.mIntent.putExtra("androidx.browser.customtabs.extra.CLOSE_BUTTON_POSITION", 2);
    }

    public final void DxDJysLV5r(Bitmap bitmap) {
        this.mIntent.putExtra("android.support.customtabs.extra.CLOSE_BUTTON_ICON", bitmap);
    }

    public final C1658OooO0oO HISPj7KHQ7() {
        Bundle bundle = null;
        if (!this.mIntent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle2 = new Bundle();
            bundle2.putBinder("android.support.customtabs.extra.SESSION", (IBinder) null);
            this.mIntent.putExtras(bundle2);
        }
        ArrayList<Bundle> arrayList = this.mMenuItems;
        if (arrayList != null) {
            this.mIntent.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
        }
        ArrayList<Bundle> arrayList2 = this.mActionButtons;
        if (arrayList2 != null) {
            this.mIntent.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
        }
        this.mIntent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.mInstantAppsEnabled);
        this.mIntent.putExtras(this.mDefaultColorSchemeBuilder.HISPj7KHQ7().HISPj7KHQ7());
        Bundle bundle3 = this.mDefaultColorSchemeBundle;
        if (bundle3 != null) {
            this.mIntent.putExtras(bundle3);
        }
        if (this.mColorSchemeParamBundles != null) {
            Bundle bundle4 = new Bundle();
            bundle4.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.mColorSchemeParamBundles);
            this.mIntent.putExtras(bundle4);
        }
        this.mIntent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.mShareState);
        int i = Build.VERSION.SDK_INT;
        String HISPj7KHQ7 = C1655OooO0Oo.HISPj7KHQ7();
        if (!TextUtils.isEmpty(HISPj7KHQ7)) {
            Bundle bundleExtra = this.mIntent.hasExtra("com.android.browser.headers") ? this.mIntent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", HISPj7KHQ7);
                this.mIntent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        if (i >= 34) {
            if (this.mActivityOptions == null) {
                this.mActivityOptions = C1654OooO0OO.HISPj7KHQ7();
            }
            C1657OooO0o0.HISPj7KHQ7(this.mActivityOptions, this.mShareIdentity);
        }
        ActivityOptions activityOptions = this.mActivityOptions;
        if (activityOptions != null) {
            bundle = activityOptions.toBundle();
        }
        return new C1658OooO0oO(this.mIntent, bundle);
    }

    public final void OooO(boolean z) {
        this.mIntent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z);
    }

    public C1656OooO0o OooO00o(int i) {
        OooO0O0(i, 0);
        return this;
    }

    public final void OooO0O0(int i, int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
        } else if (i2 < 0 || i2 > 2) {
            throw new IllegalArgumentException("Invalid value for the activityHeightResizeBehavior argument");
        } else {
            this.mIntent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i);
            this.mIntent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", i2);
        }
    }

    public C1656OooO0o OooO0OO(int i) {
        if (i > 0) {
            this.mIntent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_WIDTH_PX", i);
            return this;
        }
        throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
    }

    public final void OooO0Oo(boolean z) {
        this.mInstantAppsEnabled = z;
    }

    public final void OooO0o(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException("Invalid value for the shareState argument");
        }
        this.mShareState = i;
        if (i == 1) {
            this.mIntent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
        } else if (i == 2) {
            this.mIntent.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
        } else {
            this.mIntent.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
        }
    }

    public final void OooO0o0(C1662OooOO0o oooOO0o) {
        this.mIntent.setPackage(oooOO0o.eyd3OXAZgV().getPackageName());
        IBinder Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        PendingIntent DxDJysLV5r = oooOO0o.DxDJysLV5r();
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", Wja3o2vx62);
        if (DxDJysLV5r != null) {
            bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", DxDJysLV5r);
        }
        this.mIntent.putExtras(bundle);
    }

    public final void OooO0oO(boolean z) {
        this.mIntent.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z ? 1 : 0);
    }

    public final void OooO0oo(Context context, int i, int i2) {
        this.mActivityOptions = ActivityOptions.makeCustomAnimation(context, i, i2);
    }

    public final void OyIbF7L6XB(Context context, int i, int i2) {
        this.mIntent.putExtra("android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE", new DxDJysLV5r(ActivityOptions.makeCustomAnimation(context, i, i2)).HISPj7KHQ7());
    }

    public final void R7N8DF4OVS(C1667Wja3o2vx62 wja3o2vx62) {
        if (this.mColorSchemeParamBundles == null) {
            this.mColorSchemeParamBundles = new SparseArray<>();
        }
        this.mColorSchemeParamBundles.put(2, wja3o2vx62.HISPj7KHQ7());
    }

    public final void SJowARcXwM() {
        this.mIntent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_DOWNLOAD_BUTTON", true);
    }

    public final void Wja3o2vx62(int i) {
        if (i > 0) {
            this.mIntent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_SIDE_SHEET_BREAKPOINT_DP", i);
            return;
        }
        throw new IllegalArgumentException("Invalid value for the initialWidthPx argument");
    }

    public final void cWbN6pumKk(C1667Wja3o2vx62 wja3o2vx62) {
        this.mDefaultColorSchemeBundle = wja3o2vx62.HISPj7KHQ7();
    }

    public final void eyd3OXAZgV() {
        this.mIntent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", true);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o000oOoO.HISPj7KHQ7, java.lang.Object] */
    public C1656OooO0o(C1662OooOO0o oooOO0o) {
        if (oooOO0o != null) {
            OooO0o0(oooOO0o);
        }
    }
}
