package oOOO0O0O.oO0oOOO;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.Base64;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.foundation.layout.C0294OooO0Oo;
import androidx.compose.foundation.layout.OffsetKt$offset$$inlined$debugInspectorInfo$1;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.media3.common.ParserException;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.Preference;
import com.google.gson.Gson;
import com.grow.pdfpro.listener.OpeningDocumentListener;
import com.grow.pdfpro.ui.OpeningDocumentActivity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b0$d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6956OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$d;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$f;
import com.zendesk.logger.Logger$Priority;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.spec.ECParameterSpec;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o000O0o.C1406OooO0Oo;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0oO.C2890BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o00oo000.C3243Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7703OooOO0o;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8578SJowARcXwM;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8705Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.DxDJysLV5r;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOO00OOO.OooOOO;
import oOOO0O0O.oOO00OOo.C8919OooO0O0;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8928cWbN6pumKk;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0o0Oo.C9066DxDJysLV5r;
import oOOO0O0O.oOO0o0Oo.C9069OooO0o0;
import oOOO0O0O.oOO0o0Oo.C9070OooO0oO;
import oOOO0O0O.oOO0o0Oo.C9071Wja3o2vx62;
import oOOO0O0O.oOO0o0Oo.OooO00o;
import oOOO0O0O.oOO0o0Oo.cWbN6pumKk;
import oOOO0O0O.oOO0o0o.C9073DxDJysLV5r;
import oOOO0O0O.oOO0o0oO.C9078DxDJysLV5r;
import oOOO0O0O.oOO0o0oo.C9082DxDJysLV5r;
import oOOO0O0O.oOO0oO.C9086DxDJysLV5r;
import oOOO0O0O.oOO0oO00.C9098cWbN6pumKk;
import oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r;
import oOOO0O0O.oOO0oO0O.C9101HISPj7KHQ7;
import oOOO0O0O.oOO0oO0O.OooO0OO;
import oOOO0O0O.oOO0oO0o.C9107Wja3o2vx62;
import oOOO0O0O.oOO0oOO.C9108DxDJysLV5r;
import oOOO0O0O.oOO0oOO.C9110Wja3o2vx62;
import oOOO0O0O.oOO0oOO0.C9113DxDJysLV5r;
import oOOO0O0O.oOO0oOO0.C9116SJowARcXwM;
import oOOO0O0O.oOO0oOOO.C9123R7N8DF4OVS;
import oOOO0O0O.oOO0oOOo.C9131OooO0O0;
import oOOO0O0O.oOO0oOo.C9140eyd3OXAZgV;
import oOOO0O0O.oOO0oOoO.C9144OyIbF7L6XB;
import oOOO0O0O.oOO0oOoO.C9148cWbN6pumKk;
import oOOO0O0O.oOO0oOoo.C9152eyd3OXAZgV;
import oOOO0O0O.oOO0oo00.C9169OooOOO;
import oOOO0O0O.oOO0oo00.C9177OooOo00;
import oOOO0O0O.oOOO000o.eyd3OXAZgV;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOOOoO.C9552Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooooO0O0.BsUTWEAMAI;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8275HISPj7KHQ7 {
    public static final long HISPj7KHQ7(int i, int i2, int i3, int i4) {
        if (i2 < i) {
            throw new IllegalArgumentException(("maxWidth(" + i2 + ") must be >= than minWidth(" + i + ')').toString());
        } else if (i4 < i3) {
            throw new IllegalArgumentException(("maxHeight(" + i4 + ") must be >= than minHeight(" + i3 + ')').toString());
        } else if (i >= 0 && i3 >= 0) {
            return C8259OooOO0O.OooOOO(i, i2, i3, i4);
        } else {
            throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i3, "minWidth(", ") and minHeight(", ") must be >= 0").toString());
        }
    }

    public static void OooO(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.OyIbF7L6XB(str, " cannot be negative but was: ", i));
        }
    }

    public static final int OooO00o(WorkDatabase workDatabase, String str) {
        Long HISPj7KHQ7 = ((C2890BsUTWEAMAI) workDatabase.OooOo()).HISPj7KHQ7(str);
        int i = 0;
        int longValue = HISPj7KHQ7 != null ? (int) HISPj7KHQ7.longValue() : 0;
        if (longValue != Integer.MAX_VALUE) {
            i = longValue + 1;
        }
        ((C2890BsUTWEAMAI) workDatabase.OooOo()).Wja3o2vx62(new Preference(str, Long.valueOf((long) i)));
        return longValue;
    }

    public static final void OooO0O0(View view, C1174OooO0Oo oooO0Oo, int i, Function1 function1) {
        if (oooO0Oo != null) {
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            float OooO0O0 = Wja3o2vx62.OooO0Oo(oooO0Oo).OooO0O0();
            int i2 = rect.top;
            function1.invoke(Integer.valueOf(((int) Math.max(OooO0O0 - ((float) i2), ((float) (rect.bottom - i2)) - Wja3o2vx62.OooO0Oo(oooO0Oo).DxDJysLV5r())) - i));
        }
    }

    public static final OooO0O0 OooO0OO(OooO0O0 oooO0O0, float f) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return f == 1.0f ? oooO0O0 : C8252OooO0OO.OooOOO(oooO0O0, 0.0f, 0.0f, f, 0.0f, 0.0f, (C1113Oooo0o) null, true, 61435);
    }

    public static float OooO0Oo(float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = (((((f3 * f6) + ((f2 * f5) + (f * f4))) - (f4 * f5)) - (f2 * f3)) - (f * f6)) * 0.5f;
        return f7 < 0.0f ? -f7 : f7;
    }

    public static void OooO0oO(String str, boolean z) {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, (Throwable) null);
        }
    }

    public static void OooO0oo(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(C0810OooO0o.OooO0O0(obj2, "null key in entry: null="));
        } else if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
    }

    public static void OooOO0(long j) {
        if (j < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "distance cannot be negative but was: "));
        }
    }

    public static void OooOO0O(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException(OooOOO0.OyIbF7L6XB(str, " must be positive but was: ", i));
        }
    }

    public static void OooOO0o(boolean z) {
        C5505OooOOO0.OoooOoO(z, "no calls to next() since the last call to remove()");
    }

    public static boolean OooOOO(double d, Function1 function1, Function1 function12) {
        return Math.abs(((Number) function1.invoke(Double.valueOf(d))).doubleValue() - ((Number) function12.invoke(Double.valueOf(d))).doubleValue()) <= 0.001d;
    }

    public static void OooOOO0(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static final long OooOOOO(long j, long j2) {
        return C9591OooOO0o.eyd3OXAZgV(C6676OooO0o.OoooO00((int) (j2 >> 32), C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j)), C6676OooO0o.OoooO00((int) (j2 & 4294967295L), C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j)));
    }

    public static final long OooOOOo(long j, long j2) {
        return HISPj7KHQ7(C6676OooO0o.OoooO00(C1483HISPj7KHQ7.OooO0O0(j2), C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j)), C6676OooO0o.OoooO00(C1483HISPj7KHQ7.OyIbF7L6XB(j2), C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j)), C6676OooO0o.OoooO00(C1483HISPj7KHQ7.OooO00o(j2), C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j)), C6676OooO0o.OoooO00(C1483HISPj7KHQ7.SJowARcXwM(j2), C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j)));
    }

    public static final int OooOOo(int i, long j) {
        return C6676OooO0o.OoooO00(i, C1483HISPj7KHQ7.OooO0O0(j), C1483HISPj7KHQ7.OyIbF7L6XB(j));
    }

    public static final int OooOOo0(int i, long j) {
        return C6676OooO0o.OoooO00(i, C1483HISPj7KHQ7.OooO00o(j), C1483HISPj7KHQ7.SJowARcXwM(j));
    }

    public static final void OooOOoo(int i, int i2) {
        if (i > i2) {
            throw new IndexOutOfBoundsException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "toIndex (", ") is greater than size (", ")."));
        }
    }

    public static OooOOO OooOo0(C10032HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 instanceof C9552Wja3o2vx62) {
            C9552Wja3o2vx62 wja3o2vx62 = (C9552Wja3o2vx62) hISPj7KHQ7;
            return new OooOOO(C9152eyd3OXAZgV.DxDJysLV5r(wja3o2vx62.Wja3o2vx62()), wja3o2vx62.HISPj7KHQ7());
        } else if (hISPj7KHQ7 instanceof C9140eyd3OXAZgV) {
            C9140eyd3OXAZgV eyd3oxazgv = (C9140eyd3OXAZgV) hISPj7KHQ7;
            return new OooOOO(new HISPj7KHQ7(cWbN6pumKk.DxDJysLV5r, new OooO00o(C9152eyd3OXAZgV.BsUTWEAMAI(eyd3oxazgv.HISPj7KHQ7()))), eyd3oxazgv.Wja3o2vx62());
        } else if (hISPj7KHQ7 instanceof C9107Wja3o2vx62) {
            return new OooOOO(new HISPj7KHQ7(cWbN6pumKk.BsUTWEAMAI), C3607eyd3OXAZgV.OooO0o(((C9107Wja3o2vx62) hISPj7KHQ7).o0000OO));
        } else {
            if (hISPj7KHQ7 instanceof OooO0OO) {
                C9101HISPj7KHQ7 hISPj7KHQ72 = new C9101HISPj7KHQ7();
                hISPj7KHQ72.SJowARcXwM(1);
                hISPj7KHQ72.eyd3OXAZgV((OooO0OO) hISPj7KHQ7);
                return new OooOOO(new HISPj7KHQ7(DxDJysLV5r.OoooOOo), (C8817OooO0o) new C8821OooOO0(hISPj7KHQ72.Wja3o2vx62()));
            } else if (hISPj7KHQ7 instanceof C9100DxDJysLV5r) {
                C9100DxDJysLV5r dxDJysLV5r = (C9100DxDJysLV5r) hISPj7KHQ7;
                C9101HISPj7KHQ7 hISPj7KHQ73 = new C9101HISPj7KHQ7();
                hISPj7KHQ73.SJowARcXwM(dxDJysLV5r.Wja3o2vx62());
                hISPj7KHQ73.eyd3OXAZgV(dxDJysLV5r.eyd3OXAZgV());
                return new OooOOO(new HISPj7KHQ7(DxDJysLV5r.OoooOOo), (C8817OooO0o) new C8821OooOO0(hISPj7KHQ73.Wja3o2vx62()));
            } else if (hISPj7KHQ7 instanceof C9144OyIbF7L6XB) {
                C9144OyIbF7L6XB oyIbF7L6XB = (C9144OyIbF7L6XB) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7(C9152eyd3OXAZgV.cWbN6pumKk((C9148cWbN6pumKk) oyIbF7L6XB.o0000OO)), (C8817OooO0o) new C8821OooOO0(oyIbF7L6XB.getEncoded()));
            } else if (hISPj7KHQ7 instanceof oOOO0O0O.oOO0o0o0.cWbN6pumKk) {
                oOOO0O0O.oOO0o0o0.cWbN6pumKk cwbn6pumkk = (oOOO0O0O.oOO0o0o0.cWbN6pumKk) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0oO.get(cwbn6pumkk.HISPj7KHQ7())), (C8817OooO0o) new C9071Wja3o2vx62(cwbn6pumkk.getEncoded()));
            } else if (hISPj7KHQ7 instanceof C9177OooOo00) {
                C9177OooOo00 oooOo00 = (C9177OooOo00) hISPj7KHQ7;
                byte[] eyd3OXAZgV = oooOo00.eyd3OXAZgV();
                byte[] DxDJysLV5r = oooOo00.DxDJysLV5r();
                byte[] encoded = oooOo00.getEncoded();
                return encoded.length > eyd3OXAZgV.length + DxDJysLV5r.length ? new OooOOO(new HISPj7KHQ7(oOOO0O0O.oOO000.HISPj7KHQ7.HISPj7KHQ7), (C8817OooO0o) new C8821OooOO0(encoded)) : new OooOOO(new HISPj7KHQ7(cWbN6pumKk.R7N8DF4OVS, new oOOO0O0O.oOO0o0Oo.OooO0O0(oooOo00.Wja3o2vx62().HISPj7KHQ7(), C9152eyd3OXAZgV.SJowARcXwM(oooOo00.HISPj7KHQ7()))), (C8817OooO0o) new C9070OooO0oO(eyd3OXAZgV, DxDJysLV5r));
            } else if (hISPj7KHQ7 instanceof C9169OooOOO) {
                C9169OooOOO oooOOO = (C9169OooOOO) hISPj7KHQ7;
                byte[] eyd3OXAZgV2 = oooOOO.eyd3OXAZgV();
                byte[] DxDJysLV5r2 = oooOOO.DxDJysLV5r();
                byte[] BsUTWEAMAI = oooOOO.BsUTWEAMAI();
                return BsUTWEAMAI.length > eyd3OXAZgV2.length + DxDJysLV5r2.length ? new OooOOO(new HISPj7KHQ7(oOOO0O0O.oOO000.HISPj7KHQ7.Wja3o2vx62), (C8817OooO0o) new C8821OooOO0(BsUTWEAMAI)) : new OooOOO(new HISPj7KHQ7(cWbN6pumKk.cWbN6pumKk, new oOOO0O0O.oOO0o0Oo.OooO0OO(oooOOO.Wja3o2vx62().HISPj7KHQ7(), oooOOO.Wja3o2vx62().Wja3o2vx62(), C9152eyd3OXAZgV.SJowARcXwM(oooOOO.HISPj7KHQ7()))), (C8817OooO0o) new C9069OooO0o0(oooOOO.eyd3OXAZgV(), oooOOO.DxDJysLV5r()));
            } else if (hISPj7KHQ7 instanceof eyd3OXAZgV) {
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7(cWbN6pumKk.eyd3OXAZgV), (C8817OooO0o) new C9066DxDJysLV5r(eyd3oxazgv2.DxDJysLV5r(), eyd3oxazgv2.BsUTWEAMAI(), eyd3oxazgv2.Wja3o2vx62(), C9152eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv2.HISPj7KHQ7())));
            } else if (hISPj7KHQ7 instanceof C9098cWbN6pumKk) {
                C9098cWbN6pumKk cwbn6pumkk2 = (C9098cWbN6pumKk) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0OO.get(cwbn6pumkk2.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(cwbn6pumkk2.o0000OO)));
            } else if (hISPj7KHQ7 instanceof C9123R7N8DF4OVS) {
                C9123R7N8DF4OVS r7n8df4ovs = (C9123R7N8DF4OVS) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0o0.get(r7n8df4ovs.HISPj7KHQ7())), (C8817OooO0o) new C8862OoooOoO((C8877cWbN6pumKk) new C8821OooOO0(r7n8df4ovs.getEncoded())));
            } else if (hISPj7KHQ7 instanceof C9108DxDJysLV5r) {
                C9108DxDJysLV5r dxDJysLV5r2 = (C9108DxDJysLV5r) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO00o.get((C9110Wja3o2vx62) dxDJysLV5r2.o0000OO)), (C8817OooO0o) new C8821OooOO0(dxDJysLV5r2.getEncoded()));
            } else if (hISPj7KHQ7 instanceof C9131OooO0O0) {
                C9131OooO0O0 oooO0O0 = (C9131OooO0O0) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO.get(oooO0O0.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(oooO0O0.getEncoded()));
            } else if (hISPj7KHQ7 instanceof C9086DxDJysLV5r) {
                C9086DxDJysLV5r dxDJysLV5r3 = (C9086DxDJysLV5r) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOO0O.get(dxDJysLV5r3.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(dxDJysLV5r3.o0000OO)));
            } else if (hISPj7KHQ7 instanceof C9082DxDJysLV5r) {
                C9082DxDJysLV5r dxDJysLV5r4 = (C9082DxDJysLV5r) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOO0.get(dxDJysLV5r4.HISPj7KHQ7())), (C8817OooO0o) new C8862OoooOoO((C8877cWbN6pumKk) new C8821OooOO0(dxDJysLV5r4.Wja3o2vx62())));
            } else if (hISPj7KHQ7 instanceof C9078DxDJysLV5r) {
                C9078DxDJysLV5r dxDJysLV5r5 = (C9078DxDJysLV5r) hISPj7KHQ7;
                HISPj7KHQ7 hISPj7KHQ74 = new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOOO.get(dxDJysLV5r5.HISPj7KHQ7()));
                C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
                sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(dxDJysLV5r5.o0000OO)));
                sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(dxDJysLV5r5.o0000OOO)));
                return new OooOOO(hISPj7KHQ74, (C8817OooO0o) new C8862OoooOoO(sJowARcXwM));
            } else if (hISPj7KHQ7 instanceof C9113DxDJysLV5r) {
                C9113DxDJysLV5r dxDJysLV5r6 = (C9113DxDJysLV5r) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOo0.get(dxDJysLV5r6.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(dxDJysLV5r6.getEncoded()));
            } else if (hISPj7KHQ7 instanceof C9116SJowARcXwM) {
                C9116SJowARcXwM sJowARcXwM2 = (C9116SJowARcXwM) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOoo.get(sJowARcXwM2.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(sJowARcXwM2.getEncoded()));
            } else if (hISPj7KHQ7 instanceof C9073DxDJysLV5r) {
                C9073DxDJysLV5r dxDJysLV5r7 = (C9073DxDJysLV5r) hISPj7KHQ7;
                HISPj7KHQ7 hISPj7KHQ75 = new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOo0.get(dxDJysLV5r7.HISPj7KHQ7()));
                C8875SJowARcXwM sJowARcXwM3 = new C8875SJowARcXwM();
                sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(dxDJysLV5r7.o0000OO)));
                sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(dxDJysLV5r7.o0000OOO)));
                return new OooOOO(hISPj7KHQ75, (C8817OooO0o) new C8862OoooOoO(sJowARcXwM3));
            } else if (hISPj7KHQ7 instanceof BsUTWEAMAI) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOo0o.get(bsUTWEAMAI.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(bsUTWEAMAI.o0000OO)));
            } else if (hISPj7KHQ7 instanceof oOOO0O0O.oOO0oO0.BsUTWEAMAI) {
                oOOO0O0O.oOO0oO0.BsUTWEAMAI bsUTWEAMAI2 = (oOOO0O0O.oOO0oO0.BsUTWEAMAI) hISPj7KHQ7;
                return new OooOOO(new HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOoO0.get(bsUTWEAMAI2.HISPj7KHQ7())), (C8817OooO0o) new C8821OooOO0(bsUTWEAMAI2.getEncoded()));
            } else {
                throw new IOException("key parameters not recognized");
            }
        }
    }

    public static C9872eyd3OXAZgV OooOo00(Function2 function2, Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(function2, "<this>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
        if (function2 instanceof BaseContinuationImpl) {
            return ((BaseContinuationImpl) function2).create(obj, eyd3oxazgv);
        }
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        return context == EmptyCoroutineContext.INSTANCE ? new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$3(eyd3oxazgv, function2, obj) : new IntrinsicsKt__IntrinsicsJvmKt$createCoroutineUnintercepted$$inlined$createCoroutineFromSuspendFunction$IntrinsicsKt__IntrinsicsJvmKt$4(eyd3oxazgv, context, function2, obj);
    }

    public static float OooOo0O(float f, float f2, float f3, float f4) {
        return (f * f4) - (f2 * f3);
    }

    public static final KSerializer OooOoO(C8705Wja3o2vx62 wja3o2vx62, Encoder encoder, Object obj) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(encoder, "encoder");
        C8255OooO0o0.OooOOO0(obj, "value");
        KSerializer eyd3OXAZgV = encoder.HISPj7KHQ7().eyd3OXAZgV(wja3o2vx62.HISPj7KHQ7(), obj);
        if (eyd3OXAZgV != null) {
            return eyd3OXAZgV;
        }
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(obj.getClass());
        KClass HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "baseClass");
        String simpleName = Wja3o2vx62.getSimpleName();
        if (simpleName == null) {
            simpleName = String.valueOf(Wja3o2vx62);
        }
        C8691OoooOoO.R7N8DF4OVS(simpleName, HISPj7KHQ7);
        throw null;
    }

    public static final C8600HISPj7KHQ7 OooOoOO(C8705Wja3o2vx62 wja3o2vx62, C8534HISPj7KHQ7 hISPj7KHQ7, String str) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "decoder");
        C8600HISPj7KHQ7 DxDJysLV5r = hISPj7KHQ7.HISPj7KHQ7().DxDJysLV5r(str, wja3o2vx62.HISPj7KHQ7());
        if (DxDJysLV5r != null) {
            return DxDJysLV5r;
        }
        C8691OoooOoO.R7N8DF4OVS(str, wja3o2vx62.HISPj7KHQ7());
        throw null;
    }

    public static long OooOoo0(byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8, byte b9) {
        return ((((long) b3) & 255) << 48) | ((((long) b2) & 255) << 56) | ((((long) b4) & 255) << 40) | ((((long) b5) & 255) << 32) | ((((long) b6) & 255) << 24) | ((((long) b7) & 255) << 16) | ((((long) b8) & 255) << 8) | (((long) b9) & 255);
    }

    public static final int OooOooO(int i) {
        return (((Color.blue(i) * 114) + ((Color.green(i) * 587) + (Color.red(i) * 299))) / 1000 < 149 || i == -16777216) ? -1 : -13421773;
    }

    public static C8928cWbN6pumKk OooOooo(ECParameterSpec eCParameterSpec, boolean z) {
        if (eCParameterSpec instanceof oOOO0O0O.oOO0OOOO.eyd3OXAZgV) {
            oOOO0O0O.oOO0OOOO.eyd3OXAZgV eyd3oxazgv = (oOOO0O0O.oOO0OOOO.eyd3OXAZgV) eCParameterSpec;
            C8812OooO OooOOoo = C9591OooOO0o.OooOOoo(eyd3oxazgv.HISPj7KHQ7());
            if (OooOOoo == null) {
                OooOOoo = new C8812OooO(eyd3oxazgv.HISPj7KHQ7());
            }
            return new C8928cWbN6pumKk(OooOOoo);
        } else if (eCParameterSpec == null) {
            return new C8928cWbN6pumKk();
        } else {
            SJowARcXwM OooO0oo = Wja3o2vx62.OooO0oo(eCParameterSpec.getCurve());
            return new C8928cWbN6pumKk(new C8924OyIbF7L6XB(OooO0oo, new C8919OooO0O0(Wja3o2vx62.OooOO0O(OooO0oo, eCParameterSpec.getGenerator()), z), eCParameterSpec.getOrder(), BigInteger.valueOf((long) eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
    }

    public static final long Oooo(int i, int i2, long j) {
        int OooO0O0 = C1483HISPj7KHQ7.OooO0O0(j) + i;
        int i3 = 0;
        if (OooO0O0 < 0) {
            OooO0O0 = 0;
        }
        int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        if (OyIbF7L6XB != Integer.MAX_VALUE && (OyIbF7L6XB = OyIbF7L6XB + i) < 0) {
            OyIbF7L6XB = 0;
        }
        int OooO00o = C1483HISPj7KHQ7.OooO00o(j) + i2;
        if (OooO00o < 0) {
            OooO00o = 0;
        }
        int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
        if (SJowARcXwM != Integer.MAX_VALUE) {
            int i4 = SJowARcXwM + i2;
            if (i4 >= 0) {
                i3 = i4;
            }
            SJowARcXwM = i3;
        }
        return HISPj7KHQ7(OooO0O0, OyIbF7L6XB, OooO00o, SJowARcXwM);
    }

    public static int Oooo0(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static final C8347OooO0O0 Oooo000(C9872eyd3OXAZgV eyd3oxazgv) {
        if (!(eyd3oxazgv instanceof C8578SJowARcXwM)) {
            return new C8347OooO0O0(1, eyd3oxazgv);
        }
        C8347OooO0O0 OooO0O0 = ((C8578SJowARcXwM) eyd3oxazgv).OooO0O0();
        if (OooO0O0 != null) {
            if (!OooO0O0.OooOo0()) {
                OooO0O0 = null;
            }
            if (OooO0O0 != null) {
                return OooO0O0;
            }
        }
        return new C8347OooO0O0(2, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.IllegalArgumentException Oooo00o(java.lang.Class r4, java.lang.ReflectiveOperationException r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unable to create new instance of class "
            r0.<init>(r1)
            java.lang.String r1 = r4.getName()
            r0.append(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            boolean r2 = r4.isArray()
            if (r2 == 0) goto L_0x001c
            java.lang.String r4 = "because it is an array"
            goto L_0x0071
        L_0x001c:
            boolean r2 = r4.isPrimitive()
            if (r2 == 0) goto L_0x0025
            java.lang.String r4 = "because it is primitive"
            goto L_0x0071
        L_0x0025:
            java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
            if (r4 != r2) goto L_0x002c
            java.lang.String r4 = "because it is void"
            goto L_0x0071
        L_0x002c:
            int r2 = r4.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isInterface(r2)
            if (r2 == 0) goto L_0x0039
            java.lang.String r2 = "because it is an interface"
            goto L_0x0045
        L_0x0039:
            int r2 = r4.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isAbstract(r2)
            if (r2 == 0) goto L_0x0048
            java.lang.String r2 = "because it is abstract"
        L_0x0045:
            r1.add(r2)
        L_0x0048:
            java.lang.Class r2 = r4.getEnclosingClass()
            if (r2 == 0) goto L_0x005d
            int r2 = r4.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isStatic(r2)
            if (r2 != 0) goto L_0x005d
            java.lang.String r2 = "because it is not static"
            r1.add(r2)
        L_0x005d:
            int r2 = r4.getModifiers()
            boolean r2 = java.lang.reflect.Modifier.isPublic(r2)
            if (r2 != 0) goto L_0x006a
            java.lang.String r4 = "possibly because it is not public"
            goto L_0x0071
        L_0x006a:
            r2 = 0
            r4.getConstructor(r2)     // Catch:{ NoSuchMethodException -> 0x006f }
            goto L_0x0074
        L_0x006f:
            java.lang.String r4 = "because it has no accessible default constructor"
        L_0x0071:
            r1.add(r4)
        L_0x0074:
            java.util.Iterator r4 = r1.iterator()
            r1 = 0
        L_0x0079:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L_0x0097
            java.lang.Object r2 = r4.next()
            java.lang.String r2 = (java.lang.String) r2
            if (r1 == 0) goto L_0x008d
            java.lang.String r3 = " and"
            r0.append(r3)
            goto L_0x008e
        L_0x008d:
            r1 = 1
        L_0x008e:
            java.lang.String r3 = " "
            r0.append(r3)
            r0.append(r2)
            goto L_0x0079
        L_0x0097:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r4.<init>(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo00o(java.lang.Class, java.lang.ReflectiveOperationException):java.lang.IllegalArgumentException");
    }

    public static final void Oooo0O0(C7703OooOO0o oooOO0o, String str, String str2) {
        C8255OooO0o0.OooOOO0(oooOO0o, "<this>");
        C8255OooO0o0.OooOOO0(str, "key");
        if (str2 != null) {
            oooOO0o.HISPj7KHQ7().DxDJysLV5r(str, str2.toString());
            Unit unit = Unit.INSTANCE;
        }
    }

    public static void Oooo0o(Context context, OpeningDocumentListener openingDocumentListener) {
        Object obj;
        C8255OooO0o0.OooOOO0(context, "context");
        OpeningDocumentActivity.callback = openingDocumentListener;
        try {
            Intent intent = new Intent(context, OpeningDocumentActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
                intent.addFlags(32768);
            }
            intent.putExtra("PRELOAD_GEN_INT", true);
            context.startActivity(intent);
            obj = Result.m4391constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(th));
        }
        Throwable r3 = Result.m4394exceptionOrNullimpl(obj);
        if (r3 != null) {
            OpeningDocumentActivity.callback = null;
            openingDocumentListener.onException(r3);
        }
    }

    public static C9872eyd3OXAZgV Oooo0o0(C9872eyd3OXAZgV eyd3oxazgv) {
        C9872eyd3OXAZgV<Object> intercepted;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        ContinuationImpl continuationImpl = eyd3oxazgv instanceof ContinuationImpl ? (ContinuationImpl) eyd3oxazgv : null;
        return (continuationImpl == null || (intercepted = continuationImpl.intercepted()) == null) ? eyd3oxazgv : intercepted;
    }

    public static long Oooo0oO(long... jArr) {
        C5505OooOOO0.Oooo0o(jArr.length > 0);
        long j = jArr[0];
        for (int i = 1; i < jArr.length; i++) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
        }
        return j;
    }

    public static final OooO0O0 Oooo0oo(OooO0O0 oooO0O0, Function1 function1) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(function1, "offset");
        return oooO0O0.OoooO0O(new C0294OooO0Oo(function1, C0348OooO0Oo.eyd3OXAZgV() ? new OffsetKt$offset$$inlined$debugInspectorInfo$1(function1) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static int OoooO(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        } else if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        } else {
            if (d < -2.147483648E9d) {
                return Integer.MIN_VALUE;
            }
            return (int) Math.round(d);
        }
    }

    public static void OoooO0(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
    }

    public static /* synthetic */ long OoooO00(int i, int i2, int i3, long j) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return Oooo(i, i2, j);
    }

    public static void OoooO0O(OooO0o oooO0o, OooOO0O oooOO0O) {
        boolean z = oooOO0O.R7N8DF4OVS() && C1406OooO0Oo.eyd3OXAZgV(oooOO0O.OyIbF7L6XB().R7N8DF4OVS(), C1406OooO0Oo.Clip);
        if (z) {
            oOOO0O0O.o00000OO.DxDJysLV5r Wja3o2vx62 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.Wja3o2vx62(oOOO0O0O.o00000OO.eyd3OXAZgV.Zero, oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM((float) ((int) (oooOO0O.OooOOOo() >> 32)), (float) ((int) (oooOO0O.OooOOOo() & 4294967295L))));
            oooO0o.OooO0OO();
            oooO0o.R7N8DF4OVS(Wja3o2vx62.OyIbF7L6XB(), Wja3o2vx62.OooO0O0(), Wja3o2vx62.OooO00o(), Wja3o2vx62.DxDJysLV5r(), OooOO0.Intersect);
        }
        try {
            C1089OooO0Oo eyd3OXAZgV = oooOO0O.OyIbF7L6XB().OyIbF7L6XB().eyd3OXAZgV();
            if (eyd3OXAZgV != null) {
                oooOO0O.OooOO0O().OooOOo0(oooO0o, eyd3OXAZgV, oooOO0O.OyIbF7L6XB().OyIbF7L6XB().OooO0o0(), oooOO0O.OyIbF7L6XB().OyIbF7L6XB().OooO0oo());
            } else {
                oooOO0O.OooOO0O().OooOOo(oooO0o, oooOO0O.OyIbF7L6XB().OyIbF7L6XB().DxDJysLV5r(), oooOO0O.OyIbF7L6XB().OyIbF7L6XB().OooO0o0(), oooOO0O.OyIbF7L6XB().OyIbF7L6XB().OooO0oo());
            }
        } finally {
            if (z) {
                oooO0o.OyIbF7L6XB();
            }
        }
    }

    public static int OoooOO0(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    public static Object OoooOOO(Function2 function2, Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(function2, "<this>");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "completion");
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        Object intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1 = context == EmptyCoroutineContext.INSTANCE ? new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1(eyd3oxazgv) : new IntrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$2(eyd3oxazgv, context);
        C8259OooOO0O.OooO0OO(2, function2);
        return function2.invoke(obj, intrinsicsKt__IntrinsicsJvmKt$createSimpleCoroutineForSuspendFunction$1);
    }

    public static final void OoooOOo(C7738DxDJysLV5r dxDJysLV5r, ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        int limit = byteBuffer.limit();
        C7750eyd3OXAZgV DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(dxDJysLV5r, 1, (C7750eyd3OXAZgV) null);
        while (true) {
            try {
                byteBuffer.limit(byteBuffer.position() + Math.min(byteBuffer.remaining(), DxDJysLV5r.cWbN6pumKk() - DxDJysLV5r.OooO0O0()));
                C4651Wja3o2vx62.OooooOO(DxDJysLV5r, byteBuffer);
                byteBuffer.limit(limit);
                if (byteBuffer.hasRemaining()) {
                    DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(dxDJysLV5r, 1, DxDJysLV5r);
                } else {
                    return;
                }
            } finally {
                dxDJysLV5r.eyd3OXAZgV();
            }
        }
    }

    public static final void R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o oooO00o, Function0 function0, OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        OooO0O0 oooO0O02;
        C8255OooO0o0.OooOOO0(oooO00o, "viewModel");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-1013674470);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(oooO00o) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(oooO0O0) ? 256 : 128;
        }
        if ((i3 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            oooO0O02 = i4 != 0 ? OyIbF7L6XB.o0000OO0 : oooO0O0;
            Unit unit = Unit.INSTANCE;
            C3017OooOo.BsUTWEAMAI(unit, new a$a(oooO00o, (C9872eyd3OXAZgV<? super a$a>) null), dxDJysLV5r);
            C3017OooOo.Wja3o2vx62(unit, new a$b(oooO00o), dxDJysLV5r);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0 oooOO0 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0) androidx.compose.runtime.BsUTWEAMAI.eyd3OXAZgV(((R7N8DF4OVS) oooO00o).o0000oo0, dxDJysLV5r, 8).getValue();
            if (oooOO0 instanceof C6956OooO0oo) {
                dxDJysLV5r.o0ooOO0(1047742123);
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.BsUTWEAMAI((C6956OooO0oo) oooOO0, androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(oooO0O02, unit, new a$c(oooO00o, (C9872eyd3OXAZgV<? super a$c>) null)), dxDJysLV5r, 0, 0);
                dxDJysLV5r.OooOo(false);
            } else if (oooOO0 instanceof OooO) {
                dxDJysLV5r.o0ooOO0(1047742506);
                cWbN6pumKk((OooO) oooOO0, androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(oooO0O02, unit, new a$d(oooO00o, function0, (C9872eyd3OXAZgV<? super a$d>) null)), dxDJysLV5r, 0, 0);
                dxDJysLV5r.OooOo(false);
            } else if (oooOO0 == null) {
                dxDJysLV5r.o0ooOO0(1047742951);
                dxDJysLV5r.OooOo(false);
            } else {
                dxDJysLV5r.o0ooOO0(1047742959);
                dxDJysLV5r.OooOo(false);
            }
        } else {
            dxDJysLV5r.o0OoOo0();
            oooO0O02 = oooO0O0;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new a$e(oooO00o, function0, oooO0O02, i, i2));
        }
    }

    public static final void SJowARcXwM(String str, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(function2, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1881337614);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function2) ? 32 : 16;
        }
        if ((i2 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO = dxDJysLV5r.OooO0oO(str);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                Bitmap eyd3OXAZgV = eyd3OXAZgV(str);
                OooooOo = eyd3OXAZgV != null ? new C1087DxDJysLV5r(eyd3OXAZgV) : null;
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            C1096OooOOo0 oooOOo0 = (C1096OooOOo0) OooooOo;
            dxDJysLV5r.o0ooOO0(197615349);
            if (oooOOo0 == null) {
                function2.invoke(dxDJysLV5r, Integer.valueOf((i2 >> 3) & 14));
                dxDJysLV5r.OooOo(false);
                C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
                if (OooOoo0 != null) {
                    OooOoo0.OooOoO0(new b0$a(str, function2, i));
                    return;
                }
                return;
            }
            dxDJysLV5r.OooOo(false);
            OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
            OooO0O0 BsUTWEAMAI = androidx.compose.foundation.layout.OooO.BsUTWEAMAI(oyIbF7L6XB);
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO("Watermark Overlay");
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooO0oO2 || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = new b0$b("Watermark Overlay");
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooOo(false);
            OooO0O0 Wja3o2vx62 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(BsUTWEAMAI, false, (Function1) OooooOo2);
            oOOO0O0O.o0000OO.OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r, 733328855, false, dxDJysLV5r, -1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(Wja3o2vx62);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, OooOOOO, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-2137368960);
                function2.invoke(dxDJysLV5r, Integer.valueOf((i2 >> 3) & 14));
                androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(androidx.compose.foundation.layout.OooO.BsUTWEAMAI(oyIbF7L6XB), new b0$c(oooOOo0), dxDJysLV5r, 6);
                dxDJysLV5r.OooOo(false);
                C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, true, false, false);
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo02 = dxDJysLV5r.OooOoo0();
        if (OooOoo02 != null) {
            OooOoo02.OooOoO0(new b0$d(str, function2, i));
        }
    }

    public static /* synthetic */ long Wja3o2vx62(int i, int i2, int i3) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 8) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return HISPj7KHQ7(0, i, 0, i2);
    }

    public static final void cWbN6pumKk(OooO oooO, OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(2103037730);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (dxDJysLV5r.OooO0oO(oooO) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            i3 |= dxDJysLV5r.OooO0oO(oooO0O0) ? 32 : 16;
        }
        if ((i3 & 91) != 18 || !dxDJysLV5r.OoooO0()) {
            if (i4 != 0) {
                oooO0O0 = OyIbF7L6XB.o0000OO0;
            }
            oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI = C1079HISPj7KHQ7.BsUTWEAMAI();
            dxDJysLV5r.o0ooOO0(733328855);
            oOOO0O0O.o0000OO.OooOOO0 eyd3OXAZgV = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI, false, dxDJysLV5r);
            dxDJysLV5r.o0ooOO0(-1323940314);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            C1197HISPj7KHQ7.cWbN6pumKk.getClass();
            Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
            androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(HISPj7KHQ7);
                } else {
                    dxDJysLV5r.o00000();
                }
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV2, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
                dxDJysLV5r.o0ooOO0(-2137368960);
                oOOO0O0O.o0000O0.DxDJysLV5r.DxDJysLV5r(oooO, (OooO0O0) null, dxDJysLV5r, i3 & 14, 2);
                C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, true, false);
                dxDJysLV5r.OooOo(false);
            } else {
                oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new a$f(oooO, oooO0O0, i, i2));
        }
    }

    public static final Bitmap eyd3OXAZgV(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    byte[] decode = Base64.decode(str, 0);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                    if (decodeByteArray == null) {
                        MolocoLogger.error$default(MolocoLogger.INSTANCE, "BitmapCreationError", "BitmapFactory failed to decode the byte array", (Throwable) null, false, 12, (Object) null);
                    }
                    return decodeByteArray;
                }
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "BitmapCreationError", "Error creating bitmap from base64", e, false, 8, (Object) null);
                return null;
            }
        }
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BitmapCreationError", "Base64 string is null or empty", false, 4, (Object) null);
        return null;
    }

    public static void o000oOoO(Gson gson, oOOO0O0O.o00oo000.BsUTWEAMAI bsUTWEAMAI, Object obj) {
        OutputStreamWriter outputStreamWriter;
        if (bsUTWEAMAI instanceof oOOO0O0O.o00oo000.DxDJysLV5r) {
            outputStreamWriter = new OutputStreamWriter(((oOOO0O0O.o00oo000.DxDJysLV5r) bsUTWEAMAI).c());
        } else {
            int i = oOOO0O0O.o00oo000.cWbN6pumKk.HISPj7KHQ7;
            outputStreamWriter = new OutputStreamWriter(new C3243Wja3o2vx62(new oOOO0O0O.o00oo000.SJowARcXwM(bsUTWEAMAI), 1));
        }
        try {
            gson.toJson(obj, (Appendable) outputStreamWriter);
        } catch (Exception e) {
            int i2 = C7543eyd3OXAZgV.HISPj7KHQ7;
            C7543eyd3OXAZgV.cWbN6pumKk(Logger$Priority.INFO, "Streams", "Error using stream", e, new Object[0]);
        } finally {
            OooOOO0(outputStreamWriter);
        }
    }

    public C8275HISPj7KHQ7 BsUTWEAMAI() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"backToStart", this});
        return this;
    }

    public abstract oOOO0O0O.o0OOOO00.R7N8DF4OVS DxDJysLV5r(oOOO0O0O.o0OO0o00.cWbN6pumKk cwbn6pumkk);

    public C8275HISPj7KHQ7 OooO0o() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"onPlaybackStateChangedStateBuffering", this});
        return this;
    }

    public abstract int OooO0o0();

    public C8275HISPj7KHQ7 OooOo() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"onPlaybackStateChangedStateReady", this});
        return this;
    }

    public C8275HISPj7KHQ7 OooOo0o() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"onPlaybackStateChangedStateEnded", this});
        return this;
    }

    public C8275HISPj7KHQ7 OooOoO0() {
        String.format("Method %s unsupported!, state: %s", new Object[]{CampaignEx.JSON_NATIVE_VIDEO_PAUSE, this});
        return this;
    }

    public C8275HISPj7KHQ7 OooOoo() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"prepare", this});
        return this;
    }

    public C8275HISPj7KHQ7 Oooo00O() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"release", this});
        return this;
    }

    public C8275HISPj7KHQ7 Oooo0OO() {
        String.format("Method %s unsupported!, state: %s", new Object[]{"start", this});
        return this;
    }

    public void OyIbF7L6XB(boolean z) {
        String.format("Method %s unsupported!, state: %s", new Object[]{"setSoundEnabled", this});
    }
}
