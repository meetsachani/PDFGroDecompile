package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper;

import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class PagerDataSource {
    private int eventRes;
    @NotNull
    private Fragment mFragment;
    private int tabIconRes;
    private int tabTitleRes;

    public PagerDataSource(int i, int i2, @NotNull Fragment fragment, int i3) {
        C8255OooO0o0.OooOOO0(fragment, "mFragment");
        this.tabTitleRes = i;
        this.tabIconRes = i2;
        this.mFragment = fragment;
        this.eventRes = i3;
    }

    public static /* synthetic */ PagerDataSource copy$default(PagerDataSource pagerDataSource, int i, int i2, Fragment fragment, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = pagerDataSource.tabTitleRes;
        }
        if ((i4 & 2) != 0) {
            i2 = pagerDataSource.tabIconRes;
        }
        if ((i4 & 4) != 0) {
            fragment = pagerDataSource.mFragment;
        }
        if ((i4 & 8) != 0) {
            i3 = pagerDataSource.eventRes;
        }
        return pagerDataSource.copy(i, i2, fragment, i3);
    }

    public final int component1() {
        return this.tabTitleRes;
    }

    public final int component2() {
        return this.tabIconRes;
    }

    @NotNull
    public final Fragment component3() {
        return this.mFragment;
    }

    public final int component4() {
        return this.eventRes;
    }

    @NotNull
    public final PagerDataSource copy(int i, int i2, @NotNull Fragment fragment, int i3) {
        C8255OooO0o0.OooOOO0(fragment, "mFragment");
        return new PagerDataSource(i, i2, fragment, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PagerDataSource)) {
            return false;
        }
        PagerDataSource pagerDataSource = (PagerDataSource) obj;
        return this.tabTitleRes == pagerDataSource.tabTitleRes && this.tabIconRes == pagerDataSource.tabIconRes && C8255OooO0o0.OooO0o(this.mFragment, pagerDataSource.mFragment) && this.eventRes == pagerDataSource.eventRes;
    }

    public final int getEventRes() {
        return this.eventRes;
    }

    @NotNull
    public final Fragment getMFragment() {
        return this.mFragment;
    }

    public final int getTabIconRes() {
        return this.tabIconRes;
    }

    public final int getTabTitleRes() {
        return this.tabTitleRes;
    }

    public int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.tabIconRes, Integer.hashCode(this.tabTitleRes) * 31, 31);
        return Integer.hashCode(this.eventRes) + ((this.mFragment.hashCode() + Wja3o2vx62) * 31);
    }

    public final void setEventRes(int i) {
        this.eventRes = i;
    }

    public final void setMFragment(@NotNull Fragment fragment) {
        C8255OooO0o0.OooOOO0(fragment, "<set-?>");
        this.mFragment = fragment;
    }

    public final void setTabIconRes(int i) {
        this.tabIconRes = i;
    }

    public final void setTabTitleRes(int i) {
        this.tabTitleRes = i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("PagerDataSource(tabTitleRes=");
        sb.append(this.tabTitleRes);
        sb.append(", tabIconRes=");
        sb.append(this.tabIconRes);
        sb.append(", mFragment=");
        sb.append(this.mFragment);
        sb.append(", eventRes=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.eventRes, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PagerDataSource(int i, int i2, Fragment fragment, int i3, int i4, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(i, (i4 & 2) != 0 ? 0 : i2, fragment, (i4 & 8) != 0 ? 0 : i3);
    }
}
