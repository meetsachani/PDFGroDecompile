package oOOO0O0O.OooOoo;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;
import oOOO0O0O.OooOoO0.C0465OooO0o0;
import oOOO0O0O.OooOooO.C0497R7N8DF4OVS;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import oOOO0O0O.OooOooo.C0564eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooOoo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0479BsUTWEAMAI extends C0484eyd3OXAZgV implements C0497R7N8DF4OVS {
    private C0483Wja3o2vx62 mCallback;
    private Context mContext;
    private C0564eyd3OXAZgV mContextView;
    private WeakReference<View> mCustomView;
    private boolean mFinished;
    private boolean mFocusable;
    private C0500cWbN6pumKk mMenu;

    public C0479BsUTWEAMAI(Context context, C0564eyd3OXAZgV eyd3oxazgv, C0465OooO0o0 oooO0o0, boolean z) {
        this.mContext = context;
        this.mContextView = eyd3oxazgv;
        this.mCallback = oooO0o0;
        C0500cWbN6pumKk cwbn6pumkk = new C0500cWbN6pumKk(eyd3oxazgv.getContext());
        cwbn6pumkk.OooOo00();
        this.mMenu = cwbn6pumkk;
        cwbn6pumkk.OooOOoo(this);
        this.mFocusable = z;
    }

    public final MenuInflater BsUTWEAMAI() {
        return new OooO00o(this.mContextView.getContext());
    }

    public final C0500cWbN6pumKk DxDJysLV5r() {
        return this.mMenu;
    }

    public final boolean HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, MenuItem menuItem) {
        return this.mCallback.HISPj7KHQ7(this, menuItem);
    }

    public final void OooO(boolean z) {
        super.OooO(z);
        this.mContextView.setTitleOptional(z);
    }

    public final void OooO00o() {
        this.mCallback.eyd3OXAZgV(this, this.mMenu);
    }

    public final boolean OooO0O0() {
        return this.mContextView.R7N8DF4OVS();
    }

    public final void OooO0OO(View view) {
        this.mContextView.setCustomView(view);
        this.mCustomView = view != null ? new WeakReference<>(view) : null;
    }

    public final void OooO0Oo(int i) {
        OooO0o0(this.mContext.getString(i));
    }

    public final void OooO0o0(CharSequence charSequence) {
        this.mContextView.setSubtitle(charSequence);
    }

    public final void OooO0oO(int i) {
        OooO0oo(this.mContext.getString(i));
    }

    public final void OooO0oo(CharSequence charSequence) {
        this.mContextView.setTitle(charSequence);
    }

    public final CharSequence R7N8DF4OVS() {
        return this.mContextView.getSubtitle();
    }

    public final CharSequence SJowARcXwM() {
        return this.mContextView.getTitle();
    }

    public final void Wja3o2vx62() {
        if (!this.mFinished) {
            this.mFinished = true;
            this.mContextView.sendAccessibilityEvent(32);
            this.mCallback.DxDJysLV5r(this);
        }
    }

    public final View eyd3OXAZgV() {
        WeakReference<View> weakReference = this.mCustomView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
