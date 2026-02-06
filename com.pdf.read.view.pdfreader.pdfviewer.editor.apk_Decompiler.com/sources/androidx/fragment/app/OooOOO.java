package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentStrictMode$Flag;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.internal.AnalyticsEvents;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Iterator;
import oOOO0O0O.OoooO00.DxDJysLV5r;
import oOOO0O0O.o000Oooo.C1542Oooo0oo;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000ooo.C1823Wja3o2vx62;
import oOOO0O0O.o000ooo.C1824eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1843OooOo0o;
import oOOO0O0O.o000ooo0.OooO;
import oOOO0O0O.o000ooo0.OooOO0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO {
    private static final String TAG = "FragmentManager";
    private final OooOO0O mDispatcher;
    private final Fragment mFragment;
    private int mFragmentManagerState = -1;
    private final OooOOOO mFragmentStore;
    private boolean mMovingToState = false;

    public OooOOO(OooOO0O oooOO0O, OooOOOO oooOOOO, Fragment fragment) {
        this.mDispatcher = oooOO0O;
        this.mFragmentStore = oooOOOO;
        this.mFragment = fragment;
    }

    public final void BsUTWEAMAI() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "moveto CREATED: " + this.mFragment);
        }
        Bundle bundle = this.mFragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        Fragment fragment = this.mFragment;
        if (!fragment.mIsCreated) {
            this.mDispatcher.SJowARcXwM(false);
            this.mFragment.performCreate(bundle2);
            this.mDispatcher.eyd3OXAZgV(false);
            return;
        }
        fragment.mState = 1;
        fragment.restoreChildFragmentState();
    }

    public final int DxDJysLV5r() {
        Fragment fragment = this.mFragment;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int i = this.mFragmentManagerState;
        int i2 = C1843OooOo0o.HISPj7KHQ7[fragment.mMaxState.ordinal()];
        if (i2 != 1) {
            i = i2 != 2 ? i2 != 3 ? i2 != 4 ? Math.min(i, -1) : Math.min(i, 0) : Math.min(i, 1) : Math.min(i, 5);
        }
        Fragment fragment2 = this.mFragment;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                i = Math.max(this.mFragmentManagerState, 2);
                View view = this.mFragment.mView;
                if (view != null && view.getParent() == null) {
                    i = Math.min(i, 2);
                }
            } else {
                i = this.mFragmentManagerState < 4 ? Math.min(i, fragment2.mState) : Math.min(i, 1);
            }
        }
        if (!this.mFragment.mAdded) {
            i = Math.min(i, 1);
        }
        Fragment fragment3 = this.mFragment;
        ViewGroup viewGroup = fragment3.mContainer;
        SpecialEffectsController$Operation$LifecycleImpact OooO0Oo = viewGroup != null ? C0366OooOOo.OooO0o(viewGroup, fragment3.getParentFragmentManager()).OooO0Oo(this) : null;
        if (OooO0Oo == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            i = Math.min(i, 6);
        } else if (OooO0Oo == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            i = Math.max(i, 3);
        } else {
            Fragment fragment4 = this.mFragment;
            if (fragment4.mRemoving) {
                i = fragment4.isInBackStack() ? Math.min(i, 1) : Math.min(i, -1);
            }
        }
        Fragment fragment5 = this.mFragment;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            i = Math.min(i, 4);
        }
        if (OooOO0O.OoooOo0(2)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "computeExpectedState() of ", " for ");
            OooOO0.append(this.mFragment);
            Log.v(TAG, OooOO0.toString());
        }
        return i;
    }

    public final void HISPj7KHQ7() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "moveto ACTIVITY_CREATED: " + this.mFragment);
        }
        Bundle bundle = this.mFragment.mSavedFragmentState;
        this.mFragment.performActivityCreated(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.mDispatcher.HISPj7KHQ7(false);
    }

    public final void OooO(int i) {
        this.mFragmentManagerState = i;
    }

    public final void OooO00o() {
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (OooOO0O.OoooOo0(3)) {
                Log.d(TAG, "moveto CREATE_VIEW: " + this.mFragment);
            }
            Bundle bundle = this.mFragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            Fragment fragment2 = this.mFragment;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(bundle2), (ViewGroup) null, bundle2);
            View view = this.mFragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.mFragment;
                fragment3.mView.setTag(R.id.fragment_container_view_tag, fragment3);
                Fragment fragment4 = this.mFragment;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.mFragment.performViewCreated();
                OooOO0O oooOO0O = this.mDispatcher;
                Fragment fragment5 = this.mFragment;
                oooOO0O.OooO0Oo(fragment5, fragment5.mView, false);
                this.mFragment.mState = 2;
            }
        }
    }

    public final Fragment OooO0O0() {
        return this.mFragment;
    }

    public final void OooO0OO() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (!this.mMovingToState) {
            try {
                this.mMovingToState = true;
                boolean z = false;
                while (true) {
                    int DxDJysLV5r = DxDJysLV5r();
                    Fragment fragment = this.mFragment;
                    int i = fragment.mState;
                    if (DxDJysLV5r != i) {
                        if (DxDJysLV5r <= i) {
                            switch (i - 1) {
                                case -1:
                                    OyIbF7L6XB();
                                    break;
                                case 0:
                                    if (fragment.mBeingSaved && this.mFragmentStore.OooO0oo(fragment.mWho) == null) {
                                        this.mFragmentStore.OooOOoo(OooO0oO(), this.mFragment.mWho);
                                    }
                                    cWbN6pumKk();
                                    break;
                                case 1:
                                    SJowARcXwM();
                                    this.mFragment.mState = 1;
                                    break;
                                case 2:
                                    fragment.mInLayout = false;
                                    fragment.mState = 2;
                                    break;
                                case 3:
                                    if (OooOO0O.OoooOo0(3)) {
                                        Log.d(TAG, "movefrom ACTIVITY_CREATED: " + this.mFragment);
                                    }
                                    Fragment fragment2 = this.mFragment;
                                    if (fragment2.mBeingSaved) {
                                        this.mFragmentStore.OooOOoo(OooO0oO(), fragment2.mWho);
                                    } else if (fragment2.mView != null && fragment2.mSavedViewState == null) {
                                        OooO0oo();
                                    }
                                    Fragment fragment3 = this.mFragment;
                                    if (!(fragment3.mView == null || (viewGroup2 = fragment3.mContainer) == null)) {
                                        C0366OooOOo.OooO0o(viewGroup2, fragment3.getParentFragmentManager()).R7N8DF4OVS(this);
                                    }
                                    this.mFragment.mState = 3;
                                    break;
                                case 4:
                                    if (OooOO0O.OoooOo0(3)) {
                                        Log.d(TAG, "movefrom STARTED: " + this.mFragment);
                                    }
                                    this.mFragment.performStop();
                                    this.mDispatcher.OooO0OO(false);
                                    break;
                                case 5:
                                    fragment.mState = 5;
                                    break;
                                case 6:
                                    if (OooOO0O.OoooOo0(3)) {
                                        Log.d(TAG, "movefrom RESUMED: " + this.mFragment);
                                    }
                                    this.mFragment.performPause();
                                    this.mDispatcher.R7N8DF4OVS(false);
                                    break;
                            }
                        } else {
                            switch (i + 1) {
                                case 0:
                                    eyd3OXAZgV();
                                    break;
                                case 1:
                                    BsUTWEAMAI();
                                    break;
                                case 2:
                                    OooO00o();
                                    R7N8DF4OVS();
                                    break;
                                case 3:
                                    HISPj7KHQ7();
                                    break;
                                case 4:
                                    if (!(fragment.mView == null || (viewGroup3 = fragment.mContainer) == null)) {
                                        C0366OooOOo.OooO0o(viewGroup3, fragment.getParentFragmentManager()).DxDJysLV5r(SpecialEffectsController$Operation$State.from(this.mFragment.mView.getVisibility()), this);
                                    }
                                    this.mFragment.mState = 4;
                                    break;
                                case 5:
                                    if (OooOO0O.OoooOo0(3)) {
                                        Log.d(TAG, "moveto STARTED: " + this.mFragment);
                                    }
                                    this.mFragment.performStart();
                                    this.mDispatcher.OooO0O0(false);
                                    break;
                                case 6:
                                    fragment.mState = 6;
                                    break;
                                case 7:
                                    OooO0o0();
                                    break;
                            }
                        }
                        z = true;
                    } else {
                        if (!z && i == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.mFragment.mBeingSaved) {
                            if (OooOO0O.OoooOo0(3)) {
                                Log.d(TAG, "Cleaning up state of never attached fragment: " + this.mFragment);
                            }
                            this.mFragmentStore.OooO0oO().DxDJysLV5r(this.mFragment, true);
                            this.mFragmentStore.OooOO0(this);
                            if (OooOO0O.OoooOo0(3)) {
                                Log.d(TAG, "initState called for fragment: " + this.mFragment);
                            }
                            this.mFragment.initState();
                        }
                        Fragment fragment4 = this.mFragment;
                        if (fragment4.mHiddenChanged) {
                            if (!(fragment4.mView == null || (viewGroup = fragment4.mContainer) == null)) {
                                C0366OooOOo OooO0o = C0366OooOOo.OooO0o(viewGroup, fragment4.getParentFragmentManager());
                                if (this.mFragment.mHidden) {
                                    OooO0o.BsUTWEAMAI(this);
                                } else {
                                    OooO0o.cWbN6pumKk(this);
                                }
                            }
                            Fragment fragment5 = this.mFragment;
                            OooOO0O oooOO0O = fragment5.mFragmentManager;
                            if (oooOO0O != null) {
                                oooOO0O.OoooOOO(fragment5);
                            }
                            Fragment fragment6 = this.mFragment;
                            fragment6.mHiddenChanged = false;
                            fragment6.onHiddenChanged(fragment6.mHidden);
                            this.mFragment.mChildFragmentManager.OooOOO();
                        }
                        this.mMovingToState = false;
                        return;
                    }
                }
            } catch (Throwable th) {
                this.mMovingToState = false;
                throw th;
            }
        } else if (OooOO0O.OoooOo0(2)) {
            Log.v(TAG, "Ignoring re-entrant call to moveToExpectedState() for " + this.mFragment);
        }
    }

    public final void OooO0Oo(ClassLoader classLoader) {
        Bundle bundle = this.mFragment.mSavedFragmentState;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (this.mFragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
                this.mFragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
            }
            Fragment fragment = this.mFragment;
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            Fragment fragment2 = this.mFragment;
            fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) this.mFragment.mSavedFragmentState.getParcelable("state");
            if (fragmentState != null) {
                Fragment fragment3 = this.mFragment;
                fragment3.mTargetWho = fragmentState.o0000oO0;
                fragment3.mTargetRequestCode = fragmentState.o0000oOO;
                Boolean bool = fragment3.mSavedUserVisibleHint;
                if (bool != null) {
                    fragment3.mUserVisibleHint = bool.booleanValue();
                    this.mFragment.mSavedUserVisibleHint = null;
                } else {
                    fragment3.mUserVisibleHint = fragmentState.o0000oOo;
                }
            }
            Fragment fragment4 = this.mFragment;
            if (!fragment4.mUserVisibleHint) {
                fragment4.mDeferStart = true;
            }
        }
    }

    public final Fragment.SavedState OooO0o() {
        if (this.mFragment.mState > -1) {
            return new Fragment.SavedState(OooO0oO());
        }
        return null;
    }

    public final void OooO0o0() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "moveto RESUMED: " + this.mFragment);
        }
        View focusedView = this.mFragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView != this.mFragment.mView) {
                ViewParent parent = focusedView.getParent();
                while (true) {
                    if (parent == null) {
                        break;
                    } else if (parent == this.mFragment.mView) {
                        break;
                    } else {
                        parent = parent.getParent();
                    }
                }
            }
            boolean requestFocus = focusedView.requestFocus();
            if (OooOO0O.OoooOo0(2)) {
                StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb.append(requestFocus ? AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED : d9.h.t);
                sb.append(" on Fragment ");
                sb.append(this.mFragment);
                sb.append(" resulting in focused view ");
                sb.append(this.mFragment.mView.findFocus());
                Log.v(TAG, sb.toString());
            }
        }
        this.mFragment.setFocusedView((View) null);
        this.mFragment.performResume();
        this.mDispatcher.OyIbF7L6XB(false);
        this.mFragmentStore.OooOOoo((Bundle) null, this.mFragment.mWho);
        Fragment fragment = this.mFragment;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final Bundle OooO0oO() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        Fragment fragment = this.mFragment;
        if (fragment.mState == -1 && (bundle = fragment.mSavedFragmentState) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new FragmentState(this.mFragment));
        if (this.mFragment.mState > -1) {
            Bundle bundle3 = new Bundle();
            this.mFragment.performSaveInstanceState(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.mDispatcher.OooO00o(false);
            Bundle bundle4 = new Bundle();
            this.mFragment.mSavedStateRegistryController.DxDJysLV5r(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle o0ooOO0 = this.mFragment.mChildFragmentManager.o0ooOO0();
            if (!o0ooOO0.isEmpty()) {
                bundle2.putBundle("childFragmentManager", o0ooOO0);
            }
            if (this.mFragment.mView != null) {
                OooO0oo();
            }
            SparseArray<Parcelable> sparseArray = this.mFragment.mSavedViewState;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.mFragment.mSavedViewRegistryState;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.mFragment.mArguments;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    public final void OooO0oo() {
        if (this.mFragment.mView != null) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v(TAG, "Saving view state for fragment " + this.mFragment + " with view " + this.mFragment.mView);
            }
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.mFragment.mView.saveHierarchyState(sparseArray);
            if (sparseArray.size() > 0) {
                this.mFragment.mSavedViewState = sparseArray;
            }
            Bundle bundle = new Bundle();
            this.mFragment.mViewLifecycleOwner.BsUTWEAMAI(bundle);
            if (!bundle.isEmpty()) {
                this.mFragment.mSavedViewRegistryState = bundle;
            }
        }
    }

    public final void OyIbF7L6XB() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "movefrom ATTACHED: " + this.mFragment);
        }
        this.mFragment.performDetach();
        this.mDispatcher.BsUTWEAMAI(false);
        Fragment fragment = this.mFragment;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((fragment.mRemoving && !fragment.isInBackStack()) || this.mFragmentStore.OooO0oO().OooO0oO(this.mFragment)) {
            if (OooOO0O.OoooOo0(3)) {
                Log.d(TAG, "initState called for fragment: " + this.mFragment);
            }
            this.mFragment.initState();
        }
    }

    public final void R7N8DF4OVS() {
        String str;
        if (!this.mFragment.mFromLayout) {
            if (OooOO0O.OoooOo0(3)) {
                Log.d(TAG, "moveto CREATE_VIEW: " + this.mFragment);
            }
            Bundle bundle = this.mFragment.mSavedFragmentState;
            ViewGroup viewGroup = null;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            LayoutInflater performGetLayoutInflater = this.mFragment.performGetLayoutInflater(bundle2);
            Fragment fragment = this.mFragment;
            ViewGroup viewGroup2 = fragment.mContainer;
            if (viewGroup2 != null) {
                viewGroup = viewGroup2;
            } else {
                int i = fragment.mContainerId;
                if (i != 0) {
                    if (i != -1) {
                        viewGroup = (ViewGroup) fragment.mFragmentManager.Oooo0().Wja3o2vx62(this.mFragment.mContainerId);
                        if (viewGroup == null) {
                            Fragment fragment2 = this.mFragment;
                            if (!fragment2.mRestored) {
                                try {
                                    str = fragment2.getResources().getResourceName(this.mFragment.mContainerId);
                                } catch (Resources.NotFoundException unused) {
                                    str = "unknown";
                                }
                                throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.mFragment.mContainerId) + " (" + str + ") for fragment " + this.mFragment);
                            }
                        } else if (!(viewGroup instanceof FragmentContainerView)) {
                            Fragment fragment3 = this.mFragment;
                            int i2 = C1824eyd3OXAZgV.HISPj7KHQ7;
                            C8255OooO0o0.OooOOO0(fragment3, "fragment");
                            WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment3, viewGroup);
                            C1824eyd3OXAZgV.eyd3OXAZgV(wrongFragmentContainerViolation);
                            C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(fragment3);
                            if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, fragment3.getClass(), WrongFragmentContainerViolation.class)) {
                                C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, wrongFragmentContainerViolation);
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("Cannot create fragment " + this.mFragment + " for a container view with no id");
                    }
                }
            }
            Fragment fragment4 = this.mFragment;
            fragment4.mContainer = viewGroup;
            fragment4.performCreateView(performGetLayoutInflater, viewGroup, bundle2);
            if (this.mFragment.mView != null) {
                if (OooOO0O.OoooOo0(3)) {
                    Log.d(TAG, "moveto VIEW_CREATED: " + this.mFragment);
                }
                this.mFragment.mView.setSaveFromParentEnabled(false);
                Fragment fragment5 = this.mFragment;
                fragment5.mView.setTag(R.id.fragment_container_view_tag, fragment5);
                if (viewGroup != null) {
                    Wja3o2vx62();
                }
                Fragment fragment6 = this.mFragment;
                if (fragment6.mHidden) {
                    fragment6.mView.setVisibility(8);
                }
                View view = this.mFragment.mView;
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                if (view.isAttachedToWindow()) {
                    C1542Oooo0oo.eyd3OXAZgV(this.mFragment.mView);
                } else {
                    View view2 = this.mFragment.mView;
                    view2.addOnAttachStateChangeListener(new DxDJysLV5r(view2, 4));
                }
                this.mFragment.performViewCreated();
                OooOO0O oooOO0O = this.mDispatcher;
                Fragment fragment7 = this.mFragment;
                oooOO0O.OooO0Oo(fragment7, fragment7.mView, false);
                int visibility = this.mFragment.mView.getVisibility();
                this.mFragment.setPostOnViewCreatedAlpha(this.mFragment.mView.getAlpha());
                Fragment fragment8 = this.mFragment;
                if (fragment8.mContainer != null && visibility == 0) {
                    View findFocus = fragment8.mView.findFocus();
                    if (findFocus != null) {
                        this.mFragment.setFocusedView(findFocus);
                        if (OooOO0O.OoooOo0(2)) {
                            Log.v(TAG, "requestFocus: Saved focused view " + findFocus + " for Fragment " + this.mFragment);
                        }
                    }
                    this.mFragment.mView.setAlpha(0.0f);
                }
            }
            this.mFragment.mState = 2;
        }
    }

    public final void SJowARcXwM() {
        View view;
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "movefrom CREATE_VIEW: " + this.mFragment);
        }
        Fragment fragment = this.mFragment;
        ViewGroup viewGroup = fragment.mContainer;
        if (!(viewGroup == null || (view = fragment.mView) == null)) {
            viewGroup.removeView(view);
        }
        this.mFragment.performDestroyView();
        this.mDispatcher.OooO0o0(false);
        Fragment fragment2 = this.mFragment;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.setValue(null);
        this.mFragment.mInLayout = false;
    }

    public final void Wja3o2vx62() {
        Fragment fragment;
        View view = this.mFragment.mContainer;
        while (true) {
            fragment = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            Fragment fragment2 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment2 != null) {
                fragment = fragment2;
                break;
            } else {
                ViewParent parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment parentFragment = this.mFragment.getParentFragment();
        if (fragment != null && !fragment.equals(parentFragment)) {
            Fragment fragment3 = this.mFragment;
            int i = fragment3.mContainerId;
            int i2 = C1824eyd3OXAZgV.HISPj7KHQ7;
            WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment3, fragment, i);
            C1824eyd3OXAZgV.eyd3OXAZgV(wrongNestedHierarchyViolation);
            C1823Wja3o2vx62 HISPj7KHQ7 = C1824eyd3OXAZgV.HISPj7KHQ7(fragment3);
            if (HISPj7KHQ7.HISPj7KHQ7().contains(FragmentStrictMode$Flag.DETECT_WRONG_NESTED_HIERARCHY) && C1824eyd3OXAZgV.BsUTWEAMAI(HISPj7KHQ7, fragment3.getClass(), WrongNestedHierarchyViolation.class)) {
                C1824eyd3OXAZgV.Wja3o2vx62(HISPj7KHQ7, wrongNestedHierarchyViolation);
            }
        }
        int OooO00o = this.mFragmentStore.OooO00o(this.mFragment);
        Fragment fragment4 = this.mFragment;
        fragment4.mContainer.addView(fragment4.mView, OooO00o);
    }

    public final void cWbN6pumKk() {
        Fragment R7N8DF4OVS;
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "movefrom CREATED: " + this.mFragment);
        }
        Fragment fragment = this.mFragment;
        boolean z = true;
        boolean z2 = fragment.mRemoving && !fragment.isInBackStack();
        if (z2) {
            Fragment fragment2 = this.mFragment;
            if (!fragment2.mBeingSaved) {
                this.mFragmentStore.OooOOoo((Bundle) null, fragment2.mWho);
            }
        }
        if (z2 || this.mFragmentStore.OooO0oO().OooO0oO(this.mFragment)) {
            OooO oooO = this.mFragment.mHost;
            if (oooO instanceof ViewModelStoreOwner) {
                z = this.mFragmentStore.OooO0oO().OooO0Oo();
            } else if (oooO.BsUTWEAMAI() instanceof Activity) {
                z = true ^ ((Activity) oooO.BsUTWEAMAI()).isChangingConfigurations();
            }
            if ((z2 && !this.mFragment.mBeingSaved) || z) {
                this.mFragmentStore.OooO0oO().DxDJysLV5r(this.mFragment, false);
            }
            this.mFragment.performDestroy();
            this.mDispatcher.DxDJysLV5r(false);
            Iterator it2 = this.mFragmentStore.OooO0O0().iterator();
            while (it2.hasNext()) {
                OooOOO oooOOO = (OooOOO) it2.next();
                if (oooOOO != null) {
                    Fragment fragment3 = oooOOO.mFragment;
                    if (this.mFragment.mWho.equals(fragment3.mTargetWho)) {
                        fragment3.mTarget = this.mFragment;
                        fragment3.mTargetWho = null;
                    }
                }
            }
            Fragment fragment4 = this.mFragment;
            String str = fragment4.mTargetWho;
            if (str != null) {
                fragment4.mTarget = this.mFragmentStore.R7N8DF4OVS(str);
            }
            this.mFragmentStore.OooOO0(this);
            return;
        }
        String str2 = this.mFragment.mTargetWho;
        if (!(str2 == null || (R7N8DF4OVS = this.mFragmentStore.R7N8DF4OVS(str2)) == null || !R7N8DF4OVS.mRetainInstance)) {
            this.mFragment.mTarget = R7N8DF4OVS;
        }
        this.mFragment.mState = 0;
    }

    public final void eyd3OXAZgV() {
        if (OooOO0O.OoooOo0(3)) {
            Log.d(TAG, "moveto ATTACHED: " + this.mFragment);
        }
        Fragment fragment = this.mFragment;
        Fragment fragment2 = fragment.mTarget;
        OooOOO oooOOO = null;
        if (fragment2 != null) {
            OooOOO OooO0o0 = this.mFragmentStore.OooO0o0(fragment2.mWho);
            if (OooO0o0 != null) {
                Fragment fragment3 = this.mFragment;
                fragment3.mTargetWho = fragment3.mTarget.mWho;
                fragment3.mTarget = null;
                oooOOO = OooO0o0;
            } else {
                throw new IllegalStateException("Fragment " + this.mFragment + " declared target fragment " + this.mFragment.mTarget + " that does not belong to this FragmentManager!");
            }
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (oooOOO = this.mFragmentStore.OooO0o0(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(this.mFragment);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(C2371HISPj7KHQ7.OooO0oO(sb, this.mFragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (oooOOO != null) {
            oooOOO.OooO0OO();
        }
        Fragment fragment4 = this.mFragment;
        fragment4.mHost = fragment4.mFragmentManager.Oooo0oO();
        Fragment fragment5 = this.mFragment;
        fragment5.mParentFragment = fragment5.mFragmentManager.OoooO00();
        this.mDispatcher.cWbN6pumKk(false);
        this.mFragment.performAttach();
        this.mDispatcher.Wja3o2vx62(false);
    }

    public OooOOO(OooOO0O oooOO0O, OooOOOO oooOOOO, ClassLoader classLoader, C0362OooO0oO oooO0oO, Bundle bundle) {
        this.mDispatcher = oooOO0O;
        this.mFragmentStore = oooOOOO;
        Fragment HISPj7KHQ7 = ((FragmentState) bundle.getParcelable("state")).HISPj7KHQ7(oooO0oO, classLoader);
        this.mFragment = HISPj7KHQ7;
        HISPj7KHQ7.mSavedFragmentState = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        HISPj7KHQ7.setArguments(bundle2);
        if (OooOO0O.OoooOo0(2)) {
            Log.v(TAG, "Instantiated fragment " + HISPj7KHQ7);
        }
    }

    public OooOOO(OooOO0O oooOO0O, OooOOOO oooOOOO, Fragment fragment, Bundle bundle) {
        this.mDispatcher = oooOO0O;
        this.mFragmentStore = oooOOOO;
        this.mFragment = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        fragment.mSavedFragmentState = bundle;
        fragment.mArguments = bundle.getBundle("arguments");
    }
}
