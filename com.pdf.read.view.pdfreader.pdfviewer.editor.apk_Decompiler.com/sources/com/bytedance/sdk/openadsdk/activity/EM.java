package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.OooOOO;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.activity.vDE;
import com.bytedance.sdk.openadsdk.component.reward.Is.eAq;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.model.HO;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.Xfp;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.google.firebase.messaging.Constants;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00OoO.C2432OooooO0;
import oOOO0O0O.o00OoO.C2448o00o0O;
import oOOO0O0O.o0O0OOoo.eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;
import org.json.JSONObject;

public class EM extends Eq implements Handler.Callback {
    /* access modifiers changed from: private */
    public boolean Ayh;
    /* access modifiers changed from: private */
    public final boolean Bm;
    private final TopLayoutDislike2 Da;
    private int DaZ;
    private Message Dr;
    /* access modifiers changed from: private */
    public boolean Dv;
    /* access modifiers changed from: private */
    public boolean HO;
    private final ArrayList<Message> ID = new ArrayList<>();
    /* access modifiers changed from: private */
    public boolean JB;
    private boolean Ki;
    private long OD;
    private final boolean PLq;
    /* access modifiers changed from: private */
    public rJU SFV;
    /* access modifiers changed from: private */
    public boolean SSI;
    private eV Tf;
    /* access modifiers changed from: private */
    public boolean UJ;
    private long UYW;
    /* access modifiers changed from: private */
    public final Handler VH = new Handler(Looper.getMainLooper(), this);
    /* access modifiers changed from: private */
    public FrameLayout Vf;
    private boolean Xfp;
    /* access modifiers changed from: private */
    public final HashSet<Integer> YWK = new HashSet<>();
    private boolean Zc;
    /* access modifiers changed from: private */
    public int Zgl;
    /* access modifiers changed from: private */
    public Da aW;
    /* access modifiers changed from: private */
    public final LinearLayoutManager bTR;
    private int by;
    /* access modifiers changed from: private */
    public final AtomicBoolean eAq = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final RecyclerView eV;
    private int feP = 3;
    /* access modifiers changed from: private */
    public boolean hi;
    /* access modifiers changed from: private */
    public int iEF;
    private HO.Is jT;
    private boolean lc;
    private final FrameLayout nO;
    /* access modifiers changed from: private */
    public JSONObject oGK;
    private long pM;
    private JSONObject qE;
    private boolean qeX;
    /* access modifiers changed from: private */
    public final Is rJU;
    /* access modifiers changed from: private */
    public View sIi;
    private boolean sO;
    /* access modifiers changed from: private */
    public final boolean sWS;
    private JSONObject sp;
    private final PAGLogoView uQ;
    /* access modifiers changed from: private */
    public boolean vNj;
    private vDE.eV vW = new vDE.eV(1, (com.bytedance.sdk.openadsdk.component.reward.Is.Is) null);
    private final HashSet<String> vZ = new HashSet<>();
    private int ySz = 5;
    /* access modifiers changed from: private */
    public int zN = -1;

    public static class Eq extends eV {
        private final TextView Is;

        public Eq(@NonNull View view) {
            super(view);
            Da da = new Da(view.getContext());
            this.Is = da;
            da.setTextColor(Color.parseColor("#99FFFFFF"));
            da.setTextSize(14.0f);
            da.setGravity(17);
            da.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(da, new FrameLayout.LayoutParams(-1, -2));
        }

        public void Is(EM em, C0068EM em2, int i) {
            this.Is.setText(em2.Eq);
        }
    }

    public static abstract class eV extends C0372OooOO0o {
        public eV(@NonNull View view) {
            super(view);
        }

        public abstract void Is(EM em, C0068EM em2, int i);
    }

    public static abstract class rJU implements Runnable {
        private long EM;
        private long Eq;
        private final Handler Is = new Handler(Looper.getMainLooper());
        private final long vDE;

        public rJU(long j) {
            this.vDE = j;
        }

        public void EM() {
            this.Is.removeCallbacks(this);
        }

        public void Eq() {
            long j = this.vDE - this.EM;
            if (j >= 0) {
                this.Is.removeCallbacks(this);
                this.Is.postDelayed(this, j);
                this.Eq = SystemClock.elapsedRealtime();
            }
        }

        public abstract void Is();

        public void eV() {
            this.Is.postDelayed(this, this.vDE);
            this.Eq = SystemClock.elapsedRealtime();
        }

        public void run() {
            Is();
        }

        public void vDE() {
            this.Is.removeCallbacks(this);
            this.EM = (SystemClock.elapsedRealtime() - this.Eq) + this.EM;
        }
    }

    public static class vDE extends eV {
        /* access modifiers changed from: private */
        public Da Eq;
        private final Is Is;
        private final com.bytedance.sdk.openadsdk.component.reward.view.vDE vDE;

        public vDE(Is is, @NonNull View view) {
            super(view);
            this.Is = is;
            this.vDE = (com.bytedance.sdk.openadsdk.component.reward.view.vDE) view;
        }

        public void vDE() {
            Da da = this.Eq;
            if (da != null) {
                da.ySz();
                this.Eq = null;
                this.vDE.Is();
            }
        }

        public Da Is() {
            return this.Eq;
        }

