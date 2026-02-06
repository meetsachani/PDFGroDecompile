package androidx.appcompat.app;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.activity.cWbN6pumKk;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.HISPj7KHQ7;
import oOOO0O0O.Oooo.C0574OooO00o;
import oOOO0O0O.Oooo.C0583Wja3o2vx62;
import oOOO0O0O.Oooo.C0585eyd3OXAZgV;
import oOOO0O0O.Oooo0o0.C0618HISPj7KHQ7;
import oOOO0O0O.Oooo0o0.C0621OooO0oO;
import oOOO0O0O.Oooo0o0.C0646OyIbF7L6XB;
import oOOO0O0O.Oooo0o0.C0649Wja3o2vx62;
import oOOO0O0O.Oooo0o0.OooO00o;
import oOOO0O0O.Oooo0o0.OooO0O0;
import oOOO0O0O.Oooo0o0.OooO0o;
import oOOO0O0O.Oooo0o0.OooOo;
import oOOO0O0O.OoooO0.o0000OO0;
import oOOO0O0O.o000OOO.C1437OooOoOO;
import oOOO0O0O.o000OOO.C1438OooOoo0;
import oOOO0O0O.o000OOO.OyIbF7L6XB;
import oOOO0O0O.o000OoOO.C1456BsUTWEAMAI;

public class AppCompatActivity extends FragmentActivity implements OooO0O0, C1437OooOoOO {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private C0621OooO0oO mDelegate;
    private Resources mResources;

    public AppCompatActivity() {
        getSavedStateRegistry().cWbN6pumKk(DELEGATE_TAG, new C0646OyIbF7L6XB(this, 0));
        addOnContextAvailableListener(new OooO00o(this));
    }

    public final void OooO0OO() {
        ViewTreeLifecycleOwner.set(getWindow().getDecorView(), this);
        ViewTreeViewModelStoreOwner.set(getWindow().getDecorView(), this);
        HISPj7KHQ7.Wja3o2vx62(getWindow().getDecorView(), this);
        cWbN6pumKk.eyd3OXAZgV(getWindow().getDecorView(), this);
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        OooO0OO();
        getDelegate().eyd3OXAZgV(view, layoutParams);
    }

    public void attachBaseContext(Context context) {
        super.attachBaseContext(getDelegate().BsUTWEAMAI(context));
    }

