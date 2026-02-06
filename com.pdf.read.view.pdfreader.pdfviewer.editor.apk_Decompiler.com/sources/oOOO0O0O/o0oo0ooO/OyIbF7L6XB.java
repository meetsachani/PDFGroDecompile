package oOOO0O0O.o0OO0Ooo;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.FiveAdCustomLayoutEventListener;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.l;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOOOo.OooO00o;

public final class OyIbF7L6XB extends FrameLayout implements FiveAdInterface {
    public static final String o000 = OyIbF7L6XB.class.toString();
    public final Context o0000OO;
    public String o0000OO0 = null;
    public final OooO o0000OOO;
    public final C4017HISPj7KHQ7 o0000OOo;
    public final C3982OooO0o0 o0000Oo;
    public final eyd3OXAZgV o0000Oo0;
    public final R7N8DF4OVS o0000OoO;
    public FiveAdState o0000o;
    public final FrameLayout o0000o0;
    public final Wja3o2vx62 o0000o0O;
    public final Object o0000o0o = new Object();
    public HISPj7KHQ7 o0000oO0;
    public final BsUTWEAMAI o0000oOO;
    public final OooOO0 o0000oOo;
    public final int o0000oo0;
    public boolean o0000ooO = false;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(Context context, OooO oooO, DxDJysLV5r dxDJysLV5r, int i) {
        super(context);
        Context context2 = context;
        OooO oooO2 = oooO;
        this.o0000OOO = oooO2;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOo = hISPj7KHQ7;
        this.o0000OO = context2;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        this.o0000Oo0 = dxDJysLV5r2.eyd3OXAZgV.HISPj7KHQ7;
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(oooO2.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000OoO = r7n8df4ovs;
        FrameLayout frameLayout = new FrameLayout(context);
        this.o0000o0 = frameLayout;
        Wja3o2vx62 wja3o2vx62 = oooO2.HISPj7KHQ7;
        this.o0000o0O = wja3o2vx62;
        this.o0000o = FiveAdState.LOADED;
        this.o0000oOO = null;
        OooOO0 oooOO0 = new OooOO0(this, 0);
        this.o0000oOo = oooOO0;
        this.o0000oO0 = new HISPj7KHQ7(context2, oooO2, frameLayout, oooO0o0, r7n8df4ovs, dxDJysLV5r2, wja3o2vx62, hISPj7KHQ7);
        this.o0000oo0 = i;
        addView(frameLayout);
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO0);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO0);
    }

    @Nullable
    private HISPj7KHQ7 getAdController() {
        HISPj7KHQ7 hISPj7KHQ7;
        synchronized (this.o0000o0o) {
            hISPj7KHQ7 = this.o0000oO0;
        }
        return hISPj7KHQ7;
    }

    @Nullable
    private C3993Wja3o2vx62 getCustomLayoutConfig() {
        OooO00o oooO00o;
        HISPj7KHQ7 adController = getAdController();
        if (adController == null || (oooO00o = adController.eyd3OXAZgV) == null) {
            return null;
        }
        return oooO00o.getCustomLayoutConfig();
    }

    @Nullable
    private DxDJysLV5r getLoadedContext() {
        HISPj7KHQ7 adController = getAdController();
        if (adController != null) {
            return adController.OooO0OO;
        }
        return null;
    }

    public final void enableSound(boolean z) {
        this.o0000OoO.BsUTWEAMAI(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.HISPj7KHQ7.OooO0o;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getAdvertiserName() {
        /*
            r1 = this;
            oOOO0O0O.o0OO.DxDJysLV5r r0 = r1.getLoadedContext()
            if (r0 == 0) goto L_0x000d
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r0 = r0.HISPj7KHQ7
            java.lang.String r0 = r0.OooO0o
            if (r0 == 0) goto L_0x000d
            return r0
        L_0x000d:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0Ooo.OyIbF7L6XB.getAdvertiserName():java.lang.String");
    }

    @NonNull
    public CreativeType getCreativeType() {
        HISPj7KHQ7 adController = getAdController();
        return adController != null ? adController.OooO0OO.HISPj7KHQ7.HISPj7KHQ7 : CreativeType.NOT_LOADED;
    }

    @Nullable
    public String getFiveAdTag() {
        return this.o0000OO0;
    }

    public int getLogicalHeight() {
        if (this.o0000ooO) {
            return getHeight();
        }
        C3993Wja3o2vx62 customLayoutConfig = getCustomLayoutConfig();
        if (getState() != FiveAdState.LOADED || customLayoutConfig == null) {
            return 0;
        }
        return (this.o0000oo0 * customLayoutConfig.Wja3o2vx62) / customLayoutConfig.HISPj7KHQ7;
    }

    public int getLogicalWidth() {
        return this.o0000ooO ? getWidth() : this.o0000oo0;
    }

    @NonNull
    public String getSlotId() {
        return this.o0000Oo0.Wja3o2vx62;
    }

    @NonNull
    @Deprecated
    public FiveAdState getState() {
        FiveAdState fiveAdState;
        synchronized (this.o0000o0o) {
            fiveAdState = this.o0000o;
        }
        return fiveAdState;
    }

    public final boolean isSoundEnabled() {
        return this.o0000OoO.DxDJysLV5r().HISPj7KHQ7();
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o0000ooO = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x007c A[Catch:{ all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007d A[Catch:{ all -> 0x0022 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r9, int r10) {
        /*
            r8 = this;
            int r0 = r8.o0000oo0
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 <= 0) goto L_0x0025
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r2)     // Catch:{ all -> 0x0022 }
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r3 = r8.getCustomLayoutConfig()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r4 = r8.getState()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r5 = com.five_corp.ad.FiveAdState.LOADED     // Catch:{ all -> 0x0022 }
            if (r4 != r5) goto L_0x006a
            if (r3 != 0) goto L_0x001a
            goto L_0x006a
        L_0x001a:
            int r1 = r3.Wja3o2vx62     // Catch:{ all -> 0x0022 }
            int r0 = r0 * r1
            int r1 = r3.HISPj7KHQ7     // Catch:{ all -> 0x0022 }
            int r1 = r0 / r1
            goto L_0x006a
        L_0x0022:
            r0 = move-exception
            goto L_0x009f
        L_0x0025:
            int r0 = android.view.View.MeasureSpec.getMode(r9)     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x004a
            int r0 = android.view.View.MeasureSpec.getSize(r10)     // Catch:{ all -> 0x0022 }
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r3 = r8.getCustomLayoutConfig()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r4 = r8.getState()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r5 = com.five_corp.ad.FiveAdState.LOADED     // Catch:{ all -> 0x0022 }
            if (r4 != r5) goto L_0x0045
            if (r3 != 0) goto L_0x003e
            goto L_0x0045
        L_0x003e:
            int r1 = r3.HISPj7KHQ7     // Catch:{ all -> 0x0022 }
            int r0 = r0 * r1
            int r1 = r3.Wja3o2vx62     // Catch:{ all -> 0x0022 }
            int r1 = r0 / r1
        L_0x0045:
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)     // Catch:{ all -> 0x0022 }
            goto L_0x006e
        L_0x004a:
            int r0 = android.view.View.MeasureSpec.getMode(r10)     // Catch:{ all -> 0x0022 }
            if (r0 != 0) goto L_0x006e
            int r0 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0022 }
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r3 = r8.getCustomLayoutConfig()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r4 = r8.getState()     // Catch:{ all -> 0x0022 }
            com.five_corp.ad.FiveAdState r5 = com.five_corp.ad.FiveAdState.LOADED     // Catch:{ all -> 0x0022 }
            if (r4 != r5) goto L_0x006a
            if (r3 != 0) goto L_0x0063
            goto L_0x006a
        L_0x0063:
            int r1 = r3.Wja3o2vx62     // Catch:{ all -> 0x0022 }
            int r0 = r0 * r1
            int r1 = r3.HISPj7KHQ7     // Catch:{ all -> 0x0022 }
            int r1 = r0 / r1
        L_0x006a:
            int r10 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)     // Catch:{ all -> 0x0022 }
        L_0x006e:
            int r0 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0022 }
            int r1 = android.view.View.MeasureSpec.getSize(r10)     // Catch:{ all -> 0x0022 }
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r2 = r8.getCustomLayoutConfig()     // Catch:{ all -> 0x0022 }
            if (r2 != 0) goto L_0x007d
            goto L_0x00ae
        L_0x007d:
            int r3 = r2.HISPj7KHQ7     // Catch:{ all -> 0x0022 }
            int r4 = r3 * r1
            int r2 = r2.Wja3o2vx62     // Catch:{ all -> 0x0022 }
            int r5 = r2 * r0
            android.widget.FrameLayout r6 = r8.o0000o0     // Catch:{ all -> 0x0022 }
            r7 = 17
            if (r4 >= r5) goto L_0x0095
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams     // Catch:{ all -> 0x0022 }
            int r4 = r4 / r2
            r0.<init>(r4, r1, r7)     // Catch:{ all -> 0x0022 }
            r6.setLayoutParams(r0)     // Catch:{ all -> 0x0022 }
            goto L_0x00ae
        L_0x0095:
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams     // Catch:{ all -> 0x0022 }
            int r5 = r5 / r3
            r1.<init>(r0, r5, r7)     // Catch:{ all -> 0x0022 }
            r6.setLayoutParams(r1)     // Catch:{ all -> 0x0022 }
            goto L_0x00ae
        L_0x009f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r2 = 6
            r1.<init>((int) r2, (java.lang.String) r0)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r0 = r8.o0000o0O
            r0.eyd3OXAZgV(r1)
        L_0x00ae:
            super.onMeasure(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0Ooo.OyIbF7L6XB.onMeasure(int, int):void");
    }

    public void setEventListener(@NonNull FiveAdCustomLayoutEventListener fiveAdCustomLayoutEventListener) {
        oOOO0O0O.o0OO0o00.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.o0OO0o00.Wja3o2vx62(fiveAdCustomLayoutEventListener, this, 0);
        C3982OooO0o0 oooO0o0 = this.o0000Oo;
        oooO0o0.DxDJysLV5r.set(wja3o2vx62);
        oooO0o0.R7N8DF4OVS.set(l.a(fiveAdCustomLayoutEventListener, this));
    }

    public void setFiveAdTag(@NonNull String str) {
        this.o0000OO0 = str;
    }

    public void setLoadListener(@NonNull FiveAdLoadListener fiveAdLoadListener) {
        this.o0000Oo.Wja3o2vx62.set(fiveAdLoadListener);
    }

    @Deprecated
    public void setViewEventListener(@NonNull FiveAdViewEventListener fiveAdViewEventListener) {
        this.o0000Oo.eyd3OXAZgV.set(fiveAdViewEventListener);
    }

    public OyIbF7L6XB(Context context, String str, int i) {
        super(context);
        OooO Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62();
        this.o0000OOO = Wja3o2vx62;
        C4017HISPj7KHQ7 hISPj7KHQ7 = new C4017HISPj7KHQ7();
        this.o0000OOo = hISPj7KHQ7;
        this.o0000OO = context;
        this.o0000Oo0 = Wja3o2vx62.BsUTWEAMAI.HISPj7KHQ7(str);
        C3982OooO0o0 oooO0o0 = new C3982OooO0o0(this, hISPj7KHQ7);
        this.o0000Oo = oooO0o0;
        oooO0o0.HISPj7KHQ7();
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(Wja3o2vx62.OyIbF7L6XB.HISPj7KHQ7());
        this.o0000OoO = r7n8df4ovs;
        FrameLayout frameLayout = new FrameLayout(context);
        this.o0000o0 = frameLayout;
        Wja3o2vx62 wja3o2vx62 = Wja3o2vx62.HISPj7KHQ7;
        this.o0000o0O = wja3o2vx62;
        this.o0000o = FiveAdState.NOT_LOADED;
        this.o0000oOO = new BsUTWEAMAI(r7n8df4ovs, wja3o2vx62, hISPj7KHQ7);
        OooOO0 oooOO0 = new OooOO0(this, 0);
        this.o0000oOo = oooOO0;
        this.o0000oO0 = null;
        this.o0000oo0 = i;
        addView(frameLayout);
        hISPj7KHQ7.SJowARcXwM.OooOOo0(oooOO0);
        hISPj7KHQ7.OyIbF7L6XB.OooOOo0(oooOO0);
    }
}
