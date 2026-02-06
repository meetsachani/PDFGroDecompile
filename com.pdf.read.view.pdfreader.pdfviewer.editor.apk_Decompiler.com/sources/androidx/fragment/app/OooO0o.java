package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import androidx.activity.DxDJysLV5r;
import androidx.activity.result.HISPj7KHQ7;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.o000OOO.C1432OooOo0;
import oOOO0O0O.o000OOO.OooOo00;
import oOOO0O0O.o000OOo0.R7N8DF4OVS;
import oOOO0O0O.o000OOo0.cWbN6pumKk;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1519OooOO0o;
import oOOO0O0O.o000Oooo.C1520OooOOOo;
import oOOO0O0O.o000ooo0.C1842OooOo0O;
import oOOO0O0O.o000ooo0.OooO;
import oOOO0O0O.o00Ooo00.SJowARcXwM;

public final class OooO0o extends OooO implements R7N8DF4OVS, cWbN6pumKk, OooOo00, C1432OooOo0, ViewModelStoreOwner, C0599OooOoO, OooO00o, SJowARcXwM, C1842OooOo0O, C1519OooOO0o {
    public final /* synthetic */ FragmentActivity o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0o(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.o0000OO = fragmentActivity;
    }

    public final void HISPj7KHQ7(OooOO0O oooOO0O, Fragment fragment) {
        this.o0000OO.onAttachFragment(fragment);
    }

    public final View Wja3o2vx62(int i) {
        return this.o0000OO.findViewById(i);
    }

    public final void addMenuProvider(C1520OooOOOo oooOOOo) {
        this.o0000OO.addMenuProvider(oooOOOo);
    }

    public final void addOnConfigurationChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.addOnConfigurationChangedListener(wja3o2vx62);
    }

    public final void addOnMultiWindowModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.addOnMultiWindowModeChangedListener(wja3o2vx62);
    }

    public final void addOnPictureInPictureModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.addOnPictureInPictureModeChangedListener(wja3o2vx62);
    }

    public final void addOnTrimMemoryListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.addOnTrimMemoryListener(wja3o2vx62);
    }

    public final boolean eyd3OXAZgV() {
        Window window = this.o0000OO.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    public final HISPj7KHQ7 getActivityResultRegistry() {
        return this.o0000OO.getActivityResultRegistry();
    }

    public final Lifecycle getLifecycle() {
        return this.o0000OO.mFragmentLifecycleRegistry;
    }

    public final DxDJysLV5r getOnBackPressedDispatcher() {
        return this.o0000OO.getOnBackPressedDispatcher();
    }

    public final oOOO0O0O.o00Ooo00.R7N8DF4OVS getSavedStateRegistry() {
        return this.o0000OO.getSavedStateRegistry();
    }

    public final ViewModelStore getViewModelStore() {
        return this.o0000OO.getViewModelStore();
    }

    public final void removeMenuProvider(C1520OooOOOo oooOOOo) {
        this.o0000OO.removeMenuProvider(oooOOOo);
    }

    public final void removeOnConfigurationChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.removeOnConfigurationChangedListener(wja3o2vx62);
    }

    public final void removeOnMultiWindowModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.removeOnMultiWindowModeChangedListener(wja3o2vx62);
    }

    public final void removeOnPictureInPictureModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.removeOnPictureInPictureModeChangedListener(wja3o2vx62);
    }

    public final void removeOnTrimMemoryListener(C1505Wja3o2vx62 wja3o2vx62) {
        this.o0000OO.removeOnTrimMemoryListener(wja3o2vx62);
    }
}
