package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.SavedStateViewModelFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.OoooOO0.C0761HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000OOO.C1435OooOoO;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.o000ooo.C1823Wja3o2vx62;
import oOOO0O0O.o000ooo.C1824eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1828OooO00o;
import oOOO0O0O.o000ooo0.C1829OooO0O0;
import oOOO0O0O.o000ooo0.C1830OooO0OO;
import oOOO0O0O.o000ooo0.C1831OooO0Oo;
import oOOO0O0O.o000ooo0.C1834OooO0oO;
import oOOO0O0O.o000ooo0.C1855OyIbF7L6XB;
import oOOO0O0O.o000ooo0.OooO;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0000.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooo00.cWbN6pumKk;

public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, LifecycleOwner, ViewModelStoreOwner, HasDefaultViewModelProviderFactory, SJowARcXwM {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C1830OooO0OO mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    OooOO0O mChildFragmentManager;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    ViewModelProvider.Factory mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    OooOO0O mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    OooO mHost;
    boolean mInLayout;
    boolean mIsCreated;
    private Boolean mIsPrimaryNavigationFragment;
    LayoutInflater mLayoutInflater;
    LifecycleRegistry mLifecycleRegistry;
    Lifecycle.State mMaxState;
    boolean mMenuVisible;
    private final AtomicInteger mNextLocalRequestCode;
    private final ArrayList<C1831OooO0Oo> mOnPreAttachedListeners;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Runnable mPostponedDurationRunnable;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    private final C1831OooO0Oo mSavedStateAttachListener;
    cWbN6pumKk mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    int mState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    String mTargetWho;
    boolean mUserVisibleHint;
    View mView;
    C0365OooOOOo mViewLifecycleOwner;
    MutableLiveData<LifecycleOwner> mViewLifecycleOwnerLiveData;
    String mWho;

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public Fragment() {
        this.mState = -1;
        this.mWho = UUID.randomUUID().toString();
        this.mTargetWho = null;
        this.mIsPrimaryNavigationFragment = null;
        this.mChildFragmentManager = new OooOO0O();
        this.mMenuVisible = true;
        this.mUserVisibleHint = true;
        this.mPostponedDurationRunnable = new C1828OooO00o(this, 0);
        this.mMaxState = Lifecycle.State.RESUMED;
        this.mViewLifecycleOwnerLiveData = new MutableLiveData<>();
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mOnPreAttachedListeners = new ArrayList<>();
        this.mSavedStateAttachListener = new SJowARcXwM(this);
        initLifecycle();
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.o000ooo0.OooO0OO] */
    private C1830OooO0OO ensureAnimationInfo() {
        if (this.mAnimationInfo == null) {
            ? obj = new Object();
            obj.OyIbF7L6XB = null;
            Object obj2 = USE_DEFAULT_TRANSITION;
            obj.OooO00o = obj2;
            obj.OooO0O0 = null;
            obj.OooO0OO = obj2;
            obj.OooO0Oo = null;
            obj.OooO0o0 = obj2;
            obj.OooO0oo = 1.0f;
            obj.OooO = null;
            this.mAnimationInfo = obj;
        }
        return this.mAnimationInfo;
    }

    private int getMinimumMaxLifecycleState() {
        Lifecycle.State state = this.mMaxState;
        return (state == Lifecycle.State.INITIALIZED || this.mParentFragment == null) ? state.ordinal() : Math.min(state.ordinal(), this.mParentFragment.getMinimumMaxLifecycleState());
    }

    private void initLifecycle() {
        this.mLifecycleRegistry = new LifecycleRegistry(this);
        this.mSavedStateRegistryController = new cWbN6pumKk(this);
        this.mDefaultFactory = null;
        if (!this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            registerOnPreAttachListener(this.mSavedStateAttachListener);
        }
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, (Bundle) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$performCreateView$0() {
        this.mViewLifecycleOwner.DxDJysLV5r(this.mSavedViewRegistryState);
        this.mSavedViewRegistryState = null;
    }

    private <I, O> DxDJysLV5r prepareCallInternal(C0613Wja3o2vx62 wja3o2vx62, C0761HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        if (this.mState <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            registerOnPreAttachListener(new C1829OooO0O0(this, hISPj7KHQ7, atomicReference, wja3o2vx62, hISPj7KHQ72));
            return new C1855OyIbF7L6XB(atomicReference, wja3o2vx62);
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate())."));
    }

    private void registerOnPreAttachListener(C1831OooO0Oo oooO0Oo) {
        if (this.mState >= 0) {
            oooO0Oo.HISPj7KHQ7();
        } else {
            this.mOnPreAttachedListeners.add(oooO0Oo);
        }
    }

    public void callStartTransitionListener(boolean z) {
        ViewGroup viewGroup;
        OooOO0O oooOO0O;
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO != null) {
            oooO0OO.OooOO0 = false;
        }
        if (this.mView != null && (viewGroup = this.mContainer) != null && (oooOO0O = this.mFragmentManager) != null) {
            C0366OooOOo OooO0o = C0366OooOOo.OooO0o(viewGroup, oooOO0O);
            OooO0o.OooO0oO();
            if (z) {
                this.mHost.R7N8DF4OVS().post(new C0404OooO0Oo((Object) OooO0o, 15));
            } else {
                OooO0o.OyIbF7L6XB();
            }
            Handler handler = this.mPostponedHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mPostponedDurationRunnable);
                this.mPostponedHandler = null;
            }
        }
    }

    public C1834OooO0oO createFragmentContainer() {
        return new OyIbF7L6XB(this);
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment targetFragment = getTargetFragment(false);
        if (targetFragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(targetFragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            Wja3o2vx62.Wja3o2vx62(this).DxDJysLV5r(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.OooOo(C2371HISPj7KHQ7.OyIbF7L6XB(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.Oooo00o(str);
    }

    public String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final FragmentActivity getActivity() {
        OooO oooO = this.mHost;
        if (oooO == null) {
            return null;
        }
        return (FragmentActivity) oooO.DxDJysLV5r();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null || (bool = oooO0OO.OooO0oO) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null || (bool = oooO0OO.OooO0o) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public View getAnimatingAway() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        oooO0OO.getClass();
        return null;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final OooOO0O getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " has not been attached yet."));
    }

    public Context getContext() {
        OooO oooO = this.mHost;
        if (oooO == null) {
            return null;
        }
        return oooO.BsUTWEAMAI();
    }

    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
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
        if (application == null && OooOO0O.OoooOo0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras();
        if (application != null) {
            mutableCreationExtras.set(ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY, application);
        }
        mutableCreationExtras.set(SavedStateHandleSupport.SAVED_STATE_REGISTRY_OWNER_KEY, this);
        mutableCreationExtras.set(SavedStateHandleSupport.VIEW_MODEL_STORE_OWNER_KEY, this);
        if (getArguments() != null) {
            mutableCreationExtras.set(SavedStateHandleSupport.DEFAULT_ARGS_KEY, getArguments());
        }
        return mutableCreationExtras;
    }

    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager != null) {
            if (this.mDefaultFactory == null) {
                Context applicationContext = requireContext().getApplicationContext();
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
                if (application == null && OooOO0O.OoooOo0(3)) {
                    Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
                }
                this.mDefaultFactory = new SavedStateViewModelFactory(application, this, getArguments());
            }
            return this.mDefaultFactory;
        }
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public int getEnterAnim() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 0;
        }
        return oooO0OO.Wja3o2vx62;
    }

    public Object getEnterTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OyIbF7L6XB;
    }

    public C1435OooOoO getEnterTransitionCallback() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        oooO0OO.getClass();
        return null;
    }

    public int getExitAnim() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 0;
        }
        return oooO0OO.eyd3OXAZgV;
    }

    public Object getExitTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO0O0;
    }

    public C1435OooOoO getExitTransitionCallback() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        oooO0OO.getClass();
        return null;
    }

    public View getFocusedView() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO;
    }

    @Deprecated
    public final OooOO0O getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        OooO oooO = this.mHost;
        if (oooO == null) {
            return null;
        }
        return ((OooO0o) oooO).o0000OO;
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater((Bundle) null) : layoutInflater;
    }

    public Lifecycle getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public Wja3o2vx62 getLoaderManager() {
        return Wja3o2vx62.Wja3o2vx62(this);
    }

    public int getNextTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 0;
        }
        return oooO0OO.R7N8DF4OVS;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final OooOO0O getParentFragmentManager() {
        OooOO0O oooOO0O = this.mFragmentManager;
        if (oooOO0O != null) {
            return oooOO0O;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not associated with a fragment manager."));
    }

    public boolean getPopDirection() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return false;
        }
        return oooO0OO.HISPj7KHQ7;
    }

    public int getPopEnterAnim() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 0;
        }
        return oooO0OO.DxDJysLV5r;
    }

    public int getPopExitAnim() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 0;
        }
        return oooO0OO.BsUTWEAMAI;
    }

    public float getPostOnViewCreatedAlpha() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return 1.0f;
        }
        return oooO0OO.OooO0oo;
    }

    public Object getReenterTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        Object obj = oooO0OO.OooO0OO;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        int i = C1824eyd3OXAZgV.HISPj7KHQ7;
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(this);
        C1824eyd3OXAZgV.eyd3OXAZgV(getRetainInstanceUsageViolation);
        C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
        if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), GetRetainInstanceUsageViolation.class)) {
            C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, getRetainInstanceUsageViolation);
        }
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        Object obj = oooO0OO.OooO00o;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    public final R7N8DF4OVS getSavedStateRegistry() {
        return this.mSavedStateRegistryController.HISPj7KHQ7();
    }

    public Object getSharedElementEnterTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        return oooO0OO.OooO0Oo;
    }

    public Object getSharedElementReturnTransition() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return null;
        }
        Object obj = oooO0OO.OooO0o0;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.cWbN6pumKk;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<java.lang.String> getSharedElementSourceNames() {
        /*
            r1 = this;
            oOOO0O0O.o000ooo0.OooO0OO r0 = r1.mAnimationInfo
            if (r0 == 0) goto L_0x000a
            java.util.ArrayList r0 = r0.cWbN6pumKk
            if (r0 != 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            return r0
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.getSharedElementSourceNames():java.util.ArrayList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.SJowARcXwM;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.ArrayList<java.lang.String> getSharedElementTargetNames() {
        /*
            r1 = this;
            oOOO0O0O.o000ooo0.OooO0OO r0 = r1.mAnimationInfo
            if (r0 == 0) goto L_0x000a
            java.util.ArrayList r0 = r0.SJowARcXwM
            if (r0 != 0) goto L_0x0009
            goto L_0x000a
        L_0x0009:
            return r0
        L_0x000a:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.getSharedElementTargetNames():java.util.ArrayList");
    }

    public final String getString(int i) {
        return getResources().getString(i);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return getTargetFragment(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        int i = C1824eyd3OXAZgV.HISPj7KHQ7;
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(this);
        C1824eyd3OXAZgV.eyd3OXAZgV(getTargetFragmentRequestCodeUsageViolation);
        C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
        if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), GetTargetFragmentRequestCodeUsageViolation.class)) {
            C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, getTargetFragmentRequestCodeUsageViolation);
        }
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i) {
        return getResources().getText(i);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public LifecycleOwner getViewLifecycleOwner() {
        C0365OooOOOo oooOOOo = this.mViewLifecycleOwner;
        if (oooOOOo != null) {
            return oooOOOo;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Can't access the Fragment View's LifecycleOwner for ", this, " when getView() is null i.e., before onCreateView() or after onDestroyView()"));
    }

    public LiveData<LifecycleOwner> getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    public ViewModelStore getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        } else if (getMinimumMaxLifecycleState() != Lifecycle.State.INITIALIZED.ordinal()) {
            return this.mFragmentManager.OoooO(this);
        } else {
            throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
        }
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public void initState() {
        initLifecycle();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new OooOO0O();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (!this.mHidden) {
            OooOO0O oooOO0O = this.mFragmentManager;
            if (oooOO0O == null) {
                return false;
            }
            Fragment fragment = this.mParentFragment;
            oooOO0O.getClass();
            return fragment == null ? false : fragment.isHidden();
        }
    }

    public final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (this.mMenuVisible) {
            if (this.mFragmentManager == null) {
                return true;
            }
            Fragment fragment = this.mParentFragment;
            if (fragment == null ? true : fragment.isMenuVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isPostponed() {
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        if (oooO0OO == null) {
            return false;
        }
        return oooO0OO.OooOO0;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        OooOO0O oooOO0O = this.mFragmentManager;
        if (oooOO0O == null) {
            return false;
        }
        return oooOO0O.Ooooo0o();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000c, code lost:
        r0 = r1.mView;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isVisible() {
        /*
            r1 = this;
            boolean r0 = r1.isAdded()
            if (r0 == 0) goto L_0x0020
            boolean r0 = r1.isHidden()
            if (r0 != 0) goto L_0x0020
            android.view.View r0 = r1.mView
            if (r0 == 0) goto L_0x0020
            android.os.IBinder r0 = r0.getWindowToken()
            if (r0 == 0) goto L_0x0020
            android.view.View r0 = r1.mView
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x0020
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.Fragment.isVisible():boolean");
    }

    public void noteStateNotSaved() {
        this.mChildFragmentManager.Oooooo();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i, int i2, Intent intent) {
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        OooO oooO = this.mHost;
        Activity DxDJysLV5r = oooO == null ? null : oooO.DxDJysLV5r();
        if (DxDJysLV5r != null) {
            this.mCalled = false;
            onAttach(DxDJysLV5r);
        }
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState();
        OooOO0O oooOO0O = this.mChildFragmentManager;
        if (oooOO0O.Wja3o2vx62 < 1) {
            oooOO0O.OooO0oo();
        }
    }

    public Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    public Animator onCreateAnimator(int i, boolean z, int i2) {
        return null;
    }

    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i = this.mContentLayoutId;
        if (i != 0) {
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onHiddenChanged(boolean z) {
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        OooO oooO = this.mHost;
        Activity DxDJysLV5r = oooO == null ? null : oooO.DxDJysLV5r();
        if (DxDJysLV5r != null) {
            this.mCalled = false;
            onInflate(DxDJysLV5r, attributeSet, bundle);
        }
    }

    public void onLowMemory() {
        this.mCalled = true;
    }

    public void onMultiWindowModeChanged(boolean z) {
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onPictureInPictureModeChanged(boolean z) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z) {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    public void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.Oooooo();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            restoreViewState();
            this.mChildFragmentManager.OooO0Oo();
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onActivityCreated()"));
    }

    public void performAttach() {
        Iterator<C1831OooO0Oo> it2 = this.mOnPreAttachedListeners.iterator();
        while (it2.hasNext()) {
            it2.next().HISPj7KHQ7();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.cWbN6pumKk(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.BsUTWEAMAI());
        if (this.mCalled) {
            this.mFragmentManager.OooOOO0(this);
            this.mChildFragmentManager.OooO0o0();
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onAttach()"));
    }

    public void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    public boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.OooO0oO(menuItem);
    }

    public void performCreate(Bundle bundle) {
        this.mChildFragmentManager.Oooooo();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.addObserver(new OooO00o(this));
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onCreate()"));
    }

    public boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z = true;
        }
        return z | this.mChildFragmentManager.OooO(menu, menuInflater);
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.Oooooo();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C0365OooOOOo(this, getViewModelStore(), new com.facebook.appevents.DxDJysLV5r(this, 21));
        View onCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = onCreateView;
        if (onCreateView != null) {
            this.mViewLifecycleOwner.Wja3o2vx62();
            if (OooOO0O.OoooOo0(3)) {
                Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.mView + " for Fragment " + this);
            }
            ViewTreeLifecycleOwner.set(this.mView, this.mViewLifecycleOwner);
            ViewTreeViewModelStoreOwner.set(this.mView, this.mViewLifecycleOwner);
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(this.mView, this.mViewLifecycleOwner);
            this.mViewLifecycleOwnerLiveData.setValue(this.mViewLifecycleOwner);
        } else if (!this.mViewLifecycleOwner.eyd3OXAZgV()) {
            this.mViewLifecycleOwner = null;
        } else {
            throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
        }
    }

    public void performDestroy() {
        this.mChildFragmentManager.OooOO0();
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (!this.mCalled) {
            throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onDestroy()"));
        }
    }

    public void performDestroyView() {
        this.mChildFragmentManager.OooOo0O(1);
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
            this.mViewLifecycleOwner.HISPj7KHQ7(Lifecycle.Event.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            Wja3o2vx62.Wja3o2vx62(this).BsUTWEAMAI();
            this.mPerformedCreateView = false;
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onDestroyView()"));
    }

    public void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (!this.mCalled) {
            throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onDetach()"));
        } else if (!this.mChildFragmentManager.OoooOOo()) {
            this.mChildFragmentManager.OooOO0();
            this.mChildFragmentManager = new OooOO0O();
        }
    }

    public LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = onGetLayoutInflater;
        return onGetLayoutInflater;
    }

    public void performLowMemory() {
        onLowMemory();
    }

    public void performMultiWindowModeChanged(boolean z) {
        onMultiWindowModeChanged(z);
    }

    public boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (!this.mHasMenu || !this.mMenuVisible || !onOptionsItemSelected(menuItem)) {
            return this.mChildFragmentManager.OooOOOO(menuItem);
        }
        return true;
    }

    public void performOptionsMenuClosed(Menu menu) {
        if (!this.mHidden) {
            if (this.mHasMenu && this.mMenuVisible) {
                onOptionsMenuClosed(menu);
            }
            this.mChildFragmentManager.OooOOOo(menu);
        }
    }

    public void performPause() {
        this.mChildFragmentManager.OooOo0O(5);
        if (this.mView != null) {
            this.mViewLifecycleOwner.HISPj7KHQ7(Lifecycle.Event.ON_PAUSE);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (!this.mCalled) {
            throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onPause()"));
        }
    }

    public void performPictureInPictureModeChanged(boolean z) {
        onPictureInPictureModeChanged(z);
    }

    public boolean performPrepareOptionsMenu(Menu menu) {
        boolean z = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z = true;
        }
        return z | this.mChildFragmentManager.OooOOoo(menu);
    }

    public void performPrimaryNavigationFragmentChanged() {
        this.mFragmentManager.getClass();
        boolean Ooooo00 = OooOO0O.Ooooo00(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != Ooooo00) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(Ooooo00);
            onPrimaryNavigationFragmentChanged(Ooooo00);
            OooOO0O oooOO0O = this.mChildFragmentManager;
            oooOO0O.o000000o();
            oooOO0O.OooOOo0(oooOO0O.eyd3OXAZgV);
        }
    }

    public void performResume() {
        this.mChildFragmentManager.Oooooo();
        this.mChildFragmentManager.OooOoOO(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (this.mCalled) {
            LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
            Lifecycle.Event event = Lifecycle.Event.ON_RESUME;
            lifecycleRegistry.handleLifecycleEvent(event);
            if (this.mView != null) {
                this.mViewLifecycleOwner.HISPj7KHQ7(event);
            }
            this.mChildFragmentManager.OooOo00();
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onResume()"));
    }

    public void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
    }

    public void performStart() {
        this.mChildFragmentManager.Oooooo();
        this.mChildFragmentManager.OooOoOO(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (this.mCalled) {
            LifecycleRegistry lifecycleRegistry = this.mLifecycleRegistry;
            Lifecycle.Event event = Lifecycle.Event.ON_START;
            lifecycleRegistry.handleLifecycleEvent(event);
            if (this.mView != null) {
                this.mViewLifecycleOwner.HISPj7KHQ7(event);
            }
            this.mChildFragmentManager.OooOo0();
            return;
        }
        throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onStart()"));
    }

    public void performStop() {
        this.mChildFragmentManager.OooOo0o();
        if (this.mView != null) {
            this.mViewLifecycleOwner.HISPj7KHQ7(Lifecycle.Event.ON_STOP);
        }
        this.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (!this.mCalled) {
            throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onStop()"));
        }
    }

    public void performViewCreated() {
        Bundle bundle = this.mSavedFragmentState;
        onViewCreated(this.mView, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mChildFragmentManager.OooOo0O(2);
    }

    public void postponeEnterTransition() {
        ensureAnimationInfo().OooOO0 = true;
    }

    public final <I, O> DxDJysLV5r registerForActivityResult(C0613Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7) {
        return prepareCallInternal(wja3o2vx62, new OooOO0(this, 3), hISPj7KHQ7);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i) {
        if (this.mHost != null) {
            getParentFragmentManager().OooooO0(this, strArr, i);
            return;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to Activity"));
    }

    public final FragmentActivity requireActivity() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to an activity."));
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " does not have any arguments."));
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to a context."));
    }

    @Deprecated
    public final OooOO0O requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to a host."));
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " is not attached to any Fragment or host"));
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    public void restoreChildFragmentState() {
        Bundle bundle;
        Bundle bundle2 = this.mSavedFragmentState;
        if (bundle2 != null && (bundle = bundle2.getBundle("childFragmentManager")) != null) {
            this.mChildFragmentManager.o00oO0O(bundle);
            this.mChildFragmentManager.OooO0oo();
        }
    }

    public final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (!this.mCalled) {
            throw new SuperNotCalledException(C0810OooO0o.OooO0o0("Fragment ", this, " did not call through to super.onViewStateRestored()"));
        } else if (this.mView != null) {
            this.mViewLifecycleOwner.HISPj7KHQ7(Lifecycle.Event.ON_CREATE);
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z) {
        ensureAnimationInfo().OooO0oO = Boolean.valueOf(z);
    }

    public void setAllowReturnTransitionOverlap(boolean z) {
        ensureAnimationInfo().OooO0o = Boolean.valueOf(z);
    }

    public void setAnimations(int i, int i2, int i3, int i4) {
        if (this.mAnimationInfo != null || i != 0 || i2 != 0 || i3 != 0 || i4 != 0) {
            ensureAnimationInfo().Wja3o2vx62 = i;
            ensureAnimationInfo().eyd3OXAZgV = i2;
            ensureAnimationInfo().DxDJysLV5r = i3;
            ensureAnimationInfo().BsUTWEAMAI = i4;
        }
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager == null || !isStateSaved()) {
            this.mArguments = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added and state has been saved");
    }

    public void setEnterSharedElementCallback(C1435OooOoO oooOoO) {
        ensureAnimationInfo().getClass();
    }

    public void setEnterTransition(Object obj) {
        ensureAnimationInfo().OyIbF7L6XB = obj;
    }

    public void setExitSharedElementCallback(C1435OooOoO oooOoO) {
        ensureAnimationInfo().getClass();
    }

    public void setExitTransition(Object obj) {
        ensureAnimationInfo().OooO0O0 = obj;
    }

    public void setFocusedView(View view) {
        ensureAnimationInfo().OooO = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z) {
        if (this.mHasMenu != z) {
            this.mHasMenu = z;
            if (isAdded() && !isHidden()) {
                ((OooO0o) this.mHost).o0000OO.invalidateMenu();
            }
        }
    }

    public void setInitialSavedState(SavedState savedState) {
        Bundle bundle;
        if (this.mFragmentManager == null) {
            if (savedState == null || (bundle = savedState.o0000OO0) == null) {
                bundle = null;
            }
            this.mSavedFragmentState = bundle;
            return;
        }
        throw new IllegalStateException("Fragment already added");
    }

    public void setMenuVisibility(boolean z) {
        if (this.mMenuVisible != z) {
            this.mMenuVisible = z;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                ((OooO0o) this.mHost).o0000OO.invalidateMenu();
            }
        }
    }

    public void setNextTransition(int i) {
        if (this.mAnimationInfo != null || i != 0) {
            ensureAnimationInfo();
            this.mAnimationInfo.R7N8DF4OVS = i;
        }
    }

    public void setPopDirection(boolean z) {
        if (this.mAnimationInfo != null) {
            ensureAnimationInfo().HISPj7KHQ7 = z;
        }
    }

    public void setPostOnViewCreatedAlpha(float f) {
        ensureAnimationInfo().OooO0oo = f;
    }

    public void setReenterTransition(Object obj) {
        ensureAnimationInfo().OooO0OO = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z) {
        int i = C1824eyd3OXAZgV.HISPj7KHQ7;
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(this);
        C1824eyd3OXAZgV.eyd3OXAZgV(setRetainInstanceUsageViolation);
        C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
        if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_RETAIN_INSTANCE_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), SetRetainInstanceUsageViolation.class)) {
            C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, setRetainInstanceUsageViolation);
        }
        this.mRetainInstance = z;
        OooOO0O oooOO0O = this.mFragmentManager;
        if (oooOO0O == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z) {
            oooOO0O.BsUTWEAMAI(this);
        } else {
            oooOO0O.oo000o(this);
        }
    }

    public void setReturnTransition(Object obj) {
        ensureAnimationInfo().OooO00o = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        ensureAnimationInfo().OooO0Oo = obj;
    }

    public void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        ensureAnimationInfo();
        C1830OooO0OO oooO0OO = this.mAnimationInfo;
        oooO0OO.cWbN6pumKk = arrayList;
        oooO0OO.SJowARcXwM = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        ensureAnimationInfo().OooO0o0 = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i) {
        if (fragment != null) {
            int i2 = C1824eyd3OXAZgV.HISPj7KHQ7;
            SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(this, fragment, i);
            C1824eyd3OXAZgV.eyd3OXAZgV(setTargetFragmentUsageViolation);
            C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
            if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), SetTargetFragmentUsageViolation.class)) {
                C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, setTargetFragmentUsageViolation);
            }
        }
        OooOO0O oooOO0O = this.mFragmentManager;
        OooOO0O oooOO0O2 = fragment != null ? fragment.mFragmentManager : null;
        if (oooOO0O == null || oooOO0O2 == null || oooOO0O == oooOO0O2) {
            Fragment fragment2 = fragment;
            while (fragment2 != null) {
                if (!fragment2.equals(this)) {
                    fragment2 = fragment2.getTargetFragment(false);
                } else {
                    throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
                }
            }
            if (fragment == null) {
                this.mTargetWho = null;
                this.mTarget = null;
            } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
                this.mTargetWho = null;
                this.mTarget = fragment;
            } else {
                this.mTargetWho = fragment.mWho;
                this.mTarget = null;
            }
            this.mTargetRequestCode = i;
            return;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o0("Fragment ", fragment, " must share the same FragmentManager to be set as a target fragment"));
    }

    @Deprecated
    public void setUserVisibleHint(boolean z) {
        int i = C1824eyd3OXAZgV.HISPj7KHQ7;
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(this, z);
        C1824eyd3OXAZgV.eyd3OXAZgV(setUserVisibleHintViolation);
        C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
        if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_SET_USER_VISIBLE_HINT) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), SetUserVisibleHintViolation.class)) {
            C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, setUserVisibleHintViolation);
        }
        if (!this.mUserVisibleHint && z && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            OooOO0O oooOO0O = this.mFragmentManager;
            oooOO0O.Ooooooo(oooOO0O.OooO0O0(this));
        }
        this.mUserVisibleHint = z;
        this.mDeferStart = this.mState < 5 && !z;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        OooO oooO = this.mHost;
        if (oooO != null) {
            return eyd3OXAZgV.Wja3o2vx62(((OooO0o) oooO).o0000OO, str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, (Bundle) null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (this.mHost != null) {
            if (OooOO0O.OoooOo0(2)) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(this);
                sb.append(" received the following in startIntentSenderForResult() requestCode: ");
                int i5 = i;
                sb.append(i);
                sb.append(" IntentSender: ");
                IntentSender intentSender2 = intentSender;
                sb.append(intentSender);
                sb.append(" fillInIntent: ");
                Intent intent2 = intent;
                sb.append(intent);
                sb.append(" options: ");
                sb.append(bundle);
                Log.v("FragmentManager", sb.toString());
            } else {
                IntentSender intentSender3 = intentSender;
                int i6 = i;
                Intent intent3 = intent;
                Bundle bundle2 = bundle;
            }
            getParentFragmentManager().OooooOo(this, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to Activity"));
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo != null && ensureAnimationInfo().OooOO0) {
            if (this.mHost == null) {
                ensureAnimationInfo().OooOO0 = false;
            } else if (Looper.myLooper() != this.mHost.R7N8DF4OVS().getLooper()) {
                this.mHost.R7N8DF4OVS().postAtFrontOfQueue(new C1828OooO00o(this, 1));
            } else {
                callStartTransitionListener(true);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb.append(" tag=");
            sb.append(this.mTag);
        }
        sb.append(")");
        return sb.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener((View.OnCreateContextMenuListener) null);
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Object();
        public final Bundle o0000OO0;

        public SavedState(Bundle bundle) {
            this.o0000OO0 = bundle;
        }

        public final int describeContents() {
            return 0;
        }

        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeBundle(this.o0000OO0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            Bundle readBundle = parcel.readBundle();
            this.o0000OO0 = readBundle;
            if (classLoader != null && readBundle != null) {
                readBundle.setClassLoader(classLoader);
            }
        }
    }

    private Fragment getTargetFragment(boolean z) {
        String str;
        if (z) {
            int i = C1824eyd3OXAZgV.HISPj7KHQ7;
            GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(this);
            C1824eyd3OXAZgV.eyd3OXAZgV(getTargetFragmentUsageViolation);
            C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(this);
            if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_TARGET_FRAGMENT_USAGE) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, getClass(), GetTargetFragmentUsageViolation.class)) {
                C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, getTargetFragmentUsageViolation);
            }
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        OooOO0O oooOO0O = this.mFragmentManager;
        if (oooOO0O == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return oooOO0O.OooOooO(str);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) C0362OooO0oO.DxDJysLV5r(context.getClassLoader(), str).getConstructor((Class[]) null).newInstance((Object[]) null);
            if (bundle != null) {
                bundle.setClassLoader(fragment.getClass().getClassLoader());
                fragment.setArguments(bundle);
            }
            return fragment;
        } catch (InstantiationException e) {
            throw new InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (IllegalAccessException e2) {
            throw new InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new InstantiationException(OooOOO0.OooO00o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }

    public final String getString(int i, Object... objArr) {
        return getResources().getString(i, objArr);
    }

    public final void postponeEnterTransition(long j, TimeUnit timeUnit) {
        ensureAnimationInfo().OooOO0 = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        OooOO0O oooOO0O = this.mFragmentManager;
        if (oooOO0O != null) {
            this.mPostponedHandler = oooOO0O.Oooo0oO().R7N8DF4OVS();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j));
    }

    public final <I, O> DxDJysLV5r registerForActivityResult(C0613Wja3o2vx62 wja3o2vx62, androidx.activity.result.HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        return prepareCallInternal(wja3o2vx62, new com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV(hISPj7KHQ7, 16), hISPj7KHQ72);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        OooO oooO = this.mHost;
        if (oooO != null) {
            oooO.cWbN6pumKk(intent, -1, bundle);
            return;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to Activity"));
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().OooooOO(this, intent, i, bundle);
            return;
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", this, " not attached to Activity"));
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        OooO oooO = this.mHost;
        if (oooO != null) {
            FragmentActivity fragmentActivity = ((OooO0o) oooO).o0000OO;
            LayoutInflater cloneInContext = fragmentActivity.getLayoutInflater().cloneInContext(fragmentActivity);
            cloneInContext.setFactory2(this.mChildFragmentManager.Oooo0oo());
            return cloneInContext;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    private void restoreViewState() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            Bundle bundle = this.mSavedFragmentState;
            restoreViewState(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.mSavedFragmentState = null;
    }

    public Fragment(int i) {
        this();
        this.mContentLayoutId = i;
    }
}
