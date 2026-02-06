package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public final class zzyu extends zzza implements zzmc {
    public static final /* synthetic */ int zzb = 0;
    /* access modifiers changed from: private */
    public static final zzgab zzc = zzgab.zzb(new zzxu());
    @Nullable
    public final Context zza;
    private final Object zzd = new Object();
    private zzyi zze;
    @Nullable
    private Thread zzf;
    @Nullable
    private zzym zzg;
    private zze zzh;
    private final zzxq zzi;

    public zzyu(Context context) {
        zzxq zzxq = new zzxq();
        zzyi zzyi = zzyi.zzF;
        this.zza = context != null ? context.getApplicationContext() : null;
        this.zzi = zzxq;
        if (zzyi instanceof zzyi) {
            this.zze = zzyi;
        } else {
            zzyh zzyh = new zzyh(zzyi, (zzyt) null);
            zzyh.zzw(zzyi);
            this.zze = new zzyi(zzyh);
        }
        this.zzh = zze.zza;
        if (this.zze.zzQ && context == null) {
            zzea.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static /* bridge */ /* synthetic */ int zzb(int i, int i2) {
        if (i == 0 || i != i2) {
            return Integer.bitCount(i & i2);
        }
        return Integer.MAX_VALUE;
    }

    public static int zzc(zzz zzz, @Nullable String str, boolean z) {
        if (!TextUtils.isEmpty(str) && str.equals(zzz.zzd)) {
            return 4;
        }
        String zzh2 = zzh(str);
        String zzh3 = zzh(zzz.zzd);
        if (zzh3 == null || zzh2 == null) {
            return (!z || zzh3 != null) ? 0 : 1;
        }
        if (zzh3.startsWith(zzh2) || zzh2.startsWith(zzh3)) {
            return 3;
        }
        String str2 = zzex.zza;
        return zzh3.split("-", 2)[0].equals(zzh2.split("-", 2)[0]) ? 2 : 0;
    }

    @Nullable
    public static String zzh(@Nullable String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, C.LANGUAGE_UNDETERMINED)) {
            return null;
        }
        return str;
    }

    public static /* synthetic */ boolean zzm(zzyu zzyu, zzyi zzyi, zzz zzz) {
        zzym zzym;
        zzym zzym2;
        if (!zzyi.zzQ) {
            return true;
        }
        int i = zzz.zzG;
        char c = 65535;
        if (i == -1 || i <= 2) {
            return true;
        }
        String str = zzz.zzo;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                        c = 2;
                        break;
                    }
                    break;
                case 187078296:
                    if (str.equals(MimeTypes.AUDIO_AC3)) {
                        c = 0;
                        break;
                    }
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1504578661:
                    if (str.equals(MimeTypes.AUDIO_E_AC3)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if ((c == 0 || c == 1 || c == 2 || c == 3) && (Build.VERSION.SDK_INT < 32 || (zzym2 = zzyu.zzg) == null || !zzym2.zze())) {
                return true;
            }
        }
        if (Build.VERSION.SDK_INT < 32 || (zzym = zzyu.zzg) == null || !zzym.zze() || !zzym.zzc() || !zzyu.zzg.zzd()) {
            return false;
        }
        return zzyu.zzg.zzb(zzyu.zzh, zzz);
    }

    private static void zzt(zzxk zzxk, zzbr zzbr, Map map) {
        int i = 0;
        while (i < zzxk.zzb) {
            if (((zzbn) zzbr.zzD.get(zzxk.zzb(i))) == null) {
                i++;
            } else {
                throw null;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void zzu() {
        boolean z;
        zzym zzym;
        synchronized (this.zzd) {
            try {
                z = false;
                if (this.zze.zzQ && Build.VERSION.SDK_INT >= 32 && (zzym = this.zzg) != null && zzym.zze()) {
                    z = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z) {
            zzs();
        }
    }

    @Nullable
    private static final Pair zzv(int i, zzyz zzyz, int[][][] iArr, zzyo zzyo, Comparator comparator) {
        Object obj;
        boolean z;
        zzyz zzyz2 = zzyz;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < 2) {
            if (i == zzyz2.zzc(i2)) {
                zzxk zzd2 = zzyz2.zzd(i2);
                int i3 = 0;
                while (i3 < zzd2.zzb) {
                    zzbm zzb2 = zzd2.zzb(i3);
                    List zza2 = zzyo.zza(i2, zzb2, iArr[i2][i3]);
                    int i4 = zzb2.zza;
                    boolean[] zArr = new boolean[i4];
                    int i5 = 0;
                    while (i5 < i4) {
                        int i6 = i5 + 1;
                        zzyp zzyp = (zzyp) zza2.get(i5);
                        int zzb3 = zzyp.zzb();
                        if (!zArr[i5] && zzb3 != 0) {
                            if (zzb3 == 1) {
                                obj = zzfyq.zzo(zzyp);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(zzyp);
                                int i7 = i6;
                                while (i7 < i4) {
                                    zzyp zzyp2 = (zzyp) zza2.get(i7);
                                    if (zzyp2.zzb() != 2 || !zzyp.zzc(zzyp2)) {
                                        z = true;
                                    } else {
                                        arrayList2.add(zzyp2);
                                        z = true;
                                        zArr[i7] = true;
                                    }
                                    i7++;
                                    boolean z2 = z;
                                    zzyz zzyz3 = zzyz;
                                }
                                obj = arrayList2;
                            }
                            arrayList.add(obj);
                        }
                        zzyz zzyz4 = zzyz;
                        i5 = i6;
                    }
                    i3++;
                    zzyz zzyz5 = zzyz;
                }
            }
            zzyo zzyo2 = zzyo;
            i2++;
            zzyz2 = zzyz;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i8 = 0; i8 < list.size(); i8++) {
            iArr2[i8] = ((zzyp) list.get(i8)).zzc;
        }
        zzyp zzyp3 = (zzyp) list.get(0);
        return Pair.create(new zzyv(zzyp3.zzb, iArr2, 0), Integer.valueOf(zzyp3.zza));
    }

    public final void zza(zzma zzma) {
        synchronized (this.zzd) {
            boolean z = this.zze.zzU;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: com.google.android.gms.internal.ads.zzyw[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v14, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: com.google.android.gms.internal.ads.zzxr} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v26, resolved type: com.google.android.gms.internal.ads.zzyx} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v1, resolved type: com.google.android.gms.internal.ads.zzyx} */
    /* JADX WARNING: type inference failed for: r9v10 */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0083, code lost:
        r11 = r1.zza;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.util.Pair zzd(com.google.android.gms.internal.ads.zzyz r27, int[][][] r28, int[] r29, com.google.android.gms.internal.ads.zzvh r30, com.google.android.gms.internal.ads.zzbl r31) throws com.google.android.gms.internal.ads.zzin {
        /*
            r26 = this;
            r1 = r26
            r0 = r27
            r2 = r28
            r3 = r29
            r4 = 1
            java.lang.Object r5 = r1.zzd
            monitor-enter(r5)
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x028a }
            r1.zzf = r6     // Catch:{ all -> 0x028a }
            com.google.android.gms.internal.ads.zzyi r6 = r1.zze     // Catch:{ all -> 0x028a }
            monitor-exit(r5)     // Catch:{ all -> 0x028a }
            boolean r5 = r6.zzQ
            if (r5 == 0) goto L_0x002c
            int r5 = android.os.Build.VERSION.SDK_INT
            r7 = 32
            if (r5 < r7) goto L_0x002c
            com.google.android.gms.internal.ads.zzym r5 = r1.zzg
            if (r5 != 0) goto L_0x002c
            android.content.Context r5 = r1.zza
            com.google.android.gms.internal.ads.zzym r7 = new com.google.android.gms.internal.ads.zzym
            r7.<init>(r5, r1)
            r1.zzg = r7
        L_0x002c:
            r5 = 2
            com.google.android.gms.internal.ads.zzyv[] r7 = new com.google.android.gms.internal.ads.zzyv[r5]
            r8 = 0
            r9 = r8
        L_0x0031:
            if (r9 >= r5) goto L_0x0045
            int r10 = r0.zzc(r9)
            if (r10 != r5) goto L_0x0043
            com.google.android.gms.internal.ads.zzxk r10 = r0.zzd(r9)
            int r10 = r10.zzb
            if (r10 <= 0) goto L_0x0043
            r9 = r4
            goto L_0x0046
        L_0x0043:
            int r9 = r9 + r4
            goto L_0x0031
        L_0x0045:
            r9 = r8
        L_0x0046:
            com.google.android.gms.internal.ads.zzxz r10 = new com.google.android.gms.internal.ads.zzxz
            r10.<init>(r1, r6, r9, r3)
            com.google.android.gms.internal.ads.zzya r9 = new com.google.android.gms.internal.ads.zzya
            r9.<init>()
            android.util.Pair r9 = zzv(r4, r0, r2, r10, r9)
            if (r9 == 0) goto L_0x0064
            java.lang.Object r10 = r9.second
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            java.lang.Object r11 = r9.first
            com.google.android.gms.internal.ads.zzyv r11 = (com.google.android.gms.internal.ads.zzyv) r11
            r7[r10] = r11
        L_0x0064:
            if (r9 != 0) goto L_0x0068
            r9 = 0
            goto L_0x007b
        L_0x0068:
            java.lang.Object r9 = r9.first
            r11 = r9
            com.google.android.gms.internal.ads.zzyv r11 = (com.google.android.gms.internal.ads.zzyv) r11
            com.google.android.gms.internal.ads.zzbm r11 = r11.zza
            com.google.android.gms.internal.ads.zzyv r9 = (com.google.android.gms.internal.ads.zzyv) r9
            int[] r9 = r9.zzb
            r9 = r9[r8]
            com.google.android.gms.internal.ads.zzz r9 = r11.zzb(r9)
            java.lang.String r9 = r9.zzd
        L_0x007b:
            com.google.android.gms.internal.ads.zzbp r11 = r6.zzu
            int r11 = r11.zzb
            boolean r11 = r6.zzk
            if (r11 == 0) goto L_0x008c
            android.content.Context r11 = r1.zza
            if (r11 == 0) goto L_0x008c
            android.graphics.Point r11 = com.google.android.gms.internal.ads.zzex.zzw(r11)
            goto L_0x008d
        L_0x008c:
            r11 = 0
        L_0x008d:
            com.google.android.gms.internal.ads.zzxx r12 = new com.google.android.gms.internal.ads.zzxx
            r12.<init>(r6, r9, r3, r11)
            com.google.android.gms.internal.ads.zzxy r3 = new com.google.android.gms.internal.ads.zzxy
            r3.<init>()
            android.util.Pair r3 = zzv(r5, r0, r2, r12, r3)
            r11 = 4
            if (r3 != 0) goto L_0x00ad
            com.google.android.gms.internal.ads.zzxv r12 = new com.google.android.gms.internal.ads.zzxv
            r12.<init>(r6)
            com.google.android.gms.internal.ads.zzxw r13 = new com.google.android.gms.internal.ads.zzxw
            r13.<init>()
            android.util.Pair r12 = zzv(r11, r0, r2, r12, r13)
            goto L_0x00ae
        L_0x00ad:
            r12 = 0
        L_0x00ae:
            if (r12 == 0) goto L_0x00bf
            java.lang.Object r3 = r12.second
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r12 = r12.first
            com.google.android.gms.internal.ads.zzyv r12 = (com.google.android.gms.internal.ads.zzyv) r12
            r7[r3] = r12
            goto L_0x00cf
        L_0x00bf:
            if (r3 == 0) goto L_0x00cf
            java.lang.Object r12 = r3.second
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            java.lang.Object r3 = r3.first
            com.google.android.gms.internal.ads.zzyv r3 = (com.google.android.gms.internal.ads.zzyv) r3
            r7[r12] = r3
        L_0x00cf:
            boolean r3 = r6.zzx
            if (r3 == 0) goto L_0x00d7
            android.content.Context r3 = r1.zza
            if (r3 != 0) goto L_0x00d9
        L_0x00d7:
            r3 = 0
            goto L_0x00f7
        L_0x00d9:
            java.lang.String r12 = "captioning"
            java.lang.Object r3 = r3.getSystemService(r12)
            android.view.accessibility.CaptioningManager r3 = (android.view.accessibility.CaptioningManager) r3
            if (r3 == 0) goto L_0x00d7
            boolean r12 = r3.isEnabled()
            if (r12 != 0) goto L_0x00ea
            goto L_0x00d7
        L_0x00ea:
            java.util.Locale r3 = r3.getLocale()
            if (r3 != 0) goto L_0x00f1
            goto L_0x00d7
        L_0x00f1:
            java.lang.String r12 = com.google.android.gms.internal.ads.zzex.zza
            java.lang.String r3 = r3.toLanguageTag()
        L_0x00f7:
            com.google.android.gms.internal.ads.zzyc r12 = new com.google.android.gms.internal.ads.zzyc
            r12.<init>(r6, r9, r3)
            com.google.android.gms.internal.ads.zzyd r3 = new com.google.android.gms.internal.ads.zzyd
            r3.<init>()
            r9 = 3
            android.util.Pair r3 = zzv(r9, r0, r2, r12, r3)
            if (r3 == 0) goto L_0x0116
            java.lang.Object r12 = r3.second
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            java.lang.Object r3 = r3.first
            com.google.android.gms.internal.ads.zzyv r3 = (com.google.android.gms.internal.ads.zzyv) r3
            r7[r12] = r3
        L_0x0116:
            r3 = r8
        L_0x0117:
            if (r3 >= r5) goto L_0x0185
            int r12 = r0.zzc(r3)
            if (r12 == r5) goto L_0x017f
            if (r12 == r4) goto L_0x017f
            if (r12 == r9) goto L_0x017f
            if (r12 == r11) goto L_0x017f
            com.google.android.gms.internal.ads.zzxk r12 = r0.zzd(r3)
            r13 = r2[r3]
            r14 = r8
            r16 = r14
            r15 = 0
            r17 = 0
        L_0x0131:
            int r9 = r12.zzb
            if (r14 >= r9) goto L_0x016e
            com.google.android.gms.internal.ads.zzbm r9 = r12.zzb(r14)
            r18 = r13[r14]
            r10 = r8
            r11 = r17
        L_0x013e:
            int r5 = r9.zza
            if (r10 >= r5) goto L_0x0167
            r5 = r18[r10]
            boolean r8 = r6.zzR
            boolean r5 = com.google.android.gms.internal.ads.zzmb.zza(r5, r8)
            if (r5 == 0) goto L_0x0163
            com.google.android.gms.internal.ads.zzz r5 = r9.zzb(r10)
            com.google.android.gms.internal.ads.zzyg r8 = new com.google.android.gms.internal.ads.zzyg
            r4 = r18[r10]
            r8.<init>(r5, r4)
            if (r11 == 0) goto L_0x015f
            int r4 = r8.compareTo(r11)
            if (r4 <= 0) goto L_0x0163
        L_0x015f:
            r11 = r8
            r15 = r9
            r16 = r10
        L_0x0163:
            r4 = 1
            int r10 = r10 + r4
            r8 = 0
            goto L_0x013e
        L_0x0167:
            int r14 = r14 + r4
            r17 = r11
            r5 = 2
            r8 = 0
            r11 = 4
            goto L_0x0131
        L_0x016e:
            if (r15 != 0) goto L_0x0172
            r4 = 0
            goto L_0x017c
        L_0x0172:
            com.google.android.gms.internal.ads.zzyv r4 = new com.google.android.gms.internal.ads.zzyv
            int[] r5 = new int[]{r16}
            r8 = 0
            r4.<init>(r15, r5, r8)
        L_0x017c:
            r7[r3] = r4
            r4 = 1
        L_0x017f:
            int r3 = r3 + r4
            r5 = 2
            r8 = 0
            r9 = 3
            r11 = 4
            goto L_0x0117
        L_0x0185:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = 2
            r8 = 0
        L_0x018c:
            if (r8 >= r3) goto L_0x0197
            com.google.android.gms.internal.ads.zzxk r5 = r0.zzd(r8)
            zzt(r5, r6, r2)
            int r8 = r8 + r4
            goto L_0x018c
        L_0x0197:
            com.google.android.gms.internal.ads.zzxk r5 = r27.zze()
            zzt(r5, r6, r2)
            r8 = 0
        L_0x019f:
            if (r8 >= r3) goto L_0x01b5
            int r5 = r0.zzc(r8)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r2.get(r5)
            com.google.android.gms.internal.ads.zzbn r5 = (com.google.android.gms.internal.ads.zzbn) r5
            if (r5 != 0) goto L_0x01b3
            int r8 = r8 + r4
            goto L_0x019f
        L_0x01b3:
            r4 = 0
            throw r4
        L_0x01b5:
            r4 = 0
            r8 = 0
        L_0x01b7:
            if (r8 >= r3) goto L_0x01d2
            com.google.android.gms.internal.ads.zzxk r2 = r0.zzd(r8)
            boolean r3 = r6.zzf(r8, r2)
            if (r3 != 0) goto L_0x01c5
        L_0x01c3:
            r2 = 1
            goto L_0x01ce
        L_0x01c5:
            com.google.android.gms.internal.ads.zzyj r2 = r6.zzd(r8, r2)
            if (r2 != 0) goto L_0x01d1
            r7[r8] = r4
            goto L_0x01c3
        L_0x01ce:
            int r8 = r8 + r2
            r3 = 2
            goto L_0x01b7
        L_0x01d1:
            throw r4
        L_0x01d2:
            r2 = r3
            r8 = 0
        L_0x01d4:
            if (r8 >= r2) goto L_0x01f7
            int r2 = r0.zzc(r8)
            boolean r3 = r6.zze(r8)
            if (r3 != 0) goto L_0x01ec
            com.google.android.gms.internal.ads.zzfyv r3 = r6.zzE
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            boolean r2 = r3.contains(r2)
            if (r2 == 0) goto L_0x01ee
        L_0x01ec:
            r4 = 0
            goto L_0x01f1
        L_0x01ee:
            r2 = 1
            r4 = 0
            goto L_0x01f4
        L_0x01f1:
            r7[r8] = r4
            r2 = 1
        L_0x01f4:
            int r8 = r8 + r2
            r2 = 2
            goto L_0x01d4
        L_0x01f7:
            r4 = 0
            com.google.android.gms.internal.ads.zzxq r2 = r1.zzi
            com.google.android.gms.internal.ads.zzzl r3 = r26.zzq()
            com.google.android.gms.internal.ads.zzfyq r5 = com.google.android.gms.internal.ads.zzxr.zzd(r7)
            r8 = 2
            com.google.android.gms.internal.ads.zzyw[] r15 = new com.google.android.gms.internal.ads.zzyw[r8]
            r14 = 0
        L_0x0206:
            if (r14 >= r8) goto L_0x0253
            r8 = r7[r14]
            if (r8 == 0) goto L_0x024a
            int[] r11 = r8.zzb
            int r9 = r11.length
            if (r9 != 0) goto L_0x0217
            r19 = r14
            r8 = 1
            r16 = 0
            goto L_0x024f
        L_0x0217:
            r10 = 1
            if (r9 != r10) goto L_0x0232
            com.google.android.gms.internal.ads.zzbm r8 = r8.zza
            com.google.android.gms.internal.ads.zzyx r9 = new com.google.android.gms.internal.ads.zzyx
            r16 = 0
            r22 = r11[r16]
            r24 = 0
            r25 = 0
            r23 = 0
            r20 = r9
            r21 = r8
            r20.<init>(r21, r22, r23, r24, r25)
            r19 = r14
            goto L_0x0246
        L_0x0232:
            r16 = 0
            com.google.android.gms.internal.ads.zzbm r10 = r8.zza
            java.lang.Object r8 = r5.get(r14)
            com.google.android.gms.internal.ads.zzfyq r8 = (com.google.android.gms.internal.ads.zzfyq) r8
            r12 = 0
            r9 = r2
            r13 = r3
            r19 = r14
            r14 = r8
            com.google.android.gms.internal.ads.zzxr r9 = r9.zza(r10, r11, r12, r13, r14)
        L_0x0246:
            r15[r19] = r9
        L_0x0248:
            r8 = 1
            goto L_0x024f
        L_0x024a:
            r19 = r14
            r16 = 0
            goto L_0x0248
        L_0x024f:
            int r14 = r19 + 1
            r8 = 2
            goto L_0x0206
        L_0x0253:
            r16 = 0
            com.google.android.gms.internal.ads.zzme[] r2 = new com.google.android.gms.internal.ads.zzme[r8]
            r3 = r16
        L_0x0259:
            if (r3 >= r8) goto L_0x0285
            int r5 = r0.zzc(r3)
            boolean r7 = r6.zze(r3)
            if (r7 != 0) goto L_0x0271
            com.google.android.gms.internal.ads.zzfyv r7 = r6.zzE
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r7.contains(r5)
            if (r5 == 0) goto L_0x0273
        L_0x0271:
            r5 = r4
            goto L_0x0280
        L_0x0273:
            int r5 = r0.zzc(r3)
            r7 = -2
            if (r5 == r7) goto L_0x027e
            r5 = r15[r3]
            if (r5 == 0) goto L_0x0271
        L_0x027e:
            com.google.android.gms.internal.ads.zzme r5 = com.google.android.gms.internal.ads.zzme.zza
        L_0x0280:
            r2[r3] = r5
            r5 = 1
            int r3 = r3 + r5
            goto L_0x0259
        L_0x0285:
            android.util.Pair r0 = android.util.Pair.create(r2, r15)
            return r0
        L_0x028a:
            r0 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x028a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzyu.zzd(com.google.android.gms.internal.ads.zzyz, int[][][], int[], com.google.android.gms.internal.ads.zzvh, com.google.android.gms.internal.ads.zzbl):android.util.Pair");
    }

    @Nullable
    public final zzmc zze() {
        return this;
    }

    public final zzyi zzf() {
        zzyi zzyi;
        synchronized (this.zzd) {
            zzyi = this.zze;
        }
        return zzyi;
    }

    public final void zzj() {
        zzym zzym;
        synchronized (this.zzd) {
            try {
                Thread thread = this.zzf;
                if (thread != null) {
                    zzdd.zzg(thread == Thread.currentThread(), "DefaultTrackSelector is accessed on the wrong thread.");
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (zzym = this.zzg) != null) {
            zzym.zza();
            this.zzg = null;
        }
        super.zzj();
    }

    public final void zzk(zze zze2) {
        if (!this.zzh.equals(zze2)) {
            this.zzh = zze2;
            zzu();
        }
    }

    public final void zzl(zzyh zzyh) {
        boolean z;
        zzyi zzyi = new zzyi(zzyh);
        synchronized (this.zzd) {
            z = !this.zze.equals(zzyi);
            this.zze = zzyi;
        }
        if (z) {
            if (zzyi.zzQ && this.zza == null) {
                zzea.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
            }
            zzs();
        }
    }

    public final boolean zzn() {
        return true;
    }
}
