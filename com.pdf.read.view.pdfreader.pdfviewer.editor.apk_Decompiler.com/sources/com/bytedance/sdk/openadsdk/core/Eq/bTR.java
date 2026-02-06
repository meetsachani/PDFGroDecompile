package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.aW;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class bTR extends PAGBannerAd {
    private int Da = 0;
    private boolean EM;
    protected AdSlot Eq;
    protected Context Is;
    private List<Is> PLq;
    private int VH = 0;
    private boolean bTR;
    private boolean eV;
    /* access modifiers changed from: private */
    public final AtomicBoolean nO = new AtomicBoolean(false);
    private eV rJU;
    protected feP vDE;

    public interface Is {
        void Is();
    }

    public bTR(Context context, feP fep, AdSlot adSlot) {
        this.Is = context;
        this.vDE = fep;
        this.Eq = adSlot;
        this.Da = (int) adSlot.getExpressViewAcceptedWidth();
        this.VH = (int) this.Eq.getExpressViewAcceptedHeight();
        Is(this.vDE);
        vDE(fep);
    }

    private void vDE(feP fep) {
        com.bytedance.sdk.openadsdk.core.model.Is vDE2;
        if (fep != null && (vDE2 = fep.vDE()) != null) {
            this.PLq = new ArrayList();
            int size = vDE2.eV().size();
            if (this.bTR) {
                this.rJU = new eV(vDE2.PLq(), this.Is, this.Da, this.VH);
                for (int i = 0; i < size; i++) {
                    this.Eq.setExpressViewAccepted((float) (((this.Da - Ayh.Eq(this.Is, (float) vDE2.PLq().eV())) - Ayh.Eq(this.Is, (float) vDE2.PLq().rJU())) - (Ayh.Eq(this.Is, (float) vDE2.PLq().bTR()) * 2)), (float) this.VH);
                    feP fep2 = vDE2.eV().get(i);
                    if (i != 0) {
                        Is(i, fep2);
                    }
                    Is is = new Is(this.Is, fep2, this.Eq, this, true);
                    is.Is(i);
                    this.PLq.add(is);
                }
                this.rJU.Is(this.PLq);
                return;
            }
            this.PLq.add(new Is(this.Is, fep, this.Eq, this, false));
        }
    }

    public void destroy() {
        try {
            List<Is> list = this.PLq;
            if (list != null && !list.isEmpty()) {
                if (this.bTR) {
                    this.rJU.Is();
                } else {
                    this.PLq.get(0).bTR();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public PAGBannerSize getBannerSize() {
        return this.Eq != null ? new PAGBannerSize(this.Da, this.VH) : new PAGBannerSize(0, 0);
    }

    public View getBannerView() {
        try {
            List<Is> list = this.PLq;
            if (list != null && !list.isEmpty()) {
                return this.bTR ? this.rJU.vDE() : this.PLq.get(0).Is();
            }
        } catch (Throwable unused) {
        }
        return new View(this.Is);
    }

    public Object getExtraInfo(String str) {
        feP fep = this.vDE;
        if (fep == null || fep.XLR() == null) {
            return null;
        }
        try {
            return this.vDE.XLR().get(str);
        } catch (Throwable th) {
            ySz.Eq("PAGBannerAdImpl", th.getMessage());
            return null;
        }
    }

    public Map<String, Object> getMediaExtraInfo() {
        feP fep = this.vDE;
        if (fep != null) {
            return fep.XLR();
        }
        return null;
    }

    public void loss(Double d, String str, String str2) {
        if (!this.eV) {
            aW.Is(this.vDE, d, str, str2);
            this.eV = true;
        }
    }

    public void setAdInteractionCallback(final PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        List<Is> list = this.PLq;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.PLq.size(); i++) {
                this.PLq.get(i).Is((PAGBannerAdInteractionCallback) new PAGBannerAdInteractionCallback() {
                    public void onAdClicked() {
                        PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
                        if (pAGBannerAdInteractionCallback != null) {
                            pAGBannerAdInteractionCallback.onAdClicked();
                        }
                    }

                    public void onAdDismissed() {
                        PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
                        if (pAGBannerAdInteractionCallback != null) {
                            pAGBannerAdInteractionCallback.onAdDismissed();
                        }
                    }

                    public void onAdShowFailed(@NonNull PAGErrorModel pAGErrorModel) {
                        PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback;
                        if (pAGBannerAdInteractionCallback != null) {
                            pAGBannerAdInteractionCallback.onAdShowFailed(pAGErrorModel);
                        }
                    }

                    public void onAdShowed() {
                        PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback;
                        if (bTR.this.nO.compareAndSet(false, true) && (pAGBannerAdInteractionCallback = pAGBannerAdInteractionCallback) != null) {
                            pAGBannerAdInteractionCallback.onAdShowed();
                        }
                    }
                });
            }
        }
    }

    public void setAdInteractionListener(final PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        List<Is> list = this.PLq;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < this.PLq.size(); i++) {
                this.PLq.get(i).Is((PAGBannerAdInteractionListener) new PAGBannerAdInteractionListener() {
                    public void onAdClicked() {
                        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = pAGBannerAdInteractionListener;
                        if (pAGBannerAdInteractionListener != null) {
                            pAGBannerAdInteractionListener.onAdClicked();
                        }
                    }

                    public void onAdDismissed() {
                        PAGBannerAdInteractionListener pAGBannerAdInteractionListener = pAGBannerAdInteractionListener;
                        if (pAGBannerAdInteractionListener != null) {
                            pAGBannerAdInteractionListener.onAdDismissed();
                        }
                    }

                    public void onAdShowed() {
                        PAGBannerAdInteractionListener pAGBannerAdInteractionListener;
                        if (bTR.this.nO.compareAndSet(false, true) && (pAGBannerAdInteractionListener = pAGBannerAdInteractionListener) != null) {
                            pAGBannerAdInteractionListener.onAdShowed();
                        }
                    }
                });
            }
        }
    }

    public void win(Double d) {
        if (!this.EM) {
            aW.Is(this.vDE, d);
            this.EM = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0017, code lost:
        if (r2.eV().size() > 1) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Is(com.bytedance.sdk.openadsdk.core.model.feP r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x001d
            com.bytedance.sdk.openadsdk.core.model.Is r2 = r2.vDE()
            if (r2 == 0) goto L_0x001d
            boolean r0 = r2.Bm()
            if (r0 == 0) goto L_0x001a
            java.util.List r2 = r2.eV()
            int r2 = r2.size()
            r0 = 1
            if (r2 <= r0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r0 = 0
        L_0x001b:
            r1.bTR = r0
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Eq.bTR.Is(com.bytedance.sdk.openadsdk.core.model.feP):void");
    }

    public boolean Is() {
        return this.bTR;
    }

    private void Is(int i, feP fep) {
        if (i != 0) {
            if (!TextUtils.isEmpty(fep.LD())) {
                fep.Bm("0");
            }
            Map<String, Object> XLR = fep.XLR();
            if (XLR != null && XLR.containsKey("price")) {
                XLR.put("price", "0");
            }
        }
    }
}
