package oOOO0O0O.OooOoo;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.supportv1.v7.appcompat.R;
import android.view.LayoutInflater;

/* renamed from: oOOO0O0O.OooOoo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0480DxDJysLV5r extends ContextWrapper {
    private LayoutInflater mInflater;
    private Configuration mOverrideConfiguration;
    private Resources mResources;
    private Resources.Theme mTheme;
    private int mThemeResource;

    public C0480DxDJysLV5r(Context context, int i) {
        super(context);
        this.mThemeResource = i;
    }

    public final int HISPj7KHQ7() {
        return this.mThemeResource;
    }

    public final void Wja3o2vx62() {
        if (this.mTheme == null) {
            this.mTheme = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.mTheme.setTo(theme);
            }
        }
        this.mTheme.applyStyle(this.mThemeResource, true);
    }

    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    public final Resources getResources() {
        if (this.mResources == null) {
            Configuration configuration = this.mOverrideConfiguration;
            this.mResources = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.mResources;
    }

    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.mInflater == null) {
            this.mInflater = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.mInflater;
    }

    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.mTheme;
        if (theme != null) {
            return theme;
        }
        if (this.mThemeResource == 0) {
            this.mThemeResource = R.style.Theme_AppCompat_Light;
        }
        Wja3o2vx62();
        return this.mTheme;
    }

    public final void setTheme(int i) {
        if (this.mThemeResource != i) {
            this.mThemeResource = i;
            Wja3o2vx62();
        }
    }
}
