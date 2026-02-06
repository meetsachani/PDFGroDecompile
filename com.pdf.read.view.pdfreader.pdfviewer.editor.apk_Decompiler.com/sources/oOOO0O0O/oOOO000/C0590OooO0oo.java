package oOOO0O0O.Oooo000;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.DxDJysLV5r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.HISPj7KHQ7;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooo00.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooo000.OooO0oo  reason: case insensitive filesystem */
public class C0590OooO0oo extends Dialog implements LifecycleOwner, C0599OooOoO, SJowARcXwM {
    private LifecycleRegistry _lifecycleRegistry;
    private final DxDJysLV5r onBackPressedDispatcher = new DxDJysLV5r(new com.facebook.appevents.DxDJysLV5r(this, 14));
    private final cWbN6pumKk savedStateRegistryController = new cWbN6pumKk(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0590OooO0oo(Context context, int i) {
        super(context, i);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    public static void HISPj7KHQ7(C0590OooO0oo oooO0oo) {
        super.onBackPressed();
    }

    public final LifecycleRegistry Wja3o2vx62() {
        LifecycleRegistry lifecycleRegistry = this._lifecycleRegistry;
        if (lifecycleRegistry != null) {
            return lifecycleRegistry;
        }
        LifecycleRegistry lifecycleRegistry2 = new LifecycleRegistry(this);
        this._lifecycleRegistry = lifecycleRegistry2;
        return lifecycleRegistry2;
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(view, "view");
        eyd3OXAZgV();
        super.addContentView(view, layoutParams);
    }

    public final void eyd3OXAZgV() {
        Window window = getWindow();
        C8255OooO0o0.OooOO0(window);
        View decorView = window.getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window!!.decorView");
        ViewTreeLifecycleOwner.set(decorView, this);
        Window window2 = getWindow();
        C8255OooO0o0.OooOO0(window2);
        View decorView2 = window2.getDecorView();
        C8255OooO0o0.OooOO0o(decorView2, "window!!.decorView");
        androidx.activity.cWbN6pumKk.eyd3OXAZgV(decorView2, this);
        Window window3 = getWindow();
        C8255OooO0o0.OooOO0(window3);
        View decorView3 = window3.getDecorView();
        C8255OooO0o0.OooOO0o(decorView3, "window!!.decorView");
        HISPj7KHQ7.Wja3o2vx62(decorView3, this);
    }

    public final Lifecycle getLifecycle() {
        return Wja3o2vx62();
    }

    public final DxDJysLV5r getOnBackPressedDispatcher() {
        return this.onBackPressedDispatcher;
    }

    public final R7N8DF4OVS getSavedStateRegistry() {
        return this.savedStateRegistryController.HISPj7KHQ7();
    }

    public void onBackPressed() {
        this.onBackPressedDispatcher.OyIbF7L6XB();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            DxDJysLV5r dxDJysLV5r = this.onBackPressedDispatcher;
            OnBackInvokedDispatcher OooO0OO = getOnBackInvokedDispatcher();
            C8255OooO0o0.OooOO0o(OooO0OO, "onBackInvokedDispatcher");
            dxDJysLV5r.OooO00o(OooO0OO);
        }
        this.savedStateRegistryController.eyd3OXAZgV(bundle);
        Wja3o2vx62().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        C8255OooO0o0.OooOO0o(onSaveInstanceState, "super.onSaveInstanceState()");
        this.savedStateRegistryController.DxDJysLV5r(onSaveInstanceState);
        return onSaveInstanceState;
    }

    public void onStart() {
        super.onStart();
        Wja3o2vx62().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    public void onStop() {
        Wja3o2vx62().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    public void setContentView(int i) {
        eyd3OXAZgV();
        super.setContentView(i);
    }

    public void setContentView(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        eyd3OXAZgV();
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        C8255OooO0o0.OooOOO0(view, "view");
        eyd3OXAZgV();
        super.setContentView(view, layoutParams);
    }
}
