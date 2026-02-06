package com.bytedance.sdk.component.adexpress.dynamic.Is;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Bm;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DaZ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.HO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ID;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.PLq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.SSI;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Tf;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.VH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Xfp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YWK;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.aW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.by;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eAq;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.feP;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.hi;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.iEF;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rJU;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.sWS;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.uQ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ySz;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zN;
import com.bytedance.sdk.component.adexpress.vDE.vZ;

public class vDE {
    public static eV Is(Context context, DynamicRootView dynamicRootView, Da da) {
        vZ renderRequest;
        if (context == null || dynamicRootView == null || da == null || da.nO() == null) {
            return null;
        }
        switch (da.nO().Is()) {
            case -1:
                return new vW(context, dynamicRootView, da);
            case 0:
                return new DaZ(context, dynamicRootView, da);
            case 1:
                return new PLq(context, dynamicRootView, da);
            case 2:
                return new bTR(context, dynamicRootView, da);
            case 3:
                return new VH(context, dynamicRootView, da);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.vZ(context, dynamicRootView, da);
            case 5:
                return new Bm(context, dynamicRootView, da);
            case 6:
            case 9:
            case 17:
                return new rJU(context, dynamicRootView, da);
            case 7:
                return new Tf(context, dynamicRootView, da);
            case 8:
                return new ID(context, dynamicRootView, da);
            case 10:
                return new YWK(context, dynamicRootView, da);
            case 11:
                return new Xfp(context, dynamicRootView, da);
            case 12:
                return new nO(context, dynamicRootView, da);
            case 13:
                return new SSI(context, dynamicRootView, da);
            case 14:
                return new hi(context, dynamicRootView, da);
            case 15:
                return EM.vDE() ? new zN(context, dynamicRootView, da) : new aW(context, dynamicRootView, da);
            case 16:
                return new PLq(context, dynamicRootView, da);
            case 18:
                return new iEF(context, dynamicRootView, da);
            case 19:
                return new HO(context, dynamicRootView, da);
            case 20:
                return new ySz(context, dynamicRootView, da);
            case 21:
                return new feP(context, dynamicRootView, da);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Da(context, dynamicRootView, da);
            case 23:
                return new uQ(context, dynamicRootView, da);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EM(context, dynamicRootView, da);
            case 25:
                return new eAq(context, dynamicRootView, da);
            case 26:
                return "vertical".equals(da.nO().eV().sJ()) ? new by(context, dynamicRootView, da) : new Eq(context, dynamicRootView, da);
            case 27:
                return new aW(context, dynamicRootView, da);
            case 28:
                if (!EM.vDE() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new sWS(context, dynamicRootView, da, renderRequest.Xfp());
            default:
                return null;
        }
    }
}
