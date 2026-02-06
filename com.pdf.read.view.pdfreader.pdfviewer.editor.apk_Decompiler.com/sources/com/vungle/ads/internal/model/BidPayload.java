package com.vungle.ads.internal.model;

import android.util.Base64;
import java.util.List;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.C7454OooOoOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class BidPayload {
    @NotNull
    public static final C7454OooOoOO Companion = new C7454OooOoOO((C8263OyIbF7L6XB) null);
    @Nullable
    private final C7449OooOo0 ad;
    @Nullable
    private final String adunit;
    @Nullable
    private final List<String> impression;
    @NotNull
    private final C8639Wja3o2vx62 json;
    @Nullable
    private final Integer version;

    public BidPayload() {
        this((Integer) null, (String) null, (List) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ BidPayload copy$default(BidPayload bidPayload, Integer num, String str, List<String> list, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bidPayload.version;
        }
        if ((i & 2) != 0) {
            str = bidPayload.adunit;
        }
        if ((i & 4) != 0) {
            list = bidPayload.impression;
        }
        return bidPayload.copy(num, str, list);
    }

    private static /* synthetic */ void getJson$annotations() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003e, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0041, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String gzipDecode(byte[] r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r6)
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch:{ all -> 0x0034 }
            r2 = 1024(0x400, float:1.435E-42)
            r6.<init>(r1, r2)     // Catch:{ all -> 0x0034 }
            byte[] r2 = new byte[r2]     // Catch:{ all -> 0x001f }
        L_0x0013:
            int r3 = r6.read(r2)     // Catch:{ all -> 0x001f }
            r4 = -1
            if (r3 == r4) goto L_0x0021
            r4 = 0
            r0.write(r2, r4, r3)     // Catch:{ all -> 0x001f }
            goto L_0x0013
        L_0x001f:
            r0 = move-exception
            goto L_0x0036
        L_0x0021:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001f }
            r2 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r2)     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r2)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "result.toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r0)
            return r6
        L_0x0034:
            r6 = move-exception
            goto L_0x003c
        L_0x0036:
            throw r0     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0)     // Catch:{ all -> 0x0034 }
            throw r2     // Catch:{ all -> 0x0034 }
        L_0x003c:
            throw r6     // Catch:{ all -> 0x003d }
        L_0x003d:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.BidPayload.gzipDecode(byte[]):java.lang.String");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: oOOO0O0O.oO00oO0.OooOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void write$Self(@org.jetbrains.annotations.NotNull com.vungle.ads.internal.model.BidPayload r5, @org.jetbrains.annotations.NotNull oOOO0O0O.oO0oo.C8535Wja3o2vx62 r6, @org.jetbrains.annotations.NotNull kotlinx.serialization.descriptors.SerialDescriptor r7) {
        /*
            java.lang.String r0 = "self"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "output"
            java.lang.String r1 = "serialDesc"
            boolean r0 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOOOO(r6, r0, r7, r1, r7)
            if (r0 == 0) goto L_0x0010
            goto L_0x0014
        L_0x0010:
            java.lang.Integer r0 = r5.version
            if (r0 == 0) goto L_0x001c
        L_0x0014:
            oOOO0O0O.oO0ooO00.Oooo000 r0 = oOOO0O0O.oO0ooO00.Oooo000.HISPj7KHQ7
            java.lang.Integer r1 = r5.version
            r2 = 0
            r6.OyIbF7L6XB(r7, r2, r0, r1)
        L_0x001c:
            boolean r0 = r6.OooO0o(r7)
            if (r0 == 0) goto L_0x0023
            goto L_0x0027
        L_0x0023:
            java.lang.String r0 = r5.adunit
            if (r0 == 0) goto L_0x002f
        L_0x0027:
            oOOO0O0O.oO0ooO00.o00O0O r0 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            java.lang.String r1 = r5.adunit
            r2 = 1
            r6.OyIbF7L6XB(r7, r2, r0, r1)
        L_0x002f:
            boolean r0 = r6.OooO0o(r7)
            if (r0 == 0) goto L_0x0036
            goto L_0x003a
        L_0x0036:
            java.util.List<java.lang.String> r0 = r5.impression
            if (r0 == 0) goto L_0x0047
        L_0x003a:
            oOOO0O0O.oO0ooO00.DxDJysLV5r r0 = new oOOO0O0O.oO0ooO00.DxDJysLV5r
            oOOO0O0O.oO0ooO00.o00O0O r1 = oOOO0O0O.oO0ooO00.o00O0O.HISPj7KHQ7
            r0.<init>(r1)
            java.util.List<java.lang.String> r1 = r5.impression
            r2 = 2
            r6.OyIbF7L6XB(r7, r2, r0, r1)
        L_0x0047:
            boolean r0 = r6.OooO0o(r7)
            if (r0 == 0) goto L_0x004e
            goto L_0x0078
        L_0x004e:
            oOOO0O0O.oO00oO0.OooOo0 r0 = r5.ad
            java.lang.String r1 = r5.adunit
            r2 = 0
            if (r1 == 0) goto L_0x0072
            java.lang.String r1 = r5.getDecodedAdsResponse()
            if (r1 == 0) goto L_0x0072
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r2 = r5.json
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r3 = r2.DxDJysLV5r()
            java.lang.Class<oOOO0O0O.oO00oO0.OooOo0> r4 = oOOO0O0O.oO00oO0.C7449OooOo0.class
            oOOO0O0O.oO0oOO0O.OooOOO r4 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r4)
            kotlinx.serialization.KSerializer r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r3, r4)
            java.lang.Object r1 = r2.HISPj7KHQ7(r1, r3)
            r2 = r1
            oOOO0O0O.oO00oO0.OooOo0 r2 = (oOOO0O0O.oO00oO0.C7449OooOo0) r2
        L_0x0072:
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 != 0) goto L_0x0080
        L_0x0078:
            oOOO0O0O.oO00oO0.Wja3o2vx62 r0 = oOOO0O0O.oO00oO0.C7487Wja3o2vx62.INSTANCE
            oOOO0O0O.oO00oO0.OooOo0 r5 = r5.ad
            r1 = 3
            r6.OyIbF7L6XB(r7, r1, r0, r5)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.BidPayload.write$Self(com.vungle.ads.internal.model.BidPayload, oOOO0O0O.oO0oo.Wja3o2vx62, kotlinx.serialization.descriptors.SerialDescriptor):void");
    }

    @Nullable
    public final Integer component1() {
        return this.version;
    }

    @Nullable
    public final String component2() {
        return this.adunit;
    }

    @Nullable
    public final List<String> component3() {
        return this.impression;
    }

    @NotNull
    public final BidPayload copy(@Nullable Integer num, @Nullable String str, @Nullable List<String> list) {
        return new BidPayload(num, str, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BidPayload)) {
            return false;
        }
        BidPayload bidPayload = (BidPayload) obj;
        return C8255OooO0o0.OooO0o(this.version, bidPayload.version) && C8255OooO0o0.OooO0o(this.adunit, bidPayload.adunit) && C8255OooO0o0.OooO0o(this.impression, bidPayload.impression);
    }

    @Nullable
    public final C7449OooOo0 getAdPayload() {
        return this.ad;
    }

    @Nullable
    public final String getAdunit() {
        return this.adunit;
    }

    @Nullable
    public final String getCreativeId() {
        C7449OooOo0 oooOo0 = this.ad;
        if (oooOo0 != null) {
            return oooOo0.getCreativeId();
        }
        return null;
    }

    @Nullable
    public final String getDecodedAdsResponse() throws Throwable {
        byte[] decode = Base64.decode(this.adunit, 0);
        if (decode != null) {
            return gzipDecode(decode);
        }
        return null;
    }

    @Nullable
    public final String getEventId() {
        C7449OooOo0 oooOo0 = this.ad;
        if (oooOo0 != null) {
            return oooOo0.eventId();
        }
        return null;
    }

    @Nullable
    public final List<String> getImpression() {
        return this.impression;
    }

    @Nullable
    public final String getPlacementId() {
        C7449OooOo0 oooOo0 = this.ad;
        if (oooOo0 != null) {
            return oooOo0.placementId();
        }
        return null;
    }

    @Nullable
    public final Integer getVersion() {
        return this.version;
    }

    public int hashCode() {
        Integer num = this.version;
        int i = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.adunit;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.impression;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "BidPayload(version=" + this.version + ", adunit=" + this.adunit + ", impression=" + this.impression + ')';
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: oOOO0O0O.oO00oO0.OooOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    @oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BidPayload(int r2, java.lang.Integer r3, java.lang.String r4, java.util.List r5, oOOO0O0O.oO00oO0.C7449OooOo0 r6, oOOO0O0O.oO0ooO00.C8698Oooooo r7) {
        /*
            r1 = this;
            r1.<init>()
            r7 = r2 & 1
            r0 = 0
            if (r7 != 0) goto L_0x000b
            r1.version = r0
            goto L_0x000d
        L_0x000b:
            r1.version = r3
        L_0x000d:
            r3 = r2 & 2
            if (r3 != 0) goto L_0x0014
            r1.adunit = r0
            goto L_0x0016
        L_0x0014:
            r1.adunit = r4
        L_0x0016:
            r3 = r2 & 4
            if (r3 != 0) goto L_0x001d
            r1.impression = r0
            goto L_0x001f
        L_0x001d:
            r1.impression = r5
        L_0x001f:
            com.vungle.ads.internal.model.BidPayload$1 r3 = com.vungle.ads.internal.model.BidPayload.AnonymousClass1.INSTANCE
            oOOO0O0O.oO0ooO0.OooO0OO r3 = oOOO0O0O.oO0ooO0.C8626OooO0Oo.HISPj7KHQ7(r3)
            r1.json = r3
            r2 = r2 & 8
            if (r2 != 0) goto L_0x004d
            java.lang.String r2 = r1.adunit
            if (r2 == 0) goto L_0x004a
            java.lang.String r2 = r1.getDecodedAdsResponse()
            if (r2 == 0) goto L_0x004a
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r4 = r3.DxDJysLV5r()
            java.lang.Class<oOOO0O0O.oO00oO0.OooOo0> r5 = oOOO0O0O.oO00oO0.C7449OooOo0.class
            oOOO0O0O.oO0oOO0O.OooOOO r5 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r5)
            kotlinx.serialization.KSerializer r4 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r4, r5)
            java.lang.Object r2 = r3.HISPj7KHQ7(r2, r4)
            r0 = r2
            oOOO0O0O.oO00oO0.OooOo0 r0 = (oOOO0O0O.oO00oO0.C7449OooOo0) r0
        L_0x004a:
            r1.ad = r0
            goto L_0x004f
        L_0x004d:
            r1.ad = r6
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.BidPayload.<init>(int, java.lang.Integer, java.lang.String, java.util.List, oOOO0O0O.oO00oO0.OooOo0, oOOO0O0O.oO0ooO00.Oooooo):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: oOOO0O0O.oO00oO0.OooOo0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public BidPayload(@org.jetbrains.annotations.Nullable java.lang.Integer r2, @org.jetbrains.annotations.Nullable java.lang.String r3, @org.jetbrains.annotations.Nullable java.util.List<java.lang.String> r4) {
        /*
            r1 = this;
            r1.<init>()
            r1.version = r2
            r1.adunit = r3
            r1.impression = r4
            com.vungle.ads.internal.model.BidPayload$json$1 r2 = com.vungle.ads.internal.model.BidPayload$json$1.INSTANCE
            oOOO0O0O.oO0ooO0.OooO0OO r2 = oOOO0O0O.oO0ooO0.C8626OooO0Oo.HISPj7KHQ7(r2)
            r1.json = r2
            r4 = 0
            if (r3 == 0) goto L_0x002f
            java.lang.String r3 = r1.getDecodedAdsResponse()
            if (r3 == 0) goto L_0x002f
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r4 = r2.DxDJysLV5r()
            java.lang.Class<oOOO0O0O.oO00oO0.OooOo0> r0 = oOOO0O0O.oO00oO0.C7449OooOo0.class
            oOOO0O0O.oO0oOO0O.OooOOO r0 = oOOO0O0O.oO0oOO0O.C8256OooO0oO.OooO0Oo(r0)
            kotlinx.serialization.KSerializer r4 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r4, r0)
            java.lang.Object r2 = r2.HISPj7KHQ7(r3, r4)
            r4 = r2
            oOOO0O0O.oO00oO0.OooOo0 r4 = (oOOO0O0O.oO00oO0.C7449OooOo0) r4
        L_0x002f:
            r1.ad = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.model.BidPayload.<init>(java.lang.Integer, java.lang.String, java.util.List):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BidPayload(Integer num, String str, List list, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : list);
    }
}
