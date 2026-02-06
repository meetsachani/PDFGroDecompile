package com.inmobi.media;

import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

public final class C8 extends D7 {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public int E;
    public HashMap F;
    public final boolean x;
    public final ArrayList y = new ArrayList();
    public boolean z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8(String str, String str2, B8 b8, C5893kd kdVar, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, ArrayList arrayList, boolean z7) {
        super(str, str2, ShareConstants.VIDEO_URL, (E7) b8, 16);
        C5893kd kdVar2 = kdVar;
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(b8, "assetStyle");
        this.x = z7;
        this.e = kdVar2;
        this.g = "EXTERNAL";
        this.z = z2;
        this.A = z3;
        this.B = z4;
        this.C = z5;
        Map map = null;
        this.p = kdVar2 != null ? ((C5878jd) kdVar2).k : null;
        ArrayList<C6033u8> arrayList2 = kdVar2 != null ? ((C5878jd) kdVar2).h : null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C6033u8 u8Var = (C6033u8) it2.next();
                if ("OMID_VIEWABILITY".equals(u8Var.f4576b)) {
                    map = u8Var.c;
                    if (!TextUtils.isEmpty(u8Var.d) && C8259OooOO0O.OoooO0(arrayList2)) {
                        arrayList2.add(u8Var);
                    }
                } else if (C8259OooOO0O.OoooO0(arrayList2)) {
                    arrayList2.add(u8Var);
                }
            }
        }
        if (arrayList2 != null) {
            for (C6033u8 u8Var2 : arrayList2) {
                if ("OMID_VIEWABILITY".equals(u8Var2.f4576b)) {
                    u8Var2.c = map;
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            this.s.addAll(arrayList2);
        }
        HashMap hashMap = this.t;
        hashMap.put("placementType", (byte) 0);
        hashMap.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        hashMap.put("visible", bool);
        hashMap.put("seekPosition", 0);
        hashMap.put("didStartPlaying", bool);
        hashMap.put("didPause", bool);
        hashMap.put("didCompleteQ1", bool);
        hashMap.put("didCompleteQ2", bool);
        hashMap.put("didCompleteQ3", bool);
        hashMap.put("didCompleteQ4", bool);
        hashMap.put("didRequestFullScreen", bool);
        hashMap.put("isFullScreen", bool);
        hashMap.put("didImpressionFire", bool);
        hashMap.put("mapViewabilityParams", new HashMap());
        hashMap.put("didSignalVideoCompleted", bool);
        hashMap.put("shouldAutoPlay", Boolean.valueOf(z6));
        OooOOO0.OooOo00(0, hashMap, "lastMediaVolume", 0, "currentMediaVolume");
        hashMap.put("didQ4Fire", bool);
    }

    public final void a(HashMap hashMap) {
        this.F = new HashMap(hashMap);
    }

    public final int b() {
        return this.D;
    }

    public final boolean c() {
        if (this.x) {
            return this.z && !Kb.o();
        }
        return this.z;
    }

    public final void d(int i) {
        this.E = i;
    }

    public final void a(C8 c8) {
        HashMap hashMap;
        C8255OooO0o0.OooOOO0(c8, "source");
        this.t.putAll(c8.t);
        HashMap hashMap2 = c8.F;
        if (!(hashMap2 == null || (hashMap = this.F) == null)) {
            hashMap.putAll(hashMap2);
        }
        ArrayList arrayList = c8.s;
        C8255OooO0o0.OooOOO0(arrayList, "trackers");
        this.s.addAll(arrayList);
    }

    public final C5893kd d() {
        Object obj = this.e;
        if (obj instanceof C5893kd) {
            return (C5893kd) obj;
        }
        return null;
    }

    public final void c(int i) {
        this.D = i;
    }
}
