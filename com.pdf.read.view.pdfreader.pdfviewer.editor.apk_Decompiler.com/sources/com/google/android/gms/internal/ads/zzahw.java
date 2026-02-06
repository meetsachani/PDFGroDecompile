package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class zzahw {
    public int zzA = -1;
    public int zzB = -1;
    public int zzC = 1000;
    public int zzD = 200;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public float zzN = -1.0f;
    public byte[] zzO;
    public int zzP = 1;
    public int zzQ = -1;
    public int zzR = 8000;
    public long zzS = 0;
    public long zzT = 0;
    public zzafc zzU;
    public boolean zzV;
    public boolean zzW = true;
    public zzafb zzX;
    public int zzY;
    /* access modifiers changed from: private */
    public int zzZ;
    public boolean zza;
    /* access modifiers changed from: private */
    public String zzaa = "eng";
    public String zzb;
    public String zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public boolean zzh;
    public byte[] zzi;
    public zzafa zzj;
    public byte[] zzk;
    public zzs zzl;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = 0;
    public int zzs = -1;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public float zzv = 0.0f;
    public byte[] zzw = null;
    public int zzx = -1;
    public boolean zzy = false;
    public int zzz = -1;

    private static Pair zzf(zzen zzen) throws zzaz {
        try {
            zzen.zzM(16);
            long zzs2 = zzen.zzs();
            if (zzs2 == 1482049860) {
                return new Pair("video/divx", (Object) null);
            }
            if (zzs2 == 859189832) {
                return new Pair(MimeTypes.VIDEO_H263, (Object) null);
            }
            if (zzs2 == 826496599) {
                int zzc2 = zzen.zzc() + 20;
                byte[] zzN2 = zzen.zzN();
                while (true) {
                    int length = zzN2.length;
                    if (zzc2 < length - 4) {
                        int i = zzc2 + 1;
                        if (zzN2[zzc2] == 0 && zzN2[i] == 0 && zzN2[zzc2 + 2] == 1 && zzN2[zzc2 + 3] == 15) {
                            return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(zzN2, zzc2, length)));
                        }
                        zzc2 = i;
                    } else {
                        throw zzaz.zza("Failed to find FourCC VC1 initialization data", (Throwable) null);
                    }
                }
            } else {
                zzea.zzf("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair(MimeTypes.VIDEO_UNKNOWN, (Object) null);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing FourCC private data", (Throwable) null);
        }
    }

    private static List zzg(byte[] bArr) throws zzaz {
        byte b2;
        byte b3;
        try {
            if (bArr[0] == 2) {
                int i = 0;
                int i2 = 1;
                while (true) {
                    byte b4 = bArr[i2];
                    i2++;
                    b2 = b4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (b2 != 255) {
                        break;
                    }
                    i += 255;
                }
                int i3 = i + b2;
                int i4 = 0;
                while (true) {
                    byte b5 = bArr[i2];
                    i2++;
                    b3 = b5 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                    if (b3 != 255) {
                        break;
                    }
                    i4 += 255;
                }
                int i5 = i4 + b3;
                if (bArr[i2] == 1) {
                    byte[] bArr2 = new byte[i3];
                    System.arraycopy(bArr, i2, bArr2, 0, i3);
                    int i6 = i2 + i3;
                    if (bArr[i6] == 3) {
                        int i7 = i6 + i5;
                        if (bArr[i7] == 5) {
                            int length = bArr.length - i7;
                            byte[] bArr3 = new byte[length];
                            System.arraycopy(bArr, i7, bArr3, 0, length);
                            ArrayList arrayList = new ArrayList(2);
                            arrayList.add(bArr2);
                            arrayList.add(bArr3);
                            return arrayList;
                        }
                        throw zzaz.zza("Error parsing vorbis codec private", (Throwable) null);
                    }
                    throw zzaz.zza("Error parsing vorbis codec private", (Throwable) null);
                }
                throw zzaz.zza("Error parsing vorbis codec private", (Throwable) null);
            }
            throw zzaz.zza("Error parsing vorbis codec private", (Throwable) null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing vorbis codec private", (Throwable) null);
        }
    }

    private static boolean zzh(zzen zzen) throws zzaz {
        try {
            int zzk2 = zzen.zzk();
            if (zzk2 == 1) {
                return true;
            }
            if (zzk2 == 65534) {
                zzen.zzL(24);
                return zzen.zzt() == zzahy.zze.getMostSignificantBits() && zzen.zzt() == zzahy.zze.getLeastSignificantBits();
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzaz.zza("Error parsing MS/ACM codec private", (Throwable) null);
        }
    }

    private final byte[] zzi(String str) throws zzaz {
        byte[] bArr = this.zzk;
        if (bArr != null) {
            return bArr;
        }
        throw zzaz.zza("Missing CodecPrivate for codec ".concat(String.valueOf(str)), (Throwable) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v1, resolved type: com.google.android.gms.internal.ads.zzk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v66, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v82, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v87, resolved type: com.google.android.gms.internal.ads.zzfyq} */
    /* JADX WARNING: type inference failed for: r13v0 */
    /* JADX WARNING: type inference failed for: r13v5 */
    /* JADX WARNING: type inference failed for: r13v6 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x01c4, code lost:
        r3 = null;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x01c5, code lost:
        r2 = -1;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x01c6, code lost:
        r8 = -1;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x01dc, code lost:
        r1 = null;
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01f7, code lost:
        r1 = null;
        r3 = null;
        r2 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0210, code lost:
        r1 = null;
        r3 = null;
        r16 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_UNKNOWN;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x02c5, code lost:
        r2 = r1;
        r1 = null;
        r3 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x032a, code lost:
        r3 = null;
        r1 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x0372, code lost:
        r3 = r1;
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x03c4, code lost:
        if (r0.zzO == null) goto L_0x03d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x03c6, code lost:
        r4 = com.google.android.gms.internal.ads.zzez.zza(new com.google.android.gms.internal.ads.zzen(r0.zzO));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x03d1, code lost:
        if (r4 == null) goto L_0x03d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:0x03d3, code lost:
        r3 = r4.zza;
        r16 = "video/dolby-vision";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:0x03d7, code lost:
        r4 = r16;
        r5 = r0.zzW;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:0x03de, code lost:
        if (true == r0.zzV) goto L_0x03e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:0x03e0, code lost:
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:0x03e2, code lost:
        r7 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:0x03e3, code lost:
        r5 = r5 | r7;
        r7 = new com.google.android.gms.internal.ads.zzx();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:0x03ed, code lost:
        if (com.google.android.gms.internal.ads.zzay.zzh(r4) == false) goto L_0x03ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:0x03ef, code lost:
        r7.zzD(r0.zzP);
        r7.zzai(r0.zzR);
        r7.zzab(r8);
        r6 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0403, code lost:
        if (com.google.android.gms.internal.ads.zzay.zzj(r4) == false) goto L_0x05a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:0x0407, code lost:
        if (r0.zzr != 0) goto L_0x041b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:0x0409, code lost:
        r6 = r0.zzp;
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:0x040c, code lost:
        if (r6 != -1) goto L_0x0410;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:0x040e, code lost:
        r6 = r0.zzm;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:0x0410, code lost:
        r0.zzp = r6;
        r6 = r0.zzq;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0414, code lost:
        if (r6 != -1) goto L_0x0418;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0416, code lost:
        r6 = r0.zzn;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0418, code lost:
        r0.zzq = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:201:0x041b, code lost:
        r8 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:202:0x041c, code lost:
        r6 = r0.zzp;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:203:0x0420, code lost:
        if (r6 == r8) goto L_0x0430;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:204:0x0422, code lost:
        r10 = r0.zzq;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:205:0x0424, code lost:
        if (r10 == r8) goto L_0x0430;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:206:0x0426, code lost:
        r10 = ((float) (r0.zzn * r6)) / ((float) (r0.zzm * r10));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:0x0430, code lost:
        r10 = -1.0f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:0x0433, code lost:
        if (r0.zzy == false) goto L_0x0511;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:211:0x0439, code lost:
        if (r0.zzE == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x043f, code lost:
        if (r0.zzF == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:215:0x0445, code lost:
        if (r0.zzG == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:217:0x044b, code lost:
        if (r0.zzH == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x0451, code lost:
        if (r0.zzI == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:221:0x0457, code lost:
        if (r0.zzJ == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x045d, code lost:
        if (r0.zzK == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:225:0x0463, code lost:
        if (r0.zzL == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:227:0x0469, code lost:
        if (r0.zzM == -1.0f) goto L_0x04ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x046f, code lost:
        if (r0.zzN != -1.0f) goto L_0x0472;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0472, code lost:
        r13 = new byte[25];
        r6 = java.nio.ByteBuffer.wrap(r13).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        r6.put((byte) 0);
        r6.putShort((short) ((int) ((r0.zzE * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzF * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzG * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzH * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzI * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzJ * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzK * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) ((r0.zzL * 50000.0f) + 0.5f)));
        r6.putShort((short) ((int) (r0.zzM + 0.5f)));
        r6.putShort((short) ((int) (r0.zzN + 0.5f)));
        r6.putShort((short) r0.zzC);
        r6.putShort((short) r0.zzD);
        r13 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x04ec, code lost:
        r6 = new com.google.android.gms.internal.ads.zzi();
        r6.zzc(r0.zzz);
        r6.zzb(r0.zzB);
        r6.zzd(r0.zzA);
        r6.zze(r13);
        r6.zzf(r0.zzo);
        r6.zza(r0.zzo);
        r13 = r6.zzg();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x0513, code lost:
        if (r0.zzb == null) goto L_0x0532;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:235:0x051f, code lost:
        if (com.google.android.gms.internal.ads.zzahy.zzf.containsKey(r0.zzb) == false) goto L_0x0532;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x0521, code lost:
        r8 = ((java.lang.Integer) com.google.android.gms.internal.ads.zzahy.zzf.get(r0.zzb)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:0x0534, code lost:
        if (r0.zzs != 0) goto L_0x0581;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x053d, code lost:
        if (java.lang.Float.compare(r0.zzt, 0.0f) != 0) goto L_0x0581;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x0545, code lost:
        if (java.lang.Float.compare(r0.zzu, 0.0f) != 0) goto L_0x0581;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x054d, code lost:
        if (java.lang.Float.compare(r0.zzv, 0.0f) != 0) goto L_0x0550;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0558, code lost:
        if (java.lang.Float.compare(r0.zzv, 90.0f) != 0) goto L_0x055d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:0x055a, code lost:
        r11 = 90;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0565, code lost:
        if (java.lang.Float.compare(r0.zzv, -180.0f) == 0) goto L_0x0571;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x056f, code lost:
        if (java.lang.Float.compare(r0.zzv, 180.0f) != 0) goto L_0x0574;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x0571, code lost:
        r11 = 180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x057c, code lost:
        if (java.lang.Float.compare(r0.zzv, -90.0f) != 0) goto L_0x0581;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x057e, code lost:
        r11 = 270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x0581, code lost:
        r11 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:257:0x0582, code lost:
        r7.zzam(r0.zzm);
        r7.zzQ(r0.zzn);
        r7.zzad(r10);
        r7.zzag(r11);
        r7.zzae(r0.zzw);
        r7.zzak(r0.zzx);
        r7.zzF(r13);
        r6 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x05a7, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_SUBRIP.equals(r4) != false) goto L_0x05cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x05af, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.TEXT_SSA.equals(r4) != false) goto L_0x05cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:263:0x05b7, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.TEXT_VTT.equals(r4) != false) goto L_0x05cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x05bd, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_VOBSUB.equals(r4) != false) goto L_0x05cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x05c3, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_PGS.equals(r4) != false) goto L_0x05cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:269:0x05c9, code lost:
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_DVBSUBS.equals(r4) == false) goto L_0x05cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:270:0x05cb, code lost:
        r6 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:272:0x05d3, code lost:
        throw com.google.android.gms.internal.ads.zzaz.zza("Unexpected MIME type.", (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:274:0x05d6, code lost:
        if (r0.zzb == null) goto L_0x05e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:276:0x05e2, code lost:
        if (com.google.android.gms.internal.ads.zzahy.zzf.containsKey(r0.zzb) != false) goto L_0x05e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:277:0x05e4, code lost:
        r7.zzU(r0.zzb);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x05e9, code lost:
        r7.zzR(r20);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:279:0x05f1, code lost:
        if (true == r0.zza) goto L_0x05f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:280:0x05f3, code lost:
        r8 = "video/x-matroska";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x05f6, code lost:
        r8 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_WEBM;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x05f8, code lost:
        r7.zzG(r8);
        r7.zzah(r4);
        r7.zzX(r2);
        r7.zzW(r0.zzaa);
        r7.zzaj(r5);
        r7.zzT(r1);
        r7.zzE(r3);
        r7.zzL(r0.zzl);
        r1 = r7.zzan();
        r2 = r19.zzw(r0.zzd, r6);
        r0.zzX = r2;
        r2.zzm(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:283:0x0625, code lost:
        return;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void zze(com.google.android.gms.internal.ads.zzady r19, int r20) throws com.google.android.gms.internal.ads.zzaz {
        /*
            r18 = this;
            r0 = r18
            java.lang.String r1 = r0.zzc
            int r2 = r1.hashCode()
            r3 = 16
            r5 = 24
            r7 = 32
            r8 = 4
            r10 = 8
            r11 = 0
            r12 = 3
            switch(r2) {
                case -2095576542: goto L_0x0191;
                case -2095575984: goto L_0x0187;
                case -1985379776: goto L_0x017c;
                case -1784763192: goto L_0x0171;
                case -1730367663: goto L_0x0166;
                case -1482641358: goto L_0x015b;
                case -1482641357: goto L_0x0150;
                case -1373388978: goto L_0x0145;
                case -933872740: goto L_0x013a;
                case -538363189: goto L_0x012f;
                case -538363109: goto L_0x0124;
                case -425012669: goto L_0x0118;
                case -356037306: goto L_0x010c;
                case 62923557: goto L_0x0100;
                case 62923603: goto L_0x00f5;
                case 62927045: goto L_0x00e9;
                case 82318131: goto L_0x00de;
                case 82338133: goto L_0x00d3;
                case 82338134: goto L_0x00c8;
                case 99146302: goto L_0x00bd;
                case 444813526: goto L_0x00b1;
                case 542569478: goto L_0x00a5;
                case 635596514: goto L_0x0099;
                case 725948237: goto L_0x008d;
                case 725957860: goto L_0x0082;
                case 738597099: goto L_0x0076;
                case 738614379: goto L_0x006a;
                case 855502857: goto L_0x005f;
                case 1045209816: goto L_0x0053;
                case 1422270023: goto L_0x0047;
                case 1809237540: goto L_0x003c;
                case 1950749482: goto L_0x0030;
                case 1950789798: goto L_0x0024;
                case 1951062397: goto L_0x0018;
                default: goto L_0x0016;
            }
        L_0x0016:
            goto L_0x019b
        L_0x0018:
            java.lang.String r2 = "A_OPUS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 12
            goto L_0x019c
        L_0x0024:
            java.lang.String r2 = "A_FLAC"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 22
            goto L_0x019c
        L_0x0030:
            java.lang.String r2 = "A_EAC3"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 17
            goto L_0x019c
        L_0x003c:
            java.lang.String r2 = "V_MPEG2"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r12
            goto L_0x019c
        L_0x0047:
            java.lang.String r2 = "S_TEXT/UTF8"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 27
            goto L_0x019c
        L_0x0053:
            java.lang.String r2 = "S_TEXT/WEBVTT"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 30
            goto L_0x019c
        L_0x005f:
            java.lang.String r2 = "V_MPEGH/ISO/HEVC"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r10
            goto L_0x019c
        L_0x006a:
            java.lang.String r2 = "S_TEXT/SSA"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 29
            goto L_0x019c
        L_0x0076:
            java.lang.String r2 = "S_TEXT/ASS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 28
            goto L_0x019c
        L_0x0082:
            java.lang.String r2 = "A_PCM/INT/LIT"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r5
            goto L_0x019c
        L_0x008d:
            java.lang.String r2 = "A_PCM/INT/BIG"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 25
            goto L_0x019c
        L_0x0099:
            java.lang.String r2 = "A_PCM/FLOAT/IEEE"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 26
            goto L_0x019c
        L_0x00a5:
            java.lang.String r2 = "A_DTS/EXPRESS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 20
            goto L_0x019c
        L_0x00b1:
            java.lang.String r2 = "V_THEORA"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 10
            goto L_0x019c
        L_0x00bd:
            java.lang.String r2 = "S_HDMV/PGS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r7
            goto L_0x019c
        L_0x00c8:
            java.lang.String r2 = "V_VP9"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 1
            goto L_0x019c
        L_0x00d3:
            java.lang.String r2 = "V_VP8"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r11
            goto L_0x019c
        L_0x00de:
            java.lang.String r2 = "V_AV1"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 2
            goto L_0x019c
        L_0x00e9:
            java.lang.String r2 = "A_DTS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 19
            goto L_0x019c
        L_0x00f5:
            java.lang.String r2 = "A_AC3"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r3
            goto L_0x019c
        L_0x0100:
            java.lang.String r2 = "A_AAC"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 13
            goto L_0x019c
        L_0x010c:
            java.lang.String r2 = "A_DTS/LOSSLESS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 21
            goto L_0x019c
        L_0x0118:
            java.lang.String r2 = "S_VOBSUB"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 31
            goto L_0x019c
        L_0x0124:
            java.lang.String r2 = "V_MPEG4/ISO/AVC"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 7
            goto L_0x019c
        L_0x012f:
            java.lang.String r2 = "V_MPEG4/ISO/ASP"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 5
            goto L_0x019c
        L_0x013a:
            java.lang.String r2 = "S_DVBSUB"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 33
            goto L_0x019c
        L_0x0145:
            java.lang.String r2 = "V_MS/VFW/FOURCC"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 9
            goto L_0x019c
        L_0x0150:
            java.lang.String r2 = "A_MPEG/L3"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 15
            goto L_0x019c
        L_0x015b:
            java.lang.String r2 = "A_MPEG/L2"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 14
            goto L_0x019c
        L_0x0166:
            java.lang.String r2 = "A_VORBIS"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 11
            goto L_0x019c
        L_0x0171:
            java.lang.String r2 = "A_TRUEHD"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 18
            goto L_0x019c
        L_0x017c:
            java.lang.String r2 = "A_MS/ACM"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 23
            goto L_0x019c
        L_0x0187:
            java.lang.String r2 = "V_MPEG4/ISO/SP"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = r8
            goto L_0x019c
        L_0x0191:
            java.lang.String r2 = "V_MPEG4/ISO/AP"
            boolean r2 = r1.equals(r2)
            if (r2 == 0) goto L_0x019b
            r2 = 6
            goto L_0x019c
        L_0x019b:
            r2 = -1
        L_0x019c:
            java.lang.String r14 = "application/vobsub"
            java.lang.String r15 = "application/pgs"
            java.lang.String r6 = "application/dvbsubs"
            java.lang.String r16 = "audio/raw"
            java.lang.String r17 = "audio/x-unknown"
            java.lang.String r4 = "MatroskaExtractor"
            r13 = 0
            java.lang.String r9 = ". Setting mimeType to audio/x-unknown"
            switch(r2) {
                case 0: goto L_0x03be;
                case 1: goto L_0x03b0;
                case 2: goto L_0x03a2;
                case 3: goto L_0x039e;
                case 4: goto L_0x0390;
                case 5: goto L_0x0390;
                case 6: goto L_0x0390;
                case 7: goto L_0x0376;
                case 8: goto L_0x0359;
                case 9: goto L_0x033e;
                case 10: goto L_0x033a;
                case 11: goto L_0x032d;
                case 12: goto L_0x02ec;
                case 13: goto L_0x02cf;
                case 14: goto L_0x02ca;
                case 15: goto L_0x02c1;
                case 16: goto L_0x02bd;
                case 17: goto L_0x02b9;
                case 18: goto L_0x02ae;
                case 19: goto L_0x02aa;
                case 20: goto L_0x02aa;
                case 21: goto L_0x02a6;
                case 22: goto L_0x029a;
                case 23: goto L_0x0260;
                case 24: goto L_0x023f;
                case 25: goto L_0x0215;
                case 26: goto L_0x01f3;
                case 27: goto L_0x01f0;
                case 28: goto L_0x01df;
                case 29: goto L_0x01df;
                case 30: goto L_0x01da;
                case 31: goto L_0x01ce;
                case 32: goto L_0x01c9;
                case 33: goto L_0x01b5;
                default: goto L_0x01ae;
            }
        L_0x01ae:
            java.lang.String r1 = "Unrecognized codec identifier."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r13)
            throw r1
        L_0x01b5:
            byte[] r2 = new byte[r8]
            byte[] r1 = r0.zzi(r1)
            java.lang.System.arraycopy(r1, r11, r2, r11, r8)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r2)
            r16 = r6
        L_0x01c4:
            r3 = r13
        L_0x01c5:
            r2 = -1
        L_0x01c6:
            r8 = -1
            goto L_0x03c2
        L_0x01c9:
            r1 = r13
            r3 = r1
            r16 = r15
            goto L_0x01c5
        L_0x01ce:
            byte[] r1 = r0.zzi(r1)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r1)
            r3 = r13
            r16 = r14
            goto L_0x01c5
        L_0x01da:
            java.lang.String r16 = "text/vtt"
        L_0x01dc:
            r1 = r13
            r3 = r1
            goto L_0x01c5
        L_0x01df:
            byte[] r1 = com.google.android.gms.internal.ads.zzahy.zzb
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzp(r1, r2)
            java.lang.String r16 = "text/x-ssa"
            goto L_0x01c4
        L_0x01f0:
            java.lang.String r16 = "application/x-subrip"
            goto L_0x01dc
        L_0x01f3:
            int r1 = r0.zzQ
            if (r1 != r7) goto L_0x01fc
        L_0x01f7:
            r1 = r13
            r3 = r1
            r2 = -1
            goto L_0x03c2
        L_0x01fc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported floating point PCM bit depth: "
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r9)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
        L_0x0210:
            r1 = r13
            r3 = r1
            r16 = r17
            goto L_0x01c5
        L_0x0215:
            int r1 = r0.zzQ
            if (r1 != r10) goto L_0x021b
            r8 = r12
            goto L_0x01f7
        L_0x021b:
            if (r1 != r3) goto L_0x0220
            r8 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x01f7
        L_0x0220:
            if (r1 != r5) goto L_0x0225
            r8 = 1342177280(0x50000000, float:8.5899346E9)
            goto L_0x01f7
        L_0x0225:
            if (r1 != r7) goto L_0x022a
            r8 = 1610612736(0x60000000, float:3.6893488E19)
            goto L_0x01f7
        L_0x022a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported big endian PCM bit depth: "
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r9)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
            goto L_0x0210
        L_0x023f:
            int r1 = r0.zzQ
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r8 = com.google.android.gms.internal.ads.zzex.zzn(r1, r2)
            if (r8 != 0) goto L_0x01f7
            int r1 = r0.zzQ
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported little endian PCM bit depth: "
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r9)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
            goto L_0x0210
        L_0x0260:
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            r1.<init>((byte[]) r2)
            boolean r1 = zzh(r1)
            if (r1 == 0) goto L_0x0293
            int r1 = r0.zzQ
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            int r8 = com.google.android.gms.internal.ads.zzex.zzn(r1, r2)
            if (r8 != 0) goto L_0x01f7
            int r1 = r0.zzQ
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported PCM bit depth: "
            r2.<init>(r3)
            r2.append(r1)
            r2.append(r9)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
            goto L_0x0210
        L_0x0293:
            java.lang.String r1 = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"
            com.google.android.gms.internal.ads.zzea.zzf(r4, r1)
            goto L_0x0210
        L_0x029a:
            byte[] r1 = r0.zzi(r1)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            java.lang.String r16 = "audio/flac"
            goto L_0x01c4
        L_0x02a6:
            java.lang.String r16 = "audio/vnd.dts.hd"
            goto L_0x01dc
        L_0x02aa:
            java.lang.String r16 = "audio/vnd.dts"
            goto L_0x01dc
        L_0x02ae:
            com.google.android.gms.internal.ads.zzafc r1 = new com.google.android.gms.internal.ads.zzafc
            r1.<init>()
            r0.zzU = r1
            java.lang.String r16 = "audio/true-hd"
            goto L_0x01dc
        L_0x02b9:
            java.lang.String r16 = "audio/eac3"
            goto L_0x01dc
        L_0x02bd:
            java.lang.String r16 = "audio/ac3"
            goto L_0x01dc
        L_0x02c1:
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.String r16 = "audio/mpeg"
        L_0x02c5:
            r2 = r1
            r1 = r13
            r3 = r1
            goto L_0x01c6
        L_0x02ca:
            r1 = 4096(0x1000, float:5.74E-42)
            java.lang.String r16 = "audio/mpeg-L2"
            goto L_0x02c5
        L_0x02cf:
            byte[] r1 = r0.zzi(r1)
            java.util.List r1 = java.util.Collections.singletonList(r1)
            byte[] r2 = r0.zzk
            com.google.android.gms.internal.ads.zzacp r2 = com.google.android.gms.internal.ads.zzacr.zza(r2)
            int r3 = r2.zza
            r0.zzR = r3
            int r3 = r2.zzb
            r0.zzP = r3
            java.lang.String r2 = r2.zzc
            java.lang.String r16 = "audio/mp4a-latm"
            r3 = r2
            goto L_0x01c5
        L_0x02ec:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r12)
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            r1.add(r2)
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r10)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r2 = r2.order(r3)
            long r4 = r0.zzS
            java.nio.ByteBuffer r2 = r2.putLong(r4)
            byte[] r2 = r2.array()
            r1.add(r2)
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r10)
            java.nio.ByteBuffer r2 = r2.order(r3)
            long r3 = r0.zzT
            java.nio.ByteBuffer r2 = r2.putLong(r3)
            byte[] r2 = r2.array()
            r1.add(r2)
            r2 = 5760(0x1680, float:8.071E-42)
            java.lang.String r16 = "audio/opus"
        L_0x032a:
            r3 = r13
            goto L_0x01c6
        L_0x032d:
            byte[] r1 = r0.zzi(r1)
            java.util.List r1 = zzg(r1)
            r2 = 8192(0x2000, float:1.14794E-41)
            java.lang.String r16 = "audio/vorbis"
            goto L_0x032a
        L_0x033a:
            java.lang.String r16 = "video/x-unknown"
            goto L_0x01dc
        L_0x033e:
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            r1.<init>((byte[]) r2)
            android.util.Pair r1 = zzf(r1)
            java.lang.Object r2 = r1.first
            r16 = r2
            java.lang.String r16 = (java.lang.String) r16
            java.lang.Object r1 = r1.second
            java.util.List r1 = (java.util.List) r1
            goto L_0x01c4
        L_0x0359:
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            r1.<init>((byte[]) r2)
            com.google.android.gms.internal.ads.zzaek r1 = com.google.android.gms.internal.ads.zzaek.zza(r1)
            java.util.List r2 = r1.zza
            int r3 = r1.zzb
            r0.zzY = r3
            java.lang.String r1 = r1.zzn
            java.lang.String r16 = "video/hevc"
        L_0x0372:
            r3 = r1
            r1 = r2
            goto L_0x01c5
        L_0x0376:
            com.google.android.gms.internal.ads.zzen r1 = new com.google.android.gms.internal.ads.zzen
            java.lang.String r2 = r0.zzc
            byte[] r2 = r0.zzi(r2)
            r1.<init>((byte[]) r2)
            com.google.android.gms.internal.ads.zzacz r1 = com.google.android.gms.internal.ads.zzacz.zza(r1)
            java.util.List r2 = r1.zza
            int r3 = r1.zzb
            r0.zzY = r3
            java.lang.String r1 = r1.zzl
            java.lang.String r16 = "video/avc"
            goto L_0x0372
        L_0x0390:
            byte[] r1 = r0.zzk
            if (r1 != 0) goto L_0x0396
            r1 = r13
            goto L_0x039a
        L_0x0396:
            java.util.List r1 = java.util.Collections.singletonList(r1)
        L_0x039a:
            java.lang.String r16 = "video/mp4v-es"
            goto L_0x01c4
        L_0x039e:
            java.lang.String r16 = "video/mpeg2"
            goto L_0x01dc
        L_0x03a2:
            byte[] r1 = r0.zzk
            if (r1 != 0) goto L_0x03a8
            r1 = r13
            goto L_0x03ac
        L_0x03a8:
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r1)
        L_0x03ac:
            java.lang.String r16 = "video/av01"
            goto L_0x01c4
        L_0x03b0:
            byte[] r1 = r0.zzk
            if (r1 != 0) goto L_0x03b6
            r1 = r13
            goto L_0x03ba
        L_0x03b6:
            com.google.android.gms.internal.ads.zzfyq r1 = com.google.android.gms.internal.ads.zzfyq.zzo(r1)
        L_0x03ba:
            java.lang.String r16 = "video/x-vnd.on2.vp9"
            goto L_0x01c4
        L_0x03be:
            java.lang.String r16 = "video/x-vnd.on2.vp8"
            goto L_0x01dc
        L_0x03c2:
            byte[] r4 = r0.zzO
            if (r4 == 0) goto L_0x03d7
            com.google.android.gms.internal.ads.zzen r4 = new com.google.android.gms.internal.ads.zzen
            byte[] r5 = r0.zzO
            r4.<init>((byte[]) r5)
            com.google.android.gms.internal.ads.zzez r4 = com.google.android.gms.internal.ads.zzez.zza(r4)
            if (r4 == 0) goto L_0x03d7
            java.lang.String r3 = r4.zza
            java.lang.String r16 = "video/dolby-vision"
        L_0x03d7:
            r4 = r16
            boolean r5 = r0.zzW
            boolean r7 = r0.zzV
            r9 = 1
            if (r9 == r7) goto L_0x03e2
            r7 = r11
            goto L_0x03e3
        L_0x03e2:
            r7 = 2
        L_0x03e3:
            r5 = r5 | r7
            com.google.android.gms.internal.ads.zzx r7 = new com.google.android.gms.internal.ads.zzx
            r7.<init>()
            boolean r9 = com.google.android.gms.internal.ads.zzay.zzh(r4)
            if (r9 == 0) goto L_0x03ff
            int r6 = r0.zzP
            r7.zzD(r6)
            int r6 = r0.zzR
            r7.zzai(r6)
            r7.zzab(r8)
            r6 = 1
            goto L_0x05d4
        L_0x03ff:
            boolean r8 = com.google.android.gms.internal.ads.zzay.zzj(r4)
            if (r8 == 0) goto L_0x05a1
            int r6 = r0.zzr
            if (r6 != 0) goto L_0x041b
            int r6 = r0.zzp
            r8 = -1
            if (r6 != r8) goto L_0x0410
            int r6 = r0.zzm
        L_0x0410:
            r0.zzp = r6
            int r6 = r0.zzq
            if (r6 != r8) goto L_0x0418
            int r6 = r0.zzn
        L_0x0418:
            r0.zzq = r6
            goto L_0x041c
        L_0x041b:
            r8 = -1
        L_0x041c:
            int r6 = r0.zzp
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r6 == r8) goto L_0x0430
            int r10 = r0.zzq
            if (r10 == r8) goto L_0x0430
            int r12 = r0.zzn
            int r12 = r12 * r6
            int r6 = r0.zzm
            int r6 = r6 * r10
            float r10 = (float) r12
            float r6 = (float) r6
            float r10 = r10 / r6
            goto L_0x0431
        L_0x0430:
            r10 = r9
        L_0x0431:
            boolean r6 = r0.zzy
            if (r6 == 0) goto L_0x0511
            float r6 = r0.zzE
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzF
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzG
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzH
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzI
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzJ
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzK
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzL
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzM
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 == 0) goto L_0x04ec
            float r6 = r0.zzN
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 != 0) goto L_0x0472
            goto L_0x04ec
        L_0x0472:
            r6 = 25
            byte[] r13 = new byte[r6]
            java.nio.ByteBuffer r6 = java.nio.ByteBuffer.wrap(r13)
            java.nio.ByteOrder r9 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r6 = r6.order(r9)
            r6.put(r11)
            float r9 = r0.zzE
            r12 = 1195593728(0x47435000, float:50000.0)
            float r9 = r9 * r12
            r14 = 1056964608(0x3f000000, float:0.5)
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzF
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzG
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzH
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzI
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzJ
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzK
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzL
            float r9 = r9 * r12
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzM
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            float r9 = r0.zzN
            float r9 = r9 + r14
            int r9 = (int) r9
            short r9 = (short) r9
            r6.putShort(r9)
            int r9 = r0.zzC
            short r9 = (short) r9
            r6.putShort(r9)
            int r9 = r0.zzD
            short r9 = (short) r9
            r6.putShort(r9)
        L_0x04ec:
            com.google.android.gms.internal.ads.zzi r6 = new com.google.android.gms.internal.ads.zzi
            r6.<init>()
            int r9 = r0.zzz
            r6.zzc(r9)
            int r9 = r0.zzB
            r6.zzb(r9)
            int r9 = r0.zzA
            r6.zzd(r9)
            r6.zze(r13)
            int r9 = r0.zzo
            r6.zzf(r9)
            int r9 = r0.zzo
            r6.zza(r9)
            com.google.android.gms.internal.ads.zzk r13 = r6.zzg()
        L_0x0511:
            java.lang.String r6 = r0.zzb
            if (r6 == 0) goto L_0x0532
            java.util.Map r6 = com.google.android.gms.internal.ads.zzahy.zzf
            java.lang.String r9 = r0.zzb
            boolean r6 = r6.containsKey(r9)
            if (r6 == 0) goto L_0x0532
            java.util.Map r6 = com.google.android.gms.internal.ads.zzahy.zzf
            java.lang.String r8 = r0.zzb
            java.lang.Object r6 = r6.get(r8)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r8 = r6
        L_0x0532:
            int r6 = r0.zzs
            if (r6 != 0) goto L_0x0581
            float r6 = r0.zzt
            r9 = 0
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x0581
            float r6 = r0.zzu
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x0581
            float r6 = r0.zzv
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x0550
            goto L_0x0582
        L_0x0550:
            float r6 = r0.zzv
            r9 = 1119092736(0x42b40000, float:90.0)
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x055d
            r11 = 90
            goto L_0x0582
        L_0x055d:
            float r6 = r0.zzv
            r9 = -1020002304(0xffffffffc3340000, float:-180.0)
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 == 0) goto L_0x0571
            float r6 = r0.zzv
            r9 = 1127481344(0x43340000, float:180.0)
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x0574
        L_0x0571:
            r11 = 180(0xb4, float:2.52E-43)
            goto L_0x0582
        L_0x0574:
            float r6 = r0.zzv
            r9 = -1028390912(0xffffffffc2b40000, float:-90.0)
            int r6 = java.lang.Float.compare(r6, r9)
            if (r6 != 0) goto L_0x0581
            r11 = 270(0x10e, float:3.78E-43)
            goto L_0x0582
        L_0x0581:
            r11 = r8
        L_0x0582:
            int r6 = r0.zzm
            r7.zzam(r6)
            int r6 = r0.zzn
            r7.zzQ(r6)
            r7.zzad(r10)
            r7.zzag(r11)
            byte[] r6 = r0.zzw
            r7.zzae(r6)
            int r6 = r0.zzx
            r7.zzak(r6)
            r7.zzF(r13)
            r6 = 2
            goto L_0x05d4
        L_0x05a1:
            java.lang.String r8 = "application/x-subrip"
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto L_0x05cb
            java.lang.String r8 = "text/x-ssa"
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto L_0x05cb
            java.lang.String r8 = "text/vtt"
            boolean r8 = r8.equals(r4)
            if (r8 != 0) goto L_0x05cb
            boolean r8 = r14.equals(r4)
            if (r8 != 0) goto L_0x05cb
            boolean r8 = r15.equals(r4)
            if (r8 != 0) goto L_0x05cb
            boolean r6 = r6.equals(r4)
            if (r6 == 0) goto L_0x05cd
        L_0x05cb:
            r6 = r12
            goto L_0x05d4
        L_0x05cd:
            java.lang.String r1 = "Unexpected MIME type."
            com.google.android.gms.internal.ads.zzaz r1 = com.google.android.gms.internal.ads.zzaz.zza(r1, r13)
            throw r1
        L_0x05d4:
            java.lang.String r8 = r0.zzb
            if (r8 == 0) goto L_0x05e9
            java.util.Map r8 = com.google.android.gms.internal.ads.zzahy.zzf
            java.lang.String r9 = r0.zzb
            boolean r8 = r8.containsKey(r9)
            if (r8 != 0) goto L_0x05e9
            java.lang.String r8 = r0.zzb
            r7.zzU(r8)
        L_0x05e9:
            r8 = r20
            r7.zzR(r8)
            boolean r8 = r0.zza
            r9 = 1
            if (r9 == r8) goto L_0x05f6
            java.lang.String r8 = "video/x-matroska"
            goto L_0x05f8
        L_0x05f6:
            java.lang.String r8 = "video/webm"
        L_0x05f8:
            r7.zzG(r8)
            r7.zzah(r4)
            r7.zzX(r2)
            java.lang.String r2 = r0.zzaa
            r7.zzW(r2)
            r7.zzaj(r5)
            r7.zzT(r1)
            r7.zzE(r3)
            com.google.android.gms.internal.ads.zzs r1 = r0.zzl
            r7.zzL(r1)
            com.google.android.gms.internal.ads.zzz r1 = r7.zzan()
            int r2 = r0.zzd
            r3 = r19
            com.google.android.gms.internal.ads.zzafb r2 = r3.zzw(r2, r6)
            r0.zzX = r2
            r2.zzm(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahw.zze(com.google.android.gms.internal.ads.zzady, int):void");
    }
}
