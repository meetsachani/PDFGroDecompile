package oOOO0O0O.oO0oOoO0;

import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C0295OooO0o0;
import androidx.compose.foundation.layout.OooO0o;
import androidx.compose.foundation.layout.PaddingKt$padding$$inlined$debugInspectorInfo$1;
import androidx.compose.foundation.layout.PaddingKt$padding3ABfNKs$$inlined$debugInspectorInfo$1;
import androidx.compose.foundation.layout.PaddingKt$paddingVpY3zN4$$inlined$debugInspectorInfo$1;
import androidx.compose.foundation.layout.PaddingKt$paddingqDBjuR0$$inlined$debugInspectorInfo$1;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.zendesk.logger.Logger$Priority;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.OyIbF7L6XB;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000O0.HISPj7KHQ7;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o000Ooo.C1481BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.o00O0OoO.OooOo00;
import oOOO0O0O.o00OoO.C2404OooOoOO;
import oOOO0O0O.o00OoO.C2435Oooooo;
import oOOO0O0O.o00OoO.o000OOo;
import oOOO0O0O.o00o0oOo.C2944R7N8DF4OVS;
import oOOO0O0O.o00o0oOo.C2945Wja3o2vx62;
import oOOO0O0O.o00o0oOo.C2946cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooO.C7743SJowARcXwM;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8578SJowARcXwM;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8667OooOoO;
import oOOO0O0O.oO0ooO00.C8669OooOoOO;
import oOOO0O0O.oO0ooO00.C8677Oooo0O0;
import oOOO0O0O.oO0ooO00.C8690OoooOo0;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8696OooooOO;
import oOOO0O0O.oO0ooO00.C8697OooooOo;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO000oO.C8897Wja3o2vx62;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8944OyIbF7L6XB;
import oOOO0O0O.oOO00o0.OooO00o;
import oOOO0O0O.oOO00o0.R7N8DF4OVS;
import oOOO0O0O.oOO00o0.cWbN6pumKk;
import oOOO0O0O.oOO00o0.eyd3OXAZgV;
import oOOO0O0O.oOO00oOo.C8964HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOoOOo.C9983R7N8DF4OVS;
import oOOO0O0O.ooooOOo0.C10047OooOOOO;
import org.bouncycastle.crypto.CryptoServicePurpose;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOo0o  reason: case insensitive filesystem */
public abstract class C8368OooOo0o implements C9983R7N8DF4OVS {
    public static final float OooO(C0971OooOoO oooOoO, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(oooOoO, "<this>");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return layoutDirection == LayoutDirection.Ltr ? ((C0973OooOoOO) oooOoO).eyd3OXAZgV(layoutDirection) : ((C0973OooOoOO) oooOoO).Wja3o2vx62(layoutDirection);
    }

