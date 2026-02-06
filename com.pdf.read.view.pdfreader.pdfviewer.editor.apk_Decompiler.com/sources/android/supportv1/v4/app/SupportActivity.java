package android.supportv1.v4.app;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.archv1.lifecycle.c$b;
import android.os.Bundle;
import android.supportv1.v4.util.SimpleArrayMap;
import android.view.KeyEvent;
import oOOO0O0O.OooOo0O.C0454DxDJysLV5r;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.R7N8DF4OVS.DxDJysLV5r;
import oOOO0O0O.R7N8DF4OVS.Wja3o2vx62;
import oOOO0O0O.R7N8DF4OVS.cWbN6pumKk;

public class SupportActivity extends Activity implements Wja3o2vx62, C0454DxDJysLV5r {
    private SimpleArrayMap<Class<Object>, Object> mExtraDataMap = new SimpleArrayMap<>();
    private DxDJysLV5r mLifecycleRegistry = new DxDJysLV5r(this);

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (getWindow().getDecorView() != null) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        }
        return superDispatchKeyEvent(keyEvent);
    }

    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (getWindow().getDecorView() != null) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public DxDJysLV5r getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i = cWbN6pumKk.o0000OO0;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager.findFragmentByTag("android.archv1.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new Fragment(), "android.archv1.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        this.mLifecycleRegistry.eyd3OXAZgV(c$b.CREATED);
        super.onSaveInstanceState(bundle);
    }

    public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }
}
