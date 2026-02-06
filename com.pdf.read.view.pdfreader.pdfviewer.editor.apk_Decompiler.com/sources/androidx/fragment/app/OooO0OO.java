package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import oOOO0O0O.o00Ooo00.BsUTWEAMAI;

public final /* synthetic */ class OooO0OO implements BsUTWEAMAI {
    public final /* synthetic */ FragmentActivity HISPj7KHQ7;

    public /* synthetic */ OooO0OO(FragmentActivity fragmentActivity) {
        this.HISPj7KHQ7 = fragmentActivity;
    }

    public final Bundle saveState() {
        String str = FragmentActivity.LIFECYCLE_TAG;
        FragmentActivity fragmentActivity = this.HISPj7KHQ7;
        fragmentActivity.markFragmentsCreated();
        fragmentActivity.mFragmentLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }
}
