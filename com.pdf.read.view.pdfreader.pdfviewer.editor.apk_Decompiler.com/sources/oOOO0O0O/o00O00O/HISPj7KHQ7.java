package oOOO0O0O.o00O00O;

import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.ExtractedText;
import androidx.compose.foundation.gestures.cWbN6pumKk;
import com.five_corp.ad.internal.exception.a;
import com.five_corp.ad.internal.n;
import com.google.common.collect.o0Oo0oo;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.C7031OooOo0o;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.internal.WriteMode;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1189OooOoo;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0Ooo.C5272o000o0o0;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0o000O.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oo0oo.C8604DxDJysLV5r;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8609OyIbF7L6XB;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class HISPj7KHQ7 implements Wja3o2vx62 {
    public static final void BsUTWEAMAI(String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        Log.w("AdAutoLogger", str);
    }

    public static final void DxDJysLV5r(String str) {
        C8255OooO0o0.OooOOO0(str, "msg");
        Log.d("AdAutoLogger", str);
    }

    public static final SerialDescriptor OooO(SerialDescriptor serialDescriptor, C8752eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "module");
        if (!C8255OooO0o0.OooO0o(serialDescriptor.getKind(), C8609OyIbF7L6XB.HISPj7KHQ7)) {
            return serialDescriptor.isInline() ? OooO(serialDescriptor.cWbN6pumKk(0), eyd3oxazgv) : serialDescriptor;
        }
        KClass OooOo0O = oOOO0O0O.oOOO0OO0.Wja3o2vx62.OooOo0O(serialDescriptor);
        if (OooOo0O == null) {
            return serialDescriptor;
        }
        eyd3oxazgv.Wja3o2vx62(OooOo0O, EmptyList.INSTANCE);
        return serialDescriptor;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00c8 A[LOOP:2: B:32:0x00b9->B:35:0x00c8, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ce A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x009d A[EDGE_INSN: B:43:0x009d->B:28:0x009d ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0044 A[EDGE_INSN: B:44:0x0044->B:15:0x0044 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    public static final java.lang.Object OooO00o(oOOO0O0O.o000OO.Wja3o2vx62 r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            boolean r0 = r15 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.c = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.b$b
            r0.<init>(r15)
        L_0x0018:
            java.lang.Object r15 = r0.f6764b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            r4 = 0
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L_0x0041
            if (r2 == r3) goto L_0x0039
            if (r2 != r5) goto L_0x0031
            java.lang.Object r14 = r0.a
            oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x00ae
        L_0x0031:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0039:
            java.lang.Object r14 = r0.a
            oOOO0O0O.o000OO.Wja3o2vx62 r14 = (oOOO0O0O.o000OO.Wja3o2vx62) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x0054
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
        L_0x0044:
            androidx.compose.ui.input.pointer.PointerEventPass r15 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            r0.a = r14
            r0.c = r3
            androidx.compose.ui.input.pointer.eyd3OXAZgV r14 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r14
            java.lang.Object r15 = r14.Wja3o2vx62(r15, r0)
            if (r15 != r1) goto L_0x0054
            goto L_0x00d6
        L_0x0054:
            oOOO0O0O.o000OO.OooO0O0 r15 = (oOOO0O0O.o000OO.OooO0O0) r15
            java.util.List r2 = r15.Wja3o2vx62()
            int r7 = r2.size()
            r8 = r6
        L_0x005f:
            if (r8 >= r7) goto L_0x00ce
            java.lang.Object r9 = r2.get(r8)
            oOOO0O0O.o000OO.OooO0oO r9 = (oOOO0O0O.o000OO.C1415OooO0oO) r9
            boolean r9 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0oo(r9)
            if (r9 != 0) goto L_0x00cb
            java.util.List r15 = r15.Wja3o2vx62()
            int r2 = r15.size()
            r7 = r6
        L_0x0076:
            if (r7 >= r2) goto L_0x009f
            java.lang.Object r8 = r15.get(r7)
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r9 = r8.OooO0OO()
            if (r9 != 0) goto L_0x009d
            r9 = r14
            androidx.compose.ui.input.pointer.eyd3OXAZgV r9 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r9
            androidx.compose.ui.input.pointer.DxDJysLV5r r10 = r9.o0000OO0
            long r10 = r10.boundsSize
            androidx.compose.ui.input.pointer.DxDJysLV5r r9 = r9.o0000OO0
            long r12 = r9.o00ooo()
            boolean r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo00O(r8, r10, r12)
            if (r8 == 0) goto L_0x009a
            goto L_0x009d
        L_0x009a:
            int r7 = r7 + 1
            goto L_0x0076
        L_0x009d:
            r1 = r4
            goto L_0x00d6
        L_0x009f:
            androidx.compose.ui.input.pointer.PointerEventPass r15 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            r0.a = r14
            r0.c = r5
            androidx.compose.ui.input.pointer.eyd3OXAZgV r14 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r14
            java.lang.Object r15 = r14.Wja3o2vx62(r15, r0)
            if (r15 != r1) goto L_0x00ae
            goto L_0x00d6
        L_0x00ae:
            oOOO0O0O.o000OO.OooO0O0 r15 = (oOOO0O0O.o000OO.OooO0O0) r15
            java.util.List r15 = r15.Wja3o2vx62()
            int r2 = r15.size()
            r7 = r6
        L_0x00b9:
            if (r7 >= r2) goto L_0x0044
            java.lang.Object r8 = r15.get(r7)
            oOOO0O0O.o000OO.OooO0oO r8 = (oOOO0O0O.o000OO.C1415OooO0oO) r8
            boolean r8 = r8.OooO0OO()
            if (r8 == 0) goto L_0x00c8
            goto L_0x009d
        L_0x00c8:
            int r7 = r7 + 1
            goto L_0x00b9
        L_0x00cb:
            int r8 = r8 + 1
            goto L_0x005f
        L_0x00ce:
            java.util.List r14 = r15.Wja3o2vx62()
            java.lang.Object r1 = r14.get(r6)
        L_0x00d6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00O.HISPj7KHQ7.OooO00o(oOOO0O0O.o000OO.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static final Object OooO0O0(OooOOOO oooOOOO, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooO00o = cWbN6pumKk.OooO00o(oooOOOO, new b$a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.touch.HISPj7KHQ7(oooOOOO), function2, (C9872eyd3OXAZgV<? super b$a>) null), eyd3oxazgv);
        return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
    }

    public static void OooO0Oo(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
    }

    public static void OooO0o() {
        FullscreenWebviewActivity.o0000OOO.clear();
        C8491OoooOO0 ooooOO0 = FullscreenWebviewActivity.o0000Oo0;
        if (ooooOO0 != null) {
            ((C7031OooOo0o) ooooOO0).OooO0o0((Object) null, Boolean.FALSE);
        }
        FullscreenWebviewActivity.o0000Oo0 = null;
        FullscreenWebviewActivity fullscreenWebviewActivity = (FullscreenWebviewActivity) FullscreenWebviewActivity.o0000OOo.get();
        if (fullscreenWebviewActivity != null && !fullscreenWebviewActivity.isFinishing() && !fullscreenWebviewActivity.isDestroyed()) {
            fullscreenWebviewActivity.finish();
        }
        FullscreenWebviewActivity.o0000OOo.clear();
    }

    public static void OooO0o0(Object obj, Class cls) {
        if (obj == null) {
            throw new IllegalStateException(cls.getCanonicalName() + " must be set");
        }
    }

    public static void OooO0oO(SpannableStringBuilder spannableStringBuilder, Object obj, int i, int i2) {
        for (Object obj2 : spannableStringBuilder.getSpans(i, i2, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i && spannableStringBuilder.getSpanEnd(obj2) == i2 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i, i2, 33);
    }

    public static final void OooO0oo(C0769DxDJysLV5r dxDJysLV5r, int i) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        dxDJysLV5r.SJowARcXwM(new int[i]);
        dxDJysLV5r.cWbN6pumKk(new Object[i]);
    }

    public static final long OooOO0(int i, int i2, boolean z, boolean z2) {
        return i2 == 0 ? C8368OooOo0o.OooO0o0(i, i) : i == 0 ? z ? C8368OooOo0o.OooO0o0(1, 0) : C8368OooOo0o.OooO0o0(0, 1) : i == i2 ? z ? C8368OooOo0o.OooO0o0(i2 - 1, i2) : C8368OooOo0o.OooO0o0(i2, i2 - 1) : z ? !z2 ? C8368OooOo0o.OooO0o0(i - 1, i) : C8368OooOo0o.OooO0o0(i + 1, i) : !z2 ? C8368OooOo0o.OooO0o0(i, i + 1) : C8368OooOo0o.OooO0o0(i, i - 1);
    }

    public static String OooOO0O(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (char c : str.toCharArray()) {
            if (c == '\"') {
                stringBuffer.append("&quot;");
            } else if (c == '<') {
                stringBuffer.append("&lt;");
            } else if (c == '>') {
                stringBuffer.append("&gt;");
            } else if (c == '&') {
                stringBuffer.append("&amp;");
            } else if (c == '\'') {
                stringBuffer.append("&apos;");
            } else if (c == 9 || c == 10 || c == 13 || ((c >= ' ' && c <= 55295) || ((c >= 57344 && c <= 65533) || (c >= 0 && c <= 65535)))) {
                stringBuffer.append((char) c);
            }
        }
        return stringBuffer.toString();
    }

    public static View OooOO0o(int i, View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View findViewById = viewGroup.getChildAt(i2).findViewById(i);
            if (findViewById != null) {
                return findViewById;
            }
        }
        return null;
    }

    public static C9868R7N8DF4OVS OooOOO(C9868R7N8DF4OVS r7n8df4ovs, C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        if (C8255OooO0o0.OooO0o(r7n8df4ovs.getKey(), cwbn6pumkk)) {
            return r7n8df4ovs;
        }
        return null;
    }

    public static Object OooOOO0(C9868R7N8DF4OVS r7n8df4ovs, Object obj, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "operation");
        return function2.invoke(obj, r7n8df4ovs);
    }

    public static final long OooOOOO(long j) {
        return oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(R7N8DF4OVS.cWbN6pumKk(j) / 2.0f, R7N8DF4OVS.BsUTWEAMAI(j) / 2.0f);
    }

    public static final Oooo0 OooOOOo(C9869SJowARcXwM sJowARcXwM) {
        Oooo0 oooo0 = (Oooo0) sJowARcXwM.get(C3031Oooo00o.o0000OO);
        if (oooo0 != null) {
            return oooo0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.".toString());
    }

    public static boolean OooOOo(Iterable iterable, Comparator comparator) {
        Object obj;
        comparator.getClass();
        iterable.getClass();
        if (iterable instanceof SortedSet) {
            obj = ((SortedSet) iterable).comparator();
            if (obj == null) {
                obj = o0Oo0oo.natural();
            }
        } else if (!(iterable instanceof C5272o000o0o0)) {
            return false;
        } else {
            obj = ((C5272o000o0o0) iterable).comparator();
        }
        return comparator.equals(obj);
    }

    public static final int OooOOoo(C0769DxDJysLV5r dxDJysLV5r, Object obj, int i) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        int BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI();
        if (BsUTWEAMAI == 0) {
            return -1;
        }
        try {
            int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(dxDJysLV5r.BsUTWEAMAI(), i, dxDJysLV5r.DxDJysLV5r());
            if (HISPj7KHQ7 < 0 || C8255OooO0o0.OooO0o(obj, dxDJysLV5r.HISPj7KHQ7()[HISPj7KHQ7])) {
                return HISPj7KHQ7;
            }
            int i2 = HISPj7KHQ7 + 1;
            while (i2 < BsUTWEAMAI && dxDJysLV5r.DxDJysLV5r()[i2] == i) {
                if (C8255OooO0o0.OooO0o(obj, dxDJysLV5r.HISPj7KHQ7()[i2])) {
                    return i2;
                }
                i2++;
            }
            int i3 = HISPj7KHQ7 - 1;
            while (i3 >= 0 && dxDJysLV5r.DxDJysLV5r()[i3] == i) {
                if (C8255OooO0o0.OooO0o(obj, dxDJysLV5r.HISPj7KHQ7()[i3])) {
                    return i3;
                }
                i3--;
            }
            return ~i2;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final void OooOo(C9872eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "frame");
    }

    public static /* synthetic */ C8378Oooo000 OooOo00(C8395OoooOoO ooooOoO, boolean z, Function1 function1, int i) {
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        return ooooOoO.OooOOOo(z, z2, function1);
    }

    public static C9869SJowARcXwM OooOo0O(C9868R7N8DF4OVS r7n8df4ovs, C9871cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "key");
        return C8255OooO0o0.OooO0o(r7n8df4ovs.getKey(), cwbn6pumkk) ? EmptyCoroutineContext.INSTANCE : r7n8df4ovs;
    }

    public static C9869SJowARcXwM OooOo0o(C9869SJowARcXwM sJowARcXwM, C9868R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        return DxDJysLV5r.OooOo00(r7n8df4ovs, sJowARcXwM);
    }

    public static final long OooOoO(long j, long j2) {
        return SJowARcXwM(C1189OooOoo.HISPj7KHQ7(j2) * R7N8DF4OVS.cWbN6pumKk(j), C1189OooOoo.Wja3o2vx62(j2) * R7N8DF4OVS.BsUTWEAMAI(j));
    }

    public static final WriteMode OooOoO0(SerialDescriptor serialDescriptor, C8639Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(serialDescriptor, CampaignEx.JSON_KEY_DESC);
        C8607OooO0O0 kind = serialDescriptor.getKind();
        if (kind instanceof C8604DxDJysLV5r) {
            return WriteMode.POLY_OBJ;
        }
        if (C8255OooO0o0.OooO0o(kind, OooO0OO.Wja3o2vx62)) {
            return WriteMode.LIST;
        }
        if (!C8255OooO0o0.OooO0o(kind, OooO0OO.eyd3OXAZgV)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor OooO = OooO(serialDescriptor.cWbN6pumKk(0), wja3o2vx62.DxDJysLV5r());
        C8607OooO0O0 kind2 = OooO.getKind();
        if ((kind2 instanceof C8610R7N8DF4OVS) || C8255OooO0o0.OooO0o(kind2, C8606OooO00o.HISPj7KHQ7)) {
            return WriteMode.MAP;
        }
        if (wja3o2vx62.eyd3OXAZgV().Wja3o2vx62()) {
            return WriteMode.LIST;
        }
        throw oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Wja3o2vx62(OooO);
    }

    public static final ExtractedText OooOoOO(androidx.compose.ui.text.input.Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = wja3o2vx62.R7N8DF4OVS();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = wja3o2vx62.R7N8DF4OVS().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = OooOOO0.BsUTWEAMAI(wja3o2vx62.BsUTWEAMAI());
        extractedText.selectionEnd = OooOOO0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI());
        extractedText.flags = OooOO0.o0OO00O(wja3o2vx62.R7N8DF4OVS(), 10) ^ true ? 1 : 0;
        return extractedText;
    }

    public static boolean OooOoo0(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, oOOO0O0O.oOOOOOoo.Wja3o2vx62 wja3o2vx62) {
        if (!(wja3o2vx62 instanceof Callable)) {
            return false;
        }
        try {
            Object call = ((Callable) wja3o2vx62).call();
            if (call == null) {
                EmptySubscription.complete(eyd3oxazgv);
                return true;
            }
            try {
                Object apply = sJowARcXwM.apply(call);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
                oOOO0O0O.oOOOOOoo.Wja3o2vx62 wja3o2vx622 = (oOOO0O0O.oOOOOOoo.Wja3o2vx62) apply;
                if (wja3o2vx622 instanceof Callable) {
                    try {
                        Object call2 = ((Callable) wja3o2vx622).call();
                        if (call2 == null) {
                            EmptySubscription.complete(eyd3oxazgv);
                            return true;
                        }
                        eyd3oxazgv.onSubscribe(new ScalarSubscription(eyd3oxazgv, call2));
                    } catch (Throwable th) {
                        DxDJysLV5r.OooOoo0(th);
                        EmptySubscription.error(th, eyd3oxazgv);
                        return true;
                    }
                } else {
                    wja3o2vx622.subscribe(eyd3oxazgv);
                }
                return true;
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                EmptySubscription.error(th2, eyd3oxazgv);
                return true;
            }
        } catch (Throwable th3) {
            DxDJysLV5r.OooOoo0(th3);
            EmptySubscription.error(th3, eyd3oxazgv);
            return true;
        }
    }

    public static int OyIbF7L6XB(int i) {
        for (int i2 : C3968OooO0oO.eyd3OXAZgV(4)) {
            if (C3968OooO0oO.HISPj7KHQ7(i2) == i) {
                return i2;
            }
        }
        throw new a(n.ENUM_UNKNOWN_ORIENTATION_TYPE, i);
    }

    public static int R7N8DF4OVS(int i, byte[] bArr) {
        byte b2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i2 = i + 2;
        return ((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | b2 | ((bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public static final long SJowARcXwM(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = R7N8DF4OVS.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static final io.ktor.utils.io.HISPj7KHQ7 Wja3o2vx62(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "content");
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, bArr.length);
        C8255OooO0o0.OooOO0o(wrap, "wrap(content, offset, length)");
        return new io.ktor.utils.io.HISPj7KHQ7(wrap);
    }

    public static final long cWbN6pumKk(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = C1189OooOoo.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static void eyd3OXAZgV(int i, int i2, byte[] bArr) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    public abstract int OooOOo0();

    public abstract OooO OooOo0(int i);
}
