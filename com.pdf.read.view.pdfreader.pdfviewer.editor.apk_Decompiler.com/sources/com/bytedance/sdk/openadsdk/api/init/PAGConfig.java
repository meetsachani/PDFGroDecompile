package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.bTR.Eq.Eq;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.zN;
import com.bytedance.sdk.openadsdk.utils.sp;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0O0OOoO.C3797HISPj7KHQ7;

public final class PAGConfig implements InitConfig {
    private static String nO;
    private String Da;
    private int EM = -1;
    private int Eq;
    private String Is;
    private String PLq;
    private String VH;
    private boolean bTR;
    private int eV = -1;
    private int rJU = 0;
    private boolean vDE;

    public static class Builder {
        private String[] Da;
        private int EM = -1;
        private int Eq;
        private String Is;
        private String PLq = "";
        private String VH;
        private boolean bTR = false;
        private int eV = -1;
        private String nO;
        private int rJU = 0;
        private boolean vDE;

        public Builder appIcon(int i) {
            this.Eq = i;
            return this;
        }

        public Builder appId(String str) {
            this.Is = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.vDE(this.Is);
            pAGConfig.Is(this.Eq);
            pAGConfig.EM(this.rJU);
            pAGConfig.vDE(this.bTR);
            pAGConfig.vDE(this.EM);
            pAGConfig.Eq(this.eV);
            pAGConfig.Is(this.vDE);
            pAGConfig.Eq(this.VH);
            pAGConfig.Is(this.nO);
            pAGConfig.EM(this.PLq);
            return pAGConfig;
        }

        public Builder debugLog(boolean z) {
            this.vDE = z;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.Da = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.PLq = str;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
            this.EM = i;
            return this;
        }

        public Builder setPAConsent(@PAGConstant.PAGPAConsentType int i) {
            if (i == 0 || i == 1) {
                this.eV = i;
            } else {
                this.eV = -2;
            }
            return this;
        }

        public Builder setPackageName(String str) {
            this.VH = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.nO = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z) {
            this.bTR = z;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.rJU = i;
            return this;
        }

        public Builder useTextureView(boolean z) {
            return this;
        }
    }

    public static void debugLog(boolean z) {
        if (zN.Is() == null) {
            return;
        }
        if (z) {
            zN.Is().Eq(1);
            zN.Is().Is();
            return;
        }
        zN.Is().Eq(0);
        Eq.Is(Eq.Is.OFF);
        sWS.Eq();
        C3797HISPj7KHQ7.eyd3OXAZgV();
        ySz.vDE();
    }

    public static int getGDPRConsent() {
        if (!sp.VH("getGdpr")) {
            return -1;
        }
        int vDE2 = zN.Is().vDE();
        if (vDE2 == 1) {
            return 0;
        }
        if (vDE2 == 0) {
            return 1;
        }
        return vDE2;
    }

    public static int getPAConsent() {
        if (!sp.VH("getPAConsent")) {
            return -1;
        }
        return zN.Is().eV();
    }

    public static void setAppIconId(int i) {
        if (zN.Is() != null) {
            zN.Is().EM(i);
        }
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
        sp.VH("setGdpr");
        if (i < -1 || i > 1) {
            i = -1;
        }
        zN.Is().vDE(i);
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i) {
        if (sp.VH("setPAConsent")) {
            if (i == 1 || i == 0) {
                zN.Is().eV(i);
            } else {
                zN.Is().eV(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        nO = str;
    }

    public static void setUserData(String str) {
        if (zN.Is() != null) {
            zN.Is().vDE(str);
        }
    }

    public String getAdxId() {
        return this.PLq;
    }

    public int getAppIconId() {
        return this.Eq;
    }

    public String getAppId() {
        return this.Is;
    }

    public String getData() {
        return this.VH;
    }

    public boolean getDebugLog() {
        return this.vDE;
    }

    public int getGdpr() {
        return this.EM;
    }

    public int getPA() {
        return this.eV;
    }

    public String getPackageName() {
        return TextUtils.isEmpty(this.Da) ? nO : this.Da;
    }

    public int getTitleBarTheme() {
        return this.rJU;
    }

    public boolean isSupportMultiProcess() {
        return this.bTR;
    }

    public boolean isUseTextureView() {
        return true;
    }

    /* access modifiers changed from: private */
    @Deprecated
    public void EM(int i) {
        this.rJU = i;
    }

    /* access modifiers changed from: private */
    public void Eq(int i) {
        this.eV = i;
    }

    /* access modifiers changed from: private */
    public void EM(String str) {
        this.PLq = str;
    }

    /* access modifiers changed from: private */
    public void Eq(String str) {
        this.Da = str;
    }

    /* access modifiers changed from: private */
    public void Is(String str) {
        this.VH = str;
    }

    /* access modifiers changed from: private */
    public void vDE(String str) {
        this.Is = str;
    }

    /* access modifiers changed from: private */
    public void Is(boolean z) {
        this.vDE = z;
    }

    /* access modifiers changed from: private */
    public void vDE(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.EM = i;
    }

    /* access modifiers changed from: private */
    public void Is(int i) {
        this.Eq = i;
    }

    /* access modifiers changed from: private */
    public void vDE(boolean z) {
        this.bTR = z;
        HISPj7KHQ7.cWbN6pumKk(z);
    }
}
