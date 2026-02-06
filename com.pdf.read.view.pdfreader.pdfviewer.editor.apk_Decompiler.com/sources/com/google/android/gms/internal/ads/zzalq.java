package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

final class zzalq {
    @Nullable
    public final String zza;
    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final long zzd;
    public final long zze;
    @Nullable
    public final zzalw zzf;
    public final String zzg;
    @Nullable
    public final String zzh;
    @Nullable
    public final zzalq zzi;
    @Nullable
    private final String[] zzj;
    private final HashMap zzk;
    private final HashMap zzl;
    private List zzm;

    private zzalq(@Nullable String str, @Nullable String str2, long j, long j2, @Nullable zzalw zzalw, @Nullable String[] strArr, String str3, @Nullable String str4, @Nullable zzalq zzalq) {
        this.zza = str;
        this.zzb = str2;
        this.zzh = str4;
        this.zzf = zzalw;
        this.zzj = strArr;
        this.zzc = str2 != null;
        this.zzd = j;
        this.zze = j2;
        str3.getClass();
        this.zzg = str3;
        this.zzi = zzalq;
        this.zzk = new HashMap();
        this.zzl = new HashMap();
    }

    public static zzalq zzb(@Nullable String str, long j, long j2, @Nullable zzalw zzalw, @Nullable String[] strArr, String str2, @Nullable String str3, @Nullable zzalq zzalq) {
        return new zzalq(str, (String) null, j, j2, zzalw, strArr, str2, str3, zzalq);
    }

