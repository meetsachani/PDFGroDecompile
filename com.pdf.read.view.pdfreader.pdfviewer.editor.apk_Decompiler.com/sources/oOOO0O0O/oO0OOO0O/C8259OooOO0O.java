package oOOO0O0O.oO0oOO0O;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom4j6BHR0$$inlined$debugInspectorInfo$1;
import androidx.compose.material.OooO0OO;
import androidx.compose.ui.focus.DxDJysLV5r;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.graphics.colorspace.HISPj7KHQ7;
import androidx.compose.ui.graphics.colorspace.Wja3o2vx62;
import androidx.compose.ui.node.R7N8DF4OVS;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.xml.xmp.PdfSchema;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.moloco.sdk.internal.utils.a$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOOOO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6961OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6962OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringWriter;
import java.net.URL;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import kotlin.text.Regex;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.OooOooO.C0499Wja3o2vx62;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o00000o0.C1127OooO0Oo;
import oOOO0O0O.o00000o0.C1130R7N8DF4OVS;
import oOOO0O0O.o00000o0.C1132Wja3o2vx62;
import oOOO0O0O.o00000o0.C1133cWbN6pumKk;
import oOOO0O0O.o00000o0.C1134eyd3OXAZgV;
import oOOO0O0O.o00000o0.OooO0O0;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.C2061OooO0Oo;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00o0oO.C2903OooOO0O;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3602OyIbF7L6XB;
import oOOO0O0O.o0O000oo.C3604SJowARcXwM;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0O00O0o.SJowARcXwM;
import oOOO0O0O.o0O00Ooo.C3658OooO;
import oOOO0O0O.o0O00Ooo.C3664OooO0o0;
import oOOO0O0O.o0O00Ooo.C3665OooO0oO;
import oOOO0O0O.o0O00Ooo.C3666OooO0oo;
import oOOO0O0O.o0O00Ooo.C3670OooOOo;
import oOOO0O0O.o0O00Ooo.C3675OooOo0o;
import oOOO0O0O.o0O00Ooo.C3683Oooo;
import oOOO0O0O.o0O00Ooo.C3691Oooo0oo;
import oOOO0O0O.o0O00Ooo.C3692OoooO;
import oOOO0O0O.o0O00Ooo.C3694OoooO00;
import oOOO0O0O.o0O00Ooo.C3695OoooO0O;
import oOOO0O0O.o0O00Ooo.C3698OoooOOo;
import oOOO0O0O.o0O00Ooo.C3701OoooOoo;
import oOOO0O0O.o0O00Ooo.C3702Ooooo00;
import oOOO0O0O.o0O00Ooo.C3704OooooO0;
import oOOO0O0O.o0O00Ooo.C3710Wja3o2vx62;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O00Ooo.C3712eyd3OXAZgV;
import oOOO0O0O.o0O00Ooo.o000oOoO;
import oOOO0O0O.o0O00o00.BsUTWEAMAI;
import oOOO0O0O.o0O00o0o.C3720HISPj7KHQ7;
import oOOO0O0O.o0O00o0o.C3735OooOo0;
import oOOO0O0O.o0O00o0o.C3737OooOo0o;
import oOOO0O0O.o0O00o0o.C3738OooOoO;
import oOOO0O0O.o0O00o0o.C3743OooOooO;
import oOOO0O0O.o0O00o0o.C3749SJowARcXwM;
import oOOO0O0O.o0O00o0o.C3750Wja3o2vx62;
import oOOO0O0O.o0O00o0o.C3751cWbN6pumKk;
import oOOO0O0O.o0O00o0o.C3752eyd3OXAZgV;
import oOOO0O0O.o0O00o0o.OooOO0;
import oOOO0O0O.o0O00o0o.OooOo;
import oOOO0O0O.o0O00oO0.eyd3OXAZgV;
import oOOO0O0O.o0O0oo0o.C3948HISPj7KHQ7;
import oOOO0O0O.o0O0oo0o.C3950Wja3o2vx62;
import oOOO0O0O.o0O0oo0o.C3952eyd3OXAZgV;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoOooO.C5143DxDJysLV5r;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.o0oO0O0o.C4806OooO0Oo;
import oOOO0O0O.o0oO0O0o.C4809R7N8DF4OVS;
import oOOO0O0O.o0oO0O0o.C4813eyd3OXAZgV;
import oOOO0O0O.o0oO0O0o.OooO0o;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO000oOo.C7242DxDJysLV5r;
import oOOO0O0O.oO0O0O.C7705OooOOo;
import oOOO0O0O.oO0O0O.OooOo00;
import oOOO0O0O.oO0O0o0O.C7722OooO0Oo;
import oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk;
import oOOO0O0O.oO0O0ooo.C7747DxDJysLV5r;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO00o.C8217R7N8DF4OVS;
import oOOO0O0O.oO0oOO0o.C8269BsUTWEAMAI;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOO0o.C8273Wja3o2vx62;
import oOOO0O0O.oO0oOO0o.C8274eyd3OXAZgV;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.cWbN6pumKk;
import oOOO0O0O.oO0ooO00.Oooo0;
import oOOO0O0O.oO0ooO00.o00O0O;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.C9067HISPj7KHQ7;
import oOOO0O0O.oOO0o0Oo.C9068OooO0Oo;
import oOOO0O0O.oOO0o0Oo.C9071Wja3o2vx62;
import oOOO0O0O.oOO0o0Oo.C9072eyd3OXAZgV;
import oOOO0O0O.oOO0o0Oo.OooO00o;
import oOOO0O0O.oOO0o0o.C9076eyd3OXAZgV;
import oOOO0O0O.oOO0o0oO.C9081eyd3OXAZgV;
import oOOO0O0O.oOO0o0oo.C9085eyd3OXAZgV;
import oOOO0O0O.oOO0oO.C9089eyd3OXAZgV;
import oOOO0O0O.oOO0oO00.C9096R7N8DF4OVS;
import oOOO0O0O.oOO0oO0O.C9101HISPj7KHQ7;
import oOOO0O0O.oOO0oO0O.C9105eyd3OXAZgV;
import oOOO0O0O.oOO0oO0o.C9106HISPj7KHQ7;
import oOOO0O0O.oOO0oOO.C9110Wja3o2vx62;
import oOOO0O0O.oOO0oOO.C9111eyd3OXAZgV;
import oOOO0O0O.oOO0oOO0.C9118cWbN6pumKk;
import oOOO0O0O.oOO0oOO0.C9119eyd3OXAZgV;
import oOOO0O0O.oOO0oOOO.C9120BsUTWEAMAI;
import oOOO0O0O.oOO0oOOo.C9130OooO00o;
import oOOO0O0O.oOO0oOo.C9139Wja3o2vx62;
import oOOO0O0O.oOO0oOoO.C9143HISPj7KHQ7;
import oOOO0O0O.oOO0oOoO.C9146SJowARcXwM;
import oOOO0O0O.oOO0oOoO.C9148cWbN6pumKk;
import oOOO0O0O.oOO0oOoo.C9152eyd3OXAZgV;
import oOOO0O0O.oOO0oo00.C9168OooOO0o;
import oOOO0O0O.oOO0oo00.C9173OooOOo;
import oOOO0O0O.oOOO00oO.C9190BsUTWEAMAI;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;
import oOOO0O0O.oOOOoO.C9551HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoOo.C9959OooO00o;
import oOOO0O0O.ooOOOoOo.C9963R7N8DF4OVS;
import oOOO0O0O.ooOOOoOo.C9967eyd3OXAZgV;
import oOOO0O0O.ooooOOo0.C10032HISPj7KHQ7;
import oOOO0O0O.ooooOOo0.C10033OooO;
import oOOO0O0O.ooooOOo0.C10043OooOO0O;
import oOOO0O0O.ooooOOo0.C10055OooOoO;
import org.bouncycastle.pqc.crypto.xmss.BDS;
import org.bouncycastle.pqc.crypto.xmss.BDSStateMap;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.oO0oOO0O.OooOO0O  reason: case insensitive filesystem */
public abstract class C8259OooOO0O {
    public static final void BsUTWEAMAI(long j, byte[] bArr, int i, int i2) {
        int i3 = (i2 * 2) + i;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = cWbN6pumKk.HISPj7KHQ7()[(int) (255 & j)];
            bArr[i3 - 1] = (byte) i5;
            i3 -= 2;
            bArr[i3] = (byte) (i5 >> 8);
            j >>= 8;
        }
    }

    public static C3979cWbN6pumKk DxDJysLV5r(JSONObject jSONObject) {
        return new C3979cWbN6pumKk(jSONObject.getString("u"), jSONObject.has("i") ? jSONObject.getString("i") : null, jSONObject.has("rw") ? jSONObject.getInt("rw") : 0, jSONObject.has("rh") ? jSONObject.getInt("rh") : 0, jSONObject.has("rr") ? jSONObject.getBoolean("rr") : false);
    }

    public static final Oooo0 HISPj7KHQ7(KSerializer kSerializer) {
        return new Oooo0(o00O0O.HISPj7KHQ7, kSerializer);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean OooO(androidx.compose.ui.focus.DxDJysLV5r r3, boolean r4) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            androidx.compose.ui.focus.FocusStateImpl r0 = r3.OooO()
            int[] r1 = oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 1
            switch(r0) {
                case 1: goto L_0x003f;
                case 2: goto L_0x0037;
                case 3: goto L_0x0027;
                case 4: goto L_0x002b;
                case 5: goto L_0x001c;
                case 6: goto L_0x0027;
                default: goto L_0x0016;
            }
        L_0x0016:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L_0x001c:
            boolean r4 = OooO0oo(r3)
            if (r4 == 0) goto L_0x0029
            androidx.compose.ui.focus.FocusStateImpl r4 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.OooOo00(r4)
        L_0x0027:
            r4 = r2
            goto L_0x0045
        L_0x0029:
            r4 = r1
            goto L_0x0045
        L_0x002b:
            boolean r4 = OooO0oo(r3)
            if (r4 == 0) goto L_0x0029
            androidx.compose.ui.focus.FocusStateImpl r4 = androidx.compose.ui.focus.FocusStateImpl.Deactivated
            r3.OooOo00(r4)
            goto L_0x0027
        L_0x0037:
            if (r4 == 0) goto L_0x0045
            androidx.compose.ui.focus.FocusStateImpl r0 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.OooOo00(r0)
            goto L_0x0045
        L_0x003f:
            androidx.compose.ui.focus.FocusStateImpl r4 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            r3.OooOo00(r4)
            goto L_0x0027
        L_0x0045:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO(androidx.compose.ui.focus.DxDJysLV5r, boolean):boolean");
    }

    public static List OooO00o(Object obj) {
        if (!(obj instanceof C8271HISPj7KHQ7) || (obj instanceof C8274eyd3OXAZgV)) {
            try {
                return (List) obj;
            } catch (ClassCastException e) {
                C8255OooO0o0.o000oOoO(e, C8259OooOO0O.class.getName());
                throw e;
            }
        } else {
            o00oO0O(obj, "kotlin.collections.MutableList");
            throw null;
        }
    }

    public static Map OooO0O0(Object obj) {
        if (!(obj instanceof C8271HISPj7KHQ7) || (obj instanceof C8269BsUTWEAMAI)) {
            try {
                return (Map) obj;
            } catch (ClassCastException e) {
                C8255OooO0o0.o000oOoO(e, C8259OooOO0O.class.getName());
                throw e;
            }
        } else {
            o00oO0O(obj, "kotlin.collections.MutableMap");
            throw null;
        }
    }

    public static void OooO0OO(int i, Object obj) {
        if (obj != null && !OoooO00(i, obj)) {
            o00oO0O(obj, "kotlin.jvm.functions.Function" + i);
            throw null;
        }
    }

    public static int OooO0Oo(int i) {
        if (i < 8191) {
            return 13;
        }
        if (i < 32767) {
            return 15;
        }
        if (i < 65535) {
            return 16;
        }
        if (i < 262143) {
            return 18;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Can't represent a size of ", i, " in Constraints"));
    }

    public static void OooO0o(boolean z, String str, Object... objArr) {
        int indexOf;
        if (!z) {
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
            throw new IllegalArgumentException(sb.toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0058, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0059, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005c, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.LinkedHashSet OooO0o0(byte[] r9) {
        /*
            java.lang.String r0 = "bytes"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r9.length
            if (r1 != 0) goto L_0x000e
            return r0
        L_0x000e:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r9)
            r9 = 0
            java.io.ObjectInputStream r2 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0046 }
            r2.<init>(r1)     // Catch:{ IOException -> 0x0046 }
            int r3 = r2.readInt()     // Catch:{ all -> 0x003c }
            r4 = 0
        L_0x001e:
            if (r4 >= r3) goto L_0x003e
            java.lang.String r5 = r2.readUTF()     // Catch:{ all -> 0x003c }
            android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ all -> 0x003c }
            boolean r6 = r2.readBoolean()     // Catch:{ all -> 0x003c }
            oOOO0O0O.o00o0Oo0.DxDJysLV5r r7 = new oOOO0O0O.o00o0Oo0.DxDJysLV5r     // Catch:{ all -> 0x003c }
            java.lang.String r8 = "uri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r8)     // Catch:{ all -> 0x003c }
            r7.<init>(r6, r5)     // Catch:{ all -> 0x003c }
            r0.add(r7)     // Catch:{ all -> 0x003c }
            int r4 = r4 + 1
            goto L_0x001e
        L_0x003c:
            r3 = move-exception
            goto L_0x0048
        L_0x003e:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x003c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r9)     // Catch:{ IOException -> 0x0046 }
            goto L_0x0051
        L_0x0044:
            r9 = move-exception
            goto L_0x0057
        L_0x0046:
            r2 = move-exception
            goto L_0x004e
        L_0x0048:
            throw r3     // Catch:{ all -> 0x0049 }
        L_0x0049:
            r4 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3)     // Catch:{ IOException -> 0x0046 }
            throw r4     // Catch:{ IOException -> 0x0046 }
        L_0x004e:
            r2.printStackTrace()     // Catch:{ all -> 0x0044 }
        L_0x0051:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0044 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r9)
            return r0
        L_0x0057:
            throw r9     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooO0o0(byte[]):java.util.LinkedHashSet");
    }

    public static final float[] OooO0oO(float[] fArr, float[] fArr2, float[] fArr3) {
        C8255OooO0o0.OooOOO0(fArr, "matrix");
        OoooOoo(fArr, fArr2);
        OoooOoo(fArr, fArr3);
        return OoooOo0(Oooo0oO(fArr), OoooOoO(new float[]{fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]}, fArr));
    }

    public static final boolean OooO0oo(DxDJysLV5r dxDJysLV5r) {
        DxDJysLV5r OooOO0 = dxDJysLV5r.OooOO0();
        if (OooOO0 == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        } else if (!OooO(OooOO0, false)) {
            return false;
        } else {
            dxDJysLV5r.OooOo0((DxDJysLV5r) null);
            return true;
        }
    }

    public static final boolean OooOO0(C1127OooO0Oo oooO0Oo, C1127OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "a");
        C8255OooO0o0.OooOOO0(oooO0Oo2, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
        if (oooO0Oo == oooO0Oo2) {
            return true;
        }
        return Math.abs(oooO0Oo.HISPj7KHQ7() - oooO0Oo2.HISPj7KHQ7()) < 0.001f && Math.abs(oooO0Oo.Wja3o2vx62() - oooO0Oo2.Wja3o2vx62()) < 0.001f;
    }

    public static C1133cWbN6pumKk OooOO0O(C1125DxDJysLV5r dxDJysLV5r, C1125DxDJysLV5r dxDJysLV5r2, int i) {
        if ((i & 1) != 0) {
            dxDJysLV5r2 = HISPj7KHQ7.OooOO0();
        }
        int Wja3o2vx62 = OooO0O0.Perceptual;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$connect");
        C8255OooO0o0.OooOOO0(dxDJysLV5r2, "destination");
        if (dxDJysLV5r == dxDJysLV5r2) {
            return new C1133cWbN6pumKk(dxDJysLV5r, dxDJysLV5r, OooO0O0.Relative);
        }
        return (!C1134eyd3OXAZgV.DxDJysLV5r(dxDJysLV5r.R7N8DF4OVS(), C1134eyd3OXAZgV.Rgb) || !C1134eyd3OXAZgV.DxDJysLV5r(dxDJysLV5r2.R7N8DF4OVS(), C1134eyd3OXAZgV.Rgb)) ? new C1133cWbN6pumKk(dxDJysLV5r, dxDJysLV5r2, Wja3o2vx62) : new C1130R7N8DF4OVS((Wja3o2vx62) dxDJysLV5r, (Wja3o2vx62) dxDJysLV5r2, Wja3o2vx62);
    }

    public static float OooOO0o(float f, float f2, C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1528360391);
        long OooO0oo = ((OooOO0O) dxDJysLV5r.OooOOOO(androidx.compose.material.OooOO0O.HISPj7KHQ7())).OooO0oo();
        if (!((C2552OooOO0O) dxDJysLV5r.OooOOOO(OooO0OO.eyd3OXAZgV())).OooO0Oo() ? ((double) C6676OooO0o.oo0o0Oo(OooO0oo)) >= 0.5d : ((double) C6676OooO0o.oo0o0Oo(OooO0oo)) <= 0.5d) {
            f = f2;
        }
        dxDJysLV5r.OooOo(false);
        return f;
    }

    public static long OooOOO(int i, int i2, int i3, int i4) {
        long j;
        int i5 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int OooO0Oo = OooO0Oo(i5);
        int i6 = i2 == Integer.MAX_VALUE ? i : i2;
        int OooO0Oo2 = OooO0Oo(i6);
        if (OooO0Oo + OooO0Oo2 <= 31) {
            if (OooO0Oo2 == 13) {
                j = 3;
            } else if (OooO0Oo2 == 18) {
                j = 1;
            } else if (OooO0Oo2 == 15) {
                j = 2;
            } else if (OooO0Oo2 == 16) {
                j = 0;
            } else {
                throw new IllegalStateException("Should only have the provided constants.");
            }
            int i7 = 0;
            int i8 = i2 == Integer.MAX_VALUE ? 0 : i2 + 1;
            if (i4 != Integer.MAX_VALUE) {
                i7 = i4 + 1;
            }
            int i9 = C1483HISPj7KHQ7.MinHeightOffsets[(int) j];
            return (((long) i8) << 33) | j | (((long) i) << 2) | (((long) i3) << i9) | (((long) i7) << (i9 + 31));
        }
        throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i6, i5, "Can't represent a width of ", " and height of ", " in Constraints"));
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, oOOO0O0O.o0OoO00O.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, oOOO0O0O.o0OoO00O.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r15v3, types: [oOOO0O0O.o0OoO00O.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v11, types: [oOOO0O0O.o0OoO00O.OooO00o, java.lang.Object] */
    public static C3602OyIbF7L6XB OooOOO0(com.bumptech.glide.HISPj7KHQ7 hISPj7KHQ7, ArrayList arrayList) {
        C4729OyIbF7L6XB oyIbF7L6XB;
        C4729OyIbF7L6XB oyIbF7L6XB2;
        String str;
        oOOO0O0O.o0O00OOO.DxDJysLV5r eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
        oOOO0O0O.o0O00OOO.Wja3o2vx62 Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
        Context applicationContext = hISPj7KHQ7.R7N8DF4OVS().getApplicationContext();
        C3604SJowARcXwM cWbN6pumKk = hISPj7KHQ7.R7N8DF4OVS().cWbN6pumKk();
        C3602OyIbF7L6XB oyIbF7L6XB3 = new C3602OyIbF7L6XB();
        oyIbF7L6XB3.OooO0o(new Object());
        int i = Build.VERSION.SDK_INT;
        oyIbF7L6XB3.OooO0o(new Object());
        Resources resources = applicationContext.getResources();
        List BsUTWEAMAI = oyIbF7L6XB3.BsUTWEAMAI();
        C4813eyd3OXAZgV eyd3oxazgv = new C4813eyd3OXAZgV(applicationContext, BsUTWEAMAI, eyd3OXAZgV, Wja3o2vx62);
        com.bumptech.glide.load.resource.bitmap.Wja3o2vx62 wja3o2vx62 = new com.bumptech.glide.load.resource.bitmap.Wja3o2vx62(eyd3OXAZgV, new C3711cWbN6pumKk(14));
        OooOO0 oooOO0 = new OooOO0(oyIbF7L6XB3.BsUTWEAMAI(), resources.getDisplayMetrics(), eyd3OXAZgV, Wja3o2vx62);
        if (cWbN6pumKk.HISPj7KHQ7(C3607eyd3OXAZgV.class)) {
            oyIbF7L6XB2 = new C3735OooOo0();
            oyIbF7L6XB = new C3749SJowARcXwM();
        } else {
            oyIbF7L6XB = new C3751cWbN6pumKk(oooOO0);
            oyIbF7L6XB2 = new C3738OooOoO(oooOO0, Wja3o2vx62);
        }
        Class<InputStream> cls = InputStream.class;
        Class<Drawable> cls2 = Drawable.class;
        oyIbF7L6XB3.DxDJysLV5r("Animation", cls, cls2, new eyd3OXAZgV(new oOOO0O0O.o0O00oO0.DxDJysLV5r(BsUTWEAMAI, Wja3o2vx62)));
        int i2 = i;
        Class<ByteBuffer> cls3 = ByteBuffer.class;
        oyIbF7L6XB3.DxDJysLV5r("Animation", cls3, cls2, new oOOO0O0O.o0O00oO0.Wja3o2vx62(new oOOO0O0O.o0O00oO0.DxDJysLV5r(BsUTWEAMAI, Wja3o2vx62)));
        oOOO0O0O.o0O00oO0.cWbN6pumKk cwbn6pumkk = new oOOO0O0O.o0O00oO0.cWbN6pumKk(applicationContext);
        C3752eyd3OXAZgV eyd3oxazgv2 = new C3752eyd3OXAZgV(Wja3o2vx62);
        Class<Drawable> cls4 = cls2;
        C3948HISPj7KHQ7 hISPj7KHQ72 = new C3948HISPj7KHQ7();
        String str2 = "Animation";
        C3711cWbN6pumKk cwbn6pumkk2 = new C3711cWbN6pumKk(24);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        C3711cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk2;
        oyIbF7L6XB3.Wja3o2vx62(cls3, new Object());
        oyIbF7L6XB3.Wja3o2vx62(cls, new o000oOoO(Wja3o2vx62));
        ContentResolver contentResolver2 = contentResolver;
        Class<Bitmap> cls5 = Bitmap.class;
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls3, cls5, oyIbF7L6XB);
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls, cls5, oyIbF7L6XB2);
        Context context = applicationContext;
        String str3 = Build.FINGERPRINT;
        oOOO0O0O.o0O00OOO.Wja3o2vx62 wja3o2vx622 = Wja3o2vx62;
        String str4 = "robolectric";
        Class<ParcelFileDescriptor> cls6 = ParcelFileDescriptor.class;
        if (!"robolectric".equals(str3)) {
            str = str3;
            oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls6, cls5, new C3737OooOo0o(oooOO0));
        } else {
            str = str3;
        }
        List list = BsUTWEAMAI;
        Class<AssetFileDescriptor> cls7 = AssetFileDescriptor.class;
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls7, cls5, new com.bumptech.glide.load.resource.bitmap.Wja3o2vx62(eyd3OXAZgV, new C3711cWbN6pumKk(12)));
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls6, cls5, wja3o2vx62);
        oyIbF7L6XB3.HISPj7KHQ7(cls5, cls5, C3698OoooOOo.HISPj7KHQ7());
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls5, cls5, new C3743OooOooO(0));
        oyIbF7L6XB3.eyd3OXAZgV(cls5, eyd3oxazgv2);
        C3720HISPj7KHQ7 hISPj7KHQ73 = new C3720HISPj7KHQ7(resources, oyIbF7L6XB);
        Class<BitmapDrawable> cls8 = BitmapDrawable.class;
        oyIbF7L6XB3.DxDJysLV5r("BitmapDrawable", cls3, cls8, hISPj7KHQ73);
        oyIbF7L6XB3.DxDJysLV5r("BitmapDrawable", cls, cls8, new C3720HISPj7KHQ7(resources, oyIbF7L6XB2));
        oyIbF7L6XB3.DxDJysLV5r("BitmapDrawable", cls6, cls8, new C3720HISPj7KHQ7(resources, wja3o2vx62));
        oyIbF7L6XB3.eyd3OXAZgV(cls8, new C3750Wja3o2vx62(eyd3OXAZgV, eyd3oxazgv2));
        oOOO0O0O.o0O00OOO.Wja3o2vx62 wja3o2vx623 = wja3o2vx622;
        Class<C4809R7N8DF4OVS> cls9 = C4809R7N8DF4OVS.class;
        String str5 = str2;
        oyIbF7L6XB3.DxDJysLV5r(str5, cls, cls9, new OooO0o(list, eyd3oxazgv, wja3o2vx623));
        oyIbF7L6XB3.DxDJysLV5r(str5, cls3, cls9, eyd3oxazgv);
        oyIbF7L6XB3.eyd3OXAZgV(cls9, new Object());
        Class<oOOO0O0O.o0O00O0.Wja3o2vx62> cls10 = oOOO0O0O.o0O00O0.Wja3o2vx62.class;
        oyIbF7L6XB3.HISPj7KHQ7(cls10, cls10, C3698OoooOOo.HISPj7KHQ7());
        oyIbF7L6XB3.DxDJysLV5r("Bitmap", cls10, cls5, new C4806OooO0Oo(eyd3OXAZgV));
        Class<Uri> cls11 = Uri.class;
        oOOO0O0O.o0O00oO0.cWbN6pumKk cwbn6pumkk4 = cwbn6pumkk;
        Class<Drawable> cls12 = cls4;
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls11, cls12, cwbn6pumkk4);
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls11, cls5, new OooOo(cwbn6pumkk4, eyd3OXAZgV));
        oyIbF7L6XB3.OooO0o0(new SJowARcXwM(2));
        Class<File> cls13 = File.class;
        oyIbF7L6XB3.HISPj7KHQ7(cls13, cls3, new C3711cWbN6pumKk(2));
        Class<C4809R7N8DF4OVS> cls14 = cls9;
        oOOO0O0O.o0O00OOO.DxDJysLV5r dxDJysLV5r = eyd3OXAZgV;
        oyIbF7L6XB3.HISPj7KHQ7(cls13, cls, new oOOO0O0O.o0O00Ooo.OooOOO0(new C3711cWbN6pumKk(5)));
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls13, cls13, new C3743OooOooO(2));
        oyIbF7L6XB3.HISPj7KHQ7(cls13, cls6, new oOOO0O0O.o0O00Ooo.OooOOO0(new C3711cWbN6pumKk(4)));
        oyIbF7L6XB3.HISPj7KHQ7(cls13, cls13, C3698OoooOOo.HISPj7KHQ7());
        oyIbF7L6XB3.OooO0o0(new oOOO0O0O.o0O00O0o.OooO0o(wja3o2vx623));
        if (!str4.equals(str)) {
            oyIbF7L6XB3.OooO0o0(new SJowARcXwM(1));
        }
        Context context2 = context;
        C3658OooO oooO = new C3658OooO(context2);
        C3665OooO0oO oooO0oO = new C3665OooO0oO(context2);
        C3666OooO0oo oooO0oo = new C3666OooO0oo(context2);
        Class<BitmapDrawable> cls15 = cls8;
        Class cls16 = Integer.TYPE;
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls, oooO);
        Class<Bitmap> cls17 = cls5;
        Class<Integer> cls18 = Integer.class;
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls, oooO);
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls7, oooO0oO);
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls7, oooO0oO);
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls12, oooO0oo);
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls12, oooO0oo);
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new C3692OoooO(context2));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls7, new C3695OoooO0O(context2));
        C3694OoooO00 ooooO00 = new C3694OoooO00(resources);
        C3691Oooo0oo oooo0oo = new C3691Oooo0oo(resources);
        C3683Oooo oooo = new C3683Oooo(resources);
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls11, ooooO00);
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls11, ooooO00);
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls7, oooo0oo);
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls7, oooo0oo);
        oyIbF7L6XB3.HISPj7KHQ7(cls18, cls, oooo);
        oyIbF7L6XB3.HISPj7KHQ7(cls16, cls, oooo);
        Class<String> cls19 = String.class;
        oyIbF7L6XB3.HISPj7KHQ7(cls19, cls, new C3664OooO0o0());
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new C3664OooO0o0());
        oyIbF7L6XB3.HISPj7KHQ7(cls19, cls, new C3711cWbN6pumKk(8));
        oyIbF7L6XB3.HISPj7KHQ7(cls19, cls6, new C3711cWbN6pumKk(7));
        oyIbF7L6XB3.HISPj7KHQ7(cls19, cls7, new C3711cWbN6pumKk(6));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new C3712eyd3OXAZgV(context2.getAssets()));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls7, new C3710Wja3o2vx62(context2.getAssets()));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new oOOO0O0O.o0O00o00.eyd3OXAZgV(context2));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new BsUTWEAMAI(context2));
        if (i2 >= 29) {
            oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new oOOO0O0O.o0O00o00.cWbN6pumKk(context2, cls));
            oyIbF7L6XB3.HISPj7KHQ7(cls11, cls6, new oOOO0O0O.o0O00o00.cWbN6pumKk(context2, cls6));
        }
        ContentResolver contentResolver3 = contentResolver2;
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new C3704OooooO0(contentResolver3));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls6, new C3702Ooooo00(contentResolver3));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls7, new C3701OoooOoo(contentResolver3));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls, new C3711cWbN6pumKk(9));
        oyIbF7L6XB3.HISPj7KHQ7(URL.class, cls, new C3711cWbN6pumKk(10));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls13, new C3675OooOo0o(context2));
        oyIbF7L6XB3.HISPj7KHQ7(C3670OooOOo.class, cls, new oOOO0O0O.o0O00o00.HISPj7KHQ7());
        Class<byte[]> cls20 = byte[].class;
        oyIbF7L6XB3.HISPj7KHQ7(cls20, cls3, new C2264OooO0o0(29));
        oyIbF7L6XB3.HISPj7KHQ7(cls20, cls, new C3711cWbN6pumKk(1));
        oyIbF7L6XB3.HISPj7KHQ7(cls11, cls11, C3698OoooOOo.HISPj7KHQ7());
        oyIbF7L6XB3.HISPj7KHQ7(cls12, cls12, C3698OoooOOo.HISPj7KHQ7());
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls12, cls12, new C3743OooOooO(1));
        Class<BitmapDrawable> cls21 = cls15;
        Class<Bitmap> cls22 = cls17;
        oyIbF7L6XB3.OooO0Oo(cls22, cls21, new C3950Wja3o2vx62(resources));
        C3948HISPj7KHQ7 hISPj7KHQ74 = hISPj7KHQ72;
        oyIbF7L6XB3.OooO0Oo(cls22, cls20, hISPj7KHQ74);
        oOOO0O0O.o0O00OOO.DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
        C3711cWbN6pumKk cwbn6pumkk5 = cwbn6pumkk3;
        oyIbF7L6XB3.OooO0Oo(cls12, cls20, new C3952eyd3OXAZgV(dxDJysLV5r2, hISPj7KHQ74, cwbn6pumkk5));
        oyIbF7L6XB3.OooO0Oo(cls14, cls20, cwbn6pumkk5);
        com.bumptech.glide.load.resource.bitmap.Wja3o2vx62 wja3o2vx624 = new com.bumptech.glide.load.resource.bitmap.Wja3o2vx62(dxDJysLV5r2, new C3711cWbN6pumKk(13));
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls3, cls22, wja3o2vx624);
        oyIbF7L6XB3.DxDJysLV5r("legacy_append", cls3, cls21, new C3720HISPj7KHQ7(resources, wja3o2vx624));
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            return oyIbF7L6XB3;
        }
        C2371HISPj7KHQ7.OooOo00(it2.next());
        throw null;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0OoOooO.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0OoOooO.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0OoOooO.DxDJysLV5r, java.lang.Object] */
    public static C5143DxDJysLV5r OooOOOO(int i) {
        return i != 0 ? i != 1 ? new Object() : new Object() : new Object();
    }

    public static final void OooOOOo(Context context) {
        File externalStorageDirectory;
        C8255OooO0o0.OooOOO0(context, "<this>");
        boolean OooO0o = C8255OooO0o0.OooO0o(Environment.getExternalStorageState(), "mounted");
        boolean z = true;
        if (Build.VERSION.SDK_INT < 29 && oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            z = false;
        }
        if (OooO0o && z && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            File file = new File(externalStorageDirectory, "Documents");
            if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                String string = context.getString(R.string.create_documents_folder_before_saving);
                C8255OooO0o0.OooOO0o(string, "getString(...)");
                C4651Wja3o2vx62.OoooOOo(context, string);
            }
        }
    }

    public static final void OooOOo(DxDJysLV5r dxDJysLV5r) {
        androidx.compose.ui.node.BsUTWEAMAI o0ooOoO;
        C1208OooOo0O Oooo0oo;
        oOOO0O0O.o00000O.BsUTWEAMAI focusManager;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        int i = oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7[dxDJysLV5r.OooO().ordinal()];
        if (i == 1 || i == 2) {
            R7N8DF4OVS OooOOOo = dxDJysLV5r.OooOOOo();
            if (!(OooOOOo == null || (o0ooOoO = OooOOOo.o0ooOoO()) == null || (Oooo0oo = o0ooOoO.Oooo0oo()) == null || (focusManager = ((androidx.compose.ui.platform.eyd3OXAZgV) Oooo0oo).getFocusManager()) == null)) {
                ((androidx.compose.ui.focus.eyd3OXAZgV) focusManager).HISPj7KHQ7(true);
            }
            dxDJysLV5r.OooOo00(FocusStateImpl.Deactivated);
        } else if (i == 5) {
            dxDJysLV5r.OooOo00(FocusStateImpl.DeactivatedParent);
        } else if (i == 6) {
            dxDJysLV5r.OooOo00(FocusStateImpl.Deactivated);
        }
    }

    public static oOOO0O0O.oOO000oo.BsUTWEAMAI OooOOo0(C10032HISPj7KHQ7 hISPj7KHQ7, C8829OooOOo0 oooOOo0) {
        C9068OooO0Oo oooO0Oo;
        oOOO0O0O.oOO0o0Oo.OooO0o oooO0o;
        C10032HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        C8829OooOOo0 oooOOo02 = oooOOo0;
        if (hISPj7KHQ72 instanceof C9551HISPj7KHQ7) {
            C9551HISPj7KHQ7 hISPj7KHQ73 = (C9551HISPj7KHQ7) hISPj7KHQ72;
            return new oOOO0O0O.oOO000oo.BsUTWEAMAI(C9152eyd3OXAZgV.DxDJysLV5r(hISPj7KHQ73.Wja3o2vx62()), new C8821OooOO0(hISPj7KHQ73.HISPj7KHQ7()), oooOOo02, (byte[]) null);
        } else if (hISPj7KHQ72 instanceof C9139Wja3o2vx62) {
            C9139Wja3o2vx62 wja3o2vx62 = (C9139Wja3o2vx62) hISPj7KHQ72;
            return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.DxDJysLV5r, new OooO00o(C9152eyd3OXAZgV.BsUTWEAMAI(wja3o2vx62.HISPj7KHQ7()))), new C8821OooOO0(wja3o2vx62.Wja3o2vx62()), (C8829OooOOo0) null, (byte[]) null);
        } else {
            if (hISPj7KHQ72 instanceof C9106HISPj7KHQ7) {
                oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ74 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.BsUTWEAMAI);
                short[] OooO0oO = C3607eyd3OXAZgV.OooO0oO(((C9106HISPj7KHQ7) hISPj7KHQ72).o0000OO);
                byte[] bArr = new byte[(OooO0oO.length * 2)];
                for (int i = 0; i != OooO0oO.length; i++) {
                    short s = OooO0oO[i];
                    int i2 = i * 2;
                    bArr[i2] = (byte) s;
                    bArr[i2 + 1] = (byte) (s >>> 8);
                }
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(hISPj7KHQ74, new C8821OooOO0(bArr), (C8829OooOOo0) null, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof oOOO0O0O.oOO0oO0O.OooO0O0) {
                oOOO0O0O.oOO0oO0O.OooO0O0 oooO0O0 = (oOOO0O0O.oOO0oO0O.OooO0O0) hISPj7KHQ72;
                C9101HISPj7KHQ7 hISPj7KHQ75 = new C9101HISPj7KHQ7();
                hISPj7KHQ75.SJowARcXwM(1);
                hISPj7KHQ75.eyd3OXAZgV(oooO0O0);
                byte[] Wja3o2vx62 = hISPj7KHQ75.Wja3o2vx62();
                C9101HISPj7KHQ7 hISPj7KHQ76 = new C9101HISPj7KHQ7();
                hISPj7KHQ76.SJowARcXwM(1);
                hISPj7KHQ76.eyd3OXAZgV(oooO0O0.OooO0OO());
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO000oo.DxDJysLV5r.OoooOOo), new C8821OooOO0(Wja3o2vx62), oooOOo02, hISPj7KHQ76.Wja3o2vx62());
            } else if (hISPj7KHQ72 instanceof C9105eyd3OXAZgV) {
                C9105eyd3OXAZgV eyd3oxazgv = (C9105eyd3OXAZgV) hISPj7KHQ72;
                C9101HISPj7KHQ7 hISPj7KHQ77 = new C9101HISPj7KHQ7();
                hISPj7KHQ77.SJowARcXwM(eyd3oxazgv.BsUTWEAMAI());
                hISPj7KHQ77.eyd3OXAZgV(eyd3oxazgv);
                byte[] Wja3o2vx622 = hISPj7KHQ77.Wja3o2vx62();
                C9101HISPj7KHQ7 hISPj7KHQ78 = new C9101HISPj7KHQ7();
                hISPj7KHQ78.SJowARcXwM(eyd3oxazgv.BsUTWEAMAI());
                hISPj7KHQ78.eyd3OXAZgV(eyd3oxazgv.R7N8DF4OVS().eyd3OXAZgV());
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO000oo.DxDJysLV5r.OoooOOo), new C8821OooOO0(Wja3o2vx622), oooOOo02, hISPj7KHQ78.Wja3o2vx62());
            } else if (hISPj7KHQ72 instanceof C9146SJowARcXwM) {
                C9146SJowARcXwM sJowARcXwM = (C9146SJowARcXwM) hISPj7KHQ72;
                byte[] encoded = sJowARcXwM.getEncoded();
                C9148cWbN6pumKk cwbn6pumkk = (C9148cWbN6pumKk) sJowARcXwM.o0000OO;
                byte[] bArr2 = new byte[4];
                C4651Wja3o2vx62.OooOoo0(C9148cWbN6pumKk.HISPj7KHQ7(cwbn6pumkk).intValue(), 0, bArr2);
                C9143HISPj7KHQ7 hISPj7KHQ79 = sJowARcXwM.o0000OOo;
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(C9152eyd3OXAZgV.cWbN6pumKk(cwbn6pumkk)), new C8821OooOO0(encoded), oooOOo02, C3607eyd3OXAZgV.OooOOO(bArr2, hISPj7KHQ79.HISPj7KHQ7, hISPj7KHQ79.Wja3o2vx62));
            } else if (hISPj7KHQ72 instanceof C9111eyd3OXAZgV) {
                C9111eyd3OXAZgV eyd3oxazgv2 = (C9111eyd3OXAZgV) hISPj7KHQ72;
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO00o.get((C9110Wja3o2vx62) eyd3oxazgv2.o0000OO)), new C8821OooOO0(eyd3oxazgv2.getEncoded()), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof oOOO0O0O.oOO0o0o0.R7N8DF4OVS) {
                oOOO0O0O.oOO0o0o0.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.oOO0o0o0.R7N8DF4OVS) hISPj7KHQ72;
                r7n8df4ovs.getEncoded();
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0oO.get(r7n8df4ovs.HISPj7KHQ7())), new C9067HISPj7KHQ7(r7n8df4ovs.DxDJysLV5r(), r7n8df4ovs.eyd3OXAZgV(), r7n8df4ovs.BsUTWEAMAI(), r7n8df4ovs.Wja3o2vx62(), r7n8df4ovs.R7N8DF4OVS(), new C9071Wja3o2vx62(r7n8df4ovs.cWbN6pumKk())), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9173OooOOo) {
                C9173OooOOo oooOOo = (C9173OooOOo) hISPj7KHQ72;
                oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ710 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.R7N8DF4OVS, new oOOO0O0O.oOO0o0Oo.OooO0O0(oooOOo.DxDJysLV5r().HISPj7KHQ7(), C9152eyd3OXAZgV.SJowARcXwM(oooOOo.HISPj7KHQ7())));
                byte[] encoded2 = oooOOo.getEncoded();
                int cWbN6pumKk = oooOOo.DxDJysLV5r().cWbN6pumKk();
                int HISPj7KHQ7 = oooOOo.DxDJysLV5r().HISPj7KHQ7();
                int OooO0O0 = (int) C9591OooOO0o.OooO0O0(4, encoded2);
                if (C9591OooOO0o.OooOoO0(HISPj7KHQ7, (long) OooO0O0)) {
                    byte[] OooOO0 = C9591OooOO0o.OooOO0(4, cWbN6pumKk, encoded2);
                    int i3 = 4 + cWbN6pumKk;
                    byte[] OooOO02 = C9591OooOO0o.OooOO0(i3, cWbN6pumKk, encoded2);
                    int i4 = i3 + cWbN6pumKk;
                    byte[] OooOO03 = C9591OooOO0o.OooOO0(i4, cWbN6pumKk, encoded2);
                    int i5 = i4 + cWbN6pumKk;
                    byte[] OooOO04 = C9591OooOO0o.OooOO0(i5, cWbN6pumKk, encoded2);
                    int i6 = i5 + cWbN6pumKk;
                    byte[] OooOO05 = C9591OooOO0o.OooOO0(i6, encoded2.length - i6, encoded2);
                    try {
                        BDS bds = (BDS) C9591OooOO0o.OooO0oO(OooOO05, BDS.class);
                        if (bds.getMaxIndex() != (1 << HISPj7KHQ7) - 1) {
                            oooO0o = new oOOO0O0O.oOO0o0Oo.OooO0o(OooO0O0, OooOO0, OooOO02, OooOO03, OooOO04, OooOO05, bds.getMaxIndex());
                        } else {
                            oooO0o = new oOOO0O0O.oOO0o0Oo.OooO0o(OooO0O0, OooOO0, OooOO02, OooOO03, OooOO04, OooOO05);
                        }
                        return new oOOO0O0O.oOO000oo.BsUTWEAMAI(hISPj7KHQ710, oooO0o, oooOOo02, (byte[]) null);
                    } catch (ClassNotFoundException e) {
                        throw new IOException("cannot parse BDS: " + e.getMessage());
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else if (hISPj7KHQ72 instanceof C9168OooOO0o) {
                C9168OooOO0o oooOO0o = (C9168OooOO0o) hISPj7KHQ72;
                oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ711 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.cWbN6pumKk, new oOOO0O0O.oOO0o0Oo.OooO0OO(oooOO0o.DxDJysLV5r().HISPj7KHQ7(), oooOO0o.DxDJysLV5r().Wja3o2vx62(), C9152eyd3OXAZgV.SJowARcXwM(oooOO0o.HISPj7KHQ7())));
                byte[] encoded3 = oooOO0o.getEncoded();
                int BsUTWEAMAI = oooOO0o.DxDJysLV5r().BsUTWEAMAI();
                int HISPj7KHQ72 = oooOO0o.DxDJysLV5r().HISPj7KHQ7();
                int i7 = (HISPj7KHQ72 + 7) / 8;
                long OooO0O02 = (long) ((int) C9591OooOO0o.OooO0O0(i7, encoded3));
                if (C9591OooOO0o.OooOoO0(HISPj7KHQ72, OooO0O02)) {
                    byte[] OooOO06 = C9591OooOO0o.OooOO0(i7, BsUTWEAMAI, encoded3);
                    int i8 = i7 + BsUTWEAMAI;
                    byte[] OooOO07 = C9591OooOO0o.OooOO0(i8, BsUTWEAMAI, encoded3);
                    int i9 = i8 + BsUTWEAMAI;
                    byte[] OooOO08 = C9591OooOO0o.OooOO0(i9, BsUTWEAMAI, encoded3);
                    int i10 = i9 + BsUTWEAMAI;
                    byte[] OooOO09 = C9591OooOO0o.OooOO0(i10, BsUTWEAMAI, encoded3);
                    int i11 = i10 + BsUTWEAMAI;
                    byte[] OooOO010 = C9591OooOO0o.OooOO0(i11, encoded3.length - i11, encoded3);
                    try {
                        BDSStateMap bDSStateMap = (BDSStateMap) C9591OooOO0o.OooO0oO(OooOO010, BDSStateMap.class);
                        if (bDSStateMap.getMaxIndex() != (1 << HISPj7KHQ72) - 1) {
                            oooO0Oo = new C9068OooO0Oo(OooO0O02, OooOO06, OooOO07, OooOO08, OooOO09, OooOO010, bDSStateMap.getMaxIndex());
                        } else {
                            oooO0Oo = new C9068OooO0Oo(OooO0O02, OooOO06, OooOO07, OooOO08, OooOO09, OooOO010);
                        }
                        return new oOOO0O0O.oOO000oo.BsUTWEAMAI(hISPj7KHQ711, oooO0Oo, oooOOo02, (byte[]) null);
                    } catch (ClassNotFoundException e2) {
                        throw new IOException("cannot parse BDSStateMap: " + e2.getMessage());
                    }
                } else {
                    throw new IllegalArgumentException("index out of bounds");
                }
            } else if (hISPj7KHQ72 instanceof oOOO0O0O.oOOO000o.Wja3o2vx62) {
                oOOO0O0O.oOOO000o.Wja3o2vx62 wja3o2vx622 = (oOOO0O0O.oOOO000o.Wja3o2vx62) hISPj7KHQ72;
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7(oOOO0O0O.oOO0o0Oo.cWbN6pumKk.eyd3OXAZgV), new C9072eyd3OXAZgV(wja3o2vx622.R7N8DF4OVS(), wja3o2vx622.BsUTWEAMAI(), wja3o2vx622.Wja3o2vx62(), wja3o2vx622.eyd3OXAZgV(), wja3o2vx622.cWbN6pumKk(), C9152eyd3OXAZgV.HISPj7KHQ7(wja3o2vx622.HISPj7KHQ7())), (C8829OooOOo0) null, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9096R7N8DF4OVS) {
                C9096R7N8DF4OVS r7n8df4ovs2 = (C9096R7N8DF4OVS) hISPj7KHQ72;
                byte[] encoded4 = r7n8df4ovs2.getEncoded();
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0OO.get(r7n8df4ovs2.HISPj7KHQ7())), new C8821OooOO0(encoded4), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9120BsUTWEAMAI) {
                C9120BsUTWEAMAI bsUTWEAMAI = (C9120BsUTWEAMAI) hISPj7KHQ72;
                byte[] encoded5 = bsUTWEAMAI.getEncoded();
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO0o0.get(bsUTWEAMAI.HISPj7KHQ7())), new C8821OooOO0(encoded5), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9130OooO00o) {
                C9130OooO00o oooO00o = (C9130OooO00o) hISPj7KHQ72;
                byte[] encoded6 = oooO00o.getEncoded();
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooO.get(oooO00o.HISPj7KHQ7())), new C8821OooOO0(encoded6), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9089eyd3OXAZgV) {
                C9089eyd3OXAZgV eyd3oxazgv3 = (C9089eyd3OXAZgV) hISPj7KHQ72;
                byte[] OooO0o = C3607eyd3OXAZgV.OooO0o(eyd3oxazgv3.o0000OO);
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOO0O.get(eyd3oxazgv3.HISPj7KHQ7())), new C8821OooOO0(OooO0o), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9085eyd3OXAZgV) {
                C9085eyd3OXAZgV eyd3oxazgv4 = (C9085eyd3OXAZgV) hISPj7KHQ72;
                C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
                sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo(1));
                sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv4.BsUTWEAMAI()));
                sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv4.Wja3o2vx62()));
                sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv4.DxDJysLV5r()));
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOO0.get(eyd3oxazgv4.HISPj7KHQ7())), new C8862OoooOoO(sJowARcXwM2), oooOOo02, eyd3oxazgv4.eyd3OXAZgV());
            } else if (hISPj7KHQ72 instanceof C9081eyd3OXAZgV) {
                C9081eyd3OXAZgV eyd3oxazgv5 = (C9081eyd3OXAZgV) hISPj7KHQ72;
                C8875SJowARcXwM sJowARcXwM3 = new C8875SJowARcXwM();
                sJowARcXwM3.HISPj7KHQ7(new C8816OooO0Oo(0));
                sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv5.o0000OO)));
                sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv5.o0000OOO)));
                sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv5.o0000OOo)));
                oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ712 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOOO.get(eyd3oxazgv5.HISPj7KHQ7()));
                C8875SJowARcXwM sJowARcXwM4 = new C8875SJowARcXwM();
                sJowARcXwM4.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv5.o0000Oo0)));
                sJowARcXwM4.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv5.o0000Oo)));
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(hISPj7KHQ712, new C8862OoooOoO(sJowARcXwM3), oooOOo02, new C8862OoooOoO(sJowARcXwM4).getEncoded());
            } else if (hISPj7KHQ72 instanceof C9119eyd3OXAZgV) {
                C9119eyd3OXAZgV eyd3oxazgv6 = (C9119eyd3OXAZgV) hISPj7KHQ72;
                C8875SJowARcXwM sJowARcXwM5 = new C8875SJowARcXwM();
                sJowARcXwM5.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv6.Wja3o2vx62()));
                sJowARcXwM5.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv6.DxDJysLV5r()));
                sJowARcXwM5.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv6.BsUTWEAMAI()));
                sJowARcXwM5.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv6.eyd3OXAZgV()));
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOo0.get(eyd3oxazgv6.HISPj7KHQ7())), new C8862OoooOoO(sJowARcXwM5), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9118cWbN6pumKk) {
                C9118cWbN6pumKk cwbn6pumkk2 = (C9118cWbN6pumKk) hISPj7KHQ72;
                C8875SJowARcXwM sJowARcXwM6 = new C8875SJowARcXwM();
                sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(cwbn6pumkk2.Wja3o2vx62()));
                sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(cwbn6pumkk2.eyd3OXAZgV()));
                sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(cwbn6pumkk2.BsUTWEAMAI()));
                sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(cwbn6pumkk2.R7N8DF4OVS()));
                sJowARcXwM6.HISPj7KHQ7(new C8821OooOO0(cwbn6pumkk2.DxDJysLV5r()));
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOOoo.get(cwbn6pumkk2.HISPj7KHQ7())), new C8862OoooOoO(sJowARcXwM6), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof C9076eyd3OXAZgV) {
                C9076eyd3OXAZgV eyd3oxazgv7 = (C9076eyd3OXAZgV) hISPj7KHQ72;
                C8875SJowARcXwM sJowARcXwM7 = new C8875SJowARcXwM();
                sJowARcXwM7.HISPj7KHQ7(new C8816OooO0Oo(0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000OO), 0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000OOO), 0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000OOo), 0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000Oo0), 0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000Oo), 0));
                sJowARcXwM7.HISPj7KHQ7(new C8878eyd3OXAZgV(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000OoO), 0));
                oOOO0O0O.oOO00OOO.HISPj7KHQ7 hISPj7KHQ713 = new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOo0.get(eyd3oxazgv7.HISPj7KHQ7()));
                C8875SJowARcXwM sJowARcXwM8 = new C8875SJowARcXwM();
                sJowARcXwM8.HISPj7KHQ7(new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(eyd3oxazgv7.o0000OO)));
                sJowARcXwM8.HISPj7KHQ7(new C8821OooOO0(eyd3oxazgv7.Wja3o2vx62()));
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(hISPj7KHQ713, new C8862OoooOoO(sJowARcXwM7), oooOOo02, new C8862OoooOoO(sJowARcXwM8).getEncoded());
            } else if (hISPj7KHQ72 instanceof oOOO0O0O.ooooO0O0.DxDJysLV5r) {
                oOOO0O0O.ooooO0O0.DxDJysLV5r dxDJysLV5r = (oOOO0O0O.ooooO0O0.DxDJysLV5r) hISPj7KHQ72;
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOo0o.get(dxDJysLV5r.HISPj7KHQ7())), new C8821OooOO0(dxDJysLV5r.getEncoded()), oooOOo02, (byte[]) null);
            } else if (hISPj7KHQ72 instanceof oOOO0O0O.oOO0oO0.DxDJysLV5r) {
                oOOO0O0O.oOO0oO0.DxDJysLV5r dxDJysLV5r2 = (oOOO0O0O.oOO0oO0.DxDJysLV5r) hISPj7KHQ72;
                return new oOOO0O0O.oOO000oo.BsUTWEAMAI(new oOOO0O0O.oOO00OOO.HISPj7KHQ7((C8812OooO) C9152eyd3OXAZgV.OooOoO0.get(dxDJysLV5r2.HISPj7KHQ7())), new C8821OooOO0(dxDJysLV5r2.Wja3o2vx62()), oooOOo02, (byte[]) null);
            } else {
                throw new IOException("key parameters not recognized");
            }
        }
    }

    public static final C7705OooOOo OooOOoo(C7722OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "parameters");
        OooOo00 DxDJysLV5r = C8252OooO0OO.DxDJysLV5r();
        for (String str : oooO0Oo.names()) {
            Iterable Wja3o2vx62 = oooO0Oo.Wja3o2vx62(str);
            if (Wja3o2vx62 == null) {
                Wja3o2vx62 = EmptyList.INSTANCE;
            }
            String SJowARcXwM = io.ktor.http.HISPj7KHQ7.SJowARcXwM(str, 0, 0, false, 15);
            Iterable<String> iterable = Wja3o2vx62;
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
            for (String SJowARcXwM2 : iterable) {
                arrayList.add(io.ktor.http.HISPj7KHQ7.SJowARcXwM(SJowARcXwM2, 0, 0, true, 11));
            }
            DxDJysLV5r.eyd3OXAZgV(arrayList, SJowARcXwM);
        }
        return DxDJysLV5r.build();
    }

    public static long OooOo(int i, int i2) {
        if (i >= 0 && i2 >= 0) {
            return OooOOO(i, i, i2, i2);
        }
        throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i, i2, "width(", ") and height(", ") must be >= 0").toString());
    }

    public static final int OooOo0(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "paragraphInfoList");
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            oOOO0O0O.o0000o0O.SJowARcXwM sJowARcXwM = (oOOO0O0O.o0000o0O.SJowARcXwM) list.get(i3);
            char c = sJowARcXwM.R7N8DF4OVS() > i ? 1 : sJowARcXwM.Wja3o2vx62() <= i ? (char) 65535 : 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else if (c <= 0) {
                return i3;
            } else {
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final String OooOo00(Context context, String str) {
        ActivityInfo activityInfo;
        String str2;
        C8255OooO0o0.OooOOO0(context, "<this>");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(Uri.parse("content://dummy"), str);
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
        if (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null || (str2 = activityInfo.packageName) == null || str2.equals(context.getPackageName())) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str2, 0);
            C8255OooO0o0.OooOO0o(applicationInfo, "getApplicationInfo(...)");
            if ((applicationInfo.flags & 1) != 0) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return str2;
    }

    public static final int OooOo0O(int i, List list) {
        C8255OooO0o0.OooOOO0(list, "paragraphInfoList");
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            oOOO0O0O.o0000o0O.SJowARcXwM sJowARcXwM = (oOOO0O0O.o0000o0O.SJowARcXwM) list.get(i3);
            char c = sJowARcXwM.cWbN6pumKk() > i ? 1 : sJowARcXwM.eyd3OXAZgV() <= i ? (char) 65535 : 0;
            if (c < 0) {
                i2 = i3 + 1;
            } else if (c <= 0) {
                return i3;
            } else {
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int OooOo0o(float f, List list) {
        C8255OooO0o0.OooOOO0(list, "paragraphInfoList");
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            oOOO0O0O.o0000o0O.SJowARcXwM sJowARcXwM = (oOOO0O0O.o0000o0O.SJowARcXwM) list.get(i2);
            char c = sJowARcXwM.SJowARcXwM() > f ? 1 : sJowARcXwM.HISPj7KHQ7() <= f ? (char) 65535 : 0;
            if (c < 0) {
                i = i2 + 1;
            } else if (c <= 0) {
                return i2;
            } else {
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static long OooOoO(int i) {
        if (i >= 0) {
            return OooOOO(i, i, 0, Integer.MAX_VALUE);
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("width(", i, ") must be >= 0").toString());
    }

    public static long OooOoO0(int i) {
        if (i >= 0) {
            return OooOOO(0, Integer.MAX_VALUE, i, i);
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("height(", i, ") must be >= 0").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0040  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String OooOoOO(android.content.Context r8, android.net.Uri r9, java.lang.String r10, java.lang.String[] r11) {
        /*
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "uri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "_data"
            java.lang.String[] r3 = new java.lang.String[]{r0}
            r7 = 0
            android.content.ContentResolver r1 = r8.getContentResolver()     // Catch:{ all -> 0x003d }
            r6 = 0
            r2 = r9
            r4 = r10
            r5 = r11
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch:{ all -> 0x003d }
            if (r8 == 0) goto L_0x0034
            boolean r9 = r8.moveToFirst()     // Catch:{ all -> 0x0031 }
            if (r9 == 0) goto L_0x0034
            int r9 = r8.getColumnIndexOrThrow(r0)     // Catch:{ all -> 0x0031 }
            java.lang.String r9 = r8.getString(r9)     // Catch:{ all -> 0x0031 }
            r8.close()
            return r9
        L_0x0031:
            r9 = move-exception
            r7 = r8
            goto L_0x003e
        L_0x0034:
            if (r8 == 0) goto L_0x003c
            r8.close()     // Catch:{ all -> 0x0031 }
            r8.close()
        L_0x003c:
            return r7
        L_0x003d:
            r9 = move-exception
        L_0x003e:
            if (r7 == 0) goto L_0x0043
            r7.close()
        L_0x0043:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooOoOO(android.content.Context, android.net.Uri, java.lang.String, java.lang.String[]):java.lang.String");
    }

    public static final String OooOoo(File file) {
        C8255OooO0o0.OooOOO0(file, "file");
        String name = file.getName();
        C8255OooO0o0.OooOO0o(name, "getName(...)");
        String lowerCase = name.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return C8337OooOOo0.o00O0O(lowerCase, ".pdf", false) ? PdfObject.TEXT_PDFDOCENCODING : (C8337OooOOo0.o00O0O(lowerCase, ".doc", false) || C8337OooOOo0.o00O0O(lowerCase, ".docx", false)) ? "WORD" : (C8337OooOOo0.o00O0O(lowerCase, ".xls", false) || C8337OooOOo0.o00O0O(lowerCase, ".xlsx", false)) ? "EXCEL" : (C8337OooOOo0.o00O0O(lowerCase, ".ppt", false) || C8337OooOOo0.o00O0O(lowerCase, ".pptx", false)) ? "PPT" : C8337OooOOo0.o00O0O(lowerCase, ".txt", false) ? "TEXT" : "OTHER";
    }

    public static float OooOoo0(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(621183615);
        float OooOO0o = OooOO0o(0.38f, 0.38f, dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return OooOO0o;
    }

    public static float OooOooO(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(629162431);
        float OooOO0o = OooOO0o(1.0f, 0.87f, dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return OooOO0o;
    }

    public static float OooOooo(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1999054879);
        float OooOO0o = OooOO0o(0.74f, 0.6f, dxDJysLV5r);
        dxDJysLV5r.OooOo(false);
        return OooOO0o;
    }

    public static final boolean Oooo(String str) {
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
        String obj = str.subSequence(i, length + 1).toString();
        return !TextUtils.isEmpty(obj) && new Regex("[a-zA-Z0-9-_ ]*").matches(obj);
    }

    public static final void Oooo0(DxDJysLV5r dxDJysLV5r) {
        FocusStateImpl focusStateImpl;
        switch (oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7[dxDJysLV5r.OooO().ordinal()]) {
            case 1:
            case 5:
            case 6:
                focusStateImpl = FocusStateImpl.Active;
                break;
            case 2:
                focusStateImpl = FocusStateImpl.Captured;
                break;
            case 3:
            case 4:
                throw new IllegalStateException("Granting focus to a deactivated node.".toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
        dxDJysLV5r.OooOo00(focusStateImpl);
    }

    public static final String Oooo000(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case 99640:
                return !lowerCase.equals("doc") ? "application/pdf" : "application/msword";
            case 110834:
                boolean equals = lowerCase.equals(PdfSchema.DEFAULT_XPATH_ID);
                return "application/pdf";
            case 111220:
                return !lowerCase.equals("ppt") ? "application/pdf" : "application/vnd.ms-powerpoint";
            case 115312:
                return !lowerCase.equals("txt") ? "application/pdf" : "text/plain";
            case 118783:
                return !lowerCase.equals("xls") ? "application/pdf" : "application/vnd.ms-excel";
            case 3088960:
                return !lowerCase.equals("docx") ? "application/pdf" : "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case 3447940:
                return !lowerCase.equals("pptx") ? "application/pdf" : "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case 3682393:
                return !lowerCase.equals("xlsx") ? "application/pdf" : "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            default:
                return "application/pdf";
        }
    }

    public static final KSerializer Oooo00O(KSerializer kSerializer) {
        C8255OooO0o0.OooOOO0(kSerializer, "<this>");
        return kSerializer.getDescriptor().Wja3o2vx62() ? kSerializer : new oOOO0O0O.oO0ooO00.o000oOoO(kSerializer);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0074  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.String Oooo00o(android.content.Context r6, android.net.Uri r7) {
        /*
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "uri"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            boolean r0 = android.provider.DocumentsContract.isDocumentUri(r6, r7)
            r1 = 0
            if (r0 == 0) goto L_0x0141
            java.lang.String r0 = r7.getAuthority()
            java.lang.String r2 = "com.android.externalstorage.documents"
            boolean r0 = r2.equals(r0)
            java.lang.String r2 = ":"
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x008f
            java.lang.String r6 = android.provider.DocumentsContract.getDocumentId(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)
            kotlin.text.Regex r7 = new kotlin.text.Regex
            r7.<init>((java.lang.String) r2)
            java.util.List r6 = r7.split(r6, r4)
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L_0x005e
            int r7 = r6.size()
            java.util.ListIterator r7 = r6.listIterator(r7)
        L_0x003f:
            boolean r0 = r7.hasPrevious()
            if (r0 == 0) goto L_0x005e
            java.lang.Object r0 = r7.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0052
            goto L_0x003f
        L_0x0052:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            int r7 = r7.nextIndex()
            int r7 = r7 + r3
            java.util.List r6 = oOOO0O0O.oO0oO0.OooOO0.o0000o(r6, r7)
            goto L_0x0060
        L_0x005e:
            kotlin.collections.EmptyList r6 = kotlin.collections.EmptyList.INSTANCE
        L_0x0060:
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String[] r7 = new java.lang.String[r4]
            java.lang.Object[] r6 = r6.toArray(r7)
            java.lang.String[] r6 = (java.lang.String[]) r6
            r7 = r6[r4]
            java.lang.String r0 = "primary"
            boolean r7 = r0.equalsIgnoreCase(r7)
            if (r7 == 0) goto L_0x0163
            java.io.File r7 = android.os.Environment.getExternalStorageDirectory()
            r6 = r6[r3]
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            java.lang.String r7 = "/"
            r0.append(r7)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
        L_0x008f:
            java.lang.String r0 = r7.getAuthority()
            java.lang.String r5 = "com.android.providers.downloads.documents"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x00ba
            java.lang.String r7 = android.provider.DocumentsContract.getDocumentId(r7)
            java.lang.String r0 = "content://downloads/public_downloads"
            android.net.Uri r0 = android.net.Uri.parse(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
            long r2 = java.lang.Long.parseLong(r7)
            android.net.Uri r7 = android.content.ContentUris.withAppendedId(r0, r2)
            java.lang.String r0 = "withAppendedId(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r7, r0)
            java.lang.String r6 = OooOoOO(r6, r7, r1, r1)
            return r6
        L_0x00ba:
            java.lang.String r0 = r7.getAuthority()
            java.lang.String r5 = "com.android.providers.media.documents"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x0163
            java.lang.String r7 = android.provider.DocumentsContract.getDocumentId(r7)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            r0.<init>((java.lang.String) r2)
            java.util.List r7 = r0.split(r7, r4)
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L_0x0103
            int r0 = r7.size()
            java.util.ListIterator r0 = r7.listIterator(r0)
        L_0x00e4:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L_0x0103
            java.lang.Object r2 = r0.previous()
            java.lang.String r2 = (java.lang.String) r2
            int r2 = r2.length()
            if (r2 != 0) goto L_0x00f7
            goto L_0x00e4
        L_0x00f7:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            int r0 = r0.nextIndex()
            int r0 = r0 + r3
            java.util.List r7 = oOOO0O0O.oO0oO0.OooOO0.o0000o(r7, r0)
            goto L_0x0105
        L_0x0103:
            kotlin.collections.EmptyList r7 = kotlin.collections.EmptyList.INSTANCE
        L_0x0105:
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.String[] r0 = new java.lang.String[r4]
            java.lang.Object[] r7 = r7.toArray(r0)
            java.lang.String[] r7 = (java.lang.String[]) r7
            r0 = r7[r4]
            java.lang.String r2 = "image"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x011c
            android.net.Uri r1 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            goto L_0x0131
        L_0x011c:
            java.lang.String r2 = "video"
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L_0x0127
            android.net.Uri r1 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            goto L_0x0131
        L_0x0127:
            java.lang.String r2 = "audio"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L_0x0131
            android.net.Uri r1 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        L_0x0131:
            r7 = r7[r3]
            java.lang.String[] r7 = new java.lang.String[]{r7}
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            java.lang.String r0 = "_id=?"
            java.lang.String r6 = OooOoOO(r6, r1, r0, r7)
            return r6
        L_0x0141:
            java.lang.String r0 = r7.getScheme()
            java.lang.String r2 = "content"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L_0x0152
            java.lang.String r6 = OooOoOO(r6, r7, r1, r1)
            return r6
        L_0x0152:
            java.lang.String r6 = r7.getScheme()
            java.lang.String r0 = "file"
            boolean r6 = r0.equalsIgnoreCase(r6)
            if (r6 == 0) goto L_0x0163
            java.lang.String r6 = r7.getPath()
            return r6
        L_0x0163:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo00o(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static final BackoffPolicy Oooo0O0(int i) {
        if (i == 0) {
            return BackoffPolicy.EXPONENTIAL;
        }
        if (i == 1) {
            return BackoffPolicy.LINEAR;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Could not convert ", i, " to BackoffPolicy"));
    }

    public static final NetworkType Oooo0OO(int i) {
        if (i == 0) {
            return NetworkType.NOT_REQUIRED;
        }
        if (i == 1) {
            return NetworkType.CONNECTED;
        }
        if (i == 2) {
            return NetworkType.UNMETERED;
        }
        if (i == 3) {
            return NetworkType.NOT_ROAMING;
        }
        if (i == 4) {
            return NetworkType.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i == 5) {
            return NetworkType.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Could not convert ", i, " to NetworkType"));
    }

    public static final WorkInfo$State Oooo0o(int i) {
        if (i == 0) {
            return WorkInfo$State.ENQUEUED;
        }
        if (i == 1) {
            return WorkInfo$State.RUNNING;
        }
        if (i == 2) {
            return WorkInfo$State.SUCCEEDED;
        }
        if (i == 3) {
            return WorkInfo$State.FAILED;
        }
        if (i == 4) {
            return WorkInfo$State.BLOCKED;
        }
        if (i == 5) {
            return WorkInfo$State.CANCELLED;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Could not convert ", i, " to State"));
    }

    public static final OutOfQuotaPolicy Oooo0o0(int i) {
        if (i == 0) {
            return OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i == 1) {
            return OutOfQuotaPolicy.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException(OooOOO0.SJowARcXwM("Could not convert ", i, " to OutOfQuotaPolicy"));
    }

    public static final float[] Oooo0oO(float[] fArr) {
        float[] fArr2 = fArr;
        C8255OooO0o0.OooOOO0(fArr2, "m");
        float f = fArr2[0];
        float f2 = fArr2[3];
        float f3 = fArr2[6];
        float f4 = fArr2[1];
        float f5 = fArr2[4];
        float f6 = fArr2[7];
        float f7 = fArr2[2];
        float f8 = fArr2[5];
        float f9 = fArr2[8];
        float f10 = (f5 * f9) - (f6 * f8);
        float f11 = (f6 * f7) - (f4 * f9);
        float f12 = (f4 * f8) - (f5 * f7);
        float f13 = (f3 * f12) + (f2 * f11) + (f * f10);
        float[] fArr3 = new float[fArr2.length];
        fArr3[0] = f10 / f13;
        fArr3[1] = f11 / f13;
        fArr3[2] = f12 / f13;
        fArr3[3] = ((f3 * f8) - (f2 * f9)) / f13;
        fArr3[4] = ((f9 * f) - (f3 * f7)) / f13;
        fArr3[5] = ((f7 * f2) - (f8 * f)) / f13;
        fArr3[6] = ((f2 * f6) - (f3 * f5)) / f13;
        fArr3[7] = ((f3 * f4) - (f6 * f)) / f13;
        fArr3[8] = ((f * f5) - (f2 * f4)) / f13;
        return fArr3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b1, code lost:
        if (r0.equals("js") == false) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00b3, code lost:
        r0 = new java.io.FileInputStream(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00c0, code lost:
        if (r0.read(new byte[1024]) > 0) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00c2, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00ca, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00ce, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00cf, code lost:
        r0 = new java.io.BufferedReader(new java.io.FileReader(r6));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:?, code lost:
        r6 = new kotlin.jvm.internal.Ref$ObjectRef();
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00df, code lost:
        r5 = r0.readLine();
        r6.element = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00e5, code lost:
        if (r5 == null) goto L_0x00f9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00eb, code lost:
        if (oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(r5, 0) != true) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x00f1, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00f4, code lost:
        if (r2 <= 5) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00f7, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00f9, code lost:
        if (r2 != 0) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00fb, code lost:
        r4 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00fc, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:?, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0101, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0105, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        return OoooOOO(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:?, code lost:
        return r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean Oooo0oo(java.io.File r6) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r6)
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            r1 = 1
            int r2 = r0.length()     // Catch:{ Exception -> 0x0106 }
            if (r2 <= 0) goto L_0x0106
            int r2 = r0.hashCode()     // Catch:{ Exception -> 0x0106 }
            r3 = 0
            r4 = 0
            switch(r2) {
                case 3401: goto L_0x00ab;
                case 98819: goto L_0x00a2;
                case 99640: goto L_0x0093;
                case 103649: goto L_0x008a;
                case 110834: goto L_0x007b;
                case 111220: goto L_0x0072;
                case 115312: goto L_0x0069;
                case 118783: goto L_0x0060;
                case 118807: goto L_0x0057;
                case 3088960: goto L_0x004e;
                case 3213227: goto L_0x0044;
                case 3271912: goto L_0x003a;
                case 3447940: goto L_0x0030;
                case 3682393: goto L_0x0026;
                default: goto L_0x0024;
            }     // Catch:{ Exception -> 0x0106 }
        L_0x0024:
            goto L_0x00b3
        L_0x0026:
            java.lang.String r2 = "xlsx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x0030:
            java.lang.String r2 = "pptx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x003a:
            java.lang.String r2 = "json"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x0044:
            java.lang.String r2 = "html"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x004e:
            java.lang.String r2 = "docx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x0057:
            java.lang.String r2 = "xml"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x0060:
            java.lang.String r2 = "xls"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 == 0) goto L_0x00b3
            goto L_0x009c
        L_0x0069:
            java.lang.String r2 = "txt"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x0072:
            java.lang.String r2 = "ppt"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x007b:
            java.lang.String r2 = "pdf"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x0084
            goto L_0x00b3
        L_0x0084:
            boolean r1 = OoooO(r6)     // Catch:{ Exception -> 0x0106 }
            goto L_0x0106
        L_0x008a:
            java.lang.String r2 = "htm"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x0093:
            java.lang.String r2 = "doc"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x009c:
            boolean r1 = OoooOOO(r6)     // Catch:{ Exception -> 0x0106 }
            goto L_0x0106
        L_0x00a2:
            java.lang.String r2 = "css"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
            goto L_0x00b3
        L_0x00ab:
            java.lang.String r2 = "js"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0106 }
            if (r0 != 0) goto L_0x00cf
        L_0x00b3:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0106 }
            r0.<init>(r6)     // Catch:{ Exception -> 0x0106 }
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]     // Catch:{ all -> 0x00c8 }
            int r6 = r0.read(r6)     // Catch:{ all -> 0x00c8 }
            if (r6 > 0) goto L_0x00c3
            r4 = r1
        L_0x00c3:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)     // Catch:{ Exception -> 0x0106 }
        L_0x00c6:
            r1 = r4
            goto L_0x0106
        L_0x00c8:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x00ca }
        L_0x00ca:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6)     // Catch:{ Exception -> 0x0106 }
            throw r2     // Catch:{ Exception -> 0x0106 }
        L_0x00cf:
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0106 }
            java.io.FileReader r2 = new java.io.FileReader     // Catch:{ Exception -> 0x0106 }
            r2.<init>(r6)     // Catch:{ Exception -> 0x0106 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0106 }
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ all -> 0x00f7 }
            r6.<init>()     // Catch:{ all -> 0x00f7 }
            r2 = r4
        L_0x00df:
            java.lang.String r5 = r0.readLine()     // Catch:{ all -> 0x00f7 }
            r6.element = r5     // Catch:{ all -> 0x00f7 }
            if (r5 == 0) goto L_0x00f9
            boolean r5 = oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(r5, r4)     // Catch:{ all -> 0x00f7 }
            if (r5 != r1) goto L_0x00f1
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)     // Catch:{ Exception -> 0x0106 }
            goto L_0x0106
        L_0x00f1:
            int r2 = r2 + 1
            r5 = 5
            if (r2 <= r5) goto L_0x00df
            goto L_0x00f9
        L_0x00f7:
            r6 = move-exception
            goto L_0x0100
        L_0x00f9:
            if (r2 != 0) goto L_0x00fc
            r4 = r1
        L_0x00fc:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)     // Catch:{ Exception -> 0x0106 }
            goto L_0x00c6
        L_0x0100:
            throw r6     // Catch:{ all -> 0x0101 }
        L_0x0101:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r6)     // Catch:{ Exception -> 0x0106 }
            throw r2     // Catch:{ Exception -> 0x0106 }
        L_0x0106:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo0oo(java.io.File):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0034, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0038, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean OoooO(java.io.File r7) {
        /*
            r0 = 1
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0039 }
            r1.<init>(r7)     // Catch:{ Exception -> 0x0039 }
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch:{ all -> 0x0032 }
            int r2 = r1.read(r7)     // Catch:{ all -> 0x0032 }
            r3 = 0
            if (r2 > 0) goto L_0x0015
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3)     // Catch:{ Exception -> 0x0039 }
            return r0
        L_0x0015:
            java.lang.String r4 = new java.lang.String     // Catch:{ all -> 0x0032 }
            r5 = 5
            int r2 = java.lang.Math.min(r2, r5)     // Catch:{ all -> 0x0032 }
            java.nio.charset.Charset r5 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.eyd3OXAZgV     // Catch:{ all -> 0x0032 }
            r6 = 0
            r4.<init>(r7, r6, r2, r5)     // Catch:{ all -> 0x0032 }
            java.lang.String r7 = "%PDF-"
            boolean r7 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r4, r7, r6)     // Catch:{ all -> 0x0032 }
            if (r7 != 0) goto L_0x002e
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3)     // Catch:{ Exception -> 0x0039 }
            return r0
        L_0x002e:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3)     // Catch:{ Exception -> 0x0039 }
            return r6
        L_0x0032:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x0034 }
        L_0x0034:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r7)     // Catch:{ Exception -> 0x0039 }
            throw r2     // Catch:{ Exception -> 0x0039 }
        L_0x0039:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OoooO(java.io.File):boolean");
    }

    public static boolean OoooO0(Object obj) {
        return (obj instanceof List) && (!(obj instanceof C8271HISPj7KHQ7) || (obj instanceof C8274eyd3OXAZgV));
    }

    public static boolean OoooO00(int i, Object obj) {
        if (!(obj instanceof C8217R7N8DF4OVS)) {
            return false;
        }
        return (obj instanceof C8251OooO0O0 ? ((C8251OooO0O0) obj).getArity() : obj instanceof Function0 ? 0 : obj instanceof Function1 ? 1 : obj instanceof Function2 ? 2 : obj instanceof Function3 ? 3 : obj instanceof Function4 ? 4 : obj instanceof Function5 ? 5 : obj instanceof Function6 ? 6 : obj instanceof Function7 ? 7 : obj instanceof Function8 ? 8 : obj instanceof Function9 ? 9 : obj instanceof Function10 ? 10 : obj instanceof Function11 ? 11 : obj instanceof Function12 ? 12 : obj instanceof Function13 ? 13 : obj instanceof Function14 ? 14 : obj instanceof Function15 ? 15 : obj instanceof Function16 ? 16 : obj instanceof Function17 ? 17 : obj instanceof Function18 ? 18 : obj instanceof Function19 ? 19 : obj instanceof Function20 ? 20 : obj instanceof Function21 ? 21 : obj instanceof Function22 ? 22 : -1) == i;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0020, code lost:
        r3 = r3.activityInfo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean OoooO0O(android.app.Activity r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1)
            r0.setType(r3)
            java.lang.String r3 = "android.intent.category.DEFAULT"
            r0.addCategory(r3)
            android.content.pm.PackageManager r3 = r2.getPackageManager()
            r1 = 65536(0x10000, float:9.18355E-41)
            android.content.pm.ResolveInfo r3 = r3.resolveActivity(r0, r1)
            if (r3 == 0) goto L_0x0027
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            if (r3 == 0) goto L_0x0027
            java.lang.String r3 = r3.packageName
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            java.lang.String r2 = r2.getPackageName()
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OoooO0O(android.app.Activity, java.lang.String):boolean");
    }

    public static final boolean OoooOO0(File file) {
        String absolutePath = file.getAbsolutePath();
        C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
        String lowerCase = absolutePath.toLowerCase(Locale.ROOT);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return C8337OooOOo0.o00O0O(lowerCase, ".pdf", false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x004f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0053, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean OoooOOO(java.io.File r5) {
        /*
            r0 = 8
            java.lang.String r1 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r5)
            java.lang.String r2 = "x"
            r3 = 0
            boolean r1 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00O0O(r1, r2, r3)
            r2 = 0
            r4 = 1
            if (r1 == 0) goto L_0x002d
            java.util.zip.ZipFile r0 = new java.util.zip.ZipFile     // Catch:{ Exception | ZipException -> 0x002a }
            r0.<init>(r5)     // Catch:{ Exception | ZipException -> 0x002a }
            java.util.Enumeration r5 = r0.entries()     // Catch:{ all -> 0x0023 }
            boolean r5 = r5.hasMoreElements()     // Catch:{ all -> 0x0023 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)     // Catch:{ Exception | ZipException -> 0x002a }
            r3 = r5
            goto L_0x002a
        L_0x0023:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0025 }
        L_0x0025:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r5)     // Catch:{ Exception | ZipException -> 0x002a }
            throw r1     // Catch:{ Exception | ZipException -> 0x002a }
        L_0x002a:
            r5 = r3 ^ 1
            return r5
        L_0x002d:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0054 }
            r1.<init>(r5)     // Catch:{ Exception -> 0x0054 }
            byte[] r5 = new byte[r0]     // Catch:{ all -> 0x004d }
            int r3 = r1.read(r5)     // Catch:{ all -> 0x004d }
            if (r3 >= r0) goto L_0x003e
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r2)     // Catch:{ Exception -> 0x0054 }
            return r4
        L_0x003e:
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x004d }
            r0 = {-48, -49, 17, -32, -95, -79, 26, -31} // fill-array     // Catch:{ all -> 0x004d }
            boolean r5 = java.util.Arrays.equals(r5, r0)     // Catch:{ all -> 0x004d }
            r5 = r5 ^ r4
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r2)     // Catch:{ Exception -> 0x0054 }
            r4 = r5
            goto L_0x0054
        L_0x004d:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x004f }
        L_0x004f:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5)     // Catch:{ Exception -> 0x0054 }
            throw r0     // Catch:{ Exception -> 0x0054 }
        L_0x0054:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OoooOOO(java.io.File):boolean");
    }

    public static String OoooOOo(String str, String str2, C10032HISPj7KHQ7 hISPj7KHQ7) {
        StringBuffer stringBuffer = new StringBuffer();
        String Wja3o2vx62 = oOOO0O0O.oOOO00oO.OooO00o.Wja3o2vx62();
        byte[] encoded = hISPj7KHQ7 instanceof C10055OooOoO ? ((C10055OooOoO) hISPj7KHQ7).getEncoded() : hISPj7KHQ7 instanceof C10043OooOO0O ? ((C10043OooOO0O) hISPj7KHQ7).getEncoded() : hISPj7KHQ7 instanceof oOOO0O0O.ooooOOo0.OooOo ? ((oOOO0O0O.ooooOOo0.OooOo) hISPj7KHQ7).getEncoded() : ((C10033OooO) hISPj7KHQ7).getEncoded();
        stringBuffer.append(str2);
        stringBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        stringBuffer.append(str);
        stringBuffer.append(" [");
        stringBuffer.append(new C9190BsUTWEAMAI(encoded).toString());
        stringBuffer.append(d9.i.e);
        stringBuffer.append(Wja3o2vx62);
        stringBuffer.append("    public data: ");
        stringBuffer.append(C9200eyd3OXAZgV.BsUTWEAMAI(0, encoded.length, encoded));
        stringBuffer.append(Wja3o2vx62);
        return stringBuffer.toString();
    }

    public static final float[] OoooOo0(float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        C8255OooO0o0.OooOOO0(fArr3, "lhs");
        C8255OooO0o0.OooOOO0(fArr4, "rhs");
        float f = fArr3[0];
        float f2 = fArr4[0];
        float f3 = fArr3[3];
        float f4 = fArr4[1];
        float f5 = fArr3[6];
        float f6 = fArr4[2];
        float f7 = f5 * f6;
        float f8 = f7 + (f3 * f4) + (f * f2);
        float f9 = fArr3[1];
        float f10 = fArr3[4];
        float f11 = fArr3[7];
        float f12 = f11 * f6;
        float f13 = f12 + (f10 * f4) + (f9 * f2);
        float f14 = fArr3[2];
        float f15 = fArr3[5];
        float f16 = fArr3[8];
        float f17 = f6 * f16;
        float f18 = f17 + (f4 * f15) + (f2 * f14);
        float f19 = fArr4[3];
        float f20 = fArr4[4];
        float f21 = fArr4[5];
        float f22 = (f5 * f21) + (f3 * f20) + (f * f19);
        float f23 = (f10 * f20) + (f9 * f19);
        float f24 = f21 * f16;
        float f25 = f24 + (f20 * f15) + (f19 * f14);
        float f26 = fArr4[6];
        float f27 = fArr4[7];
        float f28 = fArr4[8];
        float f29 = f5 * f28;
        float f30 = f11 * f28;
        float f31 = f16 * f28;
        return new float[]{f8, f13, f18, f22, (f11 * f21) + f23, f25, f29 + (f3 * f27) + (f * f26), f30 + (f10 * f27) + (f9 * f26), f31 + (f15 * f27) + (f14 * f26)};
    }

    public static final float[] OoooOoO(float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr2;
        C8255OooO0o0.OooOOO0(fArr3, "rhs");
        float f = fArr[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = fArr3[1] * f3;
        float f5 = fArr[2];
        return new float[]{f2, f4, fArr3[2] * f5, fArr3[3] * f, fArr3[4] * f3, fArr3[5] * f5, f * fArr3[6], f3 * fArr3[7], f5 * fArr3[8]};
    }

    public static final void OoooOoo(float[] fArr, float[] fArr2) {
        C8255OooO0o0.OooOOO0(fArr, "lhs");
        C8255OooO0o0.OooOOO0(fArr2, "rhs");
        float f = fArr2[0];
        float f2 = fArr2[1];
        float f3 = fArr2[2];
        fArr2[0] = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        fArr2[1] = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f4 = fArr[2] * f;
        fArr2[2] = (fArr[8] * f3) + (fArr[5] * f2) + f4;
    }

    public static final int Ooooo00(NetworkType networkType) {
        C8255OooO0o0.OooOOO0(networkType, "networkType");
        int i = C2903OooOO0O.eyd3OXAZgV[networkType.ordinal()];
        if (i == 1) {
            return 0;
        }
        int i2 = 2;
        if (i == 2) {
            return 1;
        }
        if (i != 3) {
            i2 = 4;
            if (i == 4) {
                return 3;
            }
            if (i != 5) {
                if (Build.VERSION.SDK_INT >= 30 && networkType == NetworkType.TEMPORARILY_UNMETERED) {
                    return 5;
                }
                throw new IllegalArgumentException("Could not convert " + networkType + " to int");
            }
        }
        return i2;
    }

    public static String Ooooo0o(Date date) {
        Date date2 = new Date(date.getTime());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(date2);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a9, code lost:
        if (r0.equals("doc") == false) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b5, code lost:
        r0 = new byte[]{80, 75, 3, 4, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00bc, code lost:
        r2 = new java.io.FileOutputStream(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r2.write(r0);
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c6, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, (java.lang.Throwable) null);
        r2 = androidx.core.content.FileProvider.getUriForFile(r7, r7.getPackageName() + ".provider", r3);
        r3 = new android.content.Intent("android.intent.action.VIEW");
        r3.setDataAndType(r2, r1);
        r3.addCategory("android.intent.category.DEFAULT");
        r3.addFlags(268435457);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00fc, code lost:
        if (OoooO0O(r7, r1) != false) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00fe, code lost:
        r0 = OooOo00(r7, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0102, code lost:
        if (r0 == null) goto L_0x0108;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0104, code lost:
        r9.invoke(r8, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0107, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0108, code lost:
        r8 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.HISPj7KHQ7;
        oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(java.lang.Boolean.TRUE, oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(com.pdf.read.view.pdfreader.pdfviewer.editor.R.string.pref_key_is_come_from_default_set, r7));
        r7.startActivity(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x011c, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0120, code lost:
        throw r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooooO0(android.app.Activity r7, java.lang.String r8, kotlin.jvm.functions.Function2 r9) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "fileType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r8.toLowerCase(r0)
            java.lang.String r1 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            java.lang.String r1 = Oooo000(r0)
            java.lang.String r2 = "pdf_reader_demo."
            java.lang.String r2 = r2.concat(r0)
            java.io.File r3 = new java.io.File
            java.io.File r4 = new java.io.File
            java.io.File r5 = r7.getCacheDir()
            java.lang.String r6 = "shared_documents"
            r4.<init>(r5, r6)
            boolean r5 = r4.exists()
            if (r5 != 0) goto L_0x0035
            r4.mkdirs()
        L_0x0035:
            r3.<init>(r4, r2)
            com.grow.common.utilities.ads.AdModuleController$Companion r2 = com.grow.common.utilities.ads.AdModuleController.Companion     // Catch:{ Exception -> 0x0121 }
            com.grow.common.utilities.ads.AdModuleController r2 = r2.with()     // Catch:{ Exception -> 0x0121 }
            r4 = 1
            r2.setControlOnPreventOpenAdForSystemDialogAndShare(r4)     // Catch:{ Exception -> 0x0121 }
            int r2 = r0.hashCode()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r4 = "%PDF-1.4\n1 0 obj<</Type/Catalog/Pages 2 0 R>>\nendobj\n2 0 obj<</Type/Pages/Kids[3 0 R]/Count 1>>\nendobj\n3 0 obj<</Type/Page/MediaBox[0 0 595 842]/Parent 2 0 R/Resources<<>>>>\nendobj\nxref\n0 4\n0000000000 65535 f\n0000000010 00000 n\n0000000053 00000 n\n0000000102 00000 n\ntrailer<</Size 4/Root 1 0 R>>\nstartxref\n178\n%%EOF"
            java.lang.String r5 = "getBytes(...)"
            switch(r2) {
                case 99640: goto L_0x00a3;
                case 110834: goto L_0x0090;
                case 111220: goto L_0x0087;
                case 115312: goto L_0x0072;
                case 118783: goto L_0x0069;
                case 3088960: goto L_0x0060;
                case 3447940: goto L_0x0057;
                case 3682393: goto L_0x004e;
                default: goto L_0x004d;
            }
        L_0x004d:
            goto L_0x00ab
        L_0x004e:
            java.lang.String r2 = "xlsx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ab
        L_0x0057:
            java.lang.String r2 = "pptx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ab
        L_0x0060:
            java.lang.String r2 = "docx"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ab
        L_0x0069:
            java.lang.String r2 = "xls"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ab
        L_0x0072:
            java.lang.String r2 = "txt"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x007b
            goto L_0x00ab
        L_0x007b:
            java.lang.String r0 = "This is a sample text file."
            java.nio.charset.Charset r2 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x0121 }
            byte[] r0 = r0.getBytes(r2)     // Catch:{ Exception -> 0x0121 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ Exception -> 0x0121 }
            goto L_0x00bc
        L_0x0087:
            java.lang.String r2 = "ppt"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
            goto L_0x00ab
        L_0x0090:
            java.lang.String r2 = "pdf"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x0099
            goto L_0x00ab
        L_0x0099:
            java.nio.charset.Charset r0 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x0121 }
            byte[] r0 = r4.getBytes(r0)     // Catch:{ Exception -> 0x0121 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ Exception -> 0x0121 }
            goto L_0x00bc
        L_0x00a3:
            java.lang.String r2 = "doc"
            boolean r0 = r0.equals(r2)     // Catch:{ Exception -> 0x0121 }
            if (r0 != 0) goto L_0x00b5
        L_0x00ab:
            java.nio.charset.Charset r0 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ Exception -> 0x0121 }
            byte[] r0 = r4.getBytes(r0)     // Catch:{ Exception -> 0x0121 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ Exception -> 0x0121 }
            goto L_0x00bc
        L_0x00b5:
            r0 = 18
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x0121 }
            r0 = {80, 75, 3, 4, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0} // fill-array     // Catch:{ Exception -> 0x0121 }
        L_0x00bc:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0121 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x0121 }
            r2.write(r0)     // Catch:{ all -> 0x011a }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x011a }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)     // Catch:{ Exception -> 0x0121 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0121 }
            r2.<init>()     // Catch:{ Exception -> 0x0121 }
            java.lang.String r4 = r7.getPackageName()     // Catch:{ Exception -> 0x0121 }
            r2.append(r4)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r4 = ".provider"
            r2.append(r4)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0121 }
            android.net.Uri r2 = androidx.core.content.FileProvider.getUriForFile(r7, r2, r3)     // Catch:{ Exception -> 0x0121 }
            android.content.Intent r3 = new android.content.Intent     // Catch:{ Exception -> 0x0121 }
            java.lang.String r4 = "android.intent.action.VIEW"
            r3.<init>(r4)     // Catch:{ Exception -> 0x0121 }
            r3.setDataAndType(r2, r1)     // Catch:{ Exception -> 0x0121 }
            java.lang.String r2 = "android.intent.category.DEFAULT"
            r3.addCategory(r2)     // Catch:{ Exception -> 0x0121 }
            r2 = 268435457(0x10000001, float:2.5243552E-29)
            r3.addFlags(r2)     // Catch:{ Exception -> 0x0121 }
            boolean r2 = OoooO0O(r7, r1)     // Catch:{ Exception -> 0x0121 }
            if (r2 != 0) goto L_0x0102
            java.lang.String r0 = OooOo00(r7, r1)     // Catch:{ Exception -> 0x0121 }
        L_0x0102:
            if (r0 == 0) goto L_0x0108
            r9.invoke(r8, r0)     // Catch:{ Exception -> 0x0121 }
            return
        L_0x0108:
            int r8 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0121 }
            r8 = 2131953001(0x7f130569, float:1.954246E38)
            java.lang.String r8 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r8, r7)     // Catch:{ Exception -> 0x0121 }
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x0121 }
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r9, r8)     // Catch:{ Exception -> 0x0121 }
            r7.startActivity(r3)     // Catch:{ Exception -> 0x0121 }
            goto L_0x0126
        L_0x011a:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x011c }
        L_0x011c:
            r9 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r8)     // Catch:{ Exception -> 0x0121 }
            throw r9     // Catch:{ Exception -> 0x0121 }
        L_0x0121:
            java.lang.String r8 = "Please try again later"
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooOOo(r7, r8)
        L_0x0126:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.OooooO0(android.app.Activity, java.lang.String, kotlin.jvm.functions.Function2):void");
    }

    public static final C9963R7N8DF4OVS OooooOO(C9967eyd3OXAZgV eyd3oxazgv, C9967eyd3OXAZgV eyd3oxazgv2) {
        return new C9963R7N8DF4OVS(oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(eyd3oxazgv, eyd3oxazgv2));
    }

    public static oOOO0O0O.o000000o.OooO0O0 OooooOo(oOOO0O0O.o0000OO.OooO00o oooO00o, float f, float f2, int i) {
        if ((i & 2) != 0) {
            f = C1482DxDJysLV5r.Unspecified;
        }
        if ((i & 4) != 0) {
            f2 = C1482DxDJysLV5r.Unspecified;
        }
        C8255OooO0o0.OooOOO0(oooO00o, "alignmentLine");
        return new androidx.compose.foundation.layout.HISPj7KHQ7(oooO00o, f, f2, C0348OooO0Oo.eyd3OXAZgV() ? new AlignmentLineKt$paddingFrom4j6BHR0$$inlined$debugInspectorInfo$1(oooO00o, f, f2) : C0348OooO0Oo.HISPj7KHQ7());
    }

    public static final long Oooooo(C7745cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
        if (cwbn6pumkk.OooOoOO() - cwbn6pumkk.Oooo00O() > 8) {
            int Oooo00O = cwbn6pumkk.Oooo00O();
            cwbn6pumkk.o000000(Oooo00O + 8);
            return cwbn6pumkk.Oooo000().getLong(Oooo00O);
        }
        C7750eyd3OXAZgV o00ooo = cwbn6pumkk.o00ooo(8);
        if (o00ooo != null) {
            ByteBuffer SJowARcXwM = o00ooo.SJowARcXwM();
            int OyIbF7L6XB = o00ooo.OyIbF7L6XB();
            if (o00ooo.OooO0O0() - OyIbF7L6XB >= 8) {
                long j = SJowARcXwM.getLong(OyIbF7L6XB);
                o00ooo.eyd3OXAZgV(8);
                C7747DxDJysLV5r.HISPj7KHQ7(cwbn6pumkk, o00ooo);
                return j;
            }
            throw new EOFException("Not enough bytes to read a long integer of size 8.");
        }
        C9591OooOO0o.OooOooO(8);
        throw null;
    }

    public static final int Oooooo0(C7745cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
        if (cwbn6pumkk.OooOoOO() - cwbn6pumkk.Oooo00O() > 4) {
            int Oooo00O = cwbn6pumkk.Oooo00O();
            cwbn6pumkk.o000000(Oooo00O + 4);
            return cwbn6pumkk.Oooo000().getInt(Oooo00O);
        }
        C7750eyd3OXAZgV o00ooo = cwbn6pumkk.o00ooo(4);
        if (o00ooo != null) {
            ByteBuffer SJowARcXwM = o00ooo.SJowARcXwM();
            int OyIbF7L6XB = o00ooo.OyIbF7L6XB();
            if (o00ooo.OooO0O0() - OyIbF7L6XB >= 4) {
                int i = SJowARcXwM.getInt(OyIbF7L6XB);
                o00ooo.eyd3OXAZgV(4);
                C7747DxDJysLV5r.HISPj7KHQ7(cwbn6pumkk, o00ooo);
                return i;
            }
            throw new EOFException("Not enough bytes to read a regular integer of size 4.");
        }
        C9591OooOO0o.OooOooO(4);
        throw null;
    }

    public static final short OoooooO(C7745cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "<this>");
        if (cwbn6pumkk.OooOoOO() - cwbn6pumkk.Oooo00O() > 2) {
            int Oooo00O = cwbn6pumkk.Oooo00O();
            cwbn6pumkk.o000000(Oooo00O + 2);
            return cwbn6pumkk.Oooo000().getShort(Oooo00O);
        }
        C7750eyd3OXAZgV o00ooo = cwbn6pumkk.o00ooo(2);
        if (o00ooo != null) {
            ByteBuffer SJowARcXwM = o00ooo.SJowARcXwM();
            int OyIbF7L6XB = o00ooo.OyIbF7L6XB();
            if (o00ooo.OooO0O0() - OyIbF7L6XB >= 2) {
                short s = SJowARcXwM.getShort(OyIbF7L6XB);
                o00ooo.eyd3OXAZgV(2);
                C7747DxDJysLV5r.HISPj7KHQ7(cwbn6pumkk, o00ooo);
                return s;
            }
            throw new EOFException("Not enough bytes to read a short integer of size 2.");
        }
        C9591OooOO0o.OooOooO(2);
        throw null;
    }

    public static final String Ooooooo(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        C8255OooO0o0.OooOO0o(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static Collection OyIbF7L6XB(Object obj) {
        if (!(obj instanceof C8271HISPj7KHQ7) || (obj instanceof C8273Wja3o2vx62)) {
            try {
                return (Collection) obj;
            } catch (ClassCastException e) {
                C8255OooO0o0.o000oOoO(e, C8259OooOO0O.class.getName());
                throw e;
            }
        } else {
            o00oO0O(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
    }

    public static final oOOO0O0O.o00000OO.DxDJysLV5r R7N8DF4OVS(C1491Wja3o2vx62 wja3o2vx62, int i, C1385OooOOOo oooOOOo, oOOO0O0O.o0000o0O.OooOO0O oooOO0O, boolean z, int i2) {
        oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r;
        if (oooOO0O != null) {
            ((C1303OooOO0o) oooOOOo.HISPj7KHQ7()).getClass();
            dxDJysLV5r = oooOO0O.DxDJysLV5r(i);
        } else {
            dxDJysLV5r = oOOO0O0O.o00000OO.DxDJysLV5r.Zero;
        }
        int OooOo00 = wja3o2vx62.OooOo00(C2061OooO0Oo.HISPj7KHQ7());
        return oOOO0O0O.o00000OO.DxDJysLV5r.eyd3OXAZgV(dxDJysLV5r, z ? (((float) i2) - dxDJysLV5r.OyIbF7L6XB()) - ((float) OooOo00) : dxDJysLV5r.OyIbF7L6XB(), z ? ((float) i2) - dxDJysLV5r.OyIbF7L6XB() : ((float) OooOo00) + dxDJysLV5r.OyIbF7L6XB());
    }

    public static C1125DxDJysLV5r SJowARcXwM(C1125DxDJysLV5r dxDJysLV5r, C1127OooO0Oo oooO0Oo) {
        C1132Wja3o2vx62 HISPj7KHQ7 = C1132Wja3o2vx62.Bradford;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        C8255OooO0o0.OooOOO0(oooO0Oo, "whitePoint");
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "adaptation");
        if (!C1134eyd3OXAZgV.DxDJysLV5r(dxDJysLV5r.R7N8DF4OVS(), C1134eyd3OXAZgV.Rgb)) {
            return dxDJysLV5r;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) dxDJysLV5r;
        if (OooOO0(wja3o2vx62.OooO(), oooO0Oo)) {
            return dxDJysLV5r;
        }
        return new Wja3o2vx62(wja3o2vx62, OoooOo0(OooO0oO(HISPj7KHQ7.Wja3o2vx62(), wja3o2vx62.OooO().eyd3OXAZgV(), oooO0Oo.eyd3OXAZgV()), wja3o2vx62.OooO0oo()), oooO0Oo);
    }

    public static final OyIbF7L6XB Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 hISPj7KHQ7, OooOOOO oooOOOO, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB, boolean z, Boolean bool, int i, int i2, int i3, boolean z2, boolean z3) {
        C6961OooO0oo oooO0oo;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "ad");
        C8255OooO0o0.OooOOO0(oooOOOO, "externalLinkHandler");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI bsUTWEAMAI = r3;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI bsUTWEAMAI2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI(hISPj7KHQ72.HISPj7KHQ7, z, bool, i, z2, z3, context, oyIbF7L6XB, oooOOOO);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooOO0 oooOO0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooOO0(bsUTWEAMAI);
        OooO oooO = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.Wja3o2vx62 wja3o2vx62 = hISPj7KHQ72.Wja3o2vx62;
        if (wja3o2vx62 != null) {
            oooO0oo = new C6961OooO0oo(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS(wja3o2vx62, i2 < 0 ? 0 : i2, context, oyIbF7L6XB, oooOOOO, z));
        } else {
            oooO0oo = null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OyIbF7L6XB oyIbF7L6XB2 = hISPj7KHQ72.HISPj7KHQ7;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O oooOO0O = hISPj7KHQ72.BsUTWEAMAI;
        if (oooOO0O != null) {
            oooO = new OooO(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7(oooOO0O, oyIbF7L6XB2.cWbN6pumKk, i3 < 0 ? 0 : i3, context, oyIbF7L6XB, oooOOOO));
        }
        return new OyIbF7L6XB(C8179OooO0oO.o00o0O(new C6962OooOO0o[]{oooOO0, oooO0oo, oooO}), new com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI(hISPj7KHQ72.eyd3OXAZgV, oyIbF7L6XB2.R7N8DF4OVS.OooO0o0, hISPj7KHQ72.DxDJysLV5r));
    }

    public static final void cWbN6pumKk(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        int i = oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7[dxDJysLV5r.OooO().ordinal()];
        if (i == 3) {
            dxDJysLV5r.OooOo00(FocusStateImpl.Inactive);
        } else if (i == 4) {
            dxDJysLV5r.OooOo00(FocusStateImpl.ActiveParent);
        }
    }

    public static final Object eyd3OXAZgV(kotlinx.coroutines.sync.Wja3o2vx62 wja3o2vx62, Function1 function1, ContinuationImpl continuationImpl) {
        com.moloco.sdk.internal.utils.Wja3o2vx62 wja3o2vx622 = new com.moloco.sdk.internal.utils.Wja3o2vx62(wja3o2vx62);
        return continuationImpl.getContext().get(wja3o2vx622) != null ? function1.invoke(continuationImpl) : kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(new com.moloco.sdk.internal.utils.HISPj7KHQ7(wja3o2vx622), new a$a(wja3o2vx62, function1, (C9872eyd3OXAZgV<? super a$a>) null), continuationImpl);
    }

    public static boolean o000oOoO(byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            return !o000oOoO(bArr, bArr);
        }
        byte b2 = 0;
        for (int i = 0; i != bArr.length; i++) {
            b2 |= bArr[i] ^ bArr2[i];
        }
        return b2 == 0;
    }

    public static final boolean o00O0O(DxDJysLV5r dxDJysLV5r) {
        androidx.compose.ui.node.BsUTWEAMAI o0ooOoO;
        C1208OooOo0O Oooo0oo;
        R7N8DF4OVS OooOOOo = dxDJysLV5r.OooOOOo();
        if (OooOOOo != null && (o0ooOoO = OooOOOo.o0ooOoO()) != null && (Oooo0oo = o0ooOoO.Oooo0oo()) != null) {
            return Oooo0oo.requestFocus();
        }
        throw new IllegalStateException("Owner not initialized.".toString());
    }

    public static final void o00Oo0(Context context, List list, List list2, Function1 function1) {
        String[] strArr;
        C8255OooO0o0.OooOOO0(function1, "onComplete");
        if (context != null) {
            if (list2 != null) {
                Iterable<String> iterable = list2;
                ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(iterable, 10));
                for (String add : iterable) {
                    arrayList.add(add);
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            } else {
                strArr = null;
            }
            Iterable<File> iterable2 = list;
            ArrayList arrayList2 = new ArrayList(C8181OooOO0o.o0ooOO0(iterable2, 10));
            for (File absolutePath : iterable2) {
                arrayList2.add(absolutePath.getAbsolutePath());
            }
            MediaScannerConnection.scanFile(context, (String[]) arrayList2.toArray(new String[0]), strArr, new C7242DxDJysLV5r(1, context, function1));
        }
    }

    public static final void o00Ooo(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        oOOO0O0O.o00000O.DxDJysLV5r OooO0Oo = dxDJysLV5r.OooO0Oo();
        if (OooO0Oo != null) {
            OooO0Oo.OooO0Oo();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0061, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0062, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0065, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final byte[] o00o0O(java.util.Set r4) {
        /*
            java.lang.String r0 = "triggers"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x000f
            r4 = 0
            byte[] r4 = new byte[r4]
            return r4
        L_0x000f:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch:{ all -> 0x0058 }
            r1.<init>(r0)     // Catch:{ all -> 0x0058 }
            int r2 = r4.size()     // Catch:{ all -> 0x0043 }
            r1.writeInt(r2)     // Catch:{ all -> 0x0043 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x0043 }
        L_0x0024:
            boolean r2 = r4.hasNext()     // Catch:{ all -> 0x0043 }
            if (r2 == 0) goto L_0x0045
            java.lang.Object r2 = r4.next()     // Catch:{ all -> 0x0043 }
            oOOO0O0O.o00o0Oo0.DxDJysLV5r r2 = (oOOO0O0O.o00o0Oo0.C2820DxDJysLV5r) r2     // Catch:{ all -> 0x0043 }
            android.net.Uri r3 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x0043 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0043 }
            r1.writeUTF(r3)     // Catch:{ all -> 0x0043 }
            boolean r2 = r2.Wja3o2vx62()     // Catch:{ all -> 0x0043 }
            r1.writeBoolean(r2)     // Catch:{ all -> 0x0043 }
            goto L_0x0024
        L_0x0043:
            r4 = move-exception
            goto L_0x005a
        L_0x0045:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0043 }
            r4 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r4)     // Catch:{ all -> 0x0058 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r4)
            byte[] r4 = r0.toByteArray()
            java.lang.String r0 = "outputStream.toByteArray()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r0)
            return r4
        L_0x0058:
            r4 = move-exception
            goto L_0x0060
        L_0x005a:
            throw r4     // Catch:{ all -> 0x005b }
        L_0x005b:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r4)     // Catch:{ all -> 0x0058 }
            throw r2     // Catch:{ all -> 0x0058 }
        L_0x0060:
            throw r4     // Catch:{ all -> 0x0061 }
        L_0x0061:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.o00o0O(java.util.Set):byte[]");
    }

    public static void o00oO0O(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(C0810OooO0o.OooO0oo(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        C8255OooO0o0.o000oOoO(classCastException, C8259OooOO0O.class.getName());
        throw classCastException;
    }

    public static final C9959OooO00o o00oO0o(C9967eyd3OXAZgV eyd3oxazgv, C9967eyd3OXAZgV eyd3oxazgv2) {
        return new C9959OooO00o(oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(eyd3oxazgv, eyd3oxazgv2));
    }

    public static void o00ooo(View view, C5165SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM.OooOOOo()) {
            float f = 0.0f;
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                int i = C1550OoooOo0.HISPj7KHQ7;
                f += C1545OoooO00.BsUTWEAMAI((View) parent);
            }
            sJowARcXwM.OooOo(f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r0 = r0.o0ooOoO();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void o0OoOo0(androidx.compose.ui.focus.DxDJysLV5r r2) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            androidx.compose.ui.node.R7N8DF4OVS r0 = r2.OooOOOo()
            if (r0 == 0) goto L_0x0016
            androidx.compose.ui.node.BsUTWEAMAI r0 = r0.o0ooOoO()
            if (r0 == 0) goto L_0x0016
            oOOO0O0O.o0000OOo.OooOo0O r0 = r0.Oooo0oo()
            goto L_0x0017
        L_0x0016:
            r0 = 0
        L_0x0017:
            if (r0 != 0) goto L_0x001d
            r2.OooOOoo()
            return
        L_0x001d:
            androidx.compose.ui.focus.FocusStateImpl r0 = r2.OooO()
            int[] r1 = oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7
            int r0 = r0.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L_0x004b;
                case 2: goto L_0x004b;
                case 3: goto L_0x004b;
                case 4: goto L_0x004b;
                case 5: goto L_0x0041;
                case 6: goto L_0x002d;
                default: goto L_0x002c;
            }
        L_0x002c:
            goto L_0x004e
        L_0x002d:
            androidx.compose.ui.focus.DxDJysLV5r r0 = r2.OooOOo0()
            if (r0 == 0) goto L_0x0037
            ooOO(r0, r2)
            goto L_0x004e
        L_0x0037:
            boolean r0 = o00O0O(r2)
            if (r0 == 0) goto L_0x004e
            Oooo0(r2)
            goto L_0x004e
        L_0x0041:
            boolean r0 = OooO0oo(r2)
            if (r0 == 0) goto L_0x004e
            Oooo0(r2)
            goto L_0x004e
        L_0x004b:
            o00Ooo(r2)
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8259OooOO0O.o0OoOo0(androidx.compose.ui.focus.DxDJysLV5r):void");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OooOooO.OooO, oOOO0O0O.OooOooO.Wja3o2vx62] */
    public static oOOO0O0O.OooOooO.OooO o0ooOO0(Context context, C0500cWbN6pumKk cwbn6pumkk) {
        return new C0499Wja3o2vx62(context, cwbn6pumkk);
    }

    public static final int oo000o(WorkInfo$State workInfo$State) {
        C8255OooO0o0.OooOOO0(workInfo$State, "state");
        switch (C2903OooOO0O.HISPj7KHQ7[workInfo$State.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean ooOO(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2) {
        if (dxDJysLV5r.OooO0O0().OyIbF7L6XB(dxDJysLV5r2)) {
            switch (oOOO0O0O.o00000O.OooOO0O.HISPj7KHQ7[dxDJysLV5r.OooO().ordinal()]) {
                case 1:
                    dxDJysLV5r.OooOo00(FocusStateImpl.ActiveParent);
                    dxDJysLV5r.OooOo0(dxDJysLV5r2);
                    Oooo0(dxDJysLV5r2);
                    return true;
                case 2:
                    break;
                case 3:
                    cWbN6pumKk(dxDJysLV5r);
                    boolean ooOO = ooOO(dxDJysLV5r, dxDJysLV5r2);
                    OooOOo(dxDJysLV5r);
                    return ooOO;
                case 4:
                    if (dxDJysLV5r.OooOO0() == null) {
                        dxDJysLV5r.OooOo0(dxDJysLV5r2);
                        Oooo0(dxDJysLV5r2);
                        return true;
                    } else if (OooO0oo(dxDJysLV5r)) {
                        dxDJysLV5r.OooOo0(dxDJysLV5r2);
                        Oooo0(dxDJysLV5r2);
                        return true;
                    }
                    break;
                case 5:
                    if (OooO0oo(dxDJysLV5r)) {
                        dxDJysLV5r.OooOo0(dxDJysLV5r2);
                        Oooo0(dxDJysLV5r2);
                        return true;
                    }
                    break;
                case 6:
                    DxDJysLV5r OooOOo0 = dxDJysLV5r.OooOOo0();
                    if (OooOOo0 == null && o00O0O(dxDJysLV5r)) {
                        dxDJysLV5r.OooOo00(FocusStateImpl.Active);
                        return ooOO(dxDJysLV5r, dxDJysLV5r2);
                    } else if (OooOOo0 != null && ooOO(OooOOo0, dxDJysLV5r)) {
                        return ooOO(dxDJysLV5r, dxDJysLV5r2);
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            return false;
        }
        throw new IllegalStateException("Non child node cannot request focus.".toString());
    }
}
