package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6941OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class e$k extends Lambda implements Function0<BsUTWEAMAI> {
    public final /* synthetic */ OooO0OO a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6613b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$k(OooO0OO oooO0OO, DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.a = oooO0OO;
        this.f6613b = dxDJysLV5r;
    }

    @NotNull
    /* renamed from: a */
    public final BsUTWEAMAI invoke() {
        List<List> list;
        OooO0OO oooO0OO = this.a;
        DxDJysLV5r dxDJysLV5r = this.f6613b;
        oooO0OO.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        if (!(dxDJysLV5r == null || (list = dxDJysLV5r.eyd3OXAZgV) == null)) {
            for (List it2 : list) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                for (Object next : it2) {
                    String str = ((OooO00o) next).DxDJysLV5r;
                    if (str == null || OooOO0.o0000Ooo(str)) {
                        arrayList8.add(next);
                    }
                }
                Iterator it3 = arrayList8.iterator();
                while (it3.hasNext()) {
                    C6941OooO0Oo oooO0Oo = ((OooO00o) it3.next()).BsUTWEAMAI;
                    if (oooO0Oo instanceof OooO0OO) {
                        OooOO0O oooOO0O = ((OooO0OO) oooO0Oo).HISPj7KHQ7;
                        C8182OooOOOo.o0OOO0o(oooOO0O.DxDJysLV5r, arrayList);
                        HISPj7KHQ7 hISPj7KHQ7 = oooOO0O.BsUTWEAMAI;
                        if (hISPj7KHQ7 != null) {
                            C8182OooOOOo.o0OOO0o(hISPj7KHQ7.Wja3o2vx62, arrayList2);
                            C8182OooOOOo.o0OOO0o(hISPj7KHQ7.eyd3OXAZgV, arrayList3);
                        }
                        C8182OooOOOo.o0OOO0o(oooOO0O.R7N8DF4OVS, arrayList6);
                    } else if (oooO0Oo instanceof OooO0O0) {
                        C8182OooOOOo.o0OOO0o(((OooO0O0) oooO0Oo).HISPj7KHQ7, arrayList7);
                    }
                }
                arrayList4.add(arrayList6);
                arrayList5.add(arrayList7);
            }
        }
        return new BsUTWEAMAI(arrayList, new HISPj7KHQ7((OooOo) null, arrayList2, arrayList3), arrayList4, arrayList5);
    }
}
