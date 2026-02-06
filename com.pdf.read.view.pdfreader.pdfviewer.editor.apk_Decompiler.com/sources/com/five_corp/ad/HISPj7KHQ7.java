package com.five_corp.ad;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.five_corp.ad.AdActivity;
import com.five_corp.ad.internal.hub.ad_instance.a;
import com.five_corp.ad.internal.hub.ad_instance.c;
import com.five_corp.ad.internal.hub.ad_instance.f;
import com.five_corp.ad.internal.hub.ad_instance.g;
import com.five_corp.ad.internal.hub.ad_instance.h;
import com.five_corp.ad.internal.hub.ad_instance.i;
import com.five_corp.ad.internal.n;
import com.five_corp.ad.internal.soundstate.b;
import com.five_corp.ad.internal.system.d;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Timer;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00OOO.C2318Oooo0OO;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0Ooo.C3969OooO0oo;
import oOOO0O0O.o0OO0Ooo.OooO;
import oOOO0O0O.o0OO0o0.C3974DxDJysLV5r;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.OooO0O0;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;
import oOOO0O0O.o0OO0o0O.C3987Wja3o2vx62;
import oOOO0O0O.o0OO0o0O.C3988eyd3OXAZgV;
import oOOO0O0O.o0OO0oo0.C3997DxDJysLV5r;
import oOOO0O0O.o0OO0oo0.C3998HISPj7KHQ7;
import oOOO0O0O.o0OO0oo0.C3999Wja3o2vx62;
import oOOO0O0O.o0OOO0O0.DxDJysLV5r;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.C4028OooO0o0;
import oOOO0O0O.o0OOOOo.C4029OooO0oO;
import oOOO0O0O.o0OOOOo.C4030OooO0oo;
import oOOO0O0O.o0OOOOo.OooO00o;
import oOOO0O0O.o0OOOOo.OooO0o;
import oOOO0O0O.o0OOOOoO.C4038Wja3o2vx62;
import oOOO0O0O.o0OOOOoo.C4039HISPj7KHQ7;

public final class HISPj7KHQ7 implements d, b, com.five_corp.ad.internal.layouter.d, c, f, g, h, i, AdActivity.Callback, a, com.five_corp.ad.internal.hub.ad_instance.d {
    public final DxDJysLV5r BsUTWEAMAI;
    public final Handler DxDJysLV5r;
    public final Context HISPj7KHQ7;
    public boolean OooO = false;
    public boolean OooO00o = false;
    public long OooO0O0 = Long.MAX_VALUE;
    public final oOOO0O0O.o0OO.DxDJysLV5r OooO0OO;
    public final Object OooO0Oo = new Object();
    public final C3981OooO0Oo OooO0o;
    public final R7N8DF4OVS OooO0o0;
    public final BsUTWEAMAI OooO0oO;
    public final Wja3o2vx62 OooO0oo;
    public final oOOO0O0O.o0OO0oo0.R7N8DF4OVS OooOO0;
    public double OooOO0O = 0.0d;
    public int OooOO0o = 1;
    public final com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 OooOOO;
    public oOOO0O0O.o0OOO00.Wja3o2vx62 OooOOO0 = null;
    public final Wja3o2vx62 OooOOOO;
    public final C4017HISPj7KHQ7 OooOOOo;
    public final C4039HISPj7KHQ7 OyIbF7L6XB;
    public final oOOO0O0O.o0OO0o00.BsUTWEAMAI R7N8DF4OVS;
    public final C4029OooO0oO SJowARcXwM;
    public final OooO Wja3o2vx62;
    public final oOOO0O0O.o0OOOOO0.HISPj7KHQ7 cWbN6pumKk;
    public final OooO00o eyd3OXAZgV;

