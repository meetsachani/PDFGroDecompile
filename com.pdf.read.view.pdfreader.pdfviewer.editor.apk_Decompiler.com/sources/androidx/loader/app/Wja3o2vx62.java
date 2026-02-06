package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import oOOO0O0O.o00O0000.HISPj7KHQ7;
import oOOO0O0O.o00O0000.eyd3OXAZgV;
import oOOO0O0O.o0O0ooO.BsUTWEAMAI;

public final class Wja3o2vx62 extends oOOO0O0O.o00O0000.Wja3o2vx62 {
    private final LifecycleOwner mLifecycleOwner;
    private final LoaderManagerImpl$LoaderViewModel mLoaderViewModel;

    public Wja3o2vx62(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.mLifecycleOwner = lifecycleOwner;
        this.mLoaderViewModel = LoaderManagerImpl$LoaderViewModel.BsUTWEAMAI(viewModelStore);
    }

    public final void BsUTWEAMAI() {
        this.mLoaderViewModel.SJowARcXwM();
    }

    public final void DxDJysLV5r(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.mLoaderViewModel.Wja3o2vx62(str, printWriter, strArr);
    }

    public final void HISPj7KHQ7(int i) {
        if (this.mLoaderViewModel.cWbN6pumKk()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            eyd3OXAZgV R7N8DF4OVS = this.mLoaderViewModel.R7N8DF4OVS(i);
            if (R7N8DF4OVS != null) {
                R7N8DF4OVS.HISPj7KHQ7();
                this.mLoaderViewModel.OooO00o(i);
            }
        } else {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
    }

    public final BsUTWEAMAI eyd3OXAZgV(int i, Bundle bundle, HISPj7KHQ7 hISPj7KHQ7) {
        if (this.mLoaderViewModel.cWbN6pumKk()) {
            throw new IllegalStateException("Called while creating a loader");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            eyd3OXAZgV R7N8DF4OVS = this.mLoaderViewModel.R7N8DF4OVS(i);
            if (R7N8DF4OVS != null) {
                return R7N8DF4OVS.DxDJysLV5r(this.mLifecycleOwner, hISPj7KHQ7);
            }
            try {
                this.mLoaderViewModel.OooO0OO();
                BsUTWEAMAI eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV(bundle);
                if (eyd3OXAZgV != null) {
                    if (eyd3OXAZgV.getClass().isMemberClass()) {
                        if (!Modifier.isStatic(eyd3OXAZgV.getClass().getModifiers())) {
                            throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + eyd3OXAZgV);
                        }
                    }
                    eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(i, bundle, eyd3OXAZgV);
                    this.mLoaderViewModel.OyIbF7L6XB(i, eyd3oxazgv);
                    this.mLoaderViewModel.DxDJysLV5r();
                    return eyd3oxazgv.DxDJysLV5r(this.mLifecycleOwner, hISPj7KHQ7);
                }
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            } catch (Throwable th) {
                this.mLoaderViewModel.DxDJysLV5r();
                throw th;
            }
        } else {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooO0oO(this.mLifecycleOwner, sb);
        sb.append("}}");
        return sb.toString();
    }
}
