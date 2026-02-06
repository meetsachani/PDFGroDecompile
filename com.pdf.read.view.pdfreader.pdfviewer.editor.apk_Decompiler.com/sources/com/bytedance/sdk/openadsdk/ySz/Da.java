package com.bytedance.sdk.openadsdk.ySz;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.ironsource.d9;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONException;
import org.json.JSONObject;

public class Da {
    private Is AE;
    private long Ayh;
    private Runnable Bm;
    private JSONObject CM;
    /* access modifiers changed from: private */
    public final Handler Da;
    private String DaZ;
    private int Dr;
    private Set<String> Dv;
    public final String EM;
    public final String Eq;
    private int FfN;
    private String GVh;
    private String Gj;
    /* access modifiers changed from: private */
    public boolean HO;
    private boolean HZ;
    private int Hnc;
    private boolean ID;
    private boolean Io;
    public final String Is;
    private long JB;
    private boolean JSb;
    /* access modifiers changed from: private */
    public WeakReference<View> Jx;
    private int Kc;
    private String Ki;
    private Context LD;
    private int Lv;
    private int NGr;
    private int OD;
    private Runnable PLq;
    private rJU Pal;
    private String RP;
    private int SFV;
    private long SSI;
    private boolean Sau;
    private boolean TO;
    private long Tf;
    private String Tg;
    private boolean UJ;
    private int UYW;
    private boolean Ucx;
    /* access modifiers changed from: private */
    public Runnable VH;
    private boolean VN;
    private String Vf;
    private boolean Xfp;
    private String Xr;
    private String YOp;
    private boolean YWK;
    /* access modifiers changed from: private */
    @Nullable
    public WebView ZFE;
    private int Zc;
    private long Zgl;
    private float Zs;
    private String Zz;
    private long aW;
    private final String bTR;
    private volatile boolean bx;
    private long by;
    /* access modifiers changed from: private */
    public long cW;
    private String cXu;
    private JSONObject cq;
    /* access modifiers changed from: private */
    public final Handler eAq;
    private int eC;
    public final String eV;
    private JSONObject fbV;
    private String feP;
    private long hi;
    private boolean iEF;
    private int iM;
    private List<JSONObject> iek;
    private long jT;
    private ViewTreeObserver.OnGlobalLayoutListener kGI;
    private String ki;
    private int lc;
    private String mE;
    private int mKm;
    private int mZS;
    /* access modifiers changed from: private */
    public Runnable nO;
    private int nr;
    private String oGK;
    private String oS;
    private float ob;
    private int pM;
    private String qE;
    private JSONObject qd;
    private int qeX;
    private boolean qw;
    private final String rJU;
    private float rQ;
    private boolean rU;
    private int rmy;
    private int sBS;
    private String sIi;
    private int sJ;
    /* access modifiers changed from: private */
    public volatile boolean sLi;
    private boolean sO;
    /* access modifiers changed from: private */
    public vDE sWS;
    private Is sY;
    private long sp;
    private String tXw;
    private int tm;
    private boolean uQ;
    private Map<String, String> uiI;
    public final String vDE;
    /* access modifiers changed from: private */
    public long vH;
    private int vNj;
    private long vW;
    private Runnable vZ;
    private int wt;
    private String ySz;
    private Eq yy;
    private int zA;
    /* access modifiers changed from: private */
    public int zN;
    private int zcA;