    public static zzalq zzc(String str) {
        return new zzalq((String) null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replaceAll("[ \t\\x0B\f\r]+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), C.TIME_UNSET, C.TIME_UNSET, (zzalw) null, (String[]) null, "", (String) null, (zzalq) null);
    }

    private static SpannableStringBuilder zzi(String str, Map map) {
        if (!map.containsKey(str)) {
            zzcs zzcs = new zzcs();
            zzcs.zzl(new SpannableStringBuilder());
            map.put(str, zzcs);
        }
        CharSequence zzr = ((zzcs) map.get(str)).zzr();
        zzr.getClass();
        return (SpannableStringBuilder) zzr;
    }

    private final void zzj(TreeSet treeSet, boolean z) {
        String str = this.zza;
        boolean equals = TtmlNode.TAG_P.equals(str);
        boolean equals2 = TtmlNode.TAG_DIV.equals(str);
        if (z || equals || (equals2 && this.zzh != null)) {
            long j = this.zzd;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.zze;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.zzm != null) {
            for (int i = 0; i < this.zzm.size(); i++) {
                zzalq zzalq = (zzalq) this.zzm.get(i);
                boolean z2 = true;
                if (!z && !equals) {
                    z2 = false;
                }
                zzalq.zzj(treeSet, z2);
            }
        }
    }

    private final void zzk(long j, String str, List list) {
        String str2;
        String str3 = this.zzg;
        if (true != "".equals(str3)) {
            str = str3;
        }
        if (!zzg(j) || !TtmlNode.TAG_DIV.equals(this.zza) || (str2 = this.zzh) == null) {
            for (int i = 0; i < zza(); i++) {
                zzd(i).zzk(j, str, list);
            }
            return;
        }
        list.add(new Pair(str, str2));
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x01fc  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x021d  */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x0237  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void zzl(long r18, java.util.Map r20, java.util.Map r21, java.lang.String r22, java.util.Map r23) {
        /*
            r17 = this;
            r0 = r17
            r8 = r20
            r1 = -1
            r9 = 1
            boolean r2 = r17.zzg(r18)
            if (r2 != 0) goto L_0x000e
            goto L_0x0292
        L_0x000e:
            java.lang.String r2 = r0.zzg
            java.lang.String r3 = ""
            boolean r3 = r3.equals(r2)
            if (r9 == r3) goto L_0x001a
            r10 = r2
            goto L_0x001c
        L_0x001a:
            r10 = r22
        L_0x001c:
            java.util.HashMap r2 = r0.zzl
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0026:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0273
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.util.HashMap r6 = r0.zzk
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L_0x004b
            java.lang.Object r6 = r6.get(r5)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            goto L_0x004c
        L_0x004b:
            r6 = 0
        L_0x004c:
            java.lang.Object r3 = r3.getValue()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            if (r6 == r3) goto L_0x026d
            r11 = r23
            java.lang.Object r5 = r11.get(r5)
            com.google.android.gms.internal.ads.zzcs r5 = (com.google.android.gms.internal.ads.zzcs) r5
            r5.getClass()
            r12 = r21
            java.lang.Object r7 = r12.get(r10)
            com.google.android.gms.internal.ads.zzalu r7 = (com.google.android.gms.internal.ads.zzalu) r7
            r7.getClass()
            int r7 = r7.zzj
            com.google.android.gms.internal.ads.zzalw r13 = r0.zzf
            java.lang.String[] r14 = r0.zzj
            com.google.android.gms.internal.ads.zzalw r13 = com.google.android.gms.internal.ads.zzalv.zza(r13, r14, r8)
            java.lang.CharSequence r14 = r5.zzr()
            android.text.SpannableStringBuilder r14 = (android.text.SpannableStringBuilder) r14
            if (r14 != 0) goto L_0x0088
            android.text.SpannableStringBuilder r14 = new android.text.SpannableStringBuilder
            r14.<init>()
            r5.zzl(r14)
        L_0x0088:
            if (r13 == 0) goto L_0x0026
            com.google.android.gms.internal.ads.zzalq r15 = r0.zzi
            int r4 = r13.zzh()
            r9 = 33
            if (r4 == r1) goto L_0x00a0
            android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
            int r1 = r13.zzh()
            r4.<init>(r1)
            r14.setSpan(r4, r6, r3, r9)
        L_0x00a0:
            boolean r1 = r13.zzM()
            if (r1 == 0) goto L_0x00ae
            android.text.style.StrikethroughSpan r1 = new android.text.style.StrikethroughSpan
            r1.<init>()
            r14.setSpan(r1, r6, r3, r9)
        L_0x00ae:
            boolean r1 = r13.zzN()
            if (r1 == 0) goto L_0x00bc
            android.text.style.UnderlineSpan r1 = new android.text.style.UnderlineSpan
            r1.<init>()
            r14.setSpan(r1, r6, r3, r9)
        L_0x00bc:
            boolean r1 = r13.zzL()
            if (r1 == 0) goto L_0x00ce
            android.text.style.ForegroundColorSpan r1 = new android.text.style.ForegroundColorSpan
            int r4 = r13.zzd()
            r1.<init>(r4)
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r9)
        L_0x00ce:
            boolean r1 = r13.zzK()
            if (r1 == 0) goto L_0x00e0
            android.text.style.BackgroundColorSpan r1 = new android.text.style.BackgroundColorSpan
            int r4 = r13.zzc()
            r1.<init>(r4)
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r9)
        L_0x00e0:
            java.lang.String r1 = r13.zzG()
            if (r1 == 0) goto L_0x00f2
            android.text.style.TypefaceSpan r1 = new android.text.style.TypefaceSpan
            java.lang.String r4 = r13.zzG()
            r1.<init>(r4)
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r9)
        L_0x00f2:
            com.google.android.gms.internal.ads.zzalp r1 = r13.zzk()
            r4 = 2
            if (r1 == 0) goto L_0x0125
            com.google.android.gms.internal.ads.zzalp r1 = r13.zzk()
            r1.getClass()
            int r9 = r1.zza
            r16 = r2
            r2 = -1
            if (r9 != r2) goto L_0x0112
            if (r7 == r4) goto L_0x010c
            r2 = 1
            if (r7 != r2) goto L_0x010e
        L_0x010c:
            r2 = 3
            goto L_0x010f
        L_0x010e:
            r2 = 1
        L_0x010f:
            r9 = r2
            r2 = 1
            goto L_0x0114
        L_0x0112:
            int r2 = r1.zzb
        L_0x0114:
            int r1 = r1.zzc
            r7 = -2
            if (r1 != r7) goto L_0x011a
            r1 = 1
        L_0x011a:
            com.google.android.gms.internal.ads.zzdb r7 = new com.google.android.gms.internal.ads.zzdb
            r7.<init>(r9, r2, r1)
            r1 = 33
            com.google.android.gms.internal.ads.zzda.zzb(r14, r7, r6, r3, r1)
            goto L_0x0127
        L_0x0125:
            r16 = r2
        L_0x0127:
            int r1 = r13.zzg()
            if (r1 == r4) goto L_0x0141
            r2 = 3
            if (r1 == r2) goto L_0x0136
            r2 = 4
            if (r1 == r2) goto L_0x0136
        L_0x0133:
            r4 = -1
            goto L_0x01e3
        L_0x0136:
            com.google.android.gms.internal.ads.zzalo r1 = new com.google.android.gms.internal.ads.zzalo
            r1.<init>()
            r2 = 33
            r14.setSpan(r1, r6, r3, r2)
            goto L_0x0133
        L_0x0141:
            if (r15 == 0) goto L_0x0157
            com.google.android.gms.internal.ads.zzalw r2 = r15.zzf
            java.lang.String[] r7 = r15.zzj
            com.google.android.gms.internal.ads.zzalw r2 = com.google.android.gms.internal.ads.zzalv.zza(r2, r7, r8)
            if (r2 == 0) goto L_0x0154
            int r2 = r2.zzg()
            r7 = 1
            if (r2 == r7) goto L_0x0158
        L_0x0154:
            com.google.android.gms.internal.ads.zzalq r15 = r15.zzi
            goto L_0x0141
        L_0x0157:
            r15 = 0
        L_0x0158:
            if (r15 == 0) goto L_0x0133
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r2.push(r15)
        L_0x0162:
            boolean r7 = r2.isEmpty()
            if (r7 != 0) goto L_0x0193
            java.lang.Object r7 = r2.pop()
            com.google.android.gms.internal.ads.zzalq r7 = (com.google.android.gms.internal.ads.zzalq) r7
            com.google.android.gms.internal.ads.zzalw r9 = r7.zzf
            java.lang.String[] r1 = r7.zzj
            com.google.android.gms.internal.ads.zzalw r1 = com.google.android.gms.internal.ads.zzalv.zza(r9, r1, r8)
            if (r1 == 0) goto L_0x0181
            int r1 = r1.zzg()
            r9 = 3
            if (r1 != r9) goto L_0x0181
            r1 = r7
            goto L_0x0194
        L_0x0181:
            int r1 = r7.zza()
            r9 = -1
            int r1 = r1 + r9
        L_0x0187:
            if (r1 < 0) goto L_0x0162
            com.google.android.gms.internal.ads.zzalq r4 = r7.zzd(r1)
            r2.push(r4)
            int r1 = r1 + r9
            r4 = 2
            goto L_0x0187
        L_0x0193:
            r1 = 0
        L_0x0194:
            if (r1 == 0) goto L_0x0133
            int r2 = r1.zza()
            r4 = 1
            if (r2 != r4) goto L_0x01db
            r2 = 0
            com.google.android.gms.internal.ads.zzalq r4 = r1.zzd(r2)
            java.lang.String r4 = r4.zzb
            if (r4 == 0) goto L_0x01db
            com.google.android.gms.internal.ads.zzalq r2 = r1.zzd(r2)
            java.lang.String r2 = r2.zzb
            java.lang.String r4 = com.google.android.gms.internal.ads.zzex.zza
            com.google.android.gms.internal.ads.zzalw r4 = r1.zzf
            java.lang.String[] r1 = r1.zzj
            com.google.android.gms.internal.ads.zzalw r1 = com.google.android.gms.internal.ads.zzalv.zza(r4, r1, r8)
            if (r1 == 0) goto L_0x01be
            int r1 = r1.zzf()
        L_0x01bc:
            r4 = -1
            goto L_0x01c0
        L_0x01be:
            r1 = -1
            goto L_0x01bc
        L_0x01c0:
            if (r1 != r4) goto L_0x01d0
            com.google.android.gms.internal.ads.zzalw r7 = r15.zzf
            java.lang.String[] r9 = r15.zzj
            com.google.android.gms.internal.ads.zzalw r7 = com.google.android.gms.internal.ads.zzalv.zza(r7, r9, r8)
            if (r7 == 0) goto L_0x01d0
            int r1 = r7.zzf()
        L_0x01d0:
            com.google.android.gms.internal.ads.zzcz r7 = new com.google.android.gms.internal.ads.zzcz
            r7.<init>(r2, r1)
            r1 = 33
            r14.setSpan(r7, r6, r3, r1)
            goto L_0x01e3
        L_0x01db:
            r4 = -1
            java.lang.String r1 = "TtmlRenderUtil"
            java.lang.String r2 = "Skipping rubyText node without exactly one text child."
            com.google.android.gms.internal.ads.zzea.zze(r1, r2)
        L_0x01e3:
            boolean r1 = r13.zzJ()
            if (r1 == 0) goto L_0x01f3
            com.google.android.gms.internal.ads.zzcy r1 = new com.google.android.gms.internal.ads.zzcy
            r1.<init>()
            r2 = 33
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r2)
        L_0x01f3:
            int r1 = r13.zze()
            r2 = 1120403456(0x42c80000, float:100.0)
            r7 = 1
            if (r1 == r7) goto L_0x021d
            r7 = 2
            if (r1 == r7) goto L_0x020e
            r7 = 3
            if (r1 == r7) goto L_0x0203
            goto L_0x022d
        L_0x0203:
            float r1 = r13.zza()
            float r1 = r1 / r2
            r7 = 33
            com.google.android.gms.internal.ads.zzda.zza(r14, r1, r6, r3, r7)
            goto L_0x022d
        L_0x020e:
            r7 = 33
            android.text.style.RelativeSizeSpan r1 = new android.text.style.RelativeSizeSpan
            float r9 = r13.zza()
            r1.<init>(r9)
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r7)
            goto L_0x022d
        L_0x021d:
            r7 = 33
            android.text.style.AbsoluteSizeSpan r1 = new android.text.style.AbsoluteSizeSpan
            float r9 = r13.zza()
            int r9 = (int) r9
            r15 = 1
            r1.<init>(r9, r15)
            com.google.android.gms.internal.ads.zzda.zzb(r14, r1, r6, r3, r7)
        L_0x022d:
            java.lang.String r1 = r0.zza
            java.lang.String r3 = "p"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L_0x0267
            float r1 = r13.zzb()
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x024d
            float r1 = r13.zzb()
            r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r1 = r1 * r3
            float r1 = r1 / r2
            r5.zzj(r1)
        L_0x024d:
            android.text.Layout$Alignment r1 = r13.zzj()
            if (r1 == 0) goto L_0x025a
            android.text.Layout$Alignment r1 = r13.zzj()
            r5.zzm(r1)
        L_0x025a:
            android.text.Layout$Alignment r1 = r13.zzi()
            if (r1 == 0) goto L_0x0267
            android.text.Layout$Alignment r1 = r13.zzi()
            r5.zzg(r1)
        L_0x0267:
            r1 = r4
            r2 = r16
            r9 = 1
            goto L_0x0026
        L_0x026d:
            r12 = r21
            r11 = r23
            goto L_0x0026
        L_0x0273:
            r12 = r21
            r11 = r23
            r2 = 0
            r9 = r2
        L_0x0279:
            int r1 = r17.zza()
            if (r9 >= r1) goto L_0x0292
            com.google.android.gms.internal.ads.zzalq r1 = r0.zzd(r9)
            r2 = r18
            r4 = r20
            r5 = r21
            r6 = r10
            r7 = r23
            r1.zzl(r2, r4, r5, r6, r7)
            r1 = 1
            int r9 = r9 + r1
            goto L_0x0279
        L_0x0292:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalq.zzl(long, java.util.Map, java.util.Map, java.lang.String, java.util.Map):void");
    }

    private final void zzm(long j, boolean z, String str, Map map) {
        Map map2 = map;
        HashMap hashMap = this.zzk;
        hashMap.clear();
        HashMap hashMap2 = this.zzl;
        hashMap2.clear();
        String str2 = this.zza;
        if (!TtmlNode.TAG_METADATA.equals(str2)) {
            String str3 = this.zzg;
            String str4 = true != "".equals(str3) ? str3 : str;
            if (this.zzc && z) {
                SpannableStringBuilder zzi2 = zzi(str4, map2);
                String str5 = this.zzb;
                str5.getClass();
                zzi2.append(str5);
            } else if (TtmlNode.TAG_BR.equals(str2) && z) {
                zzi(str4, map2).append(10);
            } else if (zzg(j)) {
                for (Map.Entry entry : map.entrySet()) {
                    CharSequence zzr = ((zzcs) entry.getValue()).zzr();
                    zzr.getClass();
                    hashMap.put((String) entry.getKey(), Integer.valueOf(zzr.length()));
                }
                boolean equals = TtmlNode.TAG_P.equals(str2);
                for (int i = 0; i < zza(); i++) {
                    zzd(i).zzm(j, z || equals, str4, map);
                }
                if (equals) {
                    SpannableStringBuilder zzi3 = zzi(str4, map2);
                    int length = zzi3.length();
                    do {
                        length--;
                        if (length < 0 || zzi3.charAt(length) != ' ') {
                            if (length >= 0 && zzi3.charAt(length) != 10) {
                                zzi3.append(10);
                            }
                        }
                        length--;
                        break;
                    } while (zzi3.charAt(length) != ' ');
                    zzi3.append(10);
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    CharSequence zzr2 = ((zzcs) entry2.getValue()).zzr();
                    zzr2.getClass();
                    hashMap2.put((String) entry2.getKey(), Integer.valueOf(zzr2.length()));
                }
            }
        }
    }

    public final int zza() {
        List list = this.zzm;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final zzalq zzd(int i) {
        List list = this.zzm;
        if (list != null) {
            return (zzalq) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    public final List zze(long j, Map map, Map map2, Map map3) {
        ArrayList arrayList = new ArrayList();
        String str = this.zzg;
        zzk(j, str, arrayList);
        TreeMap treeMap = new TreeMap();
        long j2 = j;
        zzm(j2, false, str, treeMap);
        zzl(j2, map, map2, str, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair pair = (Pair) arrayList.get(i);
            String str2 = (String) map3.get(pair.second);
            if (str2 != null) {
                byte[] decode = Base64.decode(str2, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                zzalu zzalu = (zzalu) map2.get(pair.first);
                zzalu.getClass();
                zzcs zzcs = new zzcs();
                zzcs.zzc(decodeByteArray);
                zzcs.zzh(zzalu.zzb);
                zzcs.zzi(0);
                zzcs.zze(zzalu.zzc, 0);
                zzcs.zzf(zzalu.zze);
                zzcs.zzk(zzalu.zzf);
                zzcs.zzd(zzalu.zzg);
                zzcs.zzo(zzalu.zzj);
                arrayList2.add(zzcs.zzq());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            zzalu zzalu2 = (zzalu) map2.get(entry.getKey());
            zzalu2.getClass();
            zzcs zzcs2 = (zzcs) entry.getValue();
            CharSequence zzr = zzcs2.zzr();
            zzr.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) zzr;
            for (zzalo zzalo : (zzalo[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), zzalo.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(zzalo), spannableStringBuilder.getSpanEnd(zzalo), "");
            }
            int i2 = 0;
            while (i2 < spannableStringBuilder.length()) {
                int i3 = i2 + 1;
                if (spannableStringBuilder.charAt(i2) == ' ') {
                    int i4 = i3;
                    while (i4 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i4) == ' ') {
                        i4++;
                    }
                    int i5 = i4 - i3;
                    if (i5 > 0) {
                        spannableStringBuilder.delete(i2, i5 + i2);
                    }
                }
                i2 = i3;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            int i6 = 0;
            while (i6 < spannableStringBuilder.length() - 1) {
                int i7 = i6 + 1;
                if (spannableStringBuilder.charAt(i6) == 10 && spannableStringBuilder.charAt(i7) == ' ') {
                    spannableStringBuilder.delete(i7, i6 + 2);
                }
                i6 = i7;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            int i8 = 0;
            while (i8 < spannableStringBuilder.length() - 1) {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i8) == ' ' && spannableStringBuilder.charAt(i9) == 10) {
                    spannableStringBuilder.delete(i8, i9);
                }
                i8 = i9;
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == 10) {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            zzcs2.zze(zzalu2.zzc, zzalu2.zzd);
            zzcs2.zzf(zzalu2.zze);
            zzcs2.zzh(zzalu2.zzb);
            zzcs2.zzk(zzalu2.zzf);
            zzcs2.zzn(zzalu2.zzi, zzalu2.zzh);
            zzcs2.zzo(zzalu2.zzj);
            arrayList2.add(zzcs2.zzq());
        }
        return arrayList2;
    }

    public final void zzf(zzalq zzalq) {
        if (this.zzm == null) {
            this.zzm = new ArrayList();
        }
        this.zzm.add(zzalq);
    }

    public final boolean zzg(long j) {
        long j2 = this.zzd;
        if (j2 == C.TIME_UNSET) {
            if (this.zze == C.TIME_UNSET) {
                return true;
            }
            j2 = -9223372036854775807L;
        }
        int i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
        if (i <= 0 && this.zze == C.TIME_UNSET) {
            return true;
        }
        if (j2 == C.TIME_UNSET && j < this.zze) {
            return true;
        }
        if (i <= 0) {
            return j < this.zze;
        }
        return false;
    }

    public final long[] zzh() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        zzj(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            jArr[i] = ((Long) it2.next()).longValue();
            i++;
        }
        return jArr;
    }
}
