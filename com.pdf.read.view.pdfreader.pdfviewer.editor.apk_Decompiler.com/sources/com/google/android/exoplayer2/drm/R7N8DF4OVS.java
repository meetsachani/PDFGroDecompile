package com.google.android.exoplayer2.drm;

import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0O.C4144OooO0OO;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o.C4288OooOOo;
import oOOO0O0O.o0OOo0o.C4290OooOOoo;
import oOOO0O0O.o0OOo0o.C4291OooOo0;
import oOOO0O0O.o0OOo0o.C4292OooOo00;
import oOOO0O0O.o0OOo0o0.C4305Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class R7N8DF4OVS implements BsUTWEAMAI {
    private static final String CENC_SCHEME_MIME_TYPE = "cenc";
    public static final oOOO0O0O.o0OOo0OO.R7N8DF4OVS HISPj7KHQ7 = new oOOO0O0O.o0OOo0OO.R7N8DF4OVS(19);
    private static final String MOCK_LA_URL = "<LA_URL>https://x</LA_URL>";
    private static final String MOCK_LA_URL_VALUE = "https://x";
    private static final String TAG = "FrameworkMediaDrm";
    private static final int UTF_16_BYTES_PER_CHARACTER = 2;
    private final MediaDrm mediaDrm;
    private int referenceCount;
    private final UUID uuid;

    public R7N8DF4OVS(UUID uuid2) {
        UUID uuid3;
        uuid2.getClass();
        C3607eyd3OXAZgV.OooO0O0(!C4144OooO0OO.Wja3o2vx62.equals(uuid2), "Use C.CLEARKEY_UUID instead");
        this.uuid = uuid2;
        MediaDrm mediaDrm2 = new MediaDrm((C4650Oooo0o0.HISPj7KHQ7 >= 27 || !C4144OooO0OO.eyd3OXAZgV.equals(uuid2)) ? uuid2 : uuid3);
        this.mediaDrm = mediaDrm2;
        this.referenceCount = 1;
        if (C4144OooO0OO.DxDJysLV5r.equals(uuid2) && "ASUS_Z00AD".equals(C4650Oooo0o0.DxDJysLV5r)) {
            mediaDrm2.setPropertyString("securityLevel", "L3");
        }
    }

    public final void BsUTWEAMAI(byte[] bArr, C4223OooO0oo oooO0oo) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 31) {
            try {
                C4291OooOo0.Wja3o2vx62(this.mediaDrm, bArr, oooO0oo);
            } catch (UnsupportedOperationException unused) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "setLogSessionId failed.");
            }
        }
    }

    public final boolean DxDJysLV5r(String str, byte[] bArr) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 31) {
            return C4291OooOo0.HISPj7KHQ7(this.mediaDrm, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.uuid, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    public final int HISPj7KHQ7() {
        return 2;
    }

    public final void R7N8DF4OVS(SJowARcXwM sJowARcXwM) {
        this.mediaDrm.setOnEventListener(new C4292OooOo00(0, this, sJowARcXwM));
    }

    public final C4305Wja3o2vx62 Wja3o2vx62(byte[] bArr) {
        int i = C4650Oooo0o0.HISPj7KHQ7;
        boolean z = i < 21 && C4144OooO0OO.DxDJysLV5r.equals(this.uuid) && "L3".equals(this.mediaDrm.getPropertyString("securityLevel"));
        UUID uuid2 = this.uuid;
        if (i < 27 && C4144OooO0OO.eyd3OXAZgV.equals(uuid2)) {
            uuid2 = C4144OooO0OO.Wja3o2vx62;
        }
        return new C4290OooOOoo(uuid2, bArr, z);
    }

    public final void closeSession(byte[] bArr) {
        this.mediaDrm.closeSession(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:78:0x01cb, code lost:
        if ("AFTT".equals(r6) == false) goto L_0x01d4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0o.C4287OooOOOo eyd3OXAZgV(byte[] r17, java.util.List r18, int r19, java.util.HashMap r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.String r2 = "<LA_URL>https://x</LA_URL>"
            r3 = 23
            if (r1 == 0) goto L_0x01f8
            java.util.UUID r4 = r0.uuid
            java.util.UUID r5 = oOOO0O0O.o0OOo0O.C4144OooO0OO.DxDJysLV5r
            boolean r4 = r5.equals(r4)
            r5 = 1
            r6 = -1
            r7 = 0
            if (r4 != 0) goto L_0x001f
            java.lang.Object r1 = r1.get(r7)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r1 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r1
            goto L_0x00c0
        L_0x001f:
            int r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r8 = 28
            if (r4 < r8) goto L_0x008c
            int r4 = r18.size()
            if (r4 <= r5) goto L_0x008c
            java.lang.Object r4 = r1.get(r7)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r4 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r4
            r8 = r7
            r9 = r8
        L_0x0033:
            int r10 = r18.size()
            if (r8 >= r10) goto L_0x0063
            java.lang.Object r10 = r1.get(r8)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r10 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r10
            byte[] r11 = r10.o0000OOo
            r11.getClass()
            java.lang.String r12 = r4.o0000OOO
            java.lang.String r13 = r10.o0000OOO
            boolean r12 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r13, r12)
            if (r12 == 0) goto L_0x008c
            java.lang.String r10 = r10.o0000OO
            java.lang.String r12 = r4.o0000OO
            boolean r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7(r10, r12)
            if (r10 == 0) goto L_0x008c
            oOOO0O0O.o0OOoOOO.OooO0oo r10 = oOOO0O0O.o0OOoOOO.C4386OooO.HISPj7KHQ7(r11)
            if (r10 == 0) goto L_0x008c
            int r10 = r11.length
            int r9 = r9 + r10
            int r8 = r8 + 1
            goto L_0x0033
        L_0x0063:
            byte[] r8 = new byte[r9]
            r9 = r7
            r10 = r9
        L_0x0067:
            int r11 = r18.size()
            if (r9 >= r11) goto L_0x0080
            java.lang.Object r11 = r1.get(r9)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r11 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r11
            byte[] r11 = r11.o0000OOo
            r11.getClass()
            int r12 = r11.length
            java.lang.System.arraycopy(r11, r7, r8, r10, r12)
            int r10 = r10 + r12
            int r9 = r9 + 1
            goto L_0x0067
        L_0x0080:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r1 = new com.google.android.exoplayer2.drm.DrmInitData$SchemeData
            java.lang.String r9 = r4.o0000OO
            java.lang.String r10 = r4.o0000OOO
            java.util.UUID r4 = r4.o0000OO0
            r1.<init>(r4, r9, r10, r8)
            goto L_0x00c0
        L_0x008c:
            r4 = r7
        L_0x008d:
            int r8 = r18.size()
            if (r4 >= r8) goto L_0x00ba
            java.lang.Object r8 = r1.get(r4)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r8
            byte[] r9 = r8.o0000OOo
            r9.getClass()
            oOOO0O0O.o0OOoOOO.OooO0oo r9 = oOOO0O0O.o0OOoOOO.C4386OooO.HISPj7KHQ7(r9)
            if (r9 != 0) goto L_0x00a6
            r9 = r6
            goto L_0x00aa
        L_0x00a6:
            int r9 = r9.version
        L_0x00aa:
            int r10 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r10 >= r3) goto L_0x00b2
            if (r9 != 0) goto L_0x00b2
        L_0x00b0:
            r1 = r8
            goto L_0x00c0
        L_0x00b2:
            if (r10 < r3) goto L_0x00b7
            if (r9 != r5) goto L_0x00b7
            goto L_0x00b0
        L_0x00b7:
            int r4 = r4 + 1
            goto L_0x008d
        L_0x00ba:
            java.lang.Object r1 = r1.get(r7)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r1 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r1
        L_0x00c0:
            java.util.UUID r4 = r0.uuid
            byte[] r8 = r1.o0000OOo
            r8.getClass()
            java.util.UUID r9 = oOOO0O0O.o0OOo0O.C4144OooO0OO.BsUTWEAMAI
            boolean r10 = r9.equals(r4)
            if (r10 == 0) goto L_0x018f
            byte[] r10 = oOOO0O0O.o0OOoOOO.C4386OooO.Wja3o2vx62(r8, r4)
            if (r10 != 0) goto L_0x00d6
            goto L_0x00d7
        L_0x00d6:
            r8 = r10
        L_0x00d7:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r10 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r10.<init>((byte[]) r8)
            int r11 = r10.OooO0Oo()
            short r12 = r10.OooO0o()
            short r13 = r10.OooO0o()
            java.lang.String r14 = "FrameworkMediaDrm"
            if (r12 != r5) goto L_0x0155
            if (r13 == r5) goto L_0x00ef
            goto L_0x0155
        L_0x00ef:
            short r5 = r10.OooO0o()
            java.nio.charset.Charset r15 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.BsUTWEAMAI
            java.lang.String r5 = r10.OooOOO(r5, r15)
            java.lang.String r10 = "<LA_URL>"
            boolean r10 = r5.contains(r10)
            if (r10 == 0) goto L_0x0102
            goto L_0x015a
        L_0x0102:
            java.lang.String r8 = "</DATA>"
            int r8 = r5.indexOf(r8)
            if (r8 != r6) goto L_0x010f
            java.lang.String r6 = "Could not find the </DATA> tag. Skipping LA_URL workaround."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r14, r6)
        L_0x010f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r10 = r5.substring(r7, r8)
            r6.append(r10)
            r6.append(r2)
            java.lang.String r5 = r5.substring(r8)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            int r11 = r11 + 52
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r11)
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            r6.order(r8)
            r6.putInt(r11)
            short r8 = (short) r12
            r6.putShort(r8)
            short r8 = (short) r13
            r6.putShort(r8)
            int r8 = r5.length()
            int r8 = r8 * 2
            short r8 = (short) r8
            r6.putShort(r8)
            byte[] r5 = r5.getBytes(r15)
            r6.put(r5)
            byte[] r8 = r6.array()
            goto L_0x015a
        L_0x0155:
            java.lang.String r5 = "Unexpected record count or type. Skipping LA_URL workaround."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r14, r5)
        L_0x015a:
            if (r8 == 0) goto L_0x015e
            int r5 = r8.length
            goto L_0x015f
        L_0x015e:
            r5 = r7
        L_0x015f:
            int r5 = r5 + 32
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.allocate(r5)
            r6.putInt(r5)
            r5 = 1886614376(0x70737368, float:3.013775E29)
            r6.putInt(r5)
            r6.putInt(r7)
            long r10 = r9.getMostSignificantBits()
            r6.putLong(r10)
            long r10 = r9.getLeastSignificantBits()
            r6.putLong(r10)
            if (r8 == 0) goto L_0x018b
            int r5 = r8.length
            if (r5 == 0) goto L_0x018b
            int r5 = r8.length
            r6.putInt(r5)
            r6.put(r8)
        L_0x018b:
            byte[] r8 = r6.array()
        L_0x018f:
            int r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r5 >= r3) goto L_0x019b
            java.util.UUID r6 = oOOO0O0O.o0OOo0O.C4144OooO0OO.DxDJysLV5r
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x01cd
        L_0x019b:
            boolean r6 = r9.equals(r4)
            if (r6 == 0) goto L_0x01d4
            java.lang.String r6 = "Amazon"
            java.lang.String r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.eyd3OXAZgV
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x01d4
            java.lang.String r6 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.DxDJysLV5r
            java.lang.String r7 = "AFTB"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cd
            java.lang.String r7 = "AFTS"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cd
            java.lang.String r7 = "AFTM"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cd
            java.lang.String r7 = "AFTT"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x01d4
        L_0x01cd:
            byte[] r4 = oOOO0O0O.o0OOoOOO.C4386OooO.Wja3o2vx62(r8, r4)
            if (r4 == 0) goto L_0x01d4
            r8 = r4
        L_0x01d4:
            java.util.UUID r4 = r0.uuid
            r6 = 26
            java.lang.String r7 = r1.o0000OOO
            if (r5 >= r6) goto L_0x01f6
            java.util.UUID r5 = oOOO0O0O.o0OOo0O.C4144OooO0OO.eyd3OXAZgV
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x01f6
            java.lang.String r4 = "video/mp4"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L_0x01f4
            java.lang.String r4 = "audio/mp4"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L_0x01f6
        L_0x01f4:
            java.lang.String r7 = "cenc"
        L_0x01f6:
            r6 = r8
            goto L_0x01fb
        L_0x01f8:
            r1 = 0
            r6 = r1
            r7 = r6
        L_0x01fb:
            android.media.MediaDrm r4 = r0.mediaDrm
            r5 = r17
            r8 = r19
            r9 = r20
            android.media.MediaDrm$KeyRequest r4 = r4.getKeyRequest(r5, r6, r7, r8, r9)
            java.util.UUID r5 = r0.uuid
            byte[] r6 = r4.getData()
            java.util.UUID r7 = oOOO0O0O.o0OOo0O.C4144OooO0OO.eyd3OXAZgV
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0237
            int r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r7 = 27
            if (r5 < r7) goto L_0x021c
            goto L_0x0237
        L_0x021c:
            java.lang.String r5 = new java.lang.String
            java.nio.charset.Charset r7 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            r5.<init>(r6, r7)
            r6 = 43
            r8 = 45
            java.lang.String r5 = r5.replace(r6, r8)
            r6 = 47
            r8 = 95
            java.lang.String r5 = r5.replace(r6, r8)
            byte[] r6 = r5.getBytes(r7)
        L_0x0237:
            java.lang.String r5 = r4.getDefaultUrl()
            boolean r2 = r2.equals(r5)
            java.lang.String r7 = ""
            if (r2 == 0) goto L_0x0245
        L_0x0243:
            r5 = r7
            goto L_0x0254
        L_0x0245:
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r8 = 33
            if (r2 != r8) goto L_0x0254
            java.lang.String r2 = "https://default.url"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x0254
            goto L_0x0243
        L_0x0254:
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto L_0x0265
            if (r1 == 0) goto L_0x0265
            java.lang.String r1 = r1.o0000OO
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x0265
            r5 = r1
        L_0x0265:
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            if (r1 < r3) goto L_0x026e
            int r1 = r4.getRequestType()
            goto L_0x0270
        L_0x026e:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x0270:
            oOOO0O0O.o0OOo0o.OooOOOo r2 = new oOOO0O0O.o0OOo0o.OooOOOo
            r2.<init>(r6, r5, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.R7N8DF4OVS.eyd3OXAZgV(byte[], java.util.List, int, java.util.HashMap):oOOO0O0O.o0OOo0o.OooOOOo");
    }

    public final C4288OooOOo getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new C4288OooOOo(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    public final byte[] openSession() {
        return this.mediaDrm.openSession();
    }

    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        if (C4144OooO0OO.eyd3OXAZgV.equals(this.uuid) && C4650Oooo0o0.HISPj7KHQ7 < 27) {
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr2, C5391OyIbF7L6XB.eyd3OXAZgV));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray(UserMetadata.KEYDATA_FILENAME);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K).replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(C5391OyIbF7L6XB.eyd3OXAZgV);
            } catch (JSONException e) {
                C4632OooOOOo.DxDJysLV5r("ClearKeyUtil", "Failed to adjust response data: ".concat(new String(bArr2, C5391OyIbF7L6XB.eyd3OXAZgV)), e);
            }
        }
        return this.mediaDrm.provideKeyResponse(bArr, bArr2);
    }

    public final void provideProvisionResponse(byte[] bArr) {
        this.mediaDrm.provideProvisionResponse(bArr);
    }

    public final Map queryKeyStatus(byte[] bArr) {
        return this.mediaDrm.queryKeyStatus(bArr);
    }

    public final synchronized void release() {
        int i = this.referenceCount - 1;
        this.referenceCount = i;
        if (i == 0) {
            this.mediaDrm.release();
        }
    }

    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.mediaDrm.restoreKeys(bArr, bArr2);
    }
}
