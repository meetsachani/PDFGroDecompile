package androidx.fragment.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.DxDJysLV5r;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.Oooo0.OooO0O0;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000OOO.C1432OooOo0;
import oOOO0O0O.o000OOo0.R7N8DF4OVS;
import oOOO0O0O.o000OOo0.cWbN6pumKk;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1519OooOO0o;
import oOOO0O0O.o000Oooo.C1520OooOOOo;
import oOOO0O0O.o000ooo.C1823Wja3o2vx62;
import oOOO0O0O.o000ooo.C1824eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1834OooO0oO;
import oOOO0O0O.o000ooo0.C1836OooOO0o;
import oOOO0O0O.o000ooo0.C1839OooOOo0;
import oOOO0O0O.o000ooo0.C1842OooOo0O;
import oOOO0O0O.o000ooo0.C1849OooOooO;
import oOOO0O0O.o000ooo0.C1854Oooo0OO;
import oOOO0O0O.o000ooo0.OooO;
import oOOO0O0O.o000ooo0.OooOOO;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o000ooo0.OooOOOO;
import oOOO0O0O.o000ooo0.OooOo;
import oOOO0O0O.o00OOOo.OooO00o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class OooOO0O {
    private static boolean DEBUG = false;
    private static final String EXTRA_CREATED_FILLIN_INTENT = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    private static final String FRAGMENT_KEY_PREFIX = "fragment_";
    private static final String FRAGMENT_MANAGER_STATE_KEY = "state";
    private static final String RESULT_KEY_PREFIX = "result_";
    private static final String SAVED_STATE_KEY = "android:support:fragments";
    public ArrayDeque DxDJysLV5r = new ArrayDeque();
    public ArrayList HISPj7KHQ7;
    public int Wja3o2vx62 = -1;
    public Fragment eyd3OXAZgV;
    private ArrayList<OooO00o> mBackStackChangeListeners;
    private final AtomicInteger mBackStackIndex = new AtomicInteger();
    private final Map<String, BackStackState> mBackStackStates = C0810OooO0o.OooOOO0();
    private C1834OooO0oO mContainer;
    private ArrayList<Fragment> mCreatedMenus;
    private C1854Oooo0OO mDefaultSpecialEffectsControllerFactory = new C1303OooOO0o(18);
    private boolean mDestroyed;
    private Runnable mExecCommit = new C0404OooO0Oo((Object) this, 16);
    private boolean mExecutingActions;
    private C0362OooO0oO mFragmentFactory = null;
    /* access modifiers changed from: private */
    public final OooOOOO mFragmentStore = new OooOOOO();
    private boolean mHavePendingDeferredStart;
    private OooO mHost;
    private C0362OooO0oO mHostFragmentFactory = new OooOOOO(this);
    private final OooO mLayoutInflaterFactory = new OooO(this);
    private final oOOO0O0O.o000ooo0.OooOO0O mLifecycleCallbacksDispatcher = new oOOO0O0O.o000ooo0.OooOO0O(this);
    private final C1520OooOOOo mMenuProvider = new OooOOO(this);
    private boolean mNeedMenuInvalidate;
    private FragmentManagerViewModel mNonConfig;
    private final CopyOnWriteArrayList<C1842OooOo0O> mOnAttachListeners = new CopyOnWriteArrayList<>();
    private final OooOo00 mOnBackPressedCallback = new C0600OooOoO0((Object) this, 1);
    private DxDJysLV5r mOnBackPressedDispatcher;
    private final C1505Wja3o2vx62 mOnConfigurationChangedListener = new C1836OooOO0o(this, 0);
    private final C1505Wja3o2vx62 mOnMultiWindowModeChangedListener = new C1836OooOO0o(this, 2);
    private final C1505Wja3o2vx62 mOnPictureInPictureModeChangedListener = new C1836OooOO0o(this, 3);
    private final C1505Wja3o2vx62 mOnTrimMemoryListener = new C1836OooOO0o(this, 1);
    private Fragment mParent;
    private final ArrayList<C1839OooOOo0> mPendingActions = new ArrayList<>();
    private oOOO0O0O.Oooo0.DxDJysLV5r mRequestPermissions;
    private final Map<String, Object> mResultListeners = C0810OooO0o.OooOOO0();
    private final Map<String, Bundle> mResults = C0810OooO0o.OooOOO0();
    private C1854Oooo0OO mSpecialEffectsControllerFactory = null;
    private oOOO0O0O.Oooo0.DxDJysLV5r mStartActivityForResult;
    private oOOO0O0O.Oooo0.DxDJysLV5r mStartIntentSenderForResult;
    private boolean mStateSaved;
    private boolean mStopped;
    private C1823Wja3o2vx62 mStrictModePolicy;
    private ArrayList<Fragment> mTmpAddedFragments;
    private ArrayList<Boolean> mTmpIsPop;
    private ArrayList<HISPj7KHQ7> mTmpRecords;

    public static boolean OoooOo0(int i) {
        return DEBUG || Log.isLoggable("FragmentManager", i);
    }

    public static boolean OoooOoO(Fragment fragment) {
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        Iterator it2 = fragment.mChildFragmentManager.mFragmentStore.OooO0OO().iterator();
        boolean z = false;
        while (it2.hasNext()) {
            Fragment fragment2 = (Fragment) it2.next();
            if (fragment2 != null) {
                z = OoooOoO(fragment2);
                continue;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean Ooooo00(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        OooOO0O oooOO0O = fragment.mFragmentManager;
        return fragment.equals(oooOO0O.eyd3OXAZgV) && Ooooo00(oooOO0O.mParent);
    }

    public static void o000OOo(Fragment fragment) {
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void BsUTWEAMAI(Fragment fragment) {
        this.mNonConfig.Wja3o2vx62(fragment);
    }

    public final void DxDJysLV5r(OooO00o oooO00o) {
        if (this.mBackStackChangeListeners == null) {
            this.mBackStackChangeListeners = new ArrayList<>();
        }
        this.mBackStackChangeListeners.add(oooO00o);
    }

    public final boolean OooO(Menu menu, MenuInflater menuInflater) {
        if (this.Wja3o2vx62 < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.OooO0o()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z = true;
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i = 0; i < this.mCreatedMenus.size(); i++) {
                Fragment fragment2 = this.mCreatedMenus.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public final HashSet OooO00o() {
        C0366OooOOo oooOOo;
        HashSet hashSet = new HashSet();
        Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
        while (it2.hasNext()) {
            ViewGroup viewGroup = ((OooOOO) it2.next()).OooO0O0().mContainer;
            if (viewGroup != null) {
                C8255OooO0o0.OooOOO0(OoooO0(), "factory");
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof C0366OooOOo) {
                    oooOOo = (C0366OooOOo) tag;
                } else {
                    oooOOo = new C0366OooOOo(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, oooOOo);
                }
                hashSet.add(oooOOo);
            }
        }
        return hashSet;
    }

    public final OooOOO OooO0O0(Fragment fragment) {
        OooOOO OooO0o0 = this.mFragmentStore.OooO0o0(fragment.mWho);
        if (OooO0o0 != null) {
            return OooO0o0;
        }
        OooOOO oooOOO = new OooOOO(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
        oooOOO.OooO0Oo(this.mHost.BsUTWEAMAI().getClassLoader());
        oooOOO.OooO(this.Wja3o2vx62);
        return oooOOO;
    }

    public final void OooO0OO(Fragment fragment) {
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (OoooOo0(2)) {
                    Log.v("FragmentManager", "remove from detach: " + fragment);
                }
                this.mFragmentStore.OooOO0o(fragment);
                if (OoooOoO(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
                o0O0O00(fragment);
            }
        }
    }

    public final void OooO0Oo() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.OooO0o(false);
        OooOo0O(4);
    }

    public final void OooO0o(boolean z, Configuration configuration) {
        if (!z || !(this.mHost instanceof R7N8DF4OVS)) {
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.performConfigurationChanged(configuration);
                    if (z) {
                        fragment.mChildFragmentManager.OooO0o(true, configuration);
                    }
                }
            }
            return;
        }
        o000000(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        throw null;
    }

    public final void OooO0o0() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.OooO0o(false);
        OooOo0O(0);
    }

    public final boolean OooO0oO(MenuItem menuItem) {
        if (this.Wja3o2vx62 < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.OooO0o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void OooO0oo() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.OooO0o(false);
        OooOo0O(1);
    }

    public final void OooOO0() {
        boolean z = true;
        this.mDestroyed = true;
        OooOoOO(true);
        Iterator it2 = OooO00o().iterator();
        while (it2.hasNext()) {
            ((C0366OooOOo) it2.next()).OooO0O0();
        }
        OooO oooO = this.mHost;
        if (oooO instanceof ViewModelStoreOwner) {
            z = this.mFragmentStore.OooO0oO().OooO0Oo();
        } else if (oooO.BsUTWEAMAI() instanceof Activity) {
            z = true ^ ((Activity) this.mHost.BsUTWEAMAI()).isChangingConfigurations();
        }
        if (z) {
            for (BackStackState backStackState : this.mBackStackStates.values()) {
                for (String BsUTWEAMAI : backStackState.o0000OO0) {
                    this.mFragmentStore.OooO0oO().BsUTWEAMAI(BsUTWEAMAI, false);
                }
            }
        }
        OooOo0O(-1);
        OooO oooO2 = this.mHost;
        if (oooO2 instanceof cWbN6pumKk) {
            ((cWbN6pumKk) oooO2).removeOnTrimMemoryListener(this.mOnTrimMemoryListener);
        }
        OooO oooO3 = this.mHost;
        if (oooO3 instanceof R7N8DF4OVS) {
            ((R7N8DF4OVS) oooO3).removeOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        OooO oooO4 = this.mHost;
        if (oooO4 instanceof oOOO0O0O.o000OOO.OooOo00) {
            ((oOOO0O0O.o000OOO.OooOo00) oooO4).removeOnMultiWindowModeChangedListener(this.mOnMultiWindowModeChangedListener);
        }
        OooO oooO5 = this.mHost;
        if (oooO5 instanceof C1432OooOo0) {
            ((C1432OooOo0) oooO5).removeOnPictureInPictureModeChangedListener(this.mOnPictureInPictureModeChangedListener);
        }
        OooO oooO6 = this.mHost;
        if ((oooO6 instanceof C1519OooOO0o) && this.mParent == null) {
            ((C1519OooOO0o) oooO6).removeMenuProvider(this.mMenuProvider);
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            this.mOnBackPressedCallback.SJowARcXwM();
            this.mOnBackPressedDispatcher = null;
        }
        oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r = this.mStartActivityForResult;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
            this.mStartIntentSenderForResult.eyd3OXAZgV();
            this.mRequestPermissions.eyd3OXAZgV();
        }
    }

    public final void OooOO0O(boolean z) {
        if (!z || !(this.mHost instanceof cWbN6pumKk)) {
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.performLowMemory();
                    if (z) {
                        fragment.mChildFragmentManager.OooOO0O(true);
                    }
                }
            }
            return;
        }
        o000000(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        throw null;
    }

    public final void OooOO0o(boolean z, boolean z2) {
        if (!z2 || !(this.mHost instanceof oOOO0O0O.o000OOO.OooOo00)) {
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.performMultiWindowModeChanged(z);
                    if (z2) {
                        fragment.mChildFragmentManager.OooOO0o(z, true);
                    }
                }
            }
            return;
        }
        o000000(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        throw null;
    }

    public final void OooOOO() {
        Iterator it2 = this.mFragmentStore.OooO0OO().iterator();
        while (it2.hasNext()) {
            Fragment fragment = (Fragment) it2.next();
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.OooOOO();
            }
        }
    }

    public final void OooOOO0(Fragment fragment) {
        Iterator<C1842OooOo0O> it2 = this.mOnAttachListeners.iterator();
        while (it2.hasNext()) {
            it2.next().HISPj7KHQ7(this, fragment);
        }
    }

    public final boolean OooOOOO(MenuItem menuItem) {
        if (this.Wja3o2vx62 < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.OooO0o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void OooOOOo(Menu menu) {
        if (this.Wja3o2vx62 >= 1) {
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    public final void OooOOo(boolean z, boolean z2) {
        if (!z2 || !(this.mHost instanceof C1432OooOo0)) {
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.performPictureInPictureModeChanged(z);
                    if (z2) {
                        fragment.mChildFragmentManager.OooOOo(z, true);
                    }
                }
            }
            return;
        }
        o000000(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        throw null;
    }

    public final void OooOOo0(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.mFragmentStore.R7N8DF4OVS(fragment.mWho))) {
                fragment.performPrimaryNavigationFragmentChanged();
            }
        }
    }

    public final boolean OooOOoo(Menu menu) {
        boolean z = false;
        if (this.Wja3o2vx62 < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.OooO0o()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    public final void OooOo(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, "    ");
        this.mFragmentStore.BsUTWEAMAI(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.mCreatedMenus;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(this.mCreatedMenus.get(i).toString());
            }
        }
        ArrayList arrayList2 = this.HISPj7KHQ7;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.HISPj7KHQ7.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(hISPj7KHQ7.toString());
                hISPj7KHQ7.SJowARcXwM(OyIbF7L6XB, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            try {
                int size3 = this.mPendingActions.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i3 = 0; i3 < size3; i3++) {
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i3);
                        printWriter.print(": ");
                        printWriter.println(this.mPendingActions.get(i3));
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.Wja3o2vx62);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public final void OooOo0() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.OooO0o(false);
        OooOo0O(5);
    }

    public final void OooOo00() {
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.OooO0o(false);
        OooOo0O(7);
    }

    /* JADX INFO: finally extract failed */
    public final void OooOo0O(int i) {
        try {
            this.mExecutingActions = true;
            this.mFragmentStore.DxDJysLV5r(i);
            Oooooo0(i, false);
            Iterator it2 = OooO00o().iterator();
            while (it2.hasNext()) {
                ((C0366OooOOo) it2.next()).OooO0O0();
            }
            this.mExecutingActions = false;
            OooOoOO(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    public final void OooOo0o() {
        this.mStopped = true;
        this.mNonConfig.OooO0o(true);
        OooOo0O(4);
    }

    public final void OooOoO(boolean z) {
        if (this.mExecutingActions) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.mHost == null) {
            if (this.mDestroyed) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() != this.mHost.R7N8DF4OVS().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        } else if (!z && Ooooo0o()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        } else if (this.mTmpRecords == null) {
            this.mTmpRecords = new ArrayList<>();
            this.mTmpIsPop = new ArrayList<>();
        }
    }

    public final void OooOoO0(C1839OooOOo0 oooOOo0, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            } else if (Ooooo0o()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.mPendingActions) {
            try {
                if (this.mHost != null) {
                    this.mPendingActions.add(oooOOo0);
                    o0OOO0o();
                } else if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean OooOoOO(boolean z) {
        boolean z2;
        OooOoO(z);
        boolean z3 = false;
        while (true) {
            ArrayList<HISPj7KHQ7> arrayList = this.mTmpRecords;
            ArrayList<Boolean> arrayList2 = this.mTmpIsPop;
            synchronized (this.mPendingActions) {
                if (this.mPendingActions.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size = this.mPendingActions.size();
                        z2 = false;
                        for (int i = 0; i < size; i++) {
                            z2 |= this.mPendingActions.get(i).HISPj7KHQ7(arrayList, arrayList2);
                        }
                    } finally {
                        this.mPendingActions.clear();
                        this.mHost.R7N8DF4OVS().removeCallbacks(this.mExecCommit);
                    }
                }
            }
            if (z2) {
                z3 = true;
                this.mExecutingActions = true;
                try {
                    o00ooo(this.mTmpRecords, this.mTmpIsPop);
                } finally {
                    OyIbF7L6XB();
                }
            } else {
                o000000o();
                if (this.mHavePendingDeferredStart) {
                    this.mHavePendingDeferredStart = false;
                    Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
                    while (it2.hasNext()) {
                        Ooooooo((OooOOO) it2.next());
                    }
                }
                this.mFragmentStore.Wja3o2vx62();
                return z3;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v3, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v4, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v53, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v8, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v10, resolved type: androidx.navigation.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoo(int r25, int r26, java.util.ArrayList r27, java.util.ArrayList r28) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r2 = r27
            r3 = r25
            r4 = r28
            java.lang.Object r5 = r2.get(r3)
            androidx.fragment.app.HISPj7KHQ7 r5 = (androidx.fragment.app.HISPj7KHQ7) r5
            boolean r5 = r5.OooO0oO
            java.util.ArrayList<androidx.fragment.app.Fragment> r6 = r0.mTmpAddedFragments
            if (r6 != 0) goto L_0x001e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0.mTmpAddedFragments = r6
            goto L_0x0021
        L_0x001e:
            r6.clear()
        L_0x0021:
            java.util.ArrayList<androidx.fragment.app.Fragment> r6 = r0.mTmpAddedFragments
            androidx.fragment.app.OooOOOO r7 = r0.mFragmentStore
            java.util.List r7 = r7.OooO0o()
            r6.addAll(r7)
            androidx.fragment.app.Fragment r6 = r0.eyd3OXAZgV
            r8 = r3
            r9 = 0
        L_0x0030:
            r10 = 1
            if (r8 >= r1) goto L_0x0175
            java.lang.Object r12 = r2.get(r8)
            androidx.fragment.app.HISPj7KHQ7 r12 = (androidx.fragment.app.HISPj7KHQ7) r12
            java.lang.Object r13 = r4.get(r8)
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 != 0) goto L_0x012a
            java.util.ArrayList<androidx.fragment.app.Fragment> r13 = r0.mTmpAddedFragments
            r15 = 0
        L_0x0048:
            java.util.ArrayList r11 = r12.HISPj7KHQ7
            int r7 = r11.size()
            if (r15 >= r7) goto L_0x0161
            java.lang.Object r7 = r11.get(r15)
            oOOO0O0O.o000ooo0.OooOo r7 = (oOOO0O0O.o000ooo0.OooOo) r7
            int r14 = r7.HISPj7KHQ7
            if (r14 == r10) goto L_0x011a
            r10 = 2
            r3 = 9
            if (r14 == r10) goto L_0x009b
            r10 = 3
            if (r14 == r10) goto L_0x0084
            r10 = 6
            if (r14 == r10) goto L_0x0084
            r10 = 7
            if (r14 == r10) goto L_0x0081
            r10 = 8
            if (r14 == r10) goto L_0x006d
            goto L_0x007e
        L_0x006d:
            oOOO0O0O.o000ooo0.OooOo r10 = new oOOO0O0O.o000ooo0.OooOo
            r14 = 0
            r10.<init>(r6, r3, r14)
            r11.add(r15, r10)
            r3 = 1
            r7.eyd3OXAZgV = r3
            int r15 = r15 + 1
            androidx.fragment.app.Fragment r3 = r7.Wja3o2vx62
            r6 = r3
        L_0x007e:
            r2 = 1
            goto L_0x0120
        L_0x0081:
            r2 = 1
            goto L_0x011b
        L_0x0084:
            androidx.fragment.app.Fragment r10 = r7.Wja3o2vx62
            r13.remove(r10)
            androidx.fragment.app.Fragment r7 = r7.Wja3o2vx62
            if (r7 != r6) goto L_0x007e
            oOOO0O0O.o000ooo0.OooOo r6 = new oOOO0O0O.o000ooo0.OooOo
            r6.<init>(r7, r3)
            r11.add(r15, r6)
            int r15 = r15 + 1
            r2 = 1
            r6 = 0
            goto L_0x0120
        L_0x009b:
            androidx.fragment.app.Fragment r10 = r7.Wja3o2vx62
            int r14 = r10.mContainerId
            int r18 = r13.size()
            r17 = 1
            int r18 = r18 + -1
            r3 = r18
            r18 = 0
        L_0x00ab:
            if (r3 < 0) goto L_0x0109
            java.lang.Object r20 = r13.get(r3)
            r4 = r20
            androidx.fragment.app.Fragment r4 = (androidx.fragment.app.Fragment) r4
            int r2 = r4.mContainerId
            if (r2 != r14) goto L_0x00fd
            if (r4 != r10) goto L_0x00c1
            r19 = r14
            r2 = 1
            r18 = 1
            goto L_0x0100
        L_0x00c1:
            if (r4 != r6) goto L_0x00d5
            oOOO0O0O.o000ooo0.OooOo r2 = new oOOO0O0O.o000ooo0.OooOo
            r19 = r14
            r6 = 0
            r14 = 9
            r2.<init>(r4, r14, r6)
            r11.add(r15, r2)
            int r15 = r15 + 1
            r2 = r6
            r6 = 0
            goto L_0x00da
        L_0x00d5:
            r19 = r14
            r2 = 0
            r14 = 9
        L_0x00da:
            oOOO0O0O.o000ooo0.OooOo r14 = new oOOO0O0O.o000ooo0.OooOo
            r21 = r6
            r6 = 3
            r14.<init>(r4, r6, r2)
            int r2 = r7.DxDJysLV5r
            r14.DxDJysLV5r = r2
            int r2 = r7.R7N8DF4OVS
            r14.R7N8DF4OVS = r2
            int r2 = r7.BsUTWEAMAI
            r14.BsUTWEAMAI = r2
            int r2 = r7.cWbN6pumKk
            r14.cWbN6pumKk = r2
            r11.add(r15, r14)
            r13.remove(r4)
            r2 = 1
            int r15 = r15 + r2
            r6 = r21
            goto L_0x0100
        L_0x00fd:
            r19 = r14
            r2 = 1
        L_0x0100:
            int r3 = r3 + -1
            r2 = r27
            r4 = r28
            r14 = r19
            goto L_0x00ab
        L_0x0109:
            r2 = 1
            if (r18 == 0) goto L_0x0112
            r11.remove(r15)
            int r15 = r15 + -1
            goto L_0x0120
        L_0x0112:
            r7.HISPj7KHQ7 = r2
            r7.eyd3OXAZgV = r2
            r13.add(r10)
            goto L_0x0120
        L_0x011a:
            r2 = r10
        L_0x011b:
            androidx.fragment.app.Fragment r3 = r7.Wja3o2vx62
            r13.add(r3)
        L_0x0120:
            int r15 = r15 + r2
            r3 = r25
            r4 = r28
            r10 = r2
            r2 = r27
            goto L_0x0048
        L_0x012a:
            r2 = r10
            java.util.ArrayList<androidx.fragment.app.Fragment> r3 = r0.mTmpAddedFragments
            java.util.ArrayList r4 = r12.HISPj7KHQ7
            int r7 = r4.size()
            int r7 = r7 - r2
        L_0x0134:
            if (r7 < 0) goto L_0x0161
            java.lang.Object r10 = r4.get(r7)
            oOOO0O0O.o000ooo0.OooOo r10 = (oOOO0O0O.o000ooo0.OooOo) r10
            int r11 = r10.HISPj7KHQ7
            if (r11 == r2) goto L_0x0157
            r2 = 3
            if (r11 == r2) goto L_0x0151
            switch(r11) {
                case 6: goto L_0x0151;
                case 7: goto L_0x0158;
                case 8: goto L_0x014f;
                case 9: goto L_0x014c;
                case 10: goto L_0x0147;
                default: goto L_0x0146;
            }
        L_0x0146:
            goto L_0x015d
        L_0x0147:
            androidx.lifecycle.Lifecycle$State r11 = r10.SJowARcXwM
            r10.OyIbF7L6XB = r11
            goto L_0x015d
        L_0x014c:
            androidx.fragment.app.Fragment r6 = r10.Wja3o2vx62
            goto L_0x015d
        L_0x014f:
            r6 = 0
            goto L_0x015d
        L_0x0151:
            androidx.fragment.app.Fragment r10 = r10.Wja3o2vx62
            r3.add(r10)
            goto L_0x015d
        L_0x0157:
            r2 = 3
        L_0x0158:
            androidx.fragment.app.Fragment r10 = r10.Wja3o2vx62
            r3.remove(r10)
        L_0x015d:
            int r7 = r7 + -1
            r2 = 1
            goto L_0x0134
        L_0x0161:
            if (r9 != 0) goto L_0x016a
            boolean r2 = r12.cWbN6pumKk
            if (r2 == 0) goto L_0x0168
            goto L_0x016a
        L_0x0168:
            r9 = 0
            goto L_0x016b
        L_0x016a:
            r9 = 1
        L_0x016b:
            int r8 = r8 + 1
            r3 = r25
            r2 = r27
            r4 = r28
            goto L_0x0030
        L_0x0175:
            java.util.ArrayList<androidx.fragment.app.Fragment> r2 = r0.mTmpAddedFragments
            r2.clear()
            if (r5 != 0) goto L_0x01b4
            int r2 = r0.Wja3o2vx62
            r3 = 1
            if (r2 < r3) goto L_0x01b4
            r2 = r25
        L_0x0183:
            if (r2 >= r1) goto L_0x01b4
            r3 = r27
            java.lang.Object r4 = r3.get(r2)
            androidx.fragment.app.HISPj7KHQ7 r4 = (androidx.fragment.app.HISPj7KHQ7) r4
            java.util.ArrayList r4 = r4.HISPj7KHQ7
            java.util.Iterator r4 = r4.iterator()
        L_0x0193:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01b1
            java.lang.Object r5 = r4.next()
            oOOO0O0O.o000ooo0.OooOo r5 = (oOOO0O0O.o000ooo0.OooOo) r5
            androidx.fragment.app.Fragment r5 = r5.Wja3o2vx62
            if (r5 == 0) goto L_0x0193
            androidx.fragment.app.OooOO0O r6 = r5.mFragmentManager
            if (r6 == 0) goto L_0x0193
            androidx.fragment.app.OooOOO r5 = r0.OooO0O0(r5)
            androidx.fragment.app.OooOOOO r6 = r0.mFragmentStore
            r6.OooO(r5)
            goto L_0x0193
        L_0x01b1:
            int r2 = r2 + 1
            goto L_0x0183
        L_0x01b4:
            r3 = r27
            r2 = r25
        L_0x01b8:
            r4 = -1
            if (r2 >= r1) goto L_0x0381
            java.lang.Object r5 = r3.get(r2)
            androidx.fragment.app.HISPj7KHQ7 r5 = (androidx.fragment.app.HISPj7KHQ7) r5
            r6 = r28
            java.lang.Object r7 = r6.get(r2)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            java.lang.String r8 = "Unknown cmd: "
            if (r7 == 0) goto L_0x02ac
            r5.BsUTWEAMAI(r4)
            java.util.ArrayList r4 = r5.HISPj7KHQ7
            int r7 = r4.size()
            r10 = 1
            int r7 = r7 - r10
        L_0x01dc:
            if (r7 < 0) goto L_0x037d
            java.lang.Object r11 = r4.get(r7)
            oOOO0O0O.o000ooo0.OooOo r11 = (oOOO0O0O.o000ooo0.OooOo) r11
            androidx.fragment.app.Fragment r12 = r11.Wja3o2vx62
            if (r12 == 0) goto L_0x0214
            boolean r13 = r5.OooOO0O
            r12.mBeingSaved = r13
            r12.setPopDirection(r10)
            int r10 = r5.R7N8DF4OVS
            r13 = 8194(0x2002, float:1.1482E-41)
            r14 = 4097(0x1001, float:5.741E-42)
            if (r10 == r14) goto L_0x020a
            if (r10 == r13) goto L_0x0207
            r13 = 4100(0x1004, float:5.745E-42)
            r14 = 8197(0x2005, float:1.1486E-41)
            if (r10 == r14) goto L_0x020a
            r15 = 4099(0x1003, float:5.744E-42)
            if (r10 == r15) goto L_0x0209
            if (r10 == r13) goto L_0x0207
            r13 = 0
            goto L_0x020a
        L_0x0207:
            r13 = r14
            goto L_0x020a
        L_0x0209:
            r13 = r15
        L_0x020a:
            r12.setNextTransition(r13)
            java.util.ArrayList r10 = r5.OooO0o
            java.util.ArrayList r13 = r5.OooO0o0
            r12.setSharedElementNames(r10, r13)
        L_0x0214:
            int r10 = r11.HISPj7KHQ7
            androidx.fragment.app.OooOO0O r13 = r5.OooO0oo
            switch(r10) {
                case 1: goto L_0x0296;
                case 2: goto L_0x021b;
                case 3: goto L_0x0287;
                case 4: goto L_0x0275;
                case 5: goto L_0x0262;
                case 6: goto L_0x0253;
                case 7: goto L_0x0240;
                case 8: goto L_0x023b;
                case 9: goto L_0x0237;
                case 10: goto L_0x022f;
                default: goto L_0x021b;
            }
        L_0x021b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r11.HISPj7KHQ7
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x022f:
            androidx.lifecycle.Lifecycle$State r10 = r11.SJowARcXwM
            r13.o0OO00O(r12, r10)
        L_0x0234:
            r10 = 1
            goto L_0x02a8
        L_0x0237:
            r13.oo0o0Oo(r12)
            goto L_0x0234
        L_0x023b:
            r10 = 0
            r13.oo0o0Oo(r10)
            goto L_0x0234
        L_0x0240:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r10 = 1
            r13.o0Oo0oo(r12, r10)
            r13.OooO0OO(r12)
            goto L_0x0234
        L_0x0253:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r13.SJowARcXwM(r12)
            goto L_0x0234
        L_0x0262:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r10 = 1
            r13.o0Oo0oo(r12, r10)
            r13.o000oOoO(r12)
            goto L_0x0234
        L_0x0275:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r13.getClass()
            o000OOo(r12)
            goto L_0x0234
        L_0x0287:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r13.Wja3o2vx62(r12)
            goto L_0x0234
        L_0x0296:
            int r10 = r11.DxDJysLV5r
            int r14 = r11.BsUTWEAMAI
            int r15 = r11.R7N8DF4OVS
            int r11 = r11.cWbN6pumKk
            r12.setAnimations(r10, r14, r15, r11)
            r10 = 1
            r13.o0Oo0oo(r12, r10)
            r13.o00o0O(r12)
        L_0x02a8:
            int r7 = r7 + -1
            goto L_0x01dc
        L_0x02ac:
            r10 = 1
            r5.BsUTWEAMAI(r10)
            java.util.ArrayList r4 = r5.HISPj7KHQ7
            int r7 = r4.size()
            r14 = 0
        L_0x02b7:
            if (r14 >= r7) goto L_0x037d
            java.lang.Object r10 = r4.get(r14)
            oOOO0O0O.o000ooo0.OooOo r10 = (oOOO0O0O.o000ooo0.OooOo) r10
            androidx.fragment.app.Fragment r11 = r10.Wja3o2vx62
            if (r11 == 0) goto L_0x02d7
            boolean r12 = r5.OooOO0O
            r11.mBeingSaved = r12
            r12 = 0
            r11.setPopDirection(r12)
            int r12 = r5.R7N8DF4OVS
            r11.setNextTransition(r12)
            java.util.ArrayList r12 = r5.OooO0o0
            java.util.ArrayList r13 = r5.OooO0o
            r11.setSharedElementNames(r12, r13)
        L_0x02d7:
            int r12 = r10.HISPj7KHQ7
            androidx.fragment.app.OooOO0O r13 = r5.OooO0oo
            switch(r12) {
                case 1: goto L_0x0363;
                case 2: goto L_0x02de;
                case 3: goto L_0x0352;
                case 4: goto L_0x0341;
                case 5: goto L_0x032c;
                case 6: goto L_0x031b;
                case 7: goto L_0x0305;
                case 8: goto L_0x0300;
                case 9: goto L_0x02fb;
                case 10: goto L_0x02f2;
                default: goto L_0x02de;
            }
        L_0x02de:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            int r3 = r10.HISPj7KHQ7
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x02f2:
            androidx.lifecycle.Lifecycle$State r10 = r10.OyIbF7L6XB
            r13.o0OO00O(r11, r10)
        L_0x02f7:
            r16 = r4
            goto L_0x0377
        L_0x02fb:
            r12 = 0
            r13.oo0o0Oo(r12)
            goto L_0x02f7
        L_0x0300:
            r12 = 0
            r13.oo0o0Oo(r11)
            goto L_0x02f7
        L_0x0305:
            r12 = 0
            int r15 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            r16 = r4
            int r4 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r15, r12, r4, r10)
            r4 = 0
            r13.o0Oo0oo(r11, r4)
            r13.SJowARcXwM(r11)
            goto L_0x0377
        L_0x031b:
            r16 = r4
            int r4 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            int r15 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r4, r12, r15, r10)
            r13.OooO0OO(r11)
            goto L_0x0377
        L_0x032c:
            r16 = r4
            int r4 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            int r15 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r4, r12, r15, r10)
            r4 = 0
            r13.o0Oo0oo(r11, r4)
            o000OOo(r11)
            goto L_0x0377
        L_0x0341:
            r16 = r4
            int r4 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            int r15 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r4, r12, r15, r10)
            r13.o000oOoO(r11)
            goto L_0x0377
        L_0x0352:
            r16 = r4
            int r4 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            int r15 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r4, r12, r15, r10)
            r13.o00o0O(r11)
            goto L_0x0377
        L_0x0363:
            r16 = r4
            int r4 = r10.DxDJysLV5r
            int r12 = r10.BsUTWEAMAI
            int r15 = r10.R7N8DF4OVS
            int r10 = r10.cWbN6pumKk
            r11.setAnimations(r4, r12, r15, r10)
            r4 = 0
            r13.o0Oo0oo(r11, r4)
            r13.Wja3o2vx62(r11)
        L_0x0377:
            int r14 = r14 + 1
            r4 = r16
            goto L_0x02b7
        L_0x037d:
            int r2 = r2 + 1
            goto L_0x01b8
        L_0x0381:
            r6 = r28
            int r2 = r1 + -1
            java.lang.Object r2 = r6.get(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r9 == 0) goto L_0x05e2
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r5 = r0.mBackStackChangeListeners
            if (r5 == 0) goto L_0x05e2
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x05e2
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            java.util.Iterator r7 = r27.iterator()
        L_0x03a4:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x03d8
            java.lang.Object r8 = r7.next()
            androidx.fragment.app.HISPj7KHQ7 r8 = (androidx.fragment.app.HISPj7KHQ7) r8
            java.util.HashSet r10 = new java.util.HashSet
            r10.<init>()
            r14 = 0
        L_0x03b6:
            java.util.ArrayList r11 = r8.HISPj7KHQ7
            int r11 = r11.size()
            if (r14 >= r11) goto L_0x03d4
            java.util.ArrayList r11 = r8.HISPj7KHQ7
            java.lang.Object r11 = r11.get(r14)
            oOOO0O0O.o000ooo0.OooOo r11 = (oOOO0O0O.o000ooo0.OooOo) r11
            androidx.fragment.app.Fragment r11 = r11.Wja3o2vx62
            if (r11 == 0) goto L_0x03d1
            boolean r12 = r8.cWbN6pumKk
            if (r12 == 0) goto L_0x03d1
            r10.add(r11)
        L_0x03d1:
            int r14 = r14 + 1
            goto L_0x03b6
        L_0x03d4:
            r5.addAll(r10)
            goto L_0x03a4
        L_0x03d8:
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r7 = r0.mBackStackChangeListeners
            java.util.Iterator r7 = r7.iterator()
        L_0x03de:
            boolean r8 = r7.hasNext()
            java.lang.String r10 = "FragmentNavigator"
            java.lang.String r11 = " associated with entry "
            java.lang.String r12 = "fragment"
            if (r8 == 0) goto L_0x0482
            java.lang.Object r8 = r7.next()
            oOOO0O0O.o00OOOo.OooO00o r8 = (oOOO0O0O.o00OOOo.OooO00o) r8
            java.util.Iterator r13 = r5.iterator()
        L_0x03f4:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x03de
            java.lang.Object r14 = r13.next()
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            r8.getClass()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r12)
            if (r2 == 0) goto L_0x0477
            oOOO0O0O.oOooo0o.OooOoOO r15 = r8.HISPj7KHQ7
            oOOO0O0O.oO0oOoo0.OooooOo r16 = r15.HISPj7KHQ7()
            java.lang.Object r16 = r16.getValue()
            r4 = r16
            java.util.List r4 = (java.util.List) r4
            r16 = r7
            int r7 = r4.size()
            java.util.ListIterator r4 = r4.listIterator(r7)
        L_0x0420:
            boolean r7 = r4.hasPrevious()
            if (r7 == 0) goto L_0x0444
            java.lang.Object r7 = r4.previous()
            r19 = r7
            androidx.navigation.eyd3OXAZgV r19 = (androidx.navigation.eyd3OXAZgV) r19
            r20 = r4
            java.lang.String r4 = r19.BsUTWEAMAI()
            r19 = r7
            java.lang.String r7 = r14.getTag()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r7)
            if (r4 == 0) goto L_0x0441
            goto L_0x0446
        L_0x0441:
            r4 = r20
            goto L_0x0420
        L_0x0444:
            r19 = 0
        L_0x0446:
            r4 = r19
            androidx.navigation.eyd3OXAZgV r4 = (androidx.navigation.eyd3OXAZgV) r4
            androidx.navigation.fragment.FragmentNavigator r7 = r8.Wja3o2vx62
            r7.getClass()
            boolean r7 = androidx.navigation.fragment.FragmentNavigator.OooO()
            if (r7 == 0) goto L_0x046f
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r19 = r8
            java.lang.String r8 = "OnBackStackChangedStarted for fragment "
            r7.<init>(r8)
            r7.append(r14)
            r7.append(r11)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            android.util.Log.v(r10, r7)
            goto L_0x0471
        L_0x046f:
            r19 = r8
        L_0x0471:
            if (r4 == 0) goto L_0x047b
            r15.OyIbF7L6XB(r4)
            goto L_0x047b
        L_0x0477:
            r16 = r7
            r19 = r8
        L_0x047b:
            r7 = r16
            r8 = r19
            r4 = -1
            goto L_0x03f4
        L_0x0482:
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r4 = r0.mBackStackChangeListeners
            java.util.Iterator r4 = r4.iterator()
        L_0x0488:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x05e2
            java.lang.Object r7 = r4.next()
            oOOO0O0O.o00OOOo.OooO00o r7 = (oOOO0O0O.o00OOOo.OooO00o) r7
            java.util.Iterator r8 = r5.iterator()
        L_0x0498:
            boolean r13 = r8.hasNext()
            if (r13 == 0) goto L_0x0488
            java.lang.Object r13 = r8.next()
            androidx.fragment.app.Fragment r13 = (androidx.fragment.app.Fragment) r13
            r7.getClass()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r12)
            oOOO0O0O.oOooo0o.OooOoOO r14 = r7.HISPj7KHQ7
            oOOO0O0O.oO0oOoo0.OooooOo r15 = r14.HISPj7KHQ7()
            java.lang.Object r15 = r15.getValue()
            java.util.Collection r15 = (java.util.Collection) r15
            oOOO0O0O.oO0oOoo0.OooooOo r16 = r14.Wja3o2vx62()
            java.lang.Object r16 = r16.getValue()
            r19 = r4
            r4 = r16
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = oOOO0O0O.oO0oO0.OooOO0.o0000OOo(r4, r15)
            int r15 = r4.size()
            java.util.ListIterator r4 = r4.listIterator(r15)
        L_0x04d0:
            boolean r15 = r4.hasPrevious()
            if (r15 == 0) goto L_0x04f6
            java.lang.Object r15 = r4.previous()
            r16 = r15
            androidx.navigation.eyd3OXAZgV r16 = (androidx.navigation.eyd3OXAZgV) r16
            r20 = r4
            java.lang.String r4 = r16.BsUTWEAMAI()
            r16 = r5
            java.lang.String r5 = r13.getTag()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x04f1
            goto L_0x04f9
        L_0x04f1:
            r5 = r16
            r4 = r20
            goto L_0x04d0
        L_0x04f6:
            r16 = r5
            r15 = 0
        L_0x04f9:
            androidx.navigation.eyd3OXAZgV r15 = (androidx.navigation.eyd3OXAZgV) r15
            androidx.navigation.fragment.FragmentNavigator r4 = r7.Wja3o2vx62
            if (r2 == 0) goto L_0x0511
            java.util.List r5 = r4.OooO0oo()
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L_0x0511
            boolean r5 = r13.isRemoving()
            if (r5 == 0) goto L_0x0511
            r5 = 1
            goto L_0x0512
        L_0x0511:
            r5 = 0
        L_0x0512:
            java.util.List r20 = r4.OooO0oo()
            java.lang.Iterable r20 = (java.lang.Iterable) r20
            java.util.Iterator r20 = r20.iterator()
        L_0x051c:
            boolean r21 = r20.hasNext()
            if (r21 == 0) goto L_0x0542
            java.lang.Object r21 = r20.next()
            r22 = r21
            kotlin.Pair r22 = (kotlin.Pair) r22
            r23 = r7
            java.lang.Object r7 = r22.getFirst()
            r22 = r8
            java.lang.String r8 = r13.getTag()
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x053d
            goto L_0x0548
        L_0x053d:
            r8 = r22
            r7 = r23
            goto L_0x051c
        L_0x0542:
            r23 = r7
            r22 = r8
            r21 = 0
        L_0x0548:
            r7 = r21
            kotlin.Pair r7 = (kotlin.Pair) r7
            if (r7 == 0) goto L_0x0555
            java.util.List r8 = r4.OooO0oo()
            r8.remove(r7)
        L_0x0555:
            java.lang.String r8 = "OnBackStackChangedCommitted for fragment "
            if (r5 != 0) goto L_0x0577
            boolean r20 = androidx.navigation.fragment.FragmentNavigator.OooO()
            if (r20 == 0) goto L_0x0577
            r20 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r8)
            r12.append(r13)
            r12.append(r11)
            r12.append(r15)
            java.lang.String r12 = r12.toString()
            android.util.Log.v(r10, r12)
            goto L_0x0579
        L_0x0577:
            r20 = r12
        L_0x0579:
            if (r7 == 0) goto L_0x058a
            java.lang.Object r7 = r7.getSecond()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r12 = 1
            if (r7 != r12) goto L_0x058a
            r7 = 1
            goto L_0x058b
        L_0x058a:
            r7 = 0
        L_0x058b:
            if (r2 != 0) goto L_0x05a4
            if (r7 != 0) goto L_0x05a4
            if (r15 == 0) goto L_0x0592
            goto L_0x05a4
        L_0x0592:
            java.lang.String r1 = "The fragment "
            java.lang.String r2 = " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."
            java.lang.String r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o0(r1, r13, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x05a4:
            if (r15 == 0) goto L_0x05d5
            r7 = r14
            androidx.navigation.DxDJysLV5r r7 = (androidx.navigation.DxDJysLV5r) r7
            r4.OooO0o(r13, r15, r7)
            if (r5 == 0) goto L_0x05d5
            boolean r4 = androidx.navigation.fragment.FragmentNavigator.OooO()
            if (r4 == 0) goto L_0x05d0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r8)
            r4.append(r13)
            java.lang.String r5 = " popping associated entry "
            r4.append(r5)
            r4.append(r15)
            java.lang.String r5 = " via system back"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.util.Log.v(r10, r4)
        L_0x05d0:
            r4 = 0
            r14.SJowARcXwM(r15, r4)
            goto L_0x05d6
        L_0x05d5:
            r4 = 0
        L_0x05d6:
            r5 = r16
            r4 = r19
            r12 = r20
            r8 = r22
            r7 = r23
            goto L_0x0498
        L_0x05e2:
            r4 = 0
            r5 = r25
        L_0x05e5:
            if (r5 >= r1) goto L_0x0630
            java.lang.Object r7 = r3.get(r5)
            androidx.fragment.app.HISPj7KHQ7 r7 = (androidx.fragment.app.HISPj7KHQ7) r7
            if (r2 == 0) goto L_0x060f
            java.util.ArrayList r8 = r7.HISPj7KHQ7
            int r8 = r8.size()
            r10 = 1
            int r8 = r8 - r10
        L_0x05f7:
            if (r8 < 0) goto L_0x062d
            java.util.ArrayList r10 = r7.HISPj7KHQ7
            java.lang.Object r10 = r10.get(r8)
            oOOO0O0O.o000ooo0.OooOo r10 = (oOOO0O0O.o000ooo0.OooOo) r10
            androidx.fragment.app.Fragment r10 = r10.Wja3o2vx62
            if (r10 == 0) goto L_0x060c
            androidx.fragment.app.OooOOO r10 = r0.OooO0O0(r10)
            r10.OooO0OO()
        L_0x060c:
            int r8 = r8 + -1
            goto L_0x05f7
        L_0x060f:
            java.util.ArrayList r7 = r7.HISPj7KHQ7
            java.util.Iterator r7 = r7.iterator()
        L_0x0615:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x062d
            java.lang.Object r8 = r7.next()
            oOOO0O0O.o000ooo0.OooOo r8 = (oOOO0O0O.o000ooo0.OooOo) r8
            androidx.fragment.app.Fragment r8 = r8.Wja3o2vx62
            if (r8 == 0) goto L_0x0615
            androidx.fragment.app.OooOOO r8 = r0.OooO0O0(r8)
            r8.OooO0OO()
            goto L_0x0615
        L_0x062d:
            int r5 = r5 + 1
            goto L_0x05e5
        L_0x0630:
            int r5 = r0.Wja3o2vx62
            r7 = 1
            r0.Oooooo0(r5, r7)
            java.util.HashSet r5 = new java.util.HashSet
            r5.<init>()
            r7 = r25
        L_0x063d:
            if (r7 >= r1) goto L_0x066a
            java.lang.Object r8 = r3.get(r7)
            androidx.fragment.app.HISPj7KHQ7 r8 = (androidx.fragment.app.HISPj7KHQ7) r8
            java.util.ArrayList r8 = r8.HISPj7KHQ7
            java.util.Iterator r8 = r8.iterator()
        L_0x064b:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x0667
            java.lang.Object r10 = r8.next()
            oOOO0O0O.o000ooo0.OooOo r10 = (oOOO0O0O.o000ooo0.OooOo) r10
            androidx.fragment.app.Fragment r10 = r10.Wja3o2vx62
            if (r10 == 0) goto L_0x064b
            android.view.ViewGroup r10 = r10.mContainer
            if (r10 == 0) goto L_0x064b
            androidx.fragment.app.OooOOo r10 = androidx.fragment.app.C0366OooOOo.OooO0o(r10, r0)
            r5.add(r10)
            goto L_0x064b
        L_0x0667:
            int r7 = r7 + 1
            goto L_0x063d
        L_0x066a:
            java.util.Iterator r5 = r5.iterator()
        L_0x066e:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0684
            java.lang.Object r7 = r5.next()
            androidx.fragment.app.OooOOo r7 = (androidx.fragment.app.C0366OooOOo) r7
            r7.OooO(r2)
            r7.OooO0oO()
            r7.OyIbF7L6XB()
            goto L_0x066e
        L_0x0684:
            r2 = r25
        L_0x0686:
            if (r2 >= r1) goto L_0x06a9
            java.lang.Object r5 = r3.get(r2)
            androidx.fragment.app.HISPj7KHQ7 r5 = (androidx.fragment.app.HISPj7KHQ7) r5
            java.lang.Object r7 = r6.get(r2)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x06a2
            int r7 = r5.OooOO0
            if (r7 < 0) goto L_0x06a2
            r7 = -1
            r5.OooOO0 = r7
            goto L_0x06a3
        L_0x06a2:
            r7 = -1
        L_0x06a3:
            r5.getClass()
            int r2 = r2 + 1
            goto L_0x0686
        L_0x06a9:
            if (r9 == 0) goto L_0x06c6
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r1 = r0.mBackStackChangeListeners
            if (r1 == 0) goto L_0x06c6
            r7 = r4
        L_0x06b0:
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r1 = r0.mBackStackChangeListeners
            int r1 = r1.size()
            if (r7 >= r1) goto L_0x06c6
            java.util.ArrayList<oOOO0O0O.o00OOOo.OooO00o> r1 = r0.mBackStackChangeListeners
            java.lang.Object r1 = r1.get(r7)
            oOOO0O0O.o00OOOo.OooO00o r1 = (oOOO0O0O.o00OOOo.OooO00o) r1
            r1.getClass()
            int r7 = r7 + 1
            goto L_0x06b0
        L_0x06c6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.OooOO0O.OooOoo(int, int, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final void OooOoo0(C1839OooOOo0 oooOOo0, boolean z) {
        if (!z || (this.mHost != null && !this.mDestroyed)) {
            OooOoO(z);
            if (oooOOo0.HISPj7KHQ7(this.mTmpRecords, this.mTmpIsPop)) {
                this.mExecutingActions = true;
                try {
                    o00ooo(this.mTmpRecords, this.mTmpIsPop);
                } finally {
                    OyIbF7L6XB();
                }
            }
            o000000o();
            if (this.mHavePendingDeferredStart) {
                this.mHavePendingDeferredStart = false;
                Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
                while (it2.hasNext()) {
                    Ooooooo((OooOOO) it2.next());
                }
            }
            this.mFragmentStore.Wja3o2vx62();
        }
    }

    public final Fragment OooOooO(String str) {
        return this.mFragmentStore.R7N8DF4OVS(str);
    }

    public final int OooOooo(int i, String str, boolean z) {
        ArrayList arrayList = this.HISPj7KHQ7;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str != null || i >= 0) {
            int size = this.HISPj7KHQ7.size() - 1;
            while (size >= 0) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.HISPj7KHQ7.get(size);
                if ((str != null && str.equals(hISPj7KHQ7.OyIbF7L6XB)) || (i >= 0 && i == hISPj7KHQ7.OooOO0)) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return size;
            }
            if (z) {
                while (size > 0) {
                    HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) this.HISPj7KHQ7.get(size - 1);
                    if ((str == null || !str.equals(hISPj7KHQ72.OyIbF7L6XB)) && (i < 0 || i != hISPj7KHQ72.OooOO0)) {
                        return size;
                    }
                    size--;
                }
                return size;
            } else if (size == this.HISPj7KHQ7.size() - 1) {
                return -1;
            } else {
                return size + 1;
            }
        } else if (z) {
            return 0;
        } else {
            return this.HISPj7KHQ7.size() - 1;
        }
    }

    public final oOOO0O0O.o000ooo0.OooOO0O Oooo() {
        return this.mLifecycleCallbacksDispatcher;
    }

    public final C1834OooO0oO Oooo0() {
        return this.mContainer;
    }

    public final Fragment Oooo000(int i) {
        return this.mFragmentStore.cWbN6pumKk(i);
    }

    public final Fragment Oooo00O(String str) {
        return this.mFragmentStore.SJowARcXwM(str);
    }

    public final Fragment Oooo00o(String str) {
        return this.mFragmentStore.OyIbF7L6XB(str);
    }

    public final Fragment Oooo0O0(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment R7N8DF4OVS = this.mFragmentStore.R7N8DF4OVS(string);
        if (R7N8DF4OVS != null) {
            return R7N8DF4OVS;
        }
        o000000(new IllegalStateException(OooOOO0.OooO0O0("Fragment no longer exists for key ", str, ": unique id ", string)));
        throw null;
    }

    public final ViewGroup Oooo0OO(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.mContainer.eyd3OXAZgV()) {
            View Wja3o2vx622 = this.mContainer.Wja3o2vx62(fragment.mContainerId);
            if (Wja3o2vx622 instanceof ViewGroup) {
                return (ViewGroup) Wja3o2vx622;
            }
        }
        return null;
    }

    public final List Oooo0o() {
        return this.mFragmentStore.OooO0o();
    }

    public final C0362OooO0oO Oooo0o0() {
        C0362OooO0oO oooO0oO = this.mFragmentFactory;
        if (oooO0oO != null) {
            return oooO0oO;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.Oooo0o0() : this.mHostFragmentFactory;
    }

    public final OooO Oooo0oO() {
        return this.mHost;
    }

    public final OooO Oooo0oo() {
        return this.mLayoutInflaterFactory;
    }

    public final ViewModelStore OoooO(Fragment fragment) {
        return this.mNonConfig.OooO0OO(fragment);
    }

    public final C1854Oooo0OO OoooO0() {
        C1854Oooo0OO oooo0OO = this.mSpecialEffectsControllerFactory;
        if (oooo0OO != null) {
            return oooo0OO;
        }
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.OoooO0() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public final Fragment OoooO00() {
        return this.mParent;
    }

    public final C1823Wja3o2vx62 OoooO0O() {
        return this.mStrictModePolicy;
    }

    public final void OoooOO0() {
        OooOoOO(true);
        if (this.mOnBackPressedCallback.cWbN6pumKk()) {
            o0OoOo0();
        } else {
            this.mOnBackPressedDispatcher.OyIbF7L6XB();
        }
    }

    public final void OoooOOO(Fragment fragment) {
        if (fragment.mAdded && OoooOoO(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
    }

    public final boolean OoooOOo() {
        return this.mDestroyed;
    }

    public final boolean OoooOoo() {
        Fragment fragment = this.mParent;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.mParent.getParentFragmentManager().OoooOoo();
    }

    public final boolean Ooooo0o() {
        return this.mStateSaved || this.mStopped;
    }

    public final void OooooO0(Fragment fragment, String[] strArr, int i) {
        if (this.mRequestPermissions != null) {
            this.DxDJysLV5r.addLast(new FragmentManager$LaunchedFragmentInfo(fragment.mWho, i));
            this.mRequestPermissions.Wja3o2vx62(strArr);
            return;
        }
        this.mHost.getClass();
    }

    public final void OooooOO(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (this.mStartActivityForResult != null) {
            this.DxDJysLV5r.addLast(new FragmentManager$LaunchedFragmentInfo(fragment.mWho, i));
            if (bundle != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
            }
            this.mStartActivityForResult.Wja3o2vx62(intent);
            return;
        }
        this.mHost.cWbN6pumKk(intent, i, bundle);
    }

    public final void OooooOo(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        Intent intent2;
        Fragment fragment2 = fragment;
        Bundle bundle2 = bundle;
        if (this.mStartIntentSenderForResult != null) {
            if (bundle2 != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra(EXTRA_CREATED_FILLIN_INTENT, true);
                } else {
                    intent2 = intent;
                }
                if (OoooOo0(2)) {
                    Log.v("FragmentManager", "ActivityOptions " + bundle2 + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                }
                intent2.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle2);
            } else {
                intent2 = intent;
            }
            IntentSender intentSender2 = intentSender;
            OooO0O0 oooO0O0 = new OooO0O0(intentSender);
            oooO0O0.Wja3o2vx62(intent2);
            oooO0O0.eyd3OXAZgV(i3, i2);
            IntentSenderRequest HISPj7KHQ72 = oooO0O0.HISPj7KHQ7();
            int i5 = i;
            this.DxDJysLV5r.addLast(new FragmentManager$LaunchedFragmentInfo(fragment2.mWho, i));
            if (OoooOo0(2)) {
                Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
            }
            this.mStartIntentSenderForResult.Wja3o2vx62(HISPj7KHQ72);
            return;
        }
        IntentSender intentSender3 = intentSender;
        int i6 = i;
        int i7 = i2;
        int i8 = i3;
        this.mHost.SJowARcXwM(intentSender, i, intent, i2, i3, i4, bundle);
    }

    public final void Oooooo() {
        if (this.mHost != null) {
            this.mStateSaved = false;
            this.mStopped = false;
            this.mNonConfig.OooO0o(false);
            for (Fragment fragment : this.mFragmentStore.OooO0o()) {
                if (fragment != null) {
                    fragment.noteStateNotSaved();
                }
            }
        }
    }

    public final void Oooooo0(int i, boolean z) {
        OooO oooO;
        if (this.mHost == null && i != -1) {
            throw new IllegalStateException("No activity");
        } else if (z || i != this.Wja3o2vx62) {
            this.Wja3o2vx62 = i;
            this.mFragmentStore.OooOO0O();
            Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
            while (it2.hasNext()) {
                Ooooooo((OooOOO) it2.next());
            }
            if (this.mNeedMenuInvalidate && (oooO = this.mHost) != null && this.Wja3o2vx62 == 7) {
                ((OooO0o) oooO).o0000OO.invalidateMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public final void OoooooO(FragmentContainerView fragmentContainerView) {
        View view;
        Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
        while (it2.hasNext()) {
            OooOOO oooOOO = (OooOOO) it2.next();
            Fragment OooO0O0 = oooOOO.OooO0O0();
            if (OooO0O0.mContainerId == fragmentContainerView.getId() && (view = OooO0O0.mView) != null && view.getParent() == null) {
                OooO0O0.mContainer = fragmentContainerView;
                oooOOO.Wja3o2vx62();
            }
        }
    }

    public final void Ooooooo(OooOOO oooOOO) {
        Fragment OooO0O0 = oooOOO.OooO0O0();
        if (!OooO0O0.mDeferStart) {
            return;
        }
        if (this.mExecutingActions) {
            this.mHavePendingDeferredStart = true;
            return;
        }
        OooO0O0.mDeferStart = false;
        oooOOO.OooO0OO();
    }

    public final void OyIbF7L6XB() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    public final int R7N8DF4OVS() {
        return this.mBackStackIndex.getAndIncrement();
    }

    public final void SJowARcXwM(Fragment fragment) {
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.mFragmentStore.HISPj7KHQ7(fragment);
                if (OoooOo0(2)) {
                    Log.v("FragmentManager", "add from attach: " + fragment);
                }
                if (OoooOoO(fragment)) {
                    this.mNeedMenuInvalidate = true;
                }
            }
        }
    }

    public final OooOOO Wja3o2vx62(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            C1824eyd3OXAZgV.DxDJysLV5r(fragment, str);
        }
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        OooOOO OooO0O0 = OooO0O0(fragment);
        fragment.mFragmentManager = this;
        this.mFragmentStore.OooO(OooO0O0);
        if (!fragment.mDetached) {
            this.mFragmentStore.HISPj7KHQ7(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (OoooOoO(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return OooO0O0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v28, resolved type: oOOO0O0O.Oooo000.OooOoO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v29, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v30, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v35, resolved type: androidx.fragment.app.Fragment} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.o000ooo0.OooO r5, oOOO0O0O.o000ooo0.C1834OooO0oO r6, androidx.fragment.app.Fragment r7) {
        /*
            r4 = this;
            oOOO0O0O.o000ooo0.OooO r0 = r4.mHost
            if (r0 != 0) goto L_0x0143
            r4.mHost = r5
            r4.mContainer = r6
            r4.mParent = r7
            if (r7 == 0) goto L_0x0015
            oOOO0O0O.o000ooo0.OooOOOo r6 = new oOOO0O0O.o000ooo0.OooOOOo
            r6.<init>(r7)
            r4.eyd3OXAZgV(r6)
            goto L_0x001f
        L_0x0015:
            boolean r6 = r5 instanceof oOOO0O0O.o000ooo0.C1842OooOo0O
            if (r6 == 0) goto L_0x001f
            r6 = r5
            oOOO0O0O.o000ooo0.OooOo0O r6 = (oOOO0O0O.o000ooo0.C1842OooOo0O) r6
            r4.eyd3OXAZgV(r6)
        L_0x001f:
            androidx.fragment.app.Fragment r6 = r4.mParent
            if (r6 == 0) goto L_0x0026
            r4.o000000o()
        L_0x0026:
            boolean r6 = r5 instanceof oOOO0O0O.Oooo000.C0599OooOoO
            if (r6 == 0) goto L_0x003b
            r6 = r5
            oOOO0O0O.Oooo000.OooOoO r6 = (oOOO0O0O.Oooo000.C0599OooOoO) r6
            androidx.activity.DxDJysLV5r r0 = r6.getOnBackPressedDispatcher()
            r4.mOnBackPressedDispatcher = r0
            if (r7 == 0) goto L_0x0036
            r6 = r7
        L_0x0036:
            oOOO0O0O.Oooo000.OooOo00 r1 = r4.mOnBackPressedCallback
            r0.R7N8DF4OVS(r6, r1)
        L_0x003b:
            if (r7 == 0) goto L_0x0048
            androidx.fragment.app.OooOO0O r5 = r7.mFragmentManager
            androidx.fragment.app.FragmentManagerViewModel r5 = r5.mNonConfig
            androidx.fragment.app.FragmentManagerViewModel r5 = r5.SJowARcXwM(r7)
            r4.mNonConfig = r5
            goto L_0x0061
        L_0x0048:
            boolean r6 = r5 instanceof androidx.lifecycle.ViewModelStoreOwner
            if (r6 == 0) goto L_0x0059
            androidx.lifecycle.ViewModelStoreOwner r5 = (androidx.lifecycle.ViewModelStoreOwner) r5
            androidx.lifecycle.ViewModelStore r5 = r5.getViewModelStore()
            androidx.fragment.app.FragmentManagerViewModel r5 = androidx.fragment.app.FragmentManagerViewModel.OyIbF7L6XB(r5)
            r4.mNonConfig = r5
            goto L_0x0061
        L_0x0059:
            androidx.fragment.app.FragmentManagerViewModel r5 = new androidx.fragment.app.FragmentManagerViewModel
            r6 = 0
            r5.<init>(r6)
            r4.mNonConfig = r5
        L_0x0061:
            androidx.fragment.app.FragmentManagerViewModel r5 = r4.mNonConfig
            boolean r6 = r4.Ooooo0o()
            r5.OooO0o(r6)
            androidx.fragment.app.OooOOOO r5 = r4.mFragmentStore
            androidx.fragment.app.FragmentManagerViewModel r6 = r4.mNonConfig
            r5.OooOOo(r6)
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o00Ooo00.SJowARcXwM
            if (r6 == 0) goto L_0x0093
            if (r7 != 0) goto L_0x0093
            oOOO0O0O.o00Ooo00.SJowARcXwM r5 = (oOOO0O0O.o00Ooo00.SJowARcXwM) r5
            oOOO0O0O.o00Ooo00.R7N8DF4OVS r5 = r5.getSavedStateRegistry()
            oOOO0O0O.Oooo000.BsUTWEAMAI r6 = new oOOO0O0O.Oooo000.BsUTWEAMAI
            r0 = 2
            r6.<init>(r4, r0)
            java.lang.String r0 = "android:support:fragments"
            r5.cWbN6pumKk(r0, r6)
            android.os.Bundle r5 = r5.Wja3o2vx62(r0)
            if (r5 == 0) goto L_0x0093
            r4.o00oO0O(r5)
        L_0x0093:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.Oooo0.OooO00o
            if (r6 == 0) goto L_0x00ff
            oOOO0O0O.Oooo0.OooO00o r5 = (oOOO0O0O.Oooo0.OooO00o) r5
            androidx.activity.result.HISPj7KHQ7 r5 = r5.getActivityResultRegistry()
            if (r7 == 0) goto L_0x00af
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = r7.mWho
            java.lang.String r1 = ":"
            java.lang.String r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r6, r0, r1)
            goto L_0x00b1
        L_0x00af:
            java.lang.String r6 = ""
        L_0x00b1:
            java.lang.String r0 = "FragmentManager:"
            java.lang.String r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0o(r0, r6)
            java.lang.String r0 = "StartActivityForResult"
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r6, r0)
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r1 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r2 = 2
            r1.<init>(r2)
            androidx.fragment.app.OooOO0 r2 = new androidx.fragment.app.OooOO0
            r3 = 1
            r2.<init>(r4, r3)
            oOOO0O0O.Oooo0.OyIbF7L6XB r0 = r5.OooO00o(r0, r1, r2)
            r4.mStartActivityForResult = r0
            java.lang.String r0 = "StartIntentSenderForResult"
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r6, r0)
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r1 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r2 = 4
            r1.<init>(r2)
            androidx.fragment.app.OooOO0 r2 = new androidx.fragment.app.OooOO0
            r3 = 2
            r2.<init>(r4, r3)
            oOOO0O0O.Oooo0.OyIbF7L6XB r0 = r5.OooO00o(r0, r1, r2)
            r4.mStartIntentSenderForResult = r0
            java.lang.String r0 = "RequestPermissions"
            java.lang.String r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r6, r0)
            oOOO0O0O.Oooo0O0.OyIbF7L6XB r0 = new oOOO0O0O.Oooo0O0.OyIbF7L6XB
            r1 = 1
            r0.<init>(r1)
            androidx.fragment.app.OooOO0 r1 = new androidx.fragment.app.OooOO0
            r2 = 0
            r1.<init>(r4, r2)
            oOOO0O0O.Oooo0.OyIbF7L6XB r5 = r5.OooO00o(r6, r0, r1)
            r4.mRequestPermissions = r5
        L_0x00ff:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o000OOo0.R7N8DF4OVS
            if (r6 == 0) goto L_0x010c
            oOOO0O0O.o000OOo0.R7N8DF4OVS r5 = (oOOO0O0O.o000OOo0.R7N8DF4OVS) r5
            oOOO0O0O.o000OooO.Wja3o2vx62 r6 = r4.mOnConfigurationChangedListener
            r5.addOnConfigurationChangedListener(r6)
        L_0x010c:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o000OOo0.cWbN6pumKk
            if (r6 == 0) goto L_0x0119
            oOOO0O0O.o000OOo0.cWbN6pumKk r5 = (oOOO0O0O.o000OOo0.cWbN6pumKk) r5
            oOOO0O0O.o000OooO.Wja3o2vx62 r6 = r4.mOnTrimMemoryListener
            r5.addOnTrimMemoryListener(r6)
        L_0x0119:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o000OOO.OooOo00
            if (r6 == 0) goto L_0x0126
            oOOO0O0O.o000OOO.OooOo00 r5 = (oOOO0O0O.o000OOO.OooOo00) r5
            oOOO0O0O.o000OooO.Wja3o2vx62 r6 = r4.mOnMultiWindowModeChangedListener
            r5.addOnMultiWindowModeChangedListener(r6)
        L_0x0126:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o000OOO.C1432OooOo0
            if (r6 == 0) goto L_0x0133
            oOOO0O0O.o000OOO.OooOo0 r5 = (oOOO0O0O.o000OOO.C1432OooOo0) r5
            oOOO0O0O.o000OooO.Wja3o2vx62 r6 = r4.mOnPictureInPictureModeChangedListener
            r5.addOnPictureInPictureModeChangedListener(r6)
        L_0x0133:
            oOOO0O0O.o000ooo0.OooO r5 = r4.mHost
            boolean r6 = r5 instanceof oOOO0O0O.o000Oooo.C1519OooOO0o
            if (r6 == 0) goto L_0x0142
            if (r7 != 0) goto L_0x0142
            oOOO0O0O.o000Oooo.OooOO0o r5 = (oOOO0O0O.o000Oooo.C1519OooOO0o) r5
            oOOO0O0O.o000Oooo.OooOOOo r6 = r4.mMenuProvider
            r5.addMenuProvider(r6)
        L_0x0142:
            return
        L_0x0143:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Already attached"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.OooOO0O.cWbN6pumKk(oOOO0O0O.o000ooo0.OooO, oOOO0O0O.o000ooo0.OooO0oO, androidx.fragment.app.Fragment):void");
    }

    public final void eyd3OXAZgV(C1842OooOo0O oooOo0O) {
        this.mOnAttachListeners.add(oooOo0O);
    }

    public final void o000000(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C1849OooOooO());
        OooO oooO = this.mHost;
        if (oooO != null) {
            try {
                ((OooO0o) oooO).o0000OO.dump("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
            }
        } else {
            try {
                OooOo("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
            }
        }
        throw runtimeException;
    }

    public final void o000000O(com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs) {
        this.mLifecycleCallbacksDispatcher.OooO0oO(r7n8df4ovs);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0016, code lost:
        r0 = r4.mOnBackPressedCallback;
        r1 = r4.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r1 == null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001d, code lost:
        r1 = r1.size();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0022, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0023, code lost:
        if (r1 <= 0) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        if (Ooooo00(r4.mParent) == false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002f, code lost:
        r0.OooO00o(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0032, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void o000000o() {
        /*
            r4 = this;
            java.util.ArrayList<oOOO0O0O.o000ooo0.OooOOo0> r0 = r4.mPendingActions
            monitor-enter(r0)
            java.util.ArrayList<oOOO0O0O.o000ooo0.OooOOo0> r1 = r4.mPendingActions     // Catch:{ all -> 0x0013 }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x0013 }
            r2 = 1
            if (r1 != 0) goto L_0x0015
            oOOO0O0O.Oooo000.OooOo00 r1 = r4.mOnBackPressedCallback     // Catch:{ all -> 0x0013 }
            r1.OooO00o(r2)     // Catch:{ all -> 0x0013 }
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            return
        L_0x0013:
            r1 = move-exception
            goto L_0x0033
        L_0x0015:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            oOOO0O0O.Oooo000.OooOo00 r0 = r4.mOnBackPressedCallback
            java.util.ArrayList r1 = r4.HISPj7KHQ7
            r3 = 0
            if (r1 == 0) goto L_0x0022
            int r1 = r1.size()
            goto L_0x0023
        L_0x0022:
            r1 = r3
        L_0x0023:
            if (r1 <= 0) goto L_0x002e
            androidx.fragment.app.Fragment r1 = r4.mParent
            boolean r1 = Ooooo00(r1)
            if (r1 == 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r2 = r3
        L_0x002f:
            r0.OooO00o(r2)
            return
        L_0x0033:
            monitor-exit(r0)     // Catch:{ all -> 0x0013 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.OooOO0O.o000000o():void");
    }

    public final void o000oOoO(Fragment fragment) {
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            o0O0O00(fragment);
        }
    }

    public final boolean o00O0O(ArrayList arrayList, ArrayList arrayList2, String str, int i, int i2) {
        int OooOooo = OooOooo(i, str, (i2 & 1) != 0);
        if (OooOooo < 0) {
            return false;
        }
        for (int size = this.HISPj7KHQ7.size() - 1; size >= OooOooo; size--) {
            arrayList.add((HISPj7KHQ7) this.HISPj7KHQ7.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void o00Oo0(Bundle bundle, String str, Fragment fragment) {
        if (fragment.mFragmentManager == this) {
            bundle.putString(str, fragment.mWho);
        } else {
            o000000(new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", fragment, " is not currently in the FragmentManager")));
            throw null;
        }
    }

    public final void o00Ooo(com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs) {
        this.mLifecycleCallbacksDispatcher.OooO0o(r7n8df4ovs);
    }

    public final void o00o0O(Fragment fragment) {
        if (OoooOo0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z = !fragment.isInBackStack();
        if (!fragment.mDetached || z) {
            this.mFragmentStore.OooOO0o(fragment);
            if (OoooOoO(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            fragment.mRemoving = true;
            o0O0O00(fragment);
        }
    }

    public final void o00oO0O(Bundle bundle) {
        OooOOO oooOOO;
        Bundle bundle2;
        Bundle bundle3;
        for (String next : bundle.keySet()) {
            if (next.startsWith(RESULT_KEY_PREFIX) && (bundle3 = bundle.getBundle(next)) != null) {
                bundle3.setClassLoader(this.mHost.BsUTWEAMAI().getClassLoader());
                this.mResults.put(next.substring(7), bundle3);
            }
        }
        HashMap hashMap = new HashMap();
        for (String next2 : bundle.keySet()) {
            if (next2.startsWith(FRAGMENT_KEY_PREFIX) && (bundle2 = bundle.getBundle(next2)) != null) {
                bundle2.setClassLoader(this.mHost.BsUTWEAMAI().getClassLoader());
                hashMap.put(next2.substring(9), bundle2);
            }
        }
        this.mFragmentStore.OooOOOO(hashMap);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle.getParcelable("state");
        if (fragmentManagerState != null) {
            this.mFragmentStore.OooOOO0();
            Iterator it2 = fragmentManagerState.o0000OO0.iterator();
            while (it2.hasNext()) {
                Bundle OooOOoo = this.mFragmentStore.OooOOoo((Bundle) null, (String) it2.next());
                if (OooOOoo != null) {
                    Fragment cWbN6pumKk = this.mNonConfig.cWbN6pumKk(((FragmentState) OooOOoo.getParcelable("state")).o0000OO);
                    if (cWbN6pumKk != null) {
                        if (OoooOo0(2)) {
                            Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + cWbN6pumKk);
                        }
                        oooOOO = new OooOOO(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, cWbN6pumKk, OooOOoo);
                    } else {
                        oooOOO = new OooOOO(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, this.mHost.BsUTWEAMAI().getClassLoader(), Oooo0o0(), OooOOoo);
                    }
                    Fragment OooO0O0 = oooOOO.OooO0O0();
                    OooO0O0.mSavedFragmentState = OooOOoo;
                    OooO0O0.mFragmentManager = this;
                    if (OoooOo0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: active (" + OooO0O0.mWho + "): " + OooO0O0);
                    }
                    oooOOO.OooO0Oo(this.mHost.BsUTWEAMAI().getClassLoader());
                    this.mFragmentStore.OooO(oooOOO);
                    oooOOO.OooO(this.Wja3o2vx62);
                }
            }
            Iterator it3 = this.mNonConfig.OooO00o().iterator();
            while (it3.hasNext()) {
                Fragment fragment = (Fragment) it3.next();
                if (!this.mFragmentStore.eyd3OXAZgV(fragment.mWho)) {
                    if (OoooOo0(2)) {
                        Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + fragmentManagerState.o0000OO0);
                    }
                    this.mNonConfig.OooO0o0(fragment);
                    fragment.mFragmentManager = this;
                    OooOOO oooOOO2 = new OooOOO(this.mLifecycleCallbacksDispatcher, this.mFragmentStore, fragment);
                    oooOOO2.OooO(1);
                    oooOOO2.OooO0OO();
                    fragment.mRemoving = true;
                    oooOOO2.OooO0OO();
                }
            }
            this.mFragmentStore.OooOOO(fragmentManagerState.o0000OO);
            if (fragmentManagerState.o0000OOO != null) {
                this.HISPj7KHQ7 = new ArrayList(fragmentManagerState.o0000OOO.length);
                int i = 0;
                while (true) {
                    BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.o0000OOO;
                    if (i >= backStackRecordStateArr.length) {
                        break;
                    }
                    BackStackRecordState backStackRecordState = backStackRecordStateArr[i];
                    backStackRecordState.getClass();
                    HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(this);
                    backStackRecordState.HISPj7KHQ7(hISPj7KHQ7);
                    hISPj7KHQ7.OooOO0 = backStackRecordState.o0000OoO;
                    int i2 = 0;
                    while (true) {
                        ArrayList arrayList = backStackRecordState.o0000OO;
                        if (i2 >= arrayList.size()) {
                            break;
                        }
                        String str = (String) arrayList.get(i2);
                        if (str != null) {
                            ((OooOo) hISPj7KHQ7.HISPj7KHQ7.get(i2)).Wja3o2vx62 = this.mFragmentStore.R7N8DF4OVS(str);
                        }
                        i2++;
                    }
                    hISPj7KHQ7.BsUTWEAMAI(1);
                    if (OoooOo0(2)) {
                        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "restoreAllState: back stack #", " (index ");
                        OooOO0.append(hISPj7KHQ7.OooOO0);
                        OooOO0.append("): ");
                        OooOO0.append(hISPj7KHQ7);
                        Log.v("FragmentManager", OooOO0.toString());
                        PrintWriter printWriter = new PrintWriter(new C1849OooOooO());
                        hISPj7KHQ7.SJowARcXwM("  ", printWriter, false);
                        printWriter.close();
                    }
                    this.HISPj7KHQ7.add(hISPj7KHQ7);
                    i++;
                }
            } else {
                this.HISPj7KHQ7 = null;
            }
            this.mBackStackIndex.set(fragmentManagerState.o0000OOo);
            String str2 = fragmentManagerState.o0000Oo0;
            if (str2 != null) {
                Fragment R7N8DF4OVS = this.mFragmentStore.R7N8DF4OVS(str2);
                this.eyd3OXAZgV = R7N8DF4OVS;
                OooOOo0(R7N8DF4OVS);
            }
            ArrayList arrayList2 = fragmentManagerState.o0000Oo;
            if (arrayList2 != null) {
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    this.mBackStackStates.put((String) arrayList2.get(i3), (BackStackState) fragmentManagerState.o0000OoO.get(i3));
                }
            }
            this.DxDJysLV5r = new ArrayDeque(fragmentManagerState.o0000o0);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0115, code lost:
        r1.add(r4);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean o00oO0o(java.util.ArrayList r11, java.util.ArrayList r12, java.lang.String r13) {
        /*
            r10 = this;
            java.util.Map<java.lang.String, androidx.fragment.app.BackStackState> r0 = r10.mBackStackStates
            java.lang.Object r13 = r0.remove(r13)
            androidx.fragment.app.BackStackState r13 = (androidx.fragment.app.BackStackState) r13
            r0 = 0
            if (r13 != 0) goto L_0x000c
            return r0
        L_0x000c:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r2 = r11.iterator()
        L_0x0015:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0041
            java.lang.Object r3 = r2.next()
            androidx.fragment.app.HISPj7KHQ7 r3 = (androidx.fragment.app.HISPj7KHQ7) r3
            boolean r4 = r3.OooOO0O
            if (r4 == 0) goto L_0x0015
            java.util.ArrayList r3 = r3.HISPj7KHQ7
            java.util.Iterator r3 = r3.iterator()
        L_0x002b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0015
            java.lang.Object r4 = r3.next()
            oOOO0O0O.o000ooo0.OooOo r4 = (oOOO0O0O.o000ooo0.OooOo) r4
            androidx.fragment.app.Fragment r4 = r4.Wja3o2vx62
            if (r4 == 0) goto L_0x002b
            java.lang.String r5 = r4.mWho
            r1.put(r5, r4)
            goto L_0x002b
        L_0x0041:
            java.util.HashMap r2 = new java.util.HashMap
            java.util.List r3 = r13.o0000OO0
            int r4 = r3.size()
            r2.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x0050:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x00b5
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r1.get(r4)
            androidx.fragment.app.Fragment r5 = (androidx.fragment.app.Fragment) r5
            if (r5 == 0) goto L_0x006a
            java.lang.String r4 = r5.mWho
            r2.put(r4, r5)
            goto L_0x0050
        L_0x006a:
            androidx.fragment.app.OooOOOO r5 = r10.mFragmentStore
            r6 = 0
            android.os.Bundle r4 = r5.OooOOoo(r6, r4)
            if (r4 == 0) goto L_0x0050
            oOOO0O0O.o000ooo0.OooO r5 = r10.mHost
            android.content.Context r5 = r5.BsUTWEAMAI()
            java.lang.ClassLoader r5 = r5.getClassLoader()
            java.lang.String r6 = "state"
            android.os.Parcelable r6 = r4.getParcelable(r6)
            androidx.fragment.app.FragmentState r6 = (androidx.fragment.app.FragmentState) r6
            androidx.fragment.app.OooO0oO r7 = r10.Oooo0o0()
            androidx.fragment.app.Fragment r6 = r6.HISPj7KHQ7(r7, r5)
            r6.mSavedFragmentState = r4
            java.lang.String r7 = "savedInstanceState"
            android.os.Bundle r8 = r4.getBundle(r7)
            if (r8 != 0) goto L_0x00a1
            android.os.Bundle r8 = r6.mSavedFragmentState
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            r8.putBundle(r7, r9)
        L_0x00a1:
            java.lang.String r7 = "arguments"
            android.os.Bundle r4 = r4.getBundle(r7)
            if (r4 == 0) goto L_0x00ac
            r4.setClassLoader(r5)
        L_0x00ac:
            r6.setArguments(r4)
            java.lang.String r4 = r6.mWho
            r2.put(r4, r6)
            goto L_0x0050
        L_0x00b5:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r13 = r13.o0000OO
            java.util.Iterator r13 = r13.iterator()
        L_0x00c0:
            boolean r3 = r13.hasNext()
            if (r3 == 0) goto L_0x0119
            java.lang.Object r3 = r13.next()
            androidx.fragment.app.BackStackRecordState r3 = (androidx.fragment.app.BackStackRecordState) r3
            r3.getClass()
            androidx.fragment.app.HISPj7KHQ7 r4 = new androidx.fragment.app.HISPj7KHQ7
            r4.<init>((androidx.fragment.app.OooOO0O) r10)
            r3.HISPj7KHQ7(r4)
            r5 = r0
        L_0x00d8:
            java.util.ArrayList r6 = r3.o0000OO
            int r7 = r6.size()
            if (r5 >= r7) goto L_0x0115
            java.lang.Object r6 = r6.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L_0x0112
            java.lang.Object r7 = r2.get(r6)
            androidx.fragment.app.Fragment r7 = (androidx.fragment.app.Fragment) r7
            if (r7 == 0) goto L_0x00fb
            java.util.ArrayList r6 = r4.HISPj7KHQ7
            java.lang.Object r6 = r6.get(r5)
            oOOO0O0O.o000ooo0.OooOo r6 = (oOOO0O0O.o000ooo0.OooOo) r6
            r6.Wja3o2vx62 = r7
            goto L_0x0112
        L_0x00fb:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Restoring FragmentTransaction "
            r12.<init>(r13)
            java.lang.String r13 = r3.o0000Oo
            java.lang.String r0 = " failed due to missing saved state for Fragment ("
            java.lang.String r1 = ")"
            java.lang.String r12 = oOOO0O0O.o000ooo0.OooOOO0.OooO0Oo(r12, r13, r0, r6, r1)
            r11.<init>(r12)
            throw r11
        L_0x0112:
            int r5 = r5 + 1
            goto L_0x00d8
        L_0x0115:
            r1.add(r4)
            goto L_0x00c0
        L_0x0119:
            java.util.Iterator r13 = r1.iterator()
        L_0x011d:
            boolean r1 = r13.hasNext()
            if (r1 == 0) goto L_0x012e
            java.lang.Object r0 = r13.next()
            androidx.fragment.app.HISPj7KHQ7 r0 = (androidx.fragment.app.HISPj7KHQ7) r0
            r0.HISPj7KHQ7(r11, r12)
            r0 = 1
            goto L_0x011d
        L_0x012e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.OooOO0O.o00oO0o(java.util.ArrayList, java.util.ArrayList, java.lang.String):boolean");
    }

    public final void o00ooo(ArrayList arrayList, ArrayList arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i < size) {
                    if (!((HISPj7KHQ7) arrayList.get(i)).OooO0oO) {
                        if (i2 != i) {
                            OooOoo(i2, i, arrayList, arrayList2);
                        }
                        i2 = i + 1;
                        if (((Boolean) arrayList2.get(i)).booleanValue()) {
                            while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((HISPj7KHQ7) arrayList.get(i2)).OooO0oO) {
                                i2++;
                            }
                        }
                        OooOoo(i, i2, arrayList, arrayList2);
                        i = i2 - 1;
                    }
                    i++;
                }
                if (i2 != size) {
                    OooOoo(i2, size, arrayList, arrayList2);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    public final void o0O0O00(Fragment fragment) {
        ViewGroup Oooo0OO = Oooo0OO(fragment);
        if (Oooo0OO != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (Oooo0OO.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    Oooo0OO.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) Oooo0OO.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final void o0OO00O(Fragment fragment, Lifecycle.State state) {
        if (!fragment.equals(this.mFragmentStore.R7N8DF4OVS(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.mMaxState = state;
    }

    public final void o0OOO0o() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.size() == 1) {
                    this.mHost.R7N8DF4OVS().removeCallbacks(this.mExecCommit);
                    this.mHost.R7N8DF4OVS().post(this.mExecCommit);
                    o000000o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void o0Oo0oo(Fragment fragment, boolean z) {
        ViewGroup Oooo0OO = Oooo0OO(fragment);
        if (Oooo0OO != null && (Oooo0OO instanceof FragmentContainerView)) {
            ((FragmentContainerView) Oooo0OO).setDrawDisappearingViewsLast(!z);
        }
    }

    public final boolean o0OoOo0() {
        return ooOO(-1, 0);
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [android.os.Parcelable, androidx.fragment.app.FragmentManagerState, java.lang.Object] */
    public final Bundle o0ooOO0() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        Iterator it2 = OooO00o().iterator();
        while (it2.hasNext()) {
            ((C0366OooOOo) it2.next()).OooO0OO();
        }
        Iterator it3 = OooO00o().iterator();
        while (it3.hasNext()) {
            ((C0366OooOOo) it3.next()).OooO0O0();
        }
        OooOoOO(true);
        this.mStateSaved = true;
        this.mNonConfig.OooO0o(true);
        ArrayList OooOOOo = this.mFragmentStore.OooOOOo();
        HashMap OooO0Oo = this.mFragmentStore.OooO0Oo();
        if (!OooO0Oo.isEmpty()) {
            ArrayList OooOOo0 = this.mFragmentStore.OooOOo0();
            ArrayList arrayList = this.HISPj7KHQ7;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i = 0; i < size; i++) {
                    backStackRecordStateArr[i] = new BackStackRecordState((HISPj7KHQ7) this.HISPj7KHQ7.get(i));
                    if (OoooOo0(2)) {
                        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "saveAllState: adding back stack #", ": ");
                        OooOO0.append(this.HISPj7KHQ7.get(i));
                        Log.v("FragmentManager", OooOO0.toString());
                    }
                }
            }
            ? obj = new Object();
            obj.o0000Oo0 = null;
            ArrayList arrayList2 = new ArrayList();
            obj.o0000Oo = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            obj.o0000OoO = arrayList3;
            obj.o0000OO0 = OooOOOo;
            obj.o0000OO = OooOOo0;
            obj.o0000OOO = backStackRecordStateArr;
            obj.o0000OOo = this.mBackStackIndex.get();
            Fragment fragment = this.eyd3OXAZgV;
            if (fragment != null) {
                obj.o0000Oo0 = fragment.mWho;
            }
            arrayList2.addAll(this.mBackStackStates.keySet());
            arrayList3.addAll(this.mBackStackStates.values());
            obj.o0000o0 = new ArrayList(this.DxDJysLV5r);
            bundle.putParcelable("state", obj);
            for (String next : this.mResults.keySet()) {
                bundle.putBundle(C0810OooO0o.OooO0o(RESULT_KEY_PREFIX, next), this.mResults.get(next));
            }
            for (String str : OooO0Oo.keySet()) {
                bundle.putBundle(C0810OooO0o.OooO0o(FRAGMENT_KEY_PREFIX, str), (Bundle) OooO0Oo.get(str));
            }
        } else if (OoooOo0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
        }
        return bundle;
    }

    public final boolean o0ooOOo(ArrayList arrayList, ArrayList arrayList2, String str) {
        int i;
        String str2;
        int i2;
        String str3 = str;
        int OooOooo = OooOooo(-1, str3, true);
        if (OooOooo < 0) {
            return false;
        }
        int i3 = OooOooo;
        while (i3 < this.HISPj7KHQ7.size()) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.HISPj7KHQ7.get(i3);
            if (hISPj7KHQ7.OooO0oO) {
                i3++;
            } else {
                o000000(new IllegalArgumentException("saveBackStack(\"" + str3 + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + hISPj7KHQ7 + " that did not use setReorderingAllowed(true)."));
                throw null;
            }
        }
        HashSet hashSet = new HashSet();
        int i4 = OooOooo;
        while (true) {
            int i5 = 8;
            int i6 = 2;
            if (i4 < this.HISPj7KHQ7.size()) {
                HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) this.HISPj7KHQ7.get(i4);
                HashSet hashSet2 = new HashSet();
                HashSet hashSet3 = new HashSet();
                Iterator it2 = hISPj7KHQ72.HISPj7KHQ7.iterator();
                while (it2.hasNext()) {
                    OooOo oooOo = (OooOo) it2.next();
                    Fragment fragment = oooOo.Wja3o2vx62;
                    if (fragment != null) {
                        if (!oooOo.eyd3OXAZgV || (i2 = oooOo.HISPj7KHQ7) == 1 || i2 == 2 || i2 == 8) {
                            hashSet.add(fragment);
                            hashSet2.add(fragment);
                        }
                        int i7 = oooOo.HISPj7KHQ7;
                        if (i7 == 1 || i7 == 2) {
                            hashSet3.add(fragment);
                        }
                    }
                }
                hashSet2.removeAll(hashSet3);
                if (!hashSet2.isEmpty()) {
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("saveBackStack(\"", str3, "\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                    if (hashSet2.size() == 1) {
                        str2 = MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + hashSet2.iterator().next();
                    } else {
                        str2 = "s " + hashSet2;
                    }
                    OooOOO0.append(str2);
                    OooOOO0.append(" in ");
                    OooOOO0.append(hISPj7KHQ72);
                    OooOOO0.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                    o000000(new IllegalArgumentException(OooOOO0.toString()));
                    throw null;
                }
                i4++;
            } else {
                ArrayDeque arrayDeque = new ArrayDeque(hashSet);
                while (!arrayDeque.isEmpty()) {
                    Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
                    if (fragment2.mRetainInstance) {
                        StringBuilder OooOOO02 = C2371HISPj7KHQ7.OooOOO0("saveBackStack(\"", str3, "\") must not contain retained fragments. Found ");
                        OooOOO02.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                        OooOOO02.append("fragment ");
                        OooOOO02.append(fragment2);
                        o000000(new IllegalArgumentException(OooOOO02.toString()));
                        throw null;
                    }
                    Iterator it3 = fragment2.mChildFragmentManager.mFragmentStore.OooO0OO().iterator();
                    while (it3.hasNext()) {
                        Fragment fragment3 = (Fragment) it3.next();
                        if (fragment3 != null) {
                            arrayDeque.addLast(fragment3);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((Fragment) it4.next()).mWho);
                }
                ArrayList arrayList4 = new ArrayList(this.HISPj7KHQ7.size() - OooOooo);
                for (int i8 = OooOooo; i8 < this.HISPj7KHQ7.size(); i8++) {
                    arrayList4.add((Object) null);
                }
                BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
                int size = this.HISPj7KHQ7.size() - 1;
                while (size >= OooOooo) {
                    HISPj7KHQ7 hISPj7KHQ73 = (HISPj7KHQ7) this.HISPj7KHQ7.remove(size);
                    HISPj7KHQ7 hISPj7KHQ74 = new HISPj7KHQ7(hISPj7KHQ73);
                    ArrayList arrayList5 = hISPj7KHQ74.HISPj7KHQ7;
                    int size2 = arrayList5.size() - 1;
                    while (size2 >= 0) {
                        OooOo oooOo2 = (OooOo) arrayList5.get(size2);
                        if (!oooOo2.eyd3OXAZgV) {
                            i = -1;
                        } else {
                            if (oooOo2.HISPj7KHQ7 == i5) {
                                oooOo2.eyd3OXAZgV = false;
                                arrayList5.remove(size2 - 1);
                                size2--;
                            } else {
                                int i9 = oooOo2.Wja3o2vx62.mContainerId;
                                oooOo2.HISPj7KHQ7 = i6;
                                oooOo2.eyd3OXAZgV = false;
                                for (int i10 = size2 - 1; i10 >= 0; i10--) {
                                    OooOo oooOo3 = (OooOo) arrayList5.get(i10);
                                    if (oooOo3.eyd3OXAZgV && oooOo3.Wja3o2vx62.mContainerId == i9) {
                                        arrayList5.remove(i10);
                                        size2--;
                                    }
                                }
                            }
                            i = -1;
                        }
                        size2 += i;
                        i5 = 8;
                        i6 = 2;
                    }
                    arrayList4.set(size - OooOooo, new BackStackRecordState(hISPj7KHQ74));
                    hISPj7KHQ73.OooOO0O = true;
                    arrayList.add(hISPj7KHQ73);
                    arrayList2.add(Boolean.TRUE);
                    size--;
                    i5 = 8;
                    i6 = 2;
                }
                this.mBackStackStates.put(str3, backStackState);
                return true;
            }
        }
    }

    public final Fragment.SavedState o0ooOoO(Fragment fragment) {
        OooOOO OooO0o0 = this.mFragmentStore.OooO0o0(fragment.mWho);
        if (OooO0o0 != null && OooO0o0.OooO0O0().equals(fragment)) {
            return OooO0o0.OooO0o();
        }
        o000000(new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", fragment, " is not currently in the FragmentManager")));
        throw null;
    }

    public final void oo000o(Fragment fragment) {
        this.mNonConfig.OooO0o0(fragment);
    }

    public final void oo0o0Oo(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.mFragmentStore.R7N8DF4OVS(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.eyd3OXAZgV;
        this.eyd3OXAZgV = fragment;
        OooOOo0(fragment2);
        OooOOo0(this.eyd3OXAZgV);
    }

    public final boolean ooOO(int i, int i2) {
        OooOoOO(false);
        OooOoO(true);
        Fragment fragment = this.eyd3OXAZgV;
        if (fragment != null && i < 0 && fragment.getChildFragmentManager().ooOO(-1, 0)) {
            return true;
        }
        boolean o00O0O = o00O0O(this.mTmpRecords, this.mTmpIsPop, (String) null, i, i2);
        if (o00O0O) {
            this.mExecutingActions = true;
            try {
                o00ooo(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                OyIbF7L6XB();
            }
        }
        o000000o();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
            while (it2.hasNext()) {
                Ooooooo((OooOOO) it2.next());
            }
        }
        this.mFragmentStore.Wja3o2vx62();
        return o00O0O;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            OooO oooO = this.mHost;
            if (oooO != null) {
                sb.append(oooO.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }
}
