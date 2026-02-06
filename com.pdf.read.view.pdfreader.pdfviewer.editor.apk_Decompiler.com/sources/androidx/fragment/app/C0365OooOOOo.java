package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import com.facebook.appevents.DxDJysLV5r;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooo00.cWbN6pumKk;

/* renamed from: androidx.fragment.app.OooOOOo  reason: case insensitive filesystem */
public final class C0365OooOOOo implements HasDefaultViewModelProviderFactory, SJowARcXwM, ViewModelStoreOwner {
    private ViewModelProvider.Factory mDefaultFactory;
    private final Fragment mFragment;
    private LifecycleRegistry mLifecycleRegistry = null;
    private final Runnable mRestoreViewSavedStateRunnable;
    private cWbN6pumKk mSavedStateRegistryController = null;
    private final ViewModelStore mViewModelStore;

    public C0365OooOOOo(Fragment fragment, ViewModelStore viewModelStore, DxDJysLV5r dxDJysLV5r) {
        this.mFragment = fragment;
        this.mViewModelStore = viewModelStore;
        this.mRestoreViewSavedStateRunnable = dxDJysLV5r;
    }

    public final void BsUTWEAMAI(Bundle bundle) {
        this.mSavedStateRegistryController.DxDJysLV5r(bundle);
    }

    public final void DxDJysLV5r(Bundle bundle) {
        this.mSavedStateRegistryController.eyd3OXAZgV(bundle);
    }

    public final void HISPj7KHQ7(Lifecycle.Event event) {
        this.mLifecycleRegistry.handleLifecycleEvent(event);
    }

    public final void R7N8DF4OVS(Lifecycle.State state) {
        this.mLifecycleRegistry.setCurrentState(state);
    }

    public final void Wja3o2vx62() {
        if (this.mLifecycleRegistry == null) {
            this.mLifecycleRegistry = new LifecycleRegistry(this);
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this);
            this.mSavedStateRegistryController = cwbn6pumkk;
            cwbn6pumkk.Wja3o2vx62();
            this.mRestoreViewSavedStateRunnable.run();
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.mLifecycleRegistry != null;
    }

    public final CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.mFragment.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this.mFragment);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (this.mFragment.getArguments() != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, this.mFragment.getArguments());
        }
        return mutableCreationExtras;
    }

    public final ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.mFragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.mFragment.mDefaultFactory)) {
            this.mDefaultFactory = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = this.mFragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                } else if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                } else {
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            Fragment fragment = this.mFragment;
            this.mDefaultFactory = new SavedStateViewModelFactory(application, fragment, fragment.getArguments());
        }
        return this.mDefaultFactory;
    }

    public final Lifecycle getLifecycle() {
        Wja3o2vx62();
        return this.mLifecycleRegistry;
    }

    public final R7N8DF4OVS getSavedStateRegistry() {
        Wja3o2vx62();
        return this.mSavedStateRegistryController.HISPj7KHQ7();
    }

    public final ViewModelStore getViewModelStore() {
        Wja3o2vx62();
        return this.mViewModelStore;
    }
}
