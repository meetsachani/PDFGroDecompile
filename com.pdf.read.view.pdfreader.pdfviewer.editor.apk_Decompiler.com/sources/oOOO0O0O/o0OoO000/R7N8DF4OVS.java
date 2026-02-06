package oOOO0O0O.o0oOo000;

import android.text.SpannableStringBuilder;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;

public final class R7N8DF4OVS {
    public final long BsUTWEAMAI;
    public final long DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final R7N8DF4OVS OyIbF7L6XB;
    public final OyIbF7L6XB R7N8DF4OVS;
    public final String SJowARcXwM;
    public final String Wja3o2vx62;
    public final String cWbN6pumKk;
    private List<R7N8DF4OVS> children;
    public final boolean eyd3OXAZgV;
    private final HashMap<String, Integer> nodeEndsByRegion;
    private final HashMap<String, Integer> nodeStartsByRegion;
    @Nullable
    private final String[] styleIds;

    public R7N8DF4OVS(String str, String str2, long j, long j2, OyIbF7L6XB oyIbF7L6XB, String[] strArr, String str3, String str4, R7N8DF4OVS r7n8df4ovs) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = str2;
        this.SJowARcXwM = str4;
        this.R7N8DF4OVS = oyIbF7L6XB;
        this.styleIds = strArr;
        this.eyd3OXAZgV = str2 != null;
        this.DxDJysLV5r = j;
        this.BsUTWEAMAI = j2;
        str3.getClass();
        this.cWbN6pumKk = str3;
        this.OyIbF7L6XB = r7n8df4ovs;
        this.nodeStartsByRegion = new HashMap<>();
        this.nodeEndsByRegion = new HashMap<>();
    }

    public static SpannableStringBuilder R7N8DF4OVS(String str, TreeMap treeMap) {
        if (!treeMap.containsKey(str)) {
            C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
            hISPj7KHQ7.OooO0o(new SpannableStringBuilder());
            treeMap.put(str, hISPj7KHQ7);
        }
        CharSequence BsUTWEAMAI2 = ((C4560HISPj7KHQ7) treeMap.get(str)).BsUTWEAMAI();
        BsUTWEAMAI2.getClass();
        return (SpannableStringBuilder) BsUTWEAMAI2;
    }

    public static R7N8DF4OVS Wja3o2vx62(String str) {
        return new R7N8DF4OVS((String) null, str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).replaceAll("[ \t\\x0B\f\r]+", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR), C.TIME_UNSET, C.TIME_UNSET, (OyIbF7L6XB) null, (String[]) null, "", (String) null, (R7N8DF4OVS) null);
    }

    public final void BsUTWEAMAI(TreeSet treeSet, boolean z) {
        String str = this.HISPj7KHQ7;
        boolean equals = TtmlNode.TAG_P.equals(str);
        boolean equals2 = TtmlNode.TAG_DIV.equals(str);
        if (z || equals || (equals2 && this.SJowARcXwM != null)) {
            long j = this.DxDJysLV5r;
            if (j != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.BsUTWEAMAI;
            if (j2 != C.TIME_UNSET) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.children != null) {
            for (int i = 0; i < this.children.size(); i++) {
                this.children.get(i).BsUTWEAMAI(treeSet, z || equals);
            }
        }
    }

    public final int DxDJysLV5r() {
        List<R7N8DF4OVS> list = this.children;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final void HISPj7KHQ7(R7N8DF4OVS r7n8df4ovs) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(r7n8df4ovs);
    }

    public final void OooO00o(long j, boolean z, String str, TreeMap treeMap) {
        this.nodeStartsByRegion.clear();
        this.nodeEndsByRegion.clear();
        String str2 = this.HISPj7KHQ7;
        if (!TtmlNode.TAG_METADATA.equals(str2)) {
            String str3 = this.cWbN6pumKk;
            if (!"".equals(str3)) {
                str = str3;
            }
            if (this.eyd3OXAZgV && z) {
                SpannableStringBuilder R7N8DF4OVS2 = R7N8DF4OVS(str, treeMap);
                String str4 = this.Wja3o2vx62;
                str4.getClass();
                R7N8DF4OVS2.append(str4);
            } else if (TtmlNode.TAG_BR.equals(str2) && z) {
                R7N8DF4OVS(str, treeMap).append(10);
            } else if (cWbN6pumKk(j)) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    CharSequence BsUTWEAMAI2 = ((C4560HISPj7KHQ7) entry.getValue()).BsUTWEAMAI();
                    BsUTWEAMAI2.getClass();
                    this.nodeStartsByRegion.put((String) entry.getKey(), Integer.valueOf(BsUTWEAMAI2.length()));
                }
                boolean equals = TtmlNode.TAG_P.equals(str2);
                for (int i = 0; i < DxDJysLV5r(); i++) {
                    eyd3OXAZgV(i).OooO00o(j, z || equals, str, treeMap);
                }
                if (equals) {
                    SpannableStringBuilder R7N8DF4OVS3 = R7N8DF4OVS(str, treeMap);
                    int length = R7N8DF4OVS3.length() - 1;
                    while (length >= 0 && R7N8DF4OVS3.charAt(length) == ' ') {
                        length--;
                    }
                    if (length >= 0 && R7N8DF4OVS3.charAt(length) != 10) {
                        R7N8DF4OVS3.append(10);
                    }
                }
                for (Map.Entry entry2 : treeMap.entrySet()) {
                    CharSequence BsUTWEAMAI3 = ((C4560HISPj7KHQ7) entry2.getValue()).BsUTWEAMAI();
                    BsUTWEAMAI3.getClass();
                    this.nodeEndsByRegion.put((String) entry2.getKey(), Integer.valueOf(BsUTWEAMAI3.length()));
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e6  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0219  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0267 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB(long r17, java.util.Map r19, java.util.Map r20, java.lang.String r21, java.util.TreeMap r22) {
        /*
            r16 = this;
            r0 = r16
            r8 = r19
            r1 = -1
            boolean r2 = r16.cWbN6pumKk(r17)
            if (r2 != 0) goto L_0x000c
            return
        L_0x000c:
            java.lang.String r2 = ""
            java.lang.String r3 = r0.cWbN6pumKk
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0019
            r10 = r21
            goto L_0x001a
        L_0x0019:
            r10 = r3
        L_0x001a:
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r0.nodeEndsByRegion
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0024:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x026a
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r5 = r3.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.util.HashMap<java.lang.String, java.lang.Integer> r6 = r0.nodeStartsByRegion
            boolean r6 = r6.containsKey(r5)
            if (r6 == 0) goto L_0x004b
            java.util.HashMap<java.lang.String, java.lang.Integer> r6 = r0.nodeStartsByRegion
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
            if (r6 == r3) goto L_0x0262
            r11 = r22
            java.lang.Object r5 = r11.get(r5)
            oOOO0O0O.o0Oo0O0.HISPj7KHQ7 r5 = (oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7) r5
            r5.getClass()
            r12 = r20
            java.lang.Object r7 = r12.get(r10)
            oOOO0O0O.o0oOo000.cWbN6pumKk r7 = (oOOO0O0O.o0oOo000.cWbN6pumKk) r7
            r7.getClass()
            oOOO0O0O.o0oOo000.OyIbF7L6XB r13 = r0.R7N8DF4OVS
            java.lang.String[] r14 = r0.styleIds
            oOOO0O0O.o0oOo000.OyIbF7L6XB r13 = oOOO0O0O.o0oOo000.SJowARcXwM.HISPj7KHQ7(r13, r14, r8)
            java.lang.CharSequence r14 = r5.BsUTWEAMAI()
            android.text.SpannableStringBuilder r14 = (android.text.SpannableStringBuilder) r14
            if (r14 != 0) goto L_0x0086
            android.text.SpannableStringBuilder r14 = new android.text.SpannableStringBuilder
            r14.<init>()
            r5.OooO0o(r14)
        L_0x0086:
            if (r13 == 0) goto L_0x0266
            int r15 = r13.OooO0OO()
            r4 = 33
            if (r15 == r1) goto L_0x009c
            android.text.style.StyleSpan r15 = new android.text.style.StyleSpan
            int r9 = r13.OooO0OO()
            r15.<init>(r9)
            r14.setSpan(r15, r6, r3, r4)
        L_0x009c:
            boolean r9 = r13.OooO()
            if (r9 == 0) goto L_0x00aa
            android.text.style.StrikethroughSpan r9 = new android.text.style.StrikethroughSpan
            r9.<init>()
            r14.setSpan(r9, r6, r3, r4)
        L_0x00aa:
            boolean r9 = r13.OooOO0()
            if (r9 == 0) goto L_0x00b8
            android.text.style.UnderlineSpan r9 = new android.text.style.UnderlineSpan
            r9.<init>()
            r14.setSpan(r9, r6, r3, r4)
        L_0x00b8:
            boolean r9 = r13.OooO0oo()
            if (r9 == 0) goto L_0x00ca
            android.text.style.ForegroundColorSpan r9 = new android.text.style.ForegroundColorSpan
            int r15 = r13.eyd3OXAZgV()
            r9.<init>(r15)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r9, r6, r3)
        L_0x00ca:
            boolean r9 = r13.OooO0oO()
            if (r9 == 0) goto L_0x00dc
            android.text.style.BackgroundColorSpan r9 = new android.text.style.BackgroundColorSpan
            int r15 = r13.Wja3o2vx62()
            r9.<init>(r15)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r9, r6, r3)
        L_0x00dc:
            java.lang.String r9 = r13.DxDJysLV5r()
            if (r9 == 0) goto L_0x00ee
            android.text.style.TypefaceSpan r9 = new android.text.style.TypefaceSpan
            java.lang.String r15 = r13.DxDJysLV5r()
            r9.<init>(r15)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r9, r6, r3)
        L_0x00ee:
            oOOO0O0O.o0oOo000.Wja3o2vx62 r9 = r13.OooO0o()
            r15 = 2
            if (r9 == 0) goto L_0x011d
            oOOO0O0O.o0oOo000.Wja3o2vx62 r9 = r13.OooO0o()
            r9.getClass()
            int r4 = r9.HISPj7KHQ7
            if (r4 != r1) goto L_0x010d
            int r4 = r7.OooO00o
            if (r4 == r15) goto L_0x010a
            r7 = 1
            if (r4 != r7) goto L_0x0108
            goto L_0x010a
        L_0x0108:
            r4 = 1
            goto L_0x010b
        L_0x010a:
            r4 = 3
        L_0x010b:
            r7 = 1
            goto L_0x010f
        L_0x010d:
            int r7 = r9.Wja3o2vx62
        L_0x010f:
            r1 = -2
            int r9 = r9.eyd3OXAZgV
            if (r9 != r1) goto L_0x0115
            r9 = 1
        L_0x0115:
            oOOO0O0O.o0Oo0OO.DxDJysLV5r r1 = new oOOO0O0O.o0Oo0OO.DxDJysLV5r
            r1.<init>(r4, r7, r9)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r1, r6, r3)
        L_0x011d:
            int r1 = r13.OooO00o()
            if (r1 == r15) goto L_0x0137
            r4 = 3
            if (r1 == r4) goto L_0x012c
            r4 = 4
            if (r1 == r4) goto L_0x012c
        L_0x0129:
            r4 = -1
            goto L_0x01e0
        L_0x012c:
            oOOO0O0O.o0oOo000.HISPj7KHQ7 r1 = new oOOO0O0O.o0oOo000.HISPj7KHQ7
            r1.<init>()
            r4 = 33
            r14.setSpan(r1, r6, r3, r4)
            goto L_0x0129
        L_0x0137:
            oOOO0O0O.o0oOo000.R7N8DF4OVS r1 = r0.OyIbF7L6XB
        L_0x0139:
            if (r1 == 0) goto L_0x0150
            java.lang.String[] r7 = r1.styleIds
            oOOO0O0O.o0oOo000.OyIbF7L6XB r9 = r1.R7N8DF4OVS
            oOOO0O0O.o0oOo000.OyIbF7L6XB r7 = oOOO0O0O.o0oOo000.SJowARcXwM.HISPj7KHQ7(r9, r7, r8)
            if (r7 == 0) goto L_0x014d
            int r7 = r7.OooO00o()
            r9 = 1
            if (r7 != r9) goto L_0x014d
            goto L_0x0151
        L_0x014d:
            oOOO0O0O.o0oOo000.R7N8DF4OVS r1 = r1.OyIbF7L6XB
            goto L_0x0139
        L_0x0150:
            r1 = 0
        L_0x0151:
            if (r1 != 0) goto L_0x0154
            goto L_0x0129
        L_0x0154:
            java.util.ArrayDeque r7 = new java.util.ArrayDeque
            r7.<init>()
            r7.push(r1)
        L_0x015c:
            boolean r9 = r7.isEmpty()
            if (r9 != 0) goto L_0x018f
            java.lang.Object r9 = r7.pop()
            oOOO0O0O.o0oOo000.R7N8DF4OVS r9 = (oOOO0O0O.o0oOo000.R7N8DF4OVS) r9
            oOOO0O0O.o0oOo000.OyIbF7L6XB r4 = r9.R7N8DF4OVS
            java.lang.String[] r15 = r9.styleIds
            oOOO0O0O.o0oOo000.OyIbF7L6XB r4 = oOOO0O0O.o0oOo000.SJowARcXwM.HISPj7KHQ7(r4, r15, r8)
            if (r4 == 0) goto L_0x017b
            int r4 = r4.OooO00o()
            r15 = 3
            if (r4 != r15) goto L_0x017b
            r4 = r9
            goto L_0x0190
        L_0x017b:
            int r4 = r9.DxDJysLV5r()
            r15 = 1
            int r4 = r4 - r15
        L_0x0181:
            if (r4 < 0) goto L_0x018d
            oOOO0O0O.o0oOo000.R7N8DF4OVS r15 = r9.eyd3OXAZgV(r4)
            r7.push(r15)
            r15 = -1
            int r4 = r4 + r15
            goto L_0x0181
        L_0x018d:
            r15 = 2
            goto L_0x015c
        L_0x018f:
            r4 = 0
        L_0x0190:
            if (r4 != 0) goto L_0x0193
            goto L_0x0129
        L_0x0193:
            int r7 = r4.DxDJysLV5r()
            r9 = 1
            if (r7 != r9) goto L_0x01d8
            r7 = 0
            oOOO0O0O.o0oOo000.R7N8DF4OVS r9 = r4.eyd3OXAZgV(r7)
            java.lang.String r9 = r9.Wja3o2vx62
            if (r9 == 0) goto L_0x01d8
            oOOO0O0O.o0oOo000.R7N8DF4OVS r7 = r4.eyd3OXAZgV(r7)
            java.lang.String r7 = r7.Wja3o2vx62
            int r9 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            java.lang.String[] r9 = r4.styleIds
            oOOO0O0O.o0oOo000.OyIbF7L6XB r4 = r4.R7N8DF4OVS
            oOOO0O0O.o0oOo000.OyIbF7L6XB r4 = oOOO0O0O.o0oOo000.SJowARcXwM.HISPj7KHQ7(r4, r9, r8)
            if (r4 == 0) goto L_0x01bb
            int r15 = r4.OyIbF7L6XB()
            r4 = -1
            goto L_0x01bd
        L_0x01bb:
            r4 = -1
            r15 = -1
        L_0x01bd:
            if (r15 != r4) goto L_0x01cd
            java.lang.String[] r9 = r1.styleIds
            oOOO0O0O.o0oOo000.OyIbF7L6XB r1 = r1.R7N8DF4OVS
            oOOO0O0O.o0oOo000.OyIbF7L6XB r1 = oOOO0O0O.o0oOo000.SJowARcXwM.HISPj7KHQ7(r1, r9, r8)
            if (r1 == 0) goto L_0x01cd
            int r15 = r1.OyIbF7L6XB()
        L_0x01cd:
            oOOO0O0O.o0Oo0OO.eyd3OXAZgV r1 = new oOOO0O0O.o0Oo0OO.eyd3OXAZgV
            r1.<init>(r7, r15)
            r7 = 33
            r14.setSpan(r1, r6, r3, r7)
            goto L_0x01e0
        L_0x01d8:
            r4 = -1
            java.lang.String r1 = "TtmlRenderUtil"
            java.lang.String r7 = "Skipping rubyText node without exactly one text child."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.BsUTWEAMAI(r1, r7)
        L_0x01e0:
            boolean r1 = r13.OooO0o0()
            if (r1 == 0) goto L_0x01ee
            oOOO0O0O.o0Oo0OO.HISPj7KHQ7 r1 = new oOOO0O0O.o0Oo0OO.HISPj7KHQ7
            r1.<init>()
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r1, r6, r3)
        L_0x01ee:
            int r1 = r13.R7N8DF4OVS()
            r7 = 1120403456(0x42c80000, float:100.0)
            r9 = 1
            if (r1 == r9) goto L_0x0219
            r9 = 2
            if (r1 == r9) goto L_0x020c
            r9 = 3
            if (r1 == r9) goto L_0x01fe
            goto L_0x0227
        L_0x01fe:
            android.text.style.RelativeSizeSpan r1 = new android.text.style.RelativeSizeSpan
            float r9 = r13.BsUTWEAMAI()
            float r9 = r9 / r7
            r1.<init>(r9)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r1, r6, r3)
            goto L_0x0227
        L_0x020c:
            android.text.style.RelativeSizeSpan r1 = new android.text.style.RelativeSizeSpan
            float r9 = r13.BsUTWEAMAI()
            r1.<init>(r9)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r1, r6, r3)
            goto L_0x0227
        L_0x0219:
            android.text.style.AbsoluteSizeSpan r1 = new android.text.style.AbsoluteSizeSpan
            float r9 = r13.BsUTWEAMAI()
            int r9 = (int) r9
            r15 = 1
            r1.<init>(r9, r15)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OooO0oO(r14, r1, r6, r3)
        L_0x0227:
            java.lang.String r1 = "p"
            java.lang.String r3 = r0.HISPj7KHQ7
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0267
            float r1 = r13.OooO0O0()
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x0247
            float r1 = r13.OooO0O0()
            r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r1 = r1 * r3
            float r1 = r1 / r7
            r5.OooO0Oo(r1)
        L_0x0247:
            android.text.Layout$Alignment r1 = r13.OooO0Oo()
            if (r1 == 0) goto L_0x0254
            android.text.Layout$Alignment r1 = r13.OooO0Oo()
            r5.OooO0oO(r1)
        L_0x0254:
            android.text.Layout$Alignment r1 = r13.SJowARcXwM()
            if (r1 == 0) goto L_0x0267
            android.text.Layout$Alignment r1 = r13.SJowARcXwM()
            r5.OooO00o(r1)
            goto L_0x0267
        L_0x0262:
            r12 = r20
            r11 = r22
        L_0x0266:
            r4 = r1
        L_0x0267:
            r1 = r4
            goto L_0x0024
        L_0x026a:
            r12 = r20
            r11 = r22
            r7 = 0
            r9 = r7
        L_0x0270:
            int r1 = r16.DxDJysLV5r()
            if (r9 >= r1) goto L_0x0289
            oOOO0O0O.o0oOo000.R7N8DF4OVS r1 = r0.eyd3OXAZgV(r9)
            r2 = r17
            r4 = r19
            r5 = r20
            r6 = r10
            r7 = r22
            r1.OyIbF7L6XB(r2, r4, r5, r6, r7)
            r1 = 1
            int r9 = r9 + r1
            goto L_0x0270
        L_0x0289:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo000.R7N8DF4OVS.OyIbF7L6XB(long, java.util.Map, java.util.Map, java.lang.String, java.util.TreeMap):void");
    }

    public final void SJowARcXwM(long j, String str, ArrayList arrayList) {
        String str2;
        String str3 = this.cWbN6pumKk;
        if (!"".equals(str3)) {
            str = str3;
        }
        if (!cWbN6pumKk(j) || !TtmlNode.TAG_DIV.equals(this.HISPj7KHQ7) || (str2 = this.SJowARcXwM) == null) {
            for (int i = 0; i < DxDJysLV5r(); i++) {
                eyd3OXAZgV(i).SJowARcXwM(j, str, arrayList);
            }
            return;
        }
        OooOOO0.OooOOOO(str, str2, arrayList);
    }

    public final boolean cWbN6pumKk(long j) {
        long j2 = this.DxDJysLV5r;
        int i = (j2 > C.TIME_UNSET ? 1 : (j2 == C.TIME_UNSET ? 0 : -1));
        long j3 = this.BsUTWEAMAI;
        return (i == 0 && j3 == C.TIME_UNSET) || (j2 <= j && j3 == C.TIME_UNSET) || ((j2 == C.TIME_UNSET && j < j3) || (j2 <= j && j < j3));
    }

    public final R7N8DF4OVS eyd3OXAZgV(int i) {
        List<R7N8DF4OVS> list = this.children;
        if (list != null) {
            return list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }
}
