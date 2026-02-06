package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: oOOO0O0O.o0OOo0O.Oooo0o0  reason: case insensitive filesystem */
public final class C4173Oooo0o0 {
    @Nullable
    private C4171Oooo0OO adsConfiguration;
    private C4172Oooo0o clippingConfiguration;
    @Nullable
    private String customCacheKey;
    private C4167Oooo drmConfiguration;
    private C4177OoooO0 liveConfiguration;
    @Nullable
    private String mediaId;
    @Nullable
    private C4186Ooooo00 mediaMetadata;
    @Nullable
    private String mimeType;
    private C4181OoooOOO requestMetadata;
    private List<StreamKey> streamKeys;
    private ImmutableList<C4182OoooOOo> subtitleConfigurations;
    @Nullable
    private Object tag;
    @Nullable
    private Uri uri;

    public C4173Oooo0o0() {
        this.clippingConfiguration = new C4172Oooo0o();
        this.drmConfiguration = new C4167Oooo();
        this.streamKeys = Collections.emptyList();
        this.subtitleConfigurations = ImmutableList.of();
        this.liveConfiguration = new C4177OoooO0();
        this.requestMetadata = C4181OoooOOO.o0000OOo;
    }

    public final void BsUTWEAMAI(ImmutableList immutableList) {
        this.subtitleConfigurations = ImmutableList.copyOf(immutableList);
    }

    public final void DxDJysLV5r(String str) {
        str.getClass();
        this.mediaId = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: oOOO0O0O.o0OOo0O.OoooOO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: oOOO0O0O.o0OOo0O.OoooOO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: oOOO0O0O.o0OOo0O.OoooO} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: oOOO0O0O.o0OOo0O.OoooOO0} */
    /* JADX WARNING: type inference failed for: r13v0, types: [oOOO0O0O.o0OOo0O.Oooo0oO, oOOO0O0O.o0OOo0O.Oooo0oo] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.C4184OoooOoO HISPj7KHQ7() {
        /*
            r18 = this;
            r0 = r18
            oOOO0O0O.o0OOo0O.Oooo r1 = r0.drmConfiguration
            android.net.Uri r1 = r1.licenseUri
            if (r1 == 0) goto L_0x0015
            oOOO0O0O.o0OOo0O.Oooo r1 = r0.drmConfiguration
            java.util.UUID r1 = r1.scheme
            if (r1 == 0) goto L_0x0013
            goto L_0x0015
        L_0x0013:
            r1 = 0
            goto L_0x0016
        L_0x0015:
            r1 = 1
        L_0x0016:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r1)
            android.net.Uri r3 = r0.uri
            r1 = 0
            if (r3 == 0) goto L_0x0045
            oOOO0O0O.o0OOo0O.OoooOO0 r10 = new oOOO0O0O.o0OOo0O.OoooOO0
            java.lang.String r4 = r0.mimeType
            oOOO0O0O.o0OOo0O.Oooo r2 = r0.drmConfiguration
            java.util.UUID r2 = r2.scheme
            if (r2 == 0) goto L_0x0036
            oOOO0O0O.o0OOo0O.Oooo r1 = r0.drmConfiguration
            r1.getClass()
            oOOO0O0O.o0OOo0O.OoooO00 r2 = new oOOO0O0O.o0OOo0O.OoooO00
            r2.<init>(r1)
            r5 = r2
            goto L_0x0037
        L_0x0036:
            r5 = r1
        L_0x0037:
            java.util.List<com.google.android.exoplayer2.offline.StreamKey> r6 = r0.streamKeys
            java.lang.String r7 = r0.customCacheKey
            com.google.common.collect.ImmutableList<oOOO0O0O.o0OOo0O.OoooOOo> r8 = r0.subtitleConfigurations
            java.lang.Object r9 = r0.tag
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r14 = r10
            goto L_0x0046
        L_0x0045:
            r14 = r1
        L_0x0046:
            oOOO0O0O.o0OOo0O.OoooOoO r1 = new oOOO0O0O.o0OOo0O.OoooOoO
            java.lang.String r2 = r0.mediaId
            if (r2 == 0) goto L_0x004e
        L_0x004c:
            r12 = r2
            goto L_0x0051
        L_0x004e:
            java.lang.String r2 = ""
            goto L_0x004c
        L_0x0051:
            oOOO0O0O.o0OOo0O.Oooo0o r2 = r0.clippingConfiguration
            r2.getClass()
            oOOO0O0O.o0OOo0O.Oooo0oo r13 = new oOOO0O0O.o0OOo0O.Oooo0oo
            r13.<init>(r2)
            oOOO0O0O.o0OOo0O.OoooO0 r2 = r0.liveConfiguration
            oOOO0O0O.o0OOo0O.OoooO0O r15 = r2.HISPj7KHQ7()
            oOOO0O0O.o0OOo0O.Ooooo00 r2 = r0.mediaMetadata
            if (r2 == 0) goto L_0x0068
        L_0x0065:
            r16 = r2
            goto L_0x006b
        L_0x0068:
            oOOO0O0O.o0OOo0O.Ooooo00 r2 = oOOO0O0O.o0OOo0O.C4186Ooooo00.o000O
            goto L_0x0065
        L_0x006b:
            oOOO0O0O.o0OOo0O.OoooOOO r2 = r0.requestMetadata
            r11 = r1
            r17 = r2
            r11.<init>(r12, r13, r14, r15, r16, r17)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.C4173Oooo0o0.HISPj7KHQ7():oOOO0O0O.o0OOo0O.OoooOoO");
    }

    public final void R7N8DF4OVS(Object obj) {
        this.tag = obj;
    }

    public final void SJowARcXwM(String str) {
        this.uri = str == null ? null : Uri.parse(str);
    }

    public final void Wja3o2vx62(String str) {
        this.customCacheKey = str;
    }

    public final void cWbN6pumKk(Uri uri2) {
        this.uri = uri2;
    }

    public final void eyd3OXAZgV(C4179OoooO0O ooooO0O) {
        this.liveConfiguration = new C4177OoooO0(ooooO0O);
    }

    public C4173Oooo0o0(C4184OoooOoO ooooOoO) {
        this();
        C4167Oooo oooo;
        C4175Oooo0oo oooo0oo = ooooOoO.o0000Oo0;
        oooo0oo.getClass();
        this.clippingConfiguration = new C4172Oooo0o(oooo0oo);
        this.mediaId = ooooOoO.o0000OO0;
        this.mediaMetadata = ooooOoO.o0000OOo;
        C4179OoooO0O ooooO0O = ooooOoO.o0000OOO;
        ooooO0O.getClass();
        this.liveConfiguration = new C4177OoooO0(ooooO0O);
        this.requestMetadata = ooooOoO.o0000Oo;
        C4180OoooOO0 ooooOO0 = ooooOoO.o0000OO;
        if (ooooOO0 != null) {
            this.customCacheKey = ooooOO0.BsUTWEAMAI;
            this.mimeType = ooooOO0.Wja3o2vx62;
            this.uri = ooooOO0.HISPj7KHQ7;
            this.streamKeys = ooooOO0.DxDJysLV5r;
            this.subtitleConfigurations = ooooOO0.R7N8DF4OVS;
            this.tag = ooooOO0.cWbN6pumKk;
            C4178OoooO00 ooooO00 = ooooOO0.eyd3OXAZgV;
            if (ooooO00 != null) {
                oooo = new C4167Oooo(ooooO00);
            } else {
                oooo = new C4167Oooo();
            }
            this.drmConfiguration = oooo;
        }
    }
}