    public void closeOptionsMenu() {
        C0618HISPj7KHQ7 supportActionBar = getSupportActionBar();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (supportActionBar == null || !supportActionBar.HISPj7KHQ7()) {
            super.closeOptionsMenu();
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        C0618HISPj7KHQ7 supportActionBar = getSupportActionBar();
        if (keyCode != 82 || supportActionBar == null || !supportActionBar.OooO00o(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public <T extends View> T findViewById(int i) {
        OooOo oooOo = (OooOo) getDelegate();
        oooOo.Oooo000();
        return oooOo.o0000OOo.findViewById(i);
    }

    public C0621OooO0oO getDelegate() {
        if (this.mDelegate == null) {
            OooO0o oooO0o = C0621OooO0oO.o0000OO0;
            this.mDelegate = new OooOo(this, (Window) null, this, this);
        }
        return this.mDelegate;
    }

    public C0649Wja3o2vx62 getDrawerToggleDelegate() {
        ((OooOo) getDelegate()).getClass();
        return new com.moloco.sdk.acm.db.HISPj7KHQ7(18);
    }

    public MenuInflater getMenuInflater() {
        OooOo oooOo = (OooOo) getDelegate();
        if (oooOo.o0000OoO == null) {
            oooOo.Oooo0O0();
            C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
            oooOo.o0000OoO = new C0574OooO00o(hISPj7KHQ7 != null ? hISPj7KHQ7.BsUTWEAMAI() : oooOo.o0000OOO);
        }
        return oooOo.o0000OoO;
    }

    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i = o0000OO0.HISPj7KHQ7;
        }
        return resources == null ? super.getResources() : resources;
    }

    public C0618HISPj7KHQ7 getSupportActionBar() {
        OooOo oooOo = (OooOo) getDelegate();
        oooOo.Oooo0O0();
        return oooOo.o0000Oo;
    }

    public Intent getSupportParentActivityIntent() {
        return OyIbF7L6XB.HISPj7KHQ7(this);
    }

    public void invalidateOptionsMenu() {
        getDelegate().OooO0OO();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getDelegate().OooO0o0(configuration);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(C1438OooOoo0 oooOoo0) {
        oooOoo0.Wja3o2vx62(this);
    }

    public void onDestroy() {
        super.onDestroy();
        getDelegate().OooO0oO();
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void onLocalesChanged(C1456BsUTWEAMAI bsUTWEAMAI) {
    }

    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        C0618HISPj7KHQ7 supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.DxDJysLV5r() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    public boolean onMenuOpened(int i, Menu menu) {
        return super.onMenuOpened(i, menu);
    }

    public void onNightModeChanged(int i) {
    }

    public void onPanelClosed(int i, Menu menu) {
        super.onPanelClosed(i, menu);
    }

    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((OooOo) getDelegate()).Oooo000();
    }

    public void onPostResume() {
        super.onPostResume();
        OooOo oooOo = (OooOo) getDelegate();
        oooOo.Oooo0O0();
        C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0o(true);
        }
    }

    public void onPrepareSupportNavigateUpTaskStack(C1438OooOoo0 oooOoo0) {
    }

    public void onStart() {
        super.onStart();
        ((OooOo) getDelegate()).OooOo0O(true, false);
    }

    public void onStop() {
        super.onStop();
        OooOo oooOo = (OooOo) getDelegate();
        oooOo.Oooo0O0();
        C0618HISPj7KHQ7 hISPj7KHQ7 = oooOo.o0000Oo;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.OooO0o(false);
        }
    }

    public void onSupportActionModeFinished(C0585eyd3OXAZgV eyd3oxazgv) {
    }

    public void onSupportActionModeStarted(C0585eyd3OXAZgV eyd3oxazgv) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (supportShouldUpRecreateTask(supportParentActivityIntent)) {
            C1438OooOoo0 oooOoo0 = new C1438OooOoo0(this);
            onCreateSupportNavigateUpTaskStack(oooOoo0);
            onPrepareSupportNavigateUpTaskStack(oooOoo0);
            oooOoo0.BsUTWEAMAI();
            try {
                finishAffinity();
                return true;
            } catch (IllegalStateException unused) {
                finish();
                return true;
            }
        } else {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
    }

    public void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        getDelegate().OooOOoo(charSequence);
    }

    public C0585eyd3OXAZgV onWindowStartingSupportActionMode(C0583Wja3o2vx62 wja3o2vx62) {
        return null;
    }

    public void openOptionsMenu() {
        C0618HISPj7KHQ7 supportActionBar = getSupportActionBar();
        if (!getWindow().hasFeature(0)) {
            return;
        }
        if (supportActionBar == null || !supportActionBar.OooO0O0()) {
            super.openOptionsMenu();
        }
    }

    public void setContentView(int i) {
        OooO0OO();
        getDelegate().OooOOO0(i);
    }

    public void setSupportActionBar(Toolbar toolbar) {
        getDelegate().OooOOo0(toolbar);
    }

    @Deprecated
    public void setSupportProgress(int i) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z) {
    }

    public void setTheme(int i) {
        super.setTheme(i);
        getDelegate().OooOOo(i);
    }

    public C0585eyd3OXAZgV startSupportActionMode(C0583Wja3o2vx62 wja3o2vx62) {
        return getDelegate().OooOo00(wja3o2vx62);
    }

    public void supportInvalidateOptionsMenu() {
        getDelegate().OooO0OO();
    }

    public void supportNavigateUpTo(Intent intent) {
        navigateUpTo(intent);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().OooOO0(i);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return shouldUpRecreateTask(intent);
    }

    public void setContentView(View view) {
        OooO0OO();
        getDelegate().OooOOO(view);
    }

    public AppCompatActivity(int i) {
        super(i);
        getSavedStateRegistry().cWbN6pumKk(DELEGATE_TAG, new C0646OyIbF7L6XB(this, 0));
        addOnContextAvailableListener(new OooO00o(this));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        OooO0OO();
        getDelegate().OooOOOO(view, layoutParams);
    }
}
