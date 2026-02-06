package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.os.Looper;
import android.webkit.WebView;
import androidx.compose.ui.layout.LayoutModifierKt$layout$$inlined$debugInspectorInfo$1;
import androidx.compose.ui.platform.C0348OooO0Oo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.exoplayer2.ParserException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.acm.BsUTWEAMAI;
import com.moloco.sdk.internal.C6857OooO0Oo;
import com.moloco.sdk.internal.DxDJysLV5r;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.C6902OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import io.ktor.websocket.FrameType;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.Ooooo00.C0842OooO0oo;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0986Oooo0o0;
import oOOO0O0O.OooooOo.C0988Oooo0oo;
import oOOO0O0O.o00000Oo.C1115Oooo0oO;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000OO.C1176OooO0oO;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1487OooO0Oo;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2564OooOo0O;
import oOOO0O0O.o00Ooo.C2610o00O0O;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0Ooo.C5251o000OOo;
import oOOO0O0O.o0Ooo.o00000O0;
import oOOO0O0O.o0Ooo.oOO00O;
import oOOO0O0O.o0o00ooo.C6199BsUTWEAMAI;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;
import oOOO0O0O.oO0O0o0O.OooO0OO;
import oOOO0O0O.oO0OO0O.C7761OooO0Oo;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0OO0O.R7N8DF4OVS;
import oOOO0O0O.oO0OO0O.cWbN6pumKk;
import oOOO0O0O.oO0oO0oO.C8244HISPj7KHQ7;
import oOOO0O0O.oO0oO0oo.C8245HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oO0ooO0.C8624OooO0O0;
import oOOO0O0O.oO0ooO0.C8638SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.OooO00o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooooOOo0.C10047OooOOOO;
import oOOO0O0O.ooooOOo0.C10048OooOOOo;
import oOOO0O0O.ooooOOo0.C10050OooOOo0;
import org.bouncycastle.jce.interfaces.GOST3410PrivateKey;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;

