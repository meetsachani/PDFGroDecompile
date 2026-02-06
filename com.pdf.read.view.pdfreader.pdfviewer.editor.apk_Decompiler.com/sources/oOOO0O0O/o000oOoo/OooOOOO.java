package oOOO0O0O.o000Oooo;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.Oooo000.cWbN6pumKk;
import oOOO0O0O.o000ooo0.OooOOO;

public final class OooOOOO {
    private final CopyOnWriteArrayList<C1520OooOOOo> mMenuProviders = new CopyOnWriteArrayList<>();
    private final Runnable mOnInvalidateMenuCallback;
    private final Map<C1520OooOOOo, OooOOO> mProviderToLifecycleContainers = new HashMap();

    public OooOOOO(Runnable runnable) {
        this.mOnInvalidateMenuCallback = runnable;
    }

    public static /* synthetic */ void HISPj7KHQ7(OooOOOO oooOOOO, Lifecycle.State state, C1520OooOOOo oooOOOo, Lifecycle.Event event) {
        oooOOOO.getClass();
        if (event == Lifecycle.Event.upTo(state)) {
            oooOOOO.Wja3o2vx62(oooOOOo);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            oooOOOO.OyIbF7L6XB(oooOOOo);
        } else if (event == Lifecycle.Event.downFrom(state)) {
            oooOOOO.mMenuProviders.remove(oooOOOo);
            oooOOOO.mOnInvalidateMenuCallback.run();
        }
    }

    public final void BsUTWEAMAI(Menu menu, MenuInflater menuInflater) {
        Iterator<C1520OooOOOo> it2 = this.mMenuProviders.iterator();
        while (it2.hasNext()) {
            ((OooOOO) it2.next()).HISPj7KHQ7.OooO(menu, menuInflater);
        }
    }

    public final void DxDJysLV5r(C1520OooOOOo oooOOOo, LifecycleOwner lifecycleOwner, Lifecycle.State state) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        OooOOO remove = this.mProviderToLifecycleContainers.remove(oooOOOo);
        if (remove != null) {
            remove.HISPj7KHQ7();
        }
        this.mProviderToLifecycleContainers.put(oooOOOo, new OooOOO(lifecycle, new OooOOO0(this, state, oooOOOo)));
    }

    public final void OyIbF7L6XB(C1520OooOOOo oooOOOo) {
        this.mMenuProviders.remove(oooOOOo);
        OooOOO remove = this.mProviderToLifecycleContainers.remove(oooOOOo);
        if (remove != null) {
            remove.HISPj7KHQ7();
        }
        this.mOnInvalidateMenuCallback.run();
    }

    public final void R7N8DF4OVS(Menu menu) {
        Iterator<C1520OooOOOo> it2 = this.mMenuProviders.iterator();
        while (it2.hasNext()) {
            ((OooOOO) it2.next()).HISPj7KHQ7.OooOOOo(menu);
        }
    }

    public final void SJowARcXwM(Menu menu) {
        Iterator<C1520OooOOOo> it2 = this.mMenuProviders.iterator();
        while (it2.hasNext()) {
            ((OooOOO) it2.next()).HISPj7KHQ7.OooOOoo(menu);
        }
    }

    public final void Wja3o2vx62(C1520OooOOOo oooOOOo) {
        this.mMenuProviders.add(oooOOOo);
        this.mOnInvalidateMenuCallback.run();
    }

    public final boolean cWbN6pumKk(MenuItem menuItem) {
        Iterator<C1520OooOOOo> it2 = this.mMenuProviders.iterator();
        while (it2.hasNext()) {
            if (((OooOOO) it2.next()).HISPj7KHQ7.OooOOOO(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void eyd3OXAZgV(C1520OooOOOo oooOOOo, LifecycleOwner lifecycleOwner) {
        Wja3o2vx62(oooOOOo);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        OooOOO remove = this.mProviderToLifecycleContainers.remove(oooOOOo);
        if (remove != null) {
            remove.HISPj7KHQ7();
        }
        this.mProviderToLifecycleContainers.put(oooOOOo, new OooOOO(lifecycle, new cWbN6pumKk(2, this, oooOOOo)));
    }
}
