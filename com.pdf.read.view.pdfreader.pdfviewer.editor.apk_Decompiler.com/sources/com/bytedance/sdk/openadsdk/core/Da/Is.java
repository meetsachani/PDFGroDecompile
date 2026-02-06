package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;

public abstract class Is extends Eq {
    protected int Da;
    protected com.bytedance.sdk.openadsdk.Eq.Eq EM;
    /* access modifiers changed from: protected */
    public feP Eq;
    private bTR Is;
    protected boolean PLq = true;
    protected int VH;
    protected int bTR;
    protected String eAq;
    protected TTDislikeDialogAbstract eV;
    protected boolean nO = true;
    /* access modifiers changed from: protected */
    public String rJU = "embeded_ad";
    /* access modifiers changed from: protected */
    public Context vDE;

    public Is(@NonNull Context context) {
        super(context);
        setTag("tt_express_backup_fl_tag_26");
    }

    public void Is() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.eV;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.Eq.Eq eq = this.EM;
        if (eq != null) {
            eq.Is();
        } else {
            TTDelegateActivity.Is(this.Eq, (String) null);
        }
    }

    public abstract void Is(View view, int i, Bm bm);

    public String getDescription() {
        return !TextUtils.isEmpty(this.Eq.qw()) ? this.Eq.qw() : !TextUtils.isEmpty(this.Eq.Io()) ? this.Eq.Io() : "";
    }

    public String getNameOrSource() {
        feP fep = this.Eq;
        return fep == null ? "" : (fep.Ucx() == null || TextUtils.isEmpty(this.Eq.Ucx().vDE())) ? !TextUtils.isEmpty(this.Eq.ob()) ? this.Eq.ob() : "" : this.Eq.Ucx().vDE();
    }

    public float getRealHeight() {
        return (float) Ayh.Eq(this.vDE, (float) this.Da);
    }

    public float getRealWidth() {
        return (float) Ayh.Eq(this.vDE, (float) this.bTR);
    }

    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        return (this.Eq.Ucx() == null || TextUtils.isEmpty(this.Eq.Ucx().vDE())) ? !TextUtils.isEmpty(this.Eq.ob()) ? this.Eq.ob() : !TextUtils.isEmpty(this.Eq.qw()) ? this.Eq.qw() : "" : this.Eq.Ucx().vDE();
    }

    public rJU getVideoView() {
        rJU rju;
        feP fep = this.Eq;
        if (!(fep == null || this.vDE == null)) {
            if (feP.eV(fep)) {
                try {
                    rju = new rJU(this.vDE, this.Eq, this.rJU, true, false, this.Is);
                    rju.setVideoCacheUrl(this.eAq);
                    rju.setControllerStatusCallBack(new rJU.vDE() {
                        public void Is(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    rju.setIsAutoPlay(this.nO);
                    rju.Is(this.PLq, "bannerGetVideoView");
                } catch (Throwable unused) {
                }
                if (feP.eV(this.Eq) || rju == null || !rju.Is(0, true, false)) {
                    return null;
                }
                return rju;
            }
            rju = null;
            if (feP.eV(this.Eq)) {
            }
        }
        return null;
    }

    public void setDislikeInner(SSI ssi) {
        if (ssi instanceof com.bytedance.sdk.openadsdk.Eq.Eq) {
            this.EM = (com.bytedance.sdk.openadsdk.Eq.Eq) ssi;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        feP fep;
        if (!(tTDislikeDialogAbstract == null || (fep = this.Eq) == null)) {
            tTDislikeDialogAbstract.setMaterialMeta(fep.TO(), this.Eq.bx());
        }
        this.eV = tTDislikeDialogAbstract;
    }

    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public Is(@NonNull Context context, String str) {
        super(context);
        this.eAq = str;
        setTag("tt_express_backup_fl_tag_26");
    }

    public void Is(View view, boolean z) {
        vDE vde;
        if (view != null) {
            if (z) {
                Context context = this.vDE;
                feP fep = this.Eq;
                String str = this.rJU;
                vde = new com.bytedance.sdk.openadsdk.core.vDE.Is(context, fep, str, sp.Is(str));
            } else {
                Context context2 = this.vDE;
                feP fep2 = this.Eq;
                String str2 = this.rJU;
                vde = new vDE(context2, fep2, str2, sp.Is(str2));
            }
            view.setOnTouchListener(vde);
            view.setOnClickListener(vde);
            vde.Is((vDE) new vDE() {
                public void Is(View view, int i, Bm bm) {
                    Is.this.Is(view, i, bm);
                }
            });
        }
    }

    public void Is(int i) {
        this.PLq = uQ.EM().vDE(String.valueOf(this.VH));
        int vDE2 = uQ.EM().vDE(i);
        if (3 == vDE2) {
            this.nO = false;
            return;
        }
        int Eq2 = ID.Eq(uQ.Is());
        if (1 != vDE2 || !sp.EM(Eq2)) {
            if (2 == vDE2) {
                if (sp.eV(Eq2) || sp.EM(Eq2) || sp.rJU(Eq2)) {
                    this.nO = true;
                    return;
                }
                return;
            } else if (5 != vDE2) {
                return;
            } else {
                if (!sp.EM(Eq2) && !sp.rJU(Eq2)) {
                    return;
                }
            }
        }
        this.nO = true;
    }

    public void Is(View view) {
        feP fep = this.Eq;
        if (fep != null && fep.Zs() != null && view != null) {
            boolean z = true;
            if (this.Eq.zcA() != 1 || !this.nO) {
                z = false;
            }
            Is(view, z);
        }
    }
}