/* renamed from: com.moloco.sdk.internal.publisher.OooO0oo  reason: case insensitive filesystem */
public abstract class C6887OooO0oo implements C6199BsUTWEAMAI {
    public static final String BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<this>");
        return bsUTWEAMAI.HISPj7KHQ7() + ':' + bsUTWEAMAI.Wja3o2vx62();
    }

    public static final C6888OooOO0o DxDJysLV5r(Context context, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, String str, boolean z, C6920OooOOOo oooOOOo, HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, DxDJysLV5r dxDJysLV5r, C6857OooO0Oo oooO0Oo2, C6902OooOO0o oooOO0o) {
        C6898OooO0Oo oooO0Oo3 = oooO0Oo;
        C8255OooO0o0.OooOOO0(oooO0Oo3, "appLifecycleTrackerService");
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "customUserEventBuilderService");
        String str2 = str;
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C8255OooO0o0.OooOOO0(dxDJysLV5r2, "viewLifecycleOwnerSingleton");
        C6902OooOO0o oooOO0o2 = oooOO0o;
        C8255OooO0o0.OooOOO0(oooOO0o2, "clickthroughService");
        return new C6888OooOO0o(context, oooO0Oo3, oyIbF7L6XB2, str2, z, oooOOOo, l$a.a, l$b.a, hISPj7KHQ7, hISPj7KHQ72, dxDJysLV5r2, oooO0Oo2, oooOO0o2);
    }

    public static final C8577R7N8DF4OVS HISPj7KHQ7(C9869SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM.get(C8362OooOOo0.o0000OO) == null) {
            sJowARcXwM = sJowARcXwM.plus(SJowARcXwM.eyd3OXAZgV());
        }
        return new C8577R7N8DF4OVS(sJowARcXwM);
    }

    public static void OooO(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean OooO00o(Collection collection, Iterator it2) {
        collection.getClass();
        it2.getClass();
        boolean z = false;
        while (it2.hasNext()) {
            z |= collection.add(it2.next());
        }
        return z;
    }

    public static void OooO0O0(Throwable th, Throwable th2) {
        C8255OooO0o0.OooOOO0(th, "<this>");
        C8255OooO0o0.OooOOO0(th2, "exception");
        if (th != th2) {
            Integer num = C8245HISPj7KHQ7.HISPj7KHQ7;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = C8244HISPj7KHQ7.HISPj7KHQ7;
            if (method != null) {
                method.invoke(th, new Object[]{th2});
            }
        }
    }

    public static int OooO0OO(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i2 = 0;
        for (int i3 : iArr) {
            int i4 = 0;
            while (i4 < i3) {
                zArr[i] = z;
                i4++;
                i++;
            }
            i2 += i3;
            z = !z;
        }
        return i2;
    }

    public static final C8638SJowARcXwM OooO0Oo(Decoder decoder) {
        C8255OooO0o0.OooOOO0(decoder, "<this>");
        C8638SJowARcXwM sJowARcXwM = decoder instanceof C8638SJowARcXwM ? (C8638SJowARcXwM) decoder : null;
        if (sJowARcXwM != null) {
            return sJowARcXwM;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + C8256OooO0oO.Wja3o2vx62(decoder.getClass()));
    }

    public static String OooO0o(int i, int i2, String str) {
        if (i < 0) {
            return OooOoOO("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return OooOoOO("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO(i2, "negative size: ").toString());
    }

    public static final C8624OooO0O0 OooO0o0(Encoder encoder) {
        C8255OooO0o0.OooOOO0(encoder, "<this>");
        C8624OooO0O0 oooO0O0 = encoder instanceof C8624OooO0O0 ? (C8624OooO0O0) encoder : null;
        if (oooO0O0 != null) {
            return oooO0O0;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + C8256OooO0oO.Wja3o2vx62(encoder.getClass()));
    }

    public static OooO0O0 OooO0oO(boolean z, FrameType frameType, byte[] bArr, boolean z2, boolean z3, boolean z4) {
        OooO0O0 oooO0O0;
        C8255OooO0o0.OooOOO0(frameType, "frameType");
        int i = cWbN6pumKk.HISPj7KHQ7[frameType.ordinal()];
        C7761OooO0Oo oooO0Oo = C7761OooO0Oo.o0000OO0;
        if (i == 1) {
            oooO0O0 = new OooO0O0(z, FrameType.BINARY, bArr, oooO0Oo, z2, z3, z4);
        } else if (i == 2) {
            oooO0O0 = new OooO0O0(z, FrameType.TEXT, bArr, oooO0Oo, z2, z3, z4);
        } else if (i == 3) {
            return new R7N8DF4OVS(bArr);
        } else {
            if (i == 4) {
                return new oOOO0O0O.oO0OO0O.SJowARcXwM(bArr);
            }
            if (i == 5) {
                return new oOOO0O0O.oO0OO0O.OyIbF7L6XB(bArr, oooO0Oo);
            }
            throw new NoWhenBranchMatchedException();
        }
        return oooO0O0;
    }

    public static final void OooO0oo(C8365OooOo0 oooOo0, CancellationException cancellationException) {
        C8395OoooOoO ooooOoO = (C8395OoooOoO) oooOo0.getCoroutineContext().get(C8362OooOOo0.o0000OO);
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + oooOo0).toString());
    }

    public static void OooOO0(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void OooOO0O(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(OooOoOO(str, objArr));
        }
    }

    public static void OooOO0o(String str, boolean z) {
        if (!z) {
            throw ParserException.createForMalformedContainer(str, (Throwable) null);
        }
    }

    public static void OooOOO(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void OooOOO0(int i, int i2) {
        String str;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                str = OooOoOO("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i));
            } else if (i2 >= 0) {
                str = OooOoOO("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO(i2, "negative size: ").toString());
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void OooOOOO(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(OooO0o(i, i2, FirebaseAnalytics.Param.INDEX));
        }
    }

    public static void OooOOOo(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? OooO0o(i, i3, "start index") : (i2 < 0 || i2 > i3) ? OooO0o(i2, i3, "end index") : OooOoOO("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void OooOOo(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static void OooOOo0(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void OooOOoo(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalStateException(OooOoOO(str, objArr));
        }
    }

    public static final void OooOo(C8365OooOo0 oooOo0) {
        SJowARcXwM.OooOOO0(oooOo0.getCoroutineContext());
    }

    public static boolean OooOo0(Object obj, Iterator it2) {
        if (obj == null) {
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it2.hasNext()) {
            if (obj.equals(it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static void OooOo00(Iterator it2) {
        it2.getClass();
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
    }

    public static final Object OooOo0O(Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        C8567OooOOO0 oooOOO0 = new C8567OooOOO0(eyd3oxazgv, eyd3oxazgv.getContext());
        Object OoooOo0 = C8255OooO0o0.OoooOo0(oooOOO0, oooOOO0, function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OoooOo0;
    }

    public static String OooOoO(String str, Object obj, Object obj2) {
        String concat = (str == null || str.length() <= 0) ? "" : str.concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return concat + "expected:<" + obj + "> but was:<" + obj2 + ">";
    }

    public static void OooOoO0(OooO0OO oooO0OO, Function2 function2) {
        for (Map.Entry entry : oooO0OO.entries()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static String OooOoOO(String str, Object... objArr) {
        int indexOf;
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i = 0;
        int i2 = 0;
        while (i < objArr.length && (indexOf = str.indexOf("%s", i2)) != -1) {
            sb.append(str.substring(i2, indexOf));
            sb.append(objArr[i]);
            i2 = indexOf + 2;
            i++;
        }
        sb.append(str.substring(i2));
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i3 = i + 1; i3 < objArr.length; i3++) {
                sb.append(", ");
                sb.append(objArr[i3]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static C10050OooOOo0 OooOoo(PublicKey publicKey) {
        if (publicKey instanceof GOST3410PublicKey) {
            GOST3410PublicKey gOST3410PublicKey = (GOST3410PublicKey) publicKey;
            oOOO0O0O.oOO0OOOO.OooO0OO BsUTWEAMAI = ((OooO00o) gOST3410PublicKey.getParameters()).BsUTWEAMAI();
            return new C10050OooOOo0(gOST3410PublicKey.getY(), new C10047OooOOOO(BsUTWEAMAI.Wja3o2vx62(), BsUTWEAMAI.eyd3OXAZgV(), BsUTWEAMAI.HISPj7KHQ7()));
        }
        throw new InvalidKeyException("can't identify GOST3410 public key: ".concat(publicKey.getClass().getName()));
    }

    public static C10048OooOOOo OooOoo0(PrivateKey privateKey) {
        if (privateKey instanceof GOST3410PrivateKey) {
            GOST3410PrivateKey gOST3410PrivateKey = (GOST3410PrivateKey) privateKey;
            oOOO0O0O.oOO0OOOO.OooO0OO BsUTWEAMAI = ((OooO00o) gOST3410PrivateKey.getParameters()).BsUTWEAMAI();
            return new C10048OooOOOo(gOST3410PrivateKey.getX(), new C10047OooOOOO(BsUTWEAMAI.Wja3o2vx62(), BsUTWEAMAI.eyd3OXAZgV(), BsUTWEAMAI.HISPj7KHQ7()));
        }
        throw new InvalidKeyException("can't identify GOST3410 private key.");
    }

    public static C8812OooO OooOooo(String str) {
        if (str.equals("SHA-256")) {
            return Wja3o2vx62.HISPj7KHQ7;
        }
        if (str.equals("SHA-512")) {
            return Wja3o2vx62.eyd3OXAZgV;
        }
        if (str.equals("SHAKE128")) {
            return Wja3o2vx62.OooO0O0;
        }
        if (str.equals("SHAKE256")) {
            return Wja3o2vx62.OooO0OO;
        }
        throw new IllegalArgumentException("unrecognized digest: ".concat(str));
    }

    public static boolean Oooo(Collection collection, Iterator it2) {
        collection.getClass();
        boolean z = false;
        while (it2.hasNext()) {
            if (collection.contains(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    public static final String Oooo0(String str, Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "block");
        return C3595DxDJysLV5r.OooOOO0(str) ? str == null ? "" : str : (String) function0.invoke();
    }

    public static Object Oooo000(Iterator it2, String str) {
        return it2.hasNext() ? it2.next() : str;
    }

    public static String Oooo00O(oOOO0O0O.Oooo0O0.SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "input");
        if (sJowARcXwM instanceof oOOO0O0O.Oooo0O0.cWbN6pumKk) {
            return "image/*";
        }
        if (sJowARcXwM instanceof oOOO0O0O.Oooo0O0.R7N8DF4OVS) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static String Oooo00o(C8812OooO oooO) {
        if (oooO.OooO0oO(Wja3o2vx62.HISPj7KHQ7)) {
            return "SHA256";
        }
        if (oooO.OooO0oO(Wja3o2vx62.eyd3OXAZgV)) {
            return "SHA512";
        }
        if (oooO.OooO0oO(Wja3o2vx62.OooO0O0)) {
            return "SHAKE128";
        }
        if (oooO.OooO0oO(Wja3o2vx62.OooO0OO)) {
            return "SHAKE256";
        }
        throw new IllegalArgumentException("unrecognized digest OID: " + oooO);
    }

    public static final boolean Oooo0O0(C8365OooOo0 oooOo0) {
        C8395OoooOoO ooooOoO = (C8395OoooOoO) oooOo0.getCoroutineContext().get(C8362OooOOo0.o0000OO);
        if (ooooOoO != null) {
            return ooooOoO.isActive();
        }
        return true;
    }

    public static o00000O0 Oooo0o(Iterator it2) {
        return it2 instanceof o00000O0 ? (o00000O0) it2 : new o00000O0(it2);
    }

    public static final oOOO0O0O.o000000o.OooO0O0 Oooo0o0(oOOO0O0O.o000000o.OooO0O0 oooO0O0, Function3 function3) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(function3, "measure");
        return oooO0O0.OoooO0O(new C1176OooO0oO(C0348OooO0Oo.eyd3OXAZgV() ? new LayoutModifierKt$layout$$inlined$debugInspectorInfo$1(function3) : C0348OooO0Oo.HISPj7KHQ7(), function3));
    }

    public static Object Oooo0oO(Iterator it2) {
        if (!it2.hasNext()) {
            return null;
        }
        Object next = it2.next();
        it2.remove();
        return next;
    }

    public static long Oooo0oo(C1913OooOOOo oooOOOo, int i, int i2) {
        oooOOOo.OooOooO(i);
        if (oooOOOo.HISPj7KHQ7() < 5) {
            return C.TIME_UNSET;
        }
        int OooO0OO = oooOOOo.OooO0OO();
        if ((8388608 & OooO0OO) != 0 || ((2096896 & OooO0OO) >> 8) != i2 || (OooO0OO & 32) == 0 || oooOOOo.OooOOo() < 7 || oooOOOo.HISPj7KHQ7() < 7 || (oooOOOo.OooOOo() & 16) != 16) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[6];
        oooOOOo.OooO00o(bArr, 0, 6);
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static int OoooO(Iterator it2) {
        long j = 0;
        while (it2.hasNext()) {
            it2.next();
            j++;
        }
        return com.google.common.primitives.HISPj7KHQ7.DxDJysLV5r(j);
    }

    public static final void OoooO0(androidx.compose.runtime.changelist.HISPj7KHQ7 hISPj7KHQ7, int i, Object obj) {
        int i2 = 1 << i;
        if ((hISPj7KHQ7.pushedObjectMask & i2) == 0) {
            hISPj7KHQ7.pushedObjectMask = i2 | hISPj7KHQ7.pushedObjectMask;
            hISPj7KHQ7.objectArgs[androidx.compose.runtime.changelist.HISPj7KHQ7.OooO0OO(hISPj7KHQ7, i)] = obj;
            return;
        }
        SJowARcXwM.Oooo00o("Already pushed argument " + hISPj7KHQ7.OooOO0().R7N8DF4OVS(i));
        throw null;
    }

    public static final void OoooO00(androidx.compose.runtime.changelist.HISPj7KHQ7 hISPj7KHQ7, int i, int i2) {
        int i3 = 1 << i;
        if ((hISPj7KHQ7.pushedIntMask & i3) == 0) {
            hISPj7KHQ7.pushedIntMask = i3 | hISPj7KHQ7.pushedIntMask;
            hISPj7KHQ7.intArgs[androidx.compose.runtime.changelist.HISPj7KHQ7.OooO0O0(hISPj7KHQ7, i)] = i2;
            return;
        }
        SJowARcXwM.Oooo00o("Already pushed argument " + hISPj7KHQ7.OooOO0().BsUTWEAMAI(i));
        throw null;
    }

    public static String OoooOO0(Throwable th) {
        C8255OooO0o0.OooOOO0(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String stringWriter2 = stringWriter.toString();
        C8255OooO0o0.OooOO0o(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static final File OoooOOO(String str) {
        try {
            if (C3595DxDJysLV5r.OooOOO0(str)) {
                return new File(String.valueOf(str));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String OoooOOo(float f) {
        int max = Math.max(1, 0);
        float pow = (float) Math.pow((double) 10.0f, (double) max);
        float f2 = f * pow;
        int i = (int) f2;
        if (f2 - ((float) i) >= 0.5f) {
            i++;
        }
        float f3 = ((float) i) / pow;
        return max > 0 ? String.valueOf(f3) : String.valueOf((int) f3);
    }

    public static final C0986Oooo0o0 OoooOo0(C0988Oooo0oo oooo0oo, C0988Oooo0oo oooo0oo2) {
        C8255OooO0o0.OooOOO0(oooo0oo2, "insets");
        return new C0986Oooo0o0(oooo0oo, oooo0oo2);
    }

    public static oOO00O OoooOoO(Iterator it2) {
        it2.getClass();
        return it2 instanceof oOO00O ? (oOO00O) it2 : new C5251o000OOo(it2, 0);
    }

    public static final C3036Oooo0oO OyIbF7L6XB(boolean z, boolean z2, C0932OooO0O0 oooO0O0, C2610o00O0O o00o0o, float f, float f2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        o00000O o00000o;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1097899920);
        C3036Oooo0oO HISPj7KHQ7 = androidx.compose.foundation.interaction.HISPj7KHQ7.HISPj7KHQ7(oooO0O0, dxDJysLV5r, (i >> 6) & 14);
        o00000O eyd3OXAZgV = ((C2564OooOo0O) o00o0o).eyd3OXAZgV(z, z2, oooO0O0, dxDJysLV5r, i & 8190);
        if (!((Boolean) HISPj7KHQ7.getValue()).booleanValue()) {
            f = f2;
        }
        if (z) {
            dxDJysLV5r.o0ooOO0(1685712037);
            o00000o = androidx.compose.animation.core.Wja3o2vx62.HISPj7KHQ7(f, oOOO0O0O.o00oo000.OooO0O0.Oooo00o(150, 0, (C0842OooO0oo) null, 6), dxDJysLV5r, 48);
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o0ooOO0(1685712135);
            o00000o = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(new C1482DxDJysLV5r(f2), dxDJysLV5r);
            dxDJysLV5r.OooOo(false);
        }
        C3036Oooo0oO OyIbF7L6XB = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(new C0886BsUTWEAMAI(((C1482DxDJysLV5r) o00000o.getValue()).BsUTWEAMAI(), new C1115Oooo0oO(((OooOO0O) eyd3OXAZgV.getValue()).OooO0oo())), dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return OyIbF7L6XB;
    }

    public static final void R7N8DF4OVS(WebView webView, String str) {
        C8255OooO0o0.OooOOO0(webView, "<this>");
        C8255OooO0o0.OooOOO0(str, "data");
        webView.loadDataWithBaseURL("https://appassets.androidplatform.net", str, "text/html", dc.N, (String) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00d7  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x016d  */
    /* JADX WARNING: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void SJowARcXwM(boolean r17, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO r18, oOOO0O0O.o000000o.OooO0O0 r19, long r20, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r22, int r23, int r24) {
        /*
            r6 = r18
            r7 = r23
            java.lang.String r0 = "progress"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            r8 = r22
            androidx.compose.runtime.DxDJysLV5r r8 = (androidx.compose.runtime.DxDJysLV5r) r8
            r0 = 632891183(0x25b9272f, float:3.2118936E-16)
            r8.o0ooOOo(r0)
            r0 = r24 & 1
            r1 = 4
            if (r0 == 0) goto L_0x001d
            r0 = r7 | 6
            r9 = r17
            goto L_0x002f
        L_0x001d:
            r0 = r7 & 14
            r9 = r17
            if (r0 != 0) goto L_0x002e
            boolean r0 = r8.OooO0oo(r9)
            if (r0 == 0) goto L_0x002b
            r0 = r1
            goto L_0x002c
        L_0x002b:
            r0 = 2
        L_0x002c:
            r0 = r0 | r7
            goto L_0x002f
        L_0x002e:
            r0 = r7
        L_0x002f:
            r2 = r24 & 2
            if (r2 == 0) goto L_0x0036
            r0 = r0 | 48
            goto L_0x0046
        L_0x0036:
            r2 = r7 & 112(0x70, float:1.57E-43)
            if (r2 != 0) goto L_0x0046
            boolean r2 = r8.OooO0oO(r6)
            if (r2 == 0) goto L_0x0043
            r2 = 32
            goto L_0x0045
        L_0x0043:
            r2 = 16
        L_0x0045:
            r0 = r0 | r2
        L_0x0046:
            r2 = r24 & 4
            if (r2 == 0) goto L_0x004f
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x004c:
            r3 = r19
            goto L_0x0061
        L_0x004f:
            r3 = r7 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x004c
            r3 = r19
            boolean r4 = r8.OooO0oO(r3)
            if (r4 == 0) goto L_0x005e
            r4 = 256(0x100, float:3.59E-43)
            goto L_0x0060
        L_0x005e:
            r4 = 128(0x80, float:1.794E-43)
        L_0x0060:
            r0 = r0 | r4
        L_0x0061:
            r4 = r7 & 7168(0x1c00, float:1.0045E-41)
            if (r4 != 0) goto L_0x007a
            r4 = r24 & 8
            if (r4 != 0) goto L_0x0074
            r4 = r20
            boolean r10 = r8.OooO0o(r4)
            if (r10 == 0) goto L_0x0076
            r10 = 2048(0x800, float:2.87E-42)
            goto L_0x0078
        L_0x0074:
            r4 = r20
        L_0x0076:
            r10 = 1024(0x400, float:1.435E-42)
        L_0x0078:
            r0 = r0 | r10
            goto L_0x007c
        L_0x007a:
            r4 = r20
        L_0x007c:
            r0 = r0 & 5851(0x16db, float:8.199E-42)
            r10 = 1170(0x492, float:1.64E-42)
            if (r0 != r10) goto L_0x008e
            boolean r0 = r8.OoooO0()
            if (r0 != 0) goto L_0x0089
            goto L_0x008e
        L_0x0089:
            r8.o0OoOo0()
            goto L_0x0166
        L_0x008e:
            r8.o00O0O()
            r0 = r7 & 1
            if (r0 == 0) goto L_0x00a2
            boolean r0 = r8.Oooo0oO()
            if (r0 == 0) goto L_0x009c
            goto L_0x00a2
        L_0x009c:
            r8.o0OoOo0()
            r10 = r3
        L_0x00a0:
            r11 = r4
            goto L_0x00bf
        L_0x00a2:
            if (r2 == 0) goto L_0x00a7
            oOOO0O0O.o000000o.OyIbF7L6XB r0 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            goto L_0x00a8
        L_0x00a7:
            r0 = r3
        L_0x00a8:
            r2 = r24 & 8
            if (r2 == 0) goto L_0x00bd
            oOOO0O0O.o00oO0o.OoooOo0 r2 = androidx.compose.material.OooO0OO.eyd3OXAZgV()
            java.lang.Object r2 = r8.OooOOOO(r2)
            oOOO0O0O.o00Ooo.OooOO0O r2 = (oOOO0O0O.o00Ooo.C2552OooOO0O) r2
            long r2 = r2.SJowARcXwM()
            r10 = r0
            r11 = r2
            goto L_0x00bf
        L_0x00bd:
            r10 = r0
            goto L_0x00a0
        L_0x00bf:
            r8.OooOoO0()
            float r13 = (float) r1
            r14 = 0
            java.lang.Object[] r0 = new java.lang.Object[r14]
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$e r2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$e.a
            r5 = 6
            r1 = 0
            r4 = 3080(0xc08, float:4.316E-42)
            r3 = r8
            java.lang.Object r0 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r0, r1, r2, r3, r4, r5)
            oOOO0O0O.o00oO0o.Oooo0oO r0 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r0
            boolean r1 = r6 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO
            if (r1 == 0) goto L_0x00da
            r1 = 1120403456(0x42c80000, float:100.0)
            goto L_0x00ff
        L_0x00da:
            boolean r1 = r6 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0
            if (r1 == 0) goto L_0x00f1
            r1 = r6
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o0 r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0) r1
            long r2 = r1.Wja3o2vx62
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x00ea
            goto L_0x00fe
        L_0x00ea:
            long r4 = r1.HISPj7KHQ7
            double r4 = (double) r4
            double r1 = (double) r2
            double r4 = r4 / r1
            float r1 = (float) r4
            goto L_0x00ff
        L_0x00f1:
            boolean r1 = r6 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o
            if (r1 == 0) goto L_0x00f6
            goto L_0x00fe
        L_0x00f6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0Oo r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo.HISPj7KHQ7
            boolean r1 = r6.equals(r1)
            if (r1 == 0) goto L_0x017f
        L_0x00fe:
            r1 = 0
        L_0x00ff:
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = java.lang.Math.max(r1, r2)
            r1 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r8.o0ooOO0(r1)
            java.lang.Object r1 = r8.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x0124
            androidx.compose.animation.core.HISPj7KHQ7 r1 = oOOO0O0O.o00O0O.SJowARcXwM.Wja3o2vx62(r2)
            r8.o000000(r1)
        L_0x0124:
            r8.OooOo(r14)
            r15 = r1
            androidx.compose.animation.core.HISPj7KHQ7 r15 = (androidx.compose.animation.core.HISPj7KHQ7) r15
            java.lang.Object r1 = r15.OooO00o()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setValue(r1)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r17)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$b r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$b
            r16 = 0
            r0 = r4
            r1 = r15
            r3 = r17
            r14 = r4
            r4 = r18
            r7 = r5
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            oOOO0O0O.o00oO0o.C3017OooOo.DxDJysLV5r(r6, r7, r14, r8)
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.cWbN6pumKk(r10, r13)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$c r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$c
            r1.<init>(r15, r13, r11)
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.ui.draw.HISPj7KHQ7.HISPj7KHQ7(r0, r1)
            r1 = 0
            androidx.compose.foundation.layout.BsUTWEAMAI.HISPj7KHQ7(r0, r8, r1)
            r3 = r10
            r4 = r11
        L_0x0166:
            androidx.compose.runtime.OooO0Oo r8 = r8.OooOoo0()
            if (r8 != 0) goto L_0x016d
            goto L_0x017e
        L_0x016d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$d r10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$d
            r0 = r10
            r1 = r17
            r2 = r18
            r6 = r23
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r8.OooOoO0(r10)
        L_0x017e:
            return
        L_0x017f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.C6887OooO0oo.SJowARcXwM(boolean, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO, oOOO0O0O.o000000o.OooO0O0, long, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static boolean Wja3o2vx62() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static final long eyd3OXAZgV(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = C1487OooO0Oo.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static final String o000oOoO(String str) {
        String str2 = C8337OooOOo0.o00O0O(str, RemoteSettings.FORWARD_SLASH_STRING, false) ? str : null;
        return str2 == null ? str.concat(RemoteSettings.FORWARD_SLASH_STRING) : str2;
    }

    public abstract boolean[] OooOo0o(String str);

    public int OooOooO() {
        return 10;
    }

    public abstract boolean Oooo0OO();

    public abstract void OoooO0O(com.itextpdf.text.pdf.SJowARcXwM sJowARcXwM);

    public C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (!str.isEmpty()) {
            int OooOooO = OooOooO();
            EncodeHintType encodeHintType = EncodeHintType.MARGIN;
            if (enumMap.containsKey(encodeHintType)) {
                OooOooO = Integer.parseInt(enumMap.get(encodeHintType).toString());
            }
            boolean[] OooOo0o = OooOo0o(str);
            int length = OooOo0o.length;
            int i = OooOooO + length;
            int max = Math.max(200, i);
            int max2 = Math.max(1, 200);
            int i2 = max / i;
            int i3 = (max - (length * i2)) / 2;
            C6228Wja3o2vx62 wja3o2vx62 = new C6228Wja3o2vx62(max, max2);
            int i4 = 0;
            while (i4 < length) {
                if (OooOo0o[i4]) {
                    wja3o2vx62.cWbN6pumKk(i3, 0, i2, max2);
                }
                i4++;
                i3 += i2;
            }
            return wja3o2vx62;
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
