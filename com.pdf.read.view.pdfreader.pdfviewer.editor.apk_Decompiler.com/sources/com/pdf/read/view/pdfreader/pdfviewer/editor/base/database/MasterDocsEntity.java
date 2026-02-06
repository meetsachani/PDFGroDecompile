package com.pdf.read.view.pdfreader.pdfviewer.editor.base.database;

import androidx.annotation.Keep;
import com.artifex.mupdf.fitz.Document;
import com.facebook.share.internal.ShareConstants;
import com.google.gson.annotations.SerializedName;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.ironsource.vc;
import java.io.Serializable;
import java.util.Comparator;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOOOOoo.C9448o00Ooo;
import oOOO0O0O.ooo0Oo0.C10000HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class MasterDocsEntity implements Serializable {
    @NotNull
    public static final C10000HISPj7KHQ7 Companion = new Object();
    /* access modifiers changed from: private */
    @NotNull
    @Keep
    public static final Comparator<MasterDocsEntity> sortDateComparator = new C9448o00Ooo(4);
    /* access modifiers changed from: private */
    @NotNull
    @Keep
    public static final Comparator<MasterDocsEntity> sortFileSizeAscendingComparator = new C9448o00Ooo(6);
    /* access modifiers changed from: private */
    @NotNull
    @Keep
    public static final Comparator<MasterDocsEntity> sortFileSizeDescendingComparator = new C9448o00Ooo(8);
    /* access modifiers changed from: private */
    @NotNull
    @Keep
    public static final Comparator<MasterDocsEntity> sortNameAZComparator = new C9448o00Ooo(5);
    /* access modifiers changed from: private */
    @NotNull
    @Keep
    public static final Comparator<MasterDocsEntity> sortNameZAComparator = new C9448o00Ooo(7);
    @Nullable
    private AdContent adContent;
    @NotNull
    private String extension;
    @NotNull
    private String filePath;
    @NotNull
    private String format;
    private long id;
    private boolean isChecked;
    private boolean isDemo;
    private boolean isDirectory;
    private boolean isFavorite;
    private boolean isHighlighted;
    private boolean isProtected;
    private long lastModified;
    private long lastOpened;
    private long length;
    @NotNull
    private String name;
    @NotNull
    private String password;

    @Keep
    public static final class AdContent {
        @SerializedName("adsData")
        @NotNull
        private AdDataModel adsData;
        @SerializedName("isAdGotFailed")
        private boolean isAdGotFailed;
        @SerializedName("isAdGotLoaded")
        private boolean isAdGotLoaded;
        @SerializedName("isAdRequested")
        private boolean isAdRequested;
        @SerializedName("isBannerAdGotFailed")
        private boolean isBannerAdGotFailed;
        @SerializedName("isBannerAdGotLoaded")
        private boolean isBannerAdGotLoaded;

        public AdContent() {
            this(false, false, false, false, false, (AdDataModel) null, 63, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ AdContent copy$default(AdContent adContent, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, AdDataModel adDataModel, int i, Object obj) {
            if ((i & 1) != 0) {
                z = adContent.isAdRequested;
            }
            if ((i & 2) != 0) {
                z2 = adContent.isAdGotLoaded;
            }
            boolean z6 = z2;
            if ((i & 4) != 0) {
                z3 = adContent.isAdGotFailed;
            }
            boolean z7 = z3;
            if ((i & 8) != 0) {
                z4 = adContent.isBannerAdGotLoaded;
            }
            boolean z8 = z4;
            if ((i & 16) != 0) {
                z5 = adContent.isBannerAdGotFailed;
            }
            boolean z9 = z5;
            if ((i & 32) != 0) {
                adDataModel = adContent.adsData;
            }
            return adContent.copy(z, z6, z7, z8, z9, adDataModel);
        }

        public final boolean component1() {
            return this.isAdRequested;
        }

        public final boolean component2() {
            return this.isAdGotLoaded;
        }

        public final boolean component3() {
            return this.isAdGotFailed;
        }

        public final boolean component4() {
            return this.isBannerAdGotLoaded;
        }

        public final boolean component5() {
            return this.isBannerAdGotFailed;
        }

        @NotNull
        public final AdDataModel component6() {
            return this.adsData;
        }

        @NotNull
        public final AdContent copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull AdDataModel adDataModel) {
            C8255OooO0o0.OooOOO0(adDataModel, "adsData");
            return new AdContent(z, z2, z3, z4, z5, adDataModel);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdContent)) {
                return false;
            }
            AdContent adContent = (AdContent) obj;
            return this.isAdRequested == adContent.isAdRequested && this.isAdGotLoaded == adContent.isAdGotLoaded && this.isAdGotFailed == adContent.isAdGotFailed && this.isBannerAdGotLoaded == adContent.isBannerAdGotLoaded && this.isBannerAdGotFailed == adContent.isBannerAdGotFailed && C8255OooO0o0.OooO0o(this.adsData, adContent.adsData);
        }

        @NotNull
        public final AdDataModel getAdsData() {
            return this.adsData;
        }

        public final boolean getNeedToLoadAd() {
            return !this.isAdRequested && !this.isAdGotLoaded;
        }

        public int hashCode() {
            return this.adsData.hashCode() + C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(Boolean.hashCode(this.isAdRequested) * 31, 31, this.isAdGotLoaded), 31, this.isAdGotFailed), 31, this.isBannerAdGotLoaded), 31, this.isBannerAdGotFailed);
        }

        public final boolean isAdGotFailed() {
            return this.isAdGotFailed;
        }

        public final boolean isAdGotLoaded() {
            return this.isAdGotLoaded;
        }

        public final boolean isAdRequested() {
            return this.isAdRequested;
        }

        public final boolean isBannerAdGotFailed() {
            return this.isBannerAdGotFailed;
        }

        public final boolean isBannerAdGotLoaded() {
            return this.isBannerAdGotLoaded;
        }

        public final void setAdGotFailed(boolean z) {
            this.isAdGotFailed = z;
        }

        public final void setAdGotLoaded(boolean z) {
            this.isAdGotLoaded = z;
        }

        public final void setAdRequested(boolean z) {
            this.isAdRequested = z;
        }

        public final void setAdsData(@NotNull AdDataModel adDataModel) {
            C8255OooO0o0.OooOOO0(adDataModel, "<set-?>");
            this.adsData = adDataModel;
        }

        public final void setBannerAdGotFailed(boolean z) {
            this.isBannerAdGotFailed = z;
        }

        public final void setBannerAdGotLoaded(boolean z) {
            this.isBannerAdGotLoaded = z;
        }

        @NotNull
        public String toString() {
            return "AdContent(isAdRequested=" + this.isAdRequested + ", isAdGotLoaded=" + this.isAdGotLoaded + ", isAdGotFailed=" + this.isAdGotFailed + ", isBannerAdGotLoaded=" + this.isBannerAdGotLoaded + ", isBannerAdGotFailed=" + this.isBannerAdGotFailed + ", adsData=" + this.adsData + ')';
        }

        public AdContent(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, @NotNull AdDataModel adDataModel) {
            C8255OooO0o0.OooOOO0(adDataModel, "adsData");
            this.isAdRequested = z;
            this.isAdGotLoaded = z2;
            this.isAdGotFailed = z3;
            this.isBannerAdGotLoaded = z4;
            this.isBannerAdGotFailed = z5;
            this.adsData = adDataModel;
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ AdContent(boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, com.grow.common.utilities.ads.model.AdDataModel r23, int r24, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r25) {
            /*
                r17 = this;
                r0 = r24 & 1
                r1 = 0
                if (r0 == 0) goto L_0x0007
                r0 = r1
                goto L_0x0009
            L_0x0007:
                r0 = r18
            L_0x0009:
                r2 = r24 & 2
                if (r2 == 0) goto L_0x000f
                r2 = r1
                goto L_0x0011
            L_0x000f:
                r2 = r19
            L_0x0011:
                r3 = r24 & 4
                if (r3 == 0) goto L_0x0017
                r3 = r1
                goto L_0x0019
            L_0x0017:
                r3 = r20
            L_0x0019:
                r4 = r24 & 8
                if (r4 == 0) goto L_0x001f
                r4 = r1
                goto L_0x0021
            L_0x001f:
                r4 = r21
            L_0x0021:
                r5 = r24 & 16
                if (r5 == 0) goto L_0x0026
                goto L_0x0028
            L_0x0026:
                r1 = r22
            L_0x0028:
                r5 = r24 & 32
                if (r5 == 0) goto L_0x003f
                com.grow.common.utilities.ads.model.AdDataModel r5 = new com.grow.common.utilities.ads.model.AdDataModel
                r15 = 255(0xff, float:3.57E-43)
                r16 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r6 = r5
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                goto L_0x0041
            L_0x003f:
                r5 = r23
            L_0x0041:
                r18 = r17
                r19 = r0
                r20 = r2
                r21 = r3
                r22 = r4
                r23 = r1
                r24 = r5
                r18.<init>(r19, r20, r21, r22, r23, r24)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity.AdContent.<init>(boolean, boolean, boolean, boolean, boolean, com.grow.common.utilities.ads.model.AdDataModel, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
        }
    }

    public MasterDocsEntity() {
        this(0, (String) null, (String) null, false, 0, 0, (String) null, (String) null, false, false, 0, false, false, false, (AdContent) null, 32767, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ MasterDocsEntity copy$default(MasterDocsEntity masterDocsEntity, long j, String str, String str2, boolean z, long j2, long j3, String str3, String str4, boolean z2, boolean z3, long j4, boolean z4, boolean z5, boolean z6, AdContent adContent2, int i, Object obj) {
        MasterDocsEntity masterDocsEntity2 = masterDocsEntity;
        int i2 = i;
        return masterDocsEntity.copy((i2 & 1) != 0 ? masterDocsEntity2.id : j, (i2 & 2) != 0 ? masterDocsEntity2.name : str, (i2 & 4) != 0 ? masterDocsEntity2.filePath : str2, (i2 & 8) != 0 ? masterDocsEntity2.isDirectory : z, (i2 & 16) != 0 ? masterDocsEntity2.lastModified : j2, (i2 & 32) != 0 ? masterDocsEntity2.length : j3, (i2 & 64) != 0 ? masterDocsEntity2.extension : str3, (i2 & 128) != 0 ? masterDocsEntity2.format : str4, (i2 & 256) != 0 ? masterDocsEntity2.isProtected : z2, (i2 & 512) != 0 ? masterDocsEntity2.isFavorite : z3, (i2 & 1024) != 0 ? masterDocsEntity2.lastOpened : j4, (i2 & 2048) != 0 ? masterDocsEntity2.isChecked : z4, (i2 & 4096) != 0 ? masterDocsEntity2.isDemo : z5, (i2 & 8192) != 0 ? masterDocsEntity2.isHighlighted : z6, (i2 & 16384) != 0 ? masterDocsEntity2.adContent : adContent2);
    }

    public final long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isFavorite;
    }

    public final long component11() {
        return this.lastOpened;
    }

    public final boolean component12() {
        return this.isChecked;
    }

    public final boolean component13() {
        return this.isDemo;
    }

    public final boolean component14() {
        return this.isHighlighted;
    }

    @Nullable
    public final AdContent component15() {
        return this.adContent;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.filePath;
    }

    public final boolean component4() {
        return this.isDirectory;
    }

    public final long component5() {
        return this.lastModified;
    }

    public final long component6() {
        return this.length;
    }

    @NotNull
    public final String component7() {
        return this.extension;
    }

    @NotNull
    public final String component8() {
        return this.format;
    }

    public final boolean component9() {
        return this.isProtected;
    }

    @NotNull
    public final MasterDocsEntity copy(long j, @NotNull String str, @NotNull String str2, boolean z, long j2, long j3, @NotNull String str3, @NotNull String str4, boolean z2, boolean z3, long j4, boolean z4, boolean z5, boolean z6, @Nullable AdContent adContent2) {
        long j5 = j;
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, vc.c.c);
        C8255OooO0o0.OooOOO0(str3, ShareConstants.MEDIA_EXTENSION);
        C8255OooO0o0.OooOOO0(str4, Document.META_FORMAT);
        return new MasterDocsEntity(j, str, str2, z, j2, j3, str3, str4, z2, z3, j4, z4, z5, z6, adContent2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MasterDocsEntity)) {
            return false;
        }
        MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
        return this.id == masterDocsEntity.id && C8255OooO0o0.OooO0o(this.name, masterDocsEntity.name) && C8255OooO0o0.OooO0o(this.filePath, masterDocsEntity.filePath) && this.isDirectory == masterDocsEntity.isDirectory && this.lastModified == masterDocsEntity.lastModified && this.length == masterDocsEntity.length && C8255OooO0o0.OooO0o(this.extension, masterDocsEntity.extension) && C8255OooO0o0.OooO0o(this.format, masterDocsEntity.format) && this.isProtected == masterDocsEntity.isProtected && this.isFavorite == masterDocsEntity.isFavorite && this.lastOpened == masterDocsEntity.lastOpened && this.isChecked == masterDocsEntity.isChecked && this.isDemo == masterDocsEntity.isDemo && this.isHighlighted == masterDocsEntity.isHighlighted && C8255OooO0o0.OooO0o(this.adContent, masterDocsEntity.adContent);
    }

    @Nullable
    public final AdContent getAdContent() {
        return this.adContent;
    }

    @NotNull
    public final String getExtension() {
        return this.extension;
    }

    @NotNull
    public final String getFilePath() {
        return this.filePath;
    }

    @NotNull
    public final String getFormat() {
        return this.format;
    }

    public final long getId() {
        return this.id;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    public final long getLastOpened() {
        return this.lastOpened;
    }

    public final long getLength() {
        return this.length;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.DxDJysLV5r(C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(Long.hashCode(this.id) * 31, 31, this.name), 31, this.filePath), 31, this.isDirectory), 31, this.lastModified), 31, this.length), 31, this.extension), 31, this.format), 31, this.isProtected), 31, this.isFavorite), 31, this.lastOpened), 31, this.isChecked), 31, this.isDemo), 31, this.isHighlighted);
        AdContent adContent2 = this.adContent;
        return R7N8DF4OVS + (adContent2 == null ? 0 : adContent2.hashCode());
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final boolean isDemo() {
        return this.isDemo;
    }

    public final boolean isDirectory() {
        return this.isDirectory;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final boolean isHighlighted() {
        return this.isHighlighted;
    }

    public final boolean isProtected() {
        return this.isProtected;
    }

    public final void setAdContent(@Nullable AdContent adContent2) {
        this.adContent = adContent2;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setDemo(boolean z) {
        this.isDemo = z;
    }

    public final void setDirectory(boolean z) {
        this.isDirectory = z;
    }

    public final void setExtension(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.extension = str;
    }

    public final void setFavorite(boolean z) {
        this.isFavorite = z;
    }

    public final void setFilePath(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.filePath = str;
    }

    public final void setFormat(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.format = str;
    }

    public final void setHighlighted(boolean z) {
        this.isHighlighted = z;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setLastModified(long j) {
        this.lastModified = j;
    }

    public final void setLastOpened(long j) {
        this.lastOpened = j;
    }

    public final void setLength(long j) {
        this.length = j;
    }

    public final void setName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.name = str;
    }

    public final void setPassword(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.password = str;
    }

    public final void setProtected(boolean z) {
        this.isProtected = z;
    }

    @NotNull
    public String toString() {
        return "MasterDocsEntity(id=" + this.id + ", name=" + this.name + ", filePath=" + this.filePath + ", isDirectory=" + this.isDirectory + ", lastModified=" + this.lastModified + ", length=" + this.length + ", extension=" + this.extension + ", format=" + this.format + ", isProtected=" + this.isProtected + ", isFavorite=" + this.isFavorite + ", lastOpened=" + this.lastOpened + ", isChecked=" + this.isChecked + ", isDemo=" + this.isDemo + ", isHighlighted=" + this.isHighlighted + ", adContent=" + this.adContent + ')';
    }

    public MasterDocsEntity(long j, @NotNull String str, @NotNull String str2, boolean z, long j2, long j3, @NotNull String str3, @NotNull String str4, boolean z2, boolean z3, long j4, boolean z4, boolean z5, boolean z6, @Nullable AdContent adContent2) {
        String str5 = str3;
        String str6 = str4;
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, vc.c.c);
        C8255OooO0o0.OooOOO0(str5, ShareConstants.MEDIA_EXTENSION);
        C8255OooO0o0.OooOOO0(str6, Document.META_FORMAT);
        this.id = j;
        this.name = str;
        this.filePath = str2;
        this.isDirectory = z;
        this.lastModified = j2;
        this.length = j3;
        this.extension = str5;
        this.format = str6;
        this.isProtected = z2;
        this.isFavorite = z3;
        this.lastOpened = j4;
        this.isChecked = z4;
        this.isDemo = z5;
        this.isHighlighted = z6;
        this.adContent = adContent2;
        this.password = "";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MasterDocsEntity(long r19, java.lang.String r21, java.lang.String r22, boolean r23, long r24, long r26, java.lang.String r28, java.lang.String r29, boolean r30, boolean r31, long r32, boolean r34, boolean r35, boolean r36, com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity.AdContent r37, int r38, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r39) {
        /*
            r18 = this;
            r0 = r38
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            r4 = 0
            goto L_0x000b
        L_0x0009:
            r4 = r19
        L_0x000b:
            r1 = r0 & 2
            java.lang.String r6 = ""
            if (r1 == 0) goto L_0x0013
            r1 = r6
            goto L_0x0015
        L_0x0013:
            r1 = r21
        L_0x0015:
            r7 = r0 & 4
            if (r7 == 0) goto L_0x001b
            r7 = r6
            goto L_0x001d
        L_0x001b:
            r7 = r22
        L_0x001d:
            r8 = r0 & 8
            if (r8 == 0) goto L_0x0023
            r8 = 0
            goto L_0x0025
        L_0x0023:
            r8 = r23
        L_0x0025:
            r10 = r0 & 16
            if (r10 == 0) goto L_0x002c
            r10 = 0
            goto L_0x002e
        L_0x002c:
            r10 = r24
        L_0x002e:
            r12 = r0 & 32
            if (r12 == 0) goto L_0x0035
            r12 = 0
            goto L_0x0037
        L_0x0035:
            r12 = r26
        L_0x0037:
            r14 = r0 & 64
            if (r14 == 0) goto L_0x003d
            r14 = r6
            goto L_0x003f
        L_0x003d:
            r14 = r28
        L_0x003f:
            r15 = r0 & 128(0x80, float:1.794E-43)
            if (r15 == 0) goto L_0x0044
            goto L_0x0046
        L_0x0044:
            r6 = r29
        L_0x0046:
            r15 = r0 & 256(0x100, float:3.59E-43)
            if (r15 == 0) goto L_0x004c
            r15 = 0
            goto L_0x004e
        L_0x004c:
            r15 = r30
        L_0x004e:
            r2 = r0 & 512(0x200, float:7.175E-43)
            if (r2 == 0) goto L_0x0054
            r2 = 0
            goto L_0x0056
        L_0x0054:
            r2 = r31
        L_0x0056:
            r3 = r0 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L_0x005d
            r16 = 0
            goto L_0x005f
        L_0x005d:
            r16 = r32
        L_0x005f:
            r3 = r0 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L_0x0065
            r3 = 0
            goto L_0x0067
        L_0x0065:
            r3 = r34
        L_0x0067:
            r9 = r0 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L_0x006d
            r9 = 0
            goto L_0x006f
        L_0x006d:
            r9 = r35
        L_0x006f:
            r39 = r9
            r9 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r9 == 0) goto L_0x0077
            r9 = 0
            goto L_0x0079
        L_0x0077:
            r9 = r36
        L_0x0079:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L_0x007f
            r0 = 0
            goto L_0x0081
        L_0x007f:
            r0 = r37
        L_0x0081:
            r19 = r18
            r20 = r4
            r22 = r1
            r23 = r7
            r24 = r8
            r25 = r10
            r27 = r12
            r29 = r14
            r30 = r6
            r31 = r15
            r32 = r2
            r33 = r16
            r35 = r3
            r36 = r39
            r37 = r9
            r38 = r0
            r19.<init>(r20, r22, r23, r24, r25, r27, r29, r30, r31, r32, r33, r35, r36, r37, r38)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity.<init>(long, java.lang.String, java.lang.String, boolean, long, long, java.lang.String, java.lang.String, boolean, boolean, long, boolean, boolean, boolean, com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity$AdContent, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
