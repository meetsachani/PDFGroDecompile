package androidx.navigation;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import java.util.Collection;
import java.util.Set;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooo00.cWbN6pumKk;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOooo0o.C3508OooOo0o;

public final class eyd3OXAZgV implements LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SJowARcXwM {
    private LifecycleRegistry _lifecycle;
    /* access modifiers changed from: private */
    public final Context context;
    private final C8218SJowARcXwM defaultFactory$delegate;
    private final ViewModelProvider.Factory defaultViewModelProviderFactory;
    private cWbN6pumKk destination;
    private Lifecycle.State hostLifecycleState;
    private final String id;
    private final Bundle immutableArgs;
    private Lifecycle.State maxLifecycle;
    private final Bundle savedState;
    private final C8218SJowARcXwM savedStateHandle$delegate;
    /* access modifiers changed from: private */
    public boolean savedStateRegistryAttached;
    private final cWbN6pumKk savedStateRegistryController;
    private final C3508OooOo0o viewModelStoreProvider;

    public eyd3OXAZgV(Context context2, cWbN6pumKk cwbn6pumkk, Bundle bundle, Lifecycle.State state, C3508OooOo0o oooOo0o, String str, Bundle bundle2) {
        this.context = context2;
        this.destination = cwbn6pumkk;
        this.immutableArgs = bundle;
        this.hostLifecycleState = state;
        this.viewModelStoreProvider = oooOo0o;
        this.id = str;
        this.savedState = bundle2;
        this._lifecycle = new LifecycleRegistry(this);
        this.savedStateRegistryController = new cWbN6pumKk(this);
        C8218SJowARcXwM Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(new NavBackStackEntry$defaultFactory$2(this));
        this.defaultFactory$delegate = Wja3o2vx62;
        this.savedStateHandle$delegate = HISPj7KHQ7.Wja3o2vx62(new NavBackStackEntry$savedStateHandle$2(this));
        this.maxLifecycle = Lifecycle.State.INITIALIZED;
        this.defaultViewModelProviderFactory = (SavedStateViewModelFactory) Wja3o2vx62.getValue();
    }

    public final String BsUTWEAMAI() {
        return this.id;
    }

    public final cWbN6pumKk DxDJysLV5r() {
        return this.destination;
    }

    public final void OooO00o(Lifecycle.State state) {
        C8255OooO0o0.OooOOO0(state, "maxState");
        this.maxLifecycle = state;
        OooO0O0();
    }

    public final void OooO0O0() {
        if (!this.savedStateRegistryAttached) {
            this.savedStateRegistryController.Wja3o2vx62();
            this.savedStateRegistryAttached = true;
            if (this.viewModelStoreProvider != null) {
                SavedStateHandleSupport.enableSavedStateHandles(this);
            }
            this.savedStateRegistryController.eyd3OXAZgV(this.savedState);
        }
        if (this.hostLifecycleState.ordinal() < this.maxLifecycle.ordinal()) {
            this._lifecycle.setCurrentState(this.hostLifecycleState);
        } else {
            this._lifecycle.setCurrentState(this.maxLifecycle);
        }
    }

    public final void OyIbF7L6XB(cWbN6pumKk cwbn6pumkk) {
        this.destination = cwbn6pumkk;
    }

    public final Lifecycle.State R7N8DF4OVS() {
        return this.maxLifecycle;
    }

    public final void SJowARcXwM(Bundle bundle) {
        this.savedStateRegistryController.DxDJysLV5r(bundle);
    }

    public final void cWbN6pumKk(Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        this.hostLifecycleState = event.getTargetState();
        OooO0O0();
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (obj == null || !(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        if (!C8255OooO0o0.OooO0o(this.id, eyd3oxazgv.id) || !C8255OooO0o0.OooO0o(this.destination, eyd3oxazgv.destination) || !C8255OooO0o0.OooO0o(this._lifecycle, eyd3oxazgv._lifecycle) || !C8255OooO0o0.OooO0o(this.savedStateRegistryController.HISPj7KHQ7(), eyd3oxazgv.savedStateRegistryController.HISPj7KHQ7())) {
            return false;
        }
        if (!C8255OooO0o0.OooO0o(this.immutableArgs, eyd3oxazgv.immutableArgs)) {
            Bundle bundle = this.immutableArgs;
            if (bundle == null || (keySet = bundle.keySet()) == null) {
                return false;
            }
            Iterable<String> iterable = keySet;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (String str : iterable) {
                    Object obj2 = this.immutableArgs.get(str);
                    Bundle bundle2 = eyd3oxazgv.immutableArgs;
                    if (!C8255OooO0o0.OooO0o(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final Bundle eyd3OXAZgV() {
        if (this.immutableArgs == null) {
            return null;
        }
        return new Bundle(this.immutableArgs);
    }

    public final CreationExtras getDefaultViewModelCreationExtras() {
        Application application = null;
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras((CreationExtras) null, 1, (C8263OyIbF7L6XB) null);
        Context context2 = this.context;
        Context applicationContext = context2 != null ? context2.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        }
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Bundle eyd3OXAZgV = eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, eyd3OXAZgV);
        }
        return mutableCreationExtras;
    }

    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return this.defaultViewModelProviderFactory;
    }

    public final Lifecycle getLifecycle() {
        return this._lifecycle;
    }

    public final R7N8DF4OVS getSavedStateRegistry() {
        return this.savedStateRegistryController.HISPj7KHQ7();
    }

    public final ViewModelStore getViewModelStore() {
        if (!this.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        } else if (this._lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
            C3508OooOo0o oooOo0o = this.viewModelStoreProvider;
            if (oooOo0o != null) {
                return ((NavControllerViewModel) oooOo0o).BsUTWEAMAI(this.id);
            }
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        } else {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = this.destination.hashCode() + (this.id.hashCode() * 31);
        Bundle bundle = this.immutableArgs;
        if (!(bundle == null || (keySet = bundle.keySet()) == null)) {
            for (String str : keySet) {
                int i = hashCode * 31;
                Object obj = this.immutableArgs.get(str);
                hashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.savedStateRegistryController.HISPj7KHQ7().hashCode() + ((this._lifecycle.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(eyd3OXAZgV.class.getSimpleName());
        sb.append("(" + this.id + ')');
        sb.append(" destination=");
        sb.append(this.destination);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }

    public eyd3OXAZgV(eyd3OXAZgV eyd3oxazgv, Bundle bundle) {
        this(eyd3oxazgv.context, eyd3oxazgv.destination, bundle, eyd3oxazgv.hostLifecycleState, eyd3oxazgv.viewModelStoreProvider, eyd3oxazgv.id, eyd3oxazgv.savedState);
        this.hostLifecycleState = eyd3oxazgv.hostLifecycleState;
        OooO00o(eyd3oxazgv.maxLifecycle);
    }
}
