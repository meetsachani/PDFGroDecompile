package androidx.activity;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.HISPj7KHQ7;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ReportFragment;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import com.facebook.appevents.DxDJysLV5r;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.Oooo0.OooO00o;
import oOOO0O0O.Oooo000.BsUTWEAMAI;
import oOOO0O0O.Oooo000.C0587OooO0Oo;
import oOOO0O0O.Oooo000.C0592OooOOOo;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.Oooo000.OooO0O0;
import oOOO0O0O.Oooo000.OooO0OO;
import oOOO0O0O.Oooo000.OooO0o;
import oOOO0O0O.Oooo00o.C0606DxDJysLV5r;
import oOOO0O0O.Oooo00o.C0607HISPj7KHQ7;
import oOOO0O0O.Oooo00o.C0608Wja3o2vx62;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o000OOO.C1432OooOo0;
import oOOO0O0O.o000OOO.C1434OooOo0o;
import oOOO0O0O.o000OOO.OooOo00;
import oOOO0O0O.o000OOo0.R7N8DF4OVS;
import oOOO0O0O.o000OOo0.cWbN6pumKk;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1519OooOO0o;
import oOOO0O0O.o000Oooo.C1520OooOOOo;
import oOOO0O0O.o000Oooo.OooOOOO;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooooo.C2642HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public class ComponentActivity extends androidx.core.app.ComponentActivity implements C0607HISPj7KHQ7, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SJowARcXwM, C0599OooOoO, OooO00o, R7N8DF4OVS, cWbN6pumKk, OooOo00, C1432OooOo0, C1519OooOO0o, C0592OooOOOo {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private static final oOOO0O0O.Oooo000.OooO00o Companion = new Object();
    public static final /* synthetic */ int o0000OO0 = 0;
    private ViewModelStore _viewModelStore;
    private final HISPj7KHQ7 activityResultRegistry;
    private int contentLayoutId;
    private final C0608Wja3o2vx62 contextAwareHelper;
    private final C8218SJowARcXwM defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;
    private final C8218SJowARcXwM fullyDrawnReporter$delegate;
    private final OooOOOO menuHostHelper;
    private final AtomicInteger nextLocalRequestCode;
    private final C8218SJowARcXwM onBackPressedDispatcher$delegate;
    private final CopyOnWriteArrayList<C1505Wja3o2vx62> onConfigurationChangedListeners;
    private final CopyOnWriteArrayList<C1505Wja3o2vx62> onMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<C1505Wja3o2vx62> onNewIntentListeners;
    private final CopyOnWriteArrayList<C1505Wja3o2vx62> onPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<C1505Wja3o2vx62> onTrimMemoryListeners;
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;
    /* access modifiers changed from: private */
    public final OooO0OO reportFullyDrawnExecutor;
    private final oOOO0O0O.o00Ooo00.cWbN6pumKk savedStateRegistryController;

    public ComponentActivity() {
        this.contextAwareHelper = new C0608Wja3o2vx62();
        this.menuHostHelper = new OooOOOO(new DxDJysLV5r(this, 12));
        oOOO0O0O.o00Ooo00.cWbN6pumKk cwbn6pumkk = new oOOO0O0O.o00Ooo00.cWbN6pumKk(this);
        this.savedStateRegistryController = cwbn6pumkk;
        this.reportFullyDrawnExecutor = new C0587OooO0Oo(this);
        this.fullyDrawnReporter$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new ComponentActivity$fullyDrawnReporter$2(this));
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new OooO0o(this);
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        if (getLifecycle() != null) {
            getLifecycle().addObserver(new oOOO0O0O.Oooo000.DxDJysLV5r(this, 0));
            getLifecycle().addObserver(new oOOO0O0O.Oooo000.DxDJysLV5r(this, 1));
            getLifecycle().addObserver(new oOOO0O0O.Oooo000.SJowARcXwM(this));
            cwbn6pumkk.Wja3o2vx62();
            SavedStateHandleSupport.enableSavedStateHandles(this);
            getSavedStateRegistry().cWbN6pumKk(ACTIVITY_RESULT_TAG, new BsUTWEAMAI(this, 0));
            addOnContextAvailableListener(new oOOO0O0O.Oooo000.R7N8DF4OVS(this));
            this.defaultViewModelProviderFactory$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new ComponentActivity$defaultViewModelProviderFactory$2(this));
            this.onBackPressedDispatcher$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new ComponentActivity$onBackPressedDispatcher$2(this));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.".toString());
    }

    public static Bundle OyIbF7L6XB(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        componentActivity.activityResultRegistry.SJowARcXwM(bundle);
        return bundle;
    }

    public static void SJowARcXwM(ComponentActivity componentActivity, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY) {
            componentActivity.contextAwareHelper.Wja3o2vx62();
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().clear();
            }
            C0587OooO0Oo oooO0Oo = (C0587OooO0Oo) componentActivity.reportFullyDrawnExecutor;
            ComponentActivity componentActivity2 = oooO0Oo.o0000OO0;
            componentActivity2.getWindow().getDecorView().removeCallbacks(oooO0Oo);
            componentActivity2.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(oooO0Oo);
        }
    }

    public static final void access$addObserverForBackInvoker(ComponentActivity componentActivity, DxDJysLV5r dxDJysLV5r) {
        componentActivity.getLifecycle().addObserver(new oOOO0O0O.Oooo000.cWbN6pumKk(0, dxDJysLV5r, componentActivity));
    }

    public static final void access$ensureViewModelStore(ComponentActivity componentActivity) {
        if (componentActivity._viewModelStore == null) {
            OooO0O0 oooO0O0 = (OooO0O0) componentActivity.getLastNonConfigurationInstance();
            if (oooO0O0 != null) {
                componentActivity._viewModelStore = oooO0O0.Wja3o2vx62();
            }
            if (componentActivity._viewModelStore == null) {
                componentActivity._viewModelStore = new ViewModelStore();
            }
        }
    }

    public static void cWbN6pumKk(ComponentActivity componentActivity, Context context) {
        C8255OooO0o0.OooOOO0(context, "it");
        Bundle Wja3o2vx62 = componentActivity.getSavedStateRegistry().Wja3o2vx62(ACTIVITY_RESULT_TAG);
        if (Wja3o2vx62 != null) {
            componentActivity.activityResultRegistry.cWbN6pumKk(Wja3o2vx62);
        }
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        OooO0OO oooO0OO = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        ((C0587OooO0Oo) oooO0OO).Wja3o2vx62(decorView);
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(C1520OooOOOo oooOOOo) {
        C8255OooO0o0.OooOOO0(oooOOOo, IronSourceConstants.EVENTS_PROVIDER);
        this.menuHostHelper.Wja3o2vx62(oooOOOo);
    }

    public final void addOnConfigurationChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onConfigurationChangedListeners.add(wja3o2vx62);
    }

    public final void addOnContextAvailableListener(C0606DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.contextAwareHelper.HISPj7KHQ7(dxDJysLV5r);
    }

    public final void addOnMultiWindowModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onMultiWindowModeChangedListeners.add(wja3o2vx62);
    }

    public final void addOnNewIntentListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onNewIntentListeners.add(wja3o2vx62);
    }

    public final void addOnPictureInPictureModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPictureInPictureModeChangedListeners.add(wja3o2vx62);
    }

    public final void addOnTrimMemoryListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onTrimMemoryListeners.add(wja3o2vx62);
    }

    public final void addOnUserLeaveHintListener(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onUserLeaveHintListeners.add(runnable);
    }

    public final HISPj7KHQ7 getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    public CreationExtras getDefaultViewModelCreationExtras() {
        Bundle bundle = null;
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras((CreationExtras) null, 1, (C8263OyIbF7L6XB) null);
        if (getApplication() != null) {
            CreationExtras.Key<Application> key = ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY;
            Application application = getApplication();
            C8255OooO0o0.OooOO0o(application, "application");
            mutableCreationExtras.set(key, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        Intent intent = getIntent();
        if (intent != null) {
            bundle = intent.getExtras();
        }
        if (bundle != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, bundle);
        }
        return mutableCreationExtras;
    }

    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return (ViewModelProvider.Factory) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    public oOOO0O0O.Oooo000.OooOOOO getFullyDrawnReporter() {
        return (oOOO0O0O.Oooo000.OooOOOO) this.fullyDrawnReporter$delegate.getValue();
    }

    @C8197BsUTWEAMAI
    public Object getLastCustomNonConfigurationInstance() {
        OooO0O0 oooO0O0 = (OooO0O0) getLastNonConfigurationInstance();
        if (oooO0O0 != null) {
            return oooO0O0.HISPj7KHQ7();
        }
        return null;
    }

    public Lifecycle getLifecycle() {
        return super.getLifecycle();
    }

    public final DxDJysLV5r getOnBackPressedDispatcher() {
        return (DxDJysLV5r) this.onBackPressedDispatcher$delegate.getValue();
    }

    public final oOOO0O0O.o00Ooo00.R7N8DF4OVS getSavedStateRegistry() {
        return this.savedStateRegistryController.HISPj7KHQ7();
    }

    public ViewModelStore getViewModelStore() {
        if (getApplication() != null) {
            if (this._viewModelStore == null) {
                OooO0O0 oooO0O0 = (OooO0O0) getLastNonConfigurationInstance();
                if (oooO0O0 != null) {
                    this._viewModelStore = oooO0O0.Wja3o2vx62();
                }
                if (this._viewModelStore == null) {
                    this._viewModelStore = new ViewModelStore();
                }
            }
            ViewModelStore viewModelStore = this._viewModelStore;
            C8255OooO0o0.OooOO0(viewModelStore);
            return viewModelStore;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.".toString());
    }

    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        ViewTreeLifecycleOwner.set(decorView, this);
        View decorView2 = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView2, "window.decorView");
        ViewTreeViewModelStoreOwner.set(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView3, "window.decorView");
        androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView4, "window.decorView");
        cWbN6pumKk.eyd3OXAZgV(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView5, "window.decorView");
        decorView5.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (!this.activityResultRegistry.BsUTWEAMAI(i, i2, intent)) {
            super.onActivityResult(i, i2, intent);
        }
    }

    @C8197BsUTWEAMAI
    public void onBackPressed() {
        getOnBackPressedDispatcher().OyIbF7L6XB();
    }

    public void onConfigurationChanged(Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator<C1505Wja3o2vx62> it2 = this.onConfigurationChangedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        this.savedStateRegistryController.eyd3OXAZgV(bundle);
        this.contextAwareHelper.eyd3OXAZgV(this);
        super.onCreate(bundle);
        ReportFragment.Companion.injectIfNeededIn(this);
        int i = this.contentLayoutId;
        if (i != 0) {
            setContentView(i);
        }
    }

    public boolean onCreatePanelMenu(int i, Menu menu) {
        C8255OooO0o0.OooOOO0(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        this.menuHostHelper.BsUTWEAMAI(menu, getMenuInflater());
        return true;
    }

    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        C8255OooO0o0.OooOOO0(menuItem, "item");
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 0) {
            return this.menuHostHelper.cWbN6pumKk(menuItem);
        }
        return false;
    }

    @C8197BsUTWEAMAI
    public void onMultiWindowModeChanged(boolean z) {
        if (!this.dispatchingOnMultiWindowModeChanged) {
            Iterator<C1505Wja3o2vx62> it2 = this.onMultiWindowModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new oOOO0O0O.o000OOO.SJowARcXwM(z));
            }
        }
    }

    public void onNewIntent(Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.onNewIntent(intent);
        Iterator<C1505Wja3o2vx62> it2 = this.onNewIntentListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(intent);
        }
    }

    public void onPanelClosed(int i, Menu menu) {
        C8255OooO0o0.OooOOO0(menu, "menu");
        this.menuHostHelper.R7N8DF4OVS(menu);
        super.onPanelClosed(i, menu);
    }

    @C8197BsUTWEAMAI
    public void onPictureInPictureModeChanged(boolean z) {
        if (!this.dispatchingOnPictureInPictureModeChanged) {
            Iterator<C1505Wja3o2vx62> it2 = this.onPictureInPictureModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new C1434OooOo0o(z));
            }
        }
    }

    public boolean onPreparePanel(int i, View view, Menu menu) {
        C8255OooO0o0.OooOOO0(menu, "menu");
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        this.menuHostHelper.SJowARcXwM(menu);
        return true;
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        C8255OooO0o0.OooOOO0(strArr, "permissions");
        C8255OooO0o0.OooOOO0(iArr, "grantResults");
        if (!this.activityResultRegistry.BsUTWEAMAI(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @C8197BsUTWEAMAI
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [oOOO0O0O.Oooo000.OooO0O0, java.lang.Object] */
    public final Object onRetainNonConfigurationInstance() {
        OooO0O0 oooO0O0;
        Object onRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        ViewModelStore viewModelStore = this._viewModelStore;
        if (viewModelStore == null && (oooO0O0 = (OooO0O0) getLastNonConfigurationInstance()) != null) {
            viewModelStore = oooO0O0.Wja3o2vx62();
        }
        if (viewModelStore == null && onRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        ? obj = new Object();
        obj.eyd3OXAZgV(onRetainCustomNonConfigurationInstance);
        obj.DxDJysLV5r(viewModelStore);
        return obj;
    }

    public void onSaveInstanceState(Bundle bundle) {
        C8255OooO0o0.OooOOO0(bundle, "outState");
        if (getLifecycle() instanceof LifecycleRegistry) {
            Lifecycle lifecycle = getLifecycle();
            C8255OooO0o0.OooOO0O(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((LifecycleRegistry) lifecycle).setCurrentState(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.savedStateRegistryController.DxDJysLV5r(bundle);
    }

    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator<C1505Wja3o2vx62> it2 = this.onTrimMemoryListeners.iterator();
        while (it2.hasNext()) {
            it2.next().accept(Integer.valueOf(i));
        }
    }

    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it2 = this.onUserLeaveHintListeners.iterator();
        while (it2.hasNext()) {
            it2.next().run();
        }
    }

    public Context peekAvailableContext() {
        return this.contextAwareHelper.DxDJysLV5r();
    }

    public final <I, O> oOOO0O0O.Oooo0.DxDJysLV5r registerForActivityResult(C0613Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7, oOOO0O0O.Oooo0.HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "contract");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "registry");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "callback");
        return hISPj7KHQ7.OyIbF7L6XB("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, wja3o2vx62, hISPj7KHQ72);
    }

    public void removeMenuProvider(C1520OooOOOo oooOOOo) {
        C8255OooO0o0.OooOOO0(oooOOOo, IronSourceConstants.EVENTS_PROVIDER);
        this.menuHostHelper.OyIbF7L6XB(oooOOOo);
    }

    public final void removeOnConfigurationChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onConfigurationChangedListeners.remove(wja3o2vx62);
    }

    public final void removeOnContextAvailableListener(C0606DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.contextAwareHelper.BsUTWEAMAI(dxDJysLV5r);
    }

    public final void removeOnMultiWindowModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onMultiWindowModeChangedListeners.remove(wja3o2vx62);
    }

    public final void removeOnNewIntentListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onNewIntentListeners.remove(wja3o2vx62);
    }

    public final void removeOnPictureInPictureModeChangedListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onPictureInPictureModeChangedListeners.remove(wja3o2vx62);
    }

    public final void removeOnTrimMemoryListener(C1505Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onTrimMemoryListeners.remove(wja3o2vx62);
    }

    public final void removeOnUserLeaveHintListener(Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.onUserLeaveHintListeners.remove(runnable);
    }

    public void reportFullyDrawn() {
        try {
            if (C2642HISPj7KHQ7.Wja3o2vx62()) {
                C2642HISPj7KHQ7.HISPj7KHQ7("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().DxDJysLV5r();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public void setContentView(int i) {
        initializeViewTreeOwners();
        OooO0OO oooO0OO = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        ((C0587OooO0Oo) oooO0OO).Wja3o2vx62(decorView);
        super.setContentView(i);
    }

    @C8197BsUTWEAMAI
    public void startActivityForResult(Intent intent, int i) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.startActivityForResult(intent, i);
    }

    @C8197BsUTWEAMAI
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) throws IntentSender.SendIntentException {
        C8255OooO0o0.OooOOO0(intentSender, SDKConstants.PARAM_INTENT);
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    public void addMenuProvider(C1520OooOOOo oooOOOo, LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(oooOOOo, IronSourceConstants.EVENTS_PROVIDER);
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        this.menuHostHelper.eyd3OXAZgV(oooOOOo, lifecycleOwner);
    }

    @C8197BsUTWEAMAI
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        super.startActivityForResult(intent, i, bundle);
    }

    @C8197BsUTWEAMAI
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        C8255OooO0o0.OooOOO0(intentSender, SDKConstants.PARAM_INTENT);
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public void addMenuProvider(C1520OooOOOo oooOOOo, LifecycleOwner lifecycleOwner, Lifecycle.State state) {
        C8255OooO0o0.OooOOO0(oooOOOo, IronSourceConstants.EVENTS_PROVIDER);
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        C8255OooO0o0.OooOOO0(state, "state");
        this.menuHostHelper.DxDJysLV5r(oooOOOo, lifecycleOwner, state);
    }

    public final <I, O> oOOO0O0O.Oooo0.DxDJysLV5r registerForActivityResult(C0613Wja3o2vx62 wja3o2vx62, oOOO0O0O.Oooo0.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "contract");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "callback");
        return registerForActivityResult(wja3o2vx62, this.activityResultRegistry, hISPj7KHQ7);
    }

    /* JADX INFO: finally extract failed */
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<C1505Wja3o2vx62> it2 = this.onMultiWindowModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new oOOO0O0O.o000OOO.SJowARcXwM(z, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    /* JADX INFO: finally extract failed */
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C8255OooO0o0.OooOOO0(configuration, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<C1505Wja3o2vx62> it2 = this.onPictureInPictureModeChangedListeners.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new C1434OooOo0o(z, configuration));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public void setContentView(View view) {
        initializeViewTreeOwners();
        OooO0OO oooO0OO = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        ((C0587OooO0Oo) oooO0OO).Wja3o2vx62(decorView);
        super.setContentView(view);
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        OooO0OO oooO0OO = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        C8255OooO0o0.OooOO0o(decorView, "window.decorView");
        ((C0587OooO0Oo) oooO0OO).Wja3o2vx62(decorView);
        super.setContentView(view, layoutParams);
    }

    public ComponentActivity(int i) {
        this();
        this.contentLayoutId = i;
    }
}
