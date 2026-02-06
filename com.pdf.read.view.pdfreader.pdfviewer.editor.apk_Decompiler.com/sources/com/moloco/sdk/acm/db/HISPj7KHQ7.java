package com.moloco.sdk.acm.db;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r;
import com.moloco.sdk.internal.publisher.nativead.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.nativead.model.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6919OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6947OooOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.v;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.collections.EmptyList;
import oOOO0O0O.OooOO0o.C0424eyd3OXAZgV;
import oOOO0O0O.Oooo0o0.C0649Wja3o2vx62;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.Oooooo.C1008OooOOo0;
import oOOO0O0O.Oooooo0.C1035OooOOo;
import oOOO0O0O.R7N8DF4OVS.SJowARcXwM;
import oOOO0O0O.o00000Oo.C1098OooOo0;
import oOOO0O0O.o00000Oo.C1100OooOo0o;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000o0O.OooO0o;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00OoOO0.C2495eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.json.JSONArray;
import org.json.JSONObject;

public final class HISPj7KHQ7 implements C6919OooOO0o, SJowARcXwM, C0649Wja3o2vx62, OooOOOO, C1008OooOOo0, C1035OooOOo, OooO0o, C1113Oooo0o {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.o0000OO0 = i;
    }

    public static ArrayList DxDJysLV5r(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            C8182OooOOOo.o0OOO0o(list, arrayList);
        }
        if (list2 != null) {
            C8182OooOOOo.o0OOO0o(list2, arrayList);
        }
        return arrayList;
    }

    public static List OooO0O0(JSONArray jSONArray) {
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            arrayList.add(new R7N8DF4OVS(jSONObject.getInt(NotificationCompat.CATEGORY_EVENT), jSONObject.getInt("method"), jSONObject.has("url") ? jSONObject.getString("url") : null));
        }
        return arrayList;
    }

    public static void OyIbF7L6XB() {
        C8395OoooOoO ooooOoO = VastActivity.o0000o0O;
        if (ooooOoO != null && ooooOoO.isActive()) {
            C8395OoooOoO ooooOoO2 = VastActivity.o0000o0O;
            if (ooooOoO2 != null) {
                ooooOoO2.Wja3o2vx62((CancellationException) null);
            }
            VastActivity.o0000o0O = null;
        }
    }

    public static List R7N8DF4OVS(LinkedHashMap linkedHashMap, v vVar) {
        List<C6947OooOOo> list = (List) linkedHashMap.get(vVar);
        if (list == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(list, 10));
        for (C6947OooOOo oooOOo : list) {
            arrayList.add(oooOOo.Wja3o2vx62);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x001d, code lost:
        r3 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o) r0).o0000OOO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean SJowARcXwM(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk r3) {
        /*
            java.lang.ref.WeakReference r0 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.HISPj7KHQ7
            java.lang.Object r0 = r0.get()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk) r0
            if (r0 == 0) goto L_0x0013
            boolean r3 = r0.equals(r3)
            if (r3 == 0) goto L_0x0011
            goto L_0x0013
        L_0x0011:
            r3 = 0
            goto L_0x0056
        L_0x0013:
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r1 = 0
            r3.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.HISPj7KHQ7 = r3
            if (r0 == 0) goto L_0x0029
            r3 = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o) r3
            android.webkit.WebView r3 = r3.o0000OOO
            if (r3 == 0) goto L_0x0029
            android.view.ViewParent r3 = r3.getParent()
            goto L_0x002a
        L_0x0029:
            r3 = r1
        L_0x002a:
            boolean r2 = r3 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0031
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            goto L_0x0032
        L_0x0031:
            r3 = r1
        L_0x0032:
            if (r3 == 0) goto L_0x003b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO00o) r0
            android.webkit.WebView r0 = r0.o0000OOO
            r3.removeView(r0)
        L_0x003b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.eyd3OXAZgV = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.R7N8DF4OVS = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.cWbN6pumKk = r1
            java.lang.ref.WeakReference r3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.Wja3o2vx62
            java.lang.Object r3 = r3.get()
            android.app.Activity r3 = (android.app.Activity) r3
            if (r3 == 0) goto L_0x004e
            r3.finish()
        L_0x004e:
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.Wja3o2vx62.Wja3o2vx62 = r3
            r3 = 1
        L_0x0056:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.db.HISPj7KHQ7.SJowARcXwM(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.cWbN6pumKk):boolean");
    }

    public static FrameLayout Wja3o2vx62(Context context, WebView webView) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(webView, "webView");
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.setBackgroundColor(0);
        webView.setVisibility(0);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(webView, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    public static List cWbN6pumKk(JSONArray jSONArray) {
        Object obj;
        Object obj2;
        Object dxDJysLV5r;
        if (jSONArray == null) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if (jSONObject.has("id")) {
                int i2 = jSONObject.getInt("id");
                boolean z = true;
                if (jSONObject.optInt("required", 0) != 1) {
                    z = false;
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("title");
                Object obj3 = null;
                if (optJSONObject == null) {
                    obj = null;
                } else {
                    String string = optJSONObject.getString("text");
                    C8255OooO0o0.OooOO0o(string, "getString(\"text\")");
                    if (optJSONObject.has("len")) {
                        optJSONObject.getInt("len");
                    }
                    obj = new eyd3OXAZgV(i2, string, z);
                }
                if (obj == null) {
                    JSONObject optJSONObject2 = jSONObject.optJSONObject("img");
                    if (optJSONObject2 == null) {
                        obj2 = null;
                    } else {
                        if (optJSONObject2.has("type")) {
                            optJSONObject2.getInt("type");
                        }
                        String string2 = optJSONObject2.getString("url");
                        C8255OooO0o0.OooOO0o(string2, "getString(\"url\")");
                        if (optJSONObject2.has("w")) {
                            optJSONObject2.getInt("w");
                        }
                        if (optJSONObject2.has("h")) {
                            optJSONObject2.getInt("h");
                        }
                        obj2 = new Wja3o2vx62(i2, string2, z);
                    }
                    if (obj2 == null) {
                        JSONObject optJSONObject3 = jSONObject.optJSONObject("video");
                        if (optJSONObject3 == null) {
                            dxDJysLV5r = null;
                        } else {
                            String string3 = optJSONObject3.getString("vasttag");
                            C8255OooO0o0.OooOO0o(string3, "getString(\"vasttag\")");
                            dxDJysLV5r = new DxDJysLV5r(i2, string3, z);
                        }
                        if (obj2 == null) {
                            JSONObject optJSONObject4 = jSONObject.optJSONObject("data");
                            if (optJSONObject4 != null) {
                                if (optJSONObject4.has("type")) {
                                    optJSONObject4.getInt("type");
                                }
                                if (optJSONObject4.has("len")) {
                                    optJSONObject4.getInt("len");
                                }
                                String string4 = optJSONObject4.getString("value");
                                C8255OooO0o0.OooOO0o(string4, "getString(\"value\")");
                                obj3 = new com.moloco.sdk.internal.publisher.nativead.model.HISPj7KHQ7(i2, string4, z);
                            }
                            obj = obj3;
                        }
                    }
                    obj = obj2;
                }
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public boolean BsUTWEAMAI(C0744OooO0Oo oooO0Oo) {
        return false;
    }

    public C1100OooOo0o HISPj7KHQ7(long j, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        return new C1098OooOo0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, j));
    }

    public MetricsDb OooO00o(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        MetricsDb metricsDb = MetricsDb.Wja3o2vx62;
        if (metricsDb == null) {
            synchronized (this) {
                try {
                    metricsDb = MetricsDb.Wja3o2vx62;
                    if (metricsDb == null) {
                        Context applicationContext = context.getApplicationContext();
                        C8255OooO0o0.OooOO0o(applicationContext, "context.applicationContext");
                        MetricsDb metricsDb2 = (MetricsDb) C2495eyd3OXAZgV.HISPj7KHQ7(applicationContext, MetricsDb.class, "metrics-db").DxDJysLV5r();
                        MetricsDb.Wja3o2vx62 = metricsDb2;
                        metricsDb = metricsDb2;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Database creation failed", e);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return metricsDb;
    }

    public int OooO0OO(Object obj) {
        switch (this.o0000OO0) {
            case 15:
                return ((oOOO0O0O.OooOOoo.R7N8DF4OVS) obj).DxDJysLV5r();
            default:
                return ((C0424eyd3OXAZgV) obj).BsUTWEAMAI();
        }
    }

    public boolean OooO0Oo(Object obj) {
        switch (this.o0000OO0) {
            case 15:
                return ((oOOO0O0O.OooOOoo.R7N8DF4OVS) obj).BsUTWEAMAI();
            default:
                return ((C0424eyd3OXAZgV) obj).R7N8DF4OVS();
        }
    }

    public void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 28:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
