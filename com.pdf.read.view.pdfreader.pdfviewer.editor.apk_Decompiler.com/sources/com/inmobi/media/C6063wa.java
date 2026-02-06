package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.android.billingclient.api.Purchase;
import com.ironsource.jp;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00ooO0O.C3328DxDJysLV5r;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3371eyd3OXAZgV;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.o0oo0OOO.C6559Oooo0oo;
import oOOO0O0O.o0oo0OOO.C6566OoooOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: com.inmobi.media.wa  reason: case insensitive filesystem */
public final class C6063wa {
    public C5785da a;

    /* renamed from: b  reason: collision with root package name */
    public C3328DxDJysLV5r f4588b;
    public final AtomicInteger c = new AtomicInteger(0);
    public final C5830ga d = new C5830ga();
    public final int e = 2;

    public static C3328DxDJysLV5r a(Context context) {
        try {
            C3371eyd3OXAZgV eyd3oxazgv = new C3371eyd3OXAZgV(context);
            eyd3oxazgv.Wja3o2vx62();
            eyd3oxazgv.DxDJysLV5r(new C4776OooO00o(25));
            return eyd3oxazgv.HISPj7KHQ7();
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        } catch (NoClassDefFoundError e3) {
            C6058w5 w5Var2 = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r2v6, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooO0oO] */
    public static C3328DxDJysLV5r b(Context context) {
        try {
            C3371eyd3OXAZgV eyd3oxazgv = new C3371eyd3OXAZgV(context);
            ? obj = new Object();
            obj.Wja3o2vx62();
            eyd3oxazgv.eyd3OXAZgV(obj.HISPj7KHQ7());
            eyd3oxazgv.DxDJysLV5r(new C4776OooO00o(26));
            return eyd3oxazgv.HISPj7KHQ7();
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        } catch (NoClassDefFoundError e3) {
            C6058w5 w5Var2 = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooOo0] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o00ooO0O.OooOo0] */
    public final void a(C5993ra raVar) {
        C8255OooO0o0.OooOOO0(raVar, "onComplete");
        ? obj = new Object();
        obj.Wja3o2vx62("inapp");
        ? obj2 = new Object();
        obj2.Wja3o2vx62("subs");
        C3328DxDJysLV5r dxDJysLV5r = this.f4588b;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.R7N8DF4OVS(obj.HISPj7KHQ7(), new C6566OoooOOo(0, this, raVar));
        }
        C3328DxDJysLV5r dxDJysLV5r2 = this.f4588b;
        if (dxDJysLV5r2 != null) {
            dxDJysLV5r2.R7N8DF4OVS(obj2.HISPj7KHQ7(), new C6566OoooOOo(1, this, raVar));
        }
    }

    public static final void b(C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(oooO0o0, "<anonymous parameter 0>");
    }

    public static final void b(C6063wa waVar, Function1 function1, C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(waVar, "this$0");
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(oooO0o0, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(list, "purchasesResult");
        C5830ga gaVar = waVar.d;
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            Purchase purchase = (Purchase) next;
            if (purchase.eyd3OXAZgV() == 1 && purchase.BsUTWEAMAI()) {
                arrayList.add(next);
            }
        }
        gaVar.f4501b = arrayList.size();
        Kb.a((Runnable) new C6559Oooo0oo(2, waVar, function1));
    }

    public static final void b(Function1 function1, C6063wa waVar) {
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(waVar, "this$0");
        function1.invoke(waVar.d);
    }

    public static final void a(C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(oooO0o0, "<anonymous parameter 0>");
    }

    public final void a(Context context, C5785da daVar) {
        Function1 function1;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(daVar, "onComplete");
        try {
            this.a = daVar;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            C8255OooO0o0.OooOO0o(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            if (string == null) {
                a((C5905la) new C5860ia(2236), (C5830ga) null);
                return;
            }
            if (C8337OooOOo0.o0ooOOo(string, "6", false)) {
                function1 = new C6021ta(this);
            } else if (C8337OooOOo0.o0ooOOo(string, jp.e, false)) {
                function1 = new C6035ua(this);
            } else {
                function1 = new C6049va(this);
            }
            C3328DxDJysLV5r dxDJysLV5r = (C3328DxDJysLV5r) function1.invoke(context);
            if (dxDJysLV5r == null) {
                a((C5905la) new C5860ia(2233), (C5830ga) null);
                return;
            }
            this.f4588b = dxDJysLV5r;
            C6007sa saVar = new C6007sa(this);
            C3328DxDJysLV5r dxDJysLV5r2 = this.f4588b;
            if (dxDJysLV5r2 != null) {
                dxDJysLV5r2.cWbN6pumKk(new C5980qa(this, saVar));
            }
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            a((C5905la) new C5860ia(2237), (C5830ga) null);
        }
    }

    public final void a(C5905la laVar, C5830ga gaVar) {
        C5920ma.a(laVar);
        C5785da daVar = this.a;
        if (daVar != null) {
            daVar.invoke(gaVar);
        }
    }

    public static final void a(C6063wa waVar, Function1 function1, C3336OooO0o0 oooO0o0, List list) {
        C8255OooO0o0.OooOOO0(waVar, "this$0");
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(oooO0o0, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(list, "purchasesResult");
        C5830ga gaVar = waVar.d;
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            Purchase purchase = (Purchase) next;
            if (purchase.eyd3OXAZgV() == 1 && purchase.BsUTWEAMAI()) {
                arrayList.add(next);
            }
        }
        gaVar.a = arrayList.size();
        Kb.a((Runnable) new C6559Oooo0oo(1, waVar, function1));
    }

    public static final void a(Function1 function1, C6063wa waVar) {
        C8255OooO0o0.OooOOO0(function1, "$onComplete");
        C8255OooO0o0.OooOOO0(waVar, "this$0");
        function1.invoke(waVar.d);
    }
}
