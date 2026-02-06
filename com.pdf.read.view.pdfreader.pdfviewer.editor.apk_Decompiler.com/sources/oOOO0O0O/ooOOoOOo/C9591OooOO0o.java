package oOOO0O0O.oOOoOoOO;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.compose.foundation.layout.eyd3OXAZgV;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.layout.LayoutIdKt$layoutId$$inlined$debugInspectorInfo$1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.lifecycle.LifecycleOwner;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.ironsource.dc;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6917OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$m;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonNull;
import oOOO0O0O.Oooo000.C0600OooOoO0;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000OO.C1175OooO0o0;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0o.C1307DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2271SJowARcXwM;
import oOOO0O0O.o00OO0o.C2274eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2597OooooOO;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOOOOo.C4022HISPj7KHQ7;
import oOOO0O0O.o0Oo0.OooOO0O;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooO.C7743SJowARcXwM;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOoO0.C8361OooOOo;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8628OooO0o0;
import oOOO0O0O.oO0ooO0.C8631OooOO0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0ooooo.C8888HISPj7KHQ7;
import oOOO0O0O.oOO000o0.C8895HISPj7KHQ7;
import oOOO0O0O.oOO00OOo.C8918OooO00o;
import oOOO0O0O.oOO00OOo.C8924OyIbF7L6XB;
import oOOO0O0O.oOO00OOo.C8925R7N8DF4OVS;
import oOOO0O0O.oOO00ooo.C8969Wja3o2vx62;
import oOOO0O0O.oOO0OOOO.Wja3o2vx62;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOO0oo00.C9176OooOo0;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0oO.C9252HISPj7KHQ7;
import oOOO0O0O.oOo000OO.C9734HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00o00.C9878OooO0oO;
import oOOO0O0O.oOo00o00.OooO00o;
import oOOO0O0O.oOo00o00.OooO0o;
import oOOO0O0O.oOo00o00.OooOO0;
import oOOO0O0O.oOo00o00.OyIbF7L6XB;
import oOOO0O0O.oOo00o00.cWbN6pumKk;
import oOOO0O0O.ooooO000.C10008BsUTWEAMAI;
import oOOO0O0O.ooooO000.C10013OooO0o0;
import oOOO0O0O.ooooO000.C10014OooO0oO;
import oOOO0O0O.ooooO000.OooO0OO;
import oOOO0O0O.ooooO000.OooOOO;
import oOOO0O0O.ooooOOo0.C10036OooO0OO;
import oOOO0O0O.ooooOOo0.C10039OooO0o0;
import okhttp3.internal.http2.Settings;

