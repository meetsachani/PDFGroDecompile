package com.bytedance.sdk.openadsdk.Eq;

import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

public class nO {
    public static int EM = 3;
    public static int Eq = 2;
    public static FilterWord Is = new FilterWord("", "");
    public static int eV = 4;
    public static int vDE = 1;
    private String Bm;
    private final Set<vDE> Da = new HashSet();
    private int Dv;
    private int ID;
    private String PLq;
    private final Set<EM> VH = new HashSet();
    private String YWK;
    private final Set<Eq> bTR = new HashSet();
    private String eAq;
    private final Set<Is> nO = new HashSet();
    protected IListenerManager rJU;
    private JSONObject sWS;
    private feP uQ;
    /* access modifiers changed from: private */
    public String vZ;
    private FilterWord ySz;

    public interface EM {
        void Is(String str);
    }

    public interface Eq {
        void Is(FilterWord filterWord);
    }

    public interface Is {
        void Is(List<FilterWord> list);
    }

    public interface vDE {
        void Is(int i);
    }

    private void nO() {
        for (Eq Is2 : this.bTR) {
            Is2.Is(this.ySz);
        }
    }

    public int Da() {
        return this.ID;
    }

    public void EM() {
        if (!Eq() && !TextUtils.isEmpty(this.Bm)) {
            this.ySz = new FilterWord("0:00", this.Bm);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.ySz);
        if (!TextUtils.isEmpty(this.PLq)) {
            if (TextUtils.isEmpty(this.Bm)) {
                vDE.Is().Is(this.PLq, arrayList, this.eAq);
            } else {
                if (this.sWS == null) {
                    feP fep = this.uQ;
                    if (fep != null) {
                        this.sWS = fep.FWH();
                    } else {
                        try {
                            this.sWS = new JSONObject(this.YWK);
                        } catch (Throwable th) {
                            ySz.Is("TTDislikeManager", "creative info to json exception", th);
                        }
                    }
                }
                vDE.Is().Is(this.PLq, arrayList, this.sWS, this.Bm, this.eAq);
            }
        }
        if (!TextUtils.isEmpty(this.vZ)) {
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                EM("onItemClickClosed");
            } else {
                bTR.Is eV2 = VH.vDE().eV(this.vZ);
                if (eV2 != null) {
                    eV2.Is();
                    VH.vDE().rJU(this.vZ);
                }
            }
        }
        for (vDE Is2 : this.Da) {
            Is2.Is(vDE);
        }
        Is(Is);
        Eq("");
    }

    public boolean Eq() {
        FilterWord filterWord = this.ySz;
        return filterWord != null && !filterWord.equals(Is);
    }

    public boolean VH() {
        return this.ID < this.Dv;
    }

    public String bTR() {
        return this.Bm;
    }

    public void eV() {
        for (vDE Is2 : this.Da) {
            Is2.Is(Eq);
        }
    }

    public void rJU() {
        for (vDE Is2 : this.Da) {
            Is2.Is(eV);
        }
    }

    public void vDE(String str) {
        this.eAq = str;
    }

    public void Eq(String str) {
        this.Bm = str;
        for (EM Is2 : this.VH) {
            Is2.Is(this.Bm);
        }
    }

    public void Is() {
        this.bTR.clear();
        this.Da.clear();
        this.VH.clear();
        this.nO.clear();
    }

    public FilterWord vDE() {
        return this.ySz;
    }

    public void Is(String str) {
        this.PLq = str;
    }

    public void Is(FilterWord filterWord) {
        this.ySz = filterWord;
        nO();
    }

    public void Is(Eq eq) {
        this.bTR.add(eq);
    }

    public void Is(vDE vde) {
        this.Da.add(vde);
    }

    public void Is(EM em) {
        this.VH.add(em);
    }

    public void Is(Is is) {
        this.nO.add(is);
    }

    public void Is(List<FilterWord> list) {
        for (Is Is2 : this.nO) {
            Is2.Is(list);
        }
    }

    public IListenerManager Is(int i) {
        if (this.rJU == null) {
            this.rJU = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is(i));
        }
        return this.rJU;
    }

    public static void Is(final int i, final String str, final bTR.Is is) {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            jT.Eq(new Da("DislikeClosed_registerMultiProcessListener") {
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Is Is2 = com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is();
                    if (i == 6 && is != null) {
                        try {
                            com.bytedance.sdk.openadsdk.multipro.aidl.vDE.vDE vde = new com.bytedance.sdk.openadsdk.multipro.aidl.vDE.vDE(str, is);
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(Is2.Is(6));
                            if (asInterface != null) {
                                asInterface.registerDisLikeClosedListener(str, vde);
                            }
                        } catch (RemoteException e) {
                            ySz.Eq("TTDislikeManager", e.getMessage());
                        }
                    }
                }
            }, 5);
        }
    }

    public static void Is(final int i, final String str) {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            jT.Eq(new Da("DislikeClosed_unregisterMultiProcessListener") {
                public void run() {
                    com.bytedance.sdk.openadsdk.multipro.aidl.Is Is2 = com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is();
                    if (i == 6) {
                        try {
                            IListenerManager asInterface = IListenerManager.Stub.asInterface(Is2.Is(6));
                            if (asInterface != null) {
                                asInterface.unregisterDisLikeClosedListener(str);
                            }
                        } catch (RemoteException unused) {
                        }
                    }
                }
            }, 5);
        }
    }

    private void EM(final String str) {
        jT.Eq(new Da("Reward_executeMultiProcessCallback") {
            public void run() {
                try {
                    if (!TextUtils.isEmpty(nO.this.vZ)) {
                        nO.this.Is(6).executeDisLikeClosedCallback(nO.this.vZ, str);
                    }
                } catch (Throwable th) {
                    ySz.Is("TTDislikeManager", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void Is(String str, feP fep) {
        this.YWK = str;
        this.uQ = fep;
    }

    public void Is(int i, int i2) {
        this.ID = i;
        this.Dv = i2;
    }
}
