package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class zzay {
    public static final /* synthetic */ int zza = 0;
    private static final ArrayList zzb = new ArrayList();
    private static final Pattern zzc = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zza(java.lang.String r7, @androidx.annotation.Nullable java.lang.String r8) {
        /*
            int r0 = r7.hashCode()
            r1 = 6
            r2 = 5
            r3 = 9
            r4 = 7
            r5 = 8
            r6 = 0
            switch(r0) {
                case -2123537834: goto L_0x0084;
                case -1365340241: goto L_0x007a;
                case -1095064472: goto L_0x0070;
                case -53558318: goto L_0x0066;
                case 187078296: goto L_0x005c;
                case 187078297: goto L_0x0052;
                case 550520934: goto L_0x0048;
                case 1504578661: goto L_0x003e;
                case 1504831518: goto L_0x0034;
                case 1504891608: goto L_0x0028;
                case 1505942594: goto L_0x001d;
                case 1556697186: goto L_0x0011;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x008e
        L_0x0011:
            java.lang.String r0 = "audio/true-hd"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 10
            goto L_0x008f
        L_0x001d:
            java.lang.String r0 = "audio/vnd.dts.hd"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r4
            goto L_0x008f
        L_0x0028:
            java.lang.String r0 = "audio/opus"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 11
            goto L_0x008f
        L_0x0034:
            java.lang.String r0 = "audio/mpeg"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r6
            goto L_0x008f
        L_0x003e:
            java.lang.String r0 = "audio/eac3"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 3
            goto L_0x008f
        L_0x0048:
            java.lang.String r0 = "audio/vnd.dts.uhd;profile=p2"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r3
            goto L_0x008f
        L_0x0052:
            java.lang.String r0 = "audio/ac4"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r2
            goto L_0x008f
        L_0x005c:
            java.lang.String r0 = "audio/ac3"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 2
            goto L_0x008f
        L_0x0066:
            java.lang.String r0 = "audio/mp4a-latm"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 1
            goto L_0x008f
        L_0x0070:
            java.lang.String r0 = "audio/vnd.dts"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r1
            goto L_0x008f
        L_0x007a:
            java.lang.String r0 = "audio/vnd.dts.hd;profile=lbr"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = r5
            goto L_0x008f
        L_0x0084:
            java.lang.String r0 = "audio/eac3-joc"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x008e
            r7 = 4
            goto L_0x008f
        L_0x008e:
            r7 = -1
        L_0x008f:
            switch(r7) {
                case 0: goto L_0x00b5;
                case 1: goto L_0x00a6;
                case 2: goto L_0x00a5;
                case 3: goto L_0x00a4;
                case 4: goto L_0x00a1;
                case 5: goto L_0x009e;
                case 6: goto L_0x009d;
                case 7: goto L_0x009c;
                case 8: goto L_0x009c;
                case 9: goto L_0x0099;
                case 10: goto L_0x0096;
                case 11: goto L_0x0093;
                default: goto L_0x0092;
            }
        L_0x0092:
            return r6
        L_0x0093:
            r7 = 20
            return r7
        L_0x0096:
            r7 = 14
            return r7
        L_0x0099:
            r7 = 30
            return r7
        L_0x009c:
            return r5
        L_0x009d:
            return r4
        L_0x009e:
            r7 = 17
            return r7
        L_0x00a1:
            r7 = 18
            return r7
        L_0x00a4:
            return r1
        L_0x00a5:
            return r2
        L_0x00a6:
            if (r8 != 0) goto L_0x00a9
            return r6
        L_0x00a9:
            com.google.android.gms.internal.ads.zzax r7 = zzc(r8)
            if (r7 != 0) goto L_0x00b0
            return r6
        L_0x00b0:
            int r7 = r7.zza()
            return r7
        L_0x00b5:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzay.zza(java.lang.String, java.lang.String):int");
    }

    public static int zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (zzh(str)) {
            return 1;
        }
        if (zzj(str)) {
            return 2;
        }
        if ("text".equals(zzk(str)) || "application/x-media3-cues".equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str)) {
            return 3;
        }
        if (zzi(str)) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        ArrayList arrayList = zzb;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String str2 = ((zzaw) arrayList.get(i)).zza;
            if (str.equals((Object) null)) {
                return 0;
            }
        }
        return -1;
    }

    @Nullable
    public static zzax zzc(String str) {
        Matcher matcher = zzc.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new zzax(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Nullable
    public static String zzd(int i) {
        if (i == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i == 33) {
            return MimeTypes.VIDEO_H264;
        }
        if (i == 35) {
            return MimeTypes.VIDEO_H265;
        }
        if (i == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i == 221) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (i == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i) {
            case R.styleable.AppCompatTheme_textAppearanceLargePopupMenu:
            case R.styleable.AppCompatTheme_textAppearanceListItem:
            case R.styleable.AppCompatTheme_textAppearanceListItemSecondary:
            case R.styleable.AppCompatTheme_textAppearanceListItemSmall:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case 103:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String zze(java.lang.String r1) {
        /*
            if (r1 != 0) goto L_0x0004
            r1 = 0
            return r1
        L_0x0004:
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfuv.zza(r1)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1833600100: goto L_0x004c;
                case -1007807498: goto L_0x0042;
                case -979095690: goto L_0x0038;
                case -586683234: goto L_0x002e;
                case -432836268: goto L_0x0024;
                case -432836267: goto L_0x001a;
                case 187090231: goto L_0x0010;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x0056
        L_0x0010:
            java.lang.String r0 = "audio/mp3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 2
            goto L_0x0057
        L_0x001a:
            java.lang.String r0 = "audio/mpeg-l2"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 6
            goto L_0x0057
        L_0x0024:
            java.lang.String r0 = "audio/mpeg-l1"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 5
            goto L_0x0057
        L_0x002e:
            java.lang.String r0 = "audio/x-wav"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 3
            goto L_0x0057
        L_0x0038:
            java.lang.String r0 = "application/x-mpegurl"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 4
            goto L_0x0057
        L_0x0042:
            java.lang.String r0 = "audio/x-flac"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 1
            goto L_0x0057
        L_0x004c:
            java.lang.String r0 = "video/x-mvhevc"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0056
            r0 = 0
            goto L_0x0057
        L_0x0056:
            r0 = -1
        L_0x0057:
            switch(r0) {
                case 0: goto L_0x006d;
                case 1: goto L_0x006a;
                case 2: goto L_0x0067;
                case 3: goto L_0x0064;
                case 4: goto L_0x0061;
                case 5: goto L_0x005e;
                case 6: goto L_0x005b;
                default: goto L_0x005a;
            }
        L_0x005a:
            return r1
        L_0x005b:
            java.lang.String r1 = "audio/mpeg-L2"
            return r1
        L_0x005e:
            java.lang.String r1 = "audio/mpeg-L1"
            return r1
        L_0x0061:
            java.lang.String r1 = "application/x-mpegURL"
            return r1
        L_0x0064:
            java.lang.String r1 = "audio/wav"
            return r1
        L_0x0067:
            java.lang.String r1 = "audio/mpeg"
            return r1
        L_0x006a:
            java.lang.String r1 = "audio/flac"
            return r1
        L_0x006d:
            java.lang.String r1 = "video/mv-hevc"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzay.zze(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0090, code lost:
        r3 = (r3 = zzc(r4)).zza();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean zzf(@androidx.annotation.Nullable java.lang.String r3, @androidx.annotation.Nullable java.lang.String r4) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r3.hashCode()
            r2 = 1
            switch(r1) {
                case -2123537834: goto L_0x0076;
                case -432837260: goto L_0x006c;
                case -432837259: goto L_0x0062;
                case -53558318: goto L_0x0057;
                case 187078296: goto L_0x004d;
                case 187094639: goto L_0x0043;
                case 1504578661: goto L_0x0038;
                case 1504619009: goto L_0x002e;
                case 1504831518: goto L_0x0024;
                case 1903231877: goto L_0x0019;
                case 1903589369: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            goto L_0x0081
        L_0x000e:
            java.lang.String r1 = "audio/g711-mlaw"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 5
            goto L_0x0082
        L_0x0019:
            java.lang.String r1 = "audio/g711-alaw"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 4
            goto L_0x0082
        L_0x0024:
            java.lang.String r1 = "audio/mpeg"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = r0
            goto L_0x0082
        L_0x002e:
            java.lang.String r1 = "audio/flac"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 6
            goto L_0x0082
        L_0x0038:
            java.lang.String r1 = "audio/eac3"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 8
            goto L_0x0082
        L_0x0043:
            java.lang.String r1 = "audio/raw"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 3
            goto L_0x0082
        L_0x004d:
            java.lang.String r1 = "audio/ac3"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 7
            goto L_0x0082
        L_0x0057:
            java.lang.String r1 = "audio/mp4a-latm"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 10
            goto L_0x0082
        L_0x0062:
            java.lang.String r1 = "audio/mpeg-L2"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 2
            goto L_0x0082
        L_0x006c:
            java.lang.String r1 = "audio/mpeg-L1"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = r2
            goto L_0x0082
        L_0x0076:
            java.lang.String r1 = "audio/eac3-joc"
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0081
            r3 = 9
            goto L_0x0082
        L_0x0081:
            r3 = -1
        L_0x0082:
            switch(r3) {
                case 0: goto L_0x009c;
                case 1: goto L_0x009c;
                case 2: goto L_0x009c;
                case 3: goto L_0x009c;
                case 4: goto L_0x009c;
                case 5: goto L_0x009c;
                case 6: goto L_0x009c;
                case 7: goto L_0x009c;
                case 8: goto L_0x009c;
                case 9: goto L_0x009c;
                case 10: goto L_0x0086;
                default: goto L_0x0085;
            }
        L_0x0085:
            return r0
        L_0x0086:
            if (r4 != 0) goto L_0x0089
            return r0
        L_0x0089:
            com.google.android.gms.internal.ads.zzax r3 = zzc(r4)
            if (r3 != 0) goto L_0x0090
            return r0
        L_0x0090:
            int r3 = r3.zza()
            if (r3 == 0) goto L_0x009b
            r4 = 16
            if (r3 == r4) goto L_0x009b
            return r2
        L_0x009b:
            return r0
        L_0x009c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzay.zzf(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:121:0x01f2  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0200 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean zzg(@androidx.annotation.Nullable java.lang.String r12, java.lang.String r13) {
        /*
            r0 = 1
            r1 = 0
            r2 = 0
            if (r12 == 0) goto L_0x020d
            java.lang.String r3 = com.google.android.gms.internal.ads.zzex.zza
            boolean r3 = android.text.TextUtils.isEmpty(r12)
            if (r3 == 0) goto L_0x0010
            java.lang.String[] r12 = new java.lang.String[r1]
            goto L_0x001b
        L_0x0010:
            java.lang.String r12 = r12.trim()
            java.lang.String r3 = "(\\s*,\\s*)"
            r4 = -1
            java.lang.String[] r12 = r12.split(r3, r4)
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            int r4 = r12.length
            r5 = r1
        L_0x0022:
            if (r5 >= r4) goto L_0x0203
            r6 = r12[r5]
            if (r6 != 0) goto L_0x002b
        L_0x0028:
            r7 = r2
            goto L_0x01ec
        L_0x002b:
            java.lang.String r7 = r6.trim()
            java.lang.String r7 = com.google.android.gms.internal.ads.zzfuv.zza(r7)
            java.lang.String r8 = "avc1"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01ea
            java.lang.String r8 = "avc3"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0045
            goto L_0x01ea
        L_0x0045:
            java.lang.String r8 = "hev1"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01e7
            java.lang.String r8 = "hvc1"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0057
            goto L_0x01e7
        L_0x0057:
            java.lang.String r8 = "dvav"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01e4
            java.lang.String r8 = "dva1"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01e4
            java.lang.String r8 = "dvhe"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01e4
            java.lang.String r8 = "dvh1"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0079
            goto L_0x01e4
        L_0x0079:
            java.lang.String r8 = "av01"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0085
            java.lang.String r7 = "video/av01"
            goto L_0x01ec
        L_0x0085:
            java.lang.String r8 = "vp9"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01e1
            java.lang.String r8 = "vp09"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0097
            goto L_0x01e1
        L_0x0097:
            java.lang.String r8 = "vp8"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01de
            java.lang.String r8 = "vp08"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00a9
            goto L_0x01de
        L_0x00a9:
            java.lang.String r8 = "mp4a"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00cd
            java.lang.String r8 = "mp4a."
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00c6
            com.google.android.gms.internal.ads.zzax r7 = zzc(r7)
            if (r7 == 0) goto L_0x00c6
            int r7 = r7.zza
            java.lang.String r7 = zzd(r7)
            goto L_0x00c7
        L_0x00c6:
            r7 = r2
        L_0x00c7:
            if (r7 != 0) goto L_0x01ec
            java.lang.String r7 = "audio/mp4a-latm"
            goto L_0x01ec
        L_0x00cd:
            java.lang.String r8 = "mha1"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00d9
            java.lang.String r7 = "audio/mha1"
            goto L_0x01ec
        L_0x00d9:
            java.lang.String r8 = "mhm1"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00e5
            java.lang.String r7 = "audio/mhm1"
            goto L_0x01ec
        L_0x00e5:
            java.lang.String r8 = "ac-3"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01db
            java.lang.String r8 = "dac3"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x00f7
            goto L_0x01db
        L_0x00f7:
            java.lang.String r8 = "ec-3"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01d8
            java.lang.String r8 = "dec3"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0109
            goto L_0x01d8
        L_0x0109:
            java.lang.String r8 = "ec+3"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0115
            java.lang.String r7 = "audio/eac3-joc"
            goto L_0x01ec
        L_0x0115:
            java.lang.String r8 = "ac-4"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01d5
            java.lang.String r8 = "dac4"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0127
            goto L_0x01d5
        L_0x0127:
            java.lang.String r8 = "dtsc"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0133
            java.lang.String r7 = "audio/vnd.dts"
            goto L_0x01ec
        L_0x0133:
            java.lang.String r8 = "dtse"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x013f
            java.lang.String r7 = "audio/vnd.dts.hd;profile=lbr"
            goto L_0x01ec
        L_0x013f:
            java.lang.String r8 = "dtsh"
            boolean r8 = r7.startsWith(r8)
            if (r8 != 0) goto L_0x01d2
            java.lang.String r8 = "dtsl"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0151
            goto L_0x01d2
        L_0x0151:
            java.lang.String r8 = "dtsx"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x015d
            java.lang.String r7 = "audio/vnd.dts.uhd;profile=p2"
            goto L_0x01ec
        L_0x015d:
            java.lang.String r8 = "opus"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0169
            java.lang.String r7 = "audio/opus"
            goto L_0x01ec
        L_0x0169:
            java.lang.String r8 = "vorbis"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0175
            java.lang.String r7 = "audio/vorbis"
            goto L_0x01ec
        L_0x0175:
            java.lang.String r8 = "flac"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0181
            java.lang.String r7 = "audio/flac"
            goto L_0x01ec
        L_0x0181:
            java.lang.String r8 = "stpp"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x018d
            java.lang.String r7 = "application/ttml+xml"
            goto L_0x01ec
        L_0x018d:
            java.lang.String r8 = "wvtt"
            boolean r8 = r7.startsWith(r8)
            if (r8 == 0) goto L_0x0198
            java.lang.String r7 = "text/vtt"
            goto L_0x01ec
        L_0x0198:
            java.lang.String r8 = "cea708"
            boolean r8 = r7.contains(r8)
            if (r8 == 0) goto L_0x01a3
            java.lang.String r7 = "application/cea-708"
            goto L_0x01ec
        L_0x01a3:
            java.lang.String r8 = "eia608"
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L_0x01cf
            java.lang.String r8 = "cea608"
            boolean r8 = r7.contains(r8)
            if (r8 == 0) goto L_0x01b4
            goto L_0x01cf
        L_0x01b4:
            java.util.ArrayList r8 = zzb
            int r9 = r8.size()
            r10 = r1
        L_0x01bb:
            if (r10 >= r9) goto L_0x0028
            java.lang.Object r11 = r8.get(r10)
            com.google.android.gms.internal.ads.zzaw r11 = (com.google.android.gms.internal.ads.zzaw) r11
            java.lang.String r11 = r11.zzb
            boolean r11 = r7.startsWith(r2)
            if (r11 == 0) goto L_0x01cd
            goto L_0x0028
        L_0x01cd:
            int r10 = r10 + r0
            goto L_0x01bb
        L_0x01cf:
            java.lang.String r7 = "application/cea-608"
            goto L_0x01ec
        L_0x01d2:
            java.lang.String r7 = "audio/vnd.dts.hd"
            goto L_0x01ec
        L_0x01d5:
            java.lang.String r7 = "audio/ac4"
            goto L_0x01ec
        L_0x01d8:
            java.lang.String r7 = "audio/eac3"
            goto L_0x01ec
        L_0x01db:
            java.lang.String r7 = "audio/ac3"
            goto L_0x01ec
        L_0x01de:
            java.lang.String r7 = "video/x-vnd.on2.vp8"
            goto L_0x01ec
        L_0x01e1:
            java.lang.String r7 = "video/x-vnd.on2.vp9"
            goto L_0x01ec
        L_0x01e4:
            java.lang.String r7 = "video/dolby-vision"
            goto L_0x01ec
        L_0x01e7:
            java.lang.String r7 = "video/hevc"
            goto L_0x01ec
        L_0x01ea:
            java.lang.String r7 = "video/avc"
        L_0x01ec:
            boolean r7 = r13.equals(r7)
            if (r7 == 0) goto L_0x0200
            int r7 = r3.length()
            if (r7 <= 0) goto L_0x01fd
            java.lang.String r7 = ","
            r3.append(r7)
        L_0x01fd:
            r3.append(r6)
        L_0x0200:
            int r5 = r5 + r0
            goto L_0x0022
        L_0x0203:
            int r12 = r3.length()
            if (r12 <= 0) goto L_0x020d
            java.lang.String r2 = r3.toString()
        L_0x020d:
            if (r2 == 0) goto L_0x0210
            return r0
        L_0x0210:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzay.zzg(java.lang.String, java.lang.String):boolean");
    }

    public static boolean zzh(@Nullable String str) {
        return MimeTypes.BASE_TYPE_AUDIO.equals(zzk(str));
    }

    public static boolean zzi(@Nullable String str) {
        return "image".equals(zzk(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean zzj(@Nullable String str) {
        return "video".equals(zzk(str));
    }

    @Nullable
    private static String zzk(@Nullable String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }
}
