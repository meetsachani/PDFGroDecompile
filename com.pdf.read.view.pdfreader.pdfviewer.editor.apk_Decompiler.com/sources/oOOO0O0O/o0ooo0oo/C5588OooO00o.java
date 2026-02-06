package oOOO0O0O.o0oOO0Oo;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.material.tabs.TabLayout;

/* renamed from: oOOO0O0O.o0oOO0Oo.OooO00o  reason: case insensitive filesystem */
public final class C5588OooO00o {
    public TabLayout HISPj7KHQ7;
    public C5591OooO0Oo Wja3o2vx62;
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence contentDesc;
    @Nullable
    private View customView;
    @Nullable
    private Drawable icon;
    /* access modifiers changed from: private */
    public int id = -1;
    /* access modifiers changed from: private */
    public int labelVisibilityMode = 1;
    private int position = -1;
    @Nullable
    private Object tag;
    /* access modifiers changed from: private */
    @Nullable
    public CharSequence text;

    public final View BsUTWEAMAI() {
        return this.customView;
    }

    public final boolean OooO00o() {
        TabLayout tabLayout = this.HISPj7KHQ7;
        if (tabLayout != null) {
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.position;
        }
        throw new IllegalArgumentException("Tab not attached to a TabLayout");
    }

    public final void OooO0O0() {
        this.HISPj7KHQ7 = null;
        this.Wja3o2vx62 = null;
        this.tag = null;
        this.icon = null;
        this.id = -1;
        this.text = null;
        this.contentDesc = null;
        this.position = -1;
        this.customView = null;
    }

    public final void OooO0OO(View view) {
        this.customView = view;
        OooO0o();
    }

    public final void OooO0Oo(int i) {
        this.position = i;
    }

    public final void OooO0o() {
        C5591OooO0Oo oooO0Oo = this.Wja3o2vx62;
        if (oooO0Oo != null) {
            oooO0Oo.R7N8DF4OVS();
        }
    }

    public final void OooO0o0(CharSequence charSequence) {
        if (TextUtils.isEmpty(this.contentDesc) && !TextUtils.isEmpty(charSequence)) {
            this.Wja3o2vx62.setContentDescription(charSequence);
        }
        this.text = charSequence;
        OooO0o();
    }

    public final CharSequence OyIbF7L6XB() {
        return this.text;
    }

    public final Drawable R7N8DF4OVS() {
        return this.icon;
    }

    public final int SJowARcXwM() {
        return this.labelVisibilityMode;
    }

    public final int cWbN6pumKk() {
        return this.position;
    }
}
