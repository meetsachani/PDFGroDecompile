package oOOO0O0O.o0OOOOo;

import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.movie.a;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.io.File;
import java.util.Map;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.OooOOOO;
import oOOO0O0O.o00O000.Oooo000;
import oOOO0O0O.o00O00oO.C2023OooOO0O;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7;
import oOOO0O0O.o0OO0o0.C3976R7N8DF4OVS;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7;
import oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI;
import oOOO0O0O.o0OO0ooo.C4010R7N8DF4OVS;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0OOO0oO.C4018HISPj7KHQ7;
import oOOO0O0O.o0OOOO00.SJowARcXwM;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOOo.OooO0oo  reason: case insensitive filesystem */
public final class C4030OooO0oo extends C4029OooO0oO implements a {
    public final R7N8DF4OVS o0000o;
    public final Object o0000o0O = new Object();
    public int o0000o0o;
    public boolean o0000oO0 = true;
    public boolean o0000oOO = false;
    public final C3976R7N8DF4OVS o0000oOo;
    public final C3976R7N8DF4OVS o0000oo0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4030OooO0oo(Context context, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7, C4017HISPj7KHQ7 hISPj7KHQ72) {
        super(context, dxDJysLV5r, hISPj7KHQ7, hISPj7KHQ72);
        R7N8DF4OVS r7n8df4ovs;
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        System.identityHashCode(this);
        C4018HISPj7KHQ7 hISPj7KHQ73 = this.o0000OOO;
        C4010R7N8DF4OVS r7n8df4ovs2 = dxDJysLV5r2.R7N8DF4OVS;
        C3975HISPj7KHQ7 hISPj7KHQ74 = dxDJysLV5r2.HISPj7KHQ7;
        C4007BsUTWEAMAI bsUTWEAMAI = (C4007BsUTWEAMAI) r7n8df4ovs2.HISPj7KHQ7.get(hISPj7KHQ74.OyIbF7L6XB);
        TextureView textureView = new TextureView(context);
        SJowARcXwM sJowARcXwM = new SJowARcXwM(context, this, hISPj7KHQ73, dxDJysLV5r2.cWbN6pumKk, hISPj7KHQ74.OooO0O0, textureView, hISPj7KHQ72);
        int ordinal = dxDJysLV5r2.SJowARcXwM.ordinal();
        if (ordinal == 1) {
            String str = hISPj7KHQ74.OyIbF7L6XB.HISPj7KHQ7;
            int i = C1881OooOoo.cWbN6pumKk;
            OooOOOO oooOOOO = new OooOOOO();
            oooOOOO.cWbN6pumKk(str);
            r7n8df4ovs = new R7N8DF4OVS(new SJowARcXwM(context, textureView, sJowARcXwM, oooOOOO.HISPj7KHQ7(), hISPj7KHQ74.R7N8DF4OVS), this);
        } else if (ordinal == 2) {
            R7N8DF4OVS r7n8df4ovs3 = bsUTWEAMAI.eyd3OXAZgV;
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) r7n8df4ovs3.o0000OO;
            wja3o2vx62.getClass();
            String absolutePath = new File((File) wja3o2vx62.o0000OO, (String) r7n8df4ovs3.o0000OOO).getAbsolutePath();
            int i2 = C1881OooOoo.cWbN6pumKk;
            OooOOOO oooOOOO2 = new OooOOOO();
            oooOOOO2.cWbN6pumKk(absolutePath);
            r7n8df4ovs = new R7N8DF4OVS(new SJowARcXwM(context, textureView, sJowARcXwM, oooOOOO2.HISPj7KHQ7(), hISPj7KHQ74.R7N8DF4OVS), this);
        } else {
            throw new RuntimeException("Unreachable only for compiler.");
        }
        this.o0000o = r7n8df4ovs;
        this.o0000o0o = 2;
        Oooo000 oooo000 = hISPj7KHQ74.OooOOoo;
        if (oooo000 != null && oooo000.o0000OO0 == 2) {
            C3976R7N8DF4OVS r7n8df4ovs4 = new C3976R7N8DF4OVS(getContext());
            this.o0000oOo = r7n8df4ovs4;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 48;
            r7n8df4ovs4.setLayoutParams(layoutParams);
            r7n8df4ovs4.setGravity(17);
            r7n8df4ovs4.setTextColor(-16777216);
            r7n8df4ovs4.setAutoSizeTextTypeWithDefaults(1);
            addView(r7n8df4ovs4);
            C3976R7N8DF4OVS r7n8df4ovs5 = new C3976R7N8DF4OVS(getContext());
            this.o0000oo0 = r7n8df4ovs5;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 80;
            r7n8df4ovs5.setLayoutParams(layoutParams2);
            r7n8df4ovs5.setGravity(17);
            r7n8df4ovs4.setTextColor(-16777216);
            r7n8df4ovs5.setAutoSizeTextTypeWithDefaults(1);
            addView(r7n8df4ovs5);
        }
    }

    public final void BsUTWEAMAI() {
        R7N8DF4OVS r7n8df4ovs = this.o0000o;
        ((Handler) r7n8df4ovs.o0000OOO).post(new oOOO0O0O.o0OOOO00.HISPj7KHQ7(3, r7n8df4ovs));
    }

    public final void DxDJysLV5r() {
        R7N8DF4OVS r7n8df4ovs = this.o0000o;
        ((Handler) r7n8df4ovs.o0000OOO).post(new oOOO0O0O.o0OOOO00.HISPj7KHQ7(6, r7n8df4ovs));
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0OO0oO0.HISPj7KHQ7 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            oOOO0O0O.o0OO.DxDJysLV5r r2 = r0.o0000OO
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r2 = r2.HISPj7KHQ7
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r2 = r2.OooOOO0
            boolean r2 = r1.Wja3o2vx62(r2)
            r3 = 1
            if (r2 == 0) goto L_0x0017
            boolean r2 = r0.o0000oOO
            if (r2 != 0) goto L_0x0017
            r2 = r3
            goto L_0x0018
        L_0x0017:
            r2 = 0
        L_0x0018:
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r4 = r0.o0000o
            r5 = 3
            if (r2 != 0) goto L_0x002f
            int r6 = r0.o0000o0o
            if (r6 != r5) goto L_0x002f
            java.lang.Object r2 = r4.o0000OOO
            android.os.Handler r2 = (android.os.Handler) r2
            oOOO0O0O.o0OOOO00.HISPj7KHQ7 r6 = new oOOO0O0O.o0OOOO00.HISPj7KHQ7
            r7 = 4
            r6.<init>(r7, r4)
            r2.post(r6)
            goto L_0x0043
        L_0x002f:
            if (r2 == 0) goto L_0x0043
            int r2 = r0.o0000o0o
            r6 = 4
            if (r2 != r6) goto L_0x0043
            java.lang.Object r2 = r4.o0000OOO
            android.os.Handler r2 = (android.os.Handler) r2
            oOOO0O0O.o0OOOO00.HISPj7KHQ7 r6 = new oOOO0O0O.o0OOOO00.HISPj7KHQ7
            r7 = 0
            r6.<init>(r7, r4)
            r2.post(r6)
        L_0x0043:
            int r2 = r0.o0000o0o
            if (r2 != r5) goto L_0x00bf
            int r2 = r17.getCurrentPositionMs()
            com.five_corp.ad.HISPj7KHQ7 r4 = r0.o0000OOo
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r6 = r4.OooOO0
            long r7 = (long) r2
            java.util.ArrayList r6 = r6.HISPj7KHQ7
            java.util.Iterator r6 = r6.iterator()
        L_0x0056:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L_0x00aa
            java.lang.Object r9 = r6.next()
            oOOO0O0O.o0OO0oo0.DxDJysLV5r r9 = (oOOO0O0O.o0OO0oo0.C3997DxDJysLV5r) r9
            boolean r10 = r9.R7N8DF4OVS
            if (r10 != 0) goto L_0x0056
            oOOO0O0O.o0OO0o0O.HISPj7KHQ7 r10 = r9.Wja3o2vx62
            int r11 = r10.HISPj7KHQ7
            if (r11 == r3) goto L_0x006d
            goto L_0x0056
        L_0x006d:
            int r11 = r10.Wja3o2vx62
            com.five_corp.ad.internal.beacon.d r12 = r9.cWbN6pumKk
            long r13 = r10.eyd3OXAZgV
            if (r11 != r5) goto L_0x007f
            int r11 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r11 < 0) goto L_0x0056
            r9.R7N8DF4OVS = r3
            r12.a(r7, r10)
            goto L_0x0056
        L_0x007f:
            boolean r11 = r9.BsUTWEAMAI
            r15 = r6
            if (r11 == 0) goto L_0x0094
            long r5 = r9.eyd3OXAZgV
            int r16 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r16 < 0) goto L_0x0094
            long r5 = r7 - r5
            r16 = r12
            long r11 = r9.DxDJysLV5r
            long r11 = r11 + r5
            r9.DxDJysLV5r = r11
            goto L_0x0098
        L_0x0094:
            r16 = r12
            r9.BsUTWEAMAI = r3
        L_0x0098:
            long r5 = r9.DxDJysLV5r
            int r11 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r11 < 0) goto L_0x00a5
            r9.R7N8DF4OVS = r3
            r11 = r16
            r11.a(r5, r10)
        L_0x00a5:
            r9.eyd3OXAZgV = r7
            r6 = r15
            r5 = 3
            goto L_0x0056
        L_0x00aa:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r3 = r4.OooOOO
            java.lang.Object r4 = r3.o0000OOO
            oOOO0O0O.o0OOO0oO.DxDJysLV5r r4 = (oOOO0O0O.o0OOO0oO.DxDJysLV5r) r4
            int r5 = r4.eyd3OXAZgV
            boolean r6 = r4.cWbN6pumKk
            boolean r7 = r4.BsUTWEAMAI
            boolean r4 = r4.R7N8DF4OVS
            oOOO0O0O.o0OOO0oO.DxDJysLV5r r2 = oOOO0O0O.o0OOO0oO.DxDJysLV5r.HISPj7KHQ7(r2, r5, r7, r4, r6)
            r3.OooO0o(r2)
        L_0x00bf:
            double r2 = r1.HISPj7KHQ7
            r4 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r2 = r2 * r4
            double r2 = java.lang.Math.floor(r2)
            double r2 = r2 / r4
            double r6 = r1.Wja3o2vx62
            double r6 = r6 * r4
            double r6 = java.lang.Math.floor(r6)
            double r6 = r6 / r4
            java.lang.String r1 = "MA: %.2f, AC: %.2f"
            oOOO0O0O.o0OO0o0.R7N8DF4OVS r4 = r0.o0000oOo
            if (r4 == 0) goto L_0x00ea
            java.lang.Double r5 = java.lang.Double.valueOf(r2)
            java.lang.Double r8 = java.lang.Double.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r8}
            java.lang.String r5 = java.lang.String.format(r1, r5)
            r4.setText(r5)
        L_0x00ea:
            oOOO0O0O.o0OO0o0.R7N8DF4OVS r4 = r0.o0000oo0
            if (r4 == 0) goto L_0x0101
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            java.lang.Double r3 = java.lang.Double.valueOf(r6)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r1 = java.lang.String.format(r1, r2)
            r4.setText(r1)
        L_0x0101:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOOOo.C4030OooO0oo.HISPj7KHQ7(oOOO0O0O.o0OO0oO0.HISPj7KHQ7):void");
    }

    public final void R7N8DF4OVS() {
        int i = this.o0000o0o;
        if (i != 1 && i != 2) {
            this.o0000o0o = 2;
            this.o0000oOO = false;
            R7N8DF4OVS r7n8df4ovs = this.o0000o;
            ((Handler) r7n8df4ovs.o0000OOO).post(new oOOO0O0O.o0OOOO00.HISPj7KHQ7(5, r7n8df4ovs));
        }
    }

    public final void Wja3o2vx62(boolean z) {
        if (this.o0000oO0 != z) {
            this.o0000oO0 = z;
            R7N8DF4OVS r7n8df4ovs = this.o0000o;
            ((Handler) r7n8df4ovs.o0000OOO).post(new C2023OooOO0O(3, r7n8df4ovs, z));
        }
    }

    public final void a() {
        if (this.o0000o0o == 2) {
            this.o0000o0o = 4;
            HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOo;
            hISPj7KHQ7.OooO = true;
            hISPj7KHQ7.OooO0O0 = Long.MAX_VALUE;
            C3981OooO0Oo oooO0Oo = hISPj7KHQ7.OooO0o;
            if (!oooO0Oo.OooO0O0) {
                oooO0Oo.OooO0O0 = true;
                if (oooO0Oo.R7N8DF4OVS.eyd3OXAZgV.Wja3o2vx62.BsUTWEAMAI) {
                    oooO0Oo.Wja3o2vx62(16, 0, 0.0d, (C3986HISPj7KHQ7) null, (Map) null);
                }
            }
            boolean z = this.o0000oO0;
            R7N8DF4OVS r7n8df4ovs = this.o0000o;
            ((Handler) r7n8df4ovs.o0000OOO).post(new C2023OooOO0O(3, r7n8df4ovs, z));
        }
    }

    public final void b() {
        int i = this.o0000o0o;
        if (i != 1 && i != 5) {
            this.o0000o0o = 2;
        }
    }

    public final void cWbN6pumKk() {
        synchronized (this.o0000o0O) {
            this.o0000oOO = !this.o0000oOO;
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.o0000o0o == 5;
    }

    public int getCurrentPositionMs() {
        return ((C8275HISPj7KHQ7) this.o0000o.o0000OO).OooO0o0();
    }
}
