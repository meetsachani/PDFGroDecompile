package oOOO0O0O.Oooo;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import oOOO0O0O.OoooO00.C0752OooOOoo;

/* renamed from: oOOO0O0O.Oooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0584cWbN6pumKk extends ActionMode {
    public final Context HISPj7KHQ7;
    public final C0585eyd3OXAZgV Wja3o2vx62;

    public C0584cWbN6pumKk(Context context, C0585eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = eyd3oxazgv;
    }

    public final void finish() {
        this.Wja3o2vx62.HISPj7KHQ7();
    }

    public final View getCustomView() {
        return this.Wja3o2vx62.Wja3o2vx62();
    }

    public final Menu getMenu() {
        return new C0752OooOOoo(this.HISPj7KHQ7, this.Wja3o2vx62.eyd3OXAZgV());
    }

    public final MenuInflater getMenuInflater() {
        return this.Wja3o2vx62.DxDJysLV5r();
    }

    public final CharSequence getSubtitle() {
        return this.Wja3o2vx62.BsUTWEAMAI();
    }

    public final Object getTag() {
        return this.Wja3o2vx62.cWbN6pumKk();
    }

    public final CharSequence getTitle() {
        return this.Wja3o2vx62.SJowARcXwM();
    }

    public final boolean getTitleOptionalHint() {
        return this.Wja3o2vx62.OyIbF7L6XB();
    }

    public final void invalidate() {
        this.Wja3o2vx62.OooO00o();
    }

    public final boolean isTitleOptional() {
        return this.Wja3o2vx62.OooO0O0();
    }

    public final void setCustomView(View view) {
        this.Wja3o2vx62.OooO0OO(view);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.Wja3o2vx62.OooO0o0(charSequence);
    }

    public final void setTag(Object obj) {
        this.Wja3o2vx62.OooO0o(obj);
    }

    public final void setTitle(CharSequence charSequence) {
        this.Wja3o2vx62.OooO0oo(charSequence);
    }

    public final void setTitleOptionalHint(boolean z) {
        this.Wja3o2vx62.OooO(z);
    }

    public final void setSubtitle(int i) {
        this.Wja3o2vx62.OooO0Oo(i);
    }

    public final void setTitle(int i) {
        this.Wja3o2vx62.OooO0oO(i);
    }
}