        /* JADX WARNING: type inference failed for: r7v0, types: [com.bytedance.sdk.openadsdk.activity.Da] */
        /* JADX WARNING: type inference failed for: r0v11, types: [com.bytedance.sdk.openadsdk.activity.rJU] */
        /* JADX WARNING: type inference failed for: r0v12, types: [com.bytedance.sdk.openadsdk.activity.bTR] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void Is(com.bytedance.sdk.openadsdk.activity.EM r9, com.bytedance.sdk.openadsdk.activity.EM.C0068EM r10, int r11) {
            /*
                r8 = this;
                int r3 = r8.getBindingAdapterPosition()
                com.bytedance.sdk.openadsdk.activity.Da r0 = r8.Eq
                if (r0 != 0) goto L_0x008b
                com.bytedance.sdk.openadsdk.core.model.feP r10 = r10.vDE
                com.bytedance.sdk.openadsdk.activity.vDE r6 = r9.EM
                boolean r0 = r10.hD()
                if (r0 == 0) goto L_0x001d
                com.bytedance.sdk.openadsdk.activity.bTR r7 = new com.bytedance.sdk.openadsdk.activity.bTR
                r5 = 0
                r0 = r7
                r1 = r6
                r2 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                goto L_0x0027
            L_0x001d:
                com.bytedance.sdk.openadsdk.activity.rJU r7 = new com.bytedance.sdk.openadsdk.activity.rJU
                r5 = 0
                r0 = r7
                r1 = r6
                r2 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5)
            L_0x0027:
                r8.Eq = r7
                com.bytedance.sdk.openadsdk.activity.vDE$eV r11 = new com.bytedance.sdk.openadsdk.activity.vDE$eV
                r0 = 1
                r1 = 0
                r11.<init>(r0, r1)
                boolean r0 = r9.hi
                r11.EM = r0
                com.bytedance.sdk.openadsdk.activity.Da r0 = r8.Eq
                android.app.Activity r1 = r6.eV()
                r0.vDE(r1, r11)
                com.bytedance.sdk.openadsdk.activity.EM$Is r11 = r8.Is
                com.bytedance.sdk.openadsdk.activity.Da r0 = r8.Eq
                r11.Is((com.bytedance.sdk.openadsdk.activity.Da) r0)
                com.bytedance.sdk.openadsdk.activity.Da r11 = r8.Eq
                com.bytedance.sdk.openadsdk.component.reward.view.VH r11 = r11.Is()
                if (r11 != 0) goto L_0x004f
                return
            L_0x004f:
                android.view.ViewParent r0 = r11.getParent()
                boolean r1 = r0 instanceof android.view.ViewGroup
                if (r1 == 0) goto L_0x005c
                android.view.ViewGroup r0 = (android.view.ViewGroup) r0
                r0.removeView(r11)
            L_0x005c:
                boolean r9 = r9.Bm
                if (r9 != 0) goto L_0x0079
                float r9 = r10.WAp()
                r10 = 0
                int r10 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
                if (r10 <= 0) goto L_0x0071
                com.bytedance.sdk.openadsdk.component.reward.view.vDE r10 = r8.vDE
                r10.setWidthAndHeightRatio(r9)
                goto L_0x0079
            L_0x0071:
                com.bytedance.sdk.openadsdk.component.reward.view.vDE r9 = r8.vDE
                r10 = 1061997773(0x3f4ccccd, float:0.8)
                r9.setWidthOrHeightInParentRatio(r10)
            L_0x0079:
                com.bytedance.sdk.openadsdk.component.reward.view.vDE r9 = r8.vDE
                android.widget.FrameLayout$LayoutParams r10 = new android.widget.FrameLayout$LayoutParams
                r0 = -1
                r10.<init>(r0, r0)
                r9.Is(r11, r10)
                com.bytedance.sdk.openadsdk.component.reward.view.vDE r9 = r8.vDE
                com.bytedance.sdk.openadsdk.activity.Da r10 = r8.Eq
                r9.setScene(r10)
            L_0x008b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.EM.vDE.Is(com.bytedance.sdk.openadsdk.activity.EM, com.bytedance.sdk.openadsdk.activity.EM$EM, int):void");
        }
    }

    public EM(Activity activity, final feP fep, final vDE vde) {
        super(activity, fep, vde);
        HO YWK2;
        boolean z = fep.SFV() == 44;
        this.Bm = z;
        boolean hD = fep.hD();
        this.PLq = hD;
        this.sWS = eAq.Is(activity, fep) == 1;
        AnonymousClass1 r5 = new com.bytedance.sdk.openadsdk.core.eV.Eq(activity) {
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                JSONObject unused = EM.this.oGK = null;
                return super.dispatchTouchEvent(motionEvent);
            }
        };
        this.nO = r5;
        if (Build.VERSION.SDK_INT >= 35) {
            r5.setFitsSystemWindows(true);
        }
        activity.setContentView(r5);
        com.bytedance.sdk.openadsdk.core.model.Is vDE2 = fep.vDE();
        if (!(vDE2 == null || (YWK2 = vDE2.YWK()) == null)) {
            this.JB = YWK2.sWS();
            this.jT = YWK2.rJU();
            this.by = Math.max(0, YWK2.VH());
            this.SSI = YWK2.Bm();
            this.Xfp = YWK2.PLq();
            this.iEF = YWK2.Da();
            this.sp = YWK2.eAq();
            this.HO = YWK2.nO();
            this.Dv = YWK2.Is();
            this.Ayh = this.iEF > 0;
            this.ySz = YWK2.EM();
            this.feP = YWK2.eV();
            this.oGK = YWK2.vDE();
            this.qE = YWK2.Eq();
            if (!this.Xfp) {
                this.JB = false;
            }
        }
        if (hD) {
            int Hnc = fep.Hnc();
            this.DaZ = (int) ((1.0f - (((float) Math.max(0, Math.min(100, Hnc < 0 ? uQ.EM().SSI(String.valueOf(fep.aqf())).rJU : Hnc))) / 100.0f)) * ((float) this.by));
        }
        RecyclerView recyclerView = new RecyclerView(activity);
        this.eV = recyclerView;
        HO.Is is = this.jT;
        if (is != null) {
            int Eq2 = is.Eq();
            int EM = this.jT.EM();
            if (Eq2 > 0 || EM > 0) {
                recyclerView.setPadding(Ayh.vDE((Context) activity, (float) Eq2), 0, Ayh.vDE((Context) activity, (float) EM), 0);
            }
            int vDE3 = this.jT.vDE();
            int Is2 = this.jT.Is();
            int eV2 = this.jT.eV();
            if (vDE3 > 0 || eV2 > 0 || Is2 > 0) {
                final int vDE4 = Ayh.vDE((Context) activity, (float) vDE3);
                final int vDE5 = Ayh.vDE((Context) activity, (float) Is2);
                final int vDE6 = Ayh.vDE((Context) activity, (float) eV2);
                recyclerView.addItemDecoration(new C2432OooooO0() {
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull C2448o00o0O o00o0o) {
                        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                        int itemCount = recyclerView.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = vDE4;
                        } else {
                            rect.top = vDE6 / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = vDE5;
                        } else {
                            rect.bottom = vDE6 / 2;
                        }
                    }
                });
            }
        }
        r5.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity);
        this.Da = topLayoutDislike2;
        r5.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(fep);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean YWK3 = uQ.EM().YWK(String.valueOf(fep.aqf()));
        this.hi = YWK3;
        topLayoutDislike2.setSoundMute(YWK3);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.vDE() {
            public void EM(View view) {
            }

            public void Eq(View view) {
                vde.EM();
            }

            public void Is(View view) {
                feP fep = fep;
                com.bytedance.sdk.openadsdk.EM.Eq.Is("skip", fep, fep.Eq(), (Map<String, Object>) null);
                EM.this.Xfp();
            }

            public void vDE(View view) {
                if (EM.this.aW != null) {
                    EM.this.aW.c_();
                }
            }

            public void Is(View view, String str) {
                if (EM.this.aW != null) {
                    EM.this.aW.Is(str);
                    EM em = EM.this;
                    boolean unused = em.hi = !em.hi;
                }
            }
        });
        AnonymousClass13 r13 = new LinearLayoutManager(activity, 1, false) {
            public void calculateExtraLayoutSpace(@NonNull C2448o00o0O o00o0o, @NonNull int[] iArr) {
                super.calculateExtraLayoutSpace(o00o0o, iArr);
                int height = EM.this.eV.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.bTR = r13;
        recyclerView.setLayoutManager(r13);
        Is is2 = new Is(this, fep.Mu());
        this.rJU = is2;
        recyclerView.setAdapter(is2);
        if (!this.Ayh && !this.HO) {
            is2.Is(iEF.Is((Context) activity, "tt_list_end_tip"));
        }
        if (z) {
            new OooOOO().attachToRecyclerView(recyclerView);
        } else if (this.Xfp) {
            new com.bytedance.sdk.openadsdk.component.reward.view.Is().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            private int EM;
            private int Eq = -1;
            private final Rect vDE = new Rect();

            private void Is() {
                int EM2;
                View findViewByPosition;
                if (EM.this.Dv && (EM2 = EM.this.rJU.EM()) != 0) {
                    int findFirstVisibleItemPosition = EM.this.bTR.findFirstVisibleItemPosition();
                    int findLastVisibleItemPosition = EM.this.bTR.findLastVisibleItemPosition();
                    if (findLastVisibleItemPosition % EM2 > this.Eq) {
                        for (int i = findFirstVisibleItemPosition; i <= findLastVisibleItemPosition; i++) {
                            int i2 = i % EM2;
                            if (i2 > this.Eq) {
                                if ((i == findFirstVisibleItemPosition || i == findLastVisibleItemPosition) && (findViewByPosition = EM.this.bTR.findViewByPosition(i)) != null) {
                                    this.vDE.setEmpty();
                                    findViewByPosition.getGlobalVisibleRect(this.vDE);
                                    int height = findViewByPosition.getHeight();
                                    if (height > 0) {
                                        if ((((float) this.vDE.height()) * 1.0f) / ((float) height) < 0.5f) {
                                        }
                                    }
                                }
                                C0372OooOO0o findViewHolderForAdapterPosition = EM.this.eV.findViewHolderForAdapterPosition(i);
                                if (findViewHolderForAdapterPosition instanceof vDE) {
                                    ((vDE) findViewHolderForAdapterPosition).Eq.vW();
                                }
                                if (i2 > this.Eq) {
                                    this.Eq = i2;
                                }
                            }
                        }
                    }
                }
            }

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                int findFirstCompletelyVisibleItemPosition = EM.this.bTR.findFirstCompletelyVisibleItemPosition();
                EM.this.bTR.findFirstVisibleItemPosition();
                int findLastVisibleItemPosition = EM.this.bTR.findLastVisibleItemPosition();
                if (findFirstCompletelyVisibleItemPosition >= 0) {
                    if (i == 0 && findFirstCompletelyVisibleItemPosition != EM.this.zN) {
                        boolean z = true;
                        boolean z2 = findFirstCompletelyVisibleItemPosition == EM.this.Zgl;
                        EM em = EM.this;
                        if (!em.JB || !z2) {
                            z = false;
                        }
                        em.Is(findFirstCompletelyVisibleItemPosition, z);
                        if (EM.this.JB && !z2 && EM.this.SSI) {
                            boolean unused = EM.this.JB = false;
                        }
                        if (EM.this.SFV != null) {
                            EM.this.SFV.EM();
                            rJU unused2 = EM.this.SFV = null;
                        }
                    }
                    if (i == 0) {
                        int unused3 = EM.this.Zgl = -1;
                    }
                    if (EM.this.Ayh && EM.this.iEF > 0 && findLastVisibleItemPosition >= EM.this.rJU.Is() - EM.this.iEF) {
                        EM.this.feP();
                    }
                }
            }

            public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (i2 != 0) {
                    Is();
                    int findLastVisibleItemPosition = EM.this.bTR.findLastVisibleItemPosition();
                    if (i2 > 0 && EM.this.Ayh && EM.this.iEF > 0 && findLastVisibleItemPosition >= EM.this.rJU.Is() - EM.this.iEF) {
                        EM.this.feP();
                    }
                    if (this.EM != findLastVisibleItemPosition) {
                        this.EM = findLastVisibleItemPosition;
                        if (!EM.this.YWK.isEmpty() && EM.this.YWK.contains(Integer.valueOf(findLastVisibleItemPosition))) {
                            EM.this.YWK.remove(Integer.valueOf(findLastVisibleItemPosition));
                            C0372OooOO0o findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(findLastVisibleItemPosition);
                            if (findViewHolderForAdapterPosition instanceof vDE) {
                                vDE vde = (vDE) findViewHolderForAdapterPosition;
                                vde.Eq.eV(true);
                                vde.Eq.Tf();
                            }
                        } else if (EM.this.vNj) {
                            boolean unused = EM.this.vNj = false;
                            C0372OooOO0o findViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(findLastVisibleItemPosition);
                            if (findViewHolderForAdapterPosition2 instanceof vDE) {
                                vDE vde2 = (vDE) findViewHolderForAdapterPosition2;
                                if (vde2.Eq instanceof Is) {
                                    vde2.Eq.eV(true);
                                    ((Is) vde2.Eq).by();
                                }
                            }
                        }
                    }
                }
            }
        });
        vW();
        final int ySz2 = ySz();
        recyclerView.post(new Runnable() {
            public void run() {
                EM.this.Is(ySz2, true);
            }
        });
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity, fep);
        this.uQ = createPAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = Ayh.vDE((Context) activity, 16.0f);
        r5.addView(createPAGLogoViewByMaterial, layoutParams);
        createPAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Context context = view.getContext();
                feP fep = fep;
                TTWebsiteActivity.Is(context, fep, fep.Eq());
            }
        });
    }

    private void JB() {
        if (this.lc) {
            this.pM = System.currentTimeMillis();
        }
        this.VH.removeMessages(1);
        rJU rju = this.SFV;
        if (rju != null) {
            rju.vDE();
        }
    }

    private void SSI() {
        Da da;
        if (this.PLq && !this.EM.vZ() && (da = this.aW) != null) {
            da.sO();
        }
    }

    private void Tf() {
        if (this.pM != 0) {
            Da da = this.aW;
            if (da != null && SSI.vDE(da.VH)) {
                int currentTimeMillis = this.by - ((int) ((System.currentTimeMillis() - this.pM) / 1000));
                this.by = currentTimeMillis;
                if (currentTimeMillis < 0) {
                    this.by = 0;
                }
            }
            this.pM = 0;
        }
        if (this.by >= 0) {
            this.VH.removeMessages(1);
            this.VH.sendEmptyMessage(1);
        }
        rJU rju = this.SFV;
        if (rju != null) {
            rju.Eq();
        }
    }

    private void aW() {
        if (this.Vf == null && this.oGK != null && !this.UJ) {
            this.Ki = true;
            this.Vf = new com.bytedance.sdk.openadsdk.core.eV.Eq(this.Is) {
                public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    EM.this.VH.removeMessages(4);
                    EM.this.VH.sendEmptyMessage(4);
                    return super.dispatchTouchEvent(motionEvent);
                }
            };
            View view = this.sIi;
            if (view != null && view.getParent() == null) {
                this.Vf.addView(this.sIi, new FrameLayout.LayoutParams(-1, -1));
            }
            this.nO.addView(this.Vf, new FrameLayout.LayoutParams(-1, -1));
            this.VH.sendEmptyMessageDelayed(4, ((long) this.feP) * 1000);
            Da da = this.aW;
            if (da instanceof Is) {
                ((Is) da).JB();
            }
            JB();
        }
    }

    private boolean by() {
        FrameLayout frameLayout = this.Vf;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    private void hi() {
        if (!this.Ki && this.oGK != null) {
            this.VH.removeMessages(3);
            this.VH.sendEmptyMessageDelayed(3, ((long) this.ySz) * 1000);
        }
    }

    private void vW() {
        HO YWK2;
        com.bytedance.sdk.openadsdk.core.model.Is vDE2 = this.vDE.vDE();
        if (vDE2 != null && (YWK2 = vDE2.YWK()) != null && !TextUtils.isEmpty(YWK2.bTR())) {
            this.Tf = new eV(this.EM, this.vDE, -1, 1, false, false, true);
        }
    }

    private void zN() {
        if (this.oGK != null) {
            new com.bytedance.sdk.openadsdk.core.nO.VH.Is(this.Is).Is(this.oGK, com.bytedance.sdk.openadsdk.core.Da.Is.vDE.vDE(), this.qE, new com.bytedance.sdk.openadsdk.core.nO.bTR.EM() {
                public void Is(int i, String str) {
                    boolean unused = EM.this.UJ = true;
                }

                public void Is(com.bytedance.adsdk.ugeno.vDE.Eq<View> eq) {
                    View PLq = eq.PLq();
                    ViewGroup viewGroup = (ViewGroup) PLq.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(PLq);
                    }
                    View unused = EM.this.sIi = PLq;
                    if (EM.this.Vf != null) {
                        EM.this.Vf.addView(PLq, new FrameLayout.LayoutParams(-1, -1));
                    }
                }
            });
        }
    }

    public boolean handleMessage(@NonNull Message message) {
        if (this.qeX) {
            this.ID.add(this.VH.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i = message.what;
        if (i == 1) {
            int i2 = this.by;
            if (i2 > 0) {
                if (i2 <= this.DaZ) {
                    SSI();
                }
                TopLayoutDislike2 topLayoutDislike2 = this.Da;
                StringBuilder sb = new StringBuilder();
                int i3 = this.by;
                this.by = i3 - 1;
                sb.append(i3);
                sb.append("s");
                topLayoutDislike2.setSkipText(sb.toString());
                if (this.by >= 0) {
                    this.VH.removeMessages(message.what);
                    this.VH.sendEmptyMessageDelayed(message.what, 1000);
                }
            } else {
                SSI();
                if (eV()) {
                    this.Da.showSkipButton();
                } else {
                    this.Da.showCloseButton();
                }
            }
        } else if (i == 3) {
            aW();
        } else if (i == 4) {
            DaZ();
        }
        return false;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.Eq vZ() {
        return null;
    }

    private void DaZ() {
        FrameLayout frameLayout = this.Vf;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.Vf);
            }
            this.Vf = null;
            Da da = this.aW;
            if (da instanceof Is) {
                ((Is) da).jT();
            }
            Tf();
            Message message = this.Dr;
            if (message != null) {
                handleMessage(message);
                this.Dr = null;
            }
        }
    }

    /* access modifiers changed from: private */
    public void HO() {
        if (!this.Ayh) {
            if (this.HO) {
                ySz();
            } else {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        EM.this.rJU.Is(iEF.Is(uQ.Is(), "tt_list_end_tip"));
                    }
                });
            }
        }
    }

    /* access modifiers changed from: private */
    public void Xfp() {
        eV eVVar = this.Tf;
        if (eVVar == null || !eVVar.by()) {
            this.EM.EM();
            return;
        }
        vDE((Da) this.Tf);
        this.nO.removeView(this.eV);
        this.Da.setVisibility(8);
        this.uQ.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void feP() {
        if (this.eAq.compareAndSet(false, true)) {
            AdSlot yy = this.vDE.yy();
            Xfp xfp = new Xfp();
            xfp.rJU = true;
            if (!(this.vDE.RP() == null && this.vDE.YOp() == null)) {
                xfp.VH = 2;
            }
            xfp.bTR = this.sp;
            this.rJU.Is(iEF.Is((Context) this.Is, "tt_loading_more"));
            uQ.Eq().Is(yy, xfp, this.vDE.sYD(), new ySz.Is() {
                public void Is(int i, String str) {
                    boolean unused = EM.this.Ayh = false;
                    EM.this.iEF();
                }

                public void Is(com.bytedance.sdk.openadsdk.core.model.Is is, com.bytedance.sdk.openadsdk.core.model.Eq eq) {
                    boolean unused = EM.this.Ayh = false;
                    if (is.eV() == null || is.eV().isEmpty()) {
                        eq.Is(-3);
                        com.bytedance.sdk.openadsdk.core.model.Eq.Is(eq);
                        EM.this.iEF();
                        return;
                    }
                    EM.this.Is(is);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void iEF() {
        jT.Is((Runnable) new Runnable() {
            public void run() {
                EM.this.eAq.set(false);
                if (EM.this.HO) {
                    EM.this.rJU.Is("");
                    EM.this.HO();
                    return;
                }
                EM.this.rJU.Is(iEF.Is(uQ.Is(), "tt_list_end_tip"));
            }
        });
    }

    private int ySz() {
        if (!this.HO || this.rJU.Eq() || this.eAq.get() || this.Ayh) {
            return 0;
        }
        int Is2 = Is(this.zN, this.rJU.EM(), 1073741823);
        this.rJU.Is(this.zN, Is2);
        if (this.zN < 0) {
            this.eV.scrollToPosition(Is2);
        } else {
            this.zN = Is2;
        }
        return Is2;
    }

    /* renamed from: Dv */
    public Is Bm() {
        C0372OooOO0o findViewHolderForAdapterPosition = this.eV.findViewHolderForAdapterPosition(this.zN + 1);
        if (!(findViewHolderForAdapterPosition instanceof vDE)) {
            return null;
        }
        Da Is2 = ((vDE) findViewHolderForAdapterPosition).Is();
        if (Is2 instanceof Is) {
            return (Is) Is2;
        }
        return null;
    }

    public void ID() {
        super.ID();
        this.lc = true;
    }

    public int PLq() {
        return this.vZ.size();
    }

    public int VH() {
        return this.by;
    }

    public List<feP> YWK() {
        return this.rJU.eV();
    }

    public Da eAq() {
        return this.aW;
    }

    public boolean rJU() {
        return this.hi;
    }

    public void uQ() {
        if (!this.sO) {
            this.sO = true;
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.UYW;
            long currentTimeMillis = System.currentTimeMillis();
            feP fep = this.vDE;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(currentTimeMillis, fep, fep.Eq(), "first_ad_loaded", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.activity.EM$EM  reason: collision with other inner class name */
    public static class C0068EM {
        public String Eq;
        public int Is = 0;
        public feP vDE;

        public C0068EM(feP fep) {
            this.vDE = fep;
        }

        public C0068EM(String str) {
            this.Eq = str;
        }
    }

    /* access modifiers changed from: private */
    public void Eq(Da da) {
        Da da2 = this.aW;
        if (da == da2) {
            if (this.JB) {
                if (this.zN < this.rJU.Is() - 1) {
                    int i = this.zN + 1;
                    this.Zgl = i;
                    if (this.Bm) {
                        this.eV.smoothScrollToPosition(i);
                    } else {
                        Is(i);
                    }
                } else {
                    this.Zgl = 0;
                    this.eV.scrollToPosition(0);
                    this.eV.post(new Runnable() {
                        public void run() {
                            EM em = EM.this;
                            em.Is(em.Zgl, true);
                        }
                    });
                }
            } else if (this.Zc) {
                da2.Eq();
            } else {
                da2.sp();
            }
            this.SFV = null;
            this.Zc = false;
        }
    }

    private void vDE(Da da) {
        Iterator<Da> it2 = this.rJU.vDE().iterator();
        while (it2.hasNext()) {
            Da next = it2.next();
            if (next != da) {
                next.Is(this.aW, da, this.vW);
            }
        }
        eV eVVar = this.Tf;
        if (!(eVVar == null || eVVar == da)) {
            eVVar.Is(this.aW, da, this.vW);
        }
        Da da2 = this.aW;
        this.aW = da;
        if (da2 != null) {
            da2.vZ = false;
            da2.vZ();
            da2.EM();
        }
        da.vZ = true;
        da.vDE(this.EM.eV(), new vDE.eV(1, (com.bytedance.sdk.openadsdk.component.reward.Is.Is) null));
        VH Is2 = da.Is();
        if (Is2.getVisibility() != 0) {
            Is2.setVisibility(0);
        }
        if (Is2.getParent() == null) {
            this.nO.addView(Is2, new FrameLayout.LayoutParams(-1, -1));
        }
        this.EM.vDE(da);
        if (da.d_() != this.hi) {
            da.Is("card_sync");
        }
    }

    public void EM() {
        super.EM();
        Da da = this.aW;
        if (da != null) {
            da.qE();
        }
        eV eVVar = this.Tf;
        if (eVVar != null) {
            eVVar.ySz();
        }
        Iterator<Da> it2 = this.rJU.vDE().iterator();
        while (it2.hasNext()) {
            it2.next().ySz();
        }
        this.VH.removeCallbacksAndMessages((Object) null);
        rJU rju = this.SFV;
        if (rju != null) {
            rju.EM();
            this.SFV = null;
        }
        Da da2 = this.aW;
        if (da2 != null && !da2.Xfp() && !this.vDE.ij()) {
            Bm.vDE().post(new vDE.Eq(this.vDE));
        }
    }

    public boolean eV() {
        return this.Tf != null;
    }

    public static class Is extends OooO0OO {
        private boolean EM;
        private final EM Eq;
        private final ArrayList<C0068EM> Is = new ArrayList<>();
        private boolean eV;
        private final ArrayList<Da> vDE = new ArrayList<>();

        public Is(EM em, List<feP> list) {
            this.Eq = em;
            for (int i = 0; i < list.size(); i++) {
                feP fep = list.get(i);
                this.Is.add(new C0068EM(fep));
                if (i != 0) {
                    fep.vb();
                }
            }
        }

        public int EM() {
            return this.EM ? this.Is.size() - 1 : this.Is.size();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
            r3 = (com.bytedance.sdk.openadsdk.activity.EM.vDE) r3;
         */
        /* renamed from: Eq */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onViewRecycled(@androidx.annotation.NonNull com.bytedance.sdk.openadsdk.activity.EM.eV r3) {
            /*
                r2 = this;
                super.onViewRecycled(r3)
                boolean r0 = r3 instanceof com.bytedance.sdk.openadsdk.activity.EM.vDE
                if (r0 == 0) goto L_0x0017
                com.bytedance.sdk.openadsdk.activity.EM$vDE r3 = (com.bytedance.sdk.openadsdk.activity.EM.vDE) r3
                com.bytedance.sdk.openadsdk.activity.Da r0 = r3.Eq
                if (r0 == 0) goto L_0x0017
                java.util.ArrayList<com.bytedance.sdk.openadsdk.activity.Da> r1 = r2.vDE
                r1.remove(r0)
                r3.vDE()
            L_0x0017:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.EM.Is.onViewRecycled(com.bytedance.sdk.openadsdk.activity.EM$eV):void");
        }

        @NonNull
        /* renamed from: Is */
        public eV onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            if (i == -1) {
                com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(viewGroup.getContext());
                eq.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new Eq(eq);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.vDE vde = new com.bytedance.sdk.openadsdk.component.reward.view.vDE(viewGroup.getContext(), this.Eq.sWS, this.Eq.Bm, Ayh.vDE(viewGroup.getContext(), 10.0f));
            vde.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new vDE(this, vde);
        }

        public List<feP> eV() {
            ArrayList arrayList = new ArrayList();
            Iterator<C0068EM> it2 = this.Is.iterator();
            while (it2.hasNext()) {
                C0068EM next = it2.next();
                if (next.Is == 0) {
                    arrayList.add(next.vDE);
                }
            }
            return arrayList;
        }

        public int getItemCount() {
            if (this.eV) {
                return Integer.MAX_VALUE;
            }
            return this.Is.size();
        }

        public int getItemViewType(int i) {
            return this.Is.get(i % this.Is.size()).Is == 0 ? 1 : -1;
        }

        /* renamed from: vDE */
        public void onViewDetachedFromWindow(@NonNull eV eVVar) {
            Da Is2;
            super.onViewDetachedFromWindow(eVVar);
            if ((eVVar instanceof vDE) && (Is2 = ((vDE) eVVar).Eq) != null) {
                Is2.hi().iEF.qE();
            }
        }

        public ArrayList<Da> vDE() {
            return this.vDE;
        }

        public boolean Eq() {
            return this.eV;
        }

        /* renamed from: Is */
        public void onBindViewHolder(@NonNull eV eVVar, int i) {
            if (i >= this.Is.size()) {
                i %= this.Is.size();
            }
            eVVar.Is(this.Eq, this.Is.get(i), i);
        }

        /* renamed from: Is */
        public void onViewAttachedToWindow(@NonNull eV eVVar) {
            super.onViewAttachedToWindow(eVVar);
        }

        public int Is() {
            int itemCount = getItemCount();
            return this.EM ? itemCount - 1 : itemCount;
        }

        public void Is(String str) {
            int size = this.Is.size();
            C0068EM em = size > 0 ? this.Is.get(size - 1) : null;
            boolean z = !TextUtils.isEmpty(str);
            if (em == null || em.Is != 1) {
                if (z) {
                    this.Is.add(new C0068EM(str));
                    notifyItemInserted(size);
                    this.EM = true;
                }
            } else if (z) {
                em.Eq = str;
                notifyItemChanged(size - 1);
            } else {
                this.Is.remove(em);
                notifyItemRemoved(size - 1);
                this.EM = false;
            }
        }

        public void Is(Da da) {
            this.vDE.add(da);
        }

        public void Is(List<feP> list) {
            int size = this.Is.size();
            if (this.EM) {
                size--;
            }
            for (int i = 0; i < list.size(); i++) {
                feP fep = list.get(i);
                this.Is.add(size + i, new C0068EM(fep));
                fep.vb();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void Is(int i, int i2) {
            if (!this.eV) {
                this.eV = true;
                if (i < 0) {
                    i = 0;
                }
                int size = this.Is.size();
                notifyItemRangeInserted(size, (Integer.MAX_VALUE - i2) - (size - i));
                notifyItemRangeInserted(0, i2 - i);
            }
        }
    }

    private static int Is(int i, int i2, int i3) {
        int i4 = 0;
        if (i < 0) {
            i = 0;
        }
        while (i4 < i2) {
            int i5 = i3 + i4;
            if (i5 % i2 != i) {
                i5 = i3 - i4;
                if (i5 % i2 != i) {
                    i4++;
                }
            }
            return i5;
        }
        return i3;
    }

    public void Is(Bundle bundle) {
        super.Is(bundle);
        zN();
    }

    /* access modifiers changed from: private */
    public void Is(final com.bytedance.sdk.openadsdk.core.model.Is is) {
        HO YWK2 = is.YWK();
        if (YWK2 != null) {
            this.sp = YWK2.eAq();
            this.Ayh = YWK2.vZ();
        }
        if (!this.Bm) {
            for (feP next : is.eV()) {
                if (next.Zs() != null && feP.eV(next)) {
                    com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(next.sEn())).eyd3OXAZgV(), next);
                    Is2.Is("material_meta", next);
                    Is2.Is("ad_slot", next.yy());
                    com.bytedance.sdk.openadsdk.core.eAq.eV.Is.Is(Is2, new eyd3OXAZgV() {
                        public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i) {
                        }

                        public void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq, int i, String str) {
                        }
                    });
                }
            }
        }
        jT.Is((Runnable) new Runnable() {
            public void run() {
                EM.this.eAq.set(false);
                EM.this.rJU.Is("");
                EM.this.rJU.Is(is.eV());
                EM.this.HO();
            }
        });
    }

    public void Eq() {
        super.Eq();
        boolean z = true;
        this.qeX = true;
        Da da = this.aW;
        if (da != null) {
            da.vZ();
        }
        JB();
        if (this.SFV == null) {
            z = false;
        }
        this.Zc = z;
        this.VH.removeMessages(3);
    }

    public void vDE() {
        super.vDE();
        this.qeX = false;
        this.lc = false;
        Da da = this.aW;
        if (da != null && !this.Zc) {
            da.Eq();
        }
        if (this.UYW == 0) {
            this.UYW = SystemClock.elapsedRealtime();
        }
        Tf();
        hi();
        Iterator<Message> it2 = this.ID.iterator();
        while (it2.hasNext()) {
            handleMessage(it2.next());
        }
        this.ID.clear();
    }

    /* access modifiers changed from: private */
    public void Is(int i, boolean z) {
        int i2;
        C0372OooOO0o findViewHolderForAdapterPosition = this.eV.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition != null && (findViewHolderForAdapterPosition instanceof vDE) && (i2 = this.zN) != i) {
            Is(i2, i, z);
            this.zN = i;
            this.OD = SystemClock.elapsedRealtime();
            Da Is2 = ((vDE) findViewHolderForAdapterPosition).Is();
            vDE(Is2);
            this.vZ.add(Is2.VH.Vf());
            if (this.Ayh && this.iEF > 0 && this.zN >= this.rJU.Is() - this.iEF) {
                feP();
            }
            Is Dv2 = Bm();
            if (Dv2 != null) {
                if (!this.Bm && this.bTR.findLastVisibleItemPosition() >= this.zN + 1) {
                    Dv2.eV(true);
                }
                this.YWK.add(Integer.valueOf(this.zN + 1));
                Dv2.by();
                this.vNj = false;
                return;
            }
            this.vNj = true;
        }
    }

    public void vDE(Da da, int i) {
        Da da2 = this.aW;
        if (da == da2) {
            if (i == 2) {
                JB();
            } else if (i == 1) {
                if (by()) {
                    Da da3 = this.aW;
                    if (da3 instanceof Is) {
                        ((Is) da3).JB();
                        return;
                    }
                    return;
                }
                Tf();
            } else if (i == 3 || i == 4) {
                try {
                    da2.hi().iEF.vW();
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ySz.Eq("CardsLayoutManager", th);
                }
            }
        }
    }

    private void Is(int i, int i2, boolean z) {
        int i3 = i;
        int i4 = i2;
        if (i3 >= 0 && i4 >= 0 && i3 != i4) {
            final String str = z ? "auto_down" : i4 > i3 ? "down" : "up";
            final long elapsedRealtime = (SystemClock.elapsedRealtime() - this.OD) / 1000;
            List<feP> eV2 = this.rJU.eV();
            int size = i3 % eV2.size();
            int size2 = i4 % eV2.size();
            feP fep = eV2.get(size);
            final int i5 = size;
            final int i6 = size2;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(System.currentTimeMillis(), fep, fep.Eq(), "slide", (com.bytedance.sdk.openadsdk.sWS.Eq.Is) new com.bytedance.sdk.openadsdk.sWS.Eq.Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(Constants.MessagePayloadKeys.FROM, i5 + 1);
                        jSONObject3.put("to", i6 + 1);
                        jSONObject3.put("direction", str);
                        jSONObject3.put("click_user_remaining", elapsedRealtime);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject.put("ad_extra_data", jSONObject2);
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    public void Is(Activity activity) {
        super.Is(activity);
        Ayh.Is(activity);
    }

    public void Is(final Da da, Da da2, vDE.eV eVVar) {
        long j;
        if (da == this.aW) {
            if (da.zN() || SSI.vDE(da.VH)) {
                j = 500;
            } else {
                com.bytedance.sdk.openadsdk.core.model.iEF Gep = da.VH.Gep();
                j = Gep != null ? ((long) Gep.Is()) * 1000 : 0;
            }
            rJU rju = this.SFV;
            if (rju != null) {
                rju.EM();
            }
            AnonymousClass6 r2 = new rJU(Math.max(500, j)) {
                public void Is() {
                    EM.this.Eq(da);
                }
            };
            this.SFV = r2;
            r2.eV();
        }
    }

    private void Is(int i) {
        C0372OooOO0o findViewHolderForAdapterPosition;
        int findFirstVisibleItemPosition = this.bTR.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = this.bTR.findLastVisibleItemPosition();
        if (i < findFirstVisibleItemPosition) {
            this.eV.smoothScrollToPosition(i);
        } else if (i <= findLastVisibleItemPosition) {
            int i2 = i - findFirstVisibleItemPosition;
            int childCount = this.eV.getChildCount();
            if (i2 > 0 && i2 < childCount && (findViewHolderForAdapterPosition = this.eV.findViewHolderForAdapterPosition(i - 1)) != null) {
                this.eV.smoothScrollBy(0, findViewHolderForAdapterPosition.itemView.getBottom());
            }
        } else {
            this.eV.smoothScrollToPosition(this.Zgl);
        }
    }

    public void Is(boolean z) {
        super.Is(z);
        Da da = this.aW;
        if (da != null) {
            da.Eq(z);
        }
    }

    public boolean Is(Da da, int i) {
        eV eVVar = this.Tf;
        return eVVar != null && eVVar == da;
    }

    public void Is(View view) {
        super.Is(view);
        if (view.getParent() == null) {
            view.setVisibility(4);
            this.nO.addView(view, 0);
        }
    }

    public void Is(Map<String, Object> map, Da da, float f, float f2) {
        Object obj = map.get("pag_json_data");
        if (obj == null) {
            obj = new JSONObject();
        }
        if (obj instanceof JSONObject) {
            try {
                VH Is2 = da.Is();
                ((JSONObject) obj).put("width", Is2.getWidth());
                ((JSONObject) obj).put("height", Is2.getHeight());
                int i = da.PLq;
                int i2 = 0;
                ((JSONObject) obj).put("click_feed_top", i == this.bTR.findFirstVisibleItemPosition() ? 1 : 0);
                JSONObject jSONObject = (JSONObject) obj;
                if (i == this.rJU.EM()) {
                    i2 = 1;
                }
                jSONObject.put("click_on_final", i2);
                ((JSONObject) obj).put("click_countdown_remaining", this.by);
                ((JSONObject) obj).put("click_user_remaining", i == this.zN ? (SystemClock.elapsedRealtime() - this.OD) / 1000 : 0);
                map.put("pag_json_data", obj.toString());
            } catch (Exception unused) {
            }
        }
    }
}