/* renamed from: oOOO0O0O.oOOoOoOO.OooOO0o  reason: case insensitive filesystem */
public abstract class C9591OooOO0o implements OooOO0O {
    public static final HISPj7KHQ7 BsUTWEAMAI(DxDJysLV5r dxDJysLV5r, C0973OooOoOO oooOoOO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-1649000562);
        if ((i & 1) != 0) {
            dxDJysLV5r = C1079HISPj7KHQ7.DxDJysLV5r();
        }
        if ((i & 2) != 0) {
            float f = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.HISPj7KHQ7;
            oooOoOO = new C0973OooOoOO(f, f, f, f);
        }
        HISPj7KHQ7 Wja3o2vx62 = oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 230981251, new h$m(dxDJysLV5r, oooOoOO));
        dxDJysLV5r2.OooOo(false);
        return Wja3o2vx62;
    }

    public static final void DxDJysLV5r(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-72882467);
        eyd3OXAZgV eyd3oxazgv = eyd3OXAZgV.eyd3OXAZgV;
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) C2371HISPj7KHQ7.R7N8DF4OVS(dxDJysLV5r, -1323940314);
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
        HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(oooO0O0);
        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r.o0OOO0o();
            if (dxDJysLV5r.Oooo()) {
                dxDJysLV5r.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r.o00000();
            }
            dxDJysLV5r.OooOOoo();
            BsUTWEAMAI.OooO00o(eyd3oxazgv, androidx.compose.ui.node.HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
            BsUTWEAMAI.OooO00o(wja3o2vx62, androidx.compose.ui.node.HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
            BsUTWEAMAI.OooO00o(layoutDirection, androidx.compose.ui.node.HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
            dxDJysLV5r.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
            dxDJysLV5r.o0ooOO0(1142320198);
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(true);
            dxDJysLV5r.OooOo(false);
            dxDJysLV5r.OooOo(false);
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }

    public static final long HISPj7KHQ7(float f, float f2) {
        long floatToIntBits = (long) Float.floatToIntBits(f);
        long floatToIntBits2 = (((long) Float.floatToIntBits(f2)) & 4294967295L) | (floatToIntBits << 32);
        int i = oOOO0O0O.o00000OO.HISPj7KHQ7.HISPj7KHQ7;
        return floatToIntBits2;
    }

    public static final boolean OooO(int i, int i2) {
        return i == i2;
    }

    public static OooOOO OooO00o(C8829OooOOo0 oooOOo0, oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ7, C10008BsUTWEAMAI bsUTWEAMAI) {
        OooOO0 oooOO0;
        Object obj;
        Object oooOO0O;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            C8877cWbN6pumKk[] cwbn6pumkkArr = oooOOo0.o0000OO0;
            if (i == cwbn6pumkkArr.length) {
                return new OooOOO(arrayList);
            }
            C8877cWbN6pumKk cwbn6pumkk = cwbn6pumkkArr[i];
            if (cwbn6pumkk == null || (cwbn6pumkk instanceof OooOO0)) {
                oooOO0 = (OooOO0) cwbn6pumkk;
            } else if (cwbn6pumkk instanceof C8827OooOOOo) {
                oooOO0 = new OooOO0((C8827OooOOOo) cwbn6pumkk);
            } else if (cwbn6pumkk instanceof C8833OooOo00) {
                oooOO0 = new OooOO0((C8833OooOo00) cwbn6pumkk);
            } else {
                throw new IllegalArgumentException("unknown object in factory: ".concat(cwbn6pumkk.getClass().getName()));
            }
            C8817OooO0o oooO0o = oooOO0.o0000OO0;
            if (oooO0o instanceof C8833OooOo00) {
                C8833OooOo00 oooOo00 = (C8833OooOo00) oooO0o;
                int i2 = oooOo00.o0000OOO;
                if (i2 == 1) {
                    obj = OyIbF7L6XB.OooO00o(oooOo00);
                } else if (i2 == 2) {
                    obj = oooOo00.OooOOOo() ? cWbN6pumKk.OooO00o(oooOo00, true) : cWbN6pumKk.OooO00o(oooOo00, false);
                } else if (i2 == 3) {
                    obj = C9878OooO0oO.OooO00o(oooOo00);
                } else if (i2 == 4) {
                    obj = OooO0o.OooO00o(oooOo00);
                } else {
                    throw new IllegalStateException("unknown tag");
                }
            } else {
                obj = OooO00o.OooO0O0(oooO0o);
            }
            if (obj instanceof OooO00o) {
                oooOO0O = new C10014OooO0oO((OooO00o) obj, hISPj7KHQ7, bsUTWEAMAI);
            } else if (obj instanceof cWbN6pumKk) {
                oooOO0O = new OooO0OO((cWbN6pumKk) obj, hISPj7KHQ7, bsUTWEAMAI);
            } else {
                if (obj instanceof OyIbF7L6XB) {
                    C10013OooO0o0.eyd3OXAZgV(arrayList, (OyIbF7L6XB) obj, hISPj7KHQ7, bsUTWEAMAI);
                } else if (obj instanceof C9878OooO0oO) {
                    oooOO0O = new oOOO0O0O.ooooO000.OooOO0O((C9878OooO0oO) obj, hISPj7KHQ7, bsUTWEAMAI);
                }
                i++;
            }
            arrayList.add(oooOO0O);
            i++;
        }
    }

    public static long OooO0O0(int i, byte[] bArr) {
        if (bArr != null) {
            long j = 0;
            for (int i2 = 0; i2 < i; i2++) {
                j = (j << 8) | ((long) (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            }
            return j;
        }
        throw new NullPointerException("in == null");
    }

    public static final void OooO0OO(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException((i != i2 ? C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Both size ", " and step ", " must be greater than zero.") : OooOOO0.SJowARcXwM("size ", i, " must be greater than zero.")).toString());
        }
    }

    public static byte[] OooO0Oo(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            return bArr2;
        }
        throw new NullPointerException("in == null");
    }

    public static void OooO0o(byte[] bArr, int i, byte[] bArr2) {
        if (bArr2 == null) {
            throw new NullPointerException("src == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        } else if (bArr2.length + i <= bArr.length) {
            for (int i2 = 0; i2 < bArr2.length; i2++) {
                bArr[i + i2] = bArr2[i2];
            }
        } else {
            throw new IllegalArgumentException("src length + offset must not be greater than size of destination");
        }
    }

    public static byte[][] OooO0o0(byte[][] bArr) {
        if (bArr != null) {
            int i = 0;
            while (i < bArr.length) {
                if (bArr[i] != null) {
                    i++;
                }
            }
            byte[][] bArr2 = new byte[bArr.length][];
            for (int i2 = 0; i2 < bArr.length; i2++) {
                byte[] bArr3 = new byte[bArr[i2].length];
                bArr2[i2] = bArr3;
                byte[] bArr4 = bArr[i2];
                System.arraycopy(bArr4, 0, bArr3, 0, bArr4.length);
            }
            return bArr2;
        }
        throw new NullPointerException("in has null pointers");
    }

    public static Object OooO0oO(byte[] bArr, Class cls) {
        C9176OooOo0 oooOo0 = new C9176OooOo0(cls, new ByteArrayInputStream(bArr));
        Object readObject = oooOo0.readObject();
        if (oooOo0.available() != 0) {
            throw new IOException("unexpected data found at end of ObjectInputStream");
        } else if (cls.isInstance(readObject)) {
            return readObject;
        } else {
            throw new IOException("unexpected class found in ObjectInputStream");
        }
    }

    public static boolean OooO0oo(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static byte[] OooOO0(int i, int i2, byte[] bArr) {
        if (i < 0) {
            throw new IllegalArgumentException("offset hast to be >= 0");
        } else if (i2 < 0) {
            throw new IllegalArgumentException("length hast to be >= 0");
        } else if (i + i2 <= bArr.length) {
            byte[] bArr2 = new byte[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                bArr2[i3] = bArr[i + i3];
            }
            return bArr2;
        } else {
            throw new IllegalArgumentException("offset + length must not be greater then size of source array");
        }
    }

    public static Object OooOO0O(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        obj2.getClass();
        return obj2;
    }

    public static String OooOO0o(OooO oooO, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        SJowARcXwM HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
        return HISPj7KHQ7 != null ? new C9190BsUTWEAMAI(C3607eyd3OXAZgV.OooOOOO(oooO.SJowARcXwM(false), HISPj7KHQ7.Wja3o2vx62.BsUTWEAMAI(), HISPj7KHQ7.eyd3OXAZgV.BsUTWEAMAI(), dxDJysLV5r.Wja3o2vx62().SJowARcXwM(false))).toString() : new C9190BsUTWEAMAI(oooO.SJowARcXwM(false)).toString();
    }

    public static String OooOOO(C8812OooO oooO) {
        String str = (String) C8925R7N8DF4OVS.eyd3OXAZgV.get(oooO);
        if (str == null) {
            str = (String) oOOO0O0O.oOO00O00.DxDJysLV5r.eyd3OXAZgV.get(oooO);
        }
        if (str == null) {
            str = (String) C8895HISPj7KHQ7.Wja3o2vx62.get(oooO);
        }
        if (str == null) {
            str = (String) oOOO0O0O.oOO00O0.HISPj7KHQ7.eyd3OXAZgV.get(oooO);
        }
        if (str == null) {
            str = (String) C9734HISPj7KHQ7.eyd3OXAZgV.get(oooO);
        }
        if (str == null) {
            str = oOOO0O0O.oO.eyd3OXAZgV.BsUTWEAMAI(oooO);
        }
        if (str == null) {
            str = (String) oOOO0O0O.oOO0000O.HISPj7KHQ7.eyd3OXAZgV.get(oooO);
        }
        return str == null ? (String) C8969Wja3o2vx62.DxDJysLV5r.get(oooO) : str;
    }

    public static final Rect OooOOO0(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        TextPaint textPaint2 = textPaint;
        CharSequence charSequence2 = charSequence;
        int i3 = i;
        int i4 = i2;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            Class<MetricAffectingSpan> cls = MetricAffectingSpan.class;
            if (spanned.nextSpanTransition(i3 - 1, i4, cls) != i4) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint3 = new TextPaint();
                while (i3 < i4) {
                    int nextSpanTransition = spanned.nextSpanTransition(i3, i4, cls);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, nextSpanTransition, cls);
                    textPaint3.set(textPaint2);
                    C8255OooO0o0.OooOO0o(metricAffectingSpanArr, "spans");
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint3);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        C1307DxDJysLV5r.HISPj7KHQ7(textPaint3, charSequence2, i3, nextSpanTransition, rect2);
                    } else {
                        textPaint3.getTextBounds(charSequence.toString(), i3, nextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            C1307DxDJysLV5r.HISPj7KHQ7(textPaint2, charSequence2, i3, i4, rect3);
        } else {
            textPaint2.getTextBounds(charSequence.toString(), i3, i4, rect3);
        }
        return rect3;
    }

    public static C10036OooO0OO OooOOOO(oOOO0O0O.oOO0O0o0.HISPj7KHQ7 hISPj7KHQ7, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        if (!(dxDJysLV5r instanceof Wja3o2vx62)) {
            return new C10036OooO0OO(dxDJysLV5r.HISPj7KHQ7(), dxDJysLV5r.Wja3o2vx62(), dxDJysLV5r.DxDJysLV5r(), dxDJysLV5r.eyd3OXAZgV(), dxDJysLV5r.BsUTWEAMAI());
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) dxDJysLV5r;
        return new C10039OooO0o0(OooOOoo(wja3o2vx62.R7N8DF4OVS()), wja3o2vx62.HISPj7KHQ7(), wja3o2vx62.Wja3o2vx62(), wja3o2vx62.DxDJysLV5r(), wja3o2vx62.eyd3OXAZgV(), wja3o2vx62.BsUTWEAMAI());
    }

    public static Object OooOOOo(Iterable iterable) {
        Object next;
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (!list.isEmpty()) {
                return C3038OoooO.OooO00o(1, list);
            }
            throw new NoSuchElementException();
        }
        Iterator it2 = iterable.iterator();
        do {
            next = it2.next();
        } while (it2.hasNext());
        return next;
    }

    public static C8924OyIbF7L6XB OooOOo(C8812OooO oooO) {
        C8918OooO00o oooO00o = (C8918OooO00o) C8969Wja3o2vx62.eyd3OXAZgV.get(oooO);
        C8924OyIbF7L6XB oyIbF7L6XB = null;
        C8924OyIbF7L6XB DxDJysLV5r = oooO00o == null ? null : oooO00o.DxDJysLV5r();
        if (DxDJysLV5r != null) {
            return DxDJysLV5r;
        }
        C8918OooO00o oooO00o2 = (C8918OooO00o) C8925R7N8DF4OVS.Wja3o2vx62.get(oooO);
        C8924OyIbF7L6XB DxDJysLV5r2 = oooO00o2 == null ? null : oooO00o2.DxDJysLV5r();
        if (DxDJysLV5r2 == null) {
            C8918OooO00o oooO00o3 = (C8918OooO00o) oOOO0O0O.oOO00O00.DxDJysLV5r.Wja3o2vx62.get(oooO);
            DxDJysLV5r2 = oooO00o3 == null ? null : oooO00o3.DxDJysLV5r();
        }
        if (DxDJysLV5r2 == null) {
            C8918OooO00o oooO00o4 = (C8918OooO00o) oOOO0O0O.oOO00O0.HISPj7KHQ7.Wja3o2vx62.get(oooO);
            DxDJysLV5r2 = oooO00o4 == null ? null : oooO00o4.DxDJysLV5r();
        }
        if (DxDJysLV5r2 == null) {
            C8918OooO00o oooO00o5 = (C8918OooO00o) C9734HISPj7KHQ7.Wja3o2vx62.get(oooO);
            DxDJysLV5r2 = oooO00o5 == null ? null : oooO00o5.DxDJysLV5r();
        }
        if (DxDJysLV5r2 == null) {
            DxDJysLV5r2 = oOOO0O0O.oO.eyd3OXAZgV.DxDJysLV5r(oooO);
        }
        if (DxDJysLV5r2 != null) {
            return DxDJysLV5r2;
        }
        C8918OooO00o oooO00o6 = (C8918OooO00o) oOOO0O0O.oOO0000O.HISPj7KHQ7.Wja3o2vx62.get(oooO);
        if (oooO00o6 != null) {
            oyIbF7L6XB = oooO00o6.DxDJysLV5r();
        }
        return oyIbF7L6XB;
    }

    public static final Object OooOOo0(C1178OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(oooOO0o, "<this>");
        Object Wja3o2vx62 = oooOO0o.Wja3o2vx62();
        C1175OooO0o0 oooO0o0 = Wja3o2vx62 instanceof C1175OooO0o0 ? (C1175OooO0o0) Wja3o2vx62 : null;
        if (oooO0o0 != null) {
            return oooO0o0.R7N8DF4OVS();
        }
        return null;
    }

    public static C8812OooO OooOOoo(String str) {
        C8812OooO oooO = null;
        if (str == null || str.length() < 1) {
            return null;
        }
        int indexOf = str.indexOf(32);
        if (indexOf > 0) {
            str = str.substring(indexOf + 1);
        }
        char charAt = str.charAt(0);
        if (charAt >= '0' && charAt <= '2') {
            try {
                oooO = new C8812OooO(str);
            } catch (Exception unused) {
            }
        }
        if (oooO != null) {
            return oooO;
        }
        C8812OooO oooO2 = (C8812OooO) C8925R7N8DF4OVS.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.DxDJysLV5r(str));
        if (oooO2 == null) {
            oooO2 = (C8812OooO) oOOO0O0O.oOO00O00.DxDJysLV5r.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.DxDJysLV5r(str));
        }
        if (oooO2 == null) {
            oooO2 = (C8812OooO) C8895HISPj7KHQ7.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.R7N8DF4OVS(str));
        }
        if (oooO2 == null) {
            oooO2 = (C8812OooO) oOOO0O0O.oOO00O0.HISPj7KHQ7.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.DxDJysLV5r(str));
        }
        if (oooO2 == null) {
            oooO2 = (C8812OooO) C9734HISPj7KHQ7.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.DxDJysLV5r(str));
        }
        if (oooO2 == null) {
            oooO2 = oOOO0O0O.oO.eyd3OXAZgV.R7N8DF4OVS(str);
        }
        if (oooO2 == null) {
            oooO2 = (C8812OooO) oOOO0O0O.oOO0000O.HISPj7KHQ7.HISPj7KHQ7.get(oOOO0O0O.oOOO00oO.OooO00o.DxDJysLV5r(str));
        }
        return (oooO2 != null || !str.equals("curve25519")) ? oooO2 : C8888HISPj7KHQ7.HISPj7KHQ7;
    }

    public static final String OooOo(KClass kClass, C9249HISPj7KHQ7 hISPj7KHQ7, C9249HISPj7KHQ7 hISPj7KHQ72) {
        String str;
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "scopeQualifier");
        if (hISPj7KHQ7 == null || (str = hISPj7KHQ7.getValue()) == null) {
            str = "";
        }
        return C9252HISPj7KHQ7.HISPj7KHQ7(kClass) + ':' + str + ':' + hISPj7KHQ72;
    }

    public static int OooOo0(oOOO0O0O.oOO0O0o0.HISPj7KHQ7 hISPj7KHQ7, BigInteger bigInteger, BigInteger bigInteger2) {
        if (bigInteger != null) {
            return bigInteger.bitLength();
        }
        oOOO0O0O.oOO0OOOO.DxDJysLV5r eyd3OXAZgV = ((oOOO0O0O.oOO0OOO.Wja3o2vx62) hISPj7KHQ7).eyd3OXAZgV();
        return eyd3OXAZgV == null ? bigInteger2.bitLength() : eyd3OXAZgV.DxDJysLV5r().bitLength();
    }

    public static Object OooOo00(Iterable iterable) {
        Iterator it2 = iterable.iterator();
        Object next = it2.next();
        if (!it2.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it2.hasNext(); i++) {
            sb.append(", ");
            sb.append(it2.next());
        }
        if (it2.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static final String OooOo0O(C3061cWbN6pumKk cwbn6pumkk, int i) {
        String str;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-726638443);
        dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.eyd3OXAZgV());
        Resources resources = ((Context) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.DxDJysLV5r())).getResources();
        if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.NavigationMenu)) {
            str = resources.getString(R.string.navigation_menu);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.navigation_menu)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.CloseDrawer)) {
            str = resources.getString(R.string.close_drawer);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.close_drawer)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.CloseSheet)) {
            str = resources.getString(R.string.close_sheet);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.close_sheet)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.DefaultErrorMessage)) {
            str = resources.getString(R.string.default_error_message);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.st…ng.default_error_message)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.ExposedDropdownMenu)) {
            str = resources.getString(R.string.dropdown_menu);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.dropdown_menu)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.SliderRangeStart)) {
            str = resources.getString(R.string.range_start);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.range_start)");
        } else if (C2597OooooOO.SJowARcXwM(i, C2597OooooOO.SliderRangeEnd)) {
            str = resources.getString(R.string.range_end);
            C8255OooO0o0.OooOO0o(str, "resources.getString(R.string.range_end)");
        } else {
            str = "";
        }
        dxDJysLV5r.OooOo(false);
        return str;
    }

    public static final void OooOo0o(C9869SJowARcXwM sJowARcXwM, Throwable th) {
        try {
            C8361OooOOo oooOOo = (C8361OooOOo) sJowARcXwM.get(C8362OooOOo0.o0000OO0);
            if (oooOOo != null) {
                oooOOo.Oooo00O(sJowARcXwM, th);
            } else {
                C8553HISPj7KHQ7.eyd3OXAZgV(sJowARcXwM, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                C6887OooO0oo.OooO0O0(runtimeException, th);
                th = runtimeException;
            }
            C8553HISPj7KHQ7.eyd3OXAZgV(sJowARcXwM, th);
        }
    }

    public static final OooO0O0 OooOoO(OooO0O0 oooO0O0, String str) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        return oooO0O0.OoooO0O(new C1175OooO0o0(str, C0348OooO0Oo.eyd3OXAZgV() ? new LayoutIdKt$layoutId$$inlined$debugInspectorInfo$1(str) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static boolean OooOoO0(int i, long j) {
        if (j >= 0) {
            return j < (1 << i);
        }
        throw new IllegalStateException("index must not be negative");
    }

    public static String OooOoOO(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void OooOoo(C2271SJowARcXwM sJowARcXwM, int i, R7N8DF4OVS r7n8df4ovs) {
        long eventTime = sJowARcXwM.getEventTime(i);
        List cues = sJowARcXwM.getCues(eventTime);
        if (!cues.isEmpty()) {
            if (i != sJowARcXwM.getEventTimeCount() - 1) {
                long eventTime2 = sJowARcXwM.getEventTime(i + 1) - sJowARcXwM.getEventTime(i);
                if (eventTime2 > 0) {
                    r7n8df4ovs.accept(new C2274eyd3OXAZgV(cues, eventTime, eventTime2));
                    return;
                }
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final void OooOooO(int i) {
        throw new EOFException(OooOOO0.SJowARcXwM("Premature end of stream: expected ", i, " bytes"));
    }

    public static String OooOooo(String str, BigInteger bigInteger, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        OooO oooO;
        StringBuffer stringBuffer = new StringBuffer();
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        OooO Wja3o2vx622 = dxDJysLV5r.Wja3o2vx62();
        int signum = bigInteger.signum();
        if (signum == 0 || Wja3o2vx622.OooO0OO()) {
            oooO = Wja3o2vx622.HISPj7KHQ7.OooO00o();
        } else {
            BigInteger abs = bigInteger.abs();
            SJowARcXwM sJowARcXwM = Wja3o2vx622.HISPj7KHQ7;
            BigInteger bigInteger2 = sJowARcXwM.DxDJysLV5r;
            int OyIbF7L6XB = bigInteger2 == null ? sJowARcXwM.OyIbF7L6XB() + 1 : bigInteger2.bitLength();
            if (abs.bitLength() <= OyIbF7L6XB) {
                oOOO0O0O.oOO0OOo.OooOO0 oooOO0 = (oOOO0O0O.oOO0OOo.OooOO0) sJowARcXwM.OooO0Oo(Wja3o2vx622, "bc_fixed_point", new C4022HISPj7KHQ7(12, sJowARcXwM, Wja3o2vx622));
                oOOO0O0O.o00O00O.HISPj7KHQ7 hISPj7KHQ7 = oooOO0.Wja3o2vx62;
                int i = oooOO0.eyd3OXAZgV;
                int i2 = ((OyIbF7L6XB + i) - 1) / i;
                OooO OooO00o = sJowARcXwM.OooO00o();
                int i3 = i * i2;
                int[] OooO0O0 = oOOO0O0O.oOO0OoO0.SJowARcXwM.OooO0O0(i3, abs);
                int i4 = i3 - 1;
                for (int i5 = 0; i5 < i2; i5++) {
                    int i6 = 0;
                    for (int i7 = i4 - i5; i7 >= 0; i7 -= i2) {
                        int i8 = OooO0O0[i7 >>> 5] >>> (i7 & 31);
                        i6 = ((i6 ^ (i8 >>> 1)) << 1) ^ i8;
                    }
                    OooO00o = OooO00o.OooOOO0(hISPj7KHQ7.OooOo0(i6));
                }
                oooO = OooO00o.HISPj7KHQ7(oooOO0.HISPj7KHQ7);
                if (signum <= 0) {
                    oooO = oooO.OooO0o0();
                }
                if (!oooO.OooO0O0(false, false)) {
                    throw new IllegalStateException("Invalid result");
                }
            } else {
                throw new IllegalStateException("fixed-point comb doesn't support scalars larger than the curve order");
            }
        }
        OooO OooO0o = oooO.OooO0o();
        String str2 = str;
        stringBuffer.append(str);
        stringBuffer.append(" Private Key [");
        stringBuffer.append(OooOO0o(OooO0o, dxDJysLV5r));
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            X: ");
        OooO0o.Wja3o2vx62();
        stringBuffer.append(OooO0o.Wja3o2vx62.OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            Y: ");
        stringBuffer.append(OooO0o.BsUTWEAMAI().OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public static String Oooo(Iterable iterable) {
        StringBuilder sb = new StringBuilder(d9.i.d);
        boolean z = true;
        for (Object append : iterable) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(append);
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static byte[] Oooo0(C7737BsUTWEAMAI bsUTWEAMAI) {
        long Oooo0o = bsUTWEAMAI.Oooo0o();
        if (Oooo0o <= 2147483647L) {
            int i = (int) Oooo0o;
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<this>");
            if (i == 0) {
                return C7747DxDJysLV5r.HISPj7KHQ7;
            }
            byte[] bArr = new byte[i];
            C8258OooOO0.OooOoo0(bsUTWEAMAI, bArr, 0, i);
            return bArr;
        }
        throw new IllegalArgumentException("Unable to convert to a ByteArray: packet is too big");
    }

    public static String Oooo000(String str, OooO oooO, oOOO0O0O.oOO0OOOO.DxDJysLV5r dxDJysLV5r) {
        StringBuffer stringBuffer = new StringBuffer();
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        stringBuffer.append(str);
        stringBuffer.append(" Public Key [");
        stringBuffer.append(OooOO0o(oooO, dxDJysLV5r));
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            X: ");
        oooO.Wja3o2vx62();
        stringBuffer.append(oooO.Wja3o2vx62.OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("            Y: ");
        stringBuffer.append(oooO.BsUTWEAMAI().OooOO0O().toString(16));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public static final void Oooo00O(C8631OooOO0 oooOO0, String str, Boolean bool) {
        int i = C8636OyIbF7L6XB.HISPj7KHQ7;
        oooOO0.Wja3o2vx62(str, bool == null ? JsonNull.INSTANCE : new C8628OooO0o0(bool, false, (SerialDescriptor) null));
    }

    public static final void Oooo00o(C8631OooOO0 oooOO0, String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        oooOO0.Wja3o2vx62(str, C8636OyIbF7L6XB.Wja3o2vx62(str2));
    }

    public static final void Oooo0O0(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "uriString");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(1476919296);
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    public static void Oooo0OO(List list, C5380OooOOo0 oooOOo0, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (oooOOo0.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static final char[] Oooo0o(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
        }
        return cArr;
    }

    public static byte[] Oooo0o0(int i, long j) {
        byte[] bArr = new byte[i];
        for (int i2 = i - 1; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((int) j);
            j >>>= 8;
        }
        return bArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x005c A[LOOP:0: B:21:0x0056->B:23:0x005c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Oooo0oO(oOOO0O0O.o00OO0o.C2271SJowARcXwM r13, oOOO0O0O.o00OO0o.C2265OooO0oO r14, oOOO0O0O.o00O00O.R7N8DF4OVS r15) {
        /*
            long r0 = r14.HISPj7KHQ7
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 != 0) goto L_0x000e
            r4 = r5
            goto L_0x0027
        L_0x000e:
            int r4 = r13.getNextEventTimeIndex(r0)
            r6 = -1
            if (r4 != r6) goto L_0x0019
            int r4 = r13.getEventTimeCount()
        L_0x0019:
            if (r4 <= 0) goto L_0x0027
            int r6 = r4 + -1
            long r6 = r13.getEventTime(r6)
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0027
            int r4 = r4 + -1
        L_0x0027:
            long r0 = r14.HISPj7KHQ7
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0054
            int r2 = r13.getEventTimeCount()
            if (r4 >= r2) goto L_0x0054
            java.util.List r7 = r13.getCues(r0)
            long r2 = r13.getEventTime(r4)
            boolean r6 = r7.isEmpty()
            if (r6 != 0) goto L_0x0054
            long r8 = r14.HISPj7KHQ7
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 >= 0) goto L_0x0054
            oOOO0O0O.o00OO0o.eyd3OXAZgV r12 = new oOOO0O0O.o00OO0o.eyd3OXAZgV
            long r10 = r2 - r8
            r6 = r12
            r6.<init>(r7, r8, r10)
            r15.accept(r12)
            r2 = 1
            goto L_0x0055
        L_0x0054:
            r2 = r5
        L_0x0055:
            r3 = r4
        L_0x0056:
            int r6 = r13.getEventTimeCount()
            if (r3 >= r6) goto L_0x0062
            OooOoo(r13, r3, r15)
            int r3 = r3 + 1
            goto L_0x0056
        L_0x0062:
            boolean r14 = r14.Wja3o2vx62
            if (r14 == 0) goto L_0x008b
            if (r2 == 0) goto L_0x006a
            int r4 = r4 + -1
        L_0x006a:
            if (r5 >= r4) goto L_0x0072
            OooOoo(r13, r5, r15)
            int r5 = r5 + 1
            goto L_0x006a
        L_0x0072:
            if (r2 == 0) goto L_0x008b
            oOOO0O0O.o00OO0o.eyd3OXAZgV r14 = new oOOO0O0O.o00OO0o.eyd3OXAZgV
            java.util.List r7 = r13.getCues(r0)
            long r8 = r13.getEventTime(r4)
            long r2 = r13.getEventTime(r4)
            long r10 = r0 - r2
            r6 = r14
            r6.<init>(r7, r8, r10)
            r15.accept(r14)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOoOoOO.C9591OooOO0o.Oooo0oO(oOOO0O0O.o00OO0o.SJowARcXwM, oOOO0O0O.o00OO0o.OooO0oO, oOOO0O0O.o00O00O.R7N8DF4OVS):void");
    }

    public static final long Oooo0oo(long j) {
        return oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM((float) ((int) (j >> 32)), (float) ((int) (j & 4294967295L)));
    }

    public static File OoooO0(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, C2371HISPj7KHQ7.OyIbF7L6XB(str2, ".temp"));
    }

    public static oOOO0O0O.oO00OOO.OooO OoooO00(Object obj) {
        String replaceAll = obj.getClass().getName().replaceAll("\\$[0-9]+", "\\$");
        int lastIndexOf = replaceAll.lastIndexOf(36);
        if (lastIndexOf == -1) {
            lastIndexOf = replaceAll.lastIndexOf(46);
        }
        return new oOOO0O0O.oO00OOO.OooO(replaceAll.substring(lastIndexOf + 1));
    }

    public static final void OoooO0O(C7743SJowARcXwM sJowARcXwM, CharSequence charSequence, int i, int i2, Charset charset) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        C8255OooO0o0.OooOOO0(charSequence, "text");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        if (charset == oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7) {
            C7750eyd3OXAZgV DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, 1, (C7750eyd3OXAZgV) null);
            while (true) {
                try {
                    int Wja3o2vx62 = io.ktor.utils.io.core.internal.HISPj7KHQ7.Wja3o2vx62(DxDJysLV5r.SJowARcXwM(), charSequence, i, i2, DxDJysLV5r.OooO0O0(), DxDJysLV5r.cWbN6pumKk());
                    short s = ((short) (Wja3o2vx62 >>> 16)) & 65535;
                    i += s;
                    DxDJysLV5r.HISPj7KHQ7(((short) (Wja3o2vx62 & Settings.DEFAULT_INITIAL_WINDOW_SIZE)) & 65535);
                    int i3 = (s != 0 || i >= i2) ? i < i2 ? 1 : 0 : 8;
                    if (i3 > 0) {
                        DxDJysLV5r = C7747DxDJysLV5r.DxDJysLV5r(sJowARcXwM, i3, DxDJysLV5r);
                    } else {
                        return;
                    }
                } finally {
                    sJowARcXwM.eyd3OXAZgV();
                }
            }
        } else {
            CharsetEncoder newEncoder = charset.newEncoder();
            C8255OooO0o0.OooOO0o(newEncoder, "charset.newEncoder()");
            C8258OooOO0.OooOOOO(newEncoder, sJowARcXwM, charSequence, i, i2);
        }
    }

    public static final String OyIbF7L6XB(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        URI uri = new URI(str);
        String uri2 = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), (String) null, uri.getFragment()).toString();
        C8255OooO0o0.OooOO0o(uri2, "URI(this).run { URI(sche…l, fragment).toString() }");
        MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
        byte[] bytes = uri2.getBytes(oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        instance.update(bytes);
        byte[] digest = instance.digest();
        C8255OooO0o0.OooOO0o(digest, "md.digest()");
        char[] cArr = C6917OooO0oO.HISPj7KHQ7;
        char[] cArr2 = new char[(digest.length * 2)];
        int length = digest.length;
        for (int i = 0; i < length; i++) {
            byte b2 = digest[i];
            int i2 = i * 2;
            char[] cArr3 = C6917OooO0oO.HISPj7KHQ7;
            cArr2[i2] = cArr3[(b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 4];
            cArr2[i2 + 1] = cArr3[b2 & 15];
        }
        return new String(cArr2);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: kotlin.jvm.functions.Function1} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v2, resolved type: oOOO0O0O.o000000o.OyIbF7L6XB} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:141:0x039c  */
    /* JADX WARNING: Removed duplicated region for block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB r35, kotlin.jvm.functions.Function0 r36, oOOO0O0O.o000000o.OooO0O0 r37, kotlin.jvm.functions.Function7 r38, kotlin.jvm.functions.Function5 r39, kotlin.jvm.functions.Function6 r40, kotlin.jvm.functions.Function7 r41, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6919OooOO0o r42, kotlin.jvm.functions.Function0 r43, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r44, int r45, int r46) {
        /*
            r1 = r35
            r2 = r36
            r11 = r38
            r12 = r39
            r13 = r40
            r14 = r41
            r0 = r42
            r10 = r43
            r9 = r45
            r8 = r46
            java.lang.String r3 = "viewModel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r3)
            java.lang.String r3 = "viewVisibilityTracker"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r3)
            java.lang.String r3 = "onShouldReplay"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r3)
            r7 = r44
            androidx.compose.runtime.DxDJysLV5r r7 = (androidx.compose.runtime.DxDJysLV5r) r7
            r3 = -1861360611(0xffffffff910de41d, float:-1.1193232E-28)
            r7.o0ooOOo(r3)
            r3 = r8 & 1
            if (r3 == 0) goto L_0x0034
            r3 = r9 | 6
            goto L_0x0044
        L_0x0034:
            r3 = r9 & 14
            if (r3 != 0) goto L_0x0043
            boolean r3 = r7.OooO0oO(r1)
            if (r3 == 0) goto L_0x0040
            r3 = 4
            goto L_0x0041
        L_0x0040:
            r3 = 2
        L_0x0041:
            r3 = r3 | r9
            goto L_0x0044
        L_0x0043:
            r3 = r9
        L_0x0044:
            r4 = r8 & 2
            if (r4 == 0) goto L_0x004b
            r3 = r3 | 48
            goto L_0x005b
        L_0x004b:
            r4 = r9 & 112(0x70, float:1.57E-43)
            if (r4 != 0) goto L_0x005b
            boolean r4 = r7.OooO0oO(r2)
            if (r4 == 0) goto L_0x0058
            r4 = 32
            goto L_0x005a
        L_0x0058:
            r4 = 16
        L_0x005a:
            r3 = r3 | r4
        L_0x005b:
            r4 = r8 & 4
            if (r4 == 0) goto L_0x0064
            r3 = r3 | 384(0x180, float:5.38E-43)
        L_0x0061:
            r5 = r37
            goto L_0x0076
        L_0x0064:
            r5 = r9 & 896(0x380, float:1.256E-42)
            if (r5 != 0) goto L_0x0061
            r5 = r37
            boolean r6 = r7.OooO0oO(r5)
            if (r6 == 0) goto L_0x0073
            r6 = 256(0x100, float:3.59E-43)
            goto L_0x0075
        L_0x0073:
            r6 = 128(0x80, float:1.794E-43)
        L_0x0075:
            r3 = r3 | r6
        L_0x0076:
            r6 = r8 & 8
            if (r6 == 0) goto L_0x007d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L_0x008d
        L_0x007d:
            r6 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r6 != 0) goto L_0x008d
            boolean r6 = r7.OooO0oO(r11)
            if (r6 == 0) goto L_0x008a
            r6 = 2048(0x800, float:2.87E-42)
            goto L_0x008c
        L_0x008a:
            r6 = 1024(0x400, float:1.435E-42)
        L_0x008c:
            r3 = r3 | r6
        L_0x008d:
            r6 = r8 & 16
            r30 = 57344(0xe000, float:8.0356E-41)
            if (r6 == 0) goto L_0x0097
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L_0x00a7
        L_0x0097:
            r6 = r9 & r30
            if (r6 != 0) goto L_0x00a7
            boolean r6 = r7.OooO0oO(r12)
            if (r6 == 0) goto L_0x00a4
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a6
        L_0x00a4:
            r6 = 8192(0x2000, float:1.14794E-41)
        L_0x00a6:
            r3 = r3 | r6
        L_0x00a7:
            r6 = r8 & 32
            if (r6 == 0) goto L_0x00af
            r6 = 196608(0x30000, float:2.75506E-40)
        L_0x00ad:
            r3 = r3 | r6
            goto L_0x00c0
        L_0x00af:
            r6 = 458752(0x70000, float:6.42848E-40)
            r6 = r6 & r9
            if (r6 != 0) goto L_0x00c0
            boolean r6 = r7.OooO0oO(r13)
            if (r6 == 0) goto L_0x00bd
            r6 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00ad
        L_0x00bd:
            r6 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00ad
        L_0x00c0:
            r6 = r8 & 64
            if (r6 == 0) goto L_0x00c8
            r6 = 1572864(0x180000, float:2.204052E-39)
        L_0x00c6:
            r3 = r3 | r6
            goto L_0x00d9
        L_0x00c8:
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r9
            if (r6 != 0) goto L_0x00d9
            boolean r6 = r7.OooO0oO(r14)
            if (r6 == 0) goto L_0x00d6
            r6 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00c6
        L_0x00d6:
            r6 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00c6
        L_0x00d9:
            r6 = r8 & 128(0x80, float:1.794E-43)
            r15 = 29360128(0x1c00000, float:7.052966E-38)
            if (r6 == 0) goto L_0x00e3
            r6 = 12582912(0xc00000, float:1.7632415E-38)
        L_0x00e1:
            r3 = r3 | r6
            goto L_0x00f3
        L_0x00e3:
            r6 = r9 & r15
            if (r6 != 0) goto L_0x00f3
            boolean r6 = r7.OooO0oO(r0)
            if (r6 == 0) goto L_0x00f0
            r6 = 8388608(0x800000, float:1.17549435E-38)
            goto L_0x00e1
        L_0x00f0:
            r6 = 4194304(0x400000, float:5.877472E-39)
            goto L_0x00e1
        L_0x00f3:
            r6 = r8 & 256(0x100, float:3.59E-43)
            if (r6 == 0) goto L_0x00fb
            r6 = 100663296(0x6000000, float:2.4074124E-35)
        L_0x00f9:
            r3 = r3 | r6
            goto L_0x010c
        L_0x00fb:
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r6 = r6 & r9
            if (r6 != 0) goto L_0x010c
            boolean r6 = r7.OooO0oO(r10)
            if (r6 == 0) goto L_0x0109
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x00f9
        L_0x0109:
            r6 = 33554432(0x2000000, float:9.403955E-38)
            goto L_0x00f9
        L_0x010c:
            r6 = 191739611(0xb6db6db, float:4.5782105E-32)
            r6 = r6 & r3
            r15 = 38347922(0x2492492, float:1.4777643E-37)
            if (r6 != r15) goto L_0x0123
            boolean r6 = r7.OoooO0()
            if (r6 != 0) goto L_0x011c
            goto L_0x0123
        L_0x011c:
            r7.o0OoOo0()
            r3 = r5
            r12 = r7
            goto L_0x0395
        L_0x0123:
            if (r4 == 0) goto L_0x012a
            oOOO0O0O.o000000o.OyIbF7L6XB r4 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r31 = r4
            goto L_0x012c
        L_0x012a:
            r31 = r5
        L_0x012c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$a r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$a
            r6 = 0
            r5.<init>(r1, r6)
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r4, r5, r7)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r7.o0ooOO0(r5)
            oOOO0O0O.o000000o.DxDJysLV5r r5 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
            r15 = 0
            oOOO0O0O.o0000OO.OooOOO0 r5 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r5, r15, r7)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r6 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r7, r6)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r6 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r6
            oOOO0O0O.o00oO0o.OoooOo0 r15 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r15 = r7.OooOOOO(r15)
            androidx.compose.ui.unit.LayoutDirection r15 = (androidx.compose.ui.unit.LayoutDirection) r15
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r0 = r7.OooOOOO(r0)
            oOOO0O0O.o0000Oo0.o00O0O r0 = (oOOO0O0O.o0000Oo0.o00O0O) r0
            androidx.compose.ui.node.HISPj7KHQ7 r17 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r17.getClass()
            kotlin.jvm.functions.Function0 r8 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r9 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r31)
            oOOO0O0O.o00oO0o.DxDJysLV5r r10 = r7.Oooo00O()
            boolean r10 = r10 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r10 == 0) goto L_0x03ba
            r7.o0OOO0o()
            boolean r10 = r7.Oooo()
            if (r10 == 0) goto L_0x0185
            r7.OooOOOo(r8)
            goto L_0x0188
        L_0x0185:
            r7.o00000()
        L_0x0188:
            kotlin.jvm.functions.Function2 r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r7, r7, r5, r7, r6)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r15, r5, r7)
            kotlin.jvm.functions.Function2 r5 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r0, r5, r7)
            r7.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r7)
            r5 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r6 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r6, r9, r0, r7, r5)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r7.o0ooOO0(r0)
            oOOO0O0O.OooooOo.OooO0o r0 = oOOO0O0O.OooooOo.C0952OooO0o.HISPj7KHQ7
            r10 = r1
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI) r10
            oOOO0O0O.oO0oOoo0.OoooOOO r5 = r10.o0000oO0
            r9 = 8
            oOOO0O0O.o00oO0o.Oooo0oO r5 = androidx.compose.runtime.BsUTWEAMAI.eyd3OXAZgV(r5, r7, r9)
            kotlinx.coroutines.flow.OooOo0o r6 = r10.o0000o0o
            oOOO0O0O.o00oO0o.Oooo0oO r32 = androidx.compose.runtime.BsUTWEAMAI.eyd3OXAZgV(r6, r7, r9)
            r6 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r7.o0ooOO0(r6)
            java.lang.Object r8 = r7.OooooOo()
            java.lang.Object r15 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.Oooo00o r9 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            if (r8 != r15) goto L_0x01d9
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            androidx.compose.runtime.ParcelableSnapshotMutableState r8 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r8, r9)
            r7.o000000(r8)
        L_0x01d9:
            r15 = 0
            r7.OooOo(r15)
            oOOO0O0O.o00oO0o.Oooo0oO r8 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r8
            r7.o0ooOO0(r6)
            java.lang.Object r15 = r7.OooooOo()
            java.lang.Object r6 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r15 != r6) goto L_0x01f5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0Oo r6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo.HISPj7KHQ7
            androidx.compose.runtime.ParcelableSnapshotMutableState r15 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r6, r9)
            r7.o000000(r15)
        L_0x01f5:
            r6 = 0
            r7.OooOo(r6)
            r6 = r15
            oOOO0O0O.o00oO0o.Oooo0oO r6 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r6
            r15 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r7.o0ooOO0(r15)
            java.lang.Object r15 = r7.OooooOo()
            java.lang.Object r13 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r15 != r13) goto L_0x021a
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0o r13 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0o
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            r13.<init>(r15)
            androidx.compose.runtime.ParcelableSnapshotMutableState r15 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r13, r9)
            r7.o000000(r15)
        L_0x021a:
            r9 = 0
            r7.OooOo(r9)
            r13 = r15
            oOOO0O0O.o00oO0o.Oooo0oO r13 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r13
            java.lang.Object r15 = r13.getValue()
            r17 = r15
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0o r17 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o) r17
            java.lang.Object r5 = r5.getValue()
            r18 = r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0o r18 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6957OooOO0o) r18
            java.lang.Object r5 = r32.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r19 = r5.booleanValue()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$b r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$b
            r5.<init>(r1, r8)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$c r15 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$c
            r15.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$d r9 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$d
            r9.<init>(r1, r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$e r12 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$e
            r12.<init>(r1)
            r20 = r15
            oOOO0O0O.o000000o.OooO0O0 r15 = r0.Wja3o2vx62()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$f r11 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$f
            r33 = r0
            r0 = 0
            r11.<init>(r2, r1, r0)
            oOOO0O0O.o000000o.OooO0O0 r25 = androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(r15, r4, r11)
            r0 = 29360128(0x1c00000, float:7.052966E-38)
            r27 = r3 & r0
            java.lang.String r15 = r10.o0000oOo
            boolean r0 = r10.o0000oOO
            r28 = 0
            r29 = 0
            r4 = r20
            r11 = 0
            r16 = r0
            r20 = r5
            r21 = r4
            r22 = r42
            r23 = r9
            r24 = r12
            r26 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.OooO0O0.HISPj7KHQ7(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r0 = 1836184607(0x6d71f41f, float:4.6800632E27)
            r7.o0ooOO0(r0)
            r0 = 6
            if (r14 != 0) goto L_0x0291
            r15 = r6
            r12 = r7
            r16 = r8
            r34 = r10
            goto L_0x02e2
        L_0x0291:
            r4 = 1157296644(0x44faf204, float:2007.563)
            r7.o0ooOO0(r4)
            boolean r4 = r7.OooO0oO(r13)
            java.lang.Object r5 = r7.OooooOo()
            if (r4 != 0) goto L_0x02a7
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r4) goto L_0x02af
        L_0x02a7:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$g r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$g
            r5.<init>(r13)
            r7.o000000(r5)
        L_0x02af:
            r7.OooOo(r11)
            r9 = r5
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r4 = r8.getValue()
            r5 = r4
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.booleanValue()
            java.lang.Object r4 = r6.getValue()
            r12 = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO) r12
            int r3 = r3 >> 12
            r3 = r3 & r30
            r3 = r3 | r0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r3)
            r3 = r41
            r4 = r33
            r15 = r6
            r6 = r12
            r12 = r7
            r7 = r9
            r16 = r8
            r8 = r43
            r9 = r12
            r34 = r10
            r10 = r13
            r3.invoke(r4, r5, r6, r7, r8, r9, r10)
        L_0x02e2:
            r12.OooOo(r11)
            java.lang.Object r3 = r15.getValue()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO) r3
            boolean r3 = r3 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO
            r13 = 1
            r3 = r3 ^ r13
            java.lang.Object r4 = r16.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x0300
            if (r3 == 0) goto L_0x02fe
            goto L_0x0300
        L_0x02fe:
            r3 = r11
            goto L_0x0301
        L_0x0300:
            r3 = r13
        L_0x0301:
            r4 = 1836185205(0x6d71f675, float:4.6802397E27)
            r12.o0ooOO0(r4)
            if (r38 != 0) goto L_0x030a
            goto L_0x032e
        L_0x030a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r3)
            java.lang.Object r3 = r32.getValue()
            r6 = r3
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$h r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$h
            r7.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$i r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$i
            r8.<init>(r1)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            r3 = r38
            r4 = r33
            r9 = r12
            r3.invoke(r4, r5, r6, r7, r8, r9, r10)
        L_0x032e:
            r12.OooOo(r11)
            r3 = 1836185480(0x6d71f788, float:4.680321E27)
            r12.o0ooOO0(r3)
            if (r39 != 0) goto L_0x033a
            goto L_0x0357
        L_0x033a:
            java.lang.Object r3 = r16.getValue()
            r5 = r3
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            r5.getClass()
            java.lang.Object r3 = r15.getValue()
            r6 = r3
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO r6 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO) r6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r3 = r39
            r4 = r33
            r7 = r12
            r3.invoke(r4, r5, r6, r7, r8)
        L_0x0357:
            r12.OooOo(r11)
            r3 = 192254136(0xb7590b8, float:4.7294158E-32)
            r12.o0ooOO0(r3)
            if (r40 != 0) goto L_0x0363
            goto L_0x038a
        L_0x0363:
            r3 = r34
            oOOO0O0O.oO0oOoo0.OoooOOO r3 = r3.o000OoO
            r4 = 8
            oOOO0O0O.o00oO0o.Oooo0oO r3 = androidx.compose.runtime.BsUTWEAMAI.eyd3OXAZgV(r3, r12, r4)
            java.lang.Object r3 = r3.getValue()
            r5 = r3
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooOO0) r5
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$j r6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$j
            r6.<init>(r1)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$k r7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$k
            r7.<init>(r1)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r3 = r40
            r4 = r33
            r8 = r12
            r3.invoke(r4, r5, r6, r7, r8, r9)
        L_0x038a:
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r12, r11, r11, r11, r13)
            r12.OooOo(r11)
            r12.OooOo(r11)
            r3 = r31
        L_0x0395:
            androidx.compose.runtime.OooO0Oo r12 = r12.OooOoo0()
            if (r12 != 0) goto L_0x039c
            goto L_0x03b9
        L_0x039c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$l r13 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h$l
            r0 = r13
            r1 = r35
            r2 = r36
            r4 = r38
            r5 = r39
            r6 = r40
            r7 = r41
            r8 = r42
            r9 = r43
            r10 = r45
            r11 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.OooOoO0(r13)
        L_0x03b9:
            return
        L_0x03ba:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOOoOoOO.C9591OooOO0o.R7N8DF4OVS(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB, kotlin.jvm.functions.Function0, oOOO0O0O.o000000o.OooO0O0, kotlin.jvm.functions.Function7, kotlin.jvm.functions.Function5, kotlin.jvm.functions.Function6, kotlin.jvm.functions.Function7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0o, kotlin.jvm.functions.Function0, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static C0600OooOoO0 SJowARcXwM(androidx.activity.DxDJysLV5r dxDJysLV5r, LifecycleOwner lifecycleOwner, Function1 function1, int i) {
        if ((i & 1) != 0) {
            lifecycleOwner = null;
        }
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        C8255OooO0o0.OooOOO0(function1, "onBackPressed");
        C0600OooOoO0 oooOoO0 = new C0600OooOoO0(true, function1);
        if (lifecycleOwner != null) {
            dxDJysLV5r.R7N8DF4OVS(lifecycleOwner, oooOoO0);
        } else {
            dxDJysLV5r.cWbN6pumKk(oooOoO0);
        }
        return oooOoO0;
    }

    public static File Wja3o2vx62(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, str2);
    }

    public static boolean cWbN6pumKk(Iterable iterable, Collection collection) {
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        iterable.getClass();
        return C6887OooO0oo.OooO00o(collection, iterable.iterator());
    }

    public static final long eyd3OXAZgV(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public abstract void OooOoo0(OooOo00 oooOo00, IOException iOException);
}
