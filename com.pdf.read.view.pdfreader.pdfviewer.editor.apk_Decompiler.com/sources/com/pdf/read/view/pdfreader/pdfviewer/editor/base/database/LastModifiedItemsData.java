package com.pdf.read.view.pdfreader.pdfviewer.editor.base.database;

import androidx.annotation.Keep;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class LastModifiedItemsData {
    private long id;
    private boolean isFavorite;
    private long lastModified;
    @NotNull
    private String name;

    public LastModifiedItemsData() {
        this(0, (String) null, 0, false, 15, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ LastModifiedItemsData copy$default(LastModifiedItemsData lastModifiedItemsData, long j, String str, long j2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = lastModifiedItemsData.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = lastModifiedItemsData.name;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j2 = lastModifiedItemsData.lastModified;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            z = lastModifiedItemsData.isFavorite;
        }
        return lastModifiedItemsData.copy(j3, str2, j4, z);
    }

    public final long component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.lastModified;
    }

    public final boolean component4() {
        return this.isFavorite;
    }

    @NotNull
    public final LastModifiedItemsData copy(long j, @NotNull String str, long j2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new LastModifiedItemsData(j, str, j2, z);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LastModifiedItemsData)) {
            return false;
        }
        LastModifiedItemsData lastModifiedItemsData = (LastModifiedItemsData) obj;
        return this.id == lastModifiedItemsData.id && C8255OooO0o0.OooO0o(this.name, lastModifiedItemsData.name) && this.lastModified == lastModifiedItemsData.lastModified && this.isFavorite == lastModifiedItemsData.isFavorite;
    }

    public final long getId() {
        return this.id;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isFavorite) + C0810OooO0o.DxDJysLV5r(OooOOO0.HISPj7KHQ7(Long.hashCode(this.id) * 31, 31, this.name), 31, this.lastModified);
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setLastModified(long j) {
        this.lastModified = j;
    }

    public final void setName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.name = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("LastModifiedItemsData(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", lastModified=");
        sb.append(this.lastModified);
        sb.append(", isFavorite=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isFavorite, ')');
    }

    public LastModifiedItemsData(long j, @NotNull String str, long j2, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.id = j;
        this.name = str;
        this.lastModified = j2;
        this.isFavorite = z;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LastModifiedItemsData(long r5, java.lang.String r7, long r8, boolean r10, int r11, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r12) {
        /*
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0008
            r2 = r0
            goto L_0x0009
        L_0x0008:
            r2 = r5
        L_0x0009:
            r5 = r11 & 2
            if (r5 == 0) goto L_0x000f
            java.lang.String r7 = ""
        L_0x000f:
            r12 = r7
            r5 = r11 & 4
            if (r5 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r8
        L_0x0016:
            r5 = r11 & 8
            if (r5 == 0) goto L_0x001b
            r10 = 0
        L_0x001b:
            r11 = r10
            r5 = r4
            r6 = r2
            r8 = r12
            r9 = r0
            r5.<init>(r6, r8, r9, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.LastModifiedItemsData.<init>(long, java.lang.String, long, boolean, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
