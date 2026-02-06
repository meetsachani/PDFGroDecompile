package oOOO0O0O.oo00o;

import android.media.MediaDrm;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.o00O000.OooO00o;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00Oo.C1932Wja3o2vx62;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.o0OOo0o.C4292OooOo00;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0oooOoO.C7044OooO0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class OooOo implements C3529OooOo0 {
    private static final String CENC_SCHEME_MIME_TYPE = "cenc";
    public static final C7044OooO0o HISPj7KHQ7 = new C7044OooO0o(7);
    private static final String MOCK_LA_URL = "<LA_URL>https://x</LA_URL>";
    private static final String MOCK_LA_URL_VALUE = "https://x";
    private static final String TAG = "FrameworkMediaDrm";
    private static final int UTF_16_BYTES_PER_CHARACTER = 2;
    private final MediaDrm mediaDrm;
    private int referenceCount;
    private final UUID uuid;

    public OooOo(UUID uuid2) {
        UUID uuid3;
        uuid2.getClass();
        C8253OooO0Oo.OooO(!OooO00o.Wja3o2vx62.equals(uuid2), "Use C.CLEARKEY_UUID instead");
        this.uuid = uuid2;
        MediaDrm mediaDrm2 = new MediaDrm((C1919OooOo0o.HISPj7KHQ7 >= 27 || !OooO00o.eyd3OXAZgV.equals(uuid2)) ? uuid2 : uuid3);
        this.mediaDrm = mediaDrm2;
        this.referenceCount = 1;
        if (OooO00o.DxDJysLV5r.equals(uuid2) && "ASUS_Z00AD".equals(C1919OooOo0o.DxDJysLV5r)) {
            mediaDrm2.setPropertyString("securityLevel", "L3");
        }
    }

    public final void BsUTWEAMAI(byte[] bArr, C1953OooOOOo oooOOOo) {
        if (C1919OooOo0o.HISPj7KHQ7 >= 31) {
            try {
                C3531OooOo0o.Wja3o2vx62(this.mediaDrm, bArr, oooOOOo);
            } catch (UnsupportedOperationException unused) {
                OooO.R7N8DF4OVS(TAG, "setLogSessionId failed.");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean DxDJysLV5r(java.lang.String r6, byte[] r7) {
        /*
            r5 = this;
            int r0 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r1 = 31
            r2 = 0
            r3 = 1
            if (r0 < r1) goto L_0x004f
            java.util.UUID r0 = r5.uuid
            java.util.UUID r1 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003e
            android.media.MediaDrm r0 = r5.mediaDrm
            java.lang.String r1 = "version"
            java.lang.String r0 = r0.getPropertyString(r1)
            java.lang.String r1 = "v5."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L_0x003c
            java.lang.String r1 = "14."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L_0x003c
            java.lang.String r1 = "15."
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L_0x003c
            java.lang.String r1 = "16.0"
            boolean r0 = r0.startsWith(r1)
            if (r0 != 0) goto L_0x003c
            r0 = r3
            goto L_0x0046
        L_0x003c:
            r0 = r2
            goto L_0x0046
        L_0x003e:
            java.util.UUID r0 = r5.uuid
            java.util.UUID r1 = oOOO0O0O.o00O000.OooO00o.eyd3OXAZgV
            boolean r0 = r0.equals(r1)
        L_0x0046:
            if (r0 == 0) goto L_0x004f
            android.media.MediaDrm r7 = r5.mediaDrm
            boolean r6 = oOOO0O0O.oo00o.C3531OooOo0o.HISPj7KHQ7(r7, r6)
            goto L_0x0071
        L_0x004f:
            r0 = 0
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch:{ MediaCryptoException -> 0x006b, all -> 0x0064 }
            java.util.UUID r4 = r5.uuid     // Catch:{ MediaCryptoException -> 0x006b, all -> 0x0064 }
            r1.<init>(r4, r7)     // Catch:{ MediaCryptoException -> 0x006b, all -> 0x0064 }
            boolean r6 = r1.requiresSecureDecoderComponent(r6)     // Catch:{ MediaCryptoException -> 0x0062, all -> 0x005f }
            r1.release()
            goto L_0x0071
        L_0x005f:
            r6 = move-exception
            r0 = r1
            goto L_0x0065
        L_0x0062:
            r0 = r1
            goto L_0x006b
        L_0x0064:
            r6 = move-exception
        L_0x0065:
            if (r0 == 0) goto L_0x006a
            r0.release()
        L_0x006a:
            throw r6
        L_0x006b:
            if (r0 == 0) goto L_0x0070
            r0.release()
        L_0x0070:
            r6 = r3
        L_0x0071:
            if (r6 == 0) goto L_0x007a
            boolean r6 = r5.cWbN6pumKk()
            if (r6 != 0) goto L_0x007a
            r2 = r3
        L_0x007a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.OooOo.DxDJysLV5r(java.lang.String, byte[]):boolean");
    }

    public final int HISPj7KHQ7() {
        return 2;
    }

    public final void R7N8DF4OVS(C3471R7N8DF4OVS r7n8df4ovs) {
        this.mediaDrm.setOnEventListener(new C4292OooOo00(1, this, r7n8df4ovs));
    }

    public final C1932Wja3o2vx62 Wja3o2vx62(byte[] bArr) {
        cWbN6pumKk();
        UUID uuid2 = this.uuid;
        if (C1919OooOo0o.HISPj7KHQ7 < 27 && OooO00o.eyd3OXAZgV.equals(uuid2)) {
            uuid2 = OooO00o.Wja3o2vx62;
        }
        return new C3530OooOo0O(uuid2, bArr);
    }

    public final boolean cWbN6pumKk() {
        return C1919OooOo0o.HISPj7KHQ7 < 21 && OooO00o.DxDJysLV5r.equals(this.uuid) && "L3".equals(this.mediaDrm.getPropertyString("securityLevel"));
    }

    public final void closeSession(byte[] bArr) {
        this.mediaDrm.closeSession(bArr);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x026a, code lost:
        if (java.util.Objects.equals(r2, "aidl-1") == false) goto L_0x026d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x01cd, code lost:
        if ("AFTT".equals(r6) == false) goto L_0x01d6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x027d  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0282  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0287  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oo00o.C3526OooOOo eyd3OXAZgV(byte[] r17, java.util.List r18, int r19, java.util.HashMap r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r18
            java.lang.String r2 = "<LA_URL>https://x</LA_URL>"
            r3 = 23
            if (r1 == 0) goto L_0x01fa
            java.util.UUID r4 = r0.uuid
            java.util.UUID r5 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            boolean r4 = r5.equals(r4)
            r5 = 1
            r6 = -1
            r7 = 0
            if (r4 != 0) goto L_0x001f
            java.lang.Object r1 = r1.get(r7)
            androidx.media3.common.DrmInitData$SchemeData r1 = (androidx.media3.common.DrmInitData.SchemeData) r1
            goto L_0x00be
        L_0x001f:
            int r4 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r8 = 28
            if (r4 < r8) goto L_0x008c
            int r4 = r18.size()
            if (r4 <= r5) goto L_0x008c
            java.lang.Object r4 = r1.get(r7)
            androidx.media3.common.DrmInitData$SchemeData r4 = (androidx.media3.common.DrmInitData.SchemeData) r4
            r8 = r7
            r9 = r8
        L_0x0033:
            int r10 = r18.size()
            if (r8 >= r10) goto L_0x0063
            java.lang.Object r10 = r1.get(r8)
            androidx.media3.common.DrmInitData$SchemeData r10 = (androidx.media3.common.DrmInitData.SchemeData) r10
            byte[] r11 = r10.o0000OOo
            r11.getClass()
            java.lang.String r12 = r4.o0000OOO
            java.lang.String r13 = r10.o0000OOO
            boolean r12 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r13, r12)
            if (r12 == 0) goto L_0x008c
            java.lang.String r10 = r10.o0000OO
            java.lang.String r12 = r4.o0000OO
            boolean r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7(r10, r12)
            if (r10 == 0) goto L_0x008c
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r10 = oOOO0O0O.o00OO0O.C2249OooOO0o.HISPj7KHQ7(r11)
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
            androidx.media3.common.DrmInitData$SchemeData r11 = (androidx.media3.common.DrmInitData.SchemeData) r11
            byte[] r11 = r11.o0000OOo
            r11.getClass()
            int r12 = r11.length
            java.lang.System.arraycopy(r11, r7, r8, r10, r12)
            int r10 = r10 + r12
            int r9 = r9 + 1
            goto L_0x0067
        L_0x0080:
            androidx.media3.common.DrmInitData$SchemeData r1 = new androidx.media3.common.DrmInitData$SchemeData
            java.lang.String r9 = r4.o0000OO
            java.lang.String r10 = r4.o0000OOO
            java.util.UUID r4 = r4.o0000OO0
            r1.<init>(r4, r9, r10, r8)
            goto L_0x00be
        L_0x008c:
            r4 = r7
        L_0x008d:
            int r8 = r18.size()
            if (r4 >= r8) goto L_0x00b8
            java.lang.Object r8 = r1.get(r4)
            androidx.media3.common.DrmInitData$SchemeData r8 = (androidx.media3.common.DrmInitData.SchemeData) r8
            byte[] r9 = r8.o0000OOo
            r9.getClass()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r9 = oOOO0O0O.o00OO0O.C2249OooOO0o.HISPj7KHQ7(r9)
            if (r9 != 0) goto L_0x00a6
            r9 = r6
            goto L_0x00a8
        L_0x00a6:
            int r9 = r9.o0000OO
        L_0x00a8:
            int r10 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r10 >= r3) goto L_0x00b0
            if (r9 != 0) goto L_0x00b0
        L_0x00ae:
            r1 = r8
            goto L_0x00be
        L_0x00b0:
            if (r10 < r3) goto L_0x00b5
            if (r9 != r5) goto L_0x00b5
            goto L_0x00ae
        L_0x00b5:
            int r4 = r4 + 1
            goto L_0x008d
        L_0x00b8:
            java.lang.Object r1 = r1.get(r7)
            androidx.media3.common.DrmInitData$SchemeData r1 = (androidx.media3.common.DrmInitData.SchemeData) r1
        L_0x00be:
            java.util.UUID r4 = r0.uuid
            byte[] r8 = r1.o0000OOo
            r8.getClass()
            java.util.UUID r9 = oOOO0O0O.o00O000.OooO00o.BsUTWEAMAI
            boolean r10 = r9.equals(r4)
            if (r10 == 0) goto L_0x0191
            byte[] r10 = oOOO0O0O.o00OO0O.C2249OooOO0o.Wja3o2vx62(r8, r4)
            if (r10 != 0) goto L_0x00d4
            goto L_0x00d5
        L_0x00d4:
            r8 = r10
        L_0x00d5:
            oOOO0O0O.o00O00O.OooOOOo r10 = new oOOO0O0O.o00O00O.OooOOOo
            r10.<init>((byte[]) r8)
            int r11 = r10.OooO0o()
            short r12 = r10.OooO0oo()
            short r13 = r10.OooO0oo()
            java.lang.String r14 = "FrameworkMediaDrm"
            if (r12 != r5) goto L_0x0153
            if (r13 == r5) goto L_0x00ed
            goto L_0x0153
        L_0x00ed:
            short r5 = r10.OooO0oo()
            java.nio.charset.Charset r15 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.BsUTWEAMAI
            java.lang.String r5 = r10.OooOOOo(r5, r15)
            java.lang.String r10 = "<LA_URL>"
            boolean r10 = r5.contains(r10)
            if (r10 == 0) goto L_0x0100
            goto L_0x0158
        L_0x0100:
            java.lang.String r8 = "</DATA>"
            int r8 = r5.indexOf(r8)
            if (r8 != r6) goto L_0x010d
            java.lang.String r6 = "Could not find the </DATA> tag. Skipping LA_URL workaround."
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r14, r6)
        L_0x010d:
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
            goto L_0x0158
        L_0x0153:
            java.lang.String r5 = "Unexpected record count or type. Skipping LA_URL workaround."
            oOOO0O0O.o00O00O.OooO.BsUTWEAMAI(r14, r5)
        L_0x0158:
            if (r8 == 0) goto L_0x015c
            int r5 = r8.length
            goto L_0x015d
        L_0x015c:
            r5 = r7
        L_0x015d:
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
            if (r8 == 0) goto L_0x018a
            int r5 = r8.length
            if (r5 == 0) goto L_0x018a
            int r5 = r8.length
            r6.putInt(r5)
            r6.put(r8)
            goto L_0x018d
        L_0x018a:
            r6.putInt(r7)
        L_0x018d:
            byte[] r8 = r6.array()
        L_0x0191:
            int r5 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r5 >= r3) goto L_0x019d
            java.util.UUID r6 = oOOO0O0O.o00O000.OooO00o.DxDJysLV5r
            boolean r6 = r6.equals(r4)
            if (r6 != 0) goto L_0x01cf
        L_0x019d:
            boolean r6 = r9.equals(r4)
            if (r6 == 0) goto L_0x01d6
            java.lang.String r6 = "Amazon"
            java.lang.String r7 = oOOO0O0O.o00O00O.C1919OooOo0o.eyd3OXAZgV
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x01d6
            java.lang.String r6 = oOOO0O0O.o00O00O.C1919OooOo0o.DxDJysLV5r
            java.lang.String r7 = "AFTB"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cf
            java.lang.String r7 = "AFTS"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cf
            java.lang.String r7 = "AFTM"
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L_0x01cf
            java.lang.String r7 = "AFTT"
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L_0x01d6
        L_0x01cf:
            byte[] r4 = oOOO0O0O.o00OO0O.C2249OooOO0o.Wja3o2vx62(r8, r4)
            if (r4 == 0) goto L_0x01d6
            r8 = r4
        L_0x01d6:
            java.util.UUID r4 = r0.uuid
            r6 = 26
            java.lang.String r7 = r1.o0000OOO
            if (r5 >= r6) goto L_0x01f8
            java.util.UUID r5 = oOOO0O0O.o00O000.OooO00o.eyd3OXAZgV
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L_0x01f8
            java.lang.String r4 = "video/mp4"
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L_0x01f6
            java.lang.String r4 = "audio/mp4"
            boolean r4 = r4.equals(r7)
            if (r4 == 0) goto L_0x01f8
        L_0x01f6:
            java.lang.String r7 = "cenc"
        L_0x01f8:
            r6 = r8
            goto L_0x01fd
        L_0x01fa:
            r1 = 0
            r6 = r1
            r7 = r6
        L_0x01fd:
            android.media.MediaDrm r4 = r0.mediaDrm
            r5 = r17
            r8 = r19
            r9 = r20
            android.media.MediaDrm$KeyRequest r4 = r4.getKeyRequest(r5, r6, r7, r8, r9)
            java.util.UUID r5 = r0.uuid
            byte[] r6 = r4.getData()
            java.util.UUID r7 = oOOO0O0O.o00O000.OooO00o.eyd3OXAZgV
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x0238
            int r5 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r7 = 27
            if (r5 < r7) goto L_0x021e
            goto L_0x0238
        L_0x021e:
            java.lang.String r5 = oOOO0O0O.o00O00O.C1919OooOo0o.OooO0o0(r6)
            r6 = 43
            r7 = 45
            java.lang.String r5 = r5.replace(r6, r7)
            r6 = 47
            r7 = 95
            java.lang.String r5 = r5.replace(r6, r7)
            java.nio.charset.Charset r6 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            byte[] r6 = r5.getBytes(r6)
        L_0x0238:
            java.lang.String r5 = r4.getDefaultUrl()
            boolean r2 = r2.equals(r5)
            java.lang.String r7 = ""
            if (r2 == 0) goto L_0x0246
        L_0x0244:
            r5 = r7
            goto L_0x026d
        L_0x0246:
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            r8 = 33
            if (r2 < r8) goto L_0x026d
            java.lang.String r2 = "https://default.url"
            boolean r2 = r2.equals(r5)
            if (r2 == 0) goto L_0x026d
            android.media.MediaDrm r2 = r0.mediaDrm
            java.lang.String r8 = "version"
            java.lang.String r2 = r2.getPropertyString(r8)
            java.lang.String r8 = "1.2"
            boolean r8 = java.util.Objects.equals(r2, r8)
            if (r8 != 0) goto L_0x0244
            java.lang.String r8 = "aidl-1"
            boolean r2 = java.util.Objects.equals(r2, r8)
            if (r2 == 0) goto L_0x026d
            goto L_0x0244
        L_0x026d:
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto L_0x027e
            if (r1 == 0) goto L_0x027e
            java.lang.String r1 = r1.o0000OO
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L_0x027e
            r5 = r1
        L_0x027e:
            int r1 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            if (r1 < r3) goto L_0x0287
            int r1 = r4.getRequestType()
            goto L_0x0289
        L_0x0287:
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
        L_0x0289:
            oOOO0O0O.oo00o.OooOOo r2 = new oOOO0O0O.oo00o.OooOOo
            r2.<init>(r6, r5, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.OooOo.eyd3OXAZgV(byte[], java.util.List, int, java.util.HashMap):oOOO0O0O.oo00o.OooOOo");
    }

    public final OooOo00 getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new OooOo00(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    public final byte[] openSession() {
        return this.mediaDrm.openSession();
    }

    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        if (OooO00o.eyd3OXAZgV.equals(this.uuid) && C1919OooOo0o.HISPj7KHQ7 < 27) {
            try {
                JSONObject jSONObject = new JSONObject(C1919OooOo0o.OooO0o0(bArr2));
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
                OooO.DxDJysLV5r("ClearKeyUtil", "Failed to adjust response data: ".concat(C1919OooOo0o.OooO0o0(bArr2)), e);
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
