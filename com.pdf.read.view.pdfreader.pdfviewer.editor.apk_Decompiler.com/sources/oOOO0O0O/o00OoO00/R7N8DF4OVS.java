package oOOO0O0O.o00Ooo00;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.OoooO.C0655DxDJysLV5r;
import oOOO0O0O.OoooO.C0657R7N8DF4OVS;
import oOOO0O0O.OoooO.C0658Wja3o2vx62;
import oOOO0O0O.o00.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private static final DxDJysLV5r Companion = new Object();
    @Deprecated
    private static final String SAVED_COMPONENTS_KEY = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    private boolean attached;
    private final C0657R7N8DF4OVS components = new C0657R7N8DF4OVS();
    private boolean isAllowingSavingState = true;
    private boolean isRestored;
    private C2618HISPj7KHQ7 recreatorProvider;
    private Bundle restoredState;

    public static void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "this$0");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_START) {
            r7n8df4ovs.isAllowingSavingState = true;
        } else if (event == Lifecycle.Event.ON_STOP) {
            r7n8df4ovs.isAllowingSavingState = false;
        }
    }

    public final void BsUTWEAMAI(Bundle bundle) {
        if (!this.attached) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        } else if (!this.isRestored) {
            this.restoredState = bundle != null ? bundle.getBundle(SAVED_COMPONENTS_KEY) : null;
            this.isRestored = true;
        } else {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
    }

    public final void DxDJysLV5r(Lifecycle lifecycle) {
        if (!this.attached) {
            lifecycle.addObserver(new Wja3o2vx62(this, 2));
            this.attached = true;
            return;
        }
        throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
    }

    public final void OyIbF7L6XB(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.components.SJowARcXwM(str);
    }

    public final void R7N8DF4OVS(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.restoredState;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C0655DxDJysLV5r DxDJysLV5r = this.components.DxDJysLV5r();
        while (DxDJysLV5r.hasNext()) {
            Map.Entry entry = (Map.Entry) DxDJysLV5r.next();
            bundle2.putBundle((String) entry.getKey(), ((BsUTWEAMAI) entry.getValue()).saveState());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle(SAVED_COMPONENTS_KEY, bundle2);
        }
    }

    public final void SJowARcXwM() {
        Class<LegacySavedStateHandleController.OnRecreation> cls = LegacySavedStateHandleController.OnRecreation.class;
        if (this.isAllowingSavingState) {
            C2618HISPj7KHQ7 hISPj7KHQ7 = this.recreatorProvider;
            if (hISPj7KHQ7 == null) {
                hISPj7KHQ7 = new C2618HISPj7KHQ7(this);
            }
            this.recreatorProvider = hISPj7KHQ7;
            try {
                cls.getDeclaredConstructor((Class[]) null);
                C2618HISPj7KHQ7 hISPj7KHQ72 = this.recreatorProvider;
                if (hISPj7KHQ72 != null) {
                    hISPj7KHQ72.HISPj7KHQ7(cls.getName());
                }
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        } else {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
    }

    public final Bundle Wja3o2vx62(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        if (this.isRestored) {
            Bundle bundle = this.restoredState;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
            Bundle bundle3 = this.restoredState;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = this.restoredState;
            if (bundle4 == null || bundle4.isEmpty()) {
                this.restoredState = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final void cWbN6pumKk(String str, BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, IronSourceConstants.EVENTS_PROVIDER);
        if (((BsUTWEAMAI) this.components.cWbN6pumKk(str, bsUTWEAMAI)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final BsUTWEAMAI eyd3OXAZgV() {
        Map.Entry entry;
        BsUTWEAMAI bsUTWEAMAI;
        Iterator it2 = this.components.iterator();
        do {
            C0658Wja3o2vx62 wja3o2vx62 = (C0658Wja3o2vx62) it2;
            if (!wja3o2vx62.hasNext()) {
                return null;
            }
            entry = (Map.Entry) wja3o2vx62.next();
            C8255OooO0o0.OooOO0o(entry, "components");
            bsUTWEAMAI = (BsUTWEAMAI) entry.getValue();
        } while (!C8255OooO0o0.OooO0o((String) entry.getKey(), "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return bsUTWEAMAI;
    }
}
