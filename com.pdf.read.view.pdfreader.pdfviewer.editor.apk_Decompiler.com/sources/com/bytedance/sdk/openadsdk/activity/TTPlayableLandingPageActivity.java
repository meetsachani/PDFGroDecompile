package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.eAq.EM.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.EM;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.nO;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.ySz.Da;
import com.bytedance.sdk.openadsdk.ySz.Is.Is;
import com.bytedance.sdk.openadsdk.ySz.bTR;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements zN.Is, vDE, EM {
    private static final bTR.Is Ki = new bTR.Is() {
    };
    /* access modifiers changed from: private */
    public eV Ayh;
    private Context Bm;
    /* access modifiers changed from: private */
    public final zN DaZ = new zN(Looper.getMainLooper(), this);
    private vW Dv;
    int EM = -1;
    final AtomicBoolean Eq = new AtomicBoolean(false);
    private String HO;
    private vW ID;
    SSI Is;
    private final AtomicInteger JB = new AtomicInteger(0);
    private Is OD;
    private com.bytedance.sdk.openadsdk.core.eV.EM PLq;
    /* access modifiers changed from: private */
    public boolean SSI;
    private final AtomicInteger Tf = new AtomicInteger(0);
    private boolean VH = false;
    private PLq Vf;
    /* access modifiers changed from: private */
    public feP Xfp;
    private String YWK;
    private ILoader Zgl;
    private final AtomicBoolean aW = new AtomicBoolean(false);
    private boolean bTR = true;
    private final AtomicInteger by = new AtomicInteger(0);
    private com.bytedance.sdk.openadsdk.core.eV.EM eAq;
    protected com.bytedance.sdk.openadsdk.eAq.eV eV = new com.bytedance.sdk.openadsdk.eAq.eV() {
        public void Is() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && com.bytedance.sdk.openadsdk.core.model.SSI.Bm(TTPlayableLandingPageActivity.this.Xfp) && com.bytedance.sdk.openadsdk.core.model.SSI.sWS(TTPlayableLandingPageActivity.this.Xfp)) {
                TTPlayableLandingPageActivity.this.DaZ.removeMessages(2);
                TTPlayableLandingPageActivity.this.DaZ.sendMessage(TTPlayableLandingPageActivity.this.Is(1, 0));
            }
        }
    };
    /* access modifiers changed from: private */
    public String feP;
    /* access modifiers changed from: private */
    public boolean hi;
    private final String iEF = "embeded_ad";
    /* access modifiers changed from: private */
    public Da jT;
    private boolean nO = true;
    private int oGK = 1;
    private boolean qE;
    private rJU rJU;
    private nO sWS;
    /* access modifiers changed from: private */
    public boolean sp = false;
    private String uQ;
    TTAdDislikeToast vDE;
    private String vW;
    private com.bytedance.sdk.openadsdk.core.eV.EM vZ;
    private int ySz;
    private com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU zN;

    /* access modifiers changed from: private */
    public void HO() {
        DaZ.Is().vDE(this.Xfp);
    }

    private void ID() {
        TTAdDislikeToast tTAdDislikeToast = this.vDE;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private void eAq() {
        int i = uQ.EM().SSI(String.valueOf(this.Xfp.aqf())).uQ;
        if (i >= 0) {
            this.DaZ.sendEmptyMessageDelayed(1, ((long) i) * 1000);
        } else {
            Ayh.Is((View) this.PLq, 0);
        }
    }

    private void feP() {
        AnonymousClass6 r0 = new com.bytedance.sdk.openadsdk.core.vDE.Is(this, this.Xfp, "embeded_ad", this.ySz) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                feP fep = this.rJU;
                if (fep == null || fep.UJ() != 1 || z) {
                    super.Is(view, f, f2, f3, f4, sparseArray, z);
                    TTPlayableLandingPageActivity.this.HO();
                    boolean unused = TTPlayableLandingPageActivity.this.SSI = true;
                    boolean unused2 = TTPlayableLandingPageActivity.this.hi = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.feP);
                    } catch (JSONException e) {
                        ySz.Is("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.EM.Eq.vDE(TTPlayableLandingPageActivity.this.Xfp, this.bTR, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        r0.Is(this.zN);
        Is is = this.OD;
        if (is != null) {
            is.Is((com.bytedance.sdk.openadsdk.core.vDE.Is) r0);
        }
    }

    private void vZ() {
        com.bytedance.sdk.openadsdk.core.eV.EM em = this.PLq;
        if (em != null) {
            em.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.Ayh != null) {
                        TTPlayableLandingPageActivity.this.Ayh.Da();
                    }
                    TTPlayableLandingPageActivity.this.DaZ.sendMessage(TTPlayableLandingPageActivity.this.Is(4, 0));
                    TTPlayableLandingPageActivity.this.Is("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.eV.EM em2 = this.eAq;
        if (em2 != null) {
            em2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.Is();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.eV.EM em3 = this.vZ;
        if (em3 != null) {
            em3.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    boolean unused = tTPlayableLandingPageActivity.sp = !tTPlayableLandingPageActivity.sp;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.rJU(tTPlayableLandingPageActivity2.sp);
                    if (TTPlayableLandingPageActivity.this.jT != null) {
                        TTPlayableLandingPageActivity.this.jT.Is(TTPlayableLandingPageActivity.this.sp);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void ySz() {
        TTAdDislikeToast tTAdDislikeToast = this.vDE;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void Bm() {
    }

    public void Dv() {
    }

    public void EM(boolean z) {
    }

    public void Is(int i) {
    }

    public void PLq() {
    }

    public void VH() {
    }

    public void YWK() {
    }

    public void Zgl() {
    }

    public List<feP> aW() {
        return null;
    }

    public void bTR() {
    }

    public void e_() {
    }

    public void f_() {
    }

    public void onBackPressed() {
        super.onBackPressed();
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.Da();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!Bm.eV()) {
            finish();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(1024);
            getWindow().addFlags(16777216);
            uQ.vDE(this);
            Eq();
        } catch (Throwable unused) {
        }
        vDE(bundle);
        feP fep = this.Xfp;
        if (fep != null) {
            this.qE = fep.QnE();
            int YWK2 = com.bytedance.sdk.openadsdk.core.model.SSI.YWK(this.Xfp);
            if (YWK2 == 0) {
                setRequestedOrientation(14);
            } else if (YWK2 == 1) {
                setRequestedOrientation(1);
            } else if (YWK2 == 2) {
                setRequestedOrientation(0);
                this.oGK = 2;
            }
            this.Bm = this;
            try {
                setContentView(EM());
                vZ();
                eV();
                feP();
                this.OD.Is((vDE) this);
                this.OD.Is(false, (com.bytedance.sdk.openadsdk.eAq.rJU) null);
                eAq();
                Eq.Is.Is(SystemClock.elapsedRealtime() - elapsedRealtime, this.Xfp, "embeded_ad", this.Zgl, this.vW);
                Is is = this.OD;
                if (is != null) {
                    is.Is();
                }
            } catch (Throwable unused2) {
                finish();
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        DaZ.Is().Eq(this.Xfp);
        Is is = this.OD;
        if (is != null) {
            is.EM();
        }
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.Is(true);
            this.Ayh.eAq();
        }
        this.DaZ.removeCallbacksAndMessages((Object) null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.vW)) {
            Eq.Is.Is(this.Tf.get(), this.by.get(), this.Xfp);
        }
        com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.Zgl);
        rJU rju = this.rJU;
        if (rju != null) {
            JB.Is(rju.getWebView());
            this.rJU.YWK();
        }
        this.rJU = null;
        vW vWVar = this.ID;
        if (vWVar != null) {
            vWVar.eAq();
        }
        vW vWVar2 = this.Dv;
        if (vWVar2 != null) {
            vWVar2.eAq();
        }
        Da da = this.jT;
        if (da != null) {
            da.Zgl();
        }
        PLq pLq = this.Vf;
        if (pLq != null) {
            pLq.EM(true);
        }
        SSI ssi = this.Is;
        if (ssi != null) {
            ssi.vDE();
        }
    }

    public void onPause() {
        super.onPause();
        vW vWVar = this.ID;
        if (vWVar != null) {
            vWVar.vDE(false);
        }
        Da da = this.jT;
        if (da != null) {
            da.Is(true);
            this.jT.Eq(false);
        }
        Is is = this.OD;
        if (is != null) {
            is.Eq();
        }
    }

    public void onResume() {
        super.onResume();
        vW vWVar = this.ID;
        if (vWVar != null) {
            vWVar.PLq();
            rJU rju = this.rJU;
            if (rju != null) {
                this.ID.vDE(rju.getVisibility() == 0);
            }
        }
        vW vWVar2 = this.Dv;
        if (vWVar2 != null) {
            vWVar2.PLq();
        }
        Da da = this.jT;
        if (da != null) {
            da.Eq(true);
        }
        PLq pLq = this.Vf;
        if (pLq != null) {
            pLq.bTR();
        }
        if (DeviceUtils.bTR() == 0) {
            this.sp = true;
        }
        rJU(this.sp);
        Is is = this.OD;
        if (is != null) {
            is.vDE();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int Is2 = this.Xfp != null ? DaZ.Is().Is(this.Xfp) : -1;
            this.EM = Is2;
            bundle.putInt("meta_index", Is2);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        if (this.EM >= 0) {
            DaZ.Is().Eq(this.EM);
            this.EM = -1;
        }
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.nO();
        }
    }

    public void onStop() {
        super.onStop();
        eV eVVar = this.Ayh;
        if (eVVar != null) {
            eVVar.VH();
        }
        PLq pLq = this.Vf;
        if (pLq != null) {
            pLq.Da();
        }
    }

    public View sWS() {
        return null;
    }

    public void uQ() {
    }

    public void vDE(boolean z) {
    }

    private void eV() {
        if (this.Xfp.tm() == 4) {
            this.zN = com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR.Is(this.Bm, "interaction");
        }
    }

    public void Is(Bundle bundle) {
    }

    public void rJU(boolean z) {
        Drawable drawable;
        try {
            this.sp = z;
            if (z) {
                drawable = com.bytedance.sdk.openadsdk.utils.PLq.Is(this.Bm, "tt_mute_wrapper");
            } else {
                drawable = com.bytedance.sdk.openadsdk.utils.PLq.Is(this.Bm, "tt_unmute_wrapper");
            }
            this.vZ.setImageDrawable(drawable);
            Da da = this.jT;
            if (da != null) {
                da.Is(z);
            }
            Is is = this.OD;
            if (is != null) {
                is.Is(z);
            }
        } catch (Exception e) {
            ySz.Eq("TTPWPActivity", e.getMessage());
        }
    }

    private View EM() {
        com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        eq.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.OD = new Is(this.Bm, this.Xfp, this.oGK, this.sp, eq, true);
        int vDE2 = Ayh.vDE((Context) this, 5.0f);
        this.vZ = new com.bytedance.sdk.openadsdk.core.eV.EM(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Ayh.vDE((Context) this, 28.0f), Ayh.vDE((Context) this, 28.0f));
        layoutParams.rightMargin = Ayh.vDE((Context) this, 56.0f);
        layoutParams.topMargin = Ayh.vDE((Context) this, 20.0f);
        layoutParams.gravity = 8388661;
        this.vZ.setLayoutParams(layoutParams);
        this.vZ.setPadding(vDE2, vDE2, vDE2, vDE2);
        this.vZ.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        com.bytedance.sdk.openadsdk.core.eV.EM em = this.vZ;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        em.setScaleType(scaleType);
        this.vZ.setImageDrawable(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.eV.EM em2 = new com.bytedance.sdk.openadsdk.core.eV.EM(this);
        this.eAq = em2;
        em2.setPadding(vDE2, vDE2, vDE2, vDE2);
        this.eAq.setScaleType(scaleType);
        this.eAq.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        this.eAq.setImageResource(iEF.EM(uQ.Is(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Ayh.vDE((Context) this, 28.0f), Ayh.vDE((Context) this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = Ayh.vDE((Context) this, 16.0f);
        layoutParams2.topMargin = Ayh.vDE((Context) this, 20.0f);
        this.eAq.setLayoutParams(layoutParams2);
        this.PLq = new com.bytedance.sdk.openadsdk.core.eV.EM(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(Ayh.vDE((Context) this, 28.0f), Ayh.vDE((Context) this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = Ayh.vDE((Context) this, 20.0f);
        layoutParams3.leftMargin = Ayh.vDE((Context) this, 16.0f);
        this.PLq.setLayoutParams(layoutParams3);
        this.PLq.setPadding(vDE2, vDE2, vDE2, vDE2);
        this.PLq.setScaleType(ImageView.ScaleType.FIT_XY);
        this.PLq.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
        this.PLq.setImageDrawable(iEF.Eq(this, "tt_white_lefterbackicon_titlebar"));
        this.PLq.setVisibility(0);
        eq.addView(this.vZ);
        eq.addView(this.eAq);
        eq.addView(this.PLq);
        return eq;
    }

    public void Eq() {
        Ayh.Is((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (!TTPlayableLandingPageActivity.this.isFinishing()) {
                            TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() {
                                public void run() {
                                    Ayh.Is((Activity) TTPlayableLandingPageActivity.this);
                                }
                            }, 2500);
                        }
                    } catch (Exception e) {
                        ySz.Eq("TTPWPActivity", e.getMessage());
                    }
                }
            }
        });
    }

    public void Is(String str, JSONObject jSONObject) {
    }

    private void vDE(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                this.feP = intent.getStringExtra("url");
                this.ySz = intent.getIntExtra("source", -1);
                this.SSI = intent.getBooleanExtra("ad_pending_download", false);
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.Xfp = com.bytedance.sdk.openadsdk.core.vDE.Is(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        ySz.Is("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.YWK = intent.getStringExtra("adid");
                this.uQ = intent.getStringExtra("log_extra");
                this.vW = intent.getStringExtra("gecko_id");
                this.HO = intent.getStringExtra("web_title");
            } else {
                feP Is2 = DaZ.Is().Is(DaZ.Is(intent));
                this.Xfp = Is2;
                if (Is2 != null) {
                    this.feP = Is2.bTR();
                    this.ySz = this.Xfp.VH();
                    this.SSI = this.Xfp.PLq();
                    this.YWK = this.Xfp.GVh();
                    this.uQ = this.Xfp.TO();
                    this.vW = this.Xfp.kGI();
                    this.HO = this.Xfp.qw();
                }
            }
        }
        if (bundle != null) {
            try {
                feP Is3 = DaZ.Is().Is(bundle.getInt("meta_index", -1));
                this.Xfp = Is3;
                if (Is3 != null) {
                    this.YWK = Is3.GVh();
                    this.uQ = this.Xfp.TO();
                    this.vW = this.Xfp.kGI();
                    this.HO = this.Xfp.qw();
                    this.feP = this.Xfp.bTR();
                    this.ySz = this.Xfp.VH();
                    this.SSI = this.Xfp.PLq();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.Xfp == null) {
            finish();
            return;
        }
        try {
            this.sp = uQ.EM().YWK(this.Xfp.yy().getCodeId());
        } catch (Throwable th) {
            ySz.Eq("TTPWPActivity", th.getMessage());
        }
    }

    public void Is(boolean z) {
    }

    public void eV(boolean z) {
        com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU rju;
        this.SSI = true;
        this.hi = z;
        if (!z) {
            try {
                Toast.makeText(this.Bm, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (this.hi && (rju = this.zN) != null) {
            rju.Eq(this.Xfp);
        }
    }

    public boolean Is(long j, boolean z) {
        return false;
    }

    /* access modifiers changed from: private */
    public Message Is(int i, int i2) {
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i;
        if (i == 3) {
            obtain.arg2 = i2;
        }
        return obtain;
    }

    public void rJU() {
        HO();
    }

    /* access modifiers changed from: private */
    public void Is(String str) {
        com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), this.Xfp, "embeded_ad", str);
    }

    public void Is(Message message) {
        int i = message.what;
        if (i == 1) {
            Ayh.Is((View) this.PLq, 0);
        } else if (i == 2) {
            nO nOVar = this.sWS;
            if (nOVar == null || !nOVar.EM()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("remove_loading_page_type", message.arg1);
                    int i2 = message.arg2;
                    if (i2 != 0) {
                        jSONObject.put("remove_loading_page_reason", i2);
                    }
                    jSONObject.put("playable_url", this.feP);
                    nO nOVar2 = this.sWS;
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, nOVar2 != null ? nOVar2.getDisplayDuration() : 0);
                } catch (JSONException e) {
                    ySz.Is("TTPWPActivity", "handleMsg json error", e);
                }
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.Xfp, "embeded_ad", "remove_loading_page", jSONObject);
                this.DaZ.removeMessages(2);
                nO nOVar3 = this.sWS;
                if (nOVar3 != null) {
                    nOVar3.Eq();
                }
            }
        }
    }

    public void Is() {
        if (this.Xfp != null && !isFinishing()) {
            if (this.Eq.get()) {
                ID();
                return;
            }
            if (this.Is == null) {
                vDE();
            }
            this.Is.Is(new SSI.Is() {
                public void Is() {
                }

                public void Is(int i, String str) {
                    if (!TTPlayableLandingPageActivity.this.Eq.get() && !TextUtils.isEmpty(str)) {
                        TTPlayableLandingPageActivity.this.Eq.set(true);
                        TTPlayableLandingPageActivity.this.ySz();
                    }
                }
            });
            SSI ssi = this.Is;
            if (ssi != null) {
                ssi.Is();
            }
        }
    }

    public void vDE() {
        feP fep = this.Xfp;
        if (fep != null) {
            this.Is = new com.bytedance.sdk.openadsdk.Eq.Eq(this, fep.TO(), this.Xfp.bx(), "", this.Xfp);
        }
        if (this.vDE == null) {
            this.vDE = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(16908290)).addView(this.vDE);
        }
    }
}
