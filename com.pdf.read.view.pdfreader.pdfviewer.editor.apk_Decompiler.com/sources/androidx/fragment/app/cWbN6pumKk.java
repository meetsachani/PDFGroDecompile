package androidx.fragment.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.HISPj7KHQ7;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.Oooo000.C0590OooO0oo;
import oOOO0O0O.o000ooo0.C1825BsUTWEAMAI;
import oOOO0O0O.o000ooo0.C1834OooO0oO;
import oOOO0O0O.o000ooo0.C1838OooOOo;
import oOOO0O0O.o000ooo0.C1845OooOoO0;
import oOOO0O0O.o000ooo0.C1856R7N8DF4OVS;
import oOOO0O0O.o000ooo0.C1857SJowARcXwM;
import oOOO0O0O.o000ooo0.C1859cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class cWbN6pumKk extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    private static final String SAVED_BACK_STACK_ID = "android:backStackId";
    private static final String SAVED_CANCELABLE = "android:cancelable";
    private static final String SAVED_DIALOG_STATE_TAG = "android:savedDialogState";
    private static final String SAVED_INTERNAL_DIALOG_SHOWING = "android:dialogShowing";
    private static final String SAVED_SHOWS_DIALOG = "android:showsDialog";
    private static final String SAVED_STYLE = "android:style";
    private static final String SAVED_THEME = "android:theme";
    public static final int STYLE_NORMAL = 0;
    public static final int STYLE_NO_FRAME = 2;
    public static final int STYLE_NO_INPUT = 3;
    public static final int STYLE_NO_TITLE = 1;
    private int mBackStackId = -1;
    private boolean mCancelable = true;
    private boolean mCreatingDialog;
    /* access modifiers changed from: private */
    public Dialog mDialog;
    private boolean mDialogCreated = false;
    private Runnable mDismissRunnable = new C0404OooO0Oo((Object) this, 14);
    private boolean mDismissed;
    private Handler mHandler;
    private Observer<LifecycleOwner> mObserver = new C1859cWbN6pumKk(this);
    private DialogInterface.OnCancelListener mOnCancelListener = new C1825BsUTWEAMAI(this);
    /* access modifiers changed from: private */
    public DialogInterface.OnDismissListener mOnDismissListener = new C1856R7N8DF4OVS(this);
    private boolean mShownByMe;
    /* access modifiers changed from: private */
    public boolean mShowsDialog = true;
    private int mStyle = 0;
    private int mTheme = 0;
    private boolean mViewDestroyed;

    public C1834OooO0oO createFragmentContainer() {
        return new C1857SJowARcXwM(this, super.createFragmentContainer());
    }

    public void dismiss() {
        eyd3OXAZgV(false, false, false);
    }

    public void dismissAllowingStateLoss() {
        eyd3OXAZgV(true, false, false);
    }

    public void dismissNow() {
        eyd3OXAZgV(false, false, true);
    }

    public final void eyd3OXAZgV(boolean z, boolean z2, boolean z3) {
        if (!this.mDismissed) {
            this.mDismissed = true;
            this.mShownByMe = false;
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
                this.mDialog.dismiss();
                if (!z2) {
                    if (Looper.myLooper() == this.mHandler.getLooper()) {
                        onDismiss(this.mDialog);
                    } else {
                        this.mHandler.post(this.mDismissRunnable);
                    }
                }
            }
            this.mViewDestroyed = true;
            if (this.mBackStackId >= 0) {
                if (z3) {
                    OooOO0O parentFragmentManager = getParentFragmentManager();
                    int i = this.mBackStackId;
                    if (i >= 0) {
                        parentFragmentManager.ooOO(i, 1);
                    } else {
                        parentFragmentManager.getClass();
                        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Bad id: "));
                    }
                } else {
                    OooOO0O parentFragmentManager2 = getParentFragmentManager();
                    int i2 = this.mBackStackId;
                    parentFragmentManager2.getClass();
                    if (i2 >= 0) {
                        parentFragmentManager2.OooOoO0(new C1838OooOOo(parentFragmentManager2, (String) null, i2), z);
                    } else {
                        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Bad id: "));
                    }
                }
                this.mBackStackId = -1;
                return;
            }
            OooOO0O parentFragmentManager3 = getParentFragmentManager();
            parentFragmentManager3.getClass();
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(parentFragmentManager3);
            hISPj7KHQ7.OooO0oO = true;
            hISPj7KHQ7.OooO00o(this);
            if (z3) {
                hISPj7KHQ7.cWbN6pumKk();
            } else if (z) {
                hISPj7KHQ7.R7N8DF4OVS(true);
            } else {
                hISPj7KHQ7.R7N8DF4OVS(false);
            }
        }
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public boolean getShowsDialog() {
        return this.mShowsDialog;
    }

    public int getTheme() {
        return this.mTheme;
    }

    public boolean isCancelable() {
        return this.mCancelable;
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.mObserver);
        if (!this.mShownByMe) {
            this.mDismissed = false;
        }
    }

    public void onCancel(DialogInterface dialogInterface) {
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mHandler = new Handler();
        this.mShowsDialog = this.mContainerId == 0;
        if (bundle != null) {
            this.mStyle = bundle.getInt(SAVED_STYLE, 0);
            this.mTheme = bundle.getInt(SAVED_THEME, 0);
            this.mCancelable = bundle.getBoolean(SAVED_CANCELABLE, true);
            this.mShowsDialog = bundle.getBoolean(SAVED_SHOWS_DIALOG, this.mShowsDialog);
            this.mBackStackId = bundle.getInt(SAVED_BACK_STACK_ID, -1);
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        if (OooOO0O.OoooOo0(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new C0590OooO0oo(requireContext(), getTheme());
    }

    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
    }

    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.mObserver);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.mViewDestroyed) {
            if (OooOO0O.OoooOo0(3)) {
                Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
            }
            eyd3OXAZgV(true, true, false);
        }
    }

    public View onFindViewById(int i) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        boolean z = this.mShowsDialog;
        if (!z || this.mCreatingDialog) {
            if (OooOO0O.OoooOo0(2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (!this.mShowsDialog) {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                } else {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                }
            }
            return onGetLayoutInflater;
        }
        if (z && !this.mDialogCreated) {
            try {
                this.mCreatingDialog = true;
                Dialog onCreateDialog = onCreateDialog(bundle);
                this.mDialog = onCreateDialog;
                if (this.mShowsDialog) {
                    setupDialog(onCreateDialog, this.mStyle);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.mDialog.setOwnerActivity((Activity) context);
                    }
                    this.mDialog.setCancelable(this.mCancelable);
                    this.mDialog.setOnCancelListener(this.mOnCancelListener);
                    this.mDialog.setOnDismissListener(this.mOnDismissListener);
                    this.mDialogCreated = true;
                } else {
                    this.mDialog = null;
                }
            } finally {
                this.mCreatingDialog = false;
            }
        }
        if (OooOO0O.OoooOo0(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.mDialog;
        return dialog != null ? onGetLayoutInflater.cloneInContext(dialog.getContext()) : onGetLayoutInflater;
    }

    public boolean onHasView() {
        return this.mDialogCreated;
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean(SAVED_INTERNAL_DIALOG_SHOWING, false);
            bundle.putBundle(SAVED_DIALOG_STATE_TAG, onSaveInstanceState);
        }
        int i = this.mStyle;
        if (i != 0) {
            bundle.putInt(SAVED_STYLE, i);
        }
        int i2 = this.mTheme;
        if (i2 != 0) {
            bundle.putInt(SAVED_THEME, i2);
        }
        boolean z = this.mCancelable;
        if (!z) {
            bundle.putBoolean(SAVED_CANCELABLE, z);
        }
        boolean z2 = this.mShowsDialog;
        if (!z2) {
            bundle.putBoolean(SAVED_SHOWS_DIALOG, z2);
        }
        int i3 = this.mBackStackId;
        if (i3 != -1) {
            bundle.putInt(SAVED_BACK_STACK_ID, i3);
        }
    }

    public void onStart() {
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            dialog.show();
            View decorView = this.mDialog.getWindow().getDecorView();
            ViewTreeLifecycleOwner.set(decorView, this);
            ViewTreeViewModelStoreOwner.set(decorView, this);
            HISPj7KHQ7.Wja3o2vx62(decorView, this);
        }
    }

    public void onStop() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.mDialog != null && bundle != null && (bundle2 = bundle.getBundle(SAVED_DIALOG_STATE_TAG)) != null) {
            this.mDialog.onRestoreInstanceState(bundle2);
        }
    }

    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView == null && this.mDialog != null && bundle != null && (bundle2 = bundle.getBundle(SAVED_DIALOG_STATE_TAG)) != null) {
            this.mDialog.onRestoreInstanceState(bundle2);
        }
    }

    public final C0590OooO0oo requireComponentDialog() {
        Dialog requireDialog = requireDialog();
        if (requireDialog instanceof C0590OooO0oo) {
            return (C0590OooO0oo) requireDialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " did not return a ComponentDialog instance from requireDialog(). The actual Dialog is " + requireDialog);
    }

    public final Dialog requireDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public void setCancelable(boolean z) {
        this.mCancelable = z;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public void setShowsDialog(boolean z) {
        this.mShowsDialog = z;
    }

    public void setStyle(int i, int i2) {
        if (OooOO0O.OoooOo0(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.mStyle = i;
        if (i == 2 || i == 3) {
            this.mTheme = 16973913;
        }
        if (i2 != 0) {
            this.mTheme = i2;
        }
    }

    public void setupDialog(Dialog dialog, int i) {
        if (!(i == 1 || i == 2)) {
            if (i == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(OooOO0O oooOO0O, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        oooOO0O.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
        hISPj7KHQ7.OooO0oO = true;
        hISPj7KHQ7.eyd3OXAZgV(0, this, str, 1);
        hISPj7KHQ7.R7N8DF4OVS(false);
    }

    public void showNow(OooOO0O oooOO0O, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        oooOO0O.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
        hISPj7KHQ7.OooO0oO = true;
        hISPj7KHQ7.eyd3OXAZgV(0, this, str, 1);
        hISPj7KHQ7.cWbN6pumKk();
    }

    public int show(C1845OooOoO0 oooOoO0, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        oooOoO0.eyd3OXAZgV(0, this, str, 1);
        this.mViewDestroyed = false;
        int R7N8DF4OVS = ((HISPj7KHQ7) oooOoO0).R7N8DF4OVS(false);
        this.mBackStackId = R7N8DF4OVS;
        return R7N8DF4OVS;
    }
}
