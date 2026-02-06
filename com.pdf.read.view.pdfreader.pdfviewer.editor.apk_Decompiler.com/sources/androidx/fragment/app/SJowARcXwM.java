package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandleSupport;
import oOOO0O0O.o000ooo0.C1831OooO0Oo;

public final class SJowARcXwM extends C1831OooO0Oo {
    public final /* synthetic */ Fragment HISPj7KHQ7;

    public SJowARcXwM(Fragment fragment) {
        this.HISPj7KHQ7 = fragment;
    }

    public final void HISPj7KHQ7() {
        Fragment fragment = this.HISPj7KHQ7;
        fragment.mSavedStateRegistryController.Wja3o2vx62();
        SavedStateHandleSupport.enableSavedStateHandles(fragment);
        Bundle bundle = fragment.mSavedFragmentState;
        fragment.mSavedStateRegistryController.eyd3OXAZgV(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
