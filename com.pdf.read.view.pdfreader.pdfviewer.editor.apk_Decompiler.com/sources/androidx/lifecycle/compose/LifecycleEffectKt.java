package androidx.lifecycle.compose;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;

public final class LifecycleEffectKt {
    private static final String LifecycleResumeEffectNoParamError = "LifecycleResumeEffect must provide one or more 'key' parameters that define the identity of the LifecycleResumeEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";
    private static final String LifecycleStartEffectNoParamError = "LifecycleStartEffect must provide one or more 'key' parameters that define the identity of the LifecycleStartEffect and determine when its previous effect coroutine should be cancelled and a new effect launched for the new key.";

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0070, code lost:
        if ((r15 & 2) != 0) goto L_0x0072;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00d8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleEventEffect(androidx.lifecycle.Lifecycle.Event r10, androidx.lifecycle.LifecycleOwner r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r13, int r14, int r15) {
        /*
            androidx.compose.runtime.DxDJysLV5r r13 = (androidx.compose.runtime.DxDJysLV5r) r13
            r0 = -709389590(0xffffffffd5b792ea, float:-2.52302024E13)
            r13.o0ooOOo(r0)
            r0 = r15 & 1
            r1 = 4
            if (r0 == 0) goto L_0x0010
            r0 = r14 | 6
            goto L_0x0020
        L_0x0010:
            r0 = r14 & 6
            if (r0 != 0) goto L_0x001f
            boolean r0 = r13.OooO0oO(r10)
            if (r0 == 0) goto L_0x001c
            r0 = r1
            goto L_0x001d
        L_0x001c:
            r0 = 2
        L_0x001d:
            r0 = r0 | r14
            goto L_0x0020
        L_0x001f:
            r0 = r14
        L_0x0020:
            r2 = r14 & 48
            if (r2 != 0) goto L_0x0034
            r2 = r15 & 2
            if (r2 != 0) goto L_0x0031
            boolean r2 = r13.OooO(r11)
            if (r2 == 0) goto L_0x0031
            r2 = 32
            goto L_0x0033
        L_0x0031:
            r2 = 16
        L_0x0033:
            r0 = r0 | r2
        L_0x0034:
            r2 = r15 & 4
            if (r2 == 0) goto L_0x003b
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x004b
        L_0x003b:
            r2 = r14 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L_0x004b
            boolean r2 = r13.OooO(r12)
            if (r2 == 0) goto L_0x0048
            r2 = 256(0x100, float:3.59E-43)
            goto L_0x004a
        L_0x0048:
            r2 = 128(0x80, float:1.794E-43)
        L_0x004a:
            r0 = r0 | r2
        L_0x004b:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L_0x005d
            boolean r2 = r13.OoooO0()
            if (r2 != 0) goto L_0x0058
            goto L_0x005d
        L_0x0058:
            r13.o0OoOo0()
        L_0x005b:
            r6 = r11
            goto L_0x00c4
        L_0x005d:
            r13.o00O0O()
            r2 = r14 & 1
            if (r2 == 0) goto L_0x0075
            boolean r2 = r13.Oooo0oO()
            if (r2 == 0) goto L_0x006b
            goto L_0x0075
        L_0x006b:
            r13.o0OoOo0()
            r2 = r15 & 2
            if (r2 == 0) goto L_0x0084
        L_0x0072:
            r0 = r0 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0084
        L_0x0075:
            r2 = r15 & 2
            if (r2 == 0) goto L_0x0084
            oOOO0O0O.o00oO0o.OoooOo0 r11 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r11 = r13.OooOOOO(r11)
            androidx.lifecycle.LifecycleOwner r11 = (androidx.lifecycle.LifecycleOwner) r11
            goto L_0x0072
        L_0x0084:
            r13.OooOoO0()
            androidx.lifecycle.Lifecycle$Event r2 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r10 == r2) goto L_0x00d8
            oOOO0O0O.o00oO0o.Oooo0oO r2 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r12, r13)
            r3 = 380955345(0x16b4ead1, float:2.9228758E-25)
            r13.o0ooOO0(r3)
            r0 = r0 & 14
            r3 = 0
            if (r0 != r1) goto L_0x009c
            r0 = 1
            goto L_0x009d
        L_0x009c:
            r0 = r3
        L_0x009d:
            boolean r1 = r13.OooO0oO(r2)
            r0 = r0 | r1
            boolean r1 = r13.OooO(r11)
            r0 = r0 | r1
            java.lang.Object r1 = r13.OooooOo()
            if (r0 != 0) goto L_0x00b3
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x00bb
        L_0x00b3:
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1 r1 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$1$1
            r1.<init>(r11, r10, r2)
            r13.o000000(r1)
        L_0x00bb:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r13.OooOo(r3)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r11, r1, r13)
            goto L_0x005b
        L_0x00c4:
            androidx.compose.runtime.OooO0Oo r11 = r13.OooOoo0()
            if (r11 == 0) goto L_0x00d7
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$2 r13 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleEventEffect$2
            r4 = r13
            r5 = r10
            r7 = r12
            r8 = r14
            r9 = r15
            r4.<init>(r5, r6, r7, r8, r9)
            r11.OooOoO0(r13)
        L_0x00d7:
            return
        L_0x00d8:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "LifecycleEventEffect cannot be used to listen for Lifecycle.Event.ON_DESTROY, since Compose disposes of the composition before ON_DESTROY observers are invoked."
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleEventEffect(androidx.lifecycle.Lifecycle$Event, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function0, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* access modifiers changed from: private */
    public static final Function0<Unit> LifecycleEventEffect$lambda$0(o00000O o00000o) {
        return (Function0) o00000o.getValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x006f, code lost:
        if ((r14 & 2) != 0) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleResumeEffect(java.lang.Object r9, androidx.lifecycle.LifecycleOwner r10, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r11, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r12, int r13, int r14) {
        /*
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r0 = 1220373486(0x48bd6bee, float:387935.44)
            r12.o0ooOOo(r0)
            r0 = r14 & 1
            if (r0 == 0) goto L_0x000f
            r0 = r13 | 6
            goto L_0x001f
        L_0x000f:
            r0 = r13 & 6
            if (r0 != 0) goto L_0x001e
            boolean r0 = r12.OooO(r9)
            if (r0 == 0) goto L_0x001b
            r0 = 4
            goto L_0x001c
        L_0x001b:
            r0 = 2
        L_0x001c:
            r0 = r0 | r13
            goto L_0x001f
        L_0x001e:
            r0 = r13
        L_0x001f:
            r1 = r13 & 48
            if (r1 != 0) goto L_0x0033
            r1 = r14 & 2
            if (r1 != 0) goto L_0x0030
            boolean r1 = r12.OooO(r10)
            if (r1 == 0) goto L_0x0030
            r1 = 32
            goto L_0x0032
        L_0x0030:
            r1 = 16
        L_0x0032:
            r0 = r0 | r1
        L_0x0033:
            r1 = r14 & 4
            if (r1 == 0) goto L_0x003a
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x004a
        L_0x003a:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L_0x004a
            boolean r1 = r12.OooO(r11)
            if (r1 == 0) goto L_0x0047
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0049
        L_0x0047:
            r1 = 128(0x80, float:1.794E-43)
        L_0x0049:
            r0 = r0 | r1
        L_0x004a:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L_0x005c
            boolean r1 = r12.OoooO0()
            if (r1 != 0) goto L_0x0057
            goto L_0x005c
        L_0x0057:
            r12.o0OoOo0()
        L_0x005a:
            r5 = r10
            goto L_0x00be
        L_0x005c:
            r12.o00O0O()
            r1 = r13 & 1
            if (r1 == 0) goto L_0x0074
            boolean r1 = r12.Oooo0oO()
            if (r1 == 0) goto L_0x006a
            goto L_0x0074
        L_0x006a:
            r12.o0OoOo0()
            r1 = r14 & 2
            if (r1 == 0) goto L_0x0083
        L_0x0071:
            r0 = r0 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0083
        L_0x0074:
            r1 = r14 & 2
            if (r1 == 0) goto L_0x0083
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r10 = r12.OooOOOO(r10)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
            goto L_0x0071
        L_0x0083:
            r12.OooOoO0()
            r1 = 1469999915(0x579e6b2b, float:3.4836624E14)
            r12.o0ooOO0(r1)
            boolean r1 = r12.OooO0oO(r9)
            boolean r2 = r12.OooO0oO(r10)
            r1 = r1 | r2
            java.lang.Object r2 = r12.OooooOo()
            if (r1 != 0) goto L_0x00a1
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r1) goto L_0x00ad
        L_0x00a1:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r1 = r10.getLifecycle()
            r2.<init>(r1)
            r12.o000000(r2)
        L_0x00ad:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r2 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r2
            r1 = 0
            r12.OooOo(r1)
            int r1 = r0 >> 3
            r1 = r1 & 14
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleResumeEffectImpl(r10, r2, r11, r12, r0)
            goto L_0x005a
        L_0x00be:
            androidx.compose.runtime.OooO0Oo r10 = r12.OooOoo0()
            if (r10 == 0) goto L_0x00d1
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$1 r12 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$1
            r3 = r12
            r4 = r9
            r6 = r11
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            r10.OooOoO0(r12)
        L_0x00d1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* access modifiers changed from: private */
    public static final void LifecycleResumeEffectImpl(LifecycleOwner lifecycleOwner, LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope, Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(912823238);
        if ((i & 6) == 0) {
            i2 = (dxDJysLV5r.OooO(lifecycleOwner) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= dxDJysLV5r.OooO(lifecycleResumePauseEffectScope) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= dxDJysLV5r.OooO(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0ooOO0(657407937);
            boolean OooO = ((i2 & 896) == 256) | dxDJysLV5r.OooO(lifecycleResumePauseEffectScope) | dxDJysLV5r.OooO(lifecycleOwner);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new LifecycleEffectKt$LifecycleResumeEffectImpl$1$1(lifecycleOwner, lifecycleResumePauseEffectScope, function1);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C3017OooOo.HISPj7KHQ7(lifecycleOwner, lifecycleResumePauseEffectScope, (Function1) OooooOo, dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleResumeEffectImpl$2(lifecycleOwner, lifecycleResumePauseEffectScope, function1, i));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x006f, code lost:
        if ((r14 & 2) != 0) goto L_0x0071;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleStartEffect(java.lang.Object r9, androidx.lifecycle.LifecycleOwner r10, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r11, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r12, int r13, int r14) {
        /*
            androidx.compose.runtime.DxDJysLV5r r12 = (androidx.compose.runtime.DxDJysLV5r) r12
            r0 = -1408314671(0xffffffffac0ed2d1, float:-2.029644E-12)
            r12.o0ooOOo(r0)
            r0 = r14 & 1
            if (r0 == 0) goto L_0x000f
            r0 = r13 | 6
            goto L_0x001f
        L_0x000f:
            r0 = r13 & 6
            if (r0 != 0) goto L_0x001e
            boolean r0 = r12.OooO(r9)
            if (r0 == 0) goto L_0x001b
            r0 = 4
            goto L_0x001c
        L_0x001b:
            r0 = 2
        L_0x001c:
            r0 = r0 | r13
            goto L_0x001f
        L_0x001e:
            r0 = r13
        L_0x001f:
            r1 = r13 & 48
            if (r1 != 0) goto L_0x0033
            r1 = r14 & 2
            if (r1 != 0) goto L_0x0030
            boolean r1 = r12.OooO(r10)
            if (r1 == 0) goto L_0x0030
            r1 = 32
            goto L_0x0032
        L_0x0030:
            r1 = 16
        L_0x0032:
            r0 = r0 | r1
        L_0x0033:
            r1 = r14 & 4
            if (r1 == 0) goto L_0x003a
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x004a
        L_0x003a:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L_0x004a
            boolean r1 = r12.OooO(r11)
            if (r1 == 0) goto L_0x0047
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0049
        L_0x0047:
            r1 = 128(0x80, float:1.794E-43)
        L_0x0049:
            r0 = r0 | r1
        L_0x004a:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L_0x005c
            boolean r1 = r12.OoooO0()
            if (r1 != 0) goto L_0x0057
            goto L_0x005c
        L_0x0057:
            r12.o0OoOo0()
        L_0x005a:
            r5 = r10
            goto L_0x00be
        L_0x005c:
            r12.o00O0O()
            r1 = r13 & 1
            if (r1 == 0) goto L_0x0074
            boolean r1 = r12.Oooo0oO()
            if (r1 == 0) goto L_0x006a
            goto L_0x0074
        L_0x006a:
            r12.o0OoOo0()
            r1 = r14 & 2
            if (r1 == 0) goto L_0x0083
        L_0x0071:
            r0 = r0 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0083
        L_0x0074:
            r1 = r14 & 2
            if (r1 == 0) goto L_0x0083
            oOOO0O0O.o00oO0o.OoooOo0 r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r10 = r12.OooOOOO(r10)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
            goto L_0x0071
        L_0x0083:
            r12.OooOoO0()
            r1 = -1877970380(0xffffffff90107234, float:-2.848697E-29)
            r12.o0ooOO0(r1)
            boolean r1 = r12.OooO0oO(r9)
            boolean r2 = r12.OooO0oO(r10)
            r1 = r1 | r2
            java.lang.Object r2 = r12.OooooOo()
            if (r1 != 0) goto L_0x00a1
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r1) goto L_0x00ad
        L_0x00a1:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r1 = r10.getLifecycle()
            r2.<init>(r1)
            r12.o000000(r2)
        L_0x00ad:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r2 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r2
            r1 = 0
            r12.OooOo(r1)
            int r1 = r0 >> 3
            r1 = r1 & 14
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            LifecycleStartEffectImpl(r10, r2, r11, r12, r0)
            goto L_0x005a
        L_0x00be:
            androidx.compose.runtime.OooO0Oo r10 = r12.OooOoo0()
            if (r10 == 0) goto L_0x00d1
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$1 r12 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$1
            r3 = r12
            r4 = r9
            r6 = r11
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8)
            r10.OooOoO0(r12)
        L_0x00d1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* access modifiers changed from: private */
    public static final void LifecycleStartEffectImpl(LifecycleOwner lifecycleOwner, LifecycleStartStopEffectScope lifecycleStartStopEffectScope, Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(228371534);
        if ((i & 6) == 0) {
            i2 = (dxDJysLV5r.OooO(lifecycleOwner) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= dxDJysLV5r.OooO(lifecycleStartStopEffectScope) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= dxDJysLV5r.OooO(function1) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0ooOO0(-1076218333);
            boolean OooO = ((i2 & 896) == 256) | dxDJysLV5r.OooO(lifecycleStartStopEffectScope) | dxDJysLV5r.OooO(lifecycleOwner);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new LifecycleEffectKt$LifecycleStartEffectImpl$1$1(lifecycleOwner, lifecycleStartStopEffectScope, function1);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C3017OooOo.HISPj7KHQ7(lifecycleOwner, lifecycleStartStopEffectScope, (Function1) OooooOo, dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleStartEffectImpl$2(lifecycleOwner, lifecycleStartStopEffectScope, function1, i));
        }
    }

    public static final void LifecycleResumeEffect(Object obj, Object obj2, LifecycleOwner lifecycleOwner, Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        LifecycleOwner lifecycleOwner2;
        LifecycleOwner lifecycleOwner3;
        Object OooooOo;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(752680142);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (dxDJysLV5r.OooO(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= dxDJysLV5r.OooO(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) != 0 || !dxDJysLV5r.OooO(lifecycleOwner)) ? 128 : 256;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= dxDJysLV5r.OooO(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if ((i & 1) != 0 && !dxDJysLV5r.Oooo0oO()) {
                dxDJysLV5r.o0OoOo0();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                lifecycleOwner3 = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i3 &= -897;
                dxDJysLV5r.OooOoO0();
                dxDJysLV5r.o0ooOO0(1470098545);
                boolean OooO0oO = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2) | dxDJysLV5r.OooO0oO(lifecycleOwner3);
                OooooOo = dxDJysLV5r.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new LifecycleResumePauseEffectScope(lifecycleOwner3.getLifecycle());
                    dxDJysLV5r.o000000(OooooOo);
                }
                dxDJysLV5r.OooOo(false);
                LifecycleResumeEffectImpl(lifecycleOwner3, (LifecycleResumePauseEffectScope) OooooOo, function1, dxDJysLV5r, ((i3 >> 3) & 896) | ((i3 >> 6) & 14));
                lifecycleOwner2 = lifecycleOwner3;
            }
            lifecycleOwner3 = lifecycleOwner;
            dxDJysLV5r.OooOoO0();
            dxDJysLV5r.o0ooOO0(1470098545);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2) | dxDJysLV5r.OooO0oO(lifecycleOwner3);
            OooooOo = dxDJysLV5r.OooooOo();
            OooooOo = new LifecycleResumePauseEffectScope(lifecycleOwner3.getLifecycle());
            dxDJysLV5r.o000000(OooooOo);
            dxDJysLV5r.OooOo(false);
            LifecycleResumeEffectImpl(lifecycleOwner3, (LifecycleResumePauseEffectScope) OooooOo, function1, dxDJysLV5r, ((i3 >> 3) & 896) | ((i3 >> 6) & 14));
            lifecycleOwner2 = lifecycleOwner3;
        } else {
            dxDJysLV5r.o0OoOo0();
            lifecycleOwner2 = lifecycleOwner;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleResumeEffect$2(obj, obj2, lifecycleOwner2, function1, i, i2));
        }
    }

    public static final void LifecycleStartEffect(Object obj, Object obj2, LifecycleOwner lifecycleOwner, Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        LifecycleOwner lifecycleOwner2;
        LifecycleOwner lifecycleOwner3;
        Object OooooOo;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(696924721);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (dxDJysLV5r.OooO(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= dxDJysLV5r.OooO(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) != 0 || !dxDJysLV5r.OooO(lifecycleOwner)) ? 128 : 256;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= dxDJysLV5r.OooO(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if ((i & 1) != 0 && !dxDJysLV5r.Oooo0oO()) {
                dxDJysLV5r.o0OoOo0();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                lifecycleOwner3 = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
                i3 &= -897;
                dxDJysLV5r.OooOoO0();
                dxDJysLV5r.o0ooOO0(-1877873222);
                boolean OooO0oO = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2) | dxDJysLV5r.OooO0oO(lifecycleOwner3);
                OooooOo = dxDJysLV5r.OooooOo();
                if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo = new LifecycleStartStopEffectScope(lifecycleOwner3.getLifecycle());
                    dxDJysLV5r.o000000(OooooOo);
                }
                dxDJysLV5r.OooOo(false);
                LifecycleStartEffectImpl(lifecycleOwner3, (LifecycleStartStopEffectScope) OooooOo, function1, dxDJysLV5r, ((i3 >> 3) & 896) | ((i3 >> 6) & 14));
                lifecycleOwner2 = lifecycleOwner3;
            }
            lifecycleOwner3 = lifecycleOwner;
            dxDJysLV5r.OooOoO0();
            dxDJysLV5r.o0ooOO0(-1877873222);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(obj) | dxDJysLV5r.OooO0oO(obj2) | dxDJysLV5r.OooO0oO(lifecycleOwner3);
            OooooOo = dxDJysLV5r.OooooOo();
            OooooOo = new LifecycleStartStopEffectScope(lifecycleOwner3.getLifecycle());
            dxDJysLV5r.o000000(OooooOo);
            dxDJysLV5r.OooOo(false);
            LifecycleStartEffectImpl(lifecycleOwner3, (LifecycleStartStopEffectScope) OooooOo, function1, dxDJysLV5r, ((i3 >> 3) & 896) | ((i3 >> 6) & 14));
            lifecycleOwner2 = lifecycleOwner3;
        } else {
            dxDJysLV5r.o0OoOo0();
            lifecycleOwner2 = lifecycleOwner;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleStartEffect$2(obj, obj2, lifecycleOwner2, function1, i, i2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00a8, code lost:
        if ((r17 & 8) != 0) goto L_0x00aa;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleResumeEffect(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12, androidx.lifecycle.LifecycleOwner r13, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r14, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r15, int r16, int r17) {
        /*
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r16
            r0 = r15
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r4 = -485941842(0xffffffffe3091dae, float:-2.5293426E21)
            r0.o0ooOOo(r4)
            r4 = r17 & 1
            if (r4 == 0) goto L_0x0016
            r4 = r6 | 6
            goto L_0x0026
        L_0x0016:
            r4 = r6 & 6
            if (r4 != 0) goto L_0x0025
            boolean r4 = r0.OooO(r10)
            if (r4 == 0) goto L_0x0022
            r4 = 4
            goto L_0x0023
        L_0x0022:
            r4 = 2
        L_0x0023:
            r4 = r4 | r6
            goto L_0x0026
        L_0x0025:
            r4 = r6
        L_0x0026:
            r7 = r17 & 2
            if (r7 == 0) goto L_0x002d
            r4 = r4 | 48
            goto L_0x003d
        L_0x002d:
            r7 = r6 & 48
            if (r7 != 0) goto L_0x003d
            boolean r7 = r0.OooO(r11)
            if (r7 == 0) goto L_0x003a
            r7 = 32
            goto L_0x003c
        L_0x003a:
            r7 = 16
        L_0x003c:
            r4 = r4 | r7
        L_0x003d:
            r7 = r17 & 4
            if (r7 == 0) goto L_0x0044
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L_0x0054
        L_0x0044:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L_0x0054
            boolean r7 = r0.OooO(r12)
            if (r7 == 0) goto L_0x0051
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0053
        L_0x0051:
            r7 = 128(0x80, float:1.794E-43)
        L_0x0053:
            r4 = r4 | r7
        L_0x0054:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L_0x006b
            r7 = r17 & 8
            if (r7 != 0) goto L_0x0066
            r7 = r13
            boolean r8 = r0.OooO(r13)
            if (r8 == 0) goto L_0x0067
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x0069
        L_0x0066:
            r7 = r13
        L_0x0067:
            r8 = 1024(0x400, float:1.435E-42)
        L_0x0069:
            r4 = r4 | r8
            goto L_0x006c
        L_0x006b:
            r7 = r13
        L_0x006c:
            r8 = r17 & 16
            if (r8 == 0) goto L_0x0073
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0083
        L_0x0073:
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L_0x0083
            boolean r8 = r0.OooO(r14)
            if (r8 == 0) goto L_0x0080
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0082
        L_0x0080:
            r8 = 8192(0x2000, float:1.14794E-41)
        L_0x0082:
            r4 = r4 | r8
        L_0x0083:
            r8 = r4 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r8 != r9) goto L_0x0095
            boolean r8 = r0.OoooO0()
            if (r8 != 0) goto L_0x0090
            goto L_0x0095
        L_0x0090:
            r0.o0OoOo0()
        L_0x0093:
            r4 = r7
            goto L_0x0103
        L_0x0095:
            r0.o00O0O()
            r8 = r6 & 1
            if (r8 == 0) goto L_0x00ad
            boolean r8 = r0.Oooo0oO()
            if (r8 == 0) goto L_0x00a3
            goto L_0x00ad
        L_0x00a3:
            r0.o0OoOo0()
            r8 = r17 & 8
            if (r8 == 0) goto L_0x00bc
        L_0x00aa:
            r4 = r4 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x00bc
        L_0x00ad:
            r8 = r17 & 8
            if (r8 == 0) goto L_0x00bc
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r7 = r0.OooOOOO(r7)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
            goto L_0x00aa
        L_0x00bc:
            r0.OooOoO0()
            r8 = 1470200343(0x57a17a17, float:3.55091488E14)
            r0.o0ooOO0(r8)
            boolean r8 = r0.OooO0oO(r10)
            boolean r9 = r0.OooO0oO(r11)
            r8 = r8 | r9
            boolean r9 = r0.OooO0oO(r12)
            r8 = r8 | r9
            boolean r9 = r0.OooO0oO(r7)
            r8 = r8 | r9
            java.lang.Object r9 = r0.OooooOo()
            if (r8 != 0) goto L_0x00e4
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r8) goto L_0x00f0
        L_0x00e4:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r9 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r8 = r7.getLifecycle()
            r9.<init>(r8)
            r0.o000000(r9)
        L_0x00f0:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r9 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r9
            r8 = 0
            r0.OooOo(r8)
            int r8 = r4 >> 9
            r8 = r8 & 14
            int r4 = r4 >> 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | r8
            LifecycleResumeEffectImpl(r7, r9, r14, r0, r4)
            goto L_0x0093
        L_0x0103:
            androidx.compose.runtime.OooO0Oo r8 = r0.OooOoo0()
            if (r8 == 0) goto L_0x011a
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$3 r9 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$3
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.OooOoO0(r9)
        L_0x011a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00a8, code lost:
        if ((r17 & 8) != 0) goto L_0x00aa;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleStartEffect(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12, androidx.lifecycle.LifecycleOwner r13, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r14, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r15, int r16, int r17) {
        /*
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r16
            r0 = r15
            androidx.compose.runtime.DxDJysLV5r r0 = (androidx.compose.runtime.DxDJysLV5r) r0
            r4 = 574812561(0x2242f191, float:2.6419787E-18)
            r0.o0ooOOo(r4)
            r4 = r17 & 1
            if (r4 == 0) goto L_0x0016
            r4 = r6 | 6
            goto L_0x0026
        L_0x0016:
            r4 = r6 & 6
            if (r4 != 0) goto L_0x0025
            boolean r4 = r0.OooO(r10)
            if (r4 == 0) goto L_0x0022
            r4 = 4
            goto L_0x0023
        L_0x0022:
            r4 = 2
        L_0x0023:
            r4 = r4 | r6
            goto L_0x0026
        L_0x0025:
            r4 = r6
        L_0x0026:
            r7 = r17 & 2
            if (r7 == 0) goto L_0x002d
            r4 = r4 | 48
            goto L_0x003d
        L_0x002d:
            r7 = r6 & 48
            if (r7 != 0) goto L_0x003d
            boolean r7 = r0.OooO(r11)
            if (r7 == 0) goto L_0x003a
            r7 = 32
            goto L_0x003c
        L_0x003a:
            r7 = 16
        L_0x003c:
            r4 = r4 | r7
        L_0x003d:
            r7 = r17 & 4
            if (r7 == 0) goto L_0x0044
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L_0x0054
        L_0x0044:
            r7 = r6 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L_0x0054
            boolean r7 = r0.OooO(r12)
            if (r7 == 0) goto L_0x0051
            r7 = 256(0x100, float:3.59E-43)
            goto L_0x0053
        L_0x0051:
            r7 = 128(0x80, float:1.794E-43)
        L_0x0053:
            r4 = r4 | r7
        L_0x0054:
            r7 = r6 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L_0x006b
            r7 = r17 & 8
            if (r7 != 0) goto L_0x0066
            r7 = r13
            boolean r8 = r0.OooO(r13)
            if (r8 == 0) goto L_0x0067
            r8 = 2048(0x800, float:2.87E-42)
            goto L_0x0069
        L_0x0066:
            r7 = r13
        L_0x0067:
            r8 = 1024(0x400, float:1.435E-42)
        L_0x0069:
            r4 = r4 | r8
            goto L_0x006c
        L_0x006b:
            r7 = r13
        L_0x006c:
            r8 = r17 & 16
            if (r8 == 0) goto L_0x0073
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L_0x0083
        L_0x0073:
            r8 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L_0x0083
            boolean r8 = r0.OooO(r14)
            if (r8 == 0) goto L_0x0080
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0082
        L_0x0080:
            r8 = 8192(0x2000, float:1.14794E-41)
        L_0x0082:
            r4 = r4 | r8
        L_0x0083:
            r8 = r4 & 9363(0x2493, float:1.312E-41)
            r9 = 9362(0x2492, float:1.3119E-41)
            if (r8 != r9) goto L_0x0095
            boolean r8 = r0.OoooO0()
            if (r8 != 0) goto L_0x0090
            goto L_0x0095
        L_0x0090:
            r0.o0OoOo0()
        L_0x0093:
            r4 = r7
            goto L_0x0103
        L_0x0095:
            r0.o00O0O()
            r8 = r6 & 1
            if (r8 == 0) goto L_0x00ad
            boolean r8 = r0.Oooo0oO()
            if (r8 == 0) goto L_0x00a3
            goto L_0x00ad
        L_0x00a3:
            r0.o0OoOo0()
            r8 = r17 & 8
            if (r8 == 0) goto L_0x00bc
        L_0x00aa:
            r4 = r4 & -7169(0xffffffffffffe3ff, float:NaN)
            goto L_0x00bc
        L_0x00ad:
            r8 = r17 & 8
            if (r8 == 0) goto L_0x00bc
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r7 = r0.OooOOOO(r7)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
            goto L_0x00aa
        L_0x00bc:
            r0.OooOoO0()
            r8 = -1877772704(0xffffffff90137660, float:-2.908183E-29)
            r0.o0ooOO0(r8)
            boolean r8 = r0.OooO0oO(r10)
            boolean r9 = r0.OooO0oO(r11)
            r8 = r8 | r9
            boolean r9 = r0.OooO0oO(r12)
            r8 = r8 | r9
            boolean r9 = r0.OooO0oO(r7)
            r8 = r8 | r9
            java.lang.Object r9 = r0.OooooOo()
            if (r8 != 0) goto L_0x00e4
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r8) goto L_0x00f0
        L_0x00e4:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r9 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r8 = r7.getLifecycle()
            r9.<init>(r8)
            r0.o000000(r9)
        L_0x00f0:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r9 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r9
            r8 = 0
            r0.OooOo(r8)
            int r8 = r4 >> 9
            r8 = r8 & 14
            int r4 = r4 >> 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | r8
            LifecycleStartEffectImpl(r7, r9, r14, r0, r4)
            goto L_0x0093
        L_0x0103:
            androidx.compose.runtime.OooO0Oo r8 = r0.OooOoo0()
            if (r8 == 0) goto L_0x011a
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$3 r9 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$3
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r14
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.OooOoO0(r9)
        L_0x011a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object, java.lang.Object, java.lang.Object, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0083, code lost:
        if ((r13 & 2) != 0) goto L_0x0085;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00bb A[LOOP:1: B:47:0x00b9->B:48:0x00bb, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleResumeEffect(java.lang.Object[] r8, androidx.lifecycle.LifecycleOwner r9, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleResumePauseEffectScope, ? extends androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult> r10, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r11, int r12, int r13) {
        /*
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r0 = -781756895(0xffffffffd1675621, float:-6.2098903E10)
            r11.o0ooOOo(r0)
            r0 = r12 & 48
            if (r0 != 0) goto L_0x001d
            r0 = r13 & 2
            if (r0 != 0) goto L_0x0019
            boolean r0 = r11.OooO(r9)
            if (r0 == 0) goto L_0x0019
            r0 = 32
            goto L_0x001b
        L_0x0019:
            r0 = 16
        L_0x001b:
            r0 = r0 | r12
            goto L_0x001e
        L_0x001d:
            r0 = r12
        L_0x001e:
            r1 = r13 & 4
            if (r1 == 0) goto L_0x0025
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x0035
        L_0x0025:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L_0x0035
            boolean r1 = r11.OooO(r10)
            if (r1 == 0) goto L_0x0032
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0034
        L_0x0032:
            r1 = 128(0x80, float:1.794E-43)
        L_0x0034:
            r0 = r0 | r1
        L_0x0035:
            int r1 = r8.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 1470289652(0x57a2d6f4, float:3.58088201E14)
            r11.o00Ooo(r2, r1)
            int r1 = r8.length
            r2 = 0
            r3 = r2
        L_0x0043:
            if (r3 >= r1) goto L_0x0054
            r4 = r8[r3]
            boolean r4 = r11.OooO(r4)
            if (r4 == 0) goto L_0x004f
            r4 = 4
            goto L_0x0050
        L_0x004f:
            r4 = r2
        L_0x0050:
            r0 = r0 | r4
            int r3 = r3 + 1
            goto L_0x0043
        L_0x0054:
            r11.OooOo(r2)
            r1 = r0 & 14
            if (r1 != 0) goto L_0x005d
            r0 = r0 | 2
        L_0x005d:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r1 != r3) goto L_0x0070
            boolean r1 = r11.OoooO0()
            if (r1 != 0) goto L_0x006a
            goto L_0x0070
        L_0x006a:
            r11.o0OoOo0()
        L_0x006d:
            r4 = r9
            goto L_0x00ed
        L_0x0070:
            r11.o00O0O()
            r1 = r12 & 1
            if (r1 == 0) goto L_0x0088
            boolean r1 = r11.Oooo0oO()
            if (r1 == 0) goto L_0x007e
            goto L_0x0088
        L_0x007e:
            r11.o0OoOo0()
            r1 = r13 & 2
            if (r1 == 0) goto L_0x0097
        L_0x0085:
            r0 = r0 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0097
        L_0x0088:
            r1 = r13 & 2
            if (r1 == 0) goto L_0x0097
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r9 = r11.OooOOOO(r9)
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            goto L_0x0085
        L_0x0097:
            r11.OooOoO0()
            oOOO0O0O.oO0oOO0O.OooO r1 = new oOOO0O0O.oO0oOO0O.OooO
            r3 = 2
            r1.<init>(r3)
            r1.Wja3o2vx62(r8)
            r1.HISPj7KHQ7(r9)
            int r3 = r1.eyd3OXAZgV()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object[] r1 = r1.DxDJysLV5r(r3)
            r3 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r11.o0ooOO0(r3)
            int r3 = r1.length
            r4 = r2
            r5 = r4
        L_0x00b9:
            if (r4 >= r3) goto L_0x00c5
            r6 = r1[r4]
            boolean r6 = r11.OooO0oO(r6)
            r5 = r5 | r6
            int r4 = r4 + 1
            goto L_0x00b9
        L_0x00c5:
            java.lang.Object r1 = r11.OooooOo()
            if (r5 != 0) goto L_0x00d1
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x00dd
        L_0x00d1:
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r1 = new androidx.lifecycle.compose.LifecycleResumePauseEffectScope
            androidx.lifecycle.Lifecycle r3 = r9.getLifecycle()
            r1.<init>(r3)
            r11.o000000(r1)
        L_0x00dd:
            r11.OooOo(r2)
            androidx.lifecycle.compose.LifecycleResumePauseEffectScope r1 = (androidx.lifecycle.compose.LifecycleResumePauseEffectScope) r1
            int r2 = r0 >> 3
            r2 = r2 & 14
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            LifecycleResumeEffectImpl(r9, r1, r10, r11, r0)
            goto L_0x006d
        L_0x00ed:
            androidx.compose.runtime.OooO0Oo r9 = r11.OooOoo0()
            if (r9 == 0) goto L_0x0100
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$4 r11 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleResumeEffect$4
            r2 = r11
            r3 = r8
            r5 = r10
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r9.OooOoO0(r11)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleResumeEffect(java.lang.Object[], androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0083, code lost:
        if ((r13 & 2) != 0) goto L_0x0085;
     */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00bb A[LOOP:1: B:47:0x00b9->B:48:0x00bb, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void LifecycleStartEffect(java.lang.Object[] r8, androidx.lifecycle.LifecycleOwner r9, kotlin.jvm.functions.Function1<? super androidx.lifecycle.compose.LifecycleStartStopEffectScope, ? extends androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult> r10, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r11, int r12, int r13) {
        /*
            androidx.compose.runtime.DxDJysLV5r r11 = (androidx.compose.runtime.DxDJysLV5r) r11
            r0 = -1510305724(0xffffffffa5fa9044, float:-4.3465845E-16)
            r11.o0ooOOo(r0)
            r0 = r12 & 48
            if (r0 != 0) goto L_0x001d
            r0 = r13 & 2
            if (r0 != 0) goto L_0x0019
            boolean r0 = r11.OooO(r9)
            if (r0 == 0) goto L_0x0019
            r0 = 32
            goto L_0x001b
        L_0x0019:
            r0 = 16
        L_0x001b:
            r0 = r0 | r12
            goto L_0x001e
        L_0x001d:
            r0 = r12
        L_0x001e:
            r1 = r13 & 4
            if (r1 == 0) goto L_0x0025
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L_0x0035
        L_0x0025:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L_0x0035
            boolean r1 = r11.OooO(r10)
            if (r1 == 0) goto L_0x0032
            r1 = 256(0x100, float:3.59E-43)
            goto L_0x0034
        L_0x0032:
            r1 = 128(0x80, float:1.794E-43)
        L_0x0034:
            r0 = r0 | r1
        L_0x0035:
            int r1 = r8.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = -1877684705(0xffffffff9014ce1f, float:-2.9346643E-29)
            r11.o00Ooo(r2, r1)
            int r1 = r8.length
            r2 = 0
            r3 = r2
        L_0x0043:
            if (r3 >= r1) goto L_0x0054
            r4 = r8[r3]
            boolean r4 = r11.OooO(r4)
            if (r4 == 0) goto L_0x004f
            r4 = 4
            goto L_0x0050
        L_0x004f:
            r4 = r2
        L_0x0050:
            r0 = r0 | r4
            int r3 = r3 + 1
            goto L_0x0043
        L_0x0054:
            r11.OooOo(r2)
            r1 = r0 & 14
            if (r1 != 0) goto L_0x005d
            r0 = r0 | 2
        L_0x005d:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r1 != r3) goto L_0x0070
            boolean r1 = r11.OoooO0()
            if (r1 != 0) goto L_0x006a
            goto L_0x0070
        L_0x006a:
            r11.o0OoOo0()
        L_0x006d:
            r4 = r9
            goto L_0x00ed
        L_0x0070:
            r11.o00O0O()
            r1 = r12 & 1
            if (r1 == 0) goto L_0x0088
            boolean r1 = r11.Oooo0oO()
            if (r1 == 0) goto L_0x007e
            goto L_0x0088
        L_0x007e:
            r11.o0OoOo0()
            r1 = r13 & 2
            if (r1 == 0) goto L_0x0097
        L_0x0085:
            r0 = r0 & -113(0xffffffffffffff8f, float:NaN)
            goto L_0x0097
        L_0x0088:
            r1 = r13 & 2
            if (r1 == 0) goto L_0x0097
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            java.lang.Object r9 = r11.OooOOOO(r9)
            androidx.lifecycle.LifecycleOwner r9 = (androidx.lifecycle.LifecycleOwner) r9
            goto L_0x0085
        L_0x0097:
            r11.OooOoO0()
            oOOO0O0O.oO0oOO0O.OooO r1 = new oOOO0O0O.oO0oOO0O.OooO
            r3 = 2
            r1.<init>(r3)
            r1.Wja3o2vx62(r8)
            r1.HISPj7KHQ7(r9)
            int r3 = r1.eyd3OXAZgV()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object[] r1 = r1.DxDJysLV5r(r3)
            r3 = -568225417(0xffffffffde219177, float:-2.91055434E18)
            r11.o0ooOO0(r3)
            int r3 = r1.length
            r4 = r2
            r5 = r4
        L_0x00b9:
            if (r4 >= r3) goto L_0x00c5
            r6 = r1[r4]
            boolean r6 = r11.OooO0oO(r6)
            r5 = r5 | r6
            int r4 = r4 + 1
            goto L_0x00b9
        L_0x00c5:
            java.lang.Object r1 = r11.OooooOo()
            if (r5 != 0) goto L_0x00d1
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x00dd
        L_0x00d1:
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r1 = new androidx.lifecycle.compose.LifecycleStartStopEffectScope
            androidx.lifecycle.Lifecycle r3 = r9.getLifecycle()
            r1.<init>(r3)
            r11.o000000(r1)
        L_0x00dd:
            r11.OooOo(r2)
            androidx.lifecycle.compose.LifecycleStartStopEffectScope r1 = (androidx.lifecycle.compose.LifecycleStartStopEffectScope) r1
            int r2 = r0 >> 3
            r2 = r2 & 14
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            LifecycleStartEffectImpl(r9, r1, r10, r11, r0)
            goto L_0x006d
        L_0x00ed:
            androidx.compose.runtime.OooO0Oo r9 = r11.OooOoo0()
            if (r9 == 0) goto L_0x0100
            androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$4 r11 = new androidx.lifecycle.compose.LifecycleEffectKt$LifecycleStartEffect$4
            r2 = r11
            r3 = r8
            r5 = r10
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            r9.OooOoO0(r11)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.compose.LifecycleEffectKt.LifecycleStartEffect(java.lang.Object[], androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    @C8197BsUTWEAMAI
    public static final void LifecycleResumeEffect(LifecycleOwner lifecycleOwner, Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-747476210);
        int i3 = i & 1;
        if (i3 != 0 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if (i3 != 0 && !dxDJysLV5r.Oooo0oO()) {
                dxDJysLV5r.o0OoOo0();
                int i4 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            }
            dxDJysLV5r.OooOoO0();
            throw new IllegalStateException(LifecycleResumeEffectNoParamError.toString());
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleResumeEffect$5(lifecycleOwner, function1, i, i2));
        }
    }

    @C8197BsUTWEAMAI
    public static final void LifecycleStartEffect(LifecycleOwner lifecycleOwner, Function1<? super LifecycleStartStopEffectScope, ? extends LifecycleStopOrDisposeEffectResult> function1, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-50807951);
        int i3 = i & 1;
        if (i3 != 0 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if (i3 != 0 && !dxDJysLV5r.Oooo0oO()) {
                dxDJysLV5r.o0OoOo0();
                int i4 = i2 & 1;
            } else if ((i2 & 1) != 0) {
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) dxDJysLV5r.OooOOOO(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            }
            dxDJysLV5r.OooOoO0();
            throw new IllegalStateException(LifecycleStartEffectNoParamError.toString());
        }
        dxDJysLV5r.o0OoOo0();
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LifecycleEffectKt$LifecycleStartEffect$5(lifecycleOwner, function1, i, i2));
        }
    }
}
