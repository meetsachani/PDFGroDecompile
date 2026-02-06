package android.supportv1.v7.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.supportv1.v4.app.FragmentActivity;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import oOOO0O0O.OooOoO0.OooOO0O;
import oOOO0O0O.OooOoO0.OyIbF7L6XB;
import oOOO0O0O.OooOoO0.SJowARcXwM;
import oOOO0O0O.OooOoo.OooO00o;
import oOOO0O0O.OooOooo.o00oO0O;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

public class AppCompatActivity extends FragmentActivity implements SJowARcXwM {
    private OyIbF7L6XB mDelegate;
    private Resources mResources;
    private int mThemeId = 0;

    public final void BsUTWEAMAI() {
        OooOO0O oooOO0O = (OooOO0O) eyd3OXAZgV();
        if (oooOO0O.o0000oOo instanceof Activity) {
            oooOO0O.OooOOo();
            oooOO0O.o0000oOO = null;
            oooOO0O.o000O000.setCallback(oooOO0O.o0000Oo0);
            oooOO0O.R7N8DF4OVS();
        }
    }

    public final C8258OooOO0 DxDJysLV5r() {
        ((OooOO0O) eyd3OXAZgV()).OooOOo();
        return null;
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        eyd3OXAZgV().Wja3o2vx62(view, layoutParams);
    }

    public final void closeOptionsMenu() {
        DxDJysLV5r();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        DxDJysLV5r();
        return super.dispatchKeyEvent(keyEvent);
    }

    public final OyIbF7L6XB eyd3OXAZgV() {
        if (this.mDelegate == null) {
            this.mDelegate = new OooOO0O(this, getWindow(), this);
        }
        return this.mDelegate;
    }

    public final View findViewById(int i) {
        OooOO0O oooOO0O = (OooOO0O) eyd3OXAZgV();
        oooOO0O.OooOOOO();
        return oooOO0O.o000O000.findViewById(i);
    }

    public final MenuInflater getMenuInflater() {
        OooOO0O oooOO0O = (OooOO0O) eyd3OXAZgV();
        if (oooOO0O.o0000oOO == null) {
            oooOO0O.OooOOo();
            oooOO0O.o0000oOO = new OooO00o(oooOO0O.o0000Oo);
        }
        return oooOO0O.o0000oOO;
    }

    public final Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i = o00oO0O.HISPj7KHQ7;
        }
        return resources == null ? super.getResources() : resources;
    }

    public final void invalidateOptionsMenu() {
        eyd3OXAZgV().R7N8DF4OVS();
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        eyd3OXAZgV().cWbN6pumKk(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(configuration, super.getResources().getDisplayMetrics());
        }
    }

    public final void onContentChanged() {
    }

    public void onCreate(Bundle bundle) {
        OyIbF7L6XB eyd3OXAZgV = eyd3OXAZgV();
        eyd3OXAZgV.BsUTWEAMAI();
        eyd3OXAZgV.SJowARcXwM(bundle);
        if (eyd3OXAZgV.eyd3OXAZgV() && this.mThemeId != 0) {
            onApplyThemeResource(getTheme(), this.mThemeId, false);
        }
        super.onCreate(bundle);
    }

    public void onDestroy() {
        super.onDestroy();
        eyd3OXAZgV().OyIbF7L6XB();
    }

    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        DxDJysLV5r();
        menuItem.getItemId();
        return false;
    }

    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((OooOO0O) eyd3OXAZgV()).OooOOOO();
    }

    public final void onPostResume() {
        super.onPostResume();
        ((OooOO0O) eyd3OXAZgV()).OooOOo();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        eyd3OXAZgV().OooO00o(bundle);
    }

    public void onStart() {
        super.onStart();
        ((OooOO0O) eyd3OXAZgV()).eyd3OXAZgV();
    }

    public void onStop() {
        super.onStop();
        eyd3OXAZgV().OooO0O0();
    }

    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        eyd3OXAZgV().OooO0oO(charSequence);
    }

    public final void openOptionsMenu() {
        DxDJysLV5r();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final void setContentView(int i) {
        eyd3OXAZgV().OooO0Oo(i);
    }

    public final void setTheme(int i) {
        super.setTheme(i);
        this.mThemeId = i;
    }

    public void setContentView(View view) {
        eyd3OXAZgV().OooO0o0(view);
    }

    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        eyd3OXAZgV().OooO0o(view, layoutParams);
    }
}
