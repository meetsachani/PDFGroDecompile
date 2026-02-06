package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00ooO0O.C3328DxDJysLV5r;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.da  reason: case insensitive filesystem */
public final class C5785da extends Lambda implements Function1 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5785da() {
        super(1);
        String str = C5815fa.a;
    }

    public final Object invoke(Object obj) {
        C5796e6 e6Var;
        C5830ga gaVar = (C5830ga) obj;
        C5815fa.d = 2;
        if (gaVar == null) {
            C6063wa waVar = C5815fa.f4493b;
            if (waVar != null) {
                waVar.a = null;
                C3328DxDJysLV5r dxDJysLV5r = waVar.f4588b;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.Wja3o2vx62();
                }
            }
            C5815fa.f4493b = null;
        } else {
            gaVar.toString();
            JSONObject jSONObject = new JSONObject();
            int i = gaVar.a;
            if (i > 0) {
                jSONObject.put(TtmlNode.TAG_P, i);
            }
            int i2 = gaVar.f4501b;
            if (i2 > 0) {
                jSONObject.put("s", i2);
            }
            String jSONObject2 = jSONObject.length() == 0 ? null : jSONObject.toString();
            if (jSONObject2 != null) {
                C5815fa.a = jSONObject2;
                Context d = Kb.d();
                if (d != null) {
                    ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
                    e6Var = C5781d6.a(d, "purchase_store");
                } else {
                    e6Var = null;
                }
                if (e6Var != null) {
                    C5796e6.a(e6Var, "purchase_pref", jSONObject2, false, 4, (Object) null);
                }
            }
            C6063wa waVar2 = C5815fa.f4493b;
            if (waVar2 != null) {
                waVar2.a = null;
                C3328DxDJysLV5r dxDJysLV5r2 = waVar2.f4588b;
                if (dxDJysLV5r2 != null) {
                    dxDJysLV5r2.Wja3o2vx62();
                }
            }
            C5815fa.f4493b = null;
        }
        return Unit.INSTANCE;
    }
}