    /* JADX WARNING: type inference failed for: r1v10, types: [oOOO0O0O.o0OO0oo0.R7N8DF4OVS, java.lang.Object] */
    public HISPj7KHQ7(Context context, OooO oooO, FrameLayout frameLayout, C3982OooO0o0 oooO0o0, R7N8DF4OVS r7n8df4ovs, oOOO0O0O.o0OO.DxDJysLV5r dxDJysLV5r, Wja3o2vx62 wja3o2vx62, C4017HISPj7KHQ7 hISPj7KHQ7) {
        oOOO0O0O.o0OOOO0o.HISPj7KHQ7 hISPj7KHQ72;
        ArrayList arrayList;
        oOOO0O0O.o0OOOO0o.HISPj7KHQ7 hISPj7KHQ73;
        C4029OooO0oO oooO0oo;
        OooO oooO2 = oooO;
        FrameLayout frameLayout2 = frameLayout;
        R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        oOOO0O0O.o0OO.DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        C4017HISPj7KHQ7 hISPj7KHQ74 = hISPj7KHQ7;
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = oooO2;
        this.OooO0OO = dxDJysLV5r2;
        this.OooOOOO = wja3o2vx622;
        this.OooOOOo = hISPj7KHQ74;
        this.BsUTWEAMAI = oooO2.OooO0o0;
        oOOO0O0O.o0OO0o00.BsUTWEAMAI bsUTWEAMAI = new oOOO0O0O.o0OO0o00.BsUTWEAMAI(this);
        this.R7N8DF4OVS = bsUTWEAMAI;
        hISPj7KHQ74.OooO0OO.OooOOo0(bsUTWEAMAI);
        this.cWbN6pumKk = oooO2.OooO0Oo;
        this.DxDJysLV5r = new Handler(Looper.getMainLooper());
        C3975HISPj7KHQ7 hISPj7KHQ75 = dxDJysLV5r2.HISPj7KHQ7;
        CreativeType creativeType = hISPj7KHQ75.HISPj7KHQ7;
        String str = hISPj7KHQ75.Wja3o2vx62;
        eyd3OXAZgV eyd3oxazgv = dxDJysLV5r2.eyd3OXAZgV.HISPj7KHQ7;
        hISPj7KHQ74.OooO0O0.OooOOo0(new oOOO0O0O.o0OO0o00.HISPj7KHQ7(wja3o2vx622, new C3999Wja3o2vx62(str, eyd3oxazgv.Wja3o2vx62, eyd3oxazgv.HISPj7KHQ7, dxDJysLV5r2.SJowARcXwM, dxDJysLV5r2.DxDJysLV5r.HISPj7KHQ7)));
        this.OooO0o0 = r7n8df4ovs2;
        C4038Wja3o2vx62 wja3o2vx623 = dxDJysLV5r2.eyd3OXAZgV.eyd3OXAZgV;
        synchronized (r7n8df4ovs2.o0000OO) {
            oOOO0O0O.o0OOOO0o.HISPj7KHQ7 hISPj7KHQ76 = (oOOO0O0O.o0OOOO0o.HISPj7KHQ7) r7n8df4ovs2.o0000OOO;
            hISPj7KHQ72 = new oOOO0O0O.o0OOOO0o.HISPj7KHQ7(hISPj7KHQ76.HISPj7KHQ7, hISPj7KHQ76.Wja3o2vx62, wja3o2vx623.DxDJysLV5r, hISPj7KHQ76.DxDJysLV5r);
            r7n8df4ovs2.o0000OOO = hISPj7KHQ72;
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs3 = (oOOO0O0O.o0OO0oo0.R7N8DF4OVS) r7n8df4ovs2.o0000OOo;
            r7n8df4ovs3.getClass();
            arrayList = new ArrayList();
            r7n8df4ovs3.Wja3o2vx62(arrayList);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            HISPj7KHQ7 hISPj7KHQ77 = (HISPj7KHQ7) ((b) it2.next());
            hISPj7KHQ77.getClass();
            hISPj7KHQ77.DxDJysLV5r.post(new C3419BsUTWEAMAI(21, hISPj7KHQ77, hISPj7KHQ72));
        }
        R7N8DF4OVS r7n8df4ovs4 = this.OooO0o0;
        synchronized (r7n8df4ovs4.o0000OO) {
            ((oOOO0O0O.o0OO0oo0.R7N8DF4OVS) r7n8df4ovs4.o0000OOo).HISPj7KHQ7.add(new WeakReference(this));
            hISPj7KHQ73 = (oOOO0O0O.o0OOOO0o.HISPj7KHQ7) r7n8df4ovs4.o0000OOO;
        }
        com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx624 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(oOOO0O0O.o0OOO0oO.DxDJysLV5r.HISPj7KHQ7(0, dxDJysLV5r2.HISPj7KHQ7.BsUTWEAMAI.intValue(), false, hISPj7KHQ73.HISPj7KHQ7(), false));
        this.OooOOO = wja3o2vx624;
        Context context2 = this.HISPj7KHQ7;
        C4017HISPj7KHQ7 hISPj7KHQ78 = this.OooOOOo;
        int i = C4029OooO0oO.o0000o0;
        CreativeType creativeType2 = dxDJysLV5r2.HISPj7KHQ7.HISPj7KHQ7;
        int i2 = OooO0o.HISPj7KHQ7[creativeType2.ordinal()];
        if (i2 == 1) {
            oooO0oo = new C4030OooO0oo(context2, dxDJysLV5r2, this, hISPj7KHQ78);
        } else if (i2 == 2) {
            oooO0oo = new C4028OooO0o0(context2, dxDJysLV5r2, this, hISPj7KHQ78);
        } else {
            throw new RuntimeException("Unknown CreativeType: " + creativeType2.value);
        }
        C4029OooO0oO oooO0oO = oooO0oo;
        this.SJowARcXwM = oooO0oO;
        oooO0oO.Wja3o2vx62(hISPj7KHQ73.HISPj7KHQ7());
        C4039HISPj7KHQ7 hISPj7KHQ79 = new C4039HISPj7KHQ7(this.HISPj7KHQ7, dxDJysLV5r2, oooO0oO);
        this.OyIbF7L6XB = hISPj7KHQ79;
        C3975HISPj7KHQ7 hISPj7KHQ710 = dxDJysLV5r2.HISPj7KHQ7;
        C4017HISPj7KHQ7 hISPj7KHQ711 = this.OooOOOo;
        ? obj = new Object();
        ArrayList arrayList2 = new ArrayList();
        C3986HISPj7KHQ7 hISPj7KHQ712 = hISPj7KHQ710.OooOOO.Wja3o2vx62;
        oOOO0O0O.o0OO0oo0.BsUTWEAMAI bsUTWEAMAI2 = new oOOO0O0O.o0OO0oo0.BsUTWEAMAI(this, 0);
        String str2 = hISPj7KHQ710.Wja3o2vx62;
        arrayList2.add(new C3997DxDJysLV5r(hISPj7KHQ711, hISPj7KHQ712, bsUTWEAMAI2, str2));
        arrayList2.add(new C3997DxDJysLV5r(hISPj7KHQ711, hISPj7KHQ710.OooOOOO.Wja3o2vx62, new oOOO0O0O.o0OO0oo0.BsUTWEAMAI(this, 1), str2));
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        ArrayList<C3988eyd3OXAZgV> arrayList3 = hISPj7KHQ710.OooOOOo;
        if (arrayList3 != null) {
            for (C3988eyd3OXAZgV eyd3oxazgv2 : arrayList3) {
                C3986HISPj7KHQ7 hISPj7KHQ713 = eyd3oxazgv2.Wja3o2vx62;
                if (hISPj7KHQ713 != null) {
                    hashSet2.add(hISPj7KHQ713);
                }
            }
        }
        List<C3987Wja3o2vx62> list = hISPj7KHQ710.OooOO0o;
        if (list != null) {
            for (C3987Wja3o2vx62 wja3o2vx625 : list) {
                C3986HISPj7KHQ7 hISPj7KHQ714 = wja3o2vx625.eyd3OXAZgV;
                if (hISPj7KHQ714 != null) {
                    hashSet2.add(hISPj7KHQ714);
                }
            }
        }
        hashSet.addAll(hashSet2);
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            arrayList2.add(new C3997DxDJysLV5r(hISPj7KHQ711, (C3986HISPj7KHQ7) it3.next(), new oOOO0O0O.o0OO0oo0.BsUTWEAMAI(this, 2), str2));
        }
        obj.HISPj7KHQ7 = arrayList2;
        this.OooOO0 = obj;
        if (frameLayout2 == null || dxDJysLV5r2.DxDJysLV5r.Wja3o2vx62 == null) {
            this.eyd3OXAZgV = null;
        } else {
            OooO00o oooO00o = new OooO00o(this.HISPj7KHQ7, this.OooOOOo, oooO0oO, this, dxDJysLV5r, dxDJysLV5r2.Wja3o2vx62, hISPj7KHQ79, dxDJysLV5r2.DxDJysLV5r.Wja3o2vx62, wja3o2vx624);
            this.eyd3OXAZgV = oooO00o;
            frameLayout2.addView(oooO00o);
            oooO00o.o0000OO.Wja3o2vx62();
            hISPj7KHQ79.R7N8DF4OVS = oooO00o;
        }
        OooO oooO3 = this.Wja3o2vx62;
        C3981OooO0Oo oooO0Oo = new C3981OooO0Oo(oooO0o0, oooO3.Wja3o2vx62, this.OooO0o0, oooO3.OooO0O0, dxDJysLV5r, this.OooOOOO);
        this.OooO0o = oooO0Oo;
        Context context3 = this.HISPj7KHQ7;
        C3975HISPj7KHQ7 hISPj7KHQ715 = dxDJysLV5r2.HISPj7KHQ7;
        C2318Oooo0OO oooo0OO = hISPj7KHQ715.cWbN6pumKk;
        C4017HISPj7KHQ7 hISPj7KHQ716 = this.OooOOOo;
        this.OooO0oO = new BsUTWEAMAI(context3, oooO0Oo, oooo0OO, hISPj7KHQ716, 8);
        this.OooO0oo = new Wja3o2vx62(context3, dxDJysLV5r2.BsUTWEAMAI, hISPj7KHQ715.OooO0o0, hISPj7KHQ715.SJowARcXwM, this.Wja3o2vx62.OooO00o, hISPj7KHQ716);
        oOOO0O0O.o0OOOOO0.HISPj7KHQ7 hISPj7KHQ717 = this.cWbN6pumKk;
        oOOO0O0O.o0OO0o00.BsUTWEAMAI bsUTWEAMAI3 = this.R7N8DF4OVS;
        hISPj7KHQ717.o0000OO0.HISPj7KHQ7.add(new WeakReference(bsUTWEAMAI3));
        if (!hISPj7KHQ717.o0000OO) {
            boolean z = bsUTWEAMAI3.Wja3o2vx62 && bsUTWEAMAI3.eyd3OXAZgV;
            if (bsUTWEAMAI3.eyd3OXAZgV) {
                bsUTWEAMAI3.eyd3OXAZgV = false;
                if (z) {
                    bsUTWEAMAI3.HISPj7KHQ7.cWbN6pumKk();
                }
            }
        } else if (!bsUTWEAMAI3.eyd3OXAZgV) {
            bsUTWEAMAI3.eyd3OXAZgV = true;
            if (bsUTWEAMAI3.Wja3o2vx62) {
                bsUTWEAMAI3.HISPj7KHQ7.R7N8DF4OVS();
            }
        }
        this.OooOOOo.OooO00o.OooOOo0(this);
        this.OooOOOo.R7N8DF4OVS.OooOOo0(this);
        this.OooOOOo.Wja3o2vx62.OooOOo0(this);
        this.OooOOOo.eyd3OXAZgV.OooOOo0(this);
        this.OooOOOo.DxDJysLV5r.OooOOo0(this);
        this.OooOOOo.HISPj7KHQ7.OooOOo0(this);
        this.OooOOOo.BsUTWEAMAI.OooOOo0(this);
    }

    public final void BsUTWEAMAI() {
        long currentPositionMs = (long) this.SJowARcXwM.getCurrentPositionMs();
        double d = this.OooOO0O;
        C3981OooO0Oo oooO0Oo = this.OooO0o;
        oOOO0O0O.o0OO0o00.OooO0o oooO0o = oooO0Oo.eyd3OXAZgV;
        C3998HISPj7KHQ7 hISPj7KHQ7 = new C3998HISPj7KHQ7(oooO0Oo.R7N8DF4OVS, 20, oooO0Oo.DxDJysLV5r.DxDJysLV5r(), currentPositionMs, d);
        hISPj7KHQ7.OooO0Oo = false;
        String Wja3o2vx622 = oooO0o.Wja3o2vx62(hISPj7KHQ7);
        Wja3o2vx62 wja3o2vx62 = this.OooO0oo;
        com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) wja3o2vx62.eyd3OXAZgV;
        String str = (String) wja3o2vx62.DxDJysLV5r;
        if (wja3o2vx622 != null) {
            int HISPj7KHQ72 = C3968OooO0oO.HISPj7KHQ7(((C3974DxDJysLV5r) wja3o2vx622.o0000OO).HISPj7KHQ7);
            if (HISPj7KHQ72 != 0) {
                boolean z = true;
                if (HISPj7KHQ72 == 1) {
                    com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx623 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) wja3o2vx62.eyd3OXAZgV;
                    Objects.requireNonNull(wja3o2vx623, "informationIconConfig cannot be null");
                    ArrayList arrayList = ((C3974DxDJysLV5r) wja3o2vx623.o0000OO).Wja3o2vx62;
                    Objects.requireNonNull(arrayList, "Parser validates, so choiceConfigList cannot be null");
                    Context context = (Context) wja3o2vx62.HISPj7KHQ7;
                    com.five_corp.ad.internal.context.g gVar = com.five_corp.ad.internal.context.g.c;
                    com.five_corp.ad.internal.context.g gVar2 = (com.five_corp.ad.internal.context.g) wja3o2vx62.Wja3o2vx62;
                    if (!(gVar == gVar2 || com.five_corp.ad.internal.context.g.d == gVar2)) {
                        z = false;
                    }
                    OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(wja3o2vx62, 8, arrayList, Wja3o2vx622);
                    oOOO0O0O.o0OO.R7N8DF4OVS r7n8df4ovs = new oOOO0O0O.o0OO.R7N8DF4OVS(wja3o2vx62, 6);
                    if (SJowARcXwM.o0000OO0 == null) {
                        SJowARcXwM.o0000OO0 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(23);
                    }
                    com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx624 = SJowARcXwM.o0000OO0;
                    if (((oOOO0O0O.o0OO.R7N8DF4OVS) wja3o2vx624.o0000OOO) == null) {
                        wja3o2vx624.o0000OO = oyIbF7L6XB;
                        wja3o2vx624.o0000OOO = r7n8df4ovs;
                        try {
                            Intent intent = new Intent(context, AdReportDialogActivity.class);
                            intent.addFlags(268435456);
                            intent.addFlags(65536);
                            intent.putExtra("is_fullscreen", z);
                            context.startActivity(intent);
                            if (Build.VERSION.SDK_INT < 34 && (context instanceof Activity)) {
                                ((Activity) context).overridePendingTransition(0, 0);
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            r7n8df4ovs.a();
                            wja3o2vx624.o0000OO = null;
                            wja3o2vx624.o0000OOO = null;
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (str == null) {
                return;
            }
        } else if (str == null) {
            return;
        }
        ((C4017HISPj7KHQ7) wja3o2vx62.R7N8DF4OVS).eyd3OXAZgV(str);
    }

    public final void DxDJysLV5r() {
        if (this.OooOOO0 != null) {
            int currentPositionMs = this.SJowARcXwM.getCurrentPositionMs();
            HISPj7KHQ7(currentPositionMs);
            oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx62 = this.OooOOO0;
            if (!wja3o2vx62.OooO0Oo.getAndSet(true)) {
                wja3o2vx62.cWbN6pumKk.removeAllViews();
                wja3o2vx62.OooO0O0 = null;
                wja3o2vx62.OooO0OO = null;
                wja3o2vx62.HISPj7KHQ7.finish();
            }
            this.OooOOO0 = null;
            long j = (long) currentPositionMs;
            double d = this.OooOO0O;
            C3981OooO0Oo oooO0Oo = this.OooO0o;
            oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, j, d, 9));
            if (this.OooO0OO.BsUTWEAMAI == com.five_corp.ad.internal.context.g.d) {
                oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, j, this.OooOO0O, 8));
            }
        }
    }

    public final void HISPj7KHQ7(int i) {
        int i2;
        String str;
        synchronized (this.OooO0Oo) {
            i2 = this.OooOO0o;
            if (i2 == 1 || i2 == 3) {
                this.OooOO0o = 2;
            }
        }
        if (i2 == 1 || i2 == 3) {
            eyd3OXAZgV();
            Iterator it2 = this.OooOOOo.SJowARcXwM.OooOOOo().iterator();
            while (it2.hasNext()) {
                ((com.five_corp.ad.internal.hub.ad_instance.b) it2.next()).a();
            }
            return;
        }
        n nVar = n.AD_CONTROLLER_UNEXPECTED_STATE_ON_CLOSE;
        if (i2 == 1) {
            str = "LOADED";
        } else if (i2 == 2) {
            str = "CLOSED";
        } else if (i2 == 3) {
            str = "ERROR";
        } else {
            throw null;
        }
        Wja3o2vx62(i, new cWbN6pumKk(nVar, "CurrentState: ".concat(str), (Throwable) null));
    }

    public final void OooO00o() {
        int i;
        synchronized (this.OooO0Oo) {
            i = this.OooOO0o;
        }
        if (i != 1) {
            Wja3o2vx62(0, new cWbN6pumKk(n.AD_CONTROLLER_UNEXPECTED_STATE_SHOW_FULLSCREEN, (String) null, (Throwable) null));
        } else {
            this.DxDJysLV5r.post(new C3969OooO0oo(this, 0));
        }
    }

    public final void OyIbF7L6XB() {
        oOOO0O0O.o0OO0oO0.HISPj7KHQ7 hISPj7KHQ7;
        if (this.OooO) {
            C4039HISPj7KHQ7 hISPj7KHQ72 = this.OyIbF7L6XB;
            synchronized (hISPj7KHQ72.cWbN6pumKk) {
                try {
                    if (!hISPj7KHQ72.SJowARcXwM) {
                        hISPj7KHQ7 = new oOOO0O0O.o0OO0oO0.HISPj7KHQ7(0.0d, 0.0d, 0.0d, 0.0d);
                    } else {
                        oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = hISPj7KHQ72.OyIbF7L6XB;
                        r7n8df4ovs.getClass();
                        HashSet hashSet = new HashSet();
                        r7n8df4ovs.Wja3o2vx62(hashSet);
                        View view = hISPj7KHQ72.R7N8DF4OVS;
                        if (view == null) {
                            view = hISPj7KHQ72.BsUTWEAMAI;
                        }
                        Pair HISPj7KHQ72 = C4039HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ72.BsUTWEAMAI, hISPj7KHQ72.HISPj7KHQ7, hashSet);
                        Pair HISPj7KHQ73 = C4039HISPj7KHQ7.HISPj7KHQ7(view, hISPj7KHQ72.HISPj7KHQ7, hashSet);
                        double doubleValue = ((Double) HISPj7KHQ72.second).doubleValue();
                        double d = hISPj7KHQ72.eyd3OXAZgV + doubleValue >= 1.0d ? 1.0d : doubleValue;
                        double doubleValue2 = ((Double) HISPj7KHQ73.second).doubleValue();
                        double d2 = hISPj7KHQ72.eyd3OXAZgV + doubleValue2 >= 1.0d ? 1.0d : doubleValue2;
                        double doubleValue3 = ((Double) HISPj7KHQ72.first).doubleValue();
                        double d3 = hISPj7KHQ72.eyd3OXAZgV + doubleValue3 >= 1.0d ? 1.0d : doubleValue3;
                        double doubleValue4 = ((Double) HISPj7KHQ73.first).doubleValue();
                        double d4 = hISPj7KHQ72.eyd3OXAZgV + doubleValue4 >= 1.0d ? 1.0d : doubleValue4;
                        hISPj7KHQ7 = !hISPj7KHQ72.DxDJysLV5r ? new oOOO0O0O.o0OO0oO0.HISPj7KHQ7(d, d2, d3, d4) : new oOOO0O0O.o0OO0oO0.HISPj7KHQ7(d3, d4, d3, d4);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.OooOO0O = Math.max(this.OooOO0O, hISPj7KHQ7.HISPj7KHQ7);
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs2 = this.OooOO0;
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = r7n8df4ovs2.HISPj7KHQ7.iterator();
            while (it2.hasNext()) {
                C3997DxDJysLV5r dxDJysLV5r = (C3997DxDJysLV5r) it2.next();
                if (!dxDJysLV5r.R7N8DF4OVS) {
                    C3986HISPj7KHQ7 hISPj7KHQ73 = dxDJysLV5r.Wja3o2vx62;
                    if (hISPj7KHQ73.HISPj7KHQ7 == 2) {
                        if (hISPj7KHQ7.Wja3o2vx62(hISPj7KHQ73.DxDJysLV5r)) {
                            if (dxDJysLV5r.BsUTWEAMAI) {
                                dxDJysLV5r.DxDJysLV5r += currentTimeMillis - dxDJysLV5r.eyd3OXAZgV;
                            } else {
                                dxDJysLV5r.BsUTWEAMAI = true;
                            }
                            long j = dxDJysLV5r.DxDJysLV5r;
                            C3986HISPj7KHQ7 hISPj7KHQ74 = dxDJysLV5r.Wja3o2vx62;
                            if (j >= hISPj7KHQ74.eyd3OXAZgV) {
                                dxDJysLV5r.R7N8DF4OVS = true;
                                dxDJysLV5r.cWbN6pumKk.a(j, hISPj7KHQ74);
                            }
                        } else if (dxDJysLV5r.BsUTWEAMAI) {
                            if (dxDJysLV5r.Wja3o2vx62.Wja3o2vx62 == 2) {
                                dxDJysLV5r.DxDJysLV5r = 0;
                            }
                            dxDJysLV5r.BsUTWEAMAI = false;
                        }
                        dxDJysLV5r.eyd3OXAZgV = currentTimeMillis;
                    }
                }
            }
            this.SJowARcXwM.HISPj7KHQ7(hISPj7KHQ7);
        } else if (SystemClock.uptimeMillis() > this.OooO0O0) {
            Wja3o2vx62(0, new cWbN6pumKk(n.AD_CONTROLLER_MAIN_ASSET_LOAD_TIMEOUT, (String) null, (Throwable) null));
        }
    }

    public final void R7N8DF4OVS() {
        if (!this.OooO) {
            if (!this.OooO00o) {
                DxDJysLV5r dxDJysLV5r = this.BsUTWEAMAI;
                dxDJysLV5r.HISPj7KHQ7.post(new oOOO0O0O.o0OOO0O0.HISPj7KHQ7(dxDJysLV5r, this.OooO0OO, 1));
                this.OooO00o = true;
            }
            if (this.OooO0OO.HISPj7KHQ7.OooO00o != null) {
                this.OooO0O0 = this.OooO0OO.HISPj7KHQ7.OooO00o.longValue() + SystemClock.uptimeMillis();
            }
        }
        oOOO0O0O.o0OOOOO0.DxDJysLV5r dxDJysLV5r2 = this.Wja3o2vx62.OooO0OO;
        synchronized (dxDJysLV5r2.HISPj7KHQ7) {
            try {
                oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = dxDJysLV5r2.DxDJysLV5r;
                r7n8df4ovs.getClass();
                ArrayList arrayList = new ArrayList();
                r7n8df4ovs.Wja3o2vx62(arrayList);
                if (!arrayList.contains(this)) {
                    dxDJysLV5r2.DxDJysLV5r.HISPj7KHQ7.add(new WeakReference(this));
                    if (dxDJysLV5r2.BsUTWEAMAI == null) {
                        Timer timer = new Timer();
                        dxDJysLV5r2.BsUTWEAMAI = timer;
                        oOOO0O0O.o0OOOOO0.eyd3OXAZgV eyd3oxazgv = new oOOO0O0O.o0OOOOO0.eyd3OXAZgV(dxDJysLV5r2, 0);
                        long j = dxDJysLV5r2.eyd3OXAZgV;
                        timer.schedule(eyd3oxazgv, j, j);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void SJowARcXwM() {
        int currentPositionMs = this.SJowARcXwM.getCurrentPositionMs();
        try {
            this.OooO0oO.cWbN6pumKk(currentPositionMs, this.OooOO0O);
        } catch (Exception e) {
            Wja3o2vx62(currentPositionMs, new cWbN6pumKk(n.AD_CONTROLLER_REDIRECT_AFTER_URL_CREATION, (String) null, e));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x000f, code lost:
        r2 = r7.OooO0o;
        r2.HISPj7KHQ7.post(new oOOO0O0O.o00ooOO.C3400OooOooo(r2, r9, (long) r8, 2));
        r7.DxDJysLV5r.post(new oOOO0O0O.o0OO0Ooo.C3969OooO0oo(r7, 2));
        r8 = r7.OooOOOo.OyIbF7L6XB.OooOOOo().iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x003a, code lost:
        if (r8.hasNext() == false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
        ((com.five_corp.ad.internal.hub.ad_instance.j) r8.next()).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0046, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(int r8, oOOO0O0O.o0OO0o00.cWbN6pumKk r9) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.OooO0Oo
            monitor-enter(r0)
            int r1 = r7.OooOO0o     // Catch:{ all -> 0x000a }
            r2 = 3
            if (r1 != r2) goto L_0x000c
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            return
        L_0x000a:
            r8 = move-exception
            goto L_0x0047
        L_0x000c:
            r7.OooOO0o = r2     // Catch:{ all -> 0x000a }
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            oOOO0O0O.o0OO0o00.OooO0Oo r2 = r7.OooO0o
            long r4 = (long) r8
            android.os.Handler r8 = r2.HISPj7KHQ7
            oOOO0O0O.o00ooOO.OooOooo r0 = new oOOO0O0O.o00ooOO.OooOooo
            r6 = 2
            r1 = r0
            r3 = r9
            r1.<init>(r2, r3, r4, r6)
            r8.post(r0)
            android.os.Handler r8 = r7.DxDJysLV5r
            oOOO0O0O.o0OO0Ooo.OooO0oo r9 = new oOOO0O0O.o0OO0Ooo.OooO0oo
            r0 = 2
            r9.<init>(r7, r0)
            r8.post(r9)
            oOOO0O0O.o0OOO0Oo.HISPj7KHQ7 r8 = r7.OooOOOo
            oOOO0O0O.o0OOOOOo.HISPj7KHQ7 r8 = r8.OyIbF7L6XB
            java.util.ArrayList r8 = r8.OooOOOo()
            java.util.Iterator r8 = r8.iterator()
        L_0x0036:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0046
            java.lang.Object r9 = r8.next()
            com.five_corp.ad.internal.hub.ad_instance.j r9 = (com.five_corp.ad.internal.hub.ad_instance.j) r9
            r9.b()
            goto L_0x0036
        L_0x0046:
            return
        L_0x0047:
            monitor-exit(r0)     // Catch:{ all -> 0x000a }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.five_corp.ad.HISPj7KHQ7.Wja3o2vx62(int, oOOO0O0O.o0OO0o00.cWbN6pumKk):void");
    }

    public final void a() {
        SJowARcXwM();
    }

    public final void b() {
        this.OooOOOO.cWbN6pumKk(new C3998HISPj7KHQ7(this.OooO0OO, 5, this.OooO0o0.DxDJysLV5r(), 0, 0.0d));
    }

    public final void c() {
        BsUTWEAMAI();
    }

    public final void cWbN6pumKk() {
        this.OooO0O0 = Long.MAX_VALUE;
        oOOO0O0O.o0OOOOO0.DxDJysLV5r dxDJysLV5r = this.Wja3o2vx62.OooO0OO;
        synchronized (dxDJysLV5r.HISPj7KHQ7) {
            try {
                oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = dxDJysLV5r.DxDJysLV5r;
                r7n8df4ovs.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = r7n8df4ovs.HISPj7KHQ7.iterator();
                while (it2.hasNext()) {
                    WeakReference weakReference = (WeakReference) it2.next();
                    Object obj = weakReference.get();
                    if (!(obj == null || obj == this)) {
                        arrayList.add(weakReference);
                    }
                }
                r7n8df4ovs.HISPj7KHQ7 = arrayList;
                if (dxDJysLV5r.BsUTWEAMAI != null) {
                    oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs2 = dxDJysLV5r.DxDJysLV5r;
                    r7n8df4ovs2.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    r7n8df4ovs2.Wja3o2vx62(arrayList2);
                    if (arrayList2.isEmpty()) {
                        dxDJysLV5r.BsUTWEAMAI.cancel();
                        dxDJysLV5r.BsUTWEAMAI = null;
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
        this.DxDJysLV5r.post(new C3969OooO0oo(this, 1));
    }

    public final void d() {
        C4029OooO0oO oooO0oO = this.SJowARcXwM;
        int currentPositionMs = oooO0oO.getCurrentPositionMs();
        oooO0oO.R7N8DF4OVS();
        double d = this.OooOO0O;
        C3981OooO0Oo oooO0Oo = this.OooO0o;
        oooO0Oo.HISPj7KHQ7.post(new OooO0O0(oooO0Oo, (long) currentPositionMs, d, 7));
    }

    public final void e() {
        Iterator it2 = this.OooOOOo.OooO0O0.OooOOOo().iterator();
        while (it2.hasNext()) {
            oOOO0O0O.o0OO0o00.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) it2.next();
            C3968OooO0oO.Wja3o2vx62(4, hISPj7KHQ7.Wja3o2vx62, "PLAY_IN_FULLSCREEN feature is currently not supported (AdController).", hISPj7KHQ7.HISPj7KHQ7);
        }
        SJowARcXwM();
    }

    public final void eyd3OXAZgV() {
        oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = this.cWbN6pumKk.o0000OO0;
        r7n8df4ovs.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = r7n8df4ovs.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            WeakReference weakReference = (WeakReference) it2.next();
            Object obj = weakReference.get();
            if (!(obj == null || obj == this.R7N8DF4OVS)) {
                arrayList.add(weakReference);
            }
        }
        r7n8df4ovs.HISPj7KHQ7 = arrayList;
        this.SJowARcXwM.BsUTWEAMAI();
        OooO00o oooO00o = this.eyd3OXAZgV;
        ViewGroup viewGroup = oooO00o != null ? (ViewGroup) oooO00o.getParent() : null;
        oOOO0O0O.oOOO0OO0.Wja3o2vx62.cWbN6pumKk(oooO00o);
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        this.OooO0OO.R7N8DF4OVS.Wja3o2vx62 = false;
    }

    public final void onAdActivityBackPressed() {
        try {
            if (this.SJowARcXwM.eyd3OXAZgV()) {
                DxDJysLV5r();
            }
        } catch (Exception e) {
            String stackTraceString = Log.getStackTraceString(e);
            Iterator it2 = this.OooOOOo.OooO0O0.OooOOOo().iterator();
            while (it2.hasNext()) {
                oOOO0O0O.o0OO0o00.HISPj7KHQ7 hISPj7KHQ7 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) it2.next();
                C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
            }
        }
    }

    public final void a(cWbN6pumKk cwbn6pumkk) {
        Wja3o2vx62(this.SJowARcXwM.getCurrentPositionMs(), cwbn6pumkk);
    }
}
