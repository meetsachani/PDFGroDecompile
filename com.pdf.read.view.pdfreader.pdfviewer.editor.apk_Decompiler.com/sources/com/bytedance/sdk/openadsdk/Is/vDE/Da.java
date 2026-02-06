package com.bytedance.sdk.openadsdk.Is.vDE;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.YWK;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.aW;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class Da extends PAGNativeAd {
    private boolean Da;
    /* access modifiers changed from: protected */
    public Is EM;
    protected final Context Eq;
    /* access modifiers changed from: protected */
    public YWK Is;
    private boolean VH;
    protected String bTR;
    protected int eV;
    protected int rJU;
    /* access modifiers changed from: protected */
    public final feP vDE;

    public Da(@NonNull Context context, @NonNull feP fep, int i, boolean z) {
        this.vDE = fep;
        this.Eq = context;
        this.eV = i;
        this.rJU = fep.aqf();
        String Eq2 = sp.Eq(i);
        this.bTR = Eq2;
        if (z) {
            this.EM = new Is(context, fep, Eq2);
            this.Is = new YWK(context, this, fep, Is(i), this.EM);
        }
    }

    private List<View> Is(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                linkedList.add(list.get(i));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                linkedList.add(list2.get(i2));
            }
        }
        return linkedList;
    }

    public Is Da() {
        return this.EM;
    }

    public boolean bTR() {
        feP fep = this.vDE;
        return (fep == null || fep.tm() == 5 || uQ.EM().Eq(this.rJU) != 1) ? false : true;
    }

    public Object getExtraInfo(String str) {
        feP fep = this.vDE;
        if (fep == null || fep.XLR() == null) {
            return null;
        }
        try {
            return this.vDE.XLR().get(str);
        } catch (Throwable th) {
            ySz.Eq("TTNativeAdImpl", th.getMessage());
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

    public PAGNativeAdData getNativeAdData() {
        return new EM(Da());
    }

    public void loss(Double d, String str, String str2) {
        if (!this.VH) {
            aW.Is(this.vDE, d, str, str2);
            this.VH = true;
        }
    }

    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup != null && list != null && list.size() > 0) {
            Is(viewGroup, (List<View>) null, list, list2, view, new bTR(pAGNativeAdInteractionListener));
        }
    }

    public void showPrivacyActivity() {
    }

    public void win(Double d) {
        if (!this.Da) {
            aW.Is(this.vDE, d);
            this.Da = true;
        }
    }

    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    private String Is(int i) {
        if (i == 1) {
            return "banner_ad";
        }
        if (i != 2) {
            return "embeded_ad";
        }
        return "interaction";
    }

    public void Is(String str) {
        this.bTR = str;
    }

    public void Is(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final rJU rju) {
        if (viewGroup != null && list2 != null && list2.size() > 0) {
            if (bTR()) {
                list3 = Is(list2, list3);
            }
            List<View> list4 = list3;
            if (!(view == null || rju == null || !rju.vDE())) {
                view.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        final String Is2 = Xfp.Is();
                        TTDelegateActivity.Is(Da.this.vDE, Is2, new bTR.Is() {
                            public void Is() {
                                rju.Is();
                                VH.vDE().rJU(Is2);
                                PAGMediaView Is2 = Da.this.Da().Is();
                                if (Is2 != null) {
                                    Is2.close();
                                }
                            }
                        });
                    }
                });
            }
            this.Is.Is(viewGroup, list, list2, list4, view, rju);
            feP fep = this.vDE;
            eV.Is(viewGroup, this.vDE, (fep == null || fep.Lv() != 2) ? null : new eV.Is(this.vDE.mKm()));
        }
    }
}
