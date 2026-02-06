package com.bytedance.sdk.openadsdk.core.nO.rJU;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.Da;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.vDE.EM.vDE;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class Eq implements YWK, sWS, EM, com.bytedance.sdk.component.adexpress.vDE.EM<View> {
    private static float Tf = 0.0f;
    private static float aW = 0.0f;
    private static float by = 0.0f;
    protected static int feP = uQ.vDE();
    private static float vW;
    private static long zN;
    /* access modifiers changed from: private */
    public final Runnable Ayh = new Runnable() {
        public void run() {
            if (Eq.this.SSI != null) {
                Eq eq = Eq.this;
                eq.vDE(eq.SSI);
            }
        }
    };
    protected float Bm;
    protected Da Da;
    protected JSONObject DaZ;
    protected long Dv;
    protected JSONObject EM;
    protected com.bytedance.adsdk.ugeno.vDE.Eq<View> Eq;
    protected WeakReference<View> HO;
    protected long ID;
    protected eAq Is;
    private EM JB;
    protected AtomicBoolean PLq;
    /* access modifiers changed from: private */
    public bTR SSI;
    protected com.bytedance.sdk.openadsdk.core.Da.sWS VH;
    private boolean Vf = false;
    public SparseArray<Eq.Is> Xfp = new SparseArray<>();
    protected float YWK;
    /* access modifiers changed from: private */
    public String Zgl = "";
    protected FrameLayout bTR;
    protected com.bytedance.adsdk.ugeno.vDE.Eq eAq;
    protected feP eV;
    private final boolean hi;
    protected String iEF;
    /* access modifiers changed from: private */
    public ySz jT;
    protected Bm nO;
    protected Is rJU;
    protected float sWS;
    private final com.bytedance.sdk.component.Da.Da sp = new com.bytedance.sdk.component.Da.Da("ugen_render_template") {
        public void run() {
            Eq eq = Eq.this;
            eq.EM = eq.Is();
            if (Eq.this.jT != null) {
                Eq eq2 = Eq.this;
                String unused = eq2.Zgl = eq2.jT.getUgenTemplateErrorReason();
            } else {
                String unused2 = Eq.this.Zgl = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.Bm.Eq().post(Eq.this.Ayh);
        }
    };
    protected float uQ;
    protected Context vDE;
    protected com.bytedance.adsdk.ugeno.vDE.Eq vZ;
    protected boolean ySz = true;

    static {
        if (uQ.Is() != null) {
        }
    }

    public Eq(Context context, feP fep, boolean z, Is is, ViewGroup viewGroup) {
        this.vDE = context;
        this.hi = z;
        this.Is = new eAq(context);
        this.eV = fep;
        this.rJU = is;
        this.bTR = new FrameLayout(context);
        this.PLq = new AtomicBoolean(false);
        if (viewGroup instanceof ySz) {
            this.jT = (ySz) viewGroup;
        }
        this.iEF = is.EM();
        JSONObject vDE2 = vDE();
        this.DaZ = vDE2;
        this.JB = new EM(this.vDE, this.eV, this.iEF, vDE2);
    }

    private void nO() {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> EM2;
        if (this.Eq != null) {
            if (this.eV.nwm() && (EM2 = this.Eq.EM("tvskip")) != null) {
                EM2.Eq(8);
            }
            com.bytedance.adsdk.ugeno.vDE.Eq<View> EM3 = this.Eq.EM("skip");
            if (EM3 == null || !(EM3 instanceof com.bytedance.adsdk.ugeno.VH.EM.Eq)) {
                return;
            }
            if (!vZ.eC().vZ(String.valueOf(this.eV.aqf())) || this.eV.SFV() == 5 || this.eV.SFV() == 6 || this.eV.sYD() == 3) {
                ((com.bytedance.adsdk.ugeno.VH.EM.Eq) EM3).eAq("local://tt_close_btn");
                EM3.vDE();
            }
        }
    }

    public com.bytedance.adsdk.ugeno.vDE.Eq Da() {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq == null) {
            return null;
        }
        return eq.EM("video");
    }

    public int EM() {
        this.Is.Is((sWS) this);
        this.Is.Is((YWK) this);
        com.bytedance.adsdk.ugeno.vDE.Eq<View> Is2 = this.Is.Is(this.EM);
        this.Eq = Is2;
        EM em = this.JB;
        if (!(em == null || Is2 == null)) {
            em.Is(Is2);
        }
        this.rJU.Tf().vDE();
        this.rJU.Tf().Eq();
        this.Is.vDE(this.DaZ);
        return 0;
    }

    public void Is(long j, long j2) {
    }

    public com.bytedance.adsdk.ugeno.vDE.Eq VH() {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq == null) {
            return null;
        }
        return eq.EM("feedback");
    }

    public com.bytedance.adsdk.ugeno.vDE.Eq bTR() {
        return null;
    }

    public View eV() {
        return this.bTR;
    }

    public void onvideoComplate() {
    }

    public com.bytedance.adsdk.ugeno.vDE.Eq rJU() {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq == null) {
            return null;
        }
        return eq.eV("PlayableComponent");
    }

    public void setSoundMute(boolean z) {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> EM2;
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq != null && (EM2 = eq.EM((String) CampaignEx.JSON_NATIVE_VIDEO_MUTE)) != null) {
            if (z) {
                ((com.bytedance.adsdk.ugeno.VH.EM.Eq) EM2).eAq("local://tt_reward_full_mute");
            } else {
                ((com.bytedance.adsdk.ugeno.VH.EM.Eq) EM2).eAq("local://tt_reward_full_unmute");
            }
            EM2.vDE();
        }
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.Eq != null) {
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
            }
            Is(charSequence, z2, i2, z);
            vDE(charSequence, z2, i2, z);
        }
    }

    public void setTimeUpdate(int i) {
    }

    /* access modifiers changed from: private */
    public void vDE(bTR btr) {
        this.rJU.Tf().Is();
        if (this.EM == null) {
            btr.Is((int) Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen template is null real reason is " + this.Zgl);
        } else if (this.DaZ == null) {
            btr.Is((int) Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen data is null");
        } else {
            int EM2 = EM();
            if (this.Is.Is()) {
                List<String> vDE2 = this.Is.vDE();
                if (vDE2 == null) {
                    btr.Is(138, "unknow widget");
                    return;
                }
                btr.Is(138, "unknow widget;" + vDE2.toString());
            } else if (EM2 != 0) {
                btr.Is(EM2, "ugen render fail");
            } else if (this.Eq != null) {
                vDE vde = new vDE();
                this.nO = vde;
                vde.Is(true);
                this.nO.Is(Eq());
                setSoundMute(this.hi);
                nO();
                com.bytedance.adsdk.ugeno.vDE.Eq Da2 = Da();
                this.eAq = Da2;
                if (Da2 != null && (Da2 instanceof vDE)) {
                    ((vDE) this.nO).Is(((vDE) Da2).EM());
                }
                com.bytedance.adsdk.ugeno.vDE.Eq VH2 = VH();
                EM em = this.JB;
                if (em != null) {
                    em.Is();
                }
                if (!(VH2 == null || VH2.PLq() == null)) {
                    this.HO = new WeakReference<>(VH2.PLq());
                }
                com.bytedance.adsdk.ugeno.vDE.Eq rJU2 = rJU();
                this.vZ = rJU2;
                if (rJU2 != null && (rJU2 instanceof com.bytedance.adsdk.ugeno.VH.vDE.vDE)) {
                    ((vDE) this.nO).vDE((FrameLayout) rJU2.PLq());
                }
                if (SSI.Eq(this.eV)) {
                    com.bytedance.adsdk.ugeno.vDE.Eq bTR2 = bTR();
                    if (bTR2 instanceof com.bytedance.sdk.openadsdk.core.nO.vDE.vDE.vDE) {
                        ((vDE) this.nO).Eq(((com.bytedance.sdk.openadsdk.core.nO.vDE.vDE.vDE) bTR2).EM());
                    }
                }
                int jT2 = this.Eq.jT();
                int Zgl2 = this.Eq.Zgl();
                this.bTR.removeAllViews();
                this.bTR.addView(this.Eq.PLq(), new FrameLayout.LayoutParams(jT2, Zgl2));
                float aW2 = this.rJU.aW();
                float vW2 = this.rJU.vW();
                float vDE3 = (float) Ayh.vDE(this.vDE, aW2);
                float vDE4 = (float) Ayh.vDE(this.vDE, vW2);
                if (Eq() != 7) {
                    this.bTR.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                } else if (vW2 <= 0.0f) {
                    this.bTR.setLayoutParams(new FrameLayout.LayoutParams((int) vDE3, -2));
                } else {
                    this.bTR.setLayoutParams(new FrameLayout.LayoutParams((int) vDE3, (int) vDE4));
                }
                if (vW2 <= 0.0f || aW2 <= 0.0f) {
                    this.bTR.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int Eq2 = Ayh.Eq(this.vDE, (float) this.bTR.getMeasuredWidth());
                    int Eq3 = Ayh.Eq(this.vDE, (float) this.bTR.getMeasuredHeight());
                    this.nO.Is((double) Eq2);
                    this.nO.vDE((double) Eq3);
                } else {
                    this.nO.Is((double) aW2);
                    this.nO.vDE((double) vW2);
                }
                if (this.PLq.get()) {
                    btr.Is((int) Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "ugen render timeout");
                    return;
                }
                this.Is.Is((com.bytedance.adsdk.ugeno.vDE.Eq) this.Eq, "renderDidFinish", new Object[0]);
                btr.Is((View) this.bTR, this.nO);
            } else {
                btr.Is(138, "ugen render error");
            }
        }
    }

    public int Eq() {
        return this.eV.mKm();
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq, String str, rJU.Is is) {
    }

    public void Is(bTR btr) {
        this.SSI = btr;
        jT.vDE(this.sp);
    }

    public JSONObject Is() {
        return this.rJU.Eq();
    }

    public void Is(boolean z) {
        this.PLq.set(z);
    }

    public void Is(Da da) {
        this.Da = da;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.Da.sWS sws) {
        this.VH = sws;
    }

    public void Is(eV eVVar) {
        EM em = this.JB;
        if (em != null) {
            em.Is(eVVar);
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.core.vZ vZVar, sWS.vDE vde, sWS.Is is) {
        if (vZVar != null) {
            if (vZVar.vDE() == 1 || vZVar.vDE() == 4) {
                Is(vZVar);
            }
            if (vZVar.vDE() == 10) {
                Is(vZVar.Eq());
            }
            if (vde != null && vZVar.EM() != null) {
                vde.Is(vZVar.EM());
            }
        }
    }

    private void Is(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> EM2;
        if (this.Eq != null && jSONObject != null) {
            String optString = jSONObject.optString("type");
            String optString2 = jSONObject.optString("nodeId");
            if (TextUtils.isEmpty(optString2) || (EM2 = this.Eq.EM(optString2)) == null) {
                return;
            }
            if (TextUtils.equals(optString, "onShow")) {
                EM2.Eq(0);
            } else if (TextUtils.equals(optString, "onDismiss")) {
                EM2.Eq(8);
            }
        }
    }

    private void Is(com.bytedance.adsdk.ugeno.core.vZ vZVar) {
        int i;
        JSONObject jSONObject;
        boolean z;
        String str;
        EM em;
        EM em2;
        EM em3;
        int i2 = 5;
        boolean z2 = true;
        if (this.Da != null) {
            String optString = vZVar.Eq().optString("type");
            if ("swiperLeft".equals(optString) && (em3 = this.JB) != null) {
                em3.vDE();
            } else if (!"swiperRight".equals(optString) || (em2 = this.JB) == null) {
                if (!"swiperClick".equals(optString) || (em = this.JB) == null) {
                    jSONObject = null;
                    z = false;
                    i = 0;
                } else {
                    z = em.Is(vZVar);
                    jSONObject = this.JB.EM();
                    i = 2;
                }
                optString.getClass();
                char c = 65535;
                switch (optString.hashCode()) {
                    case -314498168:
                        if (optString.equals(ShareConstants.WEB_DIALOG_PARAM_PRIVACY)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -191501435:
                        if (optString.equals("feedback")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 3363353:
                        if (optString.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 3532159:
                        if (optString.equals("skip")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 112202875:
                        if (optString.equals("video")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 1820422063:
                        if (optString.equals("creative")) {
                            c = 5;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        i2 = 7;
                        break;
                    case 1:
                        i2 = 3;
                        break;
                    case 2:
                        break;
                    case 3:
                        i2 = 6;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 2;
                        break;
                    default:
                        i2 = i;
                        break;
                }
                com.bytedance.adsdk.ugeno.vDE.Eq Is2 = vZVar.Is();
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                WeakReference<View> weakReference = this.HO;
                if (weakReference != null) {
                    int[] Is3 = Ayh.Is(weakReference.get());
                    if (Is3 != null) {
                        iArr = Is3;
                    }
                    int[] Eq2 = Ayh.Eq(this.HO.get());
                    if (Eq2 != null) {
                        iArr2 = Eq2;
                    }
                }
                Bm.Is Is4 = new Bm.Is().EM(this.Bm).Eq(this.sWS).vDE(this.YWK).Is(this.uQ).vDE(this.ID).Is(this.Dv).EM(iArr[0]).eV(iArr[1]).rJU(iArr2[0]).bTR(iArr2[1]).Is(this.Xfp);
                if (vZVar.vDE() == 1 && !this.ySz) {
                    z2 = false;
                }
                Bm.Is Is5 = Is4.Is(z2);
                if (Is2 == null) {
                    str = "";
                } else {
                    str = Is2.JB() + "_" + Is2.Tf();
                }
                this.Da.Is(vZVar.Is().PLq(), i2, Is5.Is(str).vDE(z).vDE(jSONObject).Is());
            } else {
                em2.Eq();
            }
        }
    }

    public JSONObject vDE() {
        return this.rJU.by();
    }

    private void vDE(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> EM2;
        View PLq2;
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq != null && (EM2 = eq.EM("skip")) != null && (PLq2 = EM2.PLq()) != null) {
            int i2 = 0;
            if (!z && !z2) {
                i2 = 8;
            }
            PLq2.setVisibility(i2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0058, code lost:
        if (Tf <= ((float) r2)) goto L_0x005b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq r12, android.view.MotionEvent r13) {
        /*
            r11 = this;
            int r12 = r13.getAction()
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L_0x00b9
            r2 = -1
            if (r12 == r1) goto L_0x0083
            r3 = 2
            if (r12 == r3) goto L_0x0011
        L_0x000e:
            r4 = r2
            goto L_0x00d7
        L_0x0011:
            float r12 = by
            float r2 = r13.getX()
            float r4 = aW
            float r2 = r2 - r4
            float r2 = java.lang.Math.abs(r2)
            float r2 = r2 + r12
            by = r2
            float r12 = Tf
            float r2 = r13.getY()
            float r4 = vW
            float r2 = r2 - r4
            float r2 = java.lang.Math.abs(r2)
            float r2 = r2 + r12
            Tf = r2
            float r12 = r13.getX()
            aW = r12
            float r12 = r13.getY()
            vW = r12
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = zN
            long r4 = r4 - r6
            r6 = 200(0xc8, double:9.9E-322)
            int r12 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r12 <= 0) goto L_0x005b
            float r12 = by
            int r2 = feP
            float r4 = (float) r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 > 0) goto L_0x005c
            float r12 = Tf
            float r2 = (float) r2
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 <= 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r1 = r3
        L_0x005c:
            float r12 = r13.getRawX()
            float r2 = r11.Bm
            float r12 = r12 - r2
            float r12 = java.lang.Math.abs(r12)
            int r2 = feP
            float r2 = (float) r2
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 >= 0) goto L_0x0080
            float r12 = r13.getRawY()
            float r2 = r11.sWS
            float r12 = r12 - r2
            float r12 = java.lang.Math.abs(r12)
            int r2 = feP
            float r2 = (float) r2
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 < 0) goto L_0x0082
        L_0x0080:
            r11.ySz = r0
        L_0x0082:
            r2 = r1
        L_0x0083:
            float r12 = r13.getRawX()
            r11.YWK = r12
            float r12 = r13.getRawY()
            r11.uQ = r12
            float r12 = r11.YWK
            float r1 = r11.Bm
            float r12 = r12 - r1
            float r12 = java.lang.Math.abs(r12)
            int r1 = feP
            float r1 = (float) r1
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 >= 0) goto L_0x00af
            float r12 = r11.uQ
            float r1 = r11.sWS
            float r12 = r12 - r1
            float r12 = java.lang.Math.abs(r12)
            int r1 = feP
            float r1 = (float) r1
            int r12 = (r12 > r1 ? 1 : (r12 == r1 ? 0 : -1))
            if (r12 < 0) goto L_0x00b1
        L_0x00af:
            r11.ySz = r0
        L_0x00b1:
            long r0 = java.lang.System.currentTimeMillis()
            r11.Dv = r0
            goto L_0x000e
        L_0x00b9:
            long r2 = java.lang.System.currentTimeMillis()
            r11.ID = r2
            float r12 = r13.getRawX()
            r11.Bm = r12
            float r12 = r13.getRawY()
            r11.sWS = r12
            r11.ySz = r1
            long r1 = java.lang.System.currentTimeMillis()
            zN = r1
            com.bytedance.sdk.openadsdk.core.VH.Eq.Is((android.view.MotionEvent) r13)
            r4 = r0
        L_0x00d7:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r12 = r11.Xfp
            int r0 = r13.getActionMasked()
            com.bytedance.sdk.openadsdk.core.vDE.Eq$Is r1 = new com.bytedance.sdk.openadsdk.core.vDE.Eq$Is
            float r2 = r13.getSize()
            double r5 = (double) r2
            float r13 = r13.getPressure()
            double r7 = (double) r13
            long r9 = java.lang.System.currentTimeMillis()
            r3 = r1
            r3.<init>(r4, r5, r7, r9)
            r12.put(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.rJU.Eq.Is(com.bytedance.adsdk.ugeno.vDE.Eq, android.view.MotionEvent):void");
    }

    private void Is(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.vDE.Eq<View> EM2;
        int i2;
        com.bytedance.adsdk.ugeno.vDE.Eq<View> eq = this.Eq;
        if (eq != null && (EM2 = eq.EM("countdown")) != null) {
            View PLq2 = EM2.PLq();
            if (PLq2 instanceof TextView) {
                try {
                    i2 = Integer.parseInt((String) charSequence);
                } catch (Exception unused) {
                    com.bytedance.sdk.component.utils.ySz.Eq("UGenRender", "parse duration exception", charSequence);
                    i2 = 0;
                }
                if (z2 || i2 <= 0 || this.Vf) {
                    PLq2.setVisibility(8);
                    return;
                }
                PLq2.setVisibility(0);
                if (!z && this.rJU.Is() && com.bytedance.sdk.component.adexpress.EM.rJU.vDE(this.rJU.EM())) {
                    ((TextView) PLq2).setText(String.format(iEF.Is(com.bytedance.sdk.component.adexpress.EM.Is(), "tt_reward_full_skip"), new Object[]{Integer.valueOf(i)}));
                } else if ("open_ad".equals(this.rJU.EM()) || !this.rJU.Is()) {
                    ((TextView) PLq2).setText(charSequence + "s");
                } else {
                    this.Vf = true;
                    PLq2.setVisibility(8);
                }
            }
        }
    }
}
