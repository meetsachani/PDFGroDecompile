package com.pdf.read.view.pdfreader.pdfviewer.editor.model;

import androidx.annotation.Keep;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class SortOption {
    @NotNull
    private final String hint;
    private final int iconRes;
    @NotNull
    private final String label;
    private final int radioIconRes;

    public SortOption(@NotNull String str, @NotNull String str2, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "label");
        C8255OooO0o0.OooOOO0(str2, ViewHierarchyConstants.HINT_KEY);
        this.label = str;
        this.hint = str2;
        this.iconRes = i;
        this.radioIconRes = i2;
    }

    public static /* synthetic */ SortOption copy$default(SortOption sortOption, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = sortOption.label;
        }
        if ((i3 & 2) != 0) {
            str2 = sortOption.hint;
        }
        if ((i3 & 4) != 0) {
            i = sortOption.iconRes;
        }
        if ((i3 & 8) != 0) {
            i2 = sortOption.radioIconRes;
        }
        return sortOption.copy(str, str2, i, i2);
    }

    @NotNull
    public final String component1() {
        return this.label;
    }

    @NotNull
    public final String component2() {
        return this.hint;
    }

    public final int component3() {
        return this.iconRes;
    }

    public final int component4() {
        return this.radioIconRes;
    }

    @NotNull
    public final SortOption copy(@NotNull String str, @NotNull String str2, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "label");
        C8255OooO0o0.OooOOO0(str2, ViewHierarchyConstants.HINT_KEY);
        return new SortOption(str, str2, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SortOption)) {
            return false;
        }
        SortOption sortOption = (SortOption) obj;
        return C8255OooO0o0.OooO0o(this.label, sortOption.label) && C8255OooO0o0.OooO0o(this.hint, sortOption.hint) && this.iconRes == sortOption.iconRes && this.radioIconRes == sortOption.radioIconRes;
    }

    @NotNull
    public final String getHint() {
        return this.hint;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final int getRadioIconRes() {
        return this.radioIconRes;
    }

    public int hashCode() {
        return Integer.hashCode(this.radioIconRes) + C0810OooO0o.Wja3o2vx62(this.iconRes, OooOOO0.HISPj7KHQ7(this.label.hashCode() * 31, 31, this.hint), 31);
    }

    @NotNull
    public String toString() {
        String str = this.label;
        String str2 = this.hint;
        int i = this.iconRes;
        int i2 = this.radioIconRes;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("SortOption(label=", str, ", hint=", str2, ", iconRes=");
        OooO0oo.append(i);
        OooO0oo.append(", radioIconRes=");
        OooO0oo.append(i2);
        OooO0oo.append(")");
        return OooO0oo.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SortOption(String str, String str2, int i, int i2, int i3, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, i, (i3 & 8) != 0 ? R.drawable.radio_button_off : i2);
    }
}
