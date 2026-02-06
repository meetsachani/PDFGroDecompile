package com.bytedance.sdk.openadsdk.core.vDE;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Tf;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import org.json.JSONObject;

public class vDE extends Eq {
    private static int jT = Integer.MIN_VALUE;
    protected C3788BsUTWEAMAI Bm;
    protected final int Da;
    protected com.bytedance.sdk.openadsdk.core.Da.vDE Dv;
    protected Context EM;
    private boolean Eq;
    protected com.bytedance.sdk.openadsdk.core.Eq.Is ID;
    private String Is;
    protected nO PLq;
    protected WeakReference<View> VH;
    protected rJU YWK;
    protected final String bTR;
    protected Is eAq;
    public Bm eV;
    protected WeakReference<View> nO;
    protected final feP rJU;
    protected boolean sWS;
    protected Map<String, Object> uQ;
    private WeakReference<Activity> vDE;
    protected PAGNativeAd vZ;
    protected int ySz;

    public interface Is {
        void Is(View view, int i);
    }

    public vDE(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i) {
        this.sWS = false;
        this.ySz = 0;
        this.Eq = false;
        this.EM = context;
        this.rJU = fep;
        this.bTR = str;
        this.Da = i;
    }

    public View EM() {
        WeakReference<Activity> weakReference = this.vDE;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.vDE.get().findViewById(16908290);
    }

    public void Eq(int i) {
        this.hi = i;
    }

    public boolean Is(nO nOVar, Map<String, Object> map) {
        return false;
    }

    public void eV(boolean z) {
        this.sWS = z;
    }

    public String rJU() {
        return this.Is;
    }

    public void vDE(View view) {
        if (view != null) {
            this.nO = new WeakReference<>(view);
        }
    }

    public static boolean Eq(View view) {
        return 520093705 == view.getId() || 520093707 == view.getId() || 520093703 == view.getId() || Is(view.getContext()) == view.getId() || YWK.CM == view.getId() || YWK.slp == view.getId();
    }

    public void Is(rJU rju) {
        this.YWK = rju;
    }

    public View eV() {
        WeakReference<Activity> weakReference = this.vDE;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        View findViewById = this.vDE.get().findViewById(520093713);
        return findViewById == null ? this.vDE.get().findViewById(520093713) : findViewById;
    }

    public void vDE(int i) {
        this.zN = i;
    }

    public void EM(int i) {
        this.ySz = i;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.Da.vDE vde) {
        this.Dv = vde;
    }

    public void Is(PAGNativeAd pAGNativeAd) {
        this.vZ = pAGNativeAd;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.Eq.Is is) {
        this.ID = is;
    }

    public void Is(C3788BsUTWEAMAI bsUTWEAMAI) {
        this.Bm = bsUTWEAMAI;
    }

    public void Is(Is is) {
        this.eAq = is;
    }

    public void Is(Activity activity) {
        if (activity != null) {
            this.vDE = new WeakReference<>(activity);
        }
    }

    public vDE(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i, boolean z) {
        this(context, fep, str, i);
        this.Eq = z;
    }

    public void Is(View view) {
        if (view != null) {
            this.VH = new WeakReference<>(view);
        }
    }

    public void Is(Map<String, Object> map) {
        Map<String, Object> map2 = this.uQ;
        if (map2 != null) {
            map2.putAll(map);
            map.putAll(this.uQ);
        }
        this.uQ = map;
    }

