package oOOO0O0O.o0O000oo;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import androidx.compose.material.OooO0OO;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import androidx.compose.ui.semantics.BsUTWEAMAI;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.d9;
import com.itextpdf.text.xml.xmp.DublinCoreSchema;
import com.itextpdf.xmp.XMPException;
import com.moloco.sdk.internal.OooO00o;
import com.moloco.sdk.internal.OooO0O0;
import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.OooOOOO;
import com.moloco.sdk.internal.publisher.C6895OooOo0o;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.C6933OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.service.AppMonitorService;
import io.ktor.http.BadContentTypeFormatException;
import io.ktor.http.Wja3o2vx62;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.file.FileVisitResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.path.IllegalFileNameException;
import kotlin.io.path.OnErrorResult;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.Ooooo00.C0880OyIbF7L6XB;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o0000Oo0.C1258Ooooo00;
import oOOO0O0O.o0000Oo0.C1259Ooooo0o;
import oOOO0O0O.o0000OoO.C1273DxDJysLV5r;
import oOOO0O0O.o0000o0O.R7N8DF4OVS;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00o0O00.C2785HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0Ooo0oO.C5376OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0ooo0o.C6832eyd3OXAZgV;
import oOOO0O0O.o0ooo0oo.C6836OooO00o;
import oOOO0O0O.o0ooo0oo.C6838OooO0OO;
import oOOO0O0O.o0ooo0oo.C6840OooO0o;
import oOOO0O0O.o0ooo0oo.C6845SJowARcXwM;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.o0oooO0.C6852eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8247DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoOO.C8420DxDJysLV5r;
import oOOO0O0O.oO0oOoOO.C8422R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8815OooO0OO;
import oOOO0O0O.oO0oooOo.o0Oo0oo;
import oOOO0O0O.ooOO.C3549R7N8DF4OVS;
import okhttp3.HttpUrl;
import org.slf4j.Marker;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* renamed from: oOOO0O0O.o0O000oo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C3595DxDJysLV5r {
    public static final C6933OooO0Oo BsUTWEAMAI(HISPj7KHQ7 hISPj7KHQ7, long j, long j2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(571957227);
        if ((i & 1) != 0) {
            hISPj7KHQ7 = C1273DxDJysLV5r.HISPj7KHQ7(dxDJysLV5r, R.drawable.ic_round_close_24);
        }
        HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        if ((i & 2) != 0) {
            j = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.eyd3OXAZgV;
        }
        long j3 = j;
        C3549R7N8DF4OVS r7n8df4ovs = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.BsUTWEAMAI;
        if ((i & 8) != 0) {
            j2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.DxDJysLV5r;
        }
        C6933OooO0Oo oooO0Oo = new C6933OooO0Oo(hISPj7KHQ72, "Close", j3, r7n8df4ovs, j2);
        dxDJysLV5r.OooOo(false);
        return oooO0Oo;
    }

    public static C6895OooOo0o DxDJysLV5r(AdShowListener adShowListener, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, Function0 function0, Function0 function02, AdFormatType adFormatType) {
        OooOOO oooOOO = (OooOOO) OooOOOO.HISPj7KHQ7.getValue();
        OooO00o oooO00o = (OooO00o) OooO0O0.HISPj7KHQ7.getValue();
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(oooOOO, "sdkEventUrlTracker");
        C8255OooO0o0.OooOOO0(oooO00o, "bUrlTracker");
        C8255OooO0o0.OooOOO0(adFormatType, "adType");
        return new C6895OooOo0o(adShowListener, oooO0Oo, oyIbF7L6XB, function0, function02, oooOOO, oooO00o, adFormatType);
    }

    public static final cWbN6pumKk HISPj7KHQ7() {
        return new cWbN6pumKk(new Path());
    }

    public static boolean OooO(Object obj, Object obj2) {
        return obj == obj2 || !(obj == null || obj2 == null || !obj.equals(obj2));
    }

    public static final boolean OooO00o(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        return eyd3OXAZgV.HISPj7KHQ7(dxDJysLV5r.R7N8DF4OVS(), BsUTWEAMAI.DxDJysLV5r()) == null;
    }

    public static final boolean OooO0O0(androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        return dxDJysLV5r.SJowARcXwM().OooOoo() == LayoutDirection.Rtl;
    }

    public static long OooO0OO(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, OooO0o0(j2, j)));
        return j2;
    }

    public static long OooO0Oo(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, OooO0o0(j2, j)));
        return j2;
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public static C6838OooO0OO OooO0o(C6836OooO00o oooO00o, C6838OooO0OO oooO0OO, Node node, String str, boolean z) {
        C6832eyd3OXAZgV HISPj7KHQ7 = C6831Wja3o2vx62.HISPj7KHQ7();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI != null) {
            if ("http://purl.org/dc/1.1/".equals(namespaceURI)) {
                namespaceURI = DublinCoreSchema.DEFAULT_XPATH_URI;
            }
            C6840OooO0o oooO0o = (C6840OooO0o) HISPj7KHQ7;
            String Wja3o2vx62 = oooO0o.Wja3o2vx62(namespaceURI);
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = oooO0o.BsUTWEAMAI(namespaceURI, node.getPrefix() != null ? node.getPrefix() : "_dflt");
            }
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(Wja3o2vx62);
            OooOO0O.append(node.getLocalName());
            String sb = OooOO0O.toString();
            ? wja3o2vx62 = new C6851Wja3o2vx62();
            boolean z2 = false;
            if (z) {
                oooO0OO = C4651Wja3o2vx62.OooOo0o(oooO00o.eyd3OXAZgV(), namespaceURI, "_dflt", true);
                oooO0OO.OooOoO0(false);
                if (oooO0o.HISPj7KHQ7(sb) != null) {
                    oooO00o.eyd3OXAZgV().OooOo0o(true);
                    oooO0OO.OooOo0o(true);
                    z2 = true;
                }
            }
            boolean equals = "rdf:li".equals(sb);
            boolean equals2 = "rdf:value".equals(sb);
            C6838OooO0OO oooO0OO2 = new C6838OooO0OO(sb, str, wja3o2vx62);
            oooO0OO2.OooOo0O(z2);
            if (!equals2) {
                oooO0OO.Wja3o2vx62(oooO0OO2);
            } else {
                oooO0OO.HISPj7KHQ7(1, oooO0OO2);
            }
            if (equals2) {
                if (z || !oooO0OO.OooO0Oo().DxDJysLV5r(256)) {
                    throw new XMPException("Misplaced rdf:value element", 202);
                }
                oooO0OO.OooOo(true);
            }
            if (equals) {
                if (oooO0OO.OooO0Oo().DxDJysLV5r(512)) {
                    oooO0OO2.OooOoO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                } else {
                    throw new XMPException("Misplaced rdf:li element", 202);
                }
            }
            return oooO0OO2;
        }
        throw new XMPException("XML namespace required for all elements and attributes", 202);
    }

    public static long OooO0o0(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static void OooO0oO(C6838OooO0OO oooO0OO, String str, String str2) {
        if ("xml:lang".equals(str)) {
            str2 = C6845SJowARcXwM.BsUTWEAMAI(str2);
        }
        oooO0OO.eyd3OXAZgV(new C6838OooO0OO(str, str2, (C6852eyd3OXAZgV) null));
    }

    public static boolean OooO0oo(C2785HISPj7KHQ7 hISPj7KHQ7, C2785HISPj7KHQ7 hISPj7KHQ72) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "ruleComponent");
        if (hISPj7KHQ7 == null) {
            return C8255OooO0o0.OooO0o(hISPj7KHQ72.Wja3o2vx62(), Marker.ANY_MARKER) && C8255OooO0o0.OooO0o(hISPj7KHQ72.HISPj7KHQ7(), Marker.ANY_MARKER);
        }
        if (!OooOO0.o0Oo0oo(hISPj7KHQ7.toString(), Marker.ANY_MARKER, false)) {
            return (C8255OooO0o0.OooO0o(hISPj7KHQ7.Wja3o2vx62(), hISPj7KHQ72.Wja3o2vx62()) || OoooOOO(hISPj7KHQ7.Wja3o2vx62(), hISPj7KHQ72.Wja3o2vx62())) && (C8255OooO0o0.OooO0o(hISPj7KHQ7.HISPj7KHQ7(), hISPj7KHQ72.HISPj7KHQ7()) || OoooOOO(hISPj7KHQ7.HISPj7KHQ7(), hISPj7KHQ72.HISPj7KHQ7()));
        }
        throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
    }

    public static void OooOO0(String str) {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 18) {
            Trace.beginSection(str);
        }
    }

    public static final void OooOO0O(java.nio.file.Path path) {
        C8255OooO0o0.OooOOO0(path, "<this>");
        java.nio.file.Path fileName = path.getFileName();
        String obj = fileName != null ? fileName.toString() : null;
        if (obj == null) {
            obj = "";
        }
        int hashCode = obj.hashCode();
        if (hashCode != 46) {
            if (hashCode != 1518) {
                if (hashCode != 45679) {
                    if (hashCode != 45724) {
                        if (hashCode != 1472) {
                            if (hashCode != 1473 || !obj.equals("./")) {
                                return;
                            }
                        } else if (!obj.equals("..")) {
                            return;
                        }
                    } else if (!obj.equals("..\\")) {
                        return;
                    }
                } else if (!obj.equals("../")) {
                    return;
                }
            } else if (!obj.equals(".\\")) {
                return;
            }
        } else if (!obj.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    public static final String OooOO0o(String str, String str2) {
        C8255OooO0o0.OooOOO0(str2, "returnValue");
        if (!OooOOO0(str)) {
            return str2;
        }
        C8255OooO0o0.OooOO0(str);
        return str;
    }

    public static final void OooOOO(int i, int i2) {
        throw new EOFException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Unable to discard ", " bytes: only ", " available for writing"));
    }

    public static final boolean OooOOO0(String str) {
        if (str == null) {
            return false;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i : length), 32) <= 0;
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        if (C8255OooO0o0.OooO0o(str.subSequence(i, length + 1).toString(), "null")) {
            return false;
        }
        int length2 = str.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length2) {
            boolean z4 = C8255OooO0o0.OooOOo(str.charAt(!z3 ? i2 : length2), 32) <= 0;
            if (!z3) {
                if (!z4) {
                    z3 = true;
                } else {
                    i2++;
                }
            } else if (!z4) {
                break;
            } else {
                length2--;
            }
        }
        return str.subSequence(i2, length2 + 1).toString().length() != 0;
    }

    public static final C0880OyIbF7L6XB OooOOOO(C0880OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "<this>");
        C0880OyIbF7L6XB eyd3OXAZgV = oyIbF7L6XB.eyd3OXAZgV();
        int Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62();
        for (int i = 0; i < Wja3o2vx62; i++) {
            eyd3OXAZgV.BsUTWEAMAI(oyIbF7L6XB.HISPj7KHQ7(i), i);
        }
        return eyd3OXAZgV;
    }

    public static final java.nio.file.Path OooOOOo(java.nio.file.Path path, java.nio.file.Path path2, java.nio.file.Path path3, java.nio.file.Path path4) {
        C8255OooO0o0.OooOOO0(path4, "<this>");
        C8255OooO0o0.OooOOO0(path, "base");
        try {
            java.nio.file.Path resolve = path2.resolve(C8420DxDJysLV5r.HISPj7KHQ7(path4, path).toString());
            if (resolve.normalize().startsWith(path3)) {
                return resolve;
            }
            throw new IllegalFileNameException(path4, resolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage() + "\nthis path: " + path4 + "\nbase path: " + path, e);
        }
    }

    public static final void OooOOo(int i, int i2) {
        throw new EOFException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "Unable to discard ", " bytes: only ", " available for reading"));
    }

    public static final FileVisitResult OooOOo0(Function3 function3, java.nio.file.Path path, java.nio.file.Path path2, java.nio.file.Path path3, java.nio.file.Path path4, Exception exc) {
        int i = C8422R7N8DF4OVS.Wja3o2vx62[((OnErrorResult) function3.invoke(path4, OooOOOo(path, path2, path3, path4), exc)).ordinal()];
        if (i == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void OooOOoo(R7N8DF4OVS r7n8df4ovs, OooO0o oooO0o, C1089OooO0Oo oooO0Oo, C1114Oooo0o0 oooo0o0, SJowARcXwM sJowARcXwM) {
        List OooOO0o = r7n8df4ovs.OooOO0o();
        int size = OooOO0o.size();
        for (int i = 0; i < size; i++) {
            oOOO0O0O.o0000o0O.SJowARcXwM sJowARcXwM2 = (oOOO0O0O.o0000o0O.SJowARcXwM) OooOO0o.get(i);
            ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).OooOOoo(oooO0o, oooO0Oo, oooo0o0, sJowARcXwM);
            oooO0o.cWbN6pumKk(0.0f, ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).SJowARcXwM());
        }
    }

    public static Object OooOo(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static final C1258Ooooo00 OooOo0(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "<this>");
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((C1258Ooooo00) list.get(i2)).DxDJysLV5r() == i) {
                return (C1258Ooooo00) list.get(i2);
            }
        }
        return null;
    }

    public static void OooOo00() {
        if (C4650Oooo0o0.HISPj7KHQ7 >= 18) {
            Trace.endSection();
        }
    }

    public static final androidx.compose.ui.node.BsUTWEAMAI OooOo0O(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, Function1 function1) {
        for (androidx.compose.ui.node.BsUTWEAMAI Oooo = bsUTWEAMAI.Oooo(); Oooo != null; Oooo = Oooo.Oooo()) {
            if (((Boolean) function1.invoke(Oooo)).booleanValue()) {
                return Oooo;
            }
        }
        return null;
    }

    public static int OooOo0o(InputStream inputStream) {
        if (inputStream instanceof o0Oo0oo) {
            return ((o0Oo0oo) inputStream).Wja3o2vx62();
        }
        if (inputStream instanceof C8815OooO0OO) {
            return ((C8815OooO0OO) inputStream).OyIbF7L6XB();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < 2147483647L) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        long maxMemory = Runtime.getRuntime().maxMemory();
        if (maxMemory > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int) maxMemory;
    }

    public static final void OooOoO(Region region, androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r, LinkedHashMap linkedHashMap, androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r2) {
        androidx.compose.ui.node.BsUTWEAMAI SJowARcXwM;
        boolean z = !dxDJysLV5r2.OyIbF7L6XB().OooooOO() || !dxDJysLV5r2.OyIbF7L6XB().OooooO0();
        if (region.isEmpty() && dxDJysLV5r2.cWbN6pumKk() != dxDJysLV5r.cWbN6pumKk()) {
            return;
        }
        if (!z || dxDJysLV5r2.OooO0o()) {
            Rect Ooooo0o = C8255OooO0o0.Ooooo0o(dxDJysLV5r2.OooO0Oo());
            Region region2 = new Region();
            region2.set(Ooooo0o);
            int cWbN6pumKk = dxDJysLV5r2.cWbN6pumKk() == dxDJysLV5r.cWbN6pumKk() ? -1 : dxDJysLV5r2.cWbN6pumKk();
            if (region2.op(region, region2, Region.Op.INTERSECT)) {
                Integer valueOf = Integer.valueOf(cWbN6pumKk);
                Rect bounds = region2.getBounds();
                C8255OooO0o0.OooOO0o(bounds, "region.bounds");
                linkedHashMap.put(valueOf, new C1259Ooooo0o(dxDJysLV5r2, bounds));
                List BsUTWEAMAI = dxDJysLV5r2.BsUTWEAMAI(false);
                for (int size = BsUTWEAMAI.size() - 1; -1 < size; size--) {
                    OooOoO(region, dxDJysLV5r, linkedHashMap, (androidx.compose.ui.semantics.DxDJysLV5r) BsUTWEAMAI.get(size));
                }
                region.op(Ooooo0o, region, Region.Op.REVERSE_DIFFERENCE);
            } else if (dxDJysLV5r2.OooO0o()) {
                androidx.compose.ui.semantics.DxDJysLV5r OooO0O0 = dxDJysLV5r2.OooO0O0();
                linkedHashMap.put(Integer.valueOf(cWbN6pumKk), new C1259Ooooo0o(dxDJysLV5r2, C8255OooO0o0.Ooooo0o((OooO0O0 == null || (SJowARcXwM = OooO0O0.SJowARcXwM()) == null || !SJowARcXwM.OooooOO()) ? new oOOO0O0O.o00000OO.DxDJysLV5r(0.0f, 0.0f, 10.0f, 10.0f) : OooO0O0.DxDJysLV5r())));
            } else if (cWbN6pumKk == -1) {
                Integer valueOf2 = Integer.valueOf(cWbN6pumKk);
                Rect bounds2 = region2.getBounds();
                C8255OooO0o0.OooOO0o(bounds2, "region.bounds");
                linkedHashMap.put(valueOf2, new C1259Ooooo0o(dxDJysLV5r2, bounds2));
            }
        }
    }

    public static void OooOoO0(C6838OooO0OO oooO0OO) {
        C6838OooO0OO cWbN6pumKk = oooO0OO.cWbN6pumKk(1);
        if (cWbN6pumKk.OooO0Oo().DxDJysLV5r(64)) {
            if (!oooO0OO.OooO0Oo().DxDJysLV5r(64)) {
                C6838OooO0OO OooO0oO = cWbN6pumKk.OooO0oO(1);
                cWbN6pumKk.OooOOoo(OooO0oO);
                oooO0OO.eyd3OXAZgV(OooO0oO);
            } else {
                throw new XMPException("Redundant xml:lang for rdf:value element", 203);
            }
        }
        for (int i = 1; i <= cWbN6pumKk.OooO0oo(); i++) {
            oooO0OO.eyd3OXAZgV(cWbN6pumKk.OooO0oO(i));
        }
        for (int i2 = 2; i2 <= oooO0OO.OyIbF7L6XB(); i2++) {
            oooO0OO.eyd3OXAZgV(oooO0OO.cWbN6pumKk(i2));
        }
        oooO0OO.OooOo(false);
        oooO0OO.OooO0Oo().OooO0O0(false);
        oooO0OO.OooO0Oo().OooO00o(cWbN6pumKk.OooO0Oo());
        oooO0OO.OooOoo0(cWbN6pumKk.OooO());
        oooO0OO.OooOOo();
        Iterator OooOOO = cWbN6pumKk.OooOOO();
        while (OooOOO.hasNext()) {
            oooO0OO.Wja3o2vx62((C6838OooO0OO) OooOOO.next());
        }
    }

    public static final int OooOoOO(Bitmap bitmap) {
        int i = 1;
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (Exception unused) {
                int height = bitmap.getHeight() * bitmap.getWidth();
                Bitmap.Config config = bitmap.getConfig();
                if (config != Bitmap.Config.ALPHA_8) {
                    i = 2;
                    if (!(config == Bitmap.Config.RGB_565 || config == Bitmap.Config.ARGB_4444)) {
                        i = config == Bitmap.Config.RGBA_F16 ? 8 : 4;
                    }
                }
                return height * i;
            }
        } else {
            throw new IllegalStateException(("Cannot obtain size for recycled bitmap: " + bitmap + " [" + bitmap.getWidth() + " x " + bitmap.getHeight() + "] + " + bitmap.getConfig()).toString());
        }
    }

    public static int OooOoo(Node node) {
        String localName = node.getLocalName();
        String namespaceURI = node.getNamespaceURI();
        if (namespaceURI == null && (("about".equals(localName) || "ID".equals(localName)) && (node instanceof Attr) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(((Attr) node).getOwnerElement().getNamespaceURI()))) {
            namespaceURI = "http://www.w3.org/1999/02/22-rdf-syntax-ns#";
        }
        if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
            return 0;
        }
        if ("li".equals(localName)) {
            return 9;
        }
        if ("parseType".equals(localName)) {
            return 4;
        }
        if ("Description".equals(localName)) {
            return 8;
        }
        if ("about".equals(localName)) {
            return 3;
        }
        if ("resource".equals(localName)) {
            return 5;
        }
        if ("RDF".equals(localName)) {
            return 1;
        }
        if ("ID".equals(localName)) {
            return 2;
        }
        if ("nodeID".equals(localName)) {
            return 6;
        }
        if ("datatype".equals(localName)) {
            return 7;
        }
        if ("aboutEach".equals(localName)) {
            return 10;
        }
        if ("aboutEachPrefix".equals(localName)) {
            return 11;
        }
        return "bagID".equals(localName) ? 12 : 0;
    }

    public static String OooOoo0(int i, Context context) {
        String str;
        C8255OooO0o0.OooOOO0(context, "context");
        if (i <= 16777215) {
            return String.valueOf(i);
        }
        try {
            str = context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            str = String.valueOf(i);
        }
        C8255OooO0o0.OooOO0o(str, "try {\n                  …tring()\n                }");
        return str;
    }

    public static boolean OooOooO(Intent intent, C2785HISPj7KHQ7 hISPj7KHQ7) {
        String str;
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "ruleComponent");
        ComponentName component = intent.getComponent();
        if (OooO0oo(component != null ? new C2785HISPj7KHQ7(component) : null, hISPj7KHQ7)) {
            return true;
        }
        if (intent.getComponent() == null && (str = intent.getPackage()) != null) {
            return (str.equals(hISPj7KHQ7.Wja3o2vx62()) || OoooOOO(str, hISPj7KHQ7.Wja3o2vx62())) && C8255OooO0o0.OooO0o(hISPj7KHQ7.HISPj7KHQ7(), Marker.ANY_MARKER);
        }
        return false;
    }

    public static boolean OooOooo(byte b2) {
        return b2 > -65;
    }

    public static void Oooo(C6836OooO00o oooO00o, C6838OooO0OO oooO0OO, Node node, boolean z) {
        C6838OooO0OO OooO0o = OooO0o(oooO00o, oooO0OO, node, (String) null, z);
        int i = 0;
        for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
            Node item = node.getAttributes().item(i2);
            if (!"xmlns".equals(item.getPrefix()) && (item.getPrefix() != null || !"xmlns".equals(item.getNodeName()))) {
                String namespaceURI = item.getNamespaceURI();
                String localName = item.getLocalName();
                if ("xml:lang".equals(item.getNodeName())) {
                    OooO0oO(OooO0o, "xml:lang", item.getNodeValue());
                } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI) || (!"ID".equals(localName) && !"datatype".equals(localName))) {
                    throw new XMPException("Invalid attribute for literal property element", 202);
                }
            }
        }
        String str = "";
        while (i < node.getChildNodes().getLength()) {
            Node item2 = node.getChildNodes().item(i);
            if (item2.getNodeType() == 3) {
                StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
                OooOO0O.append(item2.getNodeValue());
                str = OooOO0O.toString();
                i++;
            } else {
                throw new XMPException("Invalid child of literal property element", 202);
            }
        }
        OooO0o.OooOoo0(str);
    }

    public static final float Oooo0(float f, float f2, float f3) {
        return (f3 * f2) + ((((float) 1) - f3) * f);
    }

    public static boolean Oooo000(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE)) {
                if (AppMonitorService.class.getName().equals(runningServiceInfo.service.getClassName())) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean Oooo00O(Node node) {
        if (node.getNodeType() != 3) {
            return false;
        }
        String nodeValue = node.getNodeValue();
        for (int i = 0; i < nodeValue.length(); i++) {
            if (!Character.isWhitespace(nodeValue.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final C8247DxDJysLV5r Oooo00o(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        return new C8247DxDJysLV5r(objArr);
    }

    public static void Oooo0O0(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = iArr2;
        int[] iArr5 = iArr3;
        oOOO0O0O.oOO0OoO0.BsUTWEAMAI.OooO0oO(iArr, iArr2, iArr3);
        long j = ((long) iArr4[6]) & 4294967295L;
        long j2 = ((long) iArr4[8]) & 4294967295L;
        long j3 = ((long) iArr4[9]) & 4294967295L;
        long j4 = ((long) iArr4[7]) & 4294967295L;
        long j5 = ((long) iArr4[10]) & 4294967295L;
        long j6 = ((long) iArr4[11]) & 4294967295L;
        long j7 = ((long) iArr[6]) & 4294967295L;
        long j8 = j7 * j;
        iArr5[12] = (int) j8;
        long j9 = (j7 * j4) + (j8 >>> 32);
        iArr5[13] = (int) j9;
        long j10 = (j7 * j2) + (j9 >>> 32);
        iArr5[14] = (int) j10;
        long j11 = (j7 * j3) + (j10 >>> 32);
        iArr5[15] = (int) j11;
        long j12 = (j7 * j5) + (j11 >>> 32);
        iArr5[16] = (int) j12;
        long j13 = (j7 * j6) + (j12 >>> 32);
        iArr5[17] = (int) j13;
        iArr5[18] = (int) (j13 >>> 32);
        int i = 12;
        int i2 = 1;
        for (int i3 = 6; i2 < i3; i3 = 6) {
            int i4 = i + 1;
            long j14 = j2;
            long j15 = ((long) iArr[i3 + i2]) & 4294967295L;
            long j16 = j3;
            long j17 = (j15 * j) + (((long) iArr5[i4]) & 4294967295L);
            iArr5[i4] = (int) j17;
            int i5 = i + 2;
            long j18 = (j15 * j4) + (((long) iArr5[i5]) & 4294967295L) + (j17 >>> 32);
            iArr5[i5] = (int) j18;
            int i6 = i + 3;
            long j19 = (j15 * j14) + (((long) iArr5[i6]) & 4294967295L) + (j18 >>> 32);
            iArr5[i6] = (int) j19;
            int i7 = i + 4;
            long j20 = (j15 * j16) + (((long) iArr5[i7]) & 4294967295L) + (j19 >>> 32);
            iArr5[i7] = (int) j20;
            int i8 = i + 5;
            long j21 = (j15 * j5) + (((long) iArr5[i8]) & 4294967295L) + (j20 >>> 32);
            iArr5[i8] = (int) j21;
            int i9 = i + 6;
            long j22 = (j15 * j6) + (((long) iArr5[i9]) & 4294967295L) + (j21 >>> 32);
            iArr5[i9] = (int) j22;
            iArr5[i + 7] = (int) (j22 >>> 32);
            i2++;
            i = i4;
            j2 = j14;
            j3 = j16;
            j = j;
        }
        int[] iArr6 = iArr;
        int DxDJysLV5r = oOOO0O0O.oOO0OoO0.BsUTWEAMAI.DxDJysLV5r(iArr5, iArr5);
        boolean z = false;
        int eyd3OXAZgV = oOOO0O0O.oOO0OoO0.BsUTWEAMAI.eyd3OXAZgV(18, 12, oOOO0O0O.oOO0OoO0.BsUTWEAMAI.eyd3OXAZgV(0, 6, 0, iArr5, iArr5) + DxDJysLV5r, iArr5, iArr5) + DxDJysLV5r;
        int[] iArr7 = new int[6];
        int[] iArr8 = new int[6];
        int[] iArr9 = iArr2;
        if (oOOO0O0O.oOO0OoO0.BsUTWEAMAI.cWbN6pumKk(iArr6, iArr6, iArr7) != oOOO0O0O.oOO0OoO0.BsUTWEAMAI.cWbN6pumKk(iArr9, iArr9, iArr8)) {
            z = true;
        }
        int[] iArr10 = new int[12];
        oOOO0O0O.oOO0OoO0.BsUTWEAMAI.OooO0oO(iArr7, iArr8, iArr10);
        oOOO0O0O.oOO0OoO0.SJowARcXwM.R7N8DF4OVS(iArr5, 24, eyd3OXAZgV + (z ? oOOO0O0O.oOO0OoO0.SJowARcXwM.DxDJysLV5r(12, 6, iArr10, iArr5) : oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOOo(12, 6, iArr10, iArr5)), 18);
    }

    public static long Oooo0OO(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) == 0 || j3 / j == j2) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    public static long Oooo0o(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                C8252OooO0OO.OooOo00(new IllegalStateException(OooOOO0.BsUTWEAMAI(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static oOOO0O0O.oO0O0O.DxDJysLV5r Oooo0o0(String str) {
        if (OooOO0.o0000Ooo(str)) {
            return oOOO0O0O.oO0O0O.DxDJysLV5r.Any;
        }
        oOOO0O0O.oO0O0O.OooO0O0 oooO0O0 = (oOOO0O0O.oO0O0O.OooO0O0) oOOO0O0O.oO0oO0.OooOO0.o000OO(Wja3o2vx62.cWbN6pumKk(str));
        String Wja3o2vx62 = oooO0O0.Wja3o2vx62();
        List HISPj7KHQ7 = oooO0O0.HISPj7KHQ7();
        int o00000OO = OooOO0.o00000OO(Wja3o2vx62, '/', 0, false, 6);
        if (o00000OO != -1) {
            String substring = Wja3o2vx62.substring(0, o00000OO);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String obj = OooOO0.o0000ooO(substring).toString();
            if (obj.length() != 0) {
                String substring2 = Wja3o2vx62.substring(o00000OO + 1);
                C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
                String obj2 = OooOO0.o0000ooO(substring2).toString();
                if (OooOO0.o0OO00O(obj, ' ') || OooOO0.o0OO00O(obj2, ' ')) {
                    throw new BadContentTypeFormatException(str);
                } else if (obj2.length() != 0 && !OooOO0.o0OO00O(obj2, '/')) {
                    return new oOOO0O0O.oO0O0O.DxDJysLV5r(obj, obj2, HISPj7KHQ7);
                } else {
                    throw new BadContentTypeFormatException(str);
                }
            } else {
                throw new BadContentTypeFormatException(str);
            }
        } else if (C8255OooO0o0.OooO0o(OooOO0.o0000ooO(Wja3o2vx62).toString(), Marker.ANY_MARKER)) {
            return oOOO0O0O.oO0O0O.DxDJysLV5r.Any;
        } else {
            throw new BadContentTypeFormatException(str);
        }
    }

    public static long Oooo0oO(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                C8252OooO0OO.OooOo00(new IllegalStateException(OooOOO0.BsUTWEAMAI(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00ee  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Oooo0oo(oOOO0O0O.o0ooo0oo.C6836OooO00o r16, oOOO0O0O.o0ooo0oo.C6838OooO0OO r17, org.w3c.dom.Node r18, boolean r19) {
        /*
            r0 = r16
            boolean r1 = r18.hasChildNodes()
            r2 = 202(0xca, float:2.83E-43)
            if (r1 != 0) goto L_0x015d
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        L_0x0010:
            org.w3c.dom.NamedNodeMap r9 = r18.getAttributes()
            int r9 = r9.getLength()
            java.lang.String r11 = "Unrecognized attribute of empty property element"
            r12 = 6
            r13 = 5
            java.lang.String r14 = "xml:lang"
            r15 = 2
            java.lang.String r1 = "xmlns"
            if (r4 >= r9) goto L_0x00b2
            org.w3c.dom.NamedNodeMap r9 = r18.getAttributes()
            org.w3c.dom.Node r9 = r9.item(r4)
            java.lang.String r10 = r9.getPrefix()
            boolean r10 = r1.equals(r10)
            if (r10 != 0) goto L_0x00ae
            java.lang.String r10 = r9.getPrefix()
            if (r10 != 0) goto L_0x0047
            java.lang.String r10 = r9.getNodeName()
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x0047
            goto L_0x00ae
        L_0x0047:
            int r1 = OooOoo(r9)
            java.lang.String r10 = "Empty property element can't have both rdf:value and rdf:resource"
            if (r1 == 0) goto L_0x007e
            if (r1 == r15) goto L_0x00ae
            java.lang.String r14 = "Empty property element can't have both rdf:resource and rdf:nodeID"
            if (r1 == r13) goto L_0x0067
            if (r1 != r12) goto L_0x0061
            if (r6 != 0) goto L_0x005b
            r8 = 1
            goto L_0x00ae
        L_0x005b:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r0.<init>(r14, r2)
            throw r0
        L_0x0061:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r0.<init>(r11, r2)
            throw r0
        L_0x0067:
            if (r8 != 0) goto L_0x0078
            if (r5 != 0) goto L_0x0070
            if (r5 != 0) goto L_0x006e
            r3 = r9
        L_0x006e:
            r6 = 1
            goto L_0x00ae
        L_0x0070:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r1 = 203(0xcb, float:2.84E-43)
            r0.<init>(r10, r1)
            throw r0
        L_0x0078:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r0.<init>(r14, r2)
            throw r0
        L_0x007e:
            java.lang.String r1 = "value"
            java.lang.String r11 = r9.getLocalName()
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00a3
            java.lang.String r1 = "http://www.w3.org/1999/02/22-rdf-syntax-ns#"
            java.lang.String r11 = r9.getNamespaceURI()
            boolean r1 = r1.equals(r11)
            if (r1 == 0) goto L_0x00a3
            if (r6 != 0) goto L_0x009b
            r3 = r9
            r5 = 1
            goto L_0x00ae
        L_0x009b:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r1 = 203(0xcb, float:2.84E-43)
            r0.<init>(r10, r1)
            throw r0
        L_0x00a3:
            java.lang.String r1 = r9.getNodeName()
            boolean r1 = r14.equals(r1)
            if (r1 != 0) goto L_0x00ae
            r7 = 1
        L_0x00ae:
            int r4 = r4 + 1
            goto L_0x0010
        L_0x00b2:
            java.lang.String r4 = ""
            r8 = r17
            r9 = r18
            r10 = r19
            oOOO0O0O.o0ooo0oo.OooO0OO r8 = OooO0o(r0, r8, r9, r4, r10)
            if (r5 != 0) goto L_0x00cf
            if (r6 == 0) goto L_0x00c3
            goto L_0x00cf
        L_0x00c3:
            if (r7 == 0) goto L_0x00e2
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r8.OooO0Oo()
            r5 = 1
            r4.OooO0O0(r5)
            r10 = 1
            goto L_0x00e3
        L_0x00cf:
            if (r3 == 0) goto L_0x00d5
            java.lang.String r4 = r3.getNodeValue()
        L_0x00d5:
            r8.OooOoo0(r4)
            if (r5 != 0) goto L_0x00e2
            oOOO0O0O.o0oooO0.eyd3OXAZgV r4 = r8.OooO0Oo()
            r5 = 1
            r4.cWbN6pumKk(r15, r5)
        L_0x00e2:
            r10 = 0
        L_0x00e3:
            r4 = 0
        L_0x00e4:
            org.w3c.dom.NamedNodeMap r5 = r18.getAttributes()
            int r5 = r5.getLength()
            if (r4 >= r5) goto L_0x015c
            org.w3c.dom.NamedNodeMap r5 = r18.getAttributes()
            org.w3c.dom.Node r5 = r5.item(r4)
            if (r5 == r3) goto L_0x0112
            java.lang.String r6 = r5.getPrefix()
            boolean r6 = r1.equals(r6)
            if (r6 != 0) goto L_0x0112
            java.lang.String r6 = r5.getPrefix()
            if (r6 != 0) goto L_0x0114
            java.lang.String r6 = r5.getNodeName()
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0114
        L_0x0112:
            r7 = 0
            goto L_0x0159
        L_0x0114:
            int r6 = OooOoo(r5)
            if (r6 == 0) goto L_0x0131
            if (r6 == r15) goto L_0x0112
            if (r6 == r13) goto L_0x0127
            if (r6 != r12) goto L_0x0121
            goto L_0x0112
        L_0x0121:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            r0.<init>(r11, r2)
            throw r0
        L_0x0127:
            java.lang.String r6 = "rdf:resource"
            java.lang.String r5 = r5.getNodeValue()
            OooO0oO(r8, r6, r5)
            goto L_0x0112
        L_0x0131:
            if (r10 != 0) goto L_0x013f
            java.lang.String r6 = r5.getNodeName()
            java.lang.String r5 = r5.getNodeValue()
            OooO0oO(r8, r6, r5)
            goto L_0x0112
        L_0x013f:
            java.lang.String r6 = r5.getNodeName()
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto L_0x0151
            java.lang.String r5 = r5.getNodeValue()
            OooO0oO(r8, r14, r5)
            goto L_0x0112
        L_0x0151:
            java.lang.String r6 = r5.getNodeValue()
            r7 = 0
            OooO0o(r0, r8, r5, r6, r7)
        L_0x0159:
            int r4 = r4 + 1
            goto L_0x00e4
        L_0x015c:
            return
        L_0x015d:
            com.itextpdf.xmp.XMPException r0 = new com.itextpdf.xmp.XMPException
            java.lang.String r1 = "Nested content not allowed with rdf:resource or property attributes"
            r0.<init>(r1, r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0oo(oOOO0O0O.o0ooo0oo.OooO00o, oOOO0O0O.o0ooo0oo.OooO0OO, org.w3c.dom.Node, boolean):void");
    }

    public static void OoooO(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            if (!Oooo000(context)) {
                oOOO0O0O.o000OOo0.Wja3o2vx62.startForegroundService(context, new Intent(context, AppMonitorService.class));
            }
        } catch (Exception unused) {
        }
    }

    public static void OoooO0(C6836OooO00o oooO00o, C6838OooO0OO oooO0OO, Node node, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        C6836OooO00o oooO00o2 = oooO00o;
        C6838OooO0OO oooO0OO2 = oooO0OO;
        boolean z5 = z;
        for (int i = 0; i < node.getChildNodes().getLength(); i++) {
            Node item = node.getChildNodes().item(i);
            if (!Oooo00O(item)) {
                if (item.getNodeType() == 1) {
                    int OooOoo = OooOoo(item);
                    if (OooOoo == 8 || (10 <= OooOoo && OooOoo <= 12)) {
                        z2 = false;
                    } else {
                        z2 = !(1 <= OooOoo && OooOoo <= 7);
                    }
                    if (z2) {
                        NamedNodeMap attributes = item.getAttributes();
                        ArrayList<String> arrayList = null;
                        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
                            Node item2 = attributes.item(i2);
                            if ("xmlns".equals(item2.getPrefix()) || (item2.getPrefix() == null && "xmlns".equals(item2.getNodeName()))) {
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                }
                                arrayList.add(item2.getNodeName());
                            }
                        }
                        if (arrayList != null) {
                            for (String removeNamedItem : arrayList) {
                                attributes.removeNamedItem(removeNamedItem);
                            }
                        }
                        if (attributes.getLength() > 3) {
                            Oooo0oo(oooO00o2, oooO0OO2, item, z5);
                        } else {
                            int i3 = 0;
                            while (i3 < attributes.getLength()) {
                                Node item3 = attributes.item(i3);
                                String localName = item3.getLocalName();
                                String namespaceURI = item3.getNamespaceURI();
                                String nodeValue = item3.getNodeValue();
                                if ("xml:lang".equals(item3.getNodeName()) && (!"ID".equals(localName) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI))) {
                                    i3++;
                                } else if ("datatype".equals(localName) && "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                    Oooo(oooO00o2, oooO0OO2, item, z5);
                                } else if (!"parseType".equals(localName) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI)) {
                                    Oooo0oo(oooO00o2, oooO0OO2, item, z5);
                                } else if ("Literal".equals(nodeValue)) {
                                    throw new XMPException("ParseTypeLiteral property element not allowed", 203);
                                } else if ("Resource".equals(nodeValue)) {
                                    C6838OooO0OO OooO0o = OooO0o(oooO00o2, oooO0OO2, item, "", z5);
                                    OooO0o.OooO0Oo().OooO0O0(true);
                                    for (int i4 = 0; i4 < item.getAttributes().getLength(); i4++) {
                                        Node item4 = item.getAttributes().item(i4);
                                        if (!"xmlns".equals(item4.getPrefix()) && (item4.getPrefix() != null || !"xmlns".equals(item4.getNodeName()))) {
                                            String localName2 = item4.getLocalName();
                                            String namespaceURI2 = item4.getNamespaceURI();
                                            if ("xml:lang".equals(item4.getNodeName())) {
                                                OooO0oO(OooO0o, "xml:lang", item4.getNodeValue());
                                            } else if (!"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI2) || (!"ID".equals(localName2) && !"parseType".equals(localName2))) {
                                                throw new XMPException("Invalid attribute for ParseTypeResource property element", 202);
                                            }
                                        }
                                    }
                                    OoooO0(oooO00o2, OooO0o, item, false);
                                    if (OooO0o.OooO0O0()) {
                                        OooOoO0(OooO0o);
                                    }
                                } else if ("Collection".equals(nodeValue)) {
                                    throw new XMPException("ParseTypeCollection property element not allowed", 203);
                                } else {
                                    throw new XMPException("ParseTypeOther property element not allowed", 203);
                                }
                            }
                            if (item.hasChildNodes()) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= item.getChildNodes().getLength()) {
                                        Oooo(oooO00o2, oooO0OO2, item, z5);
                                        break;
                                    } else if (item.getChildNodes().item(i5).getNodeType() != 3) {
                                        if (!z5 || !"iX:changes".equals(item.getNodeName())) {
                                            C6838OooO0OO OooO0o2 = OooO0o(oooO00o2, oooO0OO2, item, "", z5);
                                            for (int i6 = 0; i6 < item.getAttributes().getLength(); i6++) {
                                                Node item5 = item.getAttributes().item(i6);
                                                if (!"xmlns".equals(item5.getPrefix()) && (item5.getPrefix() != null || !"xmlns".equals(item5.getNodeName()))) {
                                                    String localName3 = item5.getLocalName();
                                                    String namespaceURI3 = item5.getNamespaceURI();
                                                    if ("xml:lang".equals(item5.getNodeName())) {
                                                        OooO0oO(OooO0o2, "xml:lang", item5.getNodeValue());
                                                    } else if (!"ID".equals(localName3) || !"http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(namespaceURI3)) {
                                                        throw new XMPException("Invalid attribute for resource property element", 202);
                                                    }
                                                }
                                            }
                                            boolean z6 = false;
                                            for (int i7 = 0; i7 < item.getChildNodes().getLength(); i7++) {
                                                Node item6 = item.getChildNodes().item(i7);
                                                if (!Oooo00O(item6)) {
                                                    if (item6.getNodeType() == 1 && !z6) {
                                                        boolean equals = "http://www.w3.org/1999/02/22-rdf-syntax-ns#".equals(item6.getNamespaceURI());
                                                        String localName4 = item6.getLocalName();
                                                        if (equals && "Bag".equals(localName4)) {
                                                            OooO0o2.OooO0Oo().cWbN6pumKk(512, true);
                                                        } else if (equals && "Seq".equals(localName4)) {
                                                            C6852eyd3OXAZgV OooO0Oo = OooO0o2.OooO0Oo();
                                                            OooO0Oo.cWbN6pumKk(512, true);
                                                            OooO0Oo.cWbN6pumKk(1024, true);
                                                        } else if (!equals || !"Alt".equals(localName4)) {
                                                            OooO0o2.OooO0Oo().OooO0O0(true);
                                                            if (!equals && !"Description".equals(localName4)) {
                                                                String namespaceURI4 = item6.getNamespaceURI();
                                                                if (namespaceURI4 != null) {
                                                                    OooO0oO(OooO0o2, "rdf:type", namespaceURI4 + ':' + localName4);
                                                                } else {
                                                                    throw new XMPException("All XML elements must be in a namespace", 203);
                                                                }
                                                            }
                                                        } else {
                                                            C6852eyd3OXAZgV OooO0Oo2 = OooO0o2.OooO0Oo();
                                                            OooO0Oo2.cWbN6pumKk(512, true);
                                                            OooO0Oo2.cWbN6pumKk(1024, true);
                                                            OooO0Oo2.cWbN6pumKk(2048, true);
                                                        }
                                                        OoooO00(oooO00o2, OooO0o2, item6, false);
                                                        if (OooO0o2.OooO0O0()) {
                                                            OooOoO0(OooO0o2);
                                                        } else if (OooO0o2.OooO0Oo().DxDJysLV5r(2048) && OooO0o2.OooO0Oo().DxDJysLV5r(2048) && OooO0o2.OooOO0()) {
                                                            Iterator OooOOO = OooO0o2.OooOOO();
                                                            while (true) {
                                                                if (OooOOO.hasNext()) {
                                                                    if (((C6838OooO0OO) OooOOO.next()).OooO0Oo().DxDJysLV5r(64)) {
                                                                        z4 = true;
                                                                        OooO0o2.OooO0Oo().cWbN6pumKk(4096, true);
                                                                        C4651Wja3o2vx62.Oooo0oo(OooO0o2);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                        z4 = true;
                                                        z6 = z4;
                                                    } else if (z6) {
                                                        throw new XMPException("Invalid child of resource property element", 202);
                                                    } else {
                                                        throw new XMPException("Children of resource property element must be XML elements", 202);
                                                    }
                                                }
                                            }
                                            z3 = false;
                                            if (!z6) {
                                                throw new XMPException("Missing child of resource property element", 202);
                                            }
                                        } else {
                                            z3 = false;
                                        }
                                        boolean z7 = z3;
                                    } else {
                                        i5++;
                                    }
                                }
                            } else {
                                Oooo0oo(oooO00o2, oooO0OO2, item, z5);
                            }
                        }
                    } else {
                        throw new XMPException("Invalid property element name", 202);
                    }
                } else {
                    throw new XMPException("Expected property element node not found", 202);
                }
            }
        }
    }

    public static void OoooO00(C6836OooO00o oooO00o, C6838OooO0OO oooO0OO, Node node, boolean z) {
        int OooOoo = OooOoo(node);
        if (OooOoo != 8 && OooOoo != 0) {
            throw new XMPException("Node element must be rdf:Description or typed node", 202);
        } else if (!z || OooOoo != 0) {
            int i = 0;
            for (int i2 = 0; i2 < node.getAttributes().getLength(); i2++) {
                Node item = node.getAttributes().item(i2);
                if (!"xmlns".equals(item.getPrefix()) && (item.getPrefix() != null || !"xmlns".equals(item.getNodeName()))) {
                    int OooOoo2 = OooOoo(item);
                    if (OooOoo2 == 0) {
                        OooO0o(oooO00o, oooO0OO, item, item.getNodeValue(), z);
                    } else if (OooOoo2 != 6 && OooOoo2 != 2 && OooOoo2 != 3) {
                        throw new XMPException("Invalid nodeElement attribute", 202);
                    } else if (i <= 0) {
                        i++;
                        if (z && OooOoo2 == 3) {
                            if (oooO0OO.OooO0OO() == null || oooO0OO.OooO0OO().length() <= 0) {
                                oooO0OO.OooOoO(item.getNodeValue());
                            } else if (!oooO0OO.OooO0OO().equals(item.getNodeValue())) {
                                throw new XMPException("Mismatched top level rdf:about values", 203);
                            }
                        }
                    } else {
                        throw new XMPException("Mutally exclusive about, ID, nodeID attributes", 202);
                    }
                }
            }
            OoooO0(oooO00o, oooO0OO, node, z);
        } else {
            throw new XMPException("Top level typed node not allowed", 203);
        }
    }

    public static void OoooO0O(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        oOOO0O0O.oOO0OoO0.BsUTWEAMAI.OooO(iArr, iArr2);
        long j = 4294967295L;
        long j2 = ((long) iArr3[6]) & 4294967295L;
        int i = 5;
        int i2 = 12;
        int i3 = 0;
        while (true) {
            int i4 = i - 1;
            long j3 = ((long) iArr3[i + 6]) & j;
            long j4 = j3 * j3;
            iArr4[i2 + 11] = ((int) (j4 >>> 33)) | (i3 << 31);
            int i5 = i2 - 2;
            iArr4[i2 + 10] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i4 <= 0) {
                long j5 = j2 * j2;
                iArr4[12] = (int) j5;
                long j6 = ((long) iArr3[7]) & 4294967295L;
                long j7 = (j6 * j2) + ((((long) (i3 << 31)) & 4294967295L) | (j5 >>> 33));
                int i6 = (int) j7;
                iArr4[13] = (((int) (j5 >>> 32)) & 1) | (i6 << 1);
                long j8 = (((long) iArr4[14]) & 4294967295L) + (j7 >>> 32);
                long j9 = ((long) iArr3[8]) & 4294967295L;
                long j10 = (j9 * j2) + j8;
                int i7 = (int) j10;
                iArr4[14] = (i6 >>> 31) | (i7 << 1);
                long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j9, j6, j10 >>> 32, ((long) iArr4[15]) & 4294967295L);
                long j11 = (((long) iArr4[16]) & 4294967295L) + (eyd3OXAZgV >>> 32);
                long j12 = ((long) iArr3[9]) & 4294967295L;
                long j13 = j9;
                long j14 = (((long) iArr4[17]) & 4294967295L) + (j11 >>> 32);
                long j15 = j11 & 4294967295L;
                long j16 = j6;
                long j17 = (((long) iArr4[18]) & 4294967295L) + (j14 >>> 32);
                long j18 = (j12 * j2) + (eyd3OXAZgV & 4294967295L);
                int i8 = (int) j18;
                iArr4[15] = (i8 << 1) | (i7 >>> 31);
                long j19 = j12;
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j19, j16, j18 >>> 32, j15);
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j19, j13, eyd3OXAZgV2 >>> 32, j14 & 4294967295L);
                long j20 = j17 + (eyd3OXAZgV3 >>> 32);
                long j21 = eyd3OXAZgV3 & 4294967295L;
                long j22 = ((long) iArr3[10]) & 4294967295L;
                long j23 = j12;
                long j24 = (((long) iArr4[19]) & 4294967295L) + (j20 >>> 32);
                long j25 = j20 & 4294967295L;
                long j26 = (((long) iArr4[20]) & 4294967295L) + (j24 >>> 32);
                long j27 = j24 & 4294967295L;
                long j28 = (j22 * j2) + (eyd3OXAZgV2 & 4294967295L);
                int i9 = (int) j28;
                iArr4[16] = (i8 >>> 31) | (i9 << 1);
                int i10 = i9 >>> 31;
                long j29 = j22;
                long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j29, j16, j28 >>> 32, j21);
                long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j29, j13, eyd3OXAZgV4 >>> 32, j25);
                long j30 = j23;
                long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j22, j30, eyd3OXAZgV5 >>> 32, j27);
                long j31 = eyd3OXAZgV5 & 4294967295L;
                long j32 = j26 + (eyd3OXAZgV6 >>> 32);
                long j33 = ((long) iArr3[11]) & 4294967295L;
                long j34 = j22;
                long j35 = (((long) iArr4[21]) & 4294967295L) + (j32 >>> 32);
                long j36 = j32 & 4294967295L;
                long j37 = (((long) iArr4[22]) & 4294967295L) + (j35 >>> 32);
                long j38 = (j2 * j33) + (eyd3OXAZgV4 & 4294967295L);
                int i11 = (int) j38;
                iArr4[17] = i10 | (i11 << 1);
                int i12 = i11 >>> 31;
                long j39 = j33;
                long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j39, j16, j38 >>> 32, j31);
                long eyd3OXAZgV8 = C3038OoooO.eyd3OXAZgV(j39, j13, eyd3OXAZgV7 >>> 32, eyd3OXAZgV6 & 4294967295L);
                long eyd3OXAZgV9 = C3038OoooO.eyd3OXAZgV(j33, j30, eyd3OXAZgV8 >>> 32, j36);
                long eyd3OXAZgV10 = C3038OoooO.eyd3OXAZgV(j33, j34, eyd3OXAZgV9 >>> 32, j35 & 4294967295L);
                long j40 = j37 + (eyd3OXAZgV10 >>> 32);
                int i13 = (int) eyd3OXAZgV7;
                iArr4[18] = i12 | (i13 << 1);
                int i14 = (int) eyd3OXAZgV8;
                iArr4[19] = (i13 >>> 31) | (i14 << 1);
                int i15 = (int) eyd3OXAZgV9;
                iArr4[20] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) eyd3OXAZgV10;
                iArr4[21] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) j40;
                iArr4[22] = i18 | (i19 << 1);
                iArr4[23] = (i19 >>> 31) | ((iArr4[23] + ((int) (j40 >>> 32))) << 1);
                int DxDJysLV5r = oOOO0O0O.oOO0OoO0.BsUTWEAMAI.DxDJysLV5r(iArr4, iArr4);
                int eyd3OXAZgV11 = DxDJysLV5r + oOOO0O0O.oOO0OoO0.BsUTWEAMAI.eyd3OXAZgV(18, 12, oOOO0O0O.oOO0OoO0.BsUTWEAMAI.eyd3OXAZgV(0, 6, 0, iArr4, iArr4) + DxDJysLV5r, iArr4, iArr4);
                int[] iArr5 = new int[6];
                int[] iArr6 = iArr;
                oOOO0O0O.oOO0OoO0.BsUTWEAMAI.cWbN6pumKk(iArr6, iArr6, iArr5);
                int[] iArr7 = new int[12];
                oOOO0O0O.oOO0OoO0.BsUTWEAMAI.OooO(iArr5, iArr7);
                oOOO0O0O.oOO0OoO0.SJowARcXwM.R7N8DF4OVS(iArr4, 24, oOOO0O0O.oOO0OoO0.SJowARcXwM.OooOOo(12, 6, iArr7, iArr4) + eyd3OXAZgV11, 18);
                return;
            }
            i2 = i5;
            i = i4;
            j = 4294967295L;
        }
    }

    public static void OoooOO0(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            if (Oooo000(context)) {
                context.stopService(new Intent(context, AppMonitorService.class));
            }
        } catch (Exception unused) {
        }
    }

    public static boolean OoooOOO(String str, String str2) {
        if (!OooOO0.o0Oo0oo(str2, Marker.ANY_MARKER, false)) {
            return false;
        }
        if (str2.equals(Marker.ANY_MARKER)) {
            return true;
        }
        if (OooOO0.o00000Oo(str2, Marker.ANY_MARKER, 0, false, 6) != OooOO0.o0000(str2, Marker.ANY_MARKER, 6) || !C8337OooOOo0.o00O0O(str2, Marker.ANY_MARKER, false)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
        }
        String substring = str2.substring(0, str2.length() - 1);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return C8337OooOOo0.o0ooOOo(str, substring, false);
    }

    public static void OyIbF7L6XB(byte b2, byte b3, byte b4, char[] cArr, int i) {
        if (OooOooo(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || OooOooo(b4)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
    }

    public static void R7N8DF4OVS(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) {
        if (!OooOooo(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !OooOooo(b4) && !OooOooo(b5)) {
                byte b6 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((b6 >>> 10) + 55232);
                cArr[i + 1] = (char) ((b6 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + PublisherCallbacks.NORMAL_FLOW);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static void SJowARcXwM(byte b2, byte b3, char[] cArr, int i) {
        if (b2 < -62 || OooOooo(b3)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    public static BitmapDrawable Wja3o2vx62(String str, Resources resources, C4017HISPj7KHQ7 hISPj7KHQ7) {
        if (str == null) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            if (decodeByteArray == null) {
                String OooO00o = OooOOO0.OooO00o("WatermarkDrawableBuilder.build BitmapFactory.decodeByteArray failed, input: [", str, d9.i.e);
                Iterator it2 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
                while (it2.hasNext()) {
                    oOOO0O0O.o0OO0o00.HISPj7KHQ7 hISPj7KHQ72 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) it2.next();
                    C3968OooO0oO.Wja3o2vx62(4, hISPj7KHQ72.Wja3o2vx62, OooO00o, hISPj7KHQ72.HISPj7KHQ7);
                }
                return null;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, decodeByteArray);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            bitmapDrawable.setTargetDensity(resources.getDisplayMetrics());
            return bitmapDrawable;
        } catch (Exception e) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("WatermarkDrawableBuilder.build Base64.decode failed, input: [", str, "], exception: ");
            OooOOO0.append(Log.getStackTraceString(e));
            String sb = OooOOO0.toString();
            Iterator it3 = hISPj7KHQ7.OooO0O0.OooOOOo().iterator();
            while (it3.hasNext()) {
                oOOO0O0O.o0OO0o00.HISPj7KHQ7 hISPj7KHQ73 = (oOOO0O0O.o0OO0o00.HISPj7KHQ7) it3.next();
                C3968OooO0oO.Wja3o2vx62(4, hISPj7KHQ73.Wja3o2vx62, sb, hISPj7KHQ73.HISPj7KHQ7);
            }
            return null;
        }
    }

    public static boolean cWbN6pumKk(byte b2) {
        return b2 >= 0;
    }

    public static final androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV(oOOO0O0O.o000000o.DxDJysLV5r dxDJysLV5r, C0973OooOoOO oooOoOO, long j, long j2, long j3, C6933OooO0Oo oooO0Oo, com.moloco.sdk.internal.ortb.model.OooO0o oooO0o, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0973OooOoOO oooOoOO2;
        int i2 = i;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-449222014);
        oOOO0O0O.o000000o.DxDJysLV5r OooO0o0 = (i2 & 1) != 0 ? C1079HISPj7KHQ7.OooO0o0() : dxDJysLV5r;
        if ((i2 & 2) != 0) {
            float f = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.HISPj7KHQ7;
            oooOoOO2 = new C0973OooOoOO(f, f, f, f);
        } else {
            oooOoOO2 = oooOoOO;
        }
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = oOOO0O0O.o00oo000.OooO0O0.eyd3OXAZgV(OooO0o0, oooOoOO2, (i2 & 4) != 0 ? ((C2552OooOO0O) dxDJysLV5r2.OooOOOO(OooO0OO.eyd3OXAZgV())).SJowARcXwM() : j, (i2 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.eyd3OXAZgV : j2, (i2 & 16) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.Wja3o2vx62 : j3, (i2 & 32) != 0 ? BsUTWEAMAI((HISPj7KHQ7) null, 0, 0, dxDJysLV5r2, 15) : oooO0Oo, a$a$c$a.CLOSE, (Function0) null, (i2 & 128) != 0 ? null : oooO0o, dxDJysLV5r2, 1572864);
        dxDJysLV5r2.OooOo(false);
        return eyd3OXAZgV;
    }

    public static C5376OooOOO0 o000oOoO(Object obj) {
        return new C5376OooOOO0(obj.getClass().getSimpleName());
    }
}
