package com.bytedance.sdk.component.adexpress.dynamic.EM;

import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.adexpress.EM;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.ironsource.d9;
import com.ironsource.dc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class rJU {
    private int AE;
    private int Ayh;
    private String Bm;
    private boolean CM;
    private float Da;
    private boolean DaZ;
    private String Dr;
    private String Dv;
    private float EM;
    private float Eq;
    private boolean Gj;
    private String HO;
    private String HZ;
    private boolean Hnc;
    private String ID;
    private long Io = -1;
    private float Is;
    private String JB;
    private int JSb;
    private boolean Jx;
    private int Kc;
    private int Ki;
    private String LD;
    private int Lv;
    private List<Is> NGr;
    private int OD;
    private double PLq;
    private int Pal;
    private int RP;
    private boolean SFV;
    private int SSI;
    private int Sau;
    private String Tf;
    private String Tg;
    private boolean UJ;
    private boolean UYW;
    private float VH;
    private int Vf;
    private String Xfp;
    private boolean Xr;
    private JSONObject YOp;
    private String YWK;
    private String ZFE;
    private boolean Zc;
    private boolean Zgl;
    private String Zs;
    private int Zz;
    private double aW;
    private float bTR;
    private String by;
    private int cW;
    private int cXu;
    private int cq;
    private double eAq;
    private JSONObject eC;
    private boolean eV;
    private int fbV;
    private String feP;
    private int hi;
    private String iEF;
    private String iM;
    private String jT;
    private boolean ki;
    private JSONObject lc;
    private int mKm;
    private boolean mZS;
    private float nO;
    private int nr;
    private int oGK;
    private double oS;
    private boolean ob;
    private String pM;
    private double qE;
    private JSONObject qd;
    private int qeX;
    private String qw;
    private float rJU;
    private int rQ;
    private int rU;
    private int rmy;
    private int sBS;
    private boolean sIi;
    private int sJ;
    private int sO;
    private String sWS;
    private int sY;
    private int sp;
    private String tXw;
    private int tm;
    private String uQ;
    private boolean uiI;
    private float vDE;
    private int vH;
    private boolean vNj;
    private String vW;
    private String vZ;
    private int wt;
    private String ySz;
    private int yy;
    private String zA;
    private double zN;
    private int zcA;

    public static rJU Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        rJU rju = new rJU();
        rju.vDE(jSONObject.optString("adType", "embeded"));
        rju.sWS(jSONObject.optString("clickArea", "creative"));
        rju.YWK(jSONObject.optString("clickTigger", "click"));
        rju.Eq(jSONObject.optString(TtmlNode.ATTR_TTS_FONT_FAMILY, "PingFangSC"));
        rju.EM(jSONObject.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, "left"));
        rju.eV(jSONObject.optString("color", "#999999"));
        rju.rJU(jSONObject.optString("bgColor", d9.h.T));
        rju.bTR(jSONObject.optString("bgImgUrl", ""));
        rju.hi(jSONObject.optString("bgImgData", ""));
        rju.Da(jSONObject.optString("borderColor", "#000000"));
        rju.VH(jSONObject.optString("borderStyle", "solid"));
        rju.nO(jSONObject.optString("heightMode", "auto"));
        rju.PLq(jSONObject.optString("widthMode", "fixed"));
        rju.eAq(jSONObject.optString("interactText", ""));
        rju.Eq(jSONObject.optBoolean("isShowBgControl", false));
        rju.vZ(jSONObject.optString("interactBgColor", ""));
        JSONObject optJSONObject = jSONObject.optJSONObject("interactPosition");
        if (optJSONObject != null) {
            rju.bTR(optJSONObject.optInt("translateY", 0));
            rju.Da(optJSONObject.optInt("translateX", 0));
            rju.EM(optJSONObject.optDouble("scaleX", 0.0d));
            rju.eV(optJSONObject.optDouble("scaleY", 0.0d));
        }
        rju.Bm(jSONObject.optString("interactType", ""));
        rju.eV(jSONObject.optInt("interactSlideDirection", -1));
        rju.uQ(jSONObject.optString("justifyHorizontal", "space-around"));
        rju.ID(jSONObject.optString("justifyVertical", "flex-start"));
        rju.vDE(jSONObject.optDouble("timingStart"));
        rju.Eq(jSONObject.optDouble("timingEnd"));
        rju.EM((float) jSONObject.optDouble("width", 0.0d));
        rju.Eq((float) jSONObject.optDouble("height", 0.0d));
        rju.Is((float) jSONObject.optDouble("borderRadius", 0.0d));
        rju.vDE((float) jSONObject.optDouble("borderSize", 0.0d));
        rju.vDE(jSONObject.optBoolean("interactValidate", false));
        rju.VH((float) jSONObject.optDouble(TtmlNode.ATTR_TTS_FONT_SIZE, 0.0d));
        rju.eV((float) jSONObject.optDouble("paddingBottom", 0.0d));
        rju.rJU((float) jSONObject.optDouble("paddingLeft", 0.0d));
        rju.bTR((float) jSONObject.optDouble("paddingRight", 0.0d));
        rju.Da((float) jSONObject.optDouble("paddingTop", 0.0d));
        rju.EM(jSONObject.optBoolean("lineFeed", false));
        rju.VH(jSONObject.optInt("lineCount", 0));
        rju.rJU(jSONObject.optDouble("lineHeight", 1.2d));
        rju.Bm(jSONObject.optInt("letterSpacing", 0));
        rju.eV(jSONObject.optBoolean("isDataFixed", false));
        rju.sWS(jSONObject.optInt(TtmlNode.ATTR_TTS_FONT_WEIGHT));
        rju.rJU(jSONObject.optBoolean("lineLimit"));
        rju.YWK(jSONObject.optInt(d9.h.L));
        rju.Dv(jSONObject.optString("align"));
        rju.bTR(jSONObject.optBoolean("useLeft"));
        rju.Da(jSONObject.optBoolean("useRight"));
        rju.VH(jSONObject.optBoolean("useTop"));
        rju.nO(jSONObject.optBoolean("useBottom"));
        rju.ySz(jSONObject.optString("data"));
        rju.vDE(jSONObject.optJSONObject("i18n"));
        rju.eAq(jSONObject.optInt("marginLeft"));
        rju.vZ(jSONObject.optInt("marginRight"));
        rju.nO(jSONObject.optInt("marginTop"));
        rju.PLq(jSONObject.optInt("marginBottom"));
        rju.uQ(jSONObject.optInt("tagMaxCount"));
        rju.PLq(jSONObject.optBoolean("allowTextFlow"));
        rju.ID(jSONObject.optInt("textFlowType"));
        rju.Dv(jSONObject.optInt("textFlowDuration"));
        rju.ySz(jSONObject.optInt("left"));
        rju.feP(jSONObject.optInt(TtmlNode.RIGHT));
        rju.HO(jSONObject.optInt(ViewHierarchyConstants.DIMENSION_TOP_KEY));
        rju.iEF(jSONObject.optInt("bottom"));
        rju.feP(jSONObject.optString("alignItems", "flex-start"));
        rju.HO(jSONObject.optString("direction", ""));
        rju.Is(jSONObject.optBoolean("loop", false));
        rju.Xfp(jSONObject.optInt("zIndex"));
        rju.aW(jSONObject.optInt("interactVisibleTime"));
        rju.DaZ(jSONObject.optInt("interactHiddenTime"));
        rju.vZ(jSONObject.optBoolean("interactEnableMask"));
        rju.Bm(jSONObject.optBoolean("interactWontHide"));
        rju.Is(jSONObject.optString("bgGradient"));
        rju.by(jSONObject.optInt("areaType"));
        rju.Tf(jSONObject.optInt("interactSlideThreshold", 0));
        rju.Zgl(jSONObject.optInt("interactBottomDistance", EM.vDE() ? 0 : R.styleable.AppCompatTheme_windowNoTitle));
        rju.ID(jSONObject.optBoolean("openPlayableLandingPage", false));
        rju.Eq(jSONObject.optJSONObject("video"));
        rju.EM(jSONObject.optJSONObject("image"));
        rju.JB(jSONObject.optInt("borderShadowExtent"));
        rju.sWS(jSONObject.optBoolean("bgGauseBlur"));
        rju.jT(jSONObject.optInt("bgGauseBlurRadius"));
        rju.YWK(jSONObject.optBoolean("showTimeProgress", false));
        rju.uQ(jSONObject.optBoolean("showPlayButton", false));
        rju.Is(jSONObject.optDouble("bgColorCg", 0.0d));
        rju.rJU(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        rju.vDE(jSONObject.optInt("borderTopLeftRadius", 0));
        rju.Is(jSONObject.optInt("borderTopRightRadius", 0));
        rju.EM(jSONObject.optInt("borderBottomLeftRadius", 0));
        rju.Eq(jSONObject.optInt("borderBottomRightRadius", 0));
        rju.eV(jSONObject.optJSONObject("interactI18n"));
        rju.Xfp(jSONObject.optString("imageObjectFit"));
        rju.DaZ(jSONObject.optString("interactTitle"));
        rju.vW(jSONObject.optInt("interactTextPositionTop"));
        rju.iEF(jSONObject.optString("imageLottieTosPath"));
        rju.eAq(jSONObject.optBoolean("animationsLoop"));
        rju.SSI(jSONObject.optInt("lottieAppNameMaxLength"));
        rju.zN(jSONObject.optInt("lottieAdDescMaxLength"));
        rju.hi(jSONObject.optInt("lottieAdTitleMaxLength"));
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("animations");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                    Is is = new Is();
                    is.Eq(jSONObject2.optString("animationType"));
                    is.Is(jSONObject2.optDouble("animationDuration"));
                    is.vDE(jSONObject2.optDouble("animationScaleX"));
                    is.Eq(jSONObject2.optDouble("animationScaleY"));
                    is.EM(jSONObject2.optString("animationTimeFunction"));
                    is.EM(jSONObject2.optDouble("animationDelay"));
                    is.rJU(jSONObject2.optInt("animationIterationCount"));
                    is.eV(jSONObject2.optString("animationDirection"));
                    is.eV(jSONObject2.optDouble("animationInterval"));
                    is.Is(jSONObject2.optInt("animationBorderWidth"));
                    is.Is(jSONObject2.optLong("key"));
                    is.vDE(jSONObject2.optInt("animationEffectWidth"));
                    is.Eq(jSONObject2.optInt("animationSwing", 1));
                    is.EM(jSONObject2.optInt("animationTranslateX"));
                    is.eV(jSONObject2.optInt("animationTranslateY"));
                    is.vDE(jSONObject2.optString("animationRippleBackgroundColor"));
                    is.Is(jSONObject2.optString("animationScaleDirection"));
                    is.bTR(jSONObject2.optInt("animationFadeStart"));
                    is.Da(jSONObject2.optInt("animationFadeEnd"));
                    is.rJU(jSONObject2.optString("animationFillMode"));
                    is.VH(jSONObject2.optInt("animationBounceHeight"));
                    if (rju.Dv() > 0.0d) {
                        is.EM(is.Bm() + rju.Dv());
                    }
                    arrayList.add(is);
                }
                rju.Is((List<Is>) arrayList);
            }
            if (jSONObject.has("triggerSlideMinDistance")) {
                rju.SSI(jSONObject.optString("triggerSlideDirection", "0"));
                rju.Is(jSONObject.optLong("triggerSlideMinDistance", 0));
            }
        } catch (Exception unused) {
        }
        return rju;
    }

    private void hi(String str) {
        this.tXw = str;
    }

    public boolean AE() {
        return this.Hnc;
    }

    public String Ayh() {
        return this.by;
    }

    public float Bm() {
        return this.rJU;
    }

    public int CM() {
        return this.rU;
    }

    public double Da() {
        return this.oS;
    }

    public String DaZ() {
        return this.tXw;
    }

    public double Dr() {
        return this.qE;
    }

    public double Dv() {
        return this.PLq;
    }

    public int EM() {
        return this.rmy;
    }

    public int Eq() {
        return this.wt;
    }

    public boolean Gj() {
        return this.mZS;
    }

    public String HO() {
        return this.YWK;
    }

    public String HZ() {
        return this.qw;
    }

    public boolean Hnc() {
        return this.Zc;
    }

    public float ID() {
        return this.nO;
    }

    public int JB() {
        return this.hi;
    }

    public void JSb() {
        Is(this, this.qd);
    }

    public int Jx() {
        return this.fbV;
    }

    public int Kc() {
        return this.RP;
    }

    public String Ki() {
        return this.JB;
    }

    public int LD() {
        return this.vH;
    }

    public boolean Lv() {
        return this.SFV;
    }

    public String NGr() {
        return this.LD;
    }

    public int OD() {
        return this.sp;
    }

    public float PLq() {
        return this.Is;
    }

    public int Pal() {
        return this.zcA;
    }

    public int RP() {
        return this.JSb;
    }

    public int SFV() {
        return this.OD;
    }

    public String SSI() {
        return this.Dv;
    }

    public String Sau() {
        return this.HZ;
    }

    public int Tf() {
        return this.SSI;
    }

    public boolean UJ() {
        return this.vNj;
    }

    public int UYW() {
        return this.Ayh;
    }

    public int VH() {
        return this.tm;
    }

    public String Vf() {
        return this.Tf;
    }

    public String Xfp() {
        return this.ID;
    }

    public boolean Xr() {
        return this.ki;
    }

    public boolean YOp() {
        return this.ob;
    }

    public float YWK() {
        return this.Da;
    }

    public int ZFE() {
        return this.cW;
    }

    public boolean Zc() {
        return this.UYW;
    }

    public double Zgl() {
        return this.aW;
    }

    public List<Is> Zs() {
        return this.NGr;
    }

    public String Zz() {
        return this.iM;
    }

    public String aW() {
        return this.iEF;
    }

    public int bTR() {
        return this.rQ;
    }

    public boolean by() {
        return this.DaZ;
    }

    public boolean cW() {
        return this.UJ;
    }

    public int cXu() {
        return this.sY;
    }

    public int cq() {
        return this.Pal;
    }

    public float eAq() {
        return this.vDE;
    }

    public int eC() {
        return this.sJ;
    }

    public int eV() {
        return this.sBS;
    }

    public String fbV() {
        return this.pM;
    }

    public String feP() {
        return this.sWS;
    }

    public String iEF() {
        return this.uQ;
    }

    public boolean iM() {
        return this.Gj;
    }

    public double jT() {
        return this.zN;
    }

    public JSONObject ki() {
        return this.qd;
    }

    public String lc() {
        return this.Dr;
    }

    public int mKm() {
        return this.Lv;
    }

    public String mZS() {
        return this.Zs;
    }

    public String nO() {
        return this.Tg;
    }

    public int nr() {
        return this.cXu;
    }

    public String oGK() {
        return this.jT;
    }

    public int oS() {
        return this.yy;
    }

    public int ob() {
        List<Is> list = this.NGr;
        if (list == null) {
            return 0;
        }
        for (Is next : list) {
            if ("translate".equals(next.VH()) && next.bTR() < 0) {
                return -next.bTR();
            }
        }
        return 0;
    }

    public int pM() {
        return this.qeX;
    }

    public boolean qE() {
        return this.Zgl;
    }

    public String qd() {
        return this.zA;
    }

    public int qeX() {
        return this.oGK;
    }

    public long qw() {
        return this.Io;
    }

    public JSONObject rJU() {
        return this.eC;
    }

    public int rQ() {
        return this.Kc;
    }

    public void rU() {
        Is(this, this.YOp);
    }

    public int rmy() {
        return this.Zz;
    }

    public boolean sBS() {
        return this.uiI;
    }

    public int sIi() {
        return this.sO;
    }

    public String sJ() {
        return this.ZFE;
    }

    public int sO() {
        return this.Vf;
    }

    public float sWS() {
        return this.bTR;
    }

    public int sY() {
        return this.mKm;
    }

    public String sp() {
        return this.vW;
    }

    public int tm() {
        return this.cq;
    }

    public float uQ() {
        return this.VH;
    }

    public int uiI() {
        return this.Sau;
    }

    public int vDE() {
        return this.nr;
    }

    public boolean vH() {
        return this.sIi;
    }

    public int vNj() {
        return this.Ki;
    }

    public String vW() {
        return this.Xfp;
    }

    public boolean vZ() {
        return this.eV;
    }

    public boolean wt() {
        return this.Xr;
    }

    public double ySz() {
        return this.eAq;
    }

    public int yy() {
        return this.AE;
    }

    public boolean zA() {
        return this.CM;
    }

    public String zN() {
        return this.HO;
    }

    public JSONObject zcA() {
        return this.lc;
    }

    public void Bm(String str) {
        this.vW = str;
    }

    public void Da(float f) {
        this.VH = f;
    }

    public void DaZ(int i) {
        this.sY = i;
    }

    public void Dv(String str) {
        this.Dr = str;
    }

    public void EM(int i) {
        this.sBS = i;
    }

    public void Eq(int i) {
        this.rmy = i;
    }

    public void HO(int i) {
        this.mKm = i;
    }

    public void ID(String str) {
        this.jT = str;
    }

    public void JB(int i) {
        this.cXu = i;
    }

    public void PLq(String str) {
        this.HO = str;
    }

    public void SSI(int i) {
        this.Sau = i;
    }

    public void Tf(int i) {
        this.cq = i;
    }

    public void VH(float f) {
        this.nO = f;
    }

    public void Xfp(int i) {
        this.Pal = i;
    }

    public void YWK(String str) {
        this.Tf = str;
    }

    public void Zgl(int i) {
        this.RP = i;
    }

    public void aW(int i) {
        this.yy = i;
    }

    public void bTR(float f) {
        this.Da = f;
    }

    public void by(int i) {
        this.sJ = i;
    }

    public void eAq(String str) {
        this.iEF = str;
    }

    public void eV(int i) {
        this.rQ = i;
    }

    public void feP(int i) {
        this.zcA = i;
    }

    public String hi() {
        return this.feP;
    }

    public void iEF(int i) {
        this.AE = i;
    }

    public void jT(int i) {
        this.Zz = i;
    }

    public void nO(String str) {
        this.feP = str;
    }

    public void rJU(int i) {
        this.tm = i;
    }

    public void sWS(String str) {
        this.by = str;
    }

    public void uQ(String str) {
        this.JB = str;
    }

    public void vDE(int i) {
        this.wt = i;
    }

    public void vW(int i) {
        this.Kc = i;
    }

    public void vZ(String str) {
        this.Xfp = str;
    }

    public void ySz(String str) {
        this.pM = str;
    }

    public void zN(int i) {
        this.JSb = i;
    }

    public void Bm(int i) {
        this.OD = i;
    }

    public void Da(String str) {
        this.Dv = str;
    }

    public void DaZ(String str) {
        this.HZ = str;
    }

    public void Dv(int i) {
        this.cW = i;
    }

    public void EM(float f) {
        this.EM = f;
    }

    public void Eq(float f) {
        this.Eq = f;
    }

    public void HO(String str) {
        this.ZFE = str;
    }

    public void ID(int i) {
        this.vH = i;
    }

    public void PLq(int i) {
        this.Vf = i;
    }

    public void SSI(String str) {
        this.qw = str;
    }

    public void VH(String str) {
        this.ySz = str;
    }

    public void Xfp(String str) {
        this.zA = str;
    }

    public void YWK(int i) {
        this.qeX = i;
    }

    public void bTR(String str) {
        this.ID = str;
    }

    public void eAq(int i) {
        this.Ki = i;
    }

    public void eV(float f) {
        this.rJU = f;
    }

    public void feP(String str) {
        this.LD = str;
    }

    public void hi(int i) {
        this.rU = i;
    }

    public void iEF(String str) {
        this.iM = str;
    }

    public void nO(int i) {
        this.Ayh = i;
    }

    public void rJU(float f) {
        this.bTR = f;
    }

    public void sWS(int i) {
        this.sO = i;
    }

    public void uQ(int i) {
        this.Lv = i;
    }

    public void vDE(float f) {
        this.vDE = f;
    }

    public void vZ(int i) {
        this.oGK = i;
    }

    public void ySz(int i) {
        this.fbV = i;
    }

    public void Bm(boolean z) {
        this.ob = z;
    }

    public void Da(int i) {
        this.hi = i;
    }

    public void EM(String str) {
        this.sWS = str;
    }

    public void Eq(double d) {
        this.eAq = d;
    }

    public void ID(boolean z) {
        this.Gj = z;
    }

    public void PLq(boolean z) {
        this.Hnc = z;
    }

    public void VH(int i) {
        this.sp = i;
    }

    public void YWK(boolean z) {
        this.uiI = z;
    }

    public void bTR(int i) {
        this.SSI = i;
    }

    public void eAq(boolean z) {
        this.ki = z;
    }

    public void eV(String str) {
        this.YWK = str;
    }

    public void nO(boolean z) {
        this.UJ = z;
    }

    public void rJU(String str) {
        this.uQ = str;
    }

    public void sWS(boolean z) {
        this.Xr = z;
    }

    public void uQ(boolean z) {
        this.CM = z;
    }

    public void vDE(boolean z) {
        this.eV = z;
    }

    public void vZ(boolean z) {
        this.mZS = z;
    }

    public void Da(boolean z) {
        this.Zc = z;
    }

    public void EM(double d) {
        this.zN = d;
    }

    public void Eq(String str) {
        this.Bm = str;
    }

    public void VH(boolean z) {
        this.sIi = z;
    }

    public void bTR(boolean z) {
        this.SFV = z;
    }

    public void eV(double d) {
        this.aW = d;
    }

    public void rJU(double d) {
        this.qE = d;
    }

    public void vDE(double d) {
        this.PLq = d;
    }

    public void EM(boolean z) {
        this.Zgl = z;
    }

    public void Eq(boolean z) {
        this.DaZ = z;
    }

    public void eV(boolean z) {
        this.UYW = z;
    }

    public void rJU(boolean z) {
        this.vNj = z;
    }

    public void vDE(String str) {
        this.vZ = str;
    }

    public void EM(JSONObject jSONObject) {
        this.qd = jSONObject;
    }

    public void Eq(JSONObject jSONObject) {
        this.YOp = jSONObject;
    }

    public void eV(JSONObject jSONObject) {
        this.eC = jSONObject;
    }

    public void vDE(JSONObject jSONObject) {
        this.lc = jSONObject;
    }

    public boolean Is() {
        return this.Jx;
    }

    public void Is(boolean z) {
        this.Jx = z;
    }

    public void Is(int i) {
        this.nr = i;
    }

    public void Is(double d) {
        this.oS = d;
    }

    public void Is(String str) {
        this.Tg = str;
    }

    public void Is(float f) {
        this.Is = f;
    }

    public void Is(List<Is> list) {
        this.NGr = list;
    }

    public void Is(long j) {
        this.Io = j;
    }

    private void Is(rJU rju, JSONObject jSONObject) {
        if (rju != null && jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                next.getClass();
                char c = 65535;
                switch (next.hashCode()) {
                    case -2067713583:
                        if (next.equals("isShowBgControl")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1965619659:
                        if (next.equals("clickArea")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1912831834:
                        if (next.equals("triggerSlideDirection")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1885934767:
                        if (next.equals("bgImgUrl")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -1822062213:
                        if (next.equals("lineCount")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1821293778:
                        if (next.equals("openPlayableLandingPage")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -1813937113:
                        if (next.equals("lineLimit")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1578250488:
                        if (next.equals("interactBgColor")) {
                            c = 7;
                            break;
                        }
                        break;
                    case -1501175880:
                        if (next.equals("paddingLeft")) {
                            c = 8;
                            break;
                        }
                        break;
                    case -1422965251:
                        if (next.equals("adType")) {
                            c = 9;
                            break;
                        }
                        break;
                    case -1383228885:
                        if (next.equals("bottom")) {
                            c = 10;
                            break;
                        }
                        break;
                    case -1224696685:
                        if (next.equals(TtmlNode.ATTR_TTS_FONT_FAMILY)) {
                            c = 11;
                            break;
                        }
                        break;
                    case -1221029593:
                        if (next.equals("height")) {
                            c = 12;
                            break;
                        }
                        break;
                    case -1065511464:
                        if (next.equals(TtmlNode.ATTR_TTS_TEXT_ALIGN)) {
                            c = 13;
                            break;
                        }
                        break;
                    case -1063257157:
                        if (next.equals("alignItems")) {
                            c = 14;
                            break;
                        }
                        break;
                    case -1046708884:
                        if (next.equals("interactValidate")) {
                            c = 15;
                            break;
                        }
                        break;
                    case -1044792121:
                        if (next.equals("marginTop")) {
                            c = 16;
                            break;
                        }
                        break;
                    case -1019884910:
                        if (next.equals("useBottom")) {
                            c = 17;
                            break;
                        }
                        break;
                    case -1005195314:
                        if (next.equals("triggerSlideMinDistance")) {
                            c = 18;
                            break;
                        }
                        break;
                    case -962590849:
                        if (next.equals("direction")) {
                            c = 19;
                            break;
                        }
                        break;
                    case -912366651:
                        if (next.equals("tagMaxCount")) {
                            c = 20;
                            break;
                        }
                        break;
                    case -848877971:
                        if (next.equals("interactHiddenTime")) {
                            c = 21;
                            break;
                        }
                        break;
                    case -836058546:
                        if (next.equals("useTop")) {
                            c = 22;
                            break;
                        }
                        break;
                    case -734428249:
                        if (next.equals(TtmlNode.ATTR_TTS_FONT_WEIGHT)) {
                            c = 23;
                            break;
                        }
                        break;
                    case -731417480:
                        if (next.equals("zIndex")) {
                            c = 24;
                            break;
                        }
                        break;
                    case -709393864:
                        if (next.equals("timingStart")) {
                            c = 25;
                            break;
                        }
                        break;
                    case -515807685:
                        if (next.equals("lineHeight")) {
                            c = 26;
                            break;
                        }
                        break;
                    case -321658193:
                        if (next.equals("textFlowDuration")) {
                            c = 27;
                            break;
                        }
                        break;
                    case -295409451:
                        if (next.equals("useRight")) {
                            c = 28;
                            break;
                        }
                        break;
                    case -289173127:
                        if (next.equals("marginBottom")) {
                            c = 29;
                            break;
                        }
                        break;
                    case -204859874:
                        if (next.equals("bgColor")) {
                            c = 30;
                            break;
                        }
                        break;
                    case -148259282:
                        if (next.equals("useLeft")) {
                            c = 31;
                            break;
                        }
                        break;
                    case -51738487:
                        if (next.equals("widthMode")) {
                            c = ' ';
                            break;
                        }
                        break;
                    case 115029:
                        if (next.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                            c = '!';
                            break;
                        }
                        break;
                    case 3076010:
                        if (next.equals("data")) {
                            c = '\"';
                            break;
                        }
                        break;
                    case 3317767:
                        if (next.equals("left")) {
                            c = '#';
                            break;
                        }
                        break;
                    case 3327652:
                        if (next.equals("loop")) {
                            c = '$';
                            break;
                        }
                        break;
                    case 90130308:
                        if (next.equals("paddingTop")) {
                            c = '%';
                            break;
                        }
                        break;
                    case 92903173:
                        if (next.equals("align")) {
                            c = '&';
                            break;
                        }
                        break;
                    case 94842723:
                        if (next.equals("color")) {
                            c = '\'';
                            break;
                        }
                        break;
                    case 108511772:
                        if (next.equals(TtmlNode.RIGHT)) {
                            c = '(';
                            break;
                        }
                        break;
                    case 113126854:
                        if (next.equals("width")) {
                            c = ')';
                            break;
                        }
                        break;
                    case 164611121:
                        if (next.equals("timingEnd")) {
                            c = '*';
                            break;
                        }
                        break;
                    case 202355100:
                        if (next.equals("paddingBottom")) {
                            c = '+';
                            break;
                        }
                        break;
                    case 247204452:
                        if (next.equals("allowTextFlow")) {
                            c = ',';
                            break;
                        }
                        break;
                    case 302841174:
                        if (next.equals("interactWontHide")) {
                            c = '-';
                            break;
                        }
                        break;
                    case 365601008:
                        if (next.equals(TtmlNode.ATTR_TTS_FONT_SIZE)) {
                            c = '.';
                            break;
                        }
                        break;
                    case 428975654:
                        if (next.equals("justifyVertical")) {
                            c = '/';
                            break;
                        }
                        break;
                    case 439444041:
                        if (next.equals("interactVisibleTime")) {
                            c = '0';
                            break;
                        }
                        break;
                    case 713848971:
                        if (next.equals("paddingRight")) {
                            c = '1';
                            break;
                        }
                        break;
                    case 722830999:
                        if (next.equals("borderColor")) {
                            c = '2';
                            break;
                        }
                        break;
                    case 737768677:
                        if (next.equals("borderStyle")) {
                            c = '3';
                            break;
                        }
                        break;
                    case 747804969:
                        if (next.equals(d9.h.L)) {
                            c = '4';
                            break;
                        }
                        break;
                    case 791643104:
                        if (next.equals("isDataFixed")) {
                            c = '5';
                            break;
                        }
                        break;
                    case 975087886:
                        if (next.equals("marginRight")) {
                            c = '6';
                            break;
                        }
                        break;
                    case 1110826708:
                        if (next.equals("justifyHorizontal")) {
                            c = '7';
                            break;
                        }
                        break;
                    case 1122368895:
                        if (next.equals("interactPosition")) {
                            c = '8';
                            break;
                        }
                        break;
                    case 1188229042:
                        if (next.equals("lineFeed")) {
                            c = '9';
                            break;
                        }
                        break;
                    case 1332036739:
                        if (next.equals("interactText")) {
                            c = ':';
                            break;
                        }
                        break;
                    case 1332055696:
                        if (next.equals("interactType")) {
                            c = ';';
                            break;
                        }
                        break;
                    case 1349188574:
                        if (next.equals("borderRadius")) {
                            c = '<';
                            break;
                        }
                        break;
                    case 1360828714:
                        if (next.equals("clickTigger")) {
                            c = dc.T;
                            break;
                        }
                        break;
                    case 1490178922:
                        if (next.equals("heightMode")) {
                            c = '>';
                            break;
                        }
                        break;
                    case 1761274325:
                        if (next.equals("textFlowType")) {
                            c = '?';
                            break;
                        }
                        break;
                    case 1824903757:
                        if (next.equals("borderSize")) {
                            c = '@';
                            break;
                        }
                        break;
                    case 1970934485:
                        if (next.equals("marginLeft")) {
                            c = 'A';
                            break;
                        }
                        break;
                    case 2111078717:
                        if (next.equals("letterSpacing")) {
                            c = 'B';
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        rju.Eq(jSONObject.optBoolean(next, false));
                        break;
                    case 1:
                        rju.sWS(jSONObject.optString(next));
                        break;
                    case 2:
                        rju.SSI(jSONObject.optString(next));
                        break;
                    case 3:
                        rju.bTR(jSONObject.optString(next));
                        break;
                    case 4:
                        rju.VH(jSONObject.optInt(next));
                        break;
                    case 5:
                        rju.ID(jSONObject.optBoolean(next));
                        break;
                    case 6:
                        rju.rJU(jSONObject.optBoolean(next));
                        break;
                    case 7:
                        rju.vZ(jSONObject.optString(next));
                        break;
                    case 8:
                        rju.rJU((float) jSONObject.optDouble(next));
                        break;
                    case 9:
                        rju.vDE(jSONObject.optString(next));
                        break;
                    case 10:
                        rju.iEF(jSONObject.optInt(next));
                        break;
                    case 11:
                        rju.Eq(jSONObject.optString(next));
                        break;
                    case 12:
                        rju.Eq((float) jSONObject.optDouble(next));
                        break;
                    case 13:
                        rju.EM(jSONObject.optString(next));
                        break;
                    case 14:
                        rju.feP(jSONObject.optString(next));
                        break;
                    case 15:
                        rju.vDE(jSONObject.optBoolean(next));
                        break;
                    case 16:
                        rju.nO(jSONObject.optInt(next));
                        break;
                    case 17:
                        rju.nO(jSONObject.optBoolean(next));
                        break;
                    case 18:
                        rju.Is(jSONObject.optLong(next));
                        break;
                    case 19:
                        rju.HO(jSONObject.optString(next));
                        break;
                    case 20:
                        rju.uQ(jSONObject.optInt(next));
                        break;
                    case 21:
                        rju.DaZ(jSONObject.optInt(next));
                        break;
                    case 22:
                        rju.VH(jSONObject.optBoolean(next));
                        break;
                    case 23:
                        rju.sWS(jSONObject.optInt(next));
                        break;
                    case 24:
                        rju.Xfp(jSONObject.optInt(next));
                        break;
                    case 25:
                        rju.vDE(jSONObject.optDouble(next));
                        break;
                    case 26:
                        rju.rJU(jSONObject.optDouble(next));
                        break;
                    case 27:
                        rju.Dv(jSONObject.optInt(next));
                        break;
                    case 28:
                        rju.Da(jSONObject.optBoolean(next));
                        break;
                    case 29:
                        rju.PLq(jSONObject.optInt(next));
                        break;
                    case 30:
                        rju.rJU(jSONObject.optString(next));
                        break;
                    case 31:
                        rju.bTR(jSONObject.optBoolean(next));
                        break;
                    case ' ':
                        rju.PLq(jSONObject.optString(next));
                        break;
                    case '!':
                        rju.HO(jSONObject.optInt(next));
                        break;
                    case '\"':
                        rju.ySz(jSONObject.optString(next));
                        break;
                    case '#':
                        rju.ySz(jSONObject.optInt(next));
                        break;
                    case '$':
                        rju.Is(jSONObject.optBoolean(next));
                        break;
                    case '%':
                        rju.Da((float) jSONObject.optDouble(next));
                        break;
                    case '&':
                        rju.Dv(jSONObject.optString(next));
                        break;
                    case '\'':
                        rju.eV(jSONObject.optString(next));
                        break;
                    case '(':
                        rju.feP(jSONObject.optInt(next));
                        break;
                    case ')':
                        rju.EM((float) jSONObject.optDouble(next));
                        break;
                    case '*':
                        rju.Eq(jSONObject.optDouble(next));
                        break;
                    case '+':
                        rju.eV((float) jSONObject.optDouble(next));
                        break;
                    case ',':
                        rju.PLq(jSONObject.optBoolean(next));
                        break;
                    case '-':
                        rju.Bm(jSONObject.optBoolean(next));
                        break;
                    case '.':
                        rju.VH((float) jSONObject.optDouble(next));
                        break;
                    case '/':
                        rju.ID(jSONObject.optString(next));
                        break;
                    case '0':
                        rju.aW(jSONObject.optInt(next));
                        break;
                    case '1':
                        rju.bTR((float) jSONObject.optDouble(next));
                        break;
                    case '2':
                        rju.Da(jSONObject.optString(next));
                        break;
                    case '3':
                        rju.VH(jSONObject.optString(next));
                        break;
                    case '4':
                        rju.YWK(jSONObject.optInt(next));
                        break;
                    case '5':
                        rju.eV(jSONObject.optBoolean(next));
                        break;
                    case '6':
                        rju.vZ(jSONObject.optInt(next));
                        break;
                    case '7':
                        rju.uQ(jSONObject.optString(next));
                        break;
                    case '8':
                        JSONObject optJSONObject = jSONObject.optJSONObject(next);
                        if (optJSONObject == null) {
                            break;
                        } else {
                            rju.bTR(optJSONObject.optInt("translateY", 0));
                            rju.Da(optJSONObject.optInt("translateX", 0));
                            rju.EM(optJSONObject.optDouble("scaleX", 0.0d));
                            rju.eV(optJSONObject.optDouble("scaleY", 0.0d));
                            break;
                        }
                    case '9':
                        rju.EM(jSONObject.optBoolean(next));
                        break;
                    case ':':
                        rju.eAq(jSONObject.optString(next));
                        break;
                    case R.styleable.AppCompatTheme_dialogCornerRadius:
                        rju.Bm(jSONObject.optString(next));
                        break;
                    case '<':
                        rju.Is((float) jSONObject.optDouble(next));
                        break;
                    case R.styleable.AppCompatTheme_dialogTheme:
                        rju.YWK(jSONObject.optString(next));
                        break;
                    case '>':
                        rju.nO(jSONObject.optString(next));
                        break;
                    case R.styleable.AppCompatTheme_dividerVertical:
                        rju.ID(jSONObject.optInt(next));
                        break;
                    case '@':
                        rju.vDE((float) jSONObject.optDouble(next));
                        break;
                    case R.styleable.AppCompatTheme_dropdownListPreferredItemHeight:
                        rju.eAq(jSONObject.optInt(next));
                        break;
                    case R.styleable.AppCompatTheme_editTextBackground:
                        rju.Bm(jSONObject.optInt(next));
                        break;
                }
            }
        }
    }
}
