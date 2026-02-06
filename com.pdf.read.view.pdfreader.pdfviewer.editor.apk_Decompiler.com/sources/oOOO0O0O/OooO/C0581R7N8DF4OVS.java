package oOOO0O0O.Oooo;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.Wja3o2vx62;
import java.lang.ref.WeakReference;
import oOOO0O0O.Oooo0o0.OooOOO0;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooO0O0;

/* renamed from: oOOO0O0O.Oooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0581R7N8DF4OVS extends C0585eyd3OXAZgV implements OooO0O0 {
    private C0583Wja3o2vx62 mCallback;
    private Context mContext;
    private ActionBarContextView mContextView;
    private WeakReference<View> mCustomView;
    private boolean mFinished;
    private boolean mFocusable;
    private C0744OooO0Oo mMenu;

    public C0581R7N8DF4OVS(Context context, ActionBarContextView actionBarContextView, OooOOO0 oooOOO0, boolean z) {
        this.mContext = context;
        this.mContextView = actionBarContextView;
        this.mCallback = oooOOO0;
        C0744OooO0Oo oooO0Oo = new C0744OooO0Oo(actionBarContextView.getContext());
        oooO0Oo.OooOoO0();
        this.mMenu = oooO0Oo;
        oooO0Oo.OooOo(this);
        this.mFocusable = z;
    }

    public final CharSequence BsUTWEAMAI() {
        return this.mContextView.getSubtitle();
    }

    public final MenuInflater DxDJysLV5r() {
        return new C0574OooO00o(this.mContextView.getContext());
    }

    public final void HISPj7KHQ7() {
        if (!this.mFinished) {
            this.mFinished = true;
            this.mCallback.Wja3o2vx62(this);
        }
    }

    public final void OooO(boolean z) {
        super.OooO(z);
        this.mContextView.setTitleOptional(z);
    }

    public final void OooO00o() {
        this.mCallback.DxDJysLV5r(this, this.mMenu);
    }

    public final boolean OooO0O0() {
        return this.mContextView.OyIbF7L6XB();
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

    public final boolean OooOO0o(C0744OooO0Oo oooO0Oo, MenuItem menuItem) {
        return this.mCallback.HISPj7KHQ7(this, menuItem);
    }

    public final void R7N8DF4OVS(C0744OooO0Oo oooO0Oo) {
        OooO00o();
        Wja3o2vx62 wja3o2vx62 = this.mContextView.o0000OOo;
        if (wja3o2vx62 != null) {
            wja3o2vx62.OooOOO();
        }
    }

    public final CharSequence SJowARcXwM() {
        return this.mContextView.getTitle();
    }

    public final View Wja3o2vx62() {
        WeakReference<View> weakReference = this.mCustomView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final C0744OooO0Oo eyd3OXAZgV() {
        return this.mMenu;
    }
}
