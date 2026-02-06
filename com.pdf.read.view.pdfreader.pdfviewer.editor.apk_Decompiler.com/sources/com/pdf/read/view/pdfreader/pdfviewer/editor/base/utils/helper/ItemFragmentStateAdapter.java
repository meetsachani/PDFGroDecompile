package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper;

import androidx.annotation.Keep;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class ItemFragmentStateAdapter {
    private int tabIcon;
    @NotNull
    private String tabIconURL;
    @NotNull
    private String tabId;
    @NotNull
    private String tabName;
    @NotNull
    private String tabTitle;
    private int tabTitleEvent;

    public ItemFragmentStateAdapter() {
        this((String) null, 0, (String) null, (String) null, (String) null, 0, 63, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ ItemFragmentStateAdapter copy$default(ItemFragmentStateAdapter itemFragmentStateAdapter, String str, int i, String str2, String str3, String str4, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = itemFragmentStateAdapter.tabName;
        }
        if ((i3 & 2) != 0) {
            i = itemFragmentStateAdapter.tabIcon;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            str2 = itemFragmentStateAdapter.tabIconURL;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            str3 = itemFragmentStateAdapter.tabId;
        }
        String str6 = str3;
        if ((i3 & 16) != 0) {
            str4 = itemFragmentStateAdapter.tabTitle;
        }
        String str7 = str4;
        if ((i3 & 32) != 0) {
            i2 = itemFragmentStateAdapter.tabTitleEvent;
        }
        return itemFragmentStateAdapter.copy(str, i4, str5, str6, str7, i2);
    }

    @NotNull
    public final String component1() {
        return this.tabName;
    }

    public final int component2() {
        return this.tabIcon;
    }

    @NotNull
    public final String component3() {
        return this.tabIconURL;
    }

    @NotNull
    public final String component4() {
        return this.tabId;
    }

    @NotNull
    public final String component5() {
        return this.tabTitle;
    }

    public final int component6() {
        return this.tabTitleEvent;
    }

    @NotNull
    public final ItemFragmentStateAdapter copy(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2) {
        C8255OooO0o0.OooOOO0(str, "tabName");
        C8255OooO0o0.OooOOO0(str2, "tabIconURL");
        C8255OooO0o0.OooOOO0(str3, "tabId");
        C8255OooO0o0.OooOOO0(str4, "tabTitle");
        return new ItemFragmentStateAdapter(str, i, str2, str3, str4, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ItemFragmentStateAdapter)) {
            return false;
        }
        ItemFragmentStateAdapter itemFragmentStateAdapter = (ItemFragmentStateAdapter) obj;
        return C8255OooO0o0.OooO0o(this.tabName, itemFragmentStateAdapter.tabName) && this.tabIcon == itemFragmentStateAdapter.tabIcon && C8255OooO0o0.OooO0o(this.tabIconURL, itemFragmentStateAdapter.tabIconURL) && C8255OooO0o0.OooO0o(this.tabId, itemFragmentStateAdapter.tabId) && C8255OooO0o0.OooO0o(this.tabTitle, itemFragmentStateAdapter.tabTitle) && this.tabTitleEvent == itemFragmentStateAdapter.tabTitleEvent;
    }

    public final int getTabIcon() {
        return this.tabIcon;
    }

    @NotNull
    public final String getTabIconURL() {
        return this.tabIconURL;
    }

    @NotNull
    public final String getTabId() {
        return this.tabId;
    }

    @NotNull
    public final String getTabName() {
        return this.tabName;
    }

    @NotNull
    public final String getTabTitle() {
        return this.tabTitle;
    }

    public final int getTabTitleEvent() {
        return this.tabTitleEvent;
    }

    public int hashCode() {
        return Integer.hashCode(this.tabTitleEvent) + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.Wja3o2vx62(this.tabIcon, this.tabName.hashCode() * 31, 31), 31, this.tabIconURL), 31, this.tabId), 31, this.tabTitle);
    }

    public final void setTabIcon(int i) {
        this.tabIcon = i;
    }

    public final void setTabIconURL(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.tabIconURL = str;
    }

    public final void setTabId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.tabId = str;
    }

    public final void setTabName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.tabName = str;
    }

    public final void setTabTitle(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.tabTitle = str;
    }

    public final void setTabTitleEvent(int i) {
        this.tabTitleEvent = i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ItemFragmentStateAdapter(tabName=");
        sb.append(this.tabName);
        sb.append(", tabIcon=");
        sb.append(this.tabIcon);
        sb.append(", tabIconURL=");
        sb.append(this.tabIconURL);
        sb.append(", tabId=");
        sb.append(this.tabId);
        sb.append(", tabTitle=");
        sb.append(this.tabTitle);
        sb.append(", tabTitleEvent=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.tabTitleEvent, ')');
    }

    public ItemFragmentStateAdapter(@NotNull String str, int i, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2) {
        C8255OooO0o0.OooOOO0(str, "tabName");
        C8255OooO0o0.OooOOO0(str2, "tabIconURL");
        C8255OooO0o0.OooOOO0(str3, "tabId");
        C8255OooO0o0.OooOOO0(str4, "tabTitle");
        this.tabName = str;
        this.tabIcon = i;
        this.tabIconURL = str2;
        this.tabId = str3;
        this.tabTitle = str4;
        this.tabTitleEvent = i2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ItemFragmentStateAdapter(java.lang.String r6, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, int r11, int r12, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            java.lang.String r0 = ""
            if (r13 == 0) goto L_0x0008
            r13 = r0
            goto L_0x0009
        L_0x0008:
            r13 = r6
        L_0x0009:
            r6 = r12 & 2
            r1 = 0
            if (r6 == 0) goto L_0x0010
            r2 = r1
            goto L_0x0011
        L_0x0010:
            r2 = r7
        L_0x0011:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0017
            r3 = r0
            goto L_0x0018
        L_0x0017:
            r3 = r8
        L_0x0018:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001e
            r4 = r0
            goto L_0x001f
        L_0x001e:
            r4 = r9
        L_0x001f:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r10
        L_0x0025:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002b
            r12 = r1
            goto L_0x002c
        L_0x002b:
            r12 = r11
        L_0x002c:
            r6 = r5
            r7 = r13
            r8 = r2
            r9 = r3
            r10 = r4
            r11 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helper.ItemFragmentStateAdapter.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
