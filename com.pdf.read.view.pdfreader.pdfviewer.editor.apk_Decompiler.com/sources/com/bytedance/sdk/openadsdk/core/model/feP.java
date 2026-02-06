package com.bytedance.sdk.openadsdk.core.model;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.component.adexpress.Is.Eq.EM;
import com.bytedance.sdk.component.utils.YWK;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Xfp.Is.Eq;
import com.bytedance.sdk.openadsdk.Xfp.Is.vDE;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.core.model.Is;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.d9;
import com.ironsource.mediationsdk.metadata.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class feP {
    public static final String EM = String.join("_", new CharSequence[]{sp.DaZ(), "strategy"});
    public static final String Eq = String.join("_", new CharSequence[]{"is", sp.DaZ(), "sample"});
    protected static int PLq = 330;
    public static final String vDE = String.join("_", new CharSequence[]{"is", sp.DaZ()});
    private boolean AE;
    private String Ayh;
    private String BI;
    protected int Bm = -1;
    private AdSlot CM;
    private boolean Cu;
    private int DDX = 0;
    protected int Da;
    private final List<FilterWord> DaZ = new ArrayList();
    private String Dr;
    private String Dv;
    private vDE EHB = null;
    private com.bytedance.sdk.openadsdk.core.nO.Da.Is FWH;
    private int FfN;
    private String GV;
    private String GVh;
    private int Gj = 1;
    private int HDQ = -1;
    private boolean HO;
    private int HZ = 0;
    private int Hnc;
    private int HvB;
    private Is ID;
    private String IKr;
    private Dv Io;
    protected boolean Is = false;
    private String JB;
    private int JSb = 1;
    private rJU JgR;
    private hi JrS;
    private boolean Jx;
    private String Kc;
    private String Ki;
    private boolean LCB;
    private boolean LD;
    private uQ Ls;
    private long Lv;
    private String NGr;
    private String OD = "0";
    private int Pal;
    private int QOR = 0;
    private int RP;
    private PAGBannerSize Rb;
    private String Rr;
    private String SFV;
    private final Zgl SSI = Zgl.Eq();
    private int Sau;
    private volatile boolean TO;
    private String Tf;
    private com.bytedance.sdk.openadsdk.core.PLq.Is Tg;
    private boolean UIW = false;
    private int UJ = 2;
    private EM UYW;
    private sWS Ucx;
    private String Uy;
    protected long VH;
    private int VN;
    private boolean Vdi;
    private String Vf;
    private String XLR;
    private final List<String> Xfp = new ArrayList();
    private int Xr = AppLovinErrorCodes.UNABLE_TO_PRECACHE_RESOURCES;
    private JSONObject YC;
    private int YMk;
    private int YOp = 0;
    private long YWK = 0;
    private int ZFE;
    private String Zc = "";
    private List<String> Zgl = new ArrayList();
    private JSONObject Zs;
    private VH Zz = new VH();
    private int aW;
    protected String bTR = Eq.Eq;
    private long bx = -1;
    private YWK by;
    private Wja3o2vx62 cW;
    private int cXu = 1;
    private int cq = 0;
    private com.bytedance.sdk.openadsdk.core.nO.Da.Is dP;
    private boolean dp = false;
    public boolean eAq = false;
    private int eC = 1;
    protected boolean eV = Eq.Is;
    private Wja3o2vx62 fbV;
    private int feP;
    private int hi;
    private final List<YWK> iEF = new ArrayList();
    private int iM;
    private int iek;
    private int ioX = 50;
    private final vDE iu = new vDE();
    private boolean jEv;
    private List<String> jT = new ArrayList();
    private String kGI;
    private int ki;
    private int lc = 0;
    private JSONObject mE;
    private boolean mKm;
    private int mZS;
    protected int nO = 0;
    private String nr;
    private String oGK;
    private String oS;
    private JSONObject ob;
    private int oz;
    private int pM = -1;
    private aW pVA;
    private int qE;
    private int qd = 0;
    private String qeX;
    private int qw;
    private DaZ rIP;
    protected int rJU = Eq.vDE;
    private int rQ = 0;
    private int rU = 2;
    private String rXH;
    private eAq rmy;
    private int sBS = 1;
    private iEF sEn;
    private int sIi = 0;
    private JSONObject sJ;
    private int sLi = -1;
    private PLq sO;
    protected int sWS = -1;
    private Map<String, Object> sY;
    private boolean sZy;
    private float sgz = -1.0f;
    private vZ slp;
    private String sp;
    private SSI tXw;
    private int tm;
    private boolean uQ;
    private int uiI = 0;
    private eV vAr;
    private int vB;
    private int vH;
    private int vNj;
    private YWK vW;
    public long vZ;
    private boolean wY;
    private String wt;
    private String ww;
    private String ySz;
    private Is yy;
    private float zA = 100.0f;
    private int zN;
    private Wja3o2vx62 zcA;

    public static class Is {
        private String Bm;
        private List<Integer> Da;
        private String EM;
        private String Eq;
        private String Is;
        private String PLq;
        private String VH;
        private String bTR;
        private String eAq;
        private String eV;
        private String nO;
        private String rJU;
        private String vDE;
        private String vZ;

        @NonNull
        public static EM Is(Is is, String str) {
            return EM.Is().Is(is.rJU()).vDE(is.bTR()).Eq(is.Da()).EM(is.VH()).eV(is.eV()).rJU(str);
        }

        @NonNull
        public static com.bytedance.sdk.openadsdk.core.nO.Da.Is vDE(Is is, String str) {
            return new com.bytedance.sdk.openadsdk.core.nO.Da.Is().Is(is.rJU()).vDE(is.YWK()).Eq(is.sWS()).EM(is.uQ()).eV(str);
        }

        public boolean Bm() {
            return !TextUtils.isEmpty(this.nO) && this.nO.equals("v3");
        }

        public String Da() {
            return this.Eq;
        }

        public String EM() {
            return this.VH;
        }

        public List<Integer> Eq() {
            return this.Da;
        }

        public String PLq() {
            return this.bTR;
        }

        public String VH() {
            return this.EM;
        }

        public String YWK() {
            return this.vZ;
        }

        public String bTR() {
            return this.vDE;
        }

        public String eAq() {
            return this.PLq;
        }

        public String eV() {
            return this.rJU;
        }

        public String nO() {
            return this.eV;
        }

        public String rJU() {
            return this.Is;
        }

        public String sWS() {
            return this.eAq;
        }

        public String uQ() {
            return this.Bm;
        }

        public String vZ() {
            return this.nO;
        }

        public void Da(String str) {
            this.bTR = str;
        }

        public void EM(String str) {
            this.vDE = str;
        }

        public void Eq(String str) {
            this.Is = str;
        }

        public void PLq(String str) {
            this.eAq = str;
        }

        public void VH(String str) {
            this.PLq = str;
        }

        public void bTR(String str) {
            this.eV = str;
        }

        public void eAq(String str) {
            this.vZ = str;
        }

        public void eV(String str) {
            this.Eq = str;
        }

        public void nO(String str) {
            this.nO = str;
        }

        public void rJU(String str) {
            this.EM = str;
        }

        public void vZ(String str) {
            this.Bm = str;
        }

        public void vDE(String str) {
            this.rJU = str;
        }

        public void Is(List<Integer> list) {
            this.Da = list;
        }

        public void Is(String str) {
            this.VH = str;
        }
    }

    public feP() {
        Is is = new Is();
        this.ID = is;
        is.Is(this);
    }

    private static long Da(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optLong("uid", 0);
        }
        return 0;
    }

    private static double VH(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optDouble("pack_time", 0.0d);
        }
        return 0.0d;
    }

    public static boolean Zc(int i) {
        return i == 44 || i == 43 || i == 30 || i == 40 || i == 41 || i == 39;
    }

    public static boolean bTR(feP fep) {
        Object obj;
        if (fep == null) {
            return false;
        }
        try {
            Map<String, Object> XLR2 = fep.XLR();
            if (XLR2 == null || (obj = XLR2.get(TTAdConstant.SDK_BIDDING_TYPE)) == null || 2 != Integer.parseInt(obj.toString())) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    private com.bytedance.sdk.openadsdk.core.nO.Da.Is ho() {
        Is RP2 = RP();
        if (RP2 == null) {
            return null;
        }
        return Is.vDE(RP2, String.valueOf(aqf()));
    }

    public static String vDE(Context context, feP fep) {
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.nO.Da.Is wZp() {
        aW YOp2 = YOp();
        if (YOp2 == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.nO.Da.Is EM2 = new com.bytedance.sdk.openadsdk.core.nO.Da.Is().Is(YOp2.Is()).vDE(YOp2.vDE()).Eq(YOp2.Eq()).EM(YOp2.EM());
        return EM2.eV(aqf() + "_v3");
    }

    public int AE() {
        return this.cXu;
    }

    public boolean AXT() {
        int i = this.aW;
        return i == 44 || i == 43;
    }

    public int Ayh() {
        return this.ioX;
    }

    public boolean BI() {
        return !sZy() && Cu() == 1;
    }

    public boolean BRw() {
        return this.Is;
    }

    public boolean Bm() {
        return this.AE;
    }

    public String Bv() {
        return this.bTR;
    }

    public hi CJq() {
        return this.JrS;
    }

    public int CM() {
        return this.Pal;
    }

    public int Cu() {
        return this.lc;
    }

    public float DDX() {
        if (this.zA <= 0.0f) {
            this.zA = 100.0f;
        }
        return (this.zA * 1000.0f) / 1000.0f;
    }

    public String DaZ() {
        return this.BI;
    }

    public SSI Dr() {
        return this.tXw;
    }

    public rJU Dv() {
        return this.JgR;
    }

    public boolean EHB() {
        Wja3o2vx62 wja3o2vx62 = this.cW;
        return wja3o2vx62 == null || wja3o2vx62.DxDJysLV5r() != 1;
    }

    public boolean EM() {
        int SFV2 = SFV();
        if ((sp() && SSI.Eq(this) && SFV2 != 43 && SFV2 != 44) || Lv() != 2 || SFV2 == 5 || SFV2 == 6 || SFV2 == 19 || SFV2 == 12) {
            return false;
        }
        return true;
    }

    public String EX() {
        JSONObject sgz2;
        String str = this.kGI;
        if (TextUtils.isEmpty(str) && (sgz2 = sgz()) != null) {
            str = sgz2.optString("req_id", "");
            by(str);
        }
        return str == null ? "" : str;
    }

    public String Eq() {
        int sYD = sYD();
        if (sYD == 1) {
            return "banner_ad";
        }
        if (sYD == 3) {
            return "open_ad";
        }
        if (sYD == 5) {
            return "embeded_ad";
        }
        if (sYD == 7) {
            return "rewarded_video";
        }
        if (sYD != 8) {
            return "unknown";
        }
        return "fullscreen_interstitial_ad";
    }

    public boolean FDC() {
        return WE() == 8;
    }

    public JSONObject FWH() {
        JSONObject vDE2;
        JSONObject nO2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("raw_response_info", Xg());
            jSONObject.put("interaction_type", tm());
            jSONObject.put("iv_skip_time", this.Bm);
            jSONObject.put("rv_skip_time", this.sWS);
            jSONObject.put(Eq, wt());
            jSONObject.put("interaction_method", Zc());
            jSONObject.put("lp_click_type", mz());
            jSONObject.put("lp_click_interval", wJ());
            jSONObject.put("proportion_watching", Hnc());
            jSONObject.put(vDE, sBS());
            jSONObject.put(EM, zA());
            jSONObject.put("target_url", iM());
            jSONObject.put("app_log_url", mE());
            jSONObject.put("gecko_id", kGI());
            jSONObject.put(ShareConstants.MEDIA_EXTENSION, IKr());
            jSONObject.put("ad_id", GVh());
            jSONObject.put("source", ob());
            jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, eC());
            jSONObject.put("screenshot", slp());
            jSONObject.put("dislike_control", Cu());
            jSONObject.put("play_bar_show_time", sJ());
            jSONObject.put("play_bar_style", Pal());
            jSONObject.put("if_block_lp", vH());
            jSONObject.put("cache_sort", cq());
            jSONObject.put("if_sp_cache", cXu());
            jSONObject.put("render_control", Lv());
            jSONObject.put("mrc_report", this.iek);
            jSONObject.put("isMrcReportFinish", this.TO);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cta", UJ());
            jSONObject2.put("other", sIi());
            jSONObject.put("set_click_type", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_NAME, pM());
            jSONObject3.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, lc());
            jSONObject.put("reward_data", jSONObject3);
            if (!TextUtils.isEmpty(sWS()) && !TextUtils.isEmpty(YWK())) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("adchoices_icon", sWS());
                jSONObject4.put("adchoices_url", YWK());
                jSONObject.put("dsp_adchoices", jSONObject4);
            }
            YWK Kc2 = Kc();
            if (Kc2 != null) {
                if (!TextUtils.isEmpty(Kc2.Is())) {
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("url", Kc2.Is());
                    jSONObject5.put("height", Kc2.Eq());
                    jSONObject5.put("width", Kc2.vDE());
                    jSONObject.put("icon", jSONObject5);
                }
            }
            YWK mZS2 = mZS();
            if (mZS2 != null && !TextUtils.isEmpty(mZS2.Is())) {
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("url", mZS2.Is());
                jSONObject6.put("height", mZS2.Eq());
                jSONObject6.put("width", mZS2.vDE());
                jSONObject.put("cover_image", jSONObject6);
            }
            JSONObject Rr2 = Rr();
            if (Rr2 != null) {
                jSONObject.put("session_params", Rr2);
            }
            JSONObject vAr2 = vAr();
            if (vAr2 != null) {
                jSONObject.put("dynamic_configs", vAr2);
            }
            VH sY2 = sY();
            if (sY2 != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("click_upper_content_area", sY2.Is);
                jSONObject7.put("click_upper_non_content_area", sY2.vDE);
                jSONObject7.put("click_lower_content_area", sY2.Eq);
                jSONObject7.put("click_lower_non_content_area", sY2.EM);
                jSONObject7.put("click_button_area", sY2.eV);
                jSONObject7.put("click_video_area", sY2.rJU);
                jSONObject.put("click_area", jSONObject7);
            }
            rJU Dv2 = Dv();
            if (Dv2 != null) {
                jSONObject.put("arbitrage_interceptor_params", Dv2.bTR());
            }
            AdSlot yy2 = yy();
            if (yy2 != null) {
                jSONObject.put("adslot", yy2.toJsonObj());
            }
            Is(this, jSONObject);
            List<String> rU2 = rU();
            if (rU2 != null) {
                JSONArray jSONArray = new JSONArray();
                for (String put : rU2) {
                    jSONArray.put(put);
                }
                jSONObject.put("show_url", jSONArray);
            }
            List<String> JSb2 = JSb();
            if (JSb2 != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String put2 : JSb2) {
                    jSONArray2.put(put2);
                }
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, jSONArray2);
            }
            List<String> HZ2 = HZ();
            if (HZ2 != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (String put3 : HZ2) {
                    jSONArray3.put(put3);
                }
                jSONObject.put("play_start", jSONArray3);
            }
            jSONObject.put("phone_num", Sau());
            jSONObject.put("title", qw());
            jSONObject.put("description", Io());
            jSONObject.put("ext", TO());
            jSONObject.put("image_mode", sLi());
            jSONObject.put("cover_click_area", Zz());
            jSONObject.put("intercept_flag", NGr());
            jSONObject.put("button_text", tXw());
            jSONObject.put("ad_logo", Jx());
            jSONObject.put("video_adaptation", ZFE());
            jSONObject.put("feed_video_opentype", zcA());
            jSONObject.put(d9.h.n, rXH());
            jSONObject.put("aspect_ratio", (double) DDX());
            vDE(this, jSONObject);
            PLq iek2 = iek();
            if (iek2 != null) {
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("deeplink_url", iek2.Is());
                jSONObject8.put("fallback_url", iek2.vDE());
                jSONObject8.put("fallback_type", iek2.Eq());
                jSONObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, jSONObject8);
            }
            jSONObject.put("is_web_jump_ip", this.nO);
            DaZ nuj = nuj();
            if (!(nuj == null || (nO2 = nuj.nO()) == null)) {
                jSONObject.put("oem", nO2);
            }
            iEF Gep = Gep();
            if (!(Gep == null || (vDE2 = Gep.vDE()) == null)) {
                jSONObject.put("multi_ad_scene", vDE2);
            }
            List<FilterWord> bx2 = bx();
            if (bx2 != null) {
                JSONArray jSONArray4 = new JSONArray();
                for (FilterWord vDE3 : bx2) {
                    JSONObject vDE4 = vDE(vDE3);
                    if (vDE4 != null) {
                        jSONArray4.put(vDE4);
                    }
                }
                jSONObject.put("filter_words", jSONArray4);
            }
            Dr().Is(jSONObject);
            jSONObject.put("count_down", VN());
            jSONObject.put("expiration_time", FfN());
            Wja3o2vx62 iu2 = iu();
            if (iu2 != null) {
                jSONObject.put("video", iu2.OooO0OO());
            }
            Wja3o2vx62 dp2 = dp();
            if (dp2 != null) {
                jSONObject.put("h265_video", dp2.OooO0OO());
            }
            jSONObject.put("video_encode_type", JrS());
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("if_send_click", rQ());
            jSONObject.put("download_conf", jSONObject9);
            if (XLR() != null) {
                JSONObject jSONObject10 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = XLR().entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry next : entrySet) {
                        jSONObject10.put((String) next.getKey(), next.getValue());
                    }
                }
                jSONObject.put("media_ext", jSONObject10);
            }
            Is RP2 = RP();
            if (RP2 != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("id", RP2.rJU());
                jSONObject11.put("md5", RP2.bTR());
                jSONObject11.put("url", RP2.Da());
                jSONObject11.put("data", RP2.VH());
                jSONObject11.put("diff_data", RP2.nO());
                jSONObject11.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, RP2.eV());
                jSONObject11.put("dynamic_creative", RP2.PLq());
                jSONObject11.put("engine_version", RP2.vZ());
                jSONObject11.put("ugen_data", RP2.uQ());
                jSONObject11.put("ugen_md5", RP2.YWK());
                jSONObject11.put("ugen_url", RP2.sWS());
                jSONObject.put("tpl_info", jSONObject11);
            }
            aW aWVar = this.pVA;
            if (aWVar != null) {
                jSONObject.put("tpl_info_v3", aWVar.bTR());
            }
            jSONObject.put("dynamic_creative", oS());
            jSONObject.put("creative_extra", Xr());
            jSONObject.put("market_url", Vdi());
            jSONObject.put("auction_price", LD());
            jSONObject.put("ad_info", cW());
            jSONObject.put("is_package_open", pVA());
            jSONObject.put("playable_duration_time", YC());
            jSONObject.put("playable_endcard_close_time", UIW());
            jSONObject.put("endcard_close_time", QOR());
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("render_sequence", mKm());
            jSONObject12.put("backup_render_control", AE());
            jSONObject12.put("reserve_time", YMk());
            jSONObject12.put("render_thread", HvB());
            jSONObject.put("render", jSONObject12);
            if (this.Io == null) {
                Dv dv = new Dv();
                this.Io = dv;
                dv.Is("");
                this.Io.Is(10);
                this.Io.vDE(20);
                this.Io.Eq(10);
                this.Io.EM(20);
            }
            JSONObject jSONObject13 = new JSONObject();
            jSONObject13.put("onlylp_loading_maxtime", this.Io.Is());
            jSONObject13.put("straight_lp_showtime", this.Io.vDE());
            jSONObject13.put("onlyagg_loading_maxtime", this.Io.Eq());
            jSONObject13.put("straight_agg_showtime", this.Io.EM());
            jSONObject13.put("loading_text", this.Io.eV());
            uQ uQVar = this.Ls;
            if (uQVar != null) {
                jSONObject13 = uQVar.Is(jSONObject13);
            }
            jSONObject.put("interaction_method_params", jSONObject13);
            JSONObject jSONObject14 = new JSONObject();
            jSONObject14.put("splash_clickarea", sO());
            jSONObject14.put("splash_layout_id", vNj());
            jSONObject14.put("load_wait_time", qeX());
            eV eVVar = this.vAr;
            jSONObject14.put("skip_time", eVVar != null ? eVVar.Is() : 0);
            jSONObject.put("splash_control", jSONObject14);
            if (jEv()) {
                jSONObject.put("dsp_html", this.GVh);
            }
            if (sZy()) {
                jSONObject.put("vast_json", this.Tg.nO());
            }
            jSONObject.put("dsp_material_type", lv());
            jSONObject.put("deep_link_appname", this.Ki);
            jSONObject.put("landing_page_download_clicktype", this.qE);
            vZ vZVar = this.slp;
            if (vZVar != null) {
                jSONObject.put("dsp_style", vZVar.Eq());
            }
            jSONObject.put("identificationOverlayContent", this.GV);
            if (this.FWH != null) {
                JSONObject jSONObject15 = new JSONObject();
                jSONObject15.put(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD, this.FWH.Is(this.dP));
                jSONObject.put("ugen", jSONObject15);
            }
            jSONObject.put("preload_h5_type", aW());
            jSONObject.put("hasReportShow", this.jEv);
            jSONObject.put("endcard_creative", this.Uy);
            jSONObject.put("image_stay", this.vB);
            jSONObject.put("ad_label", this.iu.rJU());
            JSONObject jSONObject16 = new JSONObject();
            jSONObject16.put(a.j, this.eV);
            jSONObject16.put("wait_time", this.rJU);
            jSONObject16.put("label", this.bTR);
            jSONObject.put("ev", jSONObject16);
            jSONObject.put("ad_label", this.iu.rJU());
            if (this.Rb != null) {
                JSONObject jSONObject17 = new JSONObject();
                jSONObject17.put("width", this.Rb.getWidth());
                jSONObject17.put("height", this.Rb.getHeight());
                jSONObject.put("banner", jSONObject17);
            }
            if (!TextUtils.isEmpty(this.rXH)) {
                jSONObject.put("gdid_encrypted", this.rXH);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public long FfN() {
        return this.Lv;
    }

    public long FlD() {
        return this.vZ;
    }

    public boolean GV() {
        if (this.iEF.isEmpty()) {
            return false;
        }
        if (this.vNj == 4 && this.iEF.size() < 3) {
            return false;
        }
        for (YWK eV2 : this.iEF) {
            if (!eV2.eV()) {
                return false;
            }
        }
        return true;
    }

    public String GVh() {
        return this.OD;
    }

    public iEF Gep() {
        return this.sEn;
    }

    public boolean Gj() {
        Is is = this.yy;
        if (is != null) {
            return !TextUtils.isEmpty(is.vZ());
        }
        int i = this.cq;
        return i == 9 || i == 10;
    }

    public boolean HDQ() {
        return this.iek == 1;
    }

    public String HO() {
        return this.rXH;
    }

    public List<String> HZ() {
        return this.Xfp;
    }

    public int Hnc() {
        return this.pM;
    }

    public int HvB() {
        return this.VN;
    }

    public Dv ID() {
        return this.Io;
    }

    public JSONObject IKr() {
        return this.mE;
    }

    public int IU() {
        int i = this.sWS;
        return i >= 0 ? i : uQ.EM().VH(String.valueOf(aqf()));
    }

    public String Io() {
        return this.Ayh;
    }

    public int Is() {
        eV UYW2 = UYW();
        if (UYW2 != null) {
            return UYW2.Is();
        }
        return -1;
    }

    public boolean JB() {
        return this.LCB;
    }

    public List<String> JSb() {
        return this.Zgl;
    }

    public vZ JgR() {
        return this.slp;
    }

    public int JrS() {
        return this.qw;
    }

    public int Jx() {
        return this.Gj;
    }

    public YWK Kc() {
        return this.vW;
    }

    public String Ki() {
        return this.Uy;
    }

    public com.bytedance.sdk.openadsdk.core.PLq.Is LCB() {
        return this.Tg;
    }

    public String LD() {
        return this.nr;
    }

    public String Ls() {
        return this.Ki;
    }

    public int Luy() {
        Map<String, Object> map = this.sY;
        if (map == null) {
            return 0;
        }
        try {
            Object obj = map.get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null) {
                return Integer.parseInt(obj.toString());
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int Lv() {
        int i = this.zN;
        if (i == 5 || i == 6 || i == 33) {
            return 1;
        }
        if (aQC()) {
            return 2;
        }
        return this.UJ;
    }

    @NonNull
    public List<feP> Mu() {
        return this.ID.eV();
    }

    public int NGr() {
        return this.RP;
    }

    public int NR() {
        String str;
        Is vDE2 = vDE();
        if (vDE2 != null && vDE2.YWK() != null) {
            return vDE2.YWK().VH();
        }
        if (yy() != null) {
            str = yy().getCodeId();
        } else {
            int aqf = aqf();
            str = aqf != 0 ? String.valueOf(aqf) : null;
        }
        if (str != null) {
            return uQ.EM().ID(str);
        }
        return 5;
    }

    public void OD() {
        Wja3o2vx62 wja3o2vx62 = this.cW;
        if (wja3o2vx62 != null && !TextUtils.isEmpty(wja3o2vx62.OooOOO0())) {
            try {
                if (this.cW.OooOOO0().contains("style_id")) {
                    this.Cu = true;
                    this.BI = Uri.parse(this.cW.OooOOO0()).getQueryParameters("style_id").get(0);
                    return;
                }
                this.Cu = false;
            } catch (Throwable th) {
                ySz.Eq(th.getMessage(), new Object[0]);
            }
        }
    }

    public int OQ() {
        String str;
        Is vDE2 = vDE();
        if (vDE2 != null && vDE2.YWK() != null) {
            return vDE2.YWK().VH();
        }
        if (yy() != null) {
            str = yy().getCodeId();
        } else {
            int aqf = aqf();
            str = aqf != 0 ? String.valueOf(aqf) : null;
        }
        if (str != null) {
            return uQ.EM().nO(str);
        }
        return 30;
    }

    public boolean PLq() {
        return this.HO;
    }

    public vDE PVs() {
        return this.EHB;
    }

    public int Pal() {
        if (sZy()) {
            return 5;
        }
        if (DDX() != 100.0f || Lv() == 2) {
            return 0;
        }
        return this.uiI;
    }

    public int QOR() {
        return this.Sau;
    }

    public boolean QnE() {
        return true;
    }

    public boolean RA() {
        int i = this.zN;
        return (i == 2 || i == 1) && 3 == this.hi;
    }

    public Is RP() {
        return this.yy;
    }

    public long RY() {
        if (this.bx < 0) {
            JSONObject sgz2 = sgz();
            if (sgz2 != null) {
                this.bx = sgz2.optLong("ad_id", 0);
            } else {
                this.bx = 0;
            }
        }
        return this.bx;
    }

    public int Rb() {
        return this.ZFE;
    }

    public JSONObject Rr() {
        return this.Zs;
    }

    public boolean SET() {
        uQ uQVar;
        AdSlot adSlot = this.CM;
        if (adSlot == null || (uQVar = this.Ls) == null) {
            return false;
        }
        return uQVar.Is(!TextUtils.isEmpty(adSlot.getBidAdm()));
    }

    public int SFV() {
        return this.zN;
    }

    public boolean SSI() {
        return this.Cu;
    }

    public String Sau() {
        return this.JB;
    }

    public String TO() {
        return this.SFV;
    }

    public int TWC() {
        int i = this.Bm;
        return i >= 0 ? i : uQ.EM().ID(String.valueOf(aqf()));
    }

    public boolean TX() {
        return this.ID.Eq();
    }

    public void Tf() {
        this.LCB = true;
    }

    public String Tg() {
        return this.Vf;
    }

    public int UIW() {
        return this.ki;
    }

    public int UJ() {
        return this.rU;
    }

    public eV UYW() {
        return this.vAr;
    }

    public EM Ucx() {
        return this.UYW;
    }

    public sWS Uy() {
        return this.Ucx;
    }

    public int VN() {
        return this.Hnc;
    }

    public String Vdi() {
        return this.oS;
    }

    public Zgl VeN() {
        return this.SSI;
    }

    public String Vf() {
        JSONObject sgz2;
        if (this.IKr == null && (sgz2 = sgz()) != null) {
            this.IKr = sgz2.optString(BidResponsedEx.KEY_CID, "");
        }
        return this.IKr;
    }

    public float WAp() {
        float f = this.sgz;
        if (f > 0.0f) {
            return f;
        }
        aW aWVar = this.pVA;
        if (aWVar != null) {
            String EM2 = aWVar.EM();
            if (TextUtils.isEmpty(EM2)) {
                EM2 = com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is("adv3", this.pVA.Is(), this.pVA.vDE());
            }
            if (EM2 != null) {
                try {
                    JSONObject optJSONObject = new JSONObject(EM2).optJSONObject("body");
                    if (optJSONObject != null) {
                        float optDouble = (float) optJSONObject.optDouble("ratio");
                        this.sgz = optDouble;
                        return optDouble;
                    }
                } catch (JSONException unused) {
                }
            }
        }
        this.sgz = 0.0f;
        return 0.0f;
    }

    public int WE() {
        if (this.sLi < 0) {
            JSONObject sgz2 = sgz();
            if (sgz2 != null) {
                this.sLi = sgz2.optInt("ad_slot_type", 0);
            } else {
                this.sLi = 0;
            }
        }
        return this.sLi;
    }

    public Map<String, Object> XLR() {
        return this.sY;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = RP().Eq();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Xfp() {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.core.model.feP$Is r0 = r2.RP()
            if (r0 == 0) goto L_0x001e
            com.bytedance.sdk.openadsdk.core.model.feP$Is r0 = r2.RP()
            java.util.List r0 = r0.Eq()
            if (r0 == 0) goto L_0x001e
            r1 = 57
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x001e
            r0 = 1
            return r0
        L_0x001e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.feP.Xfp():boolean");
    }

    public String Xg() {
        return this.ww;
    }

    public String Xr() {
        return this.NGr;
    }

    public int YC() {
        int i = this.iM;
        if (i > 0) {
            return i;
        }
        return 20;
    }

    public int YMk() {
        return this.FfN;
    }

    public aW YOp() {
        return this.pVA;
    }

    public String YWK() {
        return this.Rr;
    }

    public Is.C0081Is Yw() {
        return this.ID.nO();
    }

    public int ZFE() {
        return this.qd;
    }

    public boolean Zgl() {
        return this.jEv;
    }

    public Wja3o2vx62 Zs() {
        return this.cW;
    }

    public int Zz() {
        return this.vH;
    }

    public boolean aQC() {
        return yy() != null && yy().getDurationSlotType() == 8 && jEv();
    }

    public PAGBannerSize aSg() {
        return this.Rb;
    }

    public int aW() {
        return this.QOR;
    }

    public int aqf() {
        JSONObject sgz2 = sgz();
        if (sgz2 != null) {
            return sgz2.optInt("rit", 0);
        }
        return 0;
    }

    public List<FilterWord> bx() {
        return this.DaZ;
    }

    public boolean by() {
        return this.sZy;
    }

    public String cW() {
        return this.Kc;
    }

    public int cXu() {
        return this.tm;
    }

    public int cq() {
        return this.eC;
    }

    public JSONObject dP() {
        JSONObject FWH2 = FWH();
        JSONObject uQ2 = vZ.eC().uQ(String.valueOf(aqf()));
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(FWH2);
            jSONObject.put("creatives", jSONArray);
            jSONObject.put("did", 1);
            jSONObject.put("processing_time_ms", 100);
            jSONObject.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, "aaaaaaaa-aaaa-aaaa-aaaa-aaaaaaaaaaaa");
            jSONObject.put("s_receive_ts", 1);
            jSONObject.put("s_send_ts", 1);
            jSONObject.put("status_code", 20000);
            jSONObject.put("core_settings", uQ2);
        } catch (JSONException e) {
            ySz.Eq("MaterialMeta", "toJsonObjPlus", e.getMessage());
        }
        return jSONObject;
    }

    public Wja3o2vx62 dp() {
        return this.fbV;
    }

    public int eAq() {
        return this.nO;
    }

    public String eC() {
        return this.oGK;
    }

    public String eV() {
        HO YWK2;
        Is vDE2 = vDE();
        if (vDE2 == null || (YWK2 = vDE2.YWK()) == null) {
            return null;
        }
        return YWK2.bTR();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && feP.class == obj.getClass()) {
            feP fep = (feP) obj;
            return this.OD.equals(fep.GVh()) && this.SFV.equals(fep.TO());
        }
    }

    public boolean fbV() {
        return this.YOp == 1;
    }

    public boolean feP() {
        return this.Vdi;
    }

    public vDE ff() {
        return this.iu;
    }

    public int fwq() {
        return this.sWS;
    }

    public boolean hD() {
        return WE() == 7;
    }

    public com.bytedance.sdk.openadsdk.core.nO.Da.Is hi() {
        return this.FWH;
    }

    public String iEF() {
        return this.GV;
    }

    public boolean iHH() {
        return this.eV;
    }

    public String iM() {
        return this.Tf;
    }

    public PLq iek() {
        return this.sO;
    }

    public boolean ij() {
        return this.dp;
    }

    public int ioX() {
        JSONObject jSONObject = this.mE;
        if (jSONObject != null) {
            return jSONObject.optInt("easy_playable_skip_duration", 0);
        }
        return 0;
    }

    public Wja3o2vx62 iu() {
        return this.zcA;
    }

    public boolean jEv() {
        return this.DDX == 2;
    }

    public int jT() {
        try {
            JSONObject sgz2 = sgz();
            if (sgz2 != null) {
                return sgz2.optInt("rec_clk", 0);
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    public String kGI() {
        return this.wt;
    }

    public double kQk() {
        return VH(sgz());
    }

    public boolean kUj() {
        return this.eAq;
    }

    public List<YWK> ki() {
        return this.iEF;
    }

    public boolean lP() {
        return this.ID.Da();
    }

    public int lc() {
        return this.sIi;
    }

    public int lv() {
        return this.DDX;
    }

    public boolean ly() {
        return WE() == 1;
    }

    public String mE() {
        return this.Dr;
    }

    public int mKm() {
        return this.cq;
    }

    public YWK mZS() {
        return this.by;
    }

    public int maS() {
        return this.rJU;
    }

    public int mz() {
        return this.Da;
    }

    public boolean nO() {
        return this.uQ;
    }

    public boolean nQz() {
        return this.SSI.Is > 0;
    }

    public boolean nr() {
        return this.oz == 1;
    }

    public DaZ nuj() {
        return this.rIP;
    }

    public boolean nwm() {
        return WE() == 3 || WE() == 4;
    }

    public int oGK() {
        if (this.HDQ < 0) {
            try {
                JSONObject sgz2 = sgz();
                if (sgz2 != null) {
                    this.HDQ = sgz2.optInt("is_drop_to_retargeting_sample", 0);
                } else {
                    this.HDQ = 0;
                }
            } catch (Throwable unused) {
                this.HDQ = 0;
            }
        }
        return this.HDQ;
    }

    public JSONObject oS() {
        return this.YC;
    }

    public String ob() {
        return this.qeX;
    }

    public void od() {
        this.SSI.eV();
        rJU(false);
    }

    public boolean ooQ() {
        return this.UIW;
    }

    public boolean oz() {
        return this.TO;
    }

    public String pM() {
        return this.Zc;
    }

    @Nullable
    public String pUl() {
        EM Ucx2 = Ucx();
        if (Ucx2 == null || TextUtils.isEmpty(Ucx2.Is())) {
            return null;
        }
        return Ucx2.Is();
    }

    public int pVA() {
        return this.mZS;
    }

    public boolean qE() {
        if (this.sLi <= 0) {
            this.sLi = WE();
        }
        int i = this.sLi;
        return (i == 7 || i == 8) && !eV(this) && Zc() != 21 && this.vB == 1;
    }

    public EM qd() {
        Is RP2 = RP();
        if (RP2 == null) {
            return null;
        }
        return Is.Is(RP2, String.valueOf(aqf()));
    }

    public long qeX() {
        eV eVVar = this.vAr;
        if (eVVar == null) {
            return 0;
        }
        return eVVar.EM();
    }

    public String qw() {
        return this.sp;
    }

    public boolean rFS() {
        return WE() == 5;
    }

    public com.bytedance.sdk.component.VH.vDE.Is rIP() {
        com.bytedance.sdk.component.VH.vDE.Is is = new com.bytedance.sdk.component.VH.vDE.Is();
        is.Is(this.Pal);
        is.vDE(this.OD);
        is.Is(TO());
        return is;
    }

    public long rJU() {
        return this.YWK;
    }

    public int rQ() {
        eAq eaq = this.rmy;
        if (eaq == null) {
            return 0;
        }
        return eaq.Is();
    }

    public List<String> rU() {
        return this.jT;
    }

    public int rXH() {
        if (this.sBS != 2) {
            this.sBS = 1;
        }
        return this.sBS;
    }

    public boolean rmy() {
        return this.YMk == 1;
    }

    public int sBS() {
        return this.YMk;
    }

    public int sEn() {
        return this.HZ;
    }

    public int sIi() {
        return this.JSb;
    }

    public int sJ() {
        return this.Xr;
    }

    public int sLi() {
        return this.vNj;
    }

    public int sO() {
        eV eVVar = this.vAr;
        if (eVVar == null) {
            return 2;
        }
        return eVVar.vDE();
    }

    public String sWS() {
        return this.XLR;
    }

    public VH sY() {
        return this.Zz;
    }

    public int sYD() {
        return this.sLi;
    }

    public boolean sZy() {
        int i = this.DDX;
        return (i == 1 || i == 3) && LCB() != null;
    }

    public JSONObject sgz() {
        if (this.sJ == null) {
            try {
                if (!TextUtils.isEmpty(this.SFV)) {
                    this.sJ = new JSONObject(this.SFV);
                }
            } catch (JSONException e) {
                ySz.Eq("MaterialMeta", e.getMessage());
            }
        }
        return this.sJ;
    }

    public boolean slp() {
        return this.Jx;
    }

    public boolean sp() {
        return this.wY;
    }

    public String tXw() {
        if (!TextUtils.isEmpty(this.Vf)) {
            return this.Vf;
        }
        Context Is2 = uQ.Is();
        int tm2 = tm();
        if (!(tm2 == 2 || tm2 == 3)) {
            if (tm2 == 4) {
                return Is2 != null ? iEF.Is(Is2, "tt_video_download_apk") : this.Vf;
            }
            if (tm2 != 8) {
                return this.Vf;
            }
        }
        return Is2 != null ? iEF.Is(Is2, "tt_video_mobile_go_detail") : this.Vf;
    }

    public int tm() {
        return this.hi;
    }

    public boolean uQ() {
        return !TextUtils.isEmpty(sWS()) && !TextUtils.isEmpty(YWK());
    }

    public boolean uiI() {
        return Zz() == 100 || this.zN == 20;
    }

    public JSONObject vAr() {
        return this.ob;
    }

    public void vB() {
        this.TO = true;
    }

    public int vH() {
        return this.YOp;
    }

    public int vNj() {
        if (Xfp()) {
            return 5;
        }
        if (jEv()) {
            return 4;
        }
        eV eVVar = this.vAr;
        if (eVVar == null) {
            return 1;
        }
        return eVVar.Eq();
    }

    public void vW() {
        this.sZy = true;
    }

    public boolean vZ() {
        return this.mKm;
    }

    public void vb() {
        if (!TextUtils.isEmpty(LD())) {
            Bm("0");
        }
        Map<String, Object> XLR2 = XLR();
        if (XLR2 != null && XLR2.containsKey("price")) {
            XLR2.put("price", "0");
        }
    }

    public long wJ() {
        return this.VH;
    }

    public String wY() {
        return this.GVh;
    }

    public int wt() {
        return this.oz;
    }

    public int ww() {
        return this.qE;
    }

    public uQ ySz() {
        return this.Ls;
    }

    public AdSlot yy() {
        return this.CM;
    }

    public int zA() {
        return this.HvB;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000d, code lost:
        r0 = r3.slp;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean zBs() {
        /*
            r3 = this;
            boolean r0 = r3.sZy()
            r1 = 0
            if (r0 == 0) goto L_0x0019
            boolean r0 = r3.nQz()
            if (r0 != 0) goto L_0x0019
            com.bytedance.sdk.openadsdk.core.model.vZ r0 = r3.slp
            if (r0 == 0) goto L_0x0019
            int r0 = r0.Is()
            r2 = 1
            if (r0 != r2) goto L_0x0019
            return r2
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.feP.zBs():boolean");
    }

    public com.bytedance.sdk.openadsdk.core.nO.Da.Is zN() {
        return this.dP;
    }

    public int zcA() {
        return this.rQ;
    }

    public static boolean rJU(feP fep) {
        if (fep == null) {
            return false;
        }
        int sLi2 = fep.sLi();
        return sLi2 == 5 || sLi2 == 15 || sLi2 == 50;
    }

    public void Ayh(int i) {
        this.FfN = Math.max(0, i);
    }

    public void Bm(int i) {
        this.cXu = i;
    }

    public String Da() {
        return this.ySz;
    }

    public void DaZ(int i) {
        this.hi = i;
    }

    public void Dr(int i) {
        this.sWS = i;
    }

    public void Dv(int i) {
        this.Xr = i;
    }

    public void HO(int i) {
        this.vH = i;
    }

    public void ID(int i) {
        this.RP = i;
    }

    public void JB(int i) {
        this.iM = i;
    }

    public void Ki(int i) {
        this.ZFE = i;
    }

    public void PLq(String str) {
        this.Uy = str;
    }

    @Nullable
    public feP SFV(int i) {
        return this.ID.Is(i);
    }

    public void SSI(int i) {
        this.YMk = i;
    }

    public void Tf(int i) {
        this.mZS = i;
    }

    public void UYW(int i) {
        this.DDX = i;
    }

    public int VH() {
        return this.feP;
    }

    public void YWK(int i) {
        this.Gj = i;
    }

    public int Zc() {
        return this.aW;
    }

    public void Zgl(int i) {
        this.Sau = i;
    }

    public void aW(int i) {
        this.Hnc = i;
    }

    public void by(int i) {
        this.lc = i;
    }

    public void eAq(String str) {
        this.Zc = str;
    }

    public void feP(int i) {
        this.tm = i;
    }

    public void hi(int i) {
        this.HvB = i;
    }

    public void iEF(int i) {
        this.Pal = i;
    }

    public void nO(String str) {
        this.GV = str;
    }

    public void qeX(int i) {
        this.Bm = i;
    }

    public void sO(int i) {
        this.Da = i;
    }

    public void sWS(int i) {
        this.qd = i;
    }

    public void sp(int i) {
        this.iek = i;
    }

    public void uQ(int i) {
        this.uiI = i;
    }

    public Is vDE() {
        return this.ID;
    }

    public void vW(int i) {
        this.sBS = i;
    }

    public void vZ(String str) {
        this.Kc = str;
    }

    public void ySz(int i) {
        this.eC = i;
    }

    public void zN(int i) {
        this.vNj = i;
    }

    private String jT(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return YWK.Is(str);
            }
            return null;
        } catch (Throwable th) {
            ySz.Eq("MaterialMeta", "generate icon key error", th.getMessage());
            return null;
        }
    }

    public static boolean vDE(feP fep) {
        return !Is(fep) && !Eq(fep);
    }

    public void Bm(String str) {
        this.nr = str;
    }

    public void Da(String str) {
        this.Rr = str;
    }

    public void DaZ(String str) {
        this.SFV = str;
    }

    public void Dv(String str) {
        this.JB = str;
    }

    public void HO(String str) {
        this.Vf = str;
    }

    public void ID(String str) {
        this.Tf = str;
    }

    public void Is(Is is) {
        if (is != null) {
            this.ID = is;
        }
    }

    public void JB(String str) {
        if (TextUtils.isEmpty(str)) {
            this.bTR = Eq.Eq;
        } else {
            this.bTR = str;
        }
    }

    public void PLq(int i) {
        this.YOp = i;
    }

    public void SSI(String str) {
        this.wt = str;
    }

    public void Tf(String str) {
        this.ww = str;
    }

    public void VH(String str) {
        this.rXH = str;
    }

    public void YWK(String str) {
        this.qeX = str;
    }

    public void aW(String str) {
        this.Ki = str;
    }

    public void by(String str) {
        this.kGI = str;
    }

    public void eAq(int i) {
        this.rQ = i;
    }

    public void feP(String str) {
        this.Ayh = str;
    }

    public void hi(String str) {
        this.oS = str;
    }

    public void iEF(String str) {
        this.OD = str;
    }

    public void nO(int i) {
        this.UJ = i;
    }

    public void rJU(String str) {
        this.ySz = str;
    }

    public void sWS(String str) {
        this.NGr = str;
    }

    public void uQ(String str) {
        this.oGK = str;
    }

    public String vW(String str) {
        JSONObject sgz2 = sgz();
        return sgz2 != null ? sgz2.optString("rit", str) : str;
    }

    public void vZ(int i) {
        this.cq = i;
    }

    public void ySz(String str) {
        this.sp = str;
    }

    public void zN(String str) {
        this.GVh = str;
    }

    public static boolean EM(feP fep) {
        if (fep == null || fep.Zs() == null || fep.Zs().OooO0Oo() != 1) {
            return false;
        }
        return true;
    }

    public static boolean eV(feP fep) {
        if (fep == null) {
            return false;
        }
        int sLi2 = fep.sLi();
        if (fep.sZy() || sLi2 == 5 || sLi2 == 15 || sLi2 == 50) {
            return true;
        }
        return false;
    }

    public static double vDE(String str) {
        return VH(Eq(str));
    }

    public void Bm(boolean z) {
        this.eV = z;
    }

    public void Da(boolean z) {
        this.wY = z;
    }

    public void Is(long j) {
        this.YWK = j;
    }

    public void PLq(boolean z) {
        this.UIW = z;
    }

    public void VH(int i) {
        this.pM = i;
    }

    public void Xfp(int i) {
        this.oz = i;
    }

    public void eAq(boolean z) {
        this.Is = z;
    }

    public void nO(boolean z) {
        this.eAq = z;
    }

    public void rJU(boolean z) {
        this.Vdi = z;
    }

    public void vNj(int i) {
        if (i < 0 || i > 30) {
            i = 6;
        }
        this.rJU = i;
    }

    public void vZ(boolean z) {
        this.dp = z;
    }

    public static boolean Is(feP fep, boolean z, boolean z2, boolean z3, boolean z4) {
        if (Is(fep) || z4 || fep == null || fep.Zs() == null || TextUtils.isEmpty(fep.Zs().OooOOO0())) {
            return false;
        }
        if (Eq(fep)) {
            return z3;
        }
        return (fep.Zs() == null || fep.Zs().OooO0Oo() != 1) ? z : z2;
    }

    public void Da(int i) {
        this.sIi = i;
    }

    public void VH(boolean z) {
        this.Jx = z;
    }

    public void Vf(int i) {
        this.VN = i;
    }

    public void Xfp(String str) {
        this.Dr = str;
    }

    public String bTR() {
        return this.Dv;
    }

    public void rJU(int i) {
        Is(i, -1);
    }

    public static int EM(String str) {
        return Is(Eq(str));
    }

    public void bTR(String str) {
        this.XLR = str;
    }

    public void eV(String str) {
        this.Dv = str;
    }

    public void jT(int i) {
        this.ki = i;
    }

    public void qE(int i) {
        this.qw = i;
    }

    public void rJU(JSONObject jSONObject) {
        this.mE = jSONObject;
    }

    public void vDE(boolean z) {
        this.HO = z;
    }

    public void EM(boolean z) {
        this.AE = z;
    }

    public void bTR(boolean z) {
        this.jEv = z;
    }

    public void eV(boolean z) {
        this.LD = z;
    }

    public void oGK(int i) {
        this.HZ = i;
    }

    public void vDE(int i) {
        this.nO = i;
    }

    public static boolean Eq(feP fep) {
        return fep != null && fep.Zs() != null && fep.Zs().BsUTWEAMAI() == 7 && !SSI.bTR(fep);
    }

    public void EM(int i) {
        this.ioX = i;
    }

    public void OD(int i) {
        this.qE = i;
    }

    public void bTR(int i) {
        this.zN = i;
    }

    public void eV(int i) {
        this.vB = i;
    }

    public void vDE(com.bytedance.sdk.openadsdk.core.nO.Da.Is is) {
        this.dP = is;
        com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(is, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public static JSONObject Eq(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                ySz.Eq("MaterialMeta", e.getMessage());
            }
        }
        return null;
    }

    public static boolean Is(feP fep) {
        return (fep == null || fep.Zs() == null || fep.Zs().BsUTWEAMAI() != 1) ? false : true;
    }

    public void EM(JSONObject jSONObject) {
        this.ob = jSONObject;
    }

    public void bTR(JSONObject jSONObject) {
        this.iu.Is(jSONObject);
    }

    public void eV(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.hi = 4;
            this.OD = jSONObject.optString("id");
            this.qeX = jSONObject.optString("source");
            EM em = new EM();
            this.UYW = em;
            em.Eq(jSONObject.optString("pkg_name"));
            this.UYW.vDE(jSONObject.optString("name"));
            this.UYW.Is(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        }
    }

    public static com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is(String str, feP fep) {
        fep.oGK(0);
        int WE = fep.WE();
        int i = 3;
        if (WE == 3) {
            i = 4;
        } else if (WE == 7) {
            i = 1;
        } else if (WE == 8) {
            i = 2;
        }
        com.bytedance.sdk.openadsdk.core.eAq.Is.vDE vde = new com.bytedance.sdk.openadsdk.core.eAq.Is.vDE(str, fep.iu(), fep.dp(), fep.sEn(), fep.JrS(), i);
        vde.Is(com.bytedance.sdk.openadsdk.feP.Is.Is("video_error_conf", 0));
        return vde;
    }

    public void EM(long j) {
        this.VH = j;
    }

    public void vDE(double d) {
        if (d == 2.0d || d == 1.0d) {
            this.rU = (int) d;
        } else {
            this.rU = 2;
        }
    }

    public void Eq(boolean z) {
        this.mKm = z;
    }

    public void vDE(JSONObject jSONObject) {
        this.YC = jSONObject;
    }

    public void Eq(int i) {
        this.QOR = i;
    }

    public void vDE(YWK ywk) {
        this.by = ywk;
    }

    public static long Is(String str) {
        return Da(Eq(str));
    }

    public void Eq(YWK ywk) {
        this.iEF.add(ywk);
    }

    public void vDE(long j) {
        this.Lv = j;
    }

    private JSONObject vDE(FilterWord filterWord) {
        if (filterWord == null) {
            return null;
        }
        try {
            if (filterWord.isValid()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", filterWord.getId());
                jSONObject.put("name", filterWord.getName());
                jSONObject.put("is_selected", filterWord.getIsSelected());
                if (filterWord.hasSecondOptions()) {
                    JSONArray jSONArray = new JSONArray();
                    for (FilterWord vDE2 : filterWord.getOptions()) {
                        jSONArray.put(vDE(vDE2));
                    }
                    if (jSONArray.length() > 0) {
                        jSONObject.put(SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, jSONArray);
                    }
                }
                return jSONObject;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public void Eq(JSONObject jSONObject) {
        this.Zs = jSONObject;
    }

    public static int Is(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optInt("ut", 0);
        }
        return 0;
    }

    public void Eq(Wja3o2vx62 wja3o2vx62) {
        this.fbV = wja3o2vx62;
    }

    public static String Is(Context context, feP fep) {
        if (context == null || fep == null || ((fep.WE() != 8 && fep.WE() != 7) || !fep.uiI())) {
            return null;
        }
        String vDE2 = vDE(context, fep);
        if (TextUtils.isEmpty(vDE2) || com.bytedance.sdk.openadsdk.core.act.Is.Is() != 1) {
            return null;
        }
        return vDE2;
    }

    public void Eq(long j) {
        this.vZ = j;
    }

    public void Is(int i) {
        this.feP = i;
    }

    public void Is(boolean z) {
        this.uQ = z;
    }

    public void Is(rJU rju) {
        this.JgR = rju;
    }

    public void Is(Dv dv) {
        this.Io = dv;
    }

    public void Is(uQ uQVar) {
        this.Ls = uQVar;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.nO.Da.Is is) {
        this.FWH = is;
        com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(is, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD);
    }

    public void vDE(Wja3o2vx62 wja3o2vx62) {
        this.zcA = wja3o2vx62;
    }

    public static void vDE(feP fep, JSONObject jSONObject) throws JSONException {
        EM Ucx2 = fep.Ucx();
        if (Ucx2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, Ucx2.vDE());
            jSONObject2.put("package_name", Ucx2.Eq());
            jSONObject2.put(DownloadModel.DOWNLOAD_URL, Ucx2.Is());
            jSONObject2.put("score", Ucx2.EM());
            jSONObject2.put("comment_num", Ucx2.eV());
            jSONObject2.put(CampaignEx.JSON_KEY_APP_SIZE, Ucx2.rJU());
            jSONObject2.put("app_category", Ucx2.bTR());
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject2);
        }
    }

    public void Is(eV eVVar) {
        this.vAr = eVVar;
    }

    public void Is(SSI ssi) {
        this.tXw = ssi;
    }

    public void Is(int i, int i2) {
        this.aW = i;
        this.zN = i;
        if (this.CM == null) {
            this.zN = 0;
            return;
        }
        if (i2 <= 0) {
            i2 = WE();
        }
        if (this.CM.getNativeAdType() == 3 || this.CM.getDurationSlotType() == 3 || i2 == 3) {
            this.zN = 14;
        } else if (this.CM.getNativeAdType() == 7 || this.CM.getNativeAdType() == 8 || this.CM.getDurationSlotType() == 7 || this.CM.getDurationSlotType() == 8 || i2 == 7 || i2 == 8) {
            if (!this.wY) {
                if (SSI.Eq(this)) {
                    this.zN = 12;
                    return;
                } else if (SSI.vDE(this)) {
                    this.zN = 9;
                    return;
                }
            }
            if (this.aW == 5 && !ID.EM(this)) {
                this.zN = 7;
            }
            if (this.aW == 6 && !ID.vDE(this)) {
                this.zN = 7;
            }
            if (this.aW == 8 && Zz() != 100) {
                this.zN = 7;
            }
            if (this.aW == 19 && TextUtils.isEmpty(this.Tf)) {
                this.zN = 7;
            }
            if (this.aW == 20 && TextUtils.isEmpty(this.Tf)) {
                this.zN = 7;
            }
            if (this.aW == 38 && !ID.Eq(this)) {
                this.zN = 7;
            }
            if (i < 5) {
                this.zN = 7;
            }
        } else if (this.wY || !SSI.vDE(this)) {
            if (this.aW == 4 && !SSI.vDE(this)) {
                this.zN = 0;
            }
            int i3 = this.aW;
            if (i3 == 41) {
                this.zN = 41;
            } else if (i >= 5) {
                this.zN = 0;
            } else if (i3 == 2 && tm() != 3) {
                this.zN = 0;
            } else if (i == 0 || (i == 1 && tm() != 3)) {
                this.zN = 0;
            }
        } else {
            this.zN = 4;
        }
    }

    public void Is(double d) {
        if (d == 2.0d || d == 1.0d) {
            this.JSb = (int) d;
        } else {
            this.JSb = 1;
        }
    }

    public void Is(VH vh) {
        this.Zz = vh;
    }

    public void Is(AdSlot adSlot) {
        this.CM = adSlot;
    }

    public void Is(Is is) {
        this.yy = is;
        EM qd2 = qd();
        if (qd2 != null && !Gj()) {
            com.bytedance.sdk.component.adexpress.Is.vDE.vDE.Is(qd2);
        }
        if (is != null && !TextUtils.isEmpty(is.sWS())) {
            com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(ho(), "ad");
        }
    }

    public void Is(aW aWVar) {
        this.pVA = aWVar;
        if (aWVar != null && !TextUtils.isEmpty(aWVar.Eq())) {
            com.bytedance.sdk.openadsdk.core.nO.Is.vDE.Is().Is(wZp(), "adv3");
        }
    }

    public void Is(Wja3o2vx62 wja3o2vx62) {
        this.cW = wja3o2vx62;
    }

    public void Is(eAq eaq) {
        this.rmy = eaq;
    }

    public void Is(YWK ywk) {
        Is(ywk, PLq);
        String jT2 = jT(ywk.Is());
        if (!TextUtils.isEmpty(jT2)) {
            ywk.vDE(jT2);
        }
        this.vW = ywk;
    }

    private void Is(YWK ywk, int i) {
        if (ywk != null) {
            try {
                if (TextUtils.isEmpty(ywk.Is())) {
                    return;
                }
                if (ywk.vDE() == 0 && ywk.Eq() == 0) {
                    ywk.Is(i);
                    ywk.vDE(i);
                } else if (ywk.vDE() == 0) {
                    if (ywk.Eq() > i) {
                        ywk.vDE(i);
                        ywk.Is(i);
                        return;
                    }
                    ywk.Is(ywk.Eq());
                } else if (ywk.Eq() == 0) {
                    if (ywk.vDE() > i) {
                        ywk.vDE(i);
                        ywk.Is(i);
                        return;
                    }
                    ywk.vDE(ywk.vDE());
                } else if (ywk.vDE() > ywk.Eq()) {
                    if (ywk.vDE() > i) {
                        ywk.vDE((int) (((float) i) / (((float) ywk.vDE()) / ((float) ywk.Eq()))));
                        ywk.Is(i);
                    }
                } else if (ywk.Eq() > i) {
                    ywk.Is((int) (((float) i) * (((float) ywk.vDE()) / ((float) ywk.Eq()))));
                    ywk.vDE(i);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public void Is(EM em) {
        this.UYW = em;
    }

    public void Is(PLq pLq) {
        this.sO = pLq;
    }

    public void Is(FilterWord filterWord) {
        this.DaZ.add(filterWord);
    }

    public void Is(Map<String, Object> map) {
        this.sY = map;
    }

    public void Is(float f) {
        this.zA = f;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.PLq.Is is) {
        this.Tg = is;
    }

    public void Is(sWS sws) {
        this.Ucx = sws;
    }

    public void Is(vZ vZVar) {
        this.slp = vZVar;
    }

    public void Is(DaZ daZ) {
        this.rIP = daZ;
    }

    public void Is(PAGBannerSize pAGBannerSize) {
        this.Rb = pAGBannerSize;
    }

    public void Is(iEF ief) {
        this.sEn = ief;
    }

    public void Is(vDE vde) {
        this.EHB = vde;
    }

    public void Is(hi hiVar) {
        this.JrS = hiVar;
    }

    public static void Is(feP fep, JSONObject jSONObject) throws JSONException {
        List<YWK> ki2 = fep.ki();
        if (ki2 != null) {
            JSONArray jSONArray = new JSONArray();
            for (YWK next : ki2) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", next.Is());
                jSONObject2.put("height", next.Eq());
                jSONObject2.put("width", next.vDE());
                jSONObject2.put("image_preview", next.rJU());
                jSONObject2.put("image_key", next.bTR());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("image", jSONArray);
        }
    }
}