    public static final long OooO00o(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = C1481BsUTWEAMAI.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static final long OooO0O0(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = C1489R7N8DF4OVS.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static final long OooO0OO(int i) {
        long j = (((long) i) << 32) | (((long) 0) & 4294967295L);
        int i2 = HISPj7KHQ7.HISPj7KHQ7;
        return j;
    }

    public static C0973OooOoOO OooO0Oo(float f, float f2, int i, float f3) {
        if ((i & 1) != 0) {
            f = (float) 0;
        }
        float f4 = (float) 0;
        if ((i & 4) != 0) {
            f2 = (float) 0;
        }
        if ((i & 8) != 0) {
            f3 = (float) 0;
        }
        return new C0973OooOoOO(f, f4, f2, f3);
    }

    public static int OooO0o(int... iArr) {
        for (int i : iArr) {
            if (i == 4) {
                return 4;
            }
        }
        for (int i2 : iArr) {
            if (i2 != 1) {
                return i2;
            }
        }
        return 1;
    }

    public static final long OooO0o0(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0Oo("start cannot be negative. [start: ", i, ']').toString());
        } else if (i2 >= 0) {
            long j = (((long) i2) & 4294967295L) | (((long) i) << 32);
            int i3 = OooOOO0.HISPj7KHQ7;
            return j;
        } else {
            throw new IllegalArgumentException(C0810OooO0o.OooO0Oo("end cannot negative. [end: ", i2, ']').toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooO0oO(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function6 r23, oOOO0O0O.o000000o.OooO0O0 r24, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r25, int r26, int r27) {
        /*
            r1 = r21
            r2 = r22
            r10 = r23
            r11 = r26
            java.lang.String r0 = "viewModel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            r0 = r25
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r3 = -311900344(0xffffffffed68c748, float:-4.50259E27)
            r0.o0ooOOo(r3)
            r3 = r27 & 1
            if (r3 == 0) goto L_0x001e
            r3 = r11 | 6
            goto L_0x002e
        L_0x001e:
            r3 = r11 & 14
            if (r3 != 0) goto L_0x002d
            boolean r3 = r0.OooO0oO(r1)
            if (r3 == 0) goto L_0x002a
            r3 = 4
            goto L_0x002b
        L_0x002a:
            r3 = 2
        L_0x002b:
            r3 = r3 | r11
            goto L_0x002e
        L_0x002d:
            r3 = r11
        L_0x002e:
            r4 = r27 & 2
            if (r4 == 0) goto L_0x0035
            r3 = r3 | 48
            goto L_0x0045
        L_0x0035:
            r4 = r11 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x0045
            boolean r4 = r0.OooO0oO(r2)
            if (r4 == 0) goto L_0x0042
            r4 = 32
            goto L_0x0044
        L_0x0042:
            r4 = 16
        L_0x0044:
            r3 = r3 | r4
        L_0x0045:
            r4 = r27 & 4
            if (r4 == 0) goto L_0x004c
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L_0x005c
        L_0x004c:
            r4 = r11 & 896(0x380, float:1.256E-42)
            if (r4 != 0) goto L_0x005c
            boolean r4 = r0.OooO0oO(r10)
            if (r4 == 0) goto L_0x0059
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x005b
        L_0x0059:
            r4 = 128(0x80, float:1.794E-43)
        L_0x005b:
            r3 = r3 | r4
        L_0x005c:
            r4 = r27 & 8
            if (r4 == 0) goto L_0x0065
            r3 = r3 | 3072(0xc00, float:4.305E-42)
        L_0x0062:
            r5 = r24
            goto L_0x0077
        L_0x0065:
            r5 = r11 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != 0) goto L_0x0062
            r5 = r24
            boolean r6 = r0.OooO0oO(r5)
            if (r6 == 0) goto L_0x0074
            r6 = 2048(0x800, float:2.87E-42)
            goto L_0x0076
        L_0x0074:
            r6 = 1024(0x400, float:1.435E-42)
        L_0x0076:
            r3 = r3 | r6
        L_0x0077:
            r3 = r3 & 5851(0x16db, float:8.199E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r3 != r6) goto L_0x008a
            boolean r3 = r0.OoooO0()
            if (r3 != 0) goto L_0x0084
            goto L_0x008a
        L_0x0084:
            r0.o0OoOo0()
            r4 = r5
            goto L_0x0178
        L_0x008a:
            oOOO0O0O.o000000o.OyIbF7L6XB r3 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r4 == 0) goto L_0x0091
            r20 = r3
            goto L_0x0093
        L_0x0091:
            r20 = r5
        L_0x0093:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$a r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$a
            r6 = 0
            r5.<init>(r1, r6)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r4, r5, r0)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r0.o0ooOO0(r5)
            oOOO0O0O.o000000o.DxDJysLV5r r5 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
            r9 = 0
            oOOO0O0O.o0000OO.OooOOO0 r5 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r5, r9, r0)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r0, r7)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r7 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r7
            oOOO0O0O.o00oO0o.OoooOo0 r8 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r8 = r0.OooOOOO(r8)
            androidx.compose.ui.unit.LayoutDirection r8 = (androidx.compose.ui.unit.LayoutDirection) r8
            oOOO0O0O.o00oO0o.OoooOo0 r12 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r12 = r0.OooOOOO(r12)
            oOOO0O0O.o0000Oo0.o00O0O r12 = (oOOO0O0O.o0000Oo0.o00O0O) r12
            androidx.compose.ui.node.HISPj7KHQ7 r13 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r13.getClass()
            kotlin.jvm.functions.Function0 r13 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r14 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r20)
            oOOO0O0O.o00oO0o.DxDJysLV5r r15 = r0.Oooo00O()
            boolean r15 = r15 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r15 == 0) goto L_0x0193
            r0.o0OOO0o()
            boolean r15 = r0.Oooo()
            if (r15 == 0) goto L_0x00ec
            r0.OooOOOo(r13)
            goto L_0x00ef
        L_0x00ec:
            r0.o00000()
        L_0x00ef:
            kotlin.jvm.functions.Function2 r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r0, r0, r5, r0, r7)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r8, r5, r0)
            kotlin.jvm.functions.Function2 r5 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r12, r5, r0)
            r0.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r5 = new oOOO0O0O.o00oO0o.o0OoOo0
            r5.<init>(r0)
            r7 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r9, r14, r5, r0, r7)
            r5 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r0.o0ooOO0(r5)
            oOOO0O0O.OooooOo.OooO0o r5 = oOOO0O0O.OooooOo.C0952OooO0o.HISPj7KHQ7
            java.lang.String r7 = "DECContainer"
            oOOO0O0O.o000000o.OooO0O0 r3 = androidx.compose.ui.platform.C0350OooO0oO.HISPj7KHQ7(r3, r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$b r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$b
            r7.<init>(r2, r1, r6)
            oOOO0O0O.o000000o.OooO0O0 r12 = androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(r3, r4, r7)
            r3 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7 r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7) r3
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$c r16 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$c.a
            java.lang.String r14 = r3.o0000o0O
            java.lang.String r15 = r3.o0000o0o
            java.lang.String r13 = r3.o0000o0
            r18 = 24576(0x6000, float:3.4438E-41)
            r19 = 0
            r17 = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooO0o.HISPj7KHQ7(r12, r13, r14, r15, r16, r17, r18, r19)
            r4 = -296535397(0xffffffffee533a9b, float:-1.6343047E28)
            r0.o0ooOO0(r4)
            if (r10 != 0) goto L_0x0140
            r13 = r9
            goto L_0x016c
        L_0x0140:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOOO r3 = r3.o0000o
            oOOO0O0O.oO0oOoo0.OoooOOO r3 = r3.o0000o0
            r4 = 8
            oOOO0O0O.o00oO0o.Oooo0oO r3 = androidx.compose.runtime.BsUTWEAMAI.eyd3OXAZgV(r3, r0, r4)
            java.lang.Object r3 = r3.getValue()
            r6 = r3
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0 r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0) r6
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$d r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$d
            r7.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$e r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$e
            r8.<init>(r1)
            r3 = 6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)
            r3 = r23
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r0
            r13 = r9
            r9 = r12
            r3.invoke(r4, r5, r6, r7, r8, r9)
        L_0x016c:
            r3 = 1
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r0, r13, r13, r13, r3)
            r0.OooOo(r13)
            r0.OooOo(r13)
            r4 = r20
        L_0x0178:
            androidx.compose.runtime.OooO0Oo r7 = r0.OooOoo0()
            if (r7 != 0) goto L_0x017f
            goto L_0x0192
        L_0x017f:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$f r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f$f
            r0 = r8
            r1 = r21
            r2 = r22
            r3 = r23
            r5 = r26
            r6 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.OooOoO0(r8)
        L_0x0192:
            return
        L_0x0193:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooO0oO(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function6, oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static final C8507R7N8DF4OVS OooO0oo(C8507R7N8DF4OVS r7n8df4ovs) {
        C8507R7N8DF4OVS HISPj7KHQ7 = OyIbF7L6XB.HISPj7KHQ7(BsUTWEAMAI.DxDJysLV5r(r7n8df4ovs, -1));
        int i = C8374OooOooO.HISPj7KHQ7;
        return BsUTWEAMAI.OooO0o0(HISPj7KHQ7, C8562OooO0oo.HISPj7KHQ7);
    }

    public static final float OooOO0(C0971OooOoO oooOoO, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(oooOoO, "<this>");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return layoutDirection == LayoutDirection.Ltr ? ((C0973OooOoOO) oooOoO).Wja3o2vx62(layoutDirection) : ((C0973OooOoOO) oooOoO).eyd3OXAZgV(layoutDirection);
    }

    public static boolean OooOOO(C1913OooOOOo oooOOOo, OooOo oooOo, int i, OooOo00 oooOo00) {
        OooOo oooOo2 = oooOo;
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        long OooOo00 = oooOOOo.OooOo00();
        long j = OooOo00 >>> 16;
        if (j != ((long) i)) {
            return false;
        }
        boolean z = (j & 1) == 1;
        int i2 = (int) ((OooOo00 >> 12) & 15);
        int i3 = (int) ((OooOo00 >> 8) & 15);
        int i4 = (int) (15 & (OooOo00 >> 4));
        int i5 = (int) ((OooOo00 >> 1) & 7);
        boolean z2 = (OooOo00 & 1) == 1;
        if (i4 <= 7) {
            if (i4 != oooOo2.cWbN6pumKk - 1) {
                return false;
            }
        } else if (i4 > 10 || oooOo2.cWbN6pumKk != 2) {
            return false;
        }
        if ((i5 != 0 && i5 != oooOo2.OyIbF7L6XB) || z2) {
            return false;
        }
        try {
            long OooOoO0 = oooOOOo.OooOoO0();
            if (!z) {
                OooOoO0 *= (long) oooOo2.Wja3o2vx62;
            }
            oooOo00.HISPj7KHQ7 = OooOoO0;
            int OoooOOO = OoooOOO(i2, oooOOOo);
            if (OoooOOO == -1 || OoooOOO > oooOo2.Wja3o2vx62) {
                return false;
            }
            if (i3 != 0) {
                if (i3 > 11) {
                    int i6 = oooOo2.BsUTWEAMAI;
                    if (i3 == 12) {
                        if (oooOOOo.OooOOo() * 1000 != i6) {
                            return false;
                        }
                    } else if (i3 > 14) {
                        return false;
                    } else {
                        int OooOo = oooOOOo.OooOo();
                        if (i3 == 14) {
                            OooOo *= 10;
                        }
                        if (OooOo != i6) {
                            return false;
                        }
                    }
                } else if (i3 != oooOo2.R7N8DF4OVS) {
                    return false;
                }
            }
            return oooOOOo.OooOOo() == C1919OooOo0o.OooO0OO(BsUTWEAMAI, oooOOOo.BsUTWEAMAI() - 1, oooOOOo.DxDJysLV5r());
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static void OooOOOO(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void OooOOOo(Object obj) {
        OooOOo0(obj, "Argument must not be null");
    }

    public static void OooOOo(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void OooOOo0(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final OooO0O0 OooOOoo(OooO0O0 oooO0O0, C1113Oooo0o oooo0o) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(oooo0o, "shape");
        return C8252OooO0OO.OooOOO(oooO0O0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, oooo0o, true, 59391);
    }

    public static long OooOo(long j, long j2) {
        if (j2 < 0) {
            return OooOo0(j, j2) < 0 ? 0 : 1;
        }
        if (j >= 0) {
            return j / j2;
        }
        int i = 1;
        long j3 = ((j >>> 1) / j2) << 1;
        if (OooOo0(j - (j3 * j2), j2) < 0) {
            i = 0;
        }
        return j3 + ((long) i);
    }

    public static int OooOo0(long j, long j2) {
        int i = ((j ^ Long.MIN_VALUE) > (j2 ^ Long.MIN_VALUE) ? 1 : ((j ^ Long.MIN_VALUE) == (j2 ^ Long.MIN_VALUE) ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    public static final OooO0O0 OooOo00(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return C8252OooO0OO.OooOOO(oooO0O0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, (C1113Oooo0o) null, true, 61439);
    }

    public static boolean OooOo0O(Collection collection, Collection collection2) {
        for (Object contains : collection2) {
            if (!collection.contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public static ListBuilder OooOo0o() {
        return new ListBuilder(0, 1, (C8263OyIbF7L6XB) null);
    }

    public static int OooOoO(int i) {
        switch (i) {
            case -1:
                return -1;
            case 0:
            case 2:
            case 4:
                return 0;
            case 1:
            case 3:
            case 5:
                return 1;
            default:
                throw new IllegalArgumentException(oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM("Unknown layout type (= ", i, ")"));
        }
    }

    public static androidx.compose.material.OooOOO0 OooOoO0(C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(380403812);
        float f = (float) 6;
        float f2 = (float) 12;
        float f3 = (float) 8;
        float f4 = (float) 8;
        Object[] objArr = {new C1482DxDJysLV5r(f), new C1482DxDJysLV5r(f2), new C1482DxDJysLV5r(f3), new C1482DxDJysLV5r(f4)};
        dxDJysLV5r.o0ooOO0(-568225417);
        boolean z = false;
        for (int i = 0; i < 4; i++) {
            z |= dxDJysLV5r.OooO0oO(objArr[i]);
        }
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (z || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new androidx.compose.material.OooOOO0(f, f2, f3, f4);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        androidx.compose.material.OooOOO0 oooOOO0 = (androidx.compose.material.OooOOO0) OooooOo;
        dxDJysLV5r.OooOo(false);
        return oooOOO0;
    }

    public static C0372OooOO0o OooOoOO(RecyclerView recyclerView, float f, float f2) {
        View view;
        int childCount = recyclerView.getChildCount();
        while (true) {
            childCount--;
            if (childCount < 0) {
                view = null;
                break;
            }
            view = recyclerView.getChildAt(childCount);
            if (f >= ((float) view.getLeft()) && f <= ((float) view.getRight()) && f2 >= ((float) view.getTop()) && f2 <= ((float) view.getBottom())) {
                break;
            }
        }
        if (view != null) {
            return recyclerView.getChildViewHolder(view);
        }
        return null;
    }

    public static View OooOoo(LinearLayoutManager linearLayoutManager, int i, int i2) {
        int i3 = 1;
        boolean z = linearLayoutManager.getOrientation() == 1;
        int height = z ? linearLayoutManager.getHeight() : linearLayoutManager.getWidth();
        if (i2 <= i) {
            i3 = -1;
        }
        while (i != i2) {
            View childAt = linearLayoutManager.getChildAt(i);
            int top = z ? childAt.getTop() : childAt.getLeft();
            int bottom = z ? childAt.getBottom() : childAt.getRight();
            if (top < height && bottom > 0) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    public static int OooOoo0(RecyclerView recyclerView, boolean z) {
        C0369OooO0o0 layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return -1;
        }
        if (!z) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        View OooOoo = OooOoo(linearLayoutManager, 0, linearLayoutManager.getChildCount());
        if (OooOoo == null) {
            return -1;
        }
        return linearLayoutManager.getPosition(OooOoo);
    }

    /* JADX WARNING: type inference failed for: r3v6, types: [oOOO0O0O.oOO00o0.eyd3OXAZgV, oOOO0O0O.oOO00Ooo.OooO00o, oOOO0O0O.oOO00o0.SJowARcXwM] */
    public static C8939OooO00o OooOooO(oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7.OooO00o().OooO0oO(C8897Wja3o2vx62.R7N8DF4OVS)) {
            int i = C8964HISPj7KHQ7.HISPj7KHQ7;
            return new oOOO0O0O.oOO00o0.BsUTWEAMAI();
        } else if (hISPj7KHQ7.OooO00o().OooO0oO(Wja3o2vx62.DxDJysLV5r)) {
            int i2 = C8964HISPj7KHQ7.HISPj7KHQ7;
            return new R7N8DF4OVS();
        } else if (hISPj7KHQ7.OooO00o().OooO0oO(Wja3o2vx62.HISPj7KHQ7)) {
            int i3 = C8964HISPj7KHQ7.HISPj7KHQ7;
            return new cWbN6pumKk();
        } else if (hISPj7KHQ7.OooO00o().OooO0oO(Wja3o2vx62.Wja3o2vx62)) {
            int i4 = C8964HISPj7KHQ7.HISPj7KHQ7;
            CryptoServicePurpose cryptoServicePurpose = CryptoServicePurpose.ANY;
            ? eyd3oxazgv = new eyd3OXAZgV(cryptoServicePurpose);
            C8255OooO0o0.OooOooO(eyd3oxazgv, 256, cryptoServicePurpose);
            C8944OyIbF7L6XB.HISPj7KHQ7();
            eyd3oxazgv.reset();
            return eyd3oxazgv;
        } else if (hISPj7KHQ7.OooO00o().OooO0oO(Wja3o2vx62.eyd3OXAZgV)) {
            int i5 = C8964HISPj7KHQ7.HISPj7KHQ7;
            return new OooO00o();
        } else {
            throw new IllegalArgumentException("unrecognised OID in digest algorithm identifier: " + hISPj7KHQ7.OooO00o());
        }
    }

    public static final String OooOooo(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static OooO0O0 Oooo(OooO0O0 oooO0O0, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = (float) 0;
        }
        if ((i & 2) != 0) {
            f2 = (float) 0;
        }
        return Oooo0oo(oooO0O0, f, f2);
    }

    public static int Oooo0(RecyclerView recyclerView) {
        C0369OooO0o0 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getOrientation();
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation();
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getOrientation();
        }
        return -1;
    }

    public static void Oooo000(Rect rect, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            rect.left = marginLayoutParams.leftMargin;
            rect.right = marginLayoutParams.rightMargin;
            rect.top = marginLayoutParams.topMargin;
            rect.bottom = marginLayoutParams.bottomMargin;
            return;
        }
        rect.bottom = 0;
        rect.top = 0;
        rect.right = 0;
        rect.left = 0;
    }

    public static int Oooo00O(RecyclerView recyclerView) {
        C0369OooO0o0 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            return ((GridLayoutManager) layoutManager).getOrientation() == 0 ? 2 : 3;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).getOrientation() == 0 ? 0 : 1;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            return ((StaggeredGridLayoutManager) layoutManager).getOrientation() == 0 ? 4 : 5;
        }
        return -1;
    }

    public static final NotificationManager Oooo00o(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        Object systemService = context.getSystemService(NotificationManager.class);
        C8255OooO0o0.OooOO0o(systemService, "getSystemService(...)");
        return (NotificationManager) systemService;
    }

    public static void Oooo0O0(C0372OooOO0o oooOO0o) {
        View view = oooOO0o.itemView;
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (!view.isLaidOut()) {
            view = null;
        }
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof o000OOo) {
                ((o000OOo) layoutParams).getClass();
            } else if (layoutParams instanceof C2404OooOoOO) {
                int i2 = ((C2404OooOoOO) layoutParams).R7N8DF4OVS;
            } else {
                boolean z = layoutParams instanceof C2435Oooooo;
            }
        }
    }

    public static boolean Oooo0OO(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo = null;
        if (context == null) {
            C7543eyd3OXAZgV.OyIbF7L6XB("NetworkUtils", "Context is null. Cannot get ConnectivityManager", new Object[0]);
            connectivityManager = null;
        } else {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                C7543eyd3OXAZgV.OyIbF7L6XB("NetworkUtils", "Connectivity manager is null", new Object[0]);
            }
        }
        if (!(connectivityManager == null || context == null)) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                int i = C7543eyd3OXAZgV.HISPj7KHQ7;
                C7543eyd3OXAZgV.cWbN6pumKk(Logger$Priority.INFO, "NetworkUtils", "Getting active network information", (Exception) null, new Object[0]);
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } else {
                C7543eyd3OXAZgV.OyIbF7L6XB("NetworkUtils", "Will not return if network is available because we do not have the permission to do so: ACCESS_NETWORK_STATE", new Object[0]);
            }
        }
        if (networkInfo != null) {
            return networkInfo.isConnectedOrConnecting();
        }
        return false;
    }

    public static final OooO0O0 Oooo0o(OooO0O0 oooO0O0, C0971OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(oooOoO, "paddingValues");
        return oooO0O0.OoooO0O(new OooO0o(oooOoO, C0348OooO0Oo.eyd3OXAZgV() ? new PaddingKt$padding$$inlined$debugInspectorInfo$1(oooOoO) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static List Oooo0o0(Object obj) {
        List singletonList = Collections.singletonList(obj);
        C8255OooO0o0.OooOO0o(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static final OooO0O0 Oooo0oO(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$padding");
        return oooO0O0.OoooO0O(new C0295OooO0o0(f, f, f, f, C0348OooO0Oo.eyd3OXAZgV() ? new PaddingKt$padding3ABfNKs$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static final OooO0O0 Oooo0oo(OooO0O0 oooO0O0, float f, float f2) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$padding");
        return oooO0O0.OoooO0O(new C0295OooO0o0(f, f2, f, f2, C0348OooO0Oo.eyd3OXAZgV() ? new PaddingKt$paddingVpY3zN4$$inlined$debugInspectorInfo$1(f, f2) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static String OoooO(BigInteger bigInteger, C10047OooOOOO oooOOOO) {
        StringBuffer stringBuffer = new StringBuffer("GOST3410 Public Key [");
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        stringBuffer.append(new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOO(bigInteger.toByteArray(), oooOOOO.Wja3o2vx62().toByteArray(), oooOOOO.HISPj7KHQ7().toByteArray())).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("                 Y: ");
        stringBuffer.append(bigInteger.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public static final KSerializer OoooO0(KClass kClass, ArrayList arrayList, Function0 function0) {
        KSerializer kSerializer;
        KSerializer oooooOo;
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        Class<List> cls = List.class;
        if (kClass.equals(C8256OooO0oO.Wja3o2vx62(Collection.class)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(cls)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(cls)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(ArrayList.class))) {
            kSerializer = new C8643DxDJysLV5r((KSerializer) arrayList.get(0));
        } else if (kClass.equals(C8256OooO0oO.Wja3o2vx62(HashSet.class))) {
            kSerializer = new C8669OooOoOO((KSerializer) arrayList.get(0));
        } else {
            Class<Set> cls2 = Set.class;
            if (kClass.equals(C8256OooO0oO.Wja3o2vx62(cls2)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(cls2)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(LinkedHashSet.class))) {
                kSerializer = new C8677Oooo0O0((KSerializer) arrayList.get(0));
            } else if (kClass.equals(C8256OooO0oO.Wja3o2vx62(HashMap.class))) {
                kSerializer = new C8667OooOoO((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
            } else {
                Class<Map> cls3 = Map.class;
                if (kClass.equals(C8256OooO0oO.Wja3o2vx62(cls3)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(cls3)) ? true : kClass.equals(C8256OooO0oO.Wja3o2vx62(LinkedHashMap.class))) {
                    kSerializer = new Oooo0((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
                } else {
                    if (kClass.equals(C8256OooO0oO.Wja3o2vx62(Map.Entry.class))) {
                        KSerializer kSerializer2 = (KSerializer) arrayList.get(0);
                        KSerializer kSerializer3 = (KSerializer) arrayList.get(1);
                        C8255OooO0o0.OooOOO0(kSerializer2, "keySerializer");
                        C8255OooO0o0.OooOOO0(kSerializer3, "valueSerializer");
                        oooooOo = new kotlinx.serialization.internal.eyd3OXAZgV(kSerializer2, kSerializer3);
                    } else if (kClass.equals(C8256OooO0oO.Wja3o2vx62(Pair.class))) {
                        KSerializer kSerializer4 = (KSerializer) arrayList.get(0);
                        KSerializer kSerializer5 = (KSerializer) arrayList.get(1);
                        C8255OooO0o0.OooOOO0(kSerializer4, "keySerializer");
                        C8255OooO0o0.OooOOO0(kSerializer5, "valueSerializer");
                        oooooOo = new kotlinx.serialization.internal.BsUTWEAMAI(kSerializer4, kSerializer5);
                    } else if (kClass.equals(C8256OooO0oO.Wja3o2vx62(Triple.class))) {
                        KSerializer kSerializer6 = (KSerializer) arrayList.get(0);
                        KSerializer kSerializer7 = (KSerializer) arrayList.get(1);
                        KSerializer kSerializer8 = (KSerializer) arrayList.get(2);
                        C8255OooO0o0.OooOOO0(kSerializer6, "aSerializer");
                        C8255OooO0o0.OooOOO0(kSerializer7, "bSerializer");
                        C8255OooO0o0.OooOOO0(kSerializer8, "cSerializer");
                        kSerializer = new kotlinx.serialization.internal.cWbN6pumKk(kSerializer6, kSerializer7, kSerializer8);
                    } else if (oOOO0O0O.o00oo000.OooO0O0.OooOO0o(kClass).isArray()) {
                        Object invoke = function0.invoke();
                        C8255OooO0o0.OooOO0O(invoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
                        KSerializer kSerializer9 = (KSerializer) arrayList.get(0);
                        C8255OooO0o0.OooOOO0(kSerializer9, "elementSerializer");
                        oooooOo = new C8697OooooOo((KClass) invoke, kSerializer9);
                    } else {
                        kSerializer = null;
                    }
                    kSerializer = oooooOo;
                }
            }
        }
        if (kSerializer != null) {
            return kSerializer;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        return C8691OoooOoO.Wja3o2vx62(kClass, (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    public static OooO0O0 OoooO00(OooO0O0 oooO0O0, float f, float f2, float f3, float f4, int i) {
        if ((i & 1) != 0) {
            f = (float) 0;
        }
        float f5 = f;
        if ((i & 2) != 0) {
            f2 = (float) 0;
        }
        float f6 = f2;
        if ((i & 4) != 0) {
            f3 = (float) 0;
        }
        float f7 = f3;
        if ((i & 8) != 0) {
            f4 = (float) 0;
        }
        float f8 = f4;
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$padding");
        return oooO0O0.OoooO0O(new C0295OooO0o0(f5, f6, f7, f8, C0348OooO0Oo.eyd3OXAZgV() ? new PaddingKt$paddingqDBjuR0$$inlined$debugInspectorInfo$1(f5, f6, f7, f8) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static String OoooO0O(BigInteger bigInteger, C10047OooOOOO oooOOOO) {
        StringBuffer stringBuffer = new StringBuffer("GOST3410 Private Key [");
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        BigInteger modPow = oooOOOO.HISPj7KHQ7().modPow(bigInteger, oooOOOO.Wja3o2vx62());
        stringBuffer.append(new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOO(modPow.toByteArray(), oooOOOO.Wja3o2vx62().toByteArray(), oooOOOO.HISPj7KHQ7().toByteArray())).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("                  Y: ");
        stringBuffer.append(modPow.toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public static int OoooOOO(int i, C1913OooOOOo oooOOOo) {
        switch (i) {
            case 1:
                return PsExtractor.AUDIO_STREAM;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return oooOOOo.OooOOo() + 1;
            case 7:
                return oooOOOo.OooOo() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    public static long OoooOOo(long j, long j2) {
        if (j2 < 0) {
            return OooOo0(j, j2) < 0 ? j : j - j2;
        }
        if (j >= 0) {
            return j % j2;
        }
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (OooOo0(j3, j2) < 0) {
            j2 = 0;
        }
        return j3 - j2;
    }

    public static boolean OoooOo0(Object obj, Collection collection) {
        collection.getClass();
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static final KSerializer OoooOoO(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        KSerializer Ooooo00 = Ooooo00(kClass);
        if (Ooooo00 != null) {
            return Ooooo00;
        }
        C8690OoooOo0.DxDJysLV5r(kClass);
        throw null;
    }

    public static final KSerializer OoooOoo(C8752eyd3OXAZgV eyd3oxazgv, KType kType) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        C8255OooO0o0.OooOOO0(kType, "type");
        KSerializer HISPj7KHQ7 = kotlinx.serialization.DxDJysLV5r.HISPj7KHQ7(eyd3oxazgv, kType, true);
        if (HISPj7KHQ7 != null) {
            return HISPj7KHQ7;
        }
        KClass eyd3OXAZgV = C8690OoooOo0.eyd3OXAZgV(kType);
        C8255OooO0o0.OooOOO0(eyd3OXAZgV, "<this>");
        C8690OoooOo0.DxDJysLV5r(eyd3OXAZgV);
        throw null;
    }

    public static final KSerializer Ooooo00(KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "<this>");
        KSerializer Wja3o2vx62 = C8691OoooOoO.Wja3o2vx62(kClass, new KSerializer[0]);
        return Wja3o2vx62 == null ? C8696OooooOO.Wja3o2vx62(kClass) : Wja3o2vx62;
    }

    public static final ArrayList Ooooo0o(C8752eyd3OXAZgV eyd3oxazgv, List list, boolean z) {
        ArrayList arrayList;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        C8255OooO0o0.OooOOO0(list, "typeArguments");
        if (z) {
            Iterable<KType> iterable = list;
            arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (KType OoooOoo : iterable) {
                arrayList.add(OoooOoo(eyd3oxazgv, OoooOoo));
            }
        } else {
            Iterable<KType> iterable2 = list;
            arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable2, 10));
            for (KType kType : iterable2) {
                C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
                C8255OooO0o0.OooOOO0(kType, "type");
                KSerializer HISPj7KHQ7 = kotlinx.serialization.DxDJysLV5r.HISPj7KHQ7(eyd3oxazgv, kType, false);
                if (HISPj7KHQ7 == null) {
                    return null;
                }
                arrayList.add(HISPj7KHQ7);
            }
        }
        return arrayList;
    }

    public static void OooooO0(View view, CharSequence charSequence) {
        view.setTooltipText(charSequence);
    }

    public static void OooooOO(int i, Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        if (i < objArr.length) {
            objArr[i] = null;
        }
    }

    public static final String OooooOo(C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj;
        if (eyd3oxazgv instanceof C8578SJowARcXwM) {
            return eyd3oxazgv.toString();
        }
        try {
            obj = Result.m4391constructorimpl(eyd3oxazgv + '@' + OooOooo(eyd3oxazgv));
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(th));
        }
        Throwable r2 = Result.m4394exceptionOrNullimpl(obj);
        String str = obj;
        if (r2 != null) {
            str = eyd3oxazgv.getClass().getName() + '@' + OooOooo(eyd3oxazgv);
        }
        return (String) str;
    }

    public static final Throwable Oooooo(Throwable th) {
        C8255OooO0o0.OooOOO0(th, "<this>");
        Throwable th2 = th;
        while (th2 instanceof CancellationException) {
            CancellationException cancellationException = (CancellationException) th2;
            if (C8255OooO0o0.OooO0o(th2, cancellationException.getCause())) {
                return th;
            }
            th2 = cancellationException.getCause();
        }
        return th2 == null ? th : th2;
    }

    public static String Oooooo0(int i, long j) {
        C5505OooOOO0.Oooo0OO(i, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i >= 2 && i <= 36);
        int i2 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i2 == 0) {
            return "0";
        }
        if (i2 > 0) {
            return Long.toString(j, i);
        }
        int i3 = 64;
        char[] cArr = new char[64];
        int i4 = i - 1;
        if ((i & i4) == 0) {
            int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i);
            do {
                i3--;
                cArr[i3] = Character.forDigit(((int) j) & i4, i);
                j >>>= numberOfTrailingZeros;
            } while (j != 0);
        } else {
            long OooOo = (i & 1) == 0 ? (j >>> 1) / ((long) (i >>> 1)) : OooOo(j, (long) i);
            long j2 = (long) i;
            int i5 = 63;
            cArr[63] = Character.forDigit((int) (j - (OooOo * j2)), i);
            while (OooOo > 0) {
                i5--;
                cArr[i5] = Character.forDigit((int) (OooOo % j2), i);
                OooOo /= j2;
            }
            i3 = i5;
        }
        return new String(cArr, i3, 64 - i3);
    }

    public static final void OoooooO(C7743SJowARcXwM sJowARcXwM, C7739HISPj7KHQ7 hISPj7KHQ7, int i) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        C7750eyd3OXAZgV DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, 1, (C7750eyd3OXAZgV) null);
        while (true) {
            try {
                int min = Math.min(i, DxDJysLV5r.cWbN6pumKk() - DxDJysLV5r.OooO0O0());
                C5505OooOOO0.o0000OoO(DxDJysLV5r, hISPj7KHQ7, min);
                i -= min;
                if (i > 0) {
                    DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, 1, DxDJysLV5r);
                } else {
                    return;
                }
            } finally {
                sJowARcXwM.eyd3OXAZgV();
            }
        }
    }

    public static final void Ooooooo(C7743SJowARcXwM sJowARcXwM, byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        C8255OooO0o0.OooOOO0(bArr, "src");
        C7750eyd3OXAZgV DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, 1, (C7750eyd3OXAZgV) null);
        while (true) {
            try {
                int min = Math.min(i2, DxDJysLV5r.cWbN6pumKk() - DxDJysLV5r.OooO0O0());
                C5505OooOOO0.o0000o0(DxDJysLV5r, bArr, i, min);
                i += min;
                i2 -= min;
                if (i2 > 0) {
                    DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, 1, DxDJysLV5r);
                } else {
                    return;
                }
            } finally {
                sJowARcXwM.eyd3OXAZgV();
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [kotlinx.coroutines.OyIbF7L6XB, oOOO0O0O.oO0oOoO0.OooOO0] */
    public static C8354OooOO0 OyIbF7L6XB() {
        ? oyIbF7L6XB = new kotlinx.coroutines.OyIbF7L6XB(true);
        oyIbF7L6XB.OoooO0O((C8395OoooOoO) null);
        return oyIbF7L6XB;
    }

    public abstract boolean OooOO0O(C2946cWbN6pumKk cwbn6pumkk, C2945Wja3o2vx62 wja3o2vx62, C2945Wja3o2vx62 wja3o2vx622);

    public abstract boolean OooOO0o(C2946cWbN6pumKk cwbn6pumkk, Object obj, Object obj2);

    public abstract boolean OooOOO0(C2946cWbN6pumKk cwbn6pumkk, C2944R7N8DF4OVS r7n8df4ovs, C2944R7N8DF4OVS r7n8df4ovs2);

    public abstract void OoooOO0(C2944R7N8DF4OVS r7n8df4ovs, C2944R7N8DF4OVS r7n8df4ovs2);

    public C9983R7N8DF4OVS R7N8DF4OVS(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            cWbN6pumKk(charSequence.charAt(i));
        }
        return this;
    }

    public abstract void o000oOoO(C2944R7N8DF4OVS r7n8df4ovs, Thread thread);
}
