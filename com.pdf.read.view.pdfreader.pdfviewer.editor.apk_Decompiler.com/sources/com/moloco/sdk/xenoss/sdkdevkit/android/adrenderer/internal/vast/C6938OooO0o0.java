package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.moloco.sdk.internal.d$c;
import com.moloco.sdk.internal.d$d;
import com.moloco.sdk.internal.d$e;
import com.moloco.sdk.internal.d$f;
import com.moloco.sdk.internal.d$g;
import com.moloco.sdk.internal.d$h;
import com.moloco.sdk.internal.services.OooOOO;
import com.moloco.sdk.service_locator.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.k;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6950OooOo0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6951OooOo0O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6952OooOo0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOo00;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.i;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0o0  reason: case insensitive filesystem */
public abstract class C6938OooO0o0 {
    public static final C6937OooO0Oo HISPj7KHQ7 = new C6937OooO0Oo(0);
    public static final C6937OooO0Oo Wja3o2vx62 = new C6937OooO0Oo(1);

    public static final Double BsUTWEAMAI(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) * ((double) num2.intValue())) - (((double) num3.intValue()) * ((double) num4.intValue())));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r7 = r7.cWbN6pumKk;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0054 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Double DxDJysLV5r(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.C6945OooOO0o r7, double r8, java.lang.Long r10) {
        /*
            r0 = 0
            if (r10 != 0) goto L_0x0005
        L_0x0003:
            r7 = r0
            goto L_0x0048
        L_0x0005:
            java.lang.Integer r1 = r7.R7N8DF4OVS
            if (r1 == 0) goto L_0x0013
            int r7 = r1.intValue()
            double r1 = (double) r7
            java.lang.Double r7 = java.lang.Double.valueOf(r1)
            goto L_0x002e
        L_0x0013:
            java.lang.Integer r1 = r7.SJowARcXwM
            if (r1 == 0) goto L_0x002d
            java.lang.Integer r7 = r7.cWbN6pumKk
            if (r7 == 0) goto L_0x002d
            int r1 = r1.intValue()
            int r7 = r7.intValue()
            int r1 = r1 - r7
            double r1 = (double) r1
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r1 = r1 / r3
            java.lang.Double r7 = java.lang.Double.valueOf(r1)
            goto L_0x002e
        L_0x002d:
            r7 = r0
        L_0x002e:
            if (r7 == 0) goto L_0x0003
            double r1 = r7.doubleValue()
            long r3 = r10.longValue()
            double r3 = (double) r3
            r5 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r3 = r3 / r5
            r7 = 8192(0x2000, float:1.14794E-41)
            double r5 = (double) r7
            double r1 = r1 / r5
            double r1 = r1 * r3
            java.lang.Double r7 = java.lang.Double.valueOf(r1)
        L_0x0048:
            if (r7 == 0) goto L_0x0054
            double r0 = r7.doubleValue()
            double r0 = r0 - r8
            java.lang.Double r7 = java.lang.Double.valueOf(r0)
            return r7
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6938OooO0o0.DxDJysLV5r(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model.OooOO0o, double, java.lang.Long):java.lang.Double");
    }

    public static final int HISPj7KHQ7(C6952OooOo0o oooOo0o) {
        if (oooOo0o instanceof OooOo00) {
            return 4;
        }
        if (oooOo0o instanceof C6951OooOo0O) {
            return ((C6951OooOo0O) oooOo0o).HISPj7KHQ7.Wja3o2vx62 == i.JS ? 3 : 2;
        }
        if (oooOo0o instanceof C6950OooOo0) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void OooO00o(Activity activity, HISPj7KHQ7 hISPj7KHQ7, Function2 function2, C6914OooO0oO oooO0oO, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1851234025);
        if ((i2 & 2) != 0) {
            function2 = Wja3o2vx62.OooO00o((d$d) null, (d$c) null, (d$e) null, (d$f) null, (R7N8DF4OVS) null, (d$g) null, (d$h) null, IronSourceError.ERROR_RV_SHOW_CALLED_WRONG_STATE);
            i3 = i & -897;
        } else {
            i3 = i;
        }
        dxDJysLV5r.o0ooOO0(49866581);
        androidx.compose.ui.viewinterop.DxDJysLV5r.HISPj7KHQ7(new c$a(function2, hISPj7KHQ7), (OooO0O0) null, (Function1) null, dxDJysLV5r, 0, 6);
        Unit unit = Unit.INSTANCE;
        if (oooO0oO != null) {
            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7) oooO0oO).Wja3o2vx62(oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 1040652088, new c$b(unit)), dxDJysLV5r, ((i3 >> 6) & 112) | 6);
        }
        dxDJysLV5r.OooOo(false);
        androidx.activity.compose.Wja3o2vx62.HISPj7KHQ7(false, new c$c(hISPj7KHQ7), dxDJysLV5r, 0, 1);
        C8253OooO0Oo.OooO0OO(activity, dxDJysLV5r, 8);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new c$d(activity, hISPj7KHQ7, function2, oooO0oO, i, i2));
        }
    }

    public static final Double OyIbF7L6XB(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null || num.intValue() == 0 || num2 == null || num2.intValue() == 0 || num3 == null || num3.intValue() == 0 || num4 == null || num4.intValue() == 0) {
            return null;
        }
        return Double.valueOf((((double) num.intValue()) / ((double) num2.intValue())) - (((double) num3.intValue()) / ((double) num4.intValue())));
    }

    public static final Pair R7N8DF4OVS(Double d, Double d2) {
        boolean z = false;
        if (d == null || d2 == null) {
            Boolean valueOf = Boolean.valueOf(d != null);
            if (d2 != null) {
                z = true;
            }
            return new Pair(valueOf, Boolean.valueOf(z));
        } else if (d.doubleValue() == d2.doubleValue()) {
            Boolean bool = Boolean.TRUE;
            return new Pair(bool, bool);
        } else if (Math.abs(d.doubleValue()) != Math.abs(d2.doubleValue())) {
            return Double.compare(Math.abs(d.doubleValue()), Math.abs(d2.doubleValue())) < 0 ? new Pair(Boolean.TRUE, Boolean.FALSE) : new Pair(Boolean.FALSE, Boolean.TRUE);
        } else {
            Boolean valueOf2 = Boolean.valueOf(d.doubleValue() < 0.0d);
            if (d2.doubleValue() < 0.0d) {
                z = true;
            }
            return new Pair(valueOf2, Boolean.valueOf(z));
        }
    }

    public static void SJowARcXwM(C6940OooO0oo oooO0oo, List list, ArrayList arrayList, OyIbF7L6XB oyIbF7L6XB, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.R7N8DF4OVS r7n8df4ovs) {
        oooO0oo.getClass();
        C8255OooO0o0.OooOOO0(list, "urls");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "lastClickPosition");
        if (!list.isEmpty()) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooO0oo.Wja3o2vx62, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$a(list, oyIbF7L6XB, r7n8df4ovs, oooO0oo, arrayList, (x) null, (Integer) null, (String) null, (C9872eyd3OXAZgV<? super m$a>) null), 3);
        }
    }

    public static final k Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "mediaResult");
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0oO)) {
            return k.VAST_AD_LOAD_MEDIA_TMP_FILE_NOT_RENAMED_DISK_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.HISPj7KHQ7)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_DISK_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.Wja3o2vx62)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_IO_DISK_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.eyd3OXAZgV)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_SECURITY_DISK_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.DxDJysLV5r)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_UNKNOWN_DISK_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.R7N8DF4OVS)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_IO_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.cWbN6pumKk)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_SECURITY_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_MEDIA_FETCH_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.BsUTWEAMAI)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_CLIENT_HTTP_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.SJowARcXwM)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_SERVER_HTTP_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0o0)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NO_NETWORK_HTTP_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0O0)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_INVALID_URL_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0o)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_NOT_FOUND_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0oo)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_HOST_HTTP_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OyIbF7L6XB)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_SOCKET_HTTP_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO00o)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_HTTP_SSL_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0Oo)) {
            return k.VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_ERROR;
        }
        if (bsUTWEAMAI.equals(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.DxDJysLV5r.OooO0OO)) {
            return k.VAST_AD_LOAD_MEDIA_NUMBER_PARSE_ERROR;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ void cWbN6pumKk(C6940OooO0oo oooO0oo, List list, x xVar, int i) {
        if ((i & 2) != 0) {
            xVar = null;
        }
        oooO0oo.HISPj7KHQ7(list, xVar, (Integer) null, (String) null);
    }

    public static final OooO0OO eyd3OXAZgV(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return new OooO0OO((OooO0o) C6939OooO0oO.HISPj7KHQ7.getValue(), cWbN6pumKk.HISPj7KHQ7(), (SJowARcXwM) cWbN6pumKk.Wja3o2vx62.getValue(), OooO.HISPj7KHQ7(), (OooOOO) com.moloco.sdk.service_locator.BsUTWEAMAI.BsUTWEAMAI.getValue(), com.moloco.sdk.service_locator.OyIbF7L6XB.HISPj7KHQ7(), new eyd3OXAZgV(context));
    }
}