    public void Is(int i) {
        this.aW = i;
    }

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        int i;
        View view2;
        View view3;
        View view4 = view;
        boolean z3 = z;
        if (this.EM == null) {
            this.EM = uQ.Is();
        }
        if ((this.Eq || !Is(view, 1, f, f2, f3, f4, sparseArray, z)) && this.EM != null) {
            Bm bm = this.eV;
            Activity activity = null;
            if (bm != null) {
                int i2 = bm.eAq;
                JSONObject jSONObject3 = bm.vZ;
                JSONObject jSONObject4 = bm.uQ;
                z2 = bm.ID;
                i = i2;
                jSONObject2 = jSONObject3;
                jSONObject = jSONObject4;
            } else {
                i = -1;
                z2 = false;
                jSONObject2 = null;
                jSONObject = null;
            }
            long j = this.DaZ;
            long j2 = this.SSI;
            WeakReference<View> weakReference = this.VH;
            if (weakReference == null) {
                view2 = null;
            } else {
                view2 = weakReference.get();
            }
            WeakReference<View> weakReference2 = this.nO;
            if (weakReference2 == null) {
                view3 = null;
            } else {
                view3 = weakReference2.get();
            }
            nO Is2 = Is(f, f2, f3, f4, sparseArray, j, j2, view2, view3, rJU(), Ayh.bTR(this.EM), Ayh.VH(this.EM), Ayh.Da(this.EM), i, jSONObject2, jSONObject);
            this.PLq = Is2;
            if (!Is(Is2, this.uQ)) {
                if (this.Bm != null) {
                    if (this.uQ == null) {
                        this.uQ = new HashMap();
                    }
                    this.uQ.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.Bm.rJU()));
                }
                feP fep = this.rJU;
                int i3 = 1;
                if (this.Eq || z2) {
                    boolean z4 = z;
                    nO nOVar = this.PLq;
                    String str = this.bTR;
                    Map<String, Object> map = this.uQ;
                    if (!z4) {
                        i3 = 2;
                    }
                    com.bytedance.sdk.openadsdk.EM.Eq.Is("click", fep, nOVar, str, true, map, i3);
                    return;
                }
                Is is = this.eAq;
                View view5 = view;
                if (is != null) {
                    is.Is(view5, -1);
                }
                boolean z5 = z;
                if (Is(view5, z5)) {
                    boolean vDE2 = SSI.vDE(fep);
                    String Is3 = vDE2 ? this.bTR : sp.Is(this.Da);
                    if (view5 != null) {
                        try {
                            if (((Boolean) view5.getTag(520093762)).booleanValue()) {
                                Tf.Is(true);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (view5 != null) {
                        activity = com.bytedance.sdk.component.utils.vDE.Is(view);
                    }
                    boolean Is4 = Tf.Is(activity == null ? this.EM : activity, fep, this.Da, this.vZ, this.ID, Is3, this.YWK, vDE2, 0);
                    Tf.Is(false);
                    if (Is4 || fep == null || fep.iek() == null || fep.iek().Eq() != 2) {
                        if (fep != null && !Is4 && TextUtils.isEmpty(fep.iM()) && com.bytedance.sdk.openadsdk.EM.vDE.Is(this.bTR)) {
                            bTR.Is(this.EM, this.bTR).Eq(fep);
                        }
                        nO nOVar2 = this.PLq;
                        String str2 = this.bTR;
                        Map<String, Object> map2 = this.uQ;
                        if (!z5) {
                            i3 = 2;
                        }
                        com.bytedance.sdk.openadsdk.EM.Eq.Is("click", fep, nOVar2, str2, Is4, map2, i3);
                    }
                }
            }
        }
    }

    public boolean Is(View view, boolean z) {
        return Is(view, this.rJU, z);
    }

    public static boolean Is(View view, feP fep, boolean z) {
        if (!(view == null || fep == null)) {
            try {
                int i = com.bytedance.sdk.component.adexpress.dynamic.Is.ySz;
                String valueOf = String.valueOf(view.getTag(i));
                if (view.getTag(i) != null && !TextUtils.isEmpty(valueOf)) {
                    if ("click".equals(valueOf)) {
                        return z;
                    }
                    return true;
                }
            } catch (Exception unused) {
            }
            if (Eq(view)) {
                if (fep.UJ() != 1 || z) {
                    return true;
                }
                return false;
            } else if (fep.sIi() != 1 || z) {
                return true;
            } else {
                return false;
            }
        }
        return true;
    }

    public nO Is(float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, long j, long j2, View view, View view2, String str, float f5, int i, float f6, int i2, JSONObject jSONObject, JSONObject jSONObject2) {
        float f7 = f;
        float f8 = f2;
        float f9 = f3;
        float f10 = f4;
        long j3 = j;
        long j4 = j2;
        SparseArray<Eq.Is> sparseArray2 = sparseArray;
        return new nO.Is().rJU(f).eV(f2).EM(f3).Eq(f4).vDE(j).Is(j2).vDE(Ayh.Is(view)).Is(Ayh.Is(view2)).Eq(Ayh.Eq(view)).EM(Ayh.Eq(view2)).EM(this.hi).eV(this.zN).rJU(this.aW).Is(sparseArray).vDE(VH.vDE().Is() ? 1 : 2).Is(str).Is(f5).Eq(i).vDE(f6).Is(i2).Is(jSONObject).vDE(jSONObject2).Is();
    }

    public boolean Is(View view, int i, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        if (this.Dv == null) {
            return false;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.nO;
        if (weakReference != null) {
            iArr = Ayh.Is(weakReference.get());
            iArr2 = Ayh.Eq(this.nO.get());
        }
        this.Dv.Is(view, i, new Bm.Is().EM(f).Eq(f2).vDE(f3).Is(f4).vDE(this.DaZ).Is(this.SSI).EM(iArr[0]).eV(iArr[1]).rJU(iArr2[0]).bTR(iArr2[1]).Is(sparseArray).Is(z).Is());
        return true;
    }

    private static int Is(Context context) {
        if (jT == Integer.MIN_VALUE) {
            jT = iEF.eV(context, "btn_native_creative");
        }
        return jT;
    }

    public void Is(String str) {
        this.Is = str;
    }
}
