package oOOO0O0O.o0oOo000;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import oOOO0O0O.o0Oo0O0.C4560HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OooO00o implements oOOO0O0O.o0Oo0O0.OooO00o {
    private final long[] eventTimesUs;
    private final Map<String, OyIbF7L6XB> globalStyles;
    private final Map<String, String> imageMap;
    private final Map<String, cWbN6pumKk> regionMap;
    private final R7N8DF4OVS root;

    public OooO00o(R7N8DF4OVS r7n8df4ovs, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.root = r7n8df4ovs;
        this.regionMap = hashMap2;
        this.imageMap = hashMap3;
        this.globalStyles = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i = 0;
        r7n8df4ovs.BsUTWEAMAI(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it2 = treeSet.iterator();
        while (it2.hasNext()) {
            jArr[i] = ((Long) it2.next()).longValue();
            i++;
        }
        this.eventTimesUs = jArr;
    }

    public final List getCues(long j) {
        R7N8DF4OVS r7n8df4ovs = this.root;
        Map<String, OyIbF7L6XB> map = this.globalStyles;
        Map<String, cWbN6pumKk> map2 = this.regionMap;
        Map<String, String> map3 = this.imageMap;
        r7n8df4ovs.getClass();
        ArrayList arrayList = new ArrayList();
        r7n8df4ovs.SJowARcXwM(j, r7n8df4ovs.cWbN6pumKk, arrayList);
        TreeMap treeMap = new TreeMap();
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        long j2 = j;
        r7n8df4ovs2.OooO00o(j2, false, r7n8df4ovs.cWbN6pumKk, treeMap);
        r7n8df4ovs2.OyIbF7L6XB(j2, map, map2, r7n8df4ovs.cWbN6pumKk, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            String str = map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                cWbN6pumKk cwbn6pumkk = map2.get(pair.first);
                cwbn6pumkk.getClass();
                C4560HISPj7KHQ7 hISPj7KHQ7 = new C4560HISPj7KHQ7();
                hISPj7KHQ7.R7N8DF4OVS(decodeByteArray);
                hISPj7KHQ7.OooO0O0(cwbn6pumkk.Wja3o2vx62);
                hISPj7KHQ7.OooO0OO(0);
                hISPj7KHQ7.SJowARcXwM(cwbn6pumkk.eyd3OXAZgV, 0);
                hISPj7KHQ7.OyIbF7L6XB(cwbn6pumkk.BsUTWEAMAI);
                hISPj7KHQ7.OooO0o0(cwbn6pumkk.R7N8DF4OVS);
                hISPj7KHQ7.cWbN6pumKk(cwbn6pumkk.cWbN6pumKk);
                hISPj7KHQ7.OooO(cwbn6pumkk.OooO00o);
                arrayList2.add(hISPj7KHQ7.HISPj7KHQ7());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            cWbN6pumKk cwbn6pumkk2 = map2.get(entry.getKey());
            cwbn6pumkk2.getClass();
            C4560HISPj7KHQ7 hISPj7KHQ72 = (C4560HISPj7KHQ7) entry.getValue();
            CharSequence BsUTWEAMAI = hISPj7KHQ72.BsUTWEAMAI();
            BsUTWEAMAI.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) BsUTWEAMAI;
            for (C4823HISPj7KHQ7 hISPj7KHQ73 : (C4823HISPj7KHQ7[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), C4823HISPj7KHQ7.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(hISPj7KHQ73), spannableStringBuilder.getSpanEnd(hISPj7KHQ73), "");
            }
            for (int i = 0; i < spannableStringBuilder.length(); i++) {
                if (spannableStringBuilder.charAt(i) == ' ') {
                    int i2 = i + 1;
                    int i3 = i2;
                    while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                        i3++;
                    }
                    int i4 = i3 - i2;
                    if (i4 > 0) {
                        spannableStringBuilder.delete(i, i4 + i);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
                if (spannableStringBuilder.charAt(i5) == 10) {
                    int i6 = i5 + 1;
                    if (spannableStringBuilder.charAt(i6) == ' ') {
                        spannableStringBuilder.delete(i6, i5 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
                if (spannableStringBuilder.charAt(i7) == ' ') {
                    int i8 = i7 + 1;
                    if (spannableStringBuilder.charAt(i8) == 10) {
                        spannableStringBuilder.delete(i7, i8);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == 10) {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            hISPj7KHQ72.SJowARcXwM(cwbn6pumkk2.eyd3OXAZgV, cwbn6pumkk2.DxDJysLV5r);
            hISPj7KHQ72.OyIbF7L6XB(cwbn6pumkk2.BsUTWEAMAI);
            hISPj7KHQ72.OooO0O0(cwbn6pumkk2.Wja3o2vx62);
            hISPj7KHQ72.OooO0o0(cwbn6pumkk2.R7N8DF4OVS);
            hISPj7KHQ72.OooO0oo(cwbn6pumkk2.OyIbF7L6XB, cwbn6pumkk2.SJowARcXwM);
            hISPj7KHQ72.OooO(cwbn6pumkk2.OooO00o);
            arrayList2.add(hISPj7KHQ72.HISPj7KHQ7());
        }
        return arrayList2;
    }

    public final long getEventTime(int i) {
        return this.eventTimesUs[i];
    }

    public final int getEventTimeCount() {
        return this.eventTimesUs.length;
    }

    public final int getNextEventTimeIndex(long j) {
        int Wja3o2vx62 = C4650Oooo0o0.Wja3o2vx62(this.eventTimesUs, j, false);
        if (Wja3o2vx62 < this.eventTimesUs.length) {
            return Wja3o2vx62;
        }
        return -1;
    }
}