    public enum Is {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    private Da(Context context, WebView webView, Eq eq, Is is, Is is2) {
        this.rJU = "playable_stuck_check_ping";
        this.bTR = "playable_apply_media_permission_callback";
        this.Da = new Handler(Looper.getMainLooper());
        this.eAq = new Handler(Looper.getMainLooper());
        this.YWK = true;
        this.uQ = true;
        this.ID = true;
        this.Is = "PL_sdk_playable_global_viewable";
        this.vDE = "PL_sdk_page_screen_blank";
        this.Eq = "PL_sdk_playable_destroy_analyze_summary";
        this.EM = "PL_sdk_playable_hardware_dialog_cancel";
        this.eV = "PL_sdk_playable_hardware_dialog_setting";
        this.Dv = new HashSet(Arrays.asList(new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
        this.ySz = null;
        this.feP = "embeded_ad";
        this.HO = true;
        this.iEF = true;
        this.Xfp = false;
        this.DaZ = "";
        this.SSI = 10;
        this.hi = 10;
        this.zN = 700;
        this.aW = 0;
        this.vW = 0;
        this.by = -1;
        this.Tf = -1;
        this.JB = -1;
        this.jT = -1;
        this.Zgl = -1;
        this.sp = -1;
        this.Ayh = -1;
        this.Vf = "";
        this.Ki = "";
        this.oGK = "";
        this.qE = "";
        this.OD = 0;
        this.UYW = 0;
        this.sO = false;
        this.vNj = 0;
        this.qeX = -1;
        this.Dr = 0;
        this.SFV = 0;
        this.Zc = 0;
        this.sIi = null;
        this.UJ = false;
        this.pM = 0;
        this.lc = 0;
        this.Lv = 0;
        this.Hnc = 0;
        this.vH = 0;
        this.cW = 0;
        this.zcA = -2;
        this.mKm = 0;
        this.NGr = 0;
        this.sJ = 0;
        this.cq = new JSONObject();
        this.uiI = new HashMap();
        this.CM = new JSONObject();
        this.YOp = "";
        this.rQ = 0.0f;
        this.Zs = 0.0f;
        this.JSb = false;
        this.Io = false;
        this.Ucx = false;
        this.iek = new ArrayList();
        this.TO = true;
        this.sLi = true;
        this.bx = true;
        this.kGI = new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                try {
                    View view = (View) Da.this.Jx.get();
                    if (view != null) {
                        Da.this.vDE(view);
                    }
                } catch (Throwable th) {
                    bTR.Is("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.FfN = -1;
        this.zcA = 0;
        this.AE = is2;
        this.ZFE = webView;
        VH.Is(webView);
        Is((View) webView);
        Is(context, eq, is);
    }

    private void Ki() {
        this.sWS = new vDE(this, this.zN);
        this.VH = new Runnable() {
            public void run() {
                if (Da.this.HO) {
                    boolean unused = Da.this.HO = false;
                    Da.this.Da.removeCallbacks(Da.this.nO);
                    Da.this.Is(2, "ContainerLoadTimeOut");
                }
            }
        };
        this.nO = new Runnable() {
            public void run() {
                if (Da.this.HO) {
                    boolean unused = Da.this.HO = false;
                    boolean unused2 = Da.this.sLi = false;
                    Da.this.Da.removeCallbacks(Da.this.VH);
                    Da.this.Is(3, "JSSDKLoadTimeOut");
                }
            }
        };
        this.vZ = new Runnable() {
            public void run() {
                System.currentTimeMillis();
                if (Da.this.ZFE != null) {
                    Da.this.ZFE.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() {
                        /* renamed from: Is */
                        public void onReceiveValue(String str) {
                            if (Da.this.sWS != null) {
                                Da.this.sWS.Is(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (Da.this.eAq != null) {
                    Da.this.eAq.postDelayed(this, 500);
                }
            }
        };
        this.Bm = new Runnable() {
            public void run() {
                System.currentTimeMillis();
                Da.this.Is("playable_stuck_check_ping", new JSONObject());
                if (Da.this.eAq != null) {
                    Da.this.eAq.postDelayed(this, 500);
                }
            }
        };
        this.PLq = new Runnable() {
            public void run() {
                if (Da.this.cW <= 0) {
                    Da.this.vDE(1, "Clicking on the hot zone causes the program to freeze.");
                } else if (Da.this.cW - Da.this.vH <= ((long) Da.this.zN)) {
                    Da.this.Tf();
                    long unused = Da.this.vH = 0;
                    long unused2 = Da.this.cW = 0;
                } else {
                    Da.this.vDE(1, "Clicking on the hot zone causes the program to freeze.");
                }
            }
        };
    }

    public static /* synthetic */ int eAq(Da da) {
        int i = da.OD;
        da.OD = i + 1;
        return i;
    }

    private void oGK() {
        String str;
        if (this.CM != null && (str = this.RP) != null && !str.contains("/cid_")) {
            String optString = this.CM.optString(BidResponsedEx.KEY_CID);
            if (!TextUtils.isEmpty(optString)) {
                String host = Uri.parse(this.RP).getHost();
                if (TextUtils.isEmpty(host)) {
                    this.RP = C0810OooO0o.OooOO0O(new StringBuilder(), this.RP, "/cid_", optString);
                    return;
                }
                this.RP = this.RP.replace(host, C0810OooO0o.OooO0oo(host, "/cid_", optString));
            }
        }
    }

    private void qE() {
        Runnable runnable;
        Runnable runnable2;
        this.sWS.Is(System.currentTimeMillis());
        Handler handler = this.eAq;
        if (handler != null) {
            int i = this.zcA;
            if (i == 0 && (runnable2 = this.vZ) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.Bm) != null) {
                handler.post(runnable);
            }
            this.sWS.Is(500);
        }
    }

    public static /* synthetic */ int vZ(Da da) {
        int i = da.UYW;
        da.UYW = i + 1;
        return i;
    }

    public String Ayh() {
        return "function playable_callJS(){return \"Android call the JS method is callJS\";}";
    }

    public JSONObject Bm() {
        boolean z;
        boolean z2;
        try {
            boolean z3 = true;
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = eV.Is(this.LD, "android.permission.READ_MEDIA_IMAGES");
                z = true;
            } else {
                z2 = eV.Is(this.LD, "android.permission.READ_EXTERNAL_STORAGE");
                z = eV.Is(this.LD, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", z2);
            jSONObject.put("isHasWrite", z);
            if (!z2 || !z) {
                z3 = false;
            }
            jSONObject.put("result", z3);
            return jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public void DaZ() {
        this.UJ = true;
    }

    public JSONObject Dv() {
        return this.CM;
    }

    public void HO() {
        Is is = this.sY;
        if (is != null) {
            is.Eq();
        }
    }

    public JSONObject ID() {
        if (this.cq.isNull("width")) {
            View view = this.Jx.get();
            if (view == null) {
                return this.cq;
            }
            vDE(view);
        }
        return this.cq;
    }

    public void JB() {
        try {
            vDE vde = this.sWS;
            if (vde != null) {
                vde.Is();
            }
            Handler handler = this.eAq;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public void SSI() {
        if (this.sY != null) {
            Is is = Is.LAND_PAGE;
        }
    }

    public void Tf() {
        if (this.iEF) {
            this.sp = System.currentTimeMillis();
            if (this.AE == Is.FEED_AWEME) {
                if (this.rU && this.mKm == 3) {
                    vDE vde = this.sWS;
                    if (vde != null && vde.vDE()) {
                        qE();
                    } else if (this.sWS == null) {
                        this.sWS = new vDE(this, this.zN);
                        qE();
                    }
                }
            } else if (this.rU && this.mKm == 2) {
                vDE vde2 = this.sWS;
                if (vde2 != null && vde2.vDE()) {
                    qE();
                } else if (this.sWS == null) {
                    this.sWS = new vDE(this, this.zN);
                    qE();
                }
            }
        }
    }

    public int Vf() {
        return this.FfN;
    }

    public void Xfp() {
        this.qeX = 2;
    }

    public String YWK() {
        Is is;
        if (TextUtils.isEmpty(this.oGK) && (is = this.sY) != null) {
            this.oGK = is.Is().toString();
        }
        return this.oGK;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(16:3|4|5|(1:7)|(2:8|9)|10|(5:12|13|(1:15)|18|(1:20))|22|23|24|(4:26|27|(2:29|30)(1:31)|32)|33|34|(3:36|(1:38)|39)|40|42) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0077 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x0024 */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002e A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003a A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004a A[Catch:{ all -> 0x0077 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007f A[Catch:{ all -> 0x00a6 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Zgl() {
        /*
            r11 = this;
            boolean r0 = r11.Ucx
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r11.Ucx = r0
            r1 = 0
            r11.vW = r1
            r11.uQ = r0
            r11.jT()
            java.lang.ref.WeakReference<android.view.View> r0 = r11.Jx     // Catch:{ all -> 0x0024 }
            java.lang.Object r0 = r0.get()     // Catch:{ all -> 0x0024 }
            android.view.View r0 = (android.view.View) r0     // Catch:{ all -> 0x0024 }
            if (r0 == 0) goto L_0x0024
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()     // Catch:{ all -> 0x0024 }
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = r11.kGI     // Catch:{ all -> 0x0024 }
            r0.removeOnGlobalLayoutListener(r1)     // Catch:{ all -> 0x0024 }
        L_0x0024:
            com.bytedance.sdk.openadsdk.ySz.rJU r0 = r11.Pal     // Catch:{ all -> 0x0029 }
            r0.vDE()     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r0 = 0
            com.bytedance.sdk.openadsdk.ySz.vDE r1 = r11.sWS     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0036
            r1.Is()     // Catch:{ all -> 0x0034 }
            r11.sWS = r0     // Catch:{ all -> 0x0034 }
            goto L_0x0036
        L_0x0034:
            r1 = move-exception
            goto L_0x003e
        L_0x0036:
            android.os.Handler r1 = r11.eAq     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0041
            r1.removeCallbacksAndMessages(r0)     // Catch:{ all -> 0x0034 }
            goto L_0x0041
        L_0x003e:
            r1.toString()
        L_0x0041:
            r1 = 0
            java.lang.String r2 = r11.RP     // Catch:{ all -> 0x0077 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0077 }
            if (r2 != 0) goto L_0x0077
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x0077 }
            r2.<init>()     // Catch:{ all -> 0x0077 }
            java.lang.String r3 = "playable_all_times"
            int r4 = r11.OD     // Catch:{ all -> 0x0077 }
            r2.put(r3, r4)     // Catch:{ all -> 0x0077 }
            java.lang.String r3 = "playable_hit_times"
            int r4 = r11.UYW     // Catch:{ all -> 0x0077 }
            r2.put(r3, r4)     // Catch:{ all -> 0x0077 }
            int r3 = r11.OD     // Catch:{ all -> 0x0077 }
            java.lang.String r4 = "playable_hit_ratio"
            if (r3 <= 0) goto L_0x006f
            int r5 = r11.UYW     // Catch:{ all -> 0x0077 }
            double r5 = (double) r5     // Catch:{ all -> 0x0077 }
            double r7 = (double) r3     // Catch:{ all -> 0x0077 }
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r7 * r9
            double r5 = r5 / r7
            r2.put(r4, r5)     // Catch:{ all -> 0x0077 }
            goto L_0x0072
        L_0x006f:
            r2.put(r4, r1)     // Catch:{ all -> 0x0077 }
        L_0x0072:
            java.lang.String r3 = "PL_sdk_preload_times"
            r11.Eq((java.lang.String) r3, (org.json.JSONObject) r2)     // Catch:{ all -> 0x0077 }
        L_0x0077:
            java.lang.String r2 = r11.RP     // Catch:{ all -> 0x00a6 }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x00a6 }
            if (r2 != 0) goto L_0x00a6
            long r2 = r11.by     // Catch:{ all -> 0x00a6 }
            r4 = -1
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0095
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00a6 }
            long r6 = r11.by     // Catch:{ all -> 0x00a6 }
            long r2 = r2 - r6
            long r6 = r11.aW     // Catch:{ all -> 0x00a6 }
            long r6 = r6 + r2
            r11.aW = r6     // Catch:{ all -> 0x00a6 }
            r11.by = r4     // Catch:{ all -> 0x00a6 }
        L_0x0095:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ all -> 0x00a6 }
            r2.<init>()     // Catch:{ all -> 0x00a6 }
            java.lang.String r3 = "playable_user_play_duration"
            long r4 = r11.aW     // Catch:{ all -> 0x00a6 }
            r2.put(r3, r4)     // Catch:{ all -> 0x00a6 }
            java.lang.String r3 = "PL_sdk_user_play_duration"
            r11.Eq((java.lang.String) r3, (org.json.JSONObject) r2)     // Catch:{ all -> 0x00a6 }
        L_0x00a6:
            r11.sLi = r1
            r11.bx = r1
            android.os.Handler r1 = r11.Da
            java.lang.Runnable r2 = r11.VH
            r1.removeCallbacks(r2)
            android.os.Handler r1 = r11.Da
            java.lang.Runnable r2 = r11.nO
            r1.removeCallbacks(r2)
            android.os.Handler r1 = r11.Da
            r1.removeCallbacksAndMessages(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.ySz.Da.Zgl():void");
    }

    public void aW() {
        vDE vde;
        this.cW = System.currentTimeMillis();
        int i = this.zcA;
        if ((i == 1 || i == 2) && (vde = this.sWS) != null) {
            vde.Is(System.currentTimeMillis());
        }
    }

    public void by() {
        this.bx = false;
        this.Da.removeCallbacks(this.nO);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.JB > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.JB);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0);
            }
            Eq("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void feP() {
        Is is = this.sY;
        if (is != null) {
            is.vDE();
        }
    }

    public void hi() {
        if (this.sY != null) {
            Is is = Is.LAND_PAGE;
        }
    }

    public void iEF() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.Zgl > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.Zgl);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0);
            }
            if (this.JB > 0) {
                long currentTimeMillis = System.currentTimeMillis() - this.JB;
                this.Ayh = currentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", currentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0);
            }
            Eq("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void jT() {
        this.NGr = 0;
        this.sJ = 0;
        this.ob = 0.0f;
        this.eC = 0;
        this.tm = 0;
        this.nr = 0;
        this.wt = 0;
        this.rmy = 0;
        this.sBS = 0;
        this.zA = 0;
        this.Kc = 0;
        this.mZS = 0;
        this.iM = 0;
    }

    public JSONObject sWS() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.AE.ordinal());
            jSONObject.put("safe_area_top_height", (double) this.rQ);
            jSONObject.put("safe_area_bottom_height", (double) this.Zs);
            jSONObject.put("playable_enter_from", this.SFV);
            jSONObject.put("playable_retry_count", this.Dr);
            jSONObject.put("playable_card_session", this.Vf);
            jSONObject.put("playable_video_session", this.Ki);
            jSONObject.put("playable_network_type", YWK());
            jSONObject.put("aweme_id", this.qE);
            return jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    public int sp() {
        return (this.Tf == -1 || !this.rU) ? 1 : 2;
    }

    public Is uQ() {
        return this.sY;
    }

    public void vW() {
        int i;
        int i2 = this.zcA;
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            if (this.sLi) {
                this.Da.postDelayed(this.VH, this.SSI * 1000);
            }
            if ((this.bx && eAq(this.RP)) || (i = this.zcA) == 1 || i == 2) {
                this.Da.postDelayed(this.nO, this.hi * 1000);
            }
        }
    }

    public JSONObject ySz() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", (double) this.ob);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.eC);
            jSONObject2.put("height", this.tm);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.wt);
            jSONObject3.put("y", this.nr);
            jSONObject3.put("width", this.rmy);
            jSONObject3.put("height", this.sBS);
            jSONObject.put(d9.h.K, jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.Kc);
            jSONObject4.put("y", this.zA);
            jSONObject4.put("width", this.mZS);
            jSONObject4.put("height", this.iM);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    public void zN() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.Zgl > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.Zgl);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0);
            }
            if (this.JB > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.JB);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0);
            }
            Eq("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    private boolean eAq(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
        }
        return false;
    }

    public boolean Da() {
        return this.Sau;
    }

    public String EM() {
        return this.Zz;
    }

    public JSONObject Eq() {
        return this.qd;
    }

    public Set<String> PLq() {
        return this.Pal.Is();
    }

    public boolean VH() {
        return this.rU;
    }

    public String bTR() {
        return this.ki;
    }

    public String eV() {
        return this.cXu;
    }

    public JSONObject nO() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.HZ);
            return jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    public String rJU() {
        return this.Xr;
    }

    public JSONObject vZ() {
        try {
            boolean Is2 = eV.Is(this.LD, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", Is2);
            return jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public JSONObject Da(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            jSONObject2.put("result", eV.vDE(this.LD, "android.permission.RECORD_AUDIO"));
        } else if (optInt == 2) {
            jSONObject2.put("result", eV.vDE(this.LD, "android.permission.CAMERA"));
        } else if (optInt == 3) {
            try {
                jSONObject2.put("result", eV.Is(this.LD));
            } catch (JSONException unused) {
            }
        }
        return jSONObject2;
    }

    public Da EM(String str) {
        this.Xr = str;
        return this;
    }

    public Da Eq(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("playable_style", str);
            this.qd = jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "setPlayableStyle error", th);
        }
        return this;
    }

    public void PLq(String str) {
        this.Da.post(new Runnable() {
            public void run() {
                Da.vZ(Da.this);
            }
        });
    }

    public void VH(String str) {
        WebView webView;
        boolean z = this.mKm == -1;
        this.mKm = 2;
        if (!z) {
            this.Gj = str;
            JSONObject jSONObject = new JSONObject();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                this.jT = currentTimeMillis;
                long j = this.JB;
                jSONObject.put("playable_html_load_start_duration", j != -1 ? currentTimeMillis - j : 0);
                jSONObject.put("playable_has_show", sp());
            } catch (Throwable th) {
                bTR.Is("PlayablePlugin", "reportUrlLoadFinish error", th);
            }
            Eq("PL_sdk_html_load_finish", jSONObject);
        }
        this.sLi = false;
        this.Da.removeCallbacks(this.VH);
        try {
            if (this.zcA == 0) {
                if (this.YWK && (webView = this.ZFE) != null) {
                    this.YWK = false;
                    webView.evaluateJavascript(Ayh(), new ValueCallback<String>() {
                        public /* bridge */ /* synthetic */ void onReceiveValue(Object obj) {
                        }
                    });
                }
                Tf();
            }
        } catch (Throwable th2) {
            bTR.Is("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    public Da bTR(String str) {
        int indexOf;
        String decode;
        this.YOp = str;
        try {
            Uri parse = Uri.parse(str);
            String scheme = parse.getScheme();
            if (!"http".equalsIgnoreCase(scheme)) {
                if (!TournamentShareDialogURIBuilder.scheme.equalsIgnoreCase(scheme)) {
                    String host = parse.getHost();
                    if (!d9.h.K.equalsIgnoreCase(host)) {
                        if (host == null || !host.contains(d9.h.K)) {
                            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                                if (this.zcA == -1) {
                                    vDE(2);
                                } else {
                                    vDE(1);
                                }
                            }
                            this.RP = str;
                            return this;
                        }
                    }
                    vDE(0);
                    String queryParameter = parse.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (decode = Uri.decode(queryParameter)) != null) {
                        int indexOf2 = decode.indexOf("?");
                        str = indexOf2 != -1 ? decode.substring(0, indexOf2) : decode;
                    }
                    this.RP = str;
                    return this;
                }
            }
            vDE(0);
            if (!(str == null || (indexOf = str.indexOf("?")) == -1)) {
                str = str.substring(0, indexOf);
            }
        } catch (Throwable unused) {
        }
        this.RP = str;
        return this;
    }

    public JSONObject eAq() {
        try {
            boolean Is2 = eV.Is(this.LD, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", Is2);
            return jSONObject;
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    public Da eV(String str) {
        this.ki = str;
        return this;
    }

    public Da rJU(String str) {
        this.feP = str;
        return this;
    }

    /* access modifiers changed from: private */
    public void vDE(View view) {
        if (view != null) {
            try {
                if (this.NGr != view.getWidth() || this.sJ != view.getHeight()) {
                    this.NGr = view.getWidth();
                    this.sJ = view.getHeight();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("width", this.NGr);
                    jSONObject.put("height", this.sJ);
                    Is("resize", jSONObject);
                    this.cq = jSONObject;
                }
            } catch (Throwable th) {
                bTR.Is("PlayablePlugin", "resetViewDataJsonByView error", th);
            }
        }
    }

    public Da EM(boolean z) {
        this.HZ = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.HZ);
            Is("change_playable_click", jSONObject);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    public void eV(JSONObject jSONObject) {
        this.fbV = jSONObject;
        this.Zc++;
        JB();
        this.Da.removeCallbacks(this.PLq);
        if (this.iEF) {
            this.sp = System.currentTimeMillis();
            this.vH = System.currentTimeMillis();
            this.cW = 0;
            int i = this.zcA;
            if (i == 0) {
                WebView webView = this.ZFE;
                if (webView != null) {
                    webView.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() {
                        /* renamed from: Is */
                        public void onReceiveValue(String str) {
                            long unused = Da.this.cW = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                Is("playable_stuck_check_ping", new JSONObject());
            }
            this.Da.postDelayed(this.PLq, (long) this.zN);
        }
    }

    public void rJU(JSONObject jSONObject) {
        String str = "The material directly invokes the exception pocket mask on the client";
        if (jSONObject != null) {
            str = jSONObject.optString("error_msg", str);
        }
        vDE(2, str);
    }

    private void Is(Context context, Eq eq, Is is) {
        this.ySz = UUID.randomUUID().toString();
        this.LD = context;
        this.sY = is;
        this.yy = eq;
        nO.Is(is);
        this.Pal = new rJU(this);
        Ki();
        if (this.ZFE == null) {
            this.FfN = 4;
            this.Da.post(new Runnable() {
                public void run() {
                    Da.this.Is(5, "webview is null");
                }
            });
        }
    }

    public void nO(String str) {
        this.Da.post(new Runnable() {
            public void run() {
                Da.eAq(Da.this);
            }
        });
    }

    public Da Eq(boolean z) {
        if (this.FfN == -1 || this.rU == z) {
            return this;
        }
        this.rU = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.rU) {
                jSONObject.put("playable_background_show_type", this.lc);
            }
        } catch (JSONException unused) {
        }
        Eq(this.rU ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.Tf == -1 && this.rU) {
            this.Tf = System.currentTimeMillis();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("render_type", this.FfN == 1 ? 1 : 2);
                int i = this.FfN;
                if (i != -1) {
                    jSONObject2.put("webview_state", i);
                }
            } catch (JSONException unused2) {
            }
            Eq("PL_sdk_page_show", jSONObject2);
        }
        if (this.Tf != -1 && !this.rU && !this.JSb) {
            this.JSb = true;
        }
        if (this.rU) {
            this.by = System.currentTimeMillis();
        } else if (this.by != -1) {
            this.aW += System.currentTimeMillis() - this.by;
            this.by = -1;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("viewStatus", this.rU);
            Is(d9.g.V, jSONObject3);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "setViewable error", th);
        }
        if (this.rU) {
            Tf();
        } else {
            JB();
        }
        return this;
    }

    public void rJU(boolean z) {
        this.VN = z;
    }

    public void EM(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.sIi = jSONObject.optString("section");
        }
    }

    private String EM(String str, String str2) {
        String format = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", new Object[]{str, Uri.encode(str2)});
        this.RP = format;
        return format;
    }

    public void Da(String str) {
        this.mKm = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            this.JB = currentTimeMillis;
            long j = this.Tf;
            jSONObject.put("playable_page_show_duration", j != -1 ? currentTimeMillis - j : 0);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        Eq("PL_sdk_html_load_start", jSONObject);
        this.sLi = true;
        this.bx = true;
        if (this.TO) {
            vW();
            this.sLi = false;
            this.bx = false;
        }
        if (this.uQ) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (eV.Is(this.LD, eV.eAq)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (eV.vDE(this.LD, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eV.Is(this.LD, eV.PLq)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eV.Is(this.LD, eV.nO)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eV.Is(this.LD, eV.VH)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eV.Is(this.LD, eV.Da)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (eV.vDE(this.LD, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (eV.Is(this.LD, eV.bTR)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (eV.Is(this.LD)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                Eq("PL_sdk_hardware_detect", jSONObject2);
                this.uQ = false;
            } catch (Throwable th2) {
                bTR.Is("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    public JSONObject EM(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        if (bTR.Is() && jSONObject != null) {
            jSONObject.toString();
        }
        JSONObject Is2 = this.Pal.Is(str, jSONObject);
        if (bTR.Is()) {
            System.currentTimeMillis();
            if (Is2 != null) {
                Is2.toString();
            }
        }
        return Is2;
    }

    public Map<String, String> vDE() {
        return this.uiI;
    }

    public Da vDE(String str) {
        this.Zz = str;
        return this;
    }

    public void Is(View view) {
        if (view != null) {
            try {
                this.Jx = new WeakReference<>(view);
                vDE(view);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.kGI);
            } catch (Throwable th) {
                bTR.Is("PlayablePlugin", "setViewForScreenSize error", th);
            }
        }
    }

    public Da vDE(boolean z) {
        this.qw = z;
        return this;
    }

    public Da vDE(long j) {
        if (j <= 0) {
            this.hi = 10;
        } else {
            this.hi = j;
        }
        return this;
    }

    private void eV(String str, JSONObject jSONObject) {
        try {
            int i = this.zcA;
            if (i == 0) {
                if (this.AE != Is.LAND_PAGE && !eAq(this.RP)) {
                    oGK();
                }
                jSONObject.put("playable_url", this.RP);
            } else {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 1 || i == 2) {
                            jSONObject.put("playable_url", Eq(this.tXw, this.Tg));
                        }
                    }
                }
                jSONObject.put("playable_url", EM(this.GVh, this.mE));
            }
            jSONObject.put("playable_render_type", this.zcA);
            if (this.sY == null) {
                return;
            }
            if (this.zcA == 0 && (this.AE != Is.LAND_PAGE || eAq(this.RP))) {
                this.sY.Is(jSONObject);
            } else if (this.zcA != 0) {
                this.sY.Is(jSONObject);
            }
        } catch (JSONException unused) {
        }
    }

    public void vDE(JSONObject jSONObject) {
        if (this.sY != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception unused) {
            }
        }
    }

    public Context Is() {
        return this.LD;
    }

    public Da Is(String str, String str2) {
        this.uiI.put(str, str2);
        return this;
    }

    public void vDE(String str, String str2) {
        Bitmap Is2;
        if (!TextUtils.isEmpty(str2) && (Is2 = eV.Is(str2)) != null) {
            MediaStore.Images.Media.insertImage(this.LD.getContentResolver(), Is2, str, "");
        }
    }

    public Da Is(String str) {
        this.cXu = str;
        return this;
    }

    public Da Is(boolean z) {
        this.Sau = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.Sau);
            Is("volumeChange", jSONObject);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    public void VH(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean optBoolean = jSONObject.optBoolean("success", true);
            if (optBoolean) {
                this.mKm = 3;
                Tf();
            } else {
                this.mKm = -2;
            }
            if (!optBoolean && this.HO) {
                this.HO = false;
                this.sLi = false;
                this.bx = false;
                this.Da.removeCallbacks(this.VH);
                this.Da.removeCallbacks(this.nO);
                Is(4, "CaseRenderFail");
            }
        }
    }

    public JSONObject bTR(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int optInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            return eAq();
        }
        if (optInt == 2) {
            return vZ();
        }
        if (optInt != 3) {
            return jSONObject2;
        }
        return Bm();
    }

    public Da vDE(int i) {
        this.zcA = i;
        return this;
    }

    public void vDE(int i, String str) {
        this.qeX = i;
        if (this.fbV == null) {
            this.fbV = new JSONObject();
        }
        try {
            this.fbV.put("playable_stuck_type", i);
            this.fbV.put("playable_stuck_reason", str);
            if (this.sp > 0) {
                this.fbV.put("playable_stuck_duration", System.currentTimeMillis() - this.sp);
            } else {
                this.fbV.put("playable_stuck_duration", 0);
            }
        } catch (Throwable unused) {
        }
        Eq("PL_sdk_page_stuck", this.fbV);
        JB();
        if (this.sY != null && i == 2) {
            this.fbV = new JSONObject();
        }
    }

    public Da Is(long j) {
        if (j <= 0) {
            this.SSI = 10;
        } else {
            this.SSI = j;
        }
        return this;
    }

    public void Is(int i) {
        this.FfN = i;
    }

    public Da eV(boolean z) {
        this.TO = z;
        return this;
    }

    public void Is(JSONObject jSONObject) {
        Is is = this.sY;
        if (is != null && !is.vDE(jSONObject) && jSONObject != null) {
            String optString = jSONObject.optString("resource_base64");
            if (!TextUtils.isEmpty(optString)) {
                int optInt = jSONObject.optInt("resource_type", -1);
                String optString2 = jSONObject.optString("resource_name", "playable_media");
                if (optInt == 1) {
                    vDE(optString2, optString);
                }
            }
        }
    }

    public Da Eq(JSONObject jSONObject) {
        this.CM = jSONObject;
        return this;
    }

    private void Eq(int i, String str) {
        Is is = this.sY;
        if (is != null) {
            is.Is(i, str);
        }
    }

    public void Is(String str, JSONObject jSONObject) {
        if (bTR.Is() && jSONObject != null) {
            jSONObject.toString();
        }
        Eq eq = this.yy;
        if (eq != null) {
            eq.Is(str, jSONObject);
        }
    }

    public void vDE(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            eV(str, jSONObject);
        }
    }

    private String Eq(String str, String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(this.oS) && !TextUtils.isEmpty(this.YOp)) {
            Uri parse = Uri.parse(this.YOp);
            String host = parse.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                str4 = parse.getQueryParameter("surl");
                str3 = parse.getQueryParameter("playable_hash");
            } else {
                str4 = "";
                str3 = str4;
            }
            Uri.Builder appendQueryParameter = new Uri.Builder().scheme(parse.getScheme()).authority(host).appendQueryParameter("surl", str4);
            if (!TextUtils.isEmpty(str3)) {
                appendQueryParameter.appendQueryParameter("playable_hash", str3);
            }
            this.oS = appendQueryParameter.toString();
        }
        return this.oS;
    }

    public Da Is(float f) {
        this.ob = f;
        return this;
    }

    public void Is(int i, String str) {
        JB();
        Eq(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "reportRenderFatal error", th);
        }
        Eq("PL_sdk_global_faild", jSONObject);
    }

    public void Is(int i, String str, String str2) {
        this.mKm = -1;
        this.Gj = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
            jSONObject.put("playable_has_show", sp());
        } catch (Throwable th) {
            bTR.Is("PlayablePlugin", "onWebReceivedError error", th);
        }
        Eq("PL_sdk_html_load_error", jSONObject);
        if (this.HO) {
            this.HO = false;
            this.sLi = false;
            this.bx = false;
            this.Da.removeCallbacks(this.VH);
            this.Da.removeCallbacks(this.nO);
            Is(1, "ContainerLoadFail");
        }
    }

    public void Eq(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                if (!this.sO && this.UYW > 0) {
                    this.sO = true;
                }
                if ("PL_sdk_html_load_start".equals(str) || "PL_sdk_html_load_finish".equals(str) || "PL_sdk_html_load_error".equals(str)) {
                    jSONObject.put("usecache", this.VN ? 1 : 0);
                }
                jSONObject.put("playable_event", str);
                jSONObject.put("playable_ts", System.currentTimeMillis());
                jSONObject.put("playable_viewable", this.rU);
                jSONObject.put("playable_session_id", this.ySz);
                int i = this.zcA;
                if (i == 0) {
                    if (this.AE != Is.LAND_PAGE && !eAq(this.RP)) {
                        oGK();
                    }
                    jSONObject.put("playable_url", this.RP);
                } else {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 1 || i == 2) {
                                jSONObject.put("playable_url", Eq(this.tXw, this.Tg));
                            }
                        }
                    }
                    jSONObject.put("playable_url", EM(this.GVh, this.mE));
                }
                jSONObject.put("playable_full_url", this.YOp);
                jSONObject.put("playable_replay_count", this.vNj);
                jSONObject.put("playable_is_prerender", this.qw);
                jSONObject.put("playable_is_preload", this.sO);
                jSONObject.put("playable_render_type", this.zcA);
                jSONObject.put("playable_scenes_type", this.AE.ordinal());
                String str2 = "";
                jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.tXw) ? str2 : this.tXw);
                if (!TextUtils.isEmpty(this.Tg)) {
                    str2 = this.Tg;
                }
                jSONObject.put("playable_gecko_channel", str2);
                jSONObject.put("playable_sdk_version", "6.6.0");
                jSONObject.put("playable_minigamelite_id", this.GVh);
                jSONObject.put("playable_minigamelite_schema", this.mE);
                jSONObject.put("playable_is_debug", this.Io);
                jSONObject.put("playable_retry_count", this.Dr);
                jSONObject.put("playable_enter_from", this.SFV);
                jSONObject.put("playable_sequence", this.Zc);
                jSONObject.put("playable_current_section", this.sIi);
                jSONObject.put("is_playable_finish", this.UJ);
                jSONObject.put("playable_card_session", this.Vf);
                jSONObject.put("playable_video_session", this.Ki);
                jSONObject.put("playable_network_type", YWK());
                jSONObject.put("playable_lynx_version", this.DaZ);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ad_extra_data", jSONObject);
                jSONObject2.put("tag", this.feP);
                jSONObject2.put("nt", 4);
                jSONObject2.put("category", "umeng");
                jSONObject2.put("is_ad_event", "1");
                jSONObject2.put("refer", "playable");
                jSONObject2.put("value", this.CM.opt(BidResponsedEx.KEY_CID));
                jSONObject2.put("log_extra", this.CM.opt("log_extra"));
                int i2 = this.zcA;
                if (i2 != -1) {
                    if (i2 != -2) {
                        if (this.sY != null) {
                            List<JSONObject> list = this.iek;
                            if (list != null && !list.isEmpty()) {
                                for (JSONObject optJSONObject : this.iek) {
                                    JSONObject optJSONObject2 = optJSONObject.optJSONObject("ad_extra_data");
                                    if (optJSONObject2 != null) {
                                        optJSONObject2.put("playable_render_type", this.zcA);
                                        optJSONObject2.put("playable_url", this.RP);
                                    }
                                    this.sY.Is(optJSONObject2);
                                }
                                this.iek.clear();
                            }
                            if (this.zcA == 0 && (this.AE != Is.LAND_PAGE || eAq(this.RP))) {
                                this.sY.Is(jSONObject);
                                return;
                            } else if (this.zcA != 0) {
                                this.sY.Is(jSONObject);
                                return;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                if (this.iek == null) {
                    this.iek = new ArrayList();
                }
                this.iek.add(jSONObject2);
            } catch (Throwable th) {
                bTR.Is("PlayablePlugin", "reportEvent error", th);
            }
        }
    }

    public void Is(boolean z, String str, int i) {
        if (z) {
            this.mKm = -1;
            this.Gj = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
                jSONObject.put("playable_has_show", sp());
            } catch (Throwable th) {
                bTR.Is("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            Eq("PL_sdk_html_load_error", jSONObject);
            if (this.HO) {
                this.HO = false;
                this.sLi = false;
                this.bx = false;
                this.Da.removeCallbacks(this.VH);
                this.Da.removeCallbacks(this.nO);
                Is(1, "ContainerLoadFail");
            }
        }
    }

    private Da(Context context, int i, Eq eq, Is is) {
        this.rJU = "playable_stuck_check_ping";
        this.bTR = "playable_apply_media_permission_callback";
        this.Da = new Handler(Looper.getMainLooper());
        this.eAq = new Handler(Looper.getMainLooper());
        this.YWK = true;
        this.uQ = true;
        this.ID = true;
        this.Is = "PL_sdk_playable_global_viewable";
        this.vDE = "PL_sdk_page_screen_blank";
        this.Eq = "PL_sdk_playable_destroy_analyze_summary";
        this.EM = "PL_sdk_playable_hardware_dialog_cancel";
        this.eV = "PL_sdk_playable_hardware_dialog_setting";
        this.Dv = new HashSet(Arrays.asList(new String[]{"adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"}));
        this.ySz = null;
        this.feP = "embeded_ad";
        this.HO = true;
        this.iEF = true;
        this.Xfp = false;
        this.DaZ = "";
        this.SSI = 10;
        this.hi = 10;
        this.zN = 700;
        this.aW = 0;
        this.vW = 0;
        this.by = -1;
        this.Tf = -1;
        this.JB = -1;
        this.jT = -1;
        this.Zgl = -1;
        this.sp = -1;
        this.Ayh = -1;
        this.Vf = "";
        this.Ki = "";
        this.oGK = "";
        this.qE = "";
        this.OD = 0;
        this.UYW = 0;
        this.sO = false;
        this.vNj = 0;
        this.qeX = -1;
        this.Dr = 0;
        this.SFV = 0;
        this.Zc = 0;
        this.sIi = null;
        this.UJ = false;
        this.pM = 0;
        this.lc = 0;
        this.Lv = 0;
        this.Hnc = 0;
        this.vH = 0;
        this.cW = 0;
        this.zcA = -2;
        this.mKm = 0;
        this.NGr = 0;
        this.sJ = 0;
        this.cq = new JSONObject();
        this.uiI = new HashMap();
        this.CM = new JSONObject();
        this.YOp = "";
        this.rQ = 0.0f;
        this.Zs = 0.0f;
        this.JSb = false;
        this.Io = false;
        this.Ucx = false;
        this.iek = new ArrayList();
        this.TO = true;
        this.sLi = true;
        this.bx = true;
        this.kGI = new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                try {
                    View view = (View) Da.this.Jx.get();
                    if (view != null) {
                        Da.this.vDE(view);
                    }
                } catch (Throwable th) {
                    bTR.Is("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.FfN = -1;
        this.zcA = i;
        this.AE = Is.LAND_PAGE;
        Is(context, eq, is);
    }

    public static Da Is(Context context, @Nullable WebView webView, Eq eq, Is is) {
        if (eq == null || is == null) {
            return null;
        }
        if (webView == null) {
            return new Da(context, 0, eq, is);
        }
        return new Da(context, webView, eq, is, Is.LAND_PAGE);
    }
}
