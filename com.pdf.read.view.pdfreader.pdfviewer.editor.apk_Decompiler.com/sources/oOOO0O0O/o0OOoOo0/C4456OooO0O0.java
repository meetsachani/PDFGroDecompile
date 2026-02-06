package oOOO0O0O.o0OOoOo0;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.ImageView;
import com.bumptech.glide.HISPj7KHQ7;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.grow.pdfpro.photopick.MimeType;
import com.ironsource.a4;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3599OooO0OO;
import oOOO0O0O.o0O00o0o.C3729OooO0oo;
import oOOO0O0O.o0O0O0oO.C3763HISPj7KHQ7;
import oOOO0O0O.o0O0O0oO.C3764R7N8DF4OVS;
import oOOO0O0O.o0OOo0O.C4168Oooo00O;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOoo0O.C4480OooOO0o;
import oOOO0O0O.o0OOoo0O.C4481OooOOOo;
import oOOO0O0O.o0OOoo0O.OooO00o;
import oOOO0O0O.o0OOoo0O.OooO0O0;
import oOOO0O0O.o0OOoo0o.C4489eyd3OXAZgV;
import oOOO0O0O.o0OOooOo.C4497HISPj7KHQ7;
import oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7;
import oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV;
import oOOO0O0O.o0Oo0.C4541OoooOo0;
import oOOO0O0O.o0Oo00o0.C4554HISPj7KHQ7;
import oOOO0O0O.o0Oo0O.C4557HISPj7KHQ7;
import oOOO0O0O.o0Oo0O0.C4566SJowARcXwM;
import oOOO0O0O.o0Oo0O0.OooO0OO;
import oOOO0O0O.o0Oo0O0O.C4578cWbN6pumKk;
import oOOO0O0O.o0Oo0O0O.C4579eyd3OXAZgV;
import oOOO0O0O.o0Oo0OO0.C4582Wja3o2vx62;
import oOOO0O0O.o0Oo0OOO.C4584HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.OooOOOO;
import oOOO0O0O.o0OoO.R7N8DF4OVS;
import oOOO0O0O.o0OoO00O.C4730R7N8DF4OVS;
import oOOO0O0O.o0OoOoOO.C4747eyd3OXAZgV;
import oOOO0O0O.o0Ooo0oO.C5378OooOOOo;
import oOOO0O0O.o0o00ooo.C6199BsUTWEAMAI;
import oOOO0O0O.o0o0O0O.C6238eyd3OXAZgV;
import oOOO0O0O.o0oO0Ooo.C4817R7N8DF4OVS;
import oOOO0O0O.o0oOo000.C4821BsUTWEAMAI;
import oOOO0O0O.o0oOo0o0.C4834HISPj7KHQ7;
import oOOO0O0O.o0oOo0o0.C4836OooO0O0;
import oOOO0O0O.o0oOooO0.C4864HISPj7KHQ7;
import oOOO0O0O.o0oOooo.C6430HISPj7KHQ7;
import oOOO0O0O.o0oo00O.DxDJysLV5r;
import oOOO0O0O.o0ooO.eyd3OXAZgV;
import oOOO0O0O.o0ooO00O.C6667HISPj7KHQ7;
import oOOO0O0O.o0ooOOOO.C4871HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: oOOO0O0O.o0OOoOo0.OooO0O0  reason: case insensitive filesystem */
public class C4456OooO0O0 implements C4462SJowARcXwM, C4480OooOO0o, OooO0O0, C4489eyd3OXAZgV, oOOO0O0O.o0Oo0.OooO0O0, C4541OoooOo0, OooO0OO, OooOOOO, C4730R7N8DF4OVS, C4747eyd3OXAZgV, C5378OooOOOo, C6199BsUTWEAMAI, FullScreenShowListener, FullScreenLoadListener, C4817R7N8DF4OVS, DxDJysLV5r, eyd3OXAZgV, C6667HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4456OooO0O0(int i) {
        this.o0000OO0 = i;
    }

    public static boolean OooO00o() {
        return Build.VERSION.SDK_INT < 29;
    }

    public static MediaCodec OooO0O0(OooO00o oooO00o) {
        oooO00o.HISPj7KHQ7.getClass();
        String str = oooO00o.HISPj7KHQ7.HISPj7KHQ7;
        C3595DxDJysLV5r.OooOO0("createCodec:" + str);
        MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
        C3595DxDJysLV5r.OooOo00();
        return createByCodecName;
    }

    public static String OooO0oO(StringBuilder sb) {
        int length = sb.length();
        if (length != 0) {
            char c = 0;
            char charAt = sb.charAt(0);
            char charAt2 = length >= 2 ? sb.charAt(1) : 0;
            char charAt3 = length >= 3 ? sb.charAt(2) : 0;
            if (length >= 4) {
                c = sb.charAt(3);
            }
            int i = (charAt << 18) + (charAt2 << 12) + (charAt3 << 6) + c;
            char c2 = (char) ((i >> 8) & 255);
            char c3 = (char) (i & 255);
            StringBuilder sb2 = new StringBuilder(3);
            sb2.append((char) ((i >> 16) & 255));
            if (length >= 2) {
                sb2.append(c2);
            }
            if (length >= 3) {
                sb2.append(c3);
            }
            return sb2.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }

    /* JADX WARNING: type inference failed for: r4v2, types: [oOOO0O0O.o0O00o0o.R7N8DF4OVS, java.lang.Object] */
    public static void OooOO0(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        C3599OooO0OO Ooooo0o = HISPj7KHQ7.OooO0OO(context).eyd3OXAZgV().Ooooo0o(uri);
        C3764R7N8DF4OVS r7n8df4ovs = (C3764R7N8DF4OVS) ((C3764R7N8DF4OVS) new C3763HISPj7KHQ7().OooOoo(i, i)).OooOooo(drawable);
        r7n8df4ovs.getClass();
        Ooooo0o.HISPj7KHQ7(r7n8df4ovs.OoooO0(C3729OooO0oo.eyd3OXAZgV, new Object())).OoooOoo(imageView);
    }

    private final void OooOO0O() {
    }

    private final void OooOO0o() {
    }

    private final void OooOOO() {
    }

    private final void OooOOO0() {
    }

    private final void OooOOOO() {
    }

    private final void OooOOOo() {
    }

    private final void OooOOo() {
    }

    private final void OooOOo0() {
    }

    private final void OooOOoo() {
    }

    private final void OooOo() {
    }

    private final void OooOo0() {
    }

    private final void OooOo00() {
    }

    private final void OooOo0O() {
    }

    private final void OooOo0o() {
    }

    private final void OooOoO() {
    }

    private final void OooOoO0() {
    }

    private final void OooOoOO() {
    }

    private final void OooOoo0() {
    }

    public static void OooOooO(C6238eyd3OXAZgV eyd3oxazgv, StringBuilder sb) {
        char charAt = sb.charAt(0);
        int charAt2 = (sb.charAt(1) * '(') + (charAt * 1600) + sb.charAt(2) + 1;
        eyd3oxazgv.OooO0oo(new String(new char[]{(char) (charAt2 / 256), (char) (charAt2 % 256)}));
        sb.delete(0, 3);
    }

    public static final Uri OyIbF7L6XB(Cursor cursor) {
        int i = C6430HISPj7KHQ7.OooOO0;
        long j = cursor.getLong(cursor.getColumnIndex("_id"));
        String string = cursor.getString(cursor.getColumnIndex("mime_type"));
        MimeType.Companion.getClass();
        Uri withAppendedId = ContentUris.withAppendedId((string == null || !C8337OooOOo0.o0ooOOo(string, "image", false)) ? (string == null || !C8337OooOOo0.o0ooOOo(string, "video", false)) ? MediaStore.Files.getContentUri(a4.e) : MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j);
        C8255OooO0o0.OooOO0o(withAppendedId, "withAppendedId(...)");
        return withAppendedId;
    }

    public int BsUTWEAMAI(C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i) {
        cwbn6pumkk.BsUTWEAMAI(4);
        return -4;
    }

    public oOOO0O0O.o0OOoo0O.OooO0OO DxDJysLV5r(OooO00o oooO00o) {
        MediaCodec mediaCodec = null;
        try {
            mediaCodec = OooO0O0(oooO00o);
            C3595DxDJysLV5r.OooOO0("configureCodec");
            mediaCodec.configure(oooO00o.Wja3o2vx62, oooO00o.DxDJysLV5r, oooO00o.BsUTWEAMAI, 0);
            C3595DxDJysLV5r.OooOo00();
            C3595DxDJysLV5r.OooOO0("startCodec");
            mediaCodec.start();
            C3595DxDJysLV5r.OooOo00();
            return new C4481OooOOOo(mediaCodec);
        } catch (IOException | RuntimeException e) {
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            throw e;
        }
    }

    public boolean HISPj7KHQ7(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && MimeTypes.VIDEO_H264.equals(str2);
    }

    public void OooO(C6238eyd3OXAZgV eyd3oxazgv, StringBuilder sb) {
        int length = sb.length() % 3;
        int HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7() + ((sb.length() / 3) << 1);
        eyd3oxazgv.OooO0o(HISPj7KHQ7);
        int HISPj7KHQ72 = eyd3oxazgv.cWbN6pumKk().HISPj7KHQ7() - HISPj7KHQ7;
        if (length == 2) {
            sb.append(0);
            while (sb.length() >= 3) {
                OooOooO(eyd3oxazgv, sb);
            }
            if (eyd3oxazgv.SJowARcXwM()) {
                eyd3oxazgv.OooO0oO(254);
            }
        } else if (HISPj7KHQ72 == 1 && length == 1) {
            while (sb.length() >= 3) {
                OooOooO(eyd3oxazgv, sb);
            }
            if (eyd3oxazgv.SJowARcXwM()) {
                eyd3oxazgv.OooO0oO(254);
            }
            eyd3oxazgv.HISPj7KHQ7--;
        } else if (length == 0) {
            while (sb.length() >= 3) {
                OooOooO(eyd3oxazgv, sb);
            }
            if (HISPj7KHQ72 > 0 || eyd3oxazgv.SJowARcXwM()) {
                eyd3oxazgv.OooO0oO(254);
            }
        } else {
            throw new IllegalStateException("Unexpected case. Please report!");
        }
        eyd3oxazgv.OooO0Oo(0);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o0000O0.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v6, types: [oOOO0O0O.o0000O0.DxDJysLV5r, java.lang.Object] */
    public oOOO0O0O.o0000O0.DxDJysLV5r OooO0OO(Oooo000 oooo000) {
        String str = oooo000.o0000oO0;
        if (str != null) {
            char c = 65535;
            switch (str.hashCode()) {
                case -1354451219:
                    if (str.equals("application/vnd.dvb.ait")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1348231605:
                    if (str.equals("application/x-icy")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1248341703:
                    if (str.equals(MimeTypes.APPLICATION_ID3)) {
                        c = 2;
                        break;
                    }
                    break;
                case 1154383568:
                    if (str.equals(MimeTypes.APPLICATION_EMSG)) {
                        c = 3;
                        break;
                    }
                    break;
                case 1652648887:
                    if (str.equals(MimeTypes.APPLICATION_SCTE35)) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new Object();
                case 1:
                    return new C4497HISPj7KHQ7();
                case 2:
                    return new C4500eyd3OXAZgV((C4498HISPj7KHQ7) null);
                case 3:
                    return new Object();
                case 4:
                    return new C4554HISPj7KHQ7();
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public oOOO0O0O.o0Oo0O0.OooO0O0 OooO0Oo(Oooo000 oooo000) {
        String str = oooo000.o0000oO0;
        if (str != null) {
            int i = oooo000.o000O0o0;
            List list = oooo000.o0000oOo;
            char c = 65535;
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                        c = 0;
                        break;
                    }
                    break;
                case -1248334819:
                    if (str.equals(MimeTypes.APPLICATION_PGS)) {
                        c = 1;
                        break;
                    }
                    break;
                case -1026075066:
                    if (str.equals(MimeTypes.APPLICATION_MP4VTT)) {
                        c = 2;
                        break;
                    }
                    break;
                case -1004728940:
                    if (str.equals(MimeTypes.TEXT_VTT)) {
                        c = 3;
                        break;
                    }
                    break;
                case 691401887:
                    if (str.equals(MimeTypes.APPLICATION_TX3G)) {
                        c = 4;
                        break;
                    }
                    break;
                case 822864842:
                    if (str.equals(MimeTypes.TEXT_SSA)) {
                        c = 5;
                        break;
                    }
                    break;
                case 930165504:
                    if (str.equals(MimeTypes.APPLICATION_MP4CEA608)) {
                        c = 6;
                        break;
                    }
                    break;
                case 1201784583:
                    if (str.equals("text/x-exoplayer-cues")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1566015601:
                    if (str.equals(MimeTypes.APPLICATION_CEA608)) {
                        c = 8;
                        break;
                    }
                    break;
                case 1566016562:
                    if (str.equals(MimeTypes.APPLICATION_CEA708)) {
                        c = 9;
                        break;
                    }
                    break;
                case 1668750253:
                    if (str.equals(MimeTypes.APPLICATION_SUBRIP)) {
                        c = 10;
                        break;
                    }
                    break;
                case 1693976202:
                    if (str.equals(MimeTypes.APPLICATION_TTML)) {
                        c = 11;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return new C4557HISPj7KHQ7(list);
                case 1:
                    return new C4582Wja3o2vx62();
                case 2:
                    return new C4834HISPj7KHQ7();
                case 3:
                    return new C4836OooO0O0();
                case 4:
                    return new C4584HISPj7KHQ7(list);
                case 5:
                    return new C4864HISPj7KHQ7(list);
                case 6:
                case 8:
                    return new C4579eyd3OXAZgV(str, i);
                case 7:
                    return new C4566SJowARcXwM();
                case 9:
                    return new C4578cWbN6pumKk(i, list);
                case 10:
                    return new C4871HISPj7KHQ7();
                case 11:
                    return new C4821BsUTWEAMAI();
            }
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0o("Attempted to create decoder for unsupported MIME type: ", str));
    }

    public int OooO0o(char c, StringBuilder sb) {
        if (c == ' ') {
            sb.append(3);
            return 1;
        } else if (c >= '0' && c <= '9') {
            sb.append((char) (c - ','));
            return 1;
        } else if (c >= 'A' && c <= 'Z') {
            sb.append((char) (c - '3'));
            return 1;
        } else if (c < ' ') {
            sb.append(0);
            sb.append(c);
            return 2;
        } else if (c >= '!' && c <= '/') {
            sb.append(1);
            sb.append((char) (c - '!'));
            return 2;
        } else if (c >= ':' && c <= '@') {
            sb.append(1);
            sb.append((char) (c - '+'));
            return 2;
        } else if (c >= '[' && c <= '_') {
            sb.append(1);
            sb.append((char) (c - 'E'));
            return 2;
        } else if (c < '`' || c > 127) {
            sb.append("\u0001\u001e");
            return OooO0o((char) (c - 128), sb) + 2;
        } else {
            sb.append(2);
            sb.append((char) (c - '`'));
            return 2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005a, code lost:
        throw null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooO0o0(oOOO0O0O.o0o0O0O.C6238eyd3OXAZgV r10) {
        /*
            r9 = this;
            int r0 = r9.o0000OO0
            switch(r0) {
                case 18: goto L_0x0240;
                case 19: goto L_0x01a2;
                case 20: goto L_0x00f7;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L_0x000a:
            boolean r1 = r10.SJowARcXwM()
            r2 = 1
            r3 = 0
            r4 = 4
            if (r1 == 0) goto L_0x005b
            char r1 = r10.eyd3OXAZgV()
            r5 = 32
            if (r1 < r5) goto L_0x0023
            r5 = 63
            if (r1 > r5) goto L_0x0023
            r0.append(r1)
            goto L_0x0031
        L_0x0023:
            r5 = 64
            if (r1 < r5) goto L_0x0056
            r5 = 94
            if (r1 > r5) goto L_0x0056
            int r1 = r1 + -64
            char r1 = (char) r1
            r0.append(r1)
        L_0x0031:
            int r1 = r10.HISPj7KHQ7
            int r1 = r1 + r2
            r10.HISPj7KHQ7 = r1
            int r1 = r0.length()
            if (r1 < r4) goto L_0x000a
            java.lang.String r1 = OooO0oO(r0)
            r10.OooO0oo(r1)
            r0.delete(r3, r4)
            java.lang.String r1 = r10.DxDJysLV5r()
            int r5 = r10.HISPj7KHQ7
            int r1 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.R7N8DF4OVS(r5, r4, r1)
            if (r1 == r4) goto L_0x000a
            r10.OooO0Oo(r3)
            goto L_0x005b
        L_0x0056:
            oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.Wja3o2vx62(r1)
            r10 = 0
            throw r10
        L_0x005b:
            r1 = 31
            r0.append(r1)
            int r1 = r0.length()     // Catch:{ all -> 0x009a }
            if (r1 != 0) goto L_0x006b
        L_0x0066:
            r10.OooO0Oo(r3)
            goto L_0x00ea
        L_0x006b:
            r5 = 2
            if (r1 != r2) goto L_0x00a1
            r10.OooO0o0()     // Catch:{ all -> 0x009a }
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r6 = r10.cWbN6pumKk()     // Catch:{ all -> 0x009a }
            int r6 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r7 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r6 = r6 - r7
            int r7 = r10.R7N8DF4OVS()     // Catch:{ all -> 0x009a }
            if (r7 <= r6) goto L_0x009c
            int r6 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r6 = r6 + r2
            r10.OooO0o(r6)     // Catch:{ all -> 0x009a }
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r6 = r10.cWbN6pumKk()     // Catch:{ all -> 0x009a }
            int r6 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r8 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r6 = r6 - r8
            goto L_0x009c
        L_0x009a:
            r0 = move-exception
            goto L_0x00f3
        L_0x009c:
            if (r7 > r6) goto L_0x00a1
            if (r6 > r5) goto L_0x00a1
            goto L_0x0066
        L_0x00a1:
            if (r1 > r4) goto L_0x00eb
            int r1 = r1 - r2
            java.lang.String r0 = OooO0oO(r0)     // Catch:{ all -> 0x009a }
            boolean r4 = r10.SJowARcXwM()     // Catch:{ all -> 0x009a }
            r4 = r4 ^ r2
            if (r4 == 0) goto L_0x00b2
            if (r1 > r5) goto L_0x00b2
            goto L_0x00b3
        L_0x00b2:
            r2 = r3
        L_0x00b3:
            if (r1 > r5) goto L_0x00da
            int r4 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r4 = r4 + r1
            r10.OooO0o(r4)     // Catch:{ all -> 0x009a }
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r4 = r10.cWbN6pumKk()     // Catch:{ all -> 0x009a }
            int r4 = r4.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r5 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r4 = r4 - r5
            r5 = 3
            if (r4 < r5) goto L_0x00da
            int r2 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x009a }
            int r4 = r0.length()     // Catch:{ all -> 0x009a }
            int r2 = r2 + r4
            r10.OooO0o(r2)     // Catch:{ all -> 0x009a }
            r2 = r3
        L_0x00da:
            if (r2 == 0) goto L_0x00e5
            r10.OooO00o()     // Catch:{ all -> 0x009a }
            int r0 = r10.HISPj7KHQ7     // Catch:{ all -> 0x009a }
            int r0 = r0 - r1
            r10.HISPj7KHQ7 = r0     // Catch:{ all -> 0x009a }
            goto L_0x0066
        L_0x00e5:
            r10.OooO0oo(r0)     // Catch:{ all -> 0x009a }
            goto L_0x0066
        L_0x00ea:
            return
        L_0x00eb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x009a }
            java.lang.String r1 = "Count must not exceed 4"
            r0.<init>(r1)     // Catch:{ all -> 0x009a }
            throw r0     // Catch:{ all -> 0x009a }
        L_0x00f3:
            r10.OooO0Oo(r3)
            throw r0
        L_0x00f7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L_0x00fc:
            boolean r1 = r10.SJowARcXwM()
            if (r1 == 0) goto L_0x019e
            char r1 = r10.eyd3OXAZgV()
            int r2 = r10.HISPj7KHQ7
            r3 = 1
            int r2 = r2 + r3
            r10.HISPj7KHQ7 = r2
            int r1 = r9.OooO0o(r1, r0)
            int r2 = r0.length()
            r4 = 3
            int r2 = r2 / r4
            int r2 = r2 << r3
            int r5 = r10.HISPj7KHQ7()
            int r5 = r5 + r2
            r10.OooO0o(r5)
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r2 = r10.cWbN6pumKk()
            int r2 = r2.HISPj7KHQ7()
            int r2 = r2 - r5
            boolean r5 = r10.SJowARcXwM()
            if (r5 != 0) goto L_0x017f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r0.length()
            int r6 = r6 % r4
            r7 = 2
            if (r6 != r7) goto L_0x0158
            if (r2 < r7) goto L_0x013f
            if (r2 <= r7) goto L_0x0158
        L_0x013f:
            int r6 = r0.length()
            int r1 = r6 - r1
            r0.delete(r1, r6)
            int r1 = r10.HISPj7KHQ7
            int r1 = r1 - r3
            r10.HISPj7KHQ7 = r1
            char r1 = r10.eyd3OXAZgV()
            int r1 = r9.OooO0o(r1, r5)
            r10.OooO00o()
        L_0x0158:
            int r6 = r0.length()
            int r6 = r6 % r4
            if (r6 != r3) goto L_0x019e
            if (r1 > r4) goto L_0x0163
            if (r2 != r3) goto L_0x0165
        L_0x0163:
            if (r1 <= r4) goto L_0x019e
        L_0x0165:
            int r6 = r0.length()
            int r1 = r6 - r1
            r0.delete(r1, r6)
            int r1 = r10.HISPj7KHQ7
            int r1 = r1 - r3
            r10.HISPj7KHQ7 = r1
            char r1 = r10.eyd3OXAZgV()
            int r1 = r9.OooO0o(r1, r5)
            r10.OooO00o()
            goto L_0x0158
        L_0x017f:
            int r1 = r0.length()
            int r1 = r1 % r4
            if (r1 != 0) goto L_0x00fc
            java.lang.String r1 = r10.DxDJysLV5r()
            int r2 = r10.HISPj7KHQ7
            int r3 = r9.OooO0oo()
            int r1 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.R7N8DF4OVS(r2, r3, r1)
            int r2 = r9.OooO0oo()
            if (r1 == r2) goto L_0x00fc
            r1 = 0
            r10.OooO0Oo(r1)
        L_0x019e:
            r9.OooO(r10, r0)
            return
        L_0x01a2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r0.append(r1)
        L_0x01ab:
            boolean r2 = r10.SJowARcXwM()
            r3 = 1
            if (r2 == 0) goto L_0x01ce
            char r2 = r10.eyd3OXAZgV()
            r0.append(r2)
            int r2 = r10.HISPj7KHQ7
            int r2 = r2 + r3
            r10.HISPj7KHQ7 = r2
            java.lang.String r2 = r10.DxDJysLV5r()
            int r4 = r10.HISPj7KHQ7
            r5 = 5
            int r2 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.R7N8DF4OVS(r4, r5, r2)
            if (r2 == r5) goto L_0x01ab
            r10.OooO0Oo(r1)
        L_0x01ce:
            int r2 = r0.length()
            int r2 = r2 - r3
            int r4 = r10.HISPj7KHQ7()
            int r4 = r4 + r2
            int r4 = r4 + r3
            r10.OooO0o(r4)
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r5 = r10.cWbN6pumKk()
            int r5 = r5.HISPj7KHQ7()
            int r5 = r5 - r4
            if (r5 <= 0) goto L_0x01e9
            r4 = r3
            goto L_0x01ea
        L_0x01e9:
            r4 = r1
        L_0x01ea:
            boolean r5 = r10.SJowARcXwM()
            if (r5 != 0) goto L_0x01f2
            if (r4 == 0) goto L_0x020c
        L_0x01f2:
            r4 = 249(0xf9, float:3.49E-43)
            if (r2 > r4) goto L_0x01fb
            char r2 = (char) r2
            r0.setCharAt(r1, r2)
            goto L_0x020c
        L_0x01fb:
            r5 = 1555(0x613, float:2.179E-42)
            if (r2 > r5) goto L_0x0230
            int r5 = r2 / 250
            int r5 = r5 + r4
            char r4 = (char) r5
            r0.setCharAt(r1, r4)
            int r2 = r2 % 250
            char r2 = (char) r2
            r0.insert(r3, r2)
        L_0x020c:
            int r2 = r0.length()
        L_0x0210:
            if (r1 >= r2) goto L_0x022f
            char r4 = r0.charAt(r1)
            int r5 = r10.HISPj7KHQ7()
            int r5 = r5 + r3
            int r5 = r5 * 149
            r6 = 255(0xff, float:3.57E-43)
            int r5 = r5 % r6
            int r5 = r5 + r3
            int r5 = r5 + r4
            if (r5 > r6) goto L_0x0226
        L_0x0224:
            char r4 = (char) r5
            goto L_0x0229
        L_0x0226:
            int r5 = r5 + -256
            goto L_0x0224
        L_0x0229:
            r10.OooO0oO(r4)
            int r1 = r1 + 1
            goto L_0x0210
        L_0x022f:
            return
        L_0x0230:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Message length not in valid ranges: "
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = r0.concat(r1)
            r10.<init>(r0)
            throw r10
        L_0x0240:
            java.lang.String r0 = r10.DxDJysLV5r()
            int r1 = r10.HISPj7KHQ7
            int r2 = r0.length()
            r3 = 0
            if (r1 >= r2) goto L_0x0265
            char r4 = r0.charAt(r1)
            r5 = r3
        L_0x0252:
            boolean r6 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.eyd3OXAZgV(r4)
            if (r6 == 0) goto L_0x0266
            if (r1 >= r2) goto L_0x0266
            int r5 = r5 + 1
            int r1 = r1 + 1
            if (r1 >= r2) goto L_0x0252
            char r4 = r0.charAt(r1)
            goto L_0x0252
        L_0x0265:
            r5 = r3
        L_0x0266:
            r0 = 1
            r1 = 2
            if (r5 < r1) goto L_0x02b6
            java.lang.String r2 = r10.DxDJysLV5r()
            int r3 = r10.HISPj7KHQ7
            char r2 = r2.charAt(r3)
            java.lang.String r3 = r10.DxDJysLV5r()
            int r4 = r10.HISPj7KHQ7
            int r4 = r4 + r0
            char r0 = r3.charAt(r4)
            boolean r3 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.eyd3OXAZgV(r2)
            if (r3 == 0) goto L_0x029f
            boolean r3 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.eyd3OXAZgV(r0)
            if (r3 == 0) goto L_0x029f
            int r2 = r2 + -48
            int r2 = r2 * 10
            int r0 = r0 + -48
            int r0 = r0 + r2
            int r0 = r0 + 130
            char r0 = (char) r0
            r10.OooO0oO(r0)
            int r0 = r10.HISPj7KHQ7
            int r0 = r0 + r1
            r10.HISPj7KHQ7 = r0
            goto L_0x0331
        L_0x029f:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "not digits: "
            r1.<init>(r3)
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r10.<init>(r0)
            throw r10
        L_0x02b6:
            char r2 = r10.eyd3OXAZgV()
            java.lang.String r4 = r10.DxDJysLV5r()
            int r5 = r10.HISPj7KHQ7
            int r3 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.R7N8DF4OVS(r5, r3, r4)
            if (r3 == 0) goto L_0x0310
            if (r3 == r0) goto L_0x0307
            if (r3 == r1) goto L_0x02fe
            r0 = 3
            if (r3 == r0) goto L_0x02f5
            r0 = 4
            if (r3 == r0) goto L_0x02ec
            r0 = 5
            if (r3 != r0) goto L_0x02dc
            r1 = 231(0xe7, float:3.24E-43)
            r10.OooO0oO(r1)
            r10.OooO0Oo(r0)
            goto L_0x0331
        L_0x02dc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "Illegal mode: "
            java.lang.String r1 = java.lang.String.valueOf(r3)
            java.lang.String r0 = r0.concat(r1)
            r10.<init>(r0)
            throw r10
        L_0x02ec:
            r1 = 240(0xf0, float:3.36E-43)
            r10.OooO0oO(r1)
            r10.OooO0Oo(r0)
            goto L_0x0331
        L_0x02f5:
            r1 = 238(0xee, float:3.34E-43)
            r10.OooO0oO(r1)
            r10.OooO0Oo(r0)
            goto L_0x0331
        L_0x02fe:
            r0 = 239(0xef, float:3.35E-43)
            r10.OooO0oO(r0)
            r10.OooO0Oo(r1)
            goto L_0x0331
        L_0x0307:
            r1 = 230(0xe6, float:3.22E-43)
            r10.OooO0oO(r1)
            r10.OooO0Oo(r0)
            goto L_0x0331
        L_0x0310:
            boolean r1 = oOOO0O0O.o0o0O0O.C6232BsUTWEAMAI.DxDJysLV5r(r2)
            if (r1 == 0) goto L_0x0327
            r1 = 235(0xeb, float:3.3E-43)
            r10.OooO0oO(r1)
            int r2 = r2 + -127
            char r1 = (char) r2
            r10.OooO0oO(r1)
            int r1 = r10.HISPj7KHQ7
            int r1 = r1 + r0
            r10.HISPj7KHQ7 = r1
            goto L_0x0331
        L_0x0327:
            int r2 = r2 + r0
            char r1 = (char) r2
            r10.OooO0oO(r1)
            int r1 = r10.HISPj7KHQ7
            int r1 = r1 + r0
            r10.HISPj7KHQ7 = r1
        L_0x0331:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo0.C4456OooO0O0.OooO0o0(oOOO0O0O.o0o0O0O.eyd3OXAZgV):void");
    }

    public int OooO0oo() {
        return 1;
    }

    public boolean OooOoo(Oooo000 oooo000) {
        switch (this.o0000OO0) {
            case 3:
                String str = oooo000.o0000oO0;
                return MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
            default:
                String str2 = oooo000.o0000oO0;
                return MimeTypes.TEXT_VTT.equals(str2) || MimeTypes.TEXT_SSA.equals(str2) || MimeTypes.APPLICATION_TTML.equals(str2) || MimeTypes.APPLICATION_MP4VTT.equals(str2) || MimeTypes.APPLICATION_SUBRIP.equals(str2) || MimeTypes.APPLICATION_TX3G.equals(str2) || MimeTypes.APPLICATION_CEA608.equals(str2) || MimeTypes.APPLICATION_MP4CEA608.equals(str2) || MimeTypes.APPLICATION_CEA708.equals(str2) || MimeTypes.APPLICATION_DVBSUBS.equals(str2) || MimeTypes.APPLICATION_PGS.equals(str2) || "text/x-exoplayer-cues".equals(str2);
        }
    }

    public void R7N8DF4OVS(Throwable th) {
        if (Log.isLoggable("GlideExecutor", 6)) {
            Log.e("GlideExecutor", "Request threw uncaught throwable", th);
        }
    }

    public long SJowARcXwM(C4318OooO0oO oooO0oO) {
        return -1;
    }

    public void Wja3o2vx62(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v47, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v48, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v49, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v50, resolved type: oOOO0O0O.o0o0O0o0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v51, resolved type: oOOO0O0O.o0o0O0o0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v52, resolved type: oOOO0O0O.o0o0O0o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v53, resolved type: oOOO0O0O.o0o0O0o0.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v54, resolved type: oOOO0O0O.o0o00ooo.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v55, resolved type: oOOO0O0O.o0o00ooo.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v56, resolved type: oOOO0O0O.o0o00ooo.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v57, resolved type: oOOO0O0O.o0o00ooo.BsUTWEAMAI} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v58, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v59, resolved type: oOOO0O0O.o0OOoOo0.OooO0O0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public oOOO0O0O.o0o0O00O.C6228Wja3o2vx62 cWbN6pumKk(java.lang.String r20, com.google.zxing.BarcodeFormat r21, java.util.EnumMap r22) {
        /*
            r19 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 5
            r4 = 4
            r5 = 200(0xc8, float:2.8E-43)
            r6 = 0
            r7 = 2
            r8 = 1
            r9 = r19
            int r10 = r9.o0000OO0
            switch(r10) {
                case 14: goto L_0x0399;
                case 15: goto L_0x0014;
                case 16: goto L_0x00bd;
                default: goto L_0x0014;
            }
        L_0x0014:
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.ISO_8859_1
            com.google.zxing.EncodeHintType r4 = com.google.zxing.EncodeHintType.CHARACTER_SET
            boolean r10 = r2.containsKey(r4)
            if (r10 == 0) goto L_0x002a
            java.lang.Object r3 = r2.get(r4)
            java.lang.String r3 = r3.toString()
            java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)
        L_0x002a:
            com.google.zxing.EncodeHintType r4 = com.google.zxing.EncodeHintType.ERROR_CORRECTION
            boolean r10 = r2.containsKey(r4)
            if (r10 == 0) goto L_0x003f
            java.lang.Object r4 = r2.get(r4)
            java.lang.String r4 = r4.toString()
            int r4 = java.lang.Integer.parseInt(r4)
            goto L_0x0041
        L_0x003f:
            r4 = 33
        L_0x0041:
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.AZTEC_LAYERS
            boolean r11 = r2.containsKey(r10)
            if (r11 == 0) goto L_0x0056
            java.lang.Object r2 = r2.get(r10)
            java.lang.String r2 = r2.toString()
            int r2 = java.lang.Integer.parseInt(r2)
            goto L_0x0057
        L_0x0056:
            r2 = r6
        L_0x0057:
            com.google.zxing.BarcodeFormat r10 = com.google.zxing.BarcodeFormat.AZTEC
            if (r1 != r10) goto L_0x00ad
            byte[] r0 = r0.getBytes(r3)
            oOOO0O0O.o0o0O00.HISPj7KHQ7 r0 = oOOO0O0O.o0o0O00.C6226eyd3OXAZgV.Wja3o2vx62(r4, r2, r0)
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r0 = r0.HISPj7KHQ7()
            if (r0 == 0) goto L_0x00a7
            int r1 = r0.BsUTWEAMAI()
            int r2 = r0.DxDJysLV5r()
            int r3 = java.lang.Math.max(r5, r1)
            int r4 = java.lang.Math.max(r5, r2)
            int r5 = r3 / r1
            int r10 = r4 / r2
            int r5 = java.lang.Math.min(r5, r10)
            int r10 = r1 * r5
            int r10 = r3 - r10
            int r10 = r10 / r7
            int r11 = r2 * r5
            int r11 = r4 - r11
            int r11 = r11 / r7
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r7 = new oOOO0O0O.o0o0O00O.Wja3o2vx62
            r7.<init>(r3, r4)
            r3 = r6
        L_0x0091:
            if (r3 >= r2) goto L_0x00a6
            r4 = r6
            r12 = r10
        L_0x0095:
            if (r4 >= r1) goto L_0x00a3
            boolean r13 = r0.eyd3OXAZgV(r4, r3)
            if (r13 == 0) goto L_0x00a0
            r7.cWbN6pumKk(r12, r11, r5, r5)
        L_0x00a0:
            int r4 = r4 + r8
            int r12 = r12 + r5
            goto L_0x0095
        L_0x00a3:
            int r3 = r3 + r8
            int r11 = r11 + r5
            goto L_0x0091
        L_0x00a6:
            return r7
        L_0x00a7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x00ad:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r21)
            java.lang.String r2 = "Can only encode AZTEC, but got "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x00bd:
            boolean r10 = r20.isEmpty()
            if (r10 != 0) goto L_0x0391
            com.google.zxing.BarcodeFormat r10 = com.google.zxing.BarcodeFormat.DATA_MATRIX
            if (r1 != r10) goto L_0x0381
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r1 = com.google.zxing.datamatrix.encoder.SymbolShapeHint.FORCE_NONE
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.DATA_MATRIX_SHAPE
            java.lang.Object r10 = r2.get(r10)
            com.google.zxing.datamatrix.encoder.SymbolShapeHint r10 = (com.google.zxing.datamatrix.encoder.SymbolShapeHint) r10
            if (r10 == 0) goto L_0x00d4
            r1 = r10
        L_0x00d4:
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.MIN_SIZE
            java.lang.Object r10 = r2.get(r10)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r10)
            com.google.zxing.EncodeHintType r10 = com.google.zxing.EncodeHintType.MAX_SIZE
            java.lang.Object r2 = r2.get(r10)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOo00(r2)
            oOOO0O0O.o0OOoOo0.OooO0O0 r2 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r10 = 18
            r2.<init>(r10)
            oOOO0O0O.o0OOoOo0.OooO0O0 r10 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r11 = 20
            r10.<init>(r11)
            oOOO0O0O.o0o0O0O.cWbN6pumKk r11 = new oOOO0O0O.o0o0O0O.cWbN6pumKk
            r11.<init>(r6)
            oOOO0O0O.o0o0O0O.cWbN6pumKk r12 = new oOOO0O0O.o0o0O0O.cWbN6pumKk
            r12.<init>(r8)
            oOOO0O0O.o0OOoOo0.OooO0O0 r13 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r14 = 21
            r13.<init>(r14)
            oOOO0O0O.o0OOoOo0.OooO0O0 r14 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r15 = 19
            r14.<init>(r15)
            r15 = 6
            oOOO0O0O.o0OOoOo0.OooO0O0[] r15 = new oOOO0O0O.o0OOoOo0.C4456OooO0O0[r15]
            r15[r6] = r2
            r15[r8] = r10
            r15[r7] = r11
            r2 = 3
            r15[r2] = r12
            r15[r4] = r13
            r15[r3] = r14
            oOOO0O0O.o0o0O0O.eyd3OXAZgV r2 = new oOOO0O0O.o0o0O0O.eyd3OXAZgV
            r2.<init>(r0)
            r2.OooO0OO(r1)
            java.lang.String r10 = "[)>\u001e05\u001d"
            boolean r10 = r0.startsWith(r10)
            java.lang.String r11 = "\u001e\u0004"
            if (r10 == 0) goto L_0x0143
            boolean r10 = r0.endsWith(r11)
            if (r10 == 0) goto L_0x0143
            r0 = 236(0xec, float:3.31E-43)
            r2.OooO0oO(r0)
            r2.OooO0O0()
            int r0 = r2.HISPj7KHQ7
            int r0 = r0 + 7
            r2.HISPj7KHQ7 = r0
            goto L_0x015f
        L_0x0143:
            java.lang.String r10 = "[)>\u001e06\u001d"
            boolean r10 = r0.startsWith(r10)
            if (r10 == 0) goto L_0x015f
            boolean r0 = r0.endsWith(r11)
            if (r0 == 0) goto L_0x015f
            r0 = 237(0xed, float:3.32E-43)
            r2.OooO0oO(r0)
            r2.OooO0O0()
            int r0 = r2.HISPj7KHQ7
            int r0 = r0 + 7
            r2.HISPj7KHQ7 = r0
        L_0x015f:
            r0 = r6
        L_0x0160:
            boolean r10 = r2.SJowARcXwM()
            if (r10 == 0) goto L_0x0179
            r10 = r15[r0]
            r10.OooO0o0(r2)
            int r10 = r2.BsUTWEAMAI()
            if (r10 < 0) goto L_0x0160
            int r0 = r2.BsUTWEAMAI()
            r2.OyIbF7L6XB()
            goto L_0x0160
        L_0x0179:
            int r10 = r2.HISPj7KHQ7()
            r2.OooO0o0()
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r11 = r2.cWbN6pumKk()
            int r11 = r11.HISPj7KHQ7()
            r12 = 254(0xfe, float:3.56E-43)
            if (r10 >= r11) goto L_0x0195
            if (r0 == 0) goto L_0x0195
            if (r0 == r3) goto L_0x0195
            if (r0 == r4) goto L_0x0195
            r2.OooO0oO(r12)
        L_0x0195:
            java.lang.StringBuilder r0 = r2.Wja3o2vx62()
            int r3 = r0.length()
            if (r3 >= r11) goto L_0x01a4
            r3 = 129(0x81, float:1.81E-43)
            r0.append(r3)
        L_0x01a4:
            int r3 = r0.length()
            if (r3 >= r11) goto L_0x01bf
            int r3 = r0.length()
            int r3 = r3 + r8
            int r3 = r3 * 149
            int r3 = r3 % 253
            int r4 = r3 + 130
            if (r4 > r12) goto L_0x01b8
            goto L_0x01ba
        L_0x01b8:
            int r4 = r3 + -124
        L_0x01ba:
            char r3 = (char) r4
            r0.append(r3)
            goto L_0x01a4
        L_0x01bf:
            java.lang.StringBuilder r0 = r2.Wja3o2vx62()
            java.lang.String r0 = r0.toString()
            int r2 = r0.length()
            oOOO0O0O.o0o0O0O.R7N8DF4OVS r1 = oOOO0O0O.o0o0O0O.C6235R7N8DF4OVS.SJowARcXwM(r2, r1)
            int r2 = oOOO0O0O.o0o0O0O.C6233DxDJysLV5r.HISPj7KHQ7
            int r2 = r0.length()
            int r3 = r1.HISPj7KHQ7()
            if (r2 != r3) goto L_0x0379
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r1.HISPj7KHQ7()
            int r4 = r1.eyd3OXAZgV()
            int r4 = r4 + r3
            r2.<init>(r4)
            r2.append(r0)
            int r3 = r1.R7N8DF4OVS()
            if (r3 != r8) goto L_0x01ff
            int r3 = r1.eyd3OXAZgV()
            java.lang.String r0 = oOOO0O0O.o0o0O0O.C6233DxDJysLV5r.HISPj7KHQ7(r3, r0)
            r2.append(r0)
            goto L_0x026b
        L_0x01ff:
            int r4 = r2.capacity()
            r2.setLength(r4)
            int[] r4 = new int[r3]
            int[] r10 = new int[r3]
            int[] r11 = new int[r3]
            r12 = r6
        L_0x020d:
            if (r12 >= r3) goto L_0x022c
            int r13 = r12 + 1
            int r14 = r1.Wja3o2vx62(r13)
            r4[r12] = r14
            int r14 = r1.DxDJysLV5r()
            r10[r12] = r14
            r11[r12] = r6
            if (r12 <= 0) goto L_0x022a
            int r14 = r12 + -1
            r14 = r11[r14]
            r15 = r4[r12]
            int r14 = r14 + r15
            r11[r12] = r14
        L_0x022a:
            r12 = r13
            goto L_0x020d
        L_0x022c:
            r11 = r6
        L_0x022d:
            if (r11 >= r3) goto L_0x026b
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r13 = r4[r11]
            r12.<init>(r13)
            r13 = r11
        L_0x0237:
            int r14 = r1.HISPj7KHQ7()
            if (r13 >= r14) goto L_0x0246
            char r14 = r0.charAt(r13)
            r12.append(r14)
            int r13 = r13 + r3
            goto L_0x0237
        L_0x0246:
            java.lang.String r12 = r12.toString()
            r13 = r10[r11]
            java.lang.String r12 = oOOO0O0O.o0o0O0O.C6233DxDJysLV5r.HISPj7KHQ7(r13, r12)
            r14 = r6
            r13 = r11
        L_0x0252:
            r15 = r10[r11]
            int r15 = r15 * r3
            if (r13 >= r15) goto L_0x0269
            int r15 = r1.HISPj7KHQ7()
            int r15 = r15 + r13
            int r16 = r14 + 1
            char r14 = r12.charAt(r14)
            r2.setCharAt(r15, r14)
            int r13 = r13 + r3
            r14 = r16
            goto L_0x0252
        L_0x0269:
            int r11 = r11 + r8
            goto L_0x022d
        L_0x026b:
            java.lang.String r0 = r2.toString()
            oOOO0O0O.o0o0O0O.Wja3o2vx62 r2 = new oOOO0O0O.o0o0O0O.Wja3o2vx62
            int r3 = r1.BsUTWEAMAI()
            int r4 = r1.HISPj7KHQ7
            int r3 = r3 * r4
            int r10 = r1.cWbN6pumKk()
            int r11 = r1.Wja3o2vx62
            int r10 = r10 * r11
            r2.<init>(r0, r3, r10)
            r2.eyd3OXAZgV()
            int r0 = r1.BsUTWEAMAI()
            int r0 = r0 * r4
            int r3 = r1.cWbN6pumKk()
            int r3 = r3 * r11
            oOOO0O0O.o0ooo.Wja3o2vx62 r10 = new oOOO0O0O.o0ooo.Wja3o2vx62
            int r12 = r1.BsUTWEAMAI()
            int r12 = r12 * r4
            int r13 = r1.BsUTWEAMAI()
            int r13 = r13 << r8
            int r12 = r12 + r13
            int r13 = r1.cWbN6pumKk()
            int r13 = r13 * r11
            int r14 = r1.cWbN6pumKk()
            int r14 = r14 << r8
            int r13 = r13 + r14
            r10.<init>(r12, r13)
            r12 = r6
            r13 = r12
        L_0x02ac:
            if (r12 >= r3) goto L_0x032a
            int r14 = r12 % r11
            if (r14 != 0) goto L_0x02d3
            r15 = r6
        L_0x02b3:
            int r17 = r1.BsUTWEAMAI()
            int r17 = r17 * r4
            int r18 = r1.BsUTWEAMAI()
            int r18 = r18 << 1
            int r5 = r17 + r18
            if (r15 >= r5) goto L_0x02d2
            int r5 = r15 % 2
            if (r5 != 0) goto L_0x02c9
            r5 = r8
            goto L_0x02ca
        L_0x02c9:
            r5 = 0
        L_0x02ca:
            r10.cWbN6pumKk(r6, r13, r5)
            int r6 = r6 + r8
            int r15 = r15 + r8
            r5 = 200(0xc8, float:2.8E-43)
            goto L_0x02b3
        L_0x02d2:
            int r13 = r13 + r8
        L_0x02d3:
            r5 = 0
            r6 = 0
        L_0x02d5:
            if (r5 >= r0) goto L_0x0301
            int r15 = r5 % r4
            if (r15 != 0) goto L_0x02df
            r10.cWbN6pumKk(r6, r13, r8)
            int r6 = r6 + r8
        L_0x02df:
            boolean r7 = r2.HISPj7KHQ7(r5, r12)
            r10.cWbN6pumKk(r6, r13, r7)
            int r7 = r6 + 1
            r20 = r0
            int r0 = r4 + -1
            if (r15 != r0) goto L_0x02fb
            r0 = 2
            int r15 = r12 % 2
            if (r15 != 0) goto L_0x02f5
            r15 = r8
            goto L_0x02f6
        L_0x02f5:
            r15 = 0
        L_0x02f6:
            r10.cWbN6pumKk(r7, r13, r15)
            int r6 = r6 + r0
            goto L_0x02fc
        L_0x02fb:
            r6 = r7
        L_0x02fc:
            int r5 = r5 + r8
            r0 = r20
            r7 = 2
            goto L_0x02d5
        L_0x0301:
            r20 = r0
            int r0 = r13 + 1
            int r5 = r11 + -1
            if (r14 != r5) goto L_0x0321
            r5 = 0
            r6 = 0
        L_0x030b:
            int r7 = r1.BsUTWEAMAI()
            int r7 = r7 * r4
            int r14 = r1.BsUTWEAMAI()
            int r14 = r14 << r8
            int r7 = r7 + r14
            if (r5 >= r7) goto L_0x031e
            r10.cWbN6pumKk(r6, r0, r8)
            int r6 = r6 + r8
            int r5 = r5 + r8
            goto L_0x030b
        L_0x031e:
            r5 = 2
            int r13 = r13 + r5
            goto L_0x0322
        L_0x0321:
            r13 = r0
        L_0x0322:
            int r12 = r12 + r8
            r0 = r20
            r5 = 200(0xc8, float:2.8E-43)
            r6 = 0
            r7 = 2
            goto L_0x02ac
        L_0x032a:
            int r0 = r10.BsUTWEAMAI()
            int r1 = r10.DxDJysLV5r()
            r2 = 200(0xc8, float:2.8E-43)
            int r3 = java.lang.Math.max(r2, r0)
            int r4 = java.lang.Math.max(r2, r1)
            int r5 = r3 / r0
            int r6 = r4 / r1
            int r5 = java.lang.Math.min(r5, r6)
            int r6 = r0 * r5
            int r3 = r3 - r6
            r6 = 2
            int r3 = r3 / r6
            int r7 = r1 * r5
            int r4 = r4 - r7
            int r4 = r4 / r6
            if (r2 < r1) goto L_0x0358
            if (r2 >= r0) goto L_0x0352
            goto L_0x0358
        L_0x0352:
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r6 = new oOOO0O0O.o0o0O00O.Wja3o2vx62
            r6.<init>(r2, r2)
            goto L_0x035f
        L_0x0358:
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r6 = new oOOO0O0O.o0o0O00O.Wja3o2vx62
            r6.<init>(r0, r1)
            r3 = 0
            r4 = 0
        L_0x035f:
            r6.HISPj7KHQ7()
            r2 = 0
        L_0x0363:
            if (r2 >= r1) goto L_0x0378
            r11 = r3
            r7 = 0
        L_0x0367:
            if (r7 >= r0) goto L_0x0375
            byte r12 = r10.Wja3o2vx62(r7, r2)
            if (r12 != r8) goto L_0x0372
            r6.cWbN6pumKk(r11, r4, r5, r5)
        L_0x0372:
            int r7 = r7 + r8
            int r11 = r11 + r5
            goto L_0x0367
        L_0x0375:
            int r2 = r2 + r8
            int r4 = r4 + r5
            goto L_0x0363
        L_0x0378:
            return r6
        L_0x0379:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The number of codewords does not match the selected symbol"
            r0.<init>(r1)
            throw r0
        L_0x0381:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r21)
            java.lang.String r2 = "Can only encode DATA_MATRIX, but got "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x0391:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Found empty contents"
            r0.<init>(r1)
            throw r0
        L_0x0399:
            int[] r3 = oOOO0O0O.o0o00ooo.C6202Wja3o2vx62.HISPj7KHQ7
            int r4 = r21.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L_0x0401;
                case 2: goto L_0x03fb;
                case 3: goto L_0x03f5;
                case 4: goto L_0x03ef;
                case 5: goto L_0x03e9;
                case 6: goto L_0x03e2;
                case 7: goto L_0x03dc;
                case 8: goto L_0x03d6;
                case 9: goto L_0x03d0;
                case 10: goto L_0x03ca;
                case 11: goto L_0x03c4;
                case 12: goto L_0x03bc;
                case 13: goto L_0x03b4;
                default: goto L_0x03a4;
            }
        L_0x03a4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = java.lang.String.valueOf(r21)
            java.lang.String r2 = "No encoder available for format "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x03b4:
            oOOO0O0O.o0OOoOo0.OooO0O0 r3 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r4 = 17
            r3.<init>(r4)
            goto L_0x0406
        L_0x03bc:
            oOOO0O0O.o0OOoOo0.OooO0O0 r3 = new oOOO0O0O.o0OOoOo0.OooO0O0
            r4 = 16
            r3.<init>(r4)
            goto L_0x0406
        L_0x03c4:
            oOOO0O0O.o0o0O0o0.Wja3o2vx62 r3 = new oOOO0O0O.o0o0O0o0.Wja3o2vx62
            r3.<init>()
            goto L_0x0406
        L_0x03ca:
            oOOO0O0O.o0o0O0o.HISPj7KHQ7 r3 = new oOOO0O0O.o0o0O0o.HISPj7KHQ7
            r3.<init>()
            goto L_0x0406
        L_0x03d0:
            oOOO0O0O.o0o0O0o0.OooO00o r3 = new oOOO0O0O.o0o0O0o0.OooO00o
            r3.<init>()
            goto L_0x0406
        L_0x03d6:
            com.google.zxing.oned.HISPj7KHQ7 r3 = new com.google.zxing.oned.HISPj7KHQ7
            r3.<init>()
            goto L_0x0406
        L_0x03dc:
            oOOO0O0O.o0o0O0o0.BsUTWEAMAI r3 = new oOOO0O0O.o0o0O0o0.BsUTWEAMAI
            r3.<init>(r8)
            goto L_0x0406
        L_0x03e2:
            oOOO0O0O.o0o0O0o0.BsUTWEAMAI r3 = new oOOO0O0O.o0o0O0o0.BsUTWEAMAI
            r4 = 0
            r3.<init>(r4)
            goto L_0x0406
        L_0x03e9:
            oOOO0O0O.o0o0O0oo.HISPj7KHQ7 r3 = new oOOO0O0O.o0o0O0oo.HISPj7KHQ7
            r3.<init>()
            goto L_0x0406
        L_0x03ef:
            oOOO0O0O.o0o0O0o0.OooO0O0 r3 = new oOOO0O0O.o0o0O0o0.OooO0O0
            r3.<init>()
            goto L_0x0406
        L_0x03f5:
            oOOO0O0O.o0o0O0o0.SJowARcXwM r3 = new oOOO0O0O.o0o0O0o0.SJowARcXwM
            r3.<init>()
            goto L_0x0406
        L_0x03fb:
            oOOO0O0O.o0o0O0o0.OooO0o r3 = new oOOO0O0O.o0o0O0o0.OooO0o
            r3.<init>()
            goto L_0x0406
        L_0x0401:
            oOOO0O0O.o0o0O0o0.OyIbF7L6XB r3 = new oOOO0O0O.o0o0O0o0.OyIbF7L6XB
            r3.<init>()
        L_0x0406:
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r0 = r3.cWbN6pumKk(r0, r1, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo0.C4456OooO0O0.cWbN6pumKk(java.lang.String, com.google.zxing.BarcodeFormat, java.util.EnumMap):oOOO0O0O.o0o0O00O.Wja3o2vx62");
    }

    public C4333OooOo0O createSeekMap() {
        return new C4331OooOo0(C.TIME_UNSET);
    }

    public boolean eyd3OXAZgV(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public int getCodecCount() {
        return MediaCodecList.getCodecCount();
    }

    public MediaCodecInfo getCodecInfoAt(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    public boolean isReady() {
        return true;
    }

    public void maybeThrowError() {
    }

    public void onAdClick() {
    }

    public void onAdDisable() {
        int i = this.o0000OO0;
    }

    public void onAdDismissed() {
    }

    public void onAdException() {
        int i = this.o0000OO0;
    }

    public void onAdFailToLoad() {
        int i = this.o0000OO0;
    }

    public void onAdFailToShow() {
    }

    public void onAdFree() {
        int i = this.o0000OO0;
    }

    public void onAdImpression() {
    }

    public void onAdLoad() {
        int i = this.o0000OO0;
    }

    public void onAdNoIDFound() {
        int i = this.o0000OO0;
    }

    public void onAdNoInternet() {
        int i = this.o0000OO0;
    }

    public void onAdShow() {
    }

    public boolean secureDecodersExplicit() {
        return false;
    }

    public int skipData(long j) {
        return 0;
    }

    public void startSeek(long j) {
    }

    public C4456OooO0O0(R7N8DF4OVS r7n8df4ovs, R7N8DF4OVS r7n8df4ovs2) {
        this.o0000OO0 = 8;
        r7n8df4ovs.getClass();
        r7n8df4ovs2.getClass();
        if (0.0f > 0.0f) {
            throw new IllegalArgumentException();
        }
    }
}
