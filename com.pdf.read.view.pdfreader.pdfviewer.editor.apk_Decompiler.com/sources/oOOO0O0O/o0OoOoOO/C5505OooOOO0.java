package oOOO0O0O.o0OoooOo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.TranslateAnimation;
import android.widget.Toast;
import androidx.compose.foundation.gestures.Orientation;
import androidx.core.content.FileProvider;
import com.artifex.mupdfdemo.MuPDFCore;
import com.facebook.appevents.UserDataStore;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.grow.pdfpro.ui.OpeningDocumentActivity;
import com.inmobi.commons.core.configs.CrashConfig;
import com.ironsource.d9;
import com.itextpdf.xmp.XMPException;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI;
import com.moloco.sdk.internal.publisher.nativead.model.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.nativead.model.OyIbF7L6XB;
import com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.nativead.model.eyd3OXAZgV;
import com.moloco.sdk.service_locator.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import io.ktor.utils.io.core.InsufficientSpaceException;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1122Wja3o2vx62;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2484OooOooO;
import oOOO0O0O.o00OoOO0.C2487Oooo00o;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.o00OoOOo.C2511SJowARcXwM;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6376BsUTWEAMAI;
import oOOO0O0O.o0oOoOOo.C6379OyIbF7L6XB;
import oOOO0O0O.o0oOoOOo.C6380R7N8DF4OVS;
import oOOO0O0O.o0oOoOOo.C6383cWbN6pumKk;
import oOOO0O0O.o0oOoo.C6412SJowARcXwM;
import oOOO0O0O.o0oo00oO.C6472OooO0Oo;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o00000O0;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0ooo0oo.C6840OooO0o;
import oOOO0O0O.o0ooo0oo.C6841OooO0o0;
import oOOO0O0O.o0ooo0oo.C6845SJowARcXwM;
import oOOO0O0O.o0oooO0.C6850HISPj7KHQ7;
import oOOO0O0O.o0oooO00.C6853HISPj7KHQ7;
import oOOO0O0O.o0oooO00.C6854Wja3o2vx62;
import oOOO0O0O.oO00Ooo.C7386Wja3o2vx62;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oOO00OO0.DxDJysLV5r;
import oOOO0O0O.oOo00OOO.C9763eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOooo0o.C3498OooOOO;
import oOOO0O0O.oOooo0o.C3499OooOOO0;

/* renamed from: oOOO0O0O.o0OoooOo.OooOOO0  reason: case insensitive filesystem */
public abstract class C5505OooOOO0 implements Decoder, C8534HISPj7KHQ7, DxDJysLV5r {
    public static final C1122Wja3o2vx62 OooOo(C1087DxDJysLV5r dxDJysLV5r) {
        int i = C1123eyd3OXAZgV.HISPj7KHQ7;
        C1122Wja3o2vx62 wja3o2vx62 = new C1122Wja3o2vx62();
        wja3o2vx62.OooOOOO(new Canvas(OooO0O0.OyIbF7L6XB(dxDJysLV5r)));
        return wja3o2vx62;
    }

    public static final Object OooOoO(BsUTWEAMAI bsUTWEAMAI, C8218SJowARcXwM sJowARcXwM, long j, C9872eyd3OXAZgV eyd3oxazgv) {
        C6861OooOO0o oooOO0o;
        if (bsUTWEAMAI instanceof HISPj7KHQ7) {
            oooOO0o = new C6861OooOO0o(new OyIbF7L6XB((HISPj7KHQ7) bsUTWEAMAI));
        } else if (bsUTWEAMAI instanceof Wja3o2vx62) {
            return OooOooo((Wja3o2vx62) bsUTWEAMAI, (SJowARcXwM) cWbN6pumKk.Wja3o2vx62.getValue(), eyd3oxazgv);
        } else {
            if (bsUTWEAMAI instanceof eyd3OXAZgV) {
                oooOO0o = new C6861OooOO0o(new com.moloco.sdk.internal.publisher.nativead.model.OooO0O0((eyd3OXAZgV) bsUTWEAMAI));
            } else if (bsUTWEAMAI instanceof com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r) {
                return Oooo000((com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r) bsUTWEAMAI, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV) sJowARcXwM.getValue(), j, eyd3oxazgv);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return oooOO0o;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooOoO0(android.content.Context r11, java.util.List r12, long r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            boolean r0 = r15 instanceof com.moloco.sdk.internal.publisher.nativead.parser.c$b
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.moloco.sdk.internal.publisher.nativead.parser.c$b r0 = (com.moloco.sdk.internal.publisher.nativead.parser.c$b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.e = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.nativead.parser.c$b r0 = new com.moloco.sdk.internal.publisher.nativead.parser.c$b
            r0.<init>(r15)
        L_0x0018:
            java.lang.Object r15 = r0.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004c
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            java.lang.Object r11 = r0.f6336b
            java.util.List r11 = (java.util.List) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x00d4
        L_0x002f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0037:
            long r13 = r0.a
            java.lang.Object r11 = r0.c
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.f6336b
            oOOO0O0O.oO0oO00o.SJowARcXwM r12 = (oOOO0O0O.oO0oO00o.C8218SJowARcXwM) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)     // Catch:{ b -> 0x0049 }
            r5 = r11
            r6 = r12
        L_0x0046:
            r7 = r13
            goto L_0x00bc
        L_0x0049:
            r11 = move-exception
            goto L_0x01b0
        L_0x004c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            com.moloco.sdk.internal.publisher.nativead.parser.c$c r15 = new com.moloco.sdk.internal.publisher.nativead.parser.c$c
            r15.<init>(r11)
            oOOO0O0O.oO0oO00o.SJowARcXwM r11 = kotlin.HISPj7KHQ7.Wja3o2vx62(r15)
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x0061:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L_0x0088
            java.lang.Object r2 = r12.next()
            r5 = r2
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r5 = (com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI) r5
            boolean r5 = r5.Wja3o2vx62
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            java.lang.Object r6 = r15.get(r5)
            if (r6 != 0) goto L_0x0082
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r15.put(r5, r6)
        L_0x0082:
            java.util.List r6 = (java.util.List) r6
            r6.add(r2)
            goto L_0x0061
        L_0x0088:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            java.lang.Object r12 = r15.get(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L_0x0094
            kotlin.collections.EmptyList r12 = kotlin.collections.EmptyList.INSTANCE
        L_0x0094:
            r6 = r12
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.Object r12 = r15.get(r12)
            java.util.List r12 = (java.util.List) r12
            if (r12 != 0) goto L_0x00a1
            kotlin.collections.EmptyList r12 = kotlin.collections.EmptyList.INSTANCE
        L_0x00a1:
            com.moloco.sdk.internal.publisher.nativead.parser.c$e r15 = new com.moloco.sdk.internal.publisher.nativead.parser.c$e     // Catch:{ b -> 0x0049 }
            r10 = 0
            r5 = r15
            r7 = r11
            r8 = r13
            r5.<init>(r6, r7, r8, r10)     // Catch:{ b -> 0x0049 }
            r0.f6336b = r11     // Catch:{ b -> 0x0049 }
            r0.c = r12     // Catch:{ b -> 0x0049 }
            r0.a = r13     // Catch:{ b -> 0x0049 }
            r0.e = r4     // Catch:{ b -> 0x0049 }
            java.lang.Object r15 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r15, r0)     // Catch:{ b -> 0x0049 }
            if (r15 != r1) goto L_0x00b9
            return r1
        L_0x00b9:
            r6 = r11
            r5 = r12
            goto L_0x0046
        L_0x00bc:
            r11 = r15
            java.util.List r11 = (java.util.List) r11     // Catch:{ b -> 0x0049 }
            com.moloco.sdk.internal.publisher.nativead.parser.c$d r12 = new com.moloco.sdk.internal.publisher.nativead.parser.c$d
            r9 = 0
            r4 = r12
            r4.<init>(r5, r6, r7, r9)
            r0.f6336b = r11
            r13 = 0
            r0.c = r13
            r0.e = r3
            java.lang.Object r15 = com.moloco.sdk.internal.publisher.C6887OooO0oo.OooOo0O(r12, r0)
            if (r15 != r1) goto L_0x00d4
            return r1
        L_0x00d4:
            java.util.List r15 = (java.util.List) r15
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r11 = oOOO0O0O.oO0oO0.OooOO0.o0000OOo(r15, r11)
            java.util.Iterator r11 = r11.iterator()
        L_0x00f7:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x01a4
            java.lang.Object r12 = r11.next()
            kotlin.Pair r12 = (kotlin.Pair) r12
            java.lang.Object r13 = r12.component1()
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r13 = (com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI) r13
            java.lang.Object r12 = r12.component2()
            com.moloco.sdk.internal.OooOOO0 r12 = (com.moloco.sdk.internal.OooOOO0) r12
            boolean r14 = r12 instanceof com.moloco.sdk.internal.OooOO0O
            if (r14 == 0) goto L_0x0120
            com.moloco.sdk.internal.OooOO0O r12 = (com.moloco.sdk.internal.OooOO0O) r12
            java.lang.Object r12 = r12.HISPj7KHQ7
            kotlin.Pair r14 = new kotlin.Pair
            r14.<init>(r13, r12)
            r5.add(r14)
            goto L_0x00f7
        L_0x0120:
            boolean r13 = r12 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r13 == 0) goto L_0x00f7
            com.moloco.sdk.internal.OooOO0o r12 = (com.moloco.sdk.internal.C6861OooOO0o) r12
            java.lang.Object r12 = r12.HISPj7KHQ7
            com.moloco.sdk.internal.publisher.nativead.model.OooO0Oo r12 = (com.moloco.sdk.internal.publisher.nativead.model.C6896OooO0Oo) r12
            boolean r13 = r12 instanceof com.moloco.sdk.internal.publisher.nativead.model.OyIbF7L6XB
            if (r13 == 0) goto L_0x0148
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r13 = r12.HISPj7KHQ7
            int r13 = r13.HISPj7KHQ7
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r14, r12)
            java.lang.Object r12 = r13.getFirst()
            java.lang.Object r13 = r13.getSecond()
            r1.put(r12, r13)
            goto L_0x00f7
        L_0x0148:
            boolean r13 = r12 instanceof com.moloco.sdk.internal.publisher.nativead.model.OooO00o
            if (r13 == 0) goto L_0x0166
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r13 = r12.HISPj7KHQ7
            int r13 = r13.HISPj7KHQ7
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r14, r12)
            java.lang.Object r12 = r13.getFirst()
            java.lang.Object r13 = r13.getSecond()
            r2.put(r12, r13)
            goto L_0x00f7
        L_0x0166:
            boolean r13 = r12 instanceof com.moloco.sdk.internal.publisher.nativead.model.OooO0O0
            if (r13 == 0) goto L_0x0185
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r13 = r12.HISPj7KHQ7
            int r13 = r13.HISPj7KHQ7
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r14, r12)
            java.lang.Object r12 = r13.getFirst()
            java.lang.Object r13 = r13.getSecond()
            r3.put(r12, r13)
            goto L_0x00f7
        L_0x0185:
            boolean r13 = r12 instanceof com.moloco.sdk.internal.publisher.nativead.model.OooO0OO
            if (r13 == 0) goto L_0x00f7
            com.moloco.sdk.internal.publisher.nativead.model.BsUTWEAMAI r13 = r12.HISPj7KHQ7
            int r13 = r13.HISPj7KHQ7
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r14, r12)
            java.lang.Object r12 = r13.getFirst()
            java.lang.Object r13 = r13.getSecond()
            r4.put(r12, r13)
            goto L_0x00f7
        L_0x01a4:
            com.moloco.sdk.internal.OooOO0o r11 = new com.moloco.sdk.internal.OooOO0o
            com.moloco.sdk.internal.publisher.nativead.model.OooO0o0 r12 = new com.moloco.sdk.internal.publisher.nativead.model.OooO0o0
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r11.<init>(r12)
            return r11
        L_0x01b0:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r2 = "Failed to prepare required assets"
            r4 = 0
            java.lang.String r1 = "PrepareNativeAssets"
            r5 = 8
            r6 = 0
            r3 = r11
            com.moloco.sdk.internal.MolocoLogger.error$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.OooOO0O r12 = new com.moloco.sdk.internal.OooOO0O
            r12.<init>(r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOoO0(android.content.Context, java.util.List, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v18, resolved type: oOOO0O0O.o0OO0o0o.Wja3o2vx62} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r53v0, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v0, resolved type: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v0, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r57v0, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r57v1, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r57v2, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v1, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v2, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v1, resolved type: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r54v2, resolved type: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r53v1, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r53v2, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v23, resolved type: oOOO0O0O.o0OO0o0.cWbN6pumKk} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v2, resolved type: java.util.ArrayList} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OO0o0.C3975HISPj7KHQ7 OooOoOO(org.json.JSONObject r59) {
        /*
            r0 = r59
            r59.toString()
            java.lang.String r1 = "ots"
            java.lang.String r4 = r0.getString(r1)
            java.lang.String r1 = "ts"
            long r1 = r0.getLong(r1)
            oOOO0O0O.o0OO0o0.eyd3OXAZgV r6 = new oOOO0O0O.o0OO0o0.eyd3OXAZgV
            java.lang.String r3 = "cm"
            int r3 = r0.getInt(r3)
            java.lang.String r5 = "cmv"
            int r5 = r0.getInt(r5)
            java.lang.String r7 = "cr"
            int r7 = r0.getInt(r7)
            r6.<init>(r3, r5, r7)
            java.lang.String r3 = "mpt"
            boolean r5 = r0.has(r3)
            r8 = 2
            r9 = 0
            r11 = 1
            if (r5 == 0) goto L_0x0057
            int r3 = r0.getInt(r3)
            int[] r5 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r8)
            int r12 = r5.length
            r13 = 0
        L_0x003d:
            if (r13 >= r12) goto L_0x004f
            r14 = r5[r13]
            if (r14 == r11) goto L_0x0048
            if (r14 != r8) goto L_0x0047
            r15 = 3
            goto L_0x0049
        L_0x0047:
            throw r9
        L_0x0048:
            r15 = r11
        L_0x0049:
            if (r15 != r3) goto L_0x004c
            goto L_0x0058
        L_0x004c:
            int r13 = r13 + 1
            goto L_0x003d
        L_0x004f:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_MOVIE_PLAYER_TYPE
            r0.<init>(r1, r3)
            throw r0
        L_0x0057:
            r14 = r11
        L_0x0058:
            java.lang.String r3 = "main"
            boolean r5 = r0.has(r3)
            if (r5 == 0) goto L_0x006a
            org.json.JSONObject r3 = r0.getJSONObject(r3)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r3)
        L_0x0068:
            r12 = r3
            goto L_0x0084
        L_0x006a:
            if (r14 != r11) goto L_0x006f
            r20 = r11
            goto L_0x0071
        L_0x006f:
            r20 = 0
        L_0x0071:
            oOOO0O0O.o0OO0o0.cWbN6pumKk r3 = new oOOO0O0O.o0OO0o0.cWbN6pumKk
            java.lang.String r5 = "m"
            java.lang.String r16 = r0.getString(r5)
            r19 = 0
            r17 = 0
            r18 = 0
            r15 = r3
            r15.<init>(r16, r17, r18, r19, r20)
            goto L_0x0068
        L_0x0084:
            java.lang.String r3 = "mms"
            int r3 = r0.getInt(r3)
            java.lang.String r5 = "mpv"
            boolean r13 = r0.has(r5)
            if (r13 == 0) goto L_0x00b6
            int r5 = r0.getInt(r5)
            int[] r13 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r8)
            int r15 = r13.length
            r10 = 0
        L_0x009c:
            if (r10 >= r15) goto L_0x00ae
            r7 = r13[r10]
            if (r7 == r11) goto L_0x00a7
            if (r7 != r8) goto L_0x00a6
            r7 = r8
            goto L_0x00a8
        L_0x00a6:
            throw r9
        L_0x00a7:
            r7 = r11
        L_0x00a8:
            if (r7 != r5) goto L_0x00ab
            goto L_0x00b6
        L_0x00ab:
            int r10 = r10 + 1
            goto L_0x009c
        L_0x00ae:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_MOVIE_PLAYER_VERSION
            r0.<init>(r1, r5)
            throw r0
        L_0x00b6:
            java.lang.String r5 = "mpc"
            boolean r7 = r0.has(r5)
            if (r7 == 0) goto L_0x00dc
            org.json.JSONObject r5 = r0.getJSONObject(r5)
            java.lang.String r7 = "sto"
            boolean r10 = r5.has(r7)
            if (r10 == 0) goto L_0x00d3
            long r18 = r5.getLong(r7)
            java.lang.Long r5 = java.lang.Long.valueOf(r18)
            goto L_0x00d4
        L_0x00d3:
            r5 = r9
        L_0x00d4:
            oOOO0O0O.o0OO.SJowARcXwM r7 = new oOOO0O0O.o0OO.SJowARcXwM
            r10 = 1
            r7.<init>(r5, r10)
            r10 = r7
            goto L_0x00dd
        L_0x00dc:
            r10 = r9
        L_0x00dd:
            java.lang.String r5 = "maltms"
            boolean r7 = r0.has(r5)
            if (r7 == 0) goto L_0x00ef
            long r18 = r0.getLong(r5)
            java.lang.Long r5 = java.lang.Long.valueOf(r18)
            r13 = r5
            goto L_0x00f0
        L_0x00ef:
            r13 = r9
        L_0x00f0:
            java.lang.String r5 = "pi"
            boolean r7 = r0.has(r5)
            if (r7 == 0) goto L_0x010d
            oOOO0O0O.o0OO0o0.cWbN6pumKk r7 = new oOOO0O0O.o0OO0o0.cWbN6pumKk
            java.lang.String r19 = r0.getString(r5)
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r18 = r7
            r18.<init>(r19, r20, r21, r22, r23)
            r15 = r7
            goto L_0x010e
        L_0x010d:
            r15 = r9
        L_0x010e:
            java.lang.String r5 = "ic"
            boolean r7 = r0.has(r5)
            if (r7 == 0) goto L_0x0120
            org.json.JSONObject r5 = r0.getJSONObject(r5)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r5)
            r7 = r5
            goto L_0x0121
        L_0x0120:
            r7 = r9
        L_0x0121:
            java.lang.String r5 = "iic"
            boolean r18 = r0.has(r5)
            if (r18 == 0) goto L_0x0132
            org.json.JSONObject r5 = r0.getJSONObject(r5)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r5 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r5)
            goto L_0x0133
        L_0x0132:
            r5 = r9
        L_0x0133:
            java.lang.String r11 = "rt"
            boolean r19 = r0.has(r11)
            r20 = 5
            if (r19 == 0) goto L_0x0165
            int r11 = r0.getInt(r11)
            int[] r8 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r20)
            int r9 = r8.length
            r22 = r13
            r13 = 0
        L_0x0149:
            if (r13 >= r9) goto L_0x015d
            r23 = r8[r13]
            r24 = r8
            int r8 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r23)
            if (r8 != r11) goto L_0x0158
            r8 = r23
            goto L_0x0168
        L_0x0158:
            int r13 = r13 + 1
            r8 = r24
            goto L_0x0149
        L_0x015d:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_SDK_REDIRECT_TYPE
            r0.<init>(r1, r11)
            throw r0
        L_0x0165:
            r22 = r13
            r8 = 1
        L_0x0168:
            java.lang.String r9 = "ru"
            r11 = 0
            java.lang.String r9 = r0.optString(r9, r11)
            java.lang.String r13 = "fbu"
            java.lang.String r13 = r0.optString(r13, r11)
            java.lang.String r11 = "au"
            boolean r23 = r0.has(r11)
            if (r23 == 0) goto L_0x0184
            java.lang.String r11 = r0.getString(r11)
            r23 = r10
            goto L_0x0187
        L_0x0184:
            r23 = r10
            r11 = 0
        L_0x0187:
            oOOO0O0O.o00OOO.Oooo0OO r10 = new oOOO0O0O.o00OOO.Oooo0OO
            r10.<init>((int) r8, (java.lang.String) r9, (java.lang.String) r13, (java.lang.String) r11)
            java.lang.String r8 = "iu"
            boolean r9 = r0.has(r8)
            if (r9 == 0) goto L_0x019a
            java.lang.String r8 = r0.getString(r8)
            r11 = r8
            goto L_0x019b
        L_0x019a:
            r11 = 0
        L_0x019b:
            java.lang.String r8 = "info_icon"
            boolean r9 = r0.has(r8)
            java.lang.String r13 = "t"
            if (r9 == 0) goto L_0x0316
            org.json.JSONObject r8 = r0.getJSONObject(r8)
            java.lang.String r9 = "ca"
            org.json.JSONObject r9 = r8.getJSONObject(r9)
            r24 = r10
            java.lang.String r10 = "at"
            int r10 = r9.getInt(r10)
            r26 = r14
            r25 = 2
            int[] r14 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r25)
            r27 = r6
            int r6 = r14.length
            r28 = r4
            r4 = 0
        L_0x01c5:
            if (r4 >= r6) goto L_0x030e
            r29 = r6
            r6 = r14[r4]
            r30 = r14
            r14 = 1
            if (r6 == r14) goto L_0x01d7
            r14 = r25
            if (r6 != r14) goto L_0x01d5
            goto L_0x01d8
        L_0x01d5:
            r14 = 0
            throw r14
        L_0x01d7:
            r14 = 1
        L_0x01d8:
            if (r14 != r10) goto L_0x02f7
            java.lang.String r4 = "chs"
            org.json.JSONArray r4 = r9.optJSONArray(r4)
            r9 = 2
            if (r9 != r6) goto L_0x01f4
            if (r4 == 0) goto L_0x01ec
            int r9 = r4.length()
            if (r9 == 0) goto L_0x01ec
            goto L_0x01f4
        L_0x01ec:
            org.json.JSONException r0 = new org.json.JSONException
            java.lang.String r1 = "chs is required when informationIconClickActionType is SHOW_CHOICES"
            r0.<init>(r1)
            throw r0
        L_0x01f4:
            if (r4 == 0) goto L_0x0294
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = 0
        L_0x01fc:
            int r14 = r4.length()
            if (r10 >= r14) goto L_0x0289
            org.json.JSONObject r14 = r4.getJSONObject(r10)
            r25 = r4
            java.lang.String r4 = r14.getString(r13)
            r31 = r5
            java.lang.String r5 = "cht"
            int r5 = r14.getInt(r5)
            r17 = r7
            r32 = 3
            int[] r7 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r32)
            r33 = r15
            int r15 = r7.length
            r34 = r12
            r12 = 0
        L_0x0222:
            if (r12 >= r15) goto L_0x0281
            r29 = r15
            r15 = r7[r12]
            r30 = r7
            r7 = 1
            if (r15 == r7) goto L_0x0240
            r7 = 2
            if (r15 == r7) goto L_0x023a
            r7 = r32
            if (r15 != r7) goto L_0x0238
            r32 = r3
            r3 = r7
            goto L_0x0245
        L_0x0238:
            r7 = 0
            throw r7
        L_0x023a:
            r7 = r32
            r32 = r3
            r3 = 2
            goto L_0x0245
        L_0x0240:
            r7 = r32
            r32 = r3
            r3 = 1
        L_0x0245:
            if (r3 != r5) goto L_0x0276
            if (r7 != r15) goto L_0x025e
            java.lang.String r3 = "url"
            boolean r5 = r14.isNull(r3)
            if (r5 != 0) goto L_0x0256
            java.lang.String r3 = r14.getString(r3)
            goto L_0x025f
        L_0x0256:
            org.json.JSONException r0 = new org.json.JSONException
            java.lang.String r1 = "url is required when informationIconClickChoiceType is OPEN_URL_OF_SPECIFIED"
            r0.<init>(r1)
            throw r0
        L_0x025e:
            r3 = 0
        L_0x025f:
            oOOO0O0O.o0OO0o0.BsUTWEAMAI r5 = new oOOO0O0O.o0OO0o0.BsUTWEAMAI
            r5.<init>(r4, r15, r3)
            r9.add(r5)
            int r10 = r10 + 1
            r7 = r17
            r4 = r25
            r5 = r31
            r3 = r32
            r15 = r33
            r12 = r34
            goto L_0x01fc
        L_0x0276:
            int r12 = r12 + 1
            r15 = r29
            r3 = r32
            r32 = r7
            r7 = r30
            goto L_0x0222
        L_0x0281:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_INFORMATION_ICON_CLICK_CHOICE_TYPE
            r0.<init>(r1, r5)
            throw r0
        L_0x0289:
            r32 = r3
            r31 = r5
            r17 = r7
            r34 = r12
            r33 = r15
            goto L_0x029f
        L_0x0294:
            r32 = r3
            r31 = r5
            r17 = r7
            r34 = r12
            r33 = r15
            r9 = 0
        L_0x029f:
            oOOO0O0O.o0OO0o0.DxDJysLV5r r3 = new oOOO0O0O.o0OO0o0.DxDJysLV5r
            r3.<init>(r6, r9)
            java.lang.String r4 = "rf"
            org.json.JSONObject r4 = r8.getJSONObject(r4)
            java.lang.String r5 = "mes"
            boolean r7 = r4.isNull(r5)
            if (r7 != 0) goto L_0x02b7
            java.lang.String r4 = r4.getString(r5)
            goto L_0x02b8
        L_0x02b7:
            r4 = 0
        L_0x02b8:
            oOOO0O0O.o00O0OoO.OooOOO0 r5 = new oOOO0O0O.o00O0OoO.OooOOO0
            r5.<init>(r4)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r7 = 19
            r4.<init>((int) r7, (java.lang.Object) r3, (java.lang.Object) r5)
            r3 = 1
            if (r3 != r6) goto L_0x02d2
            if (r11 == 0) goto L_0x02ca
            goto L_0x02d2
        L_0x02ca:
            org.json.JSONException r0 = new org.json.JSONException
            java.lang.String r1 = "iu is required when informationIconClickActionType is OPEN_URL_OF_INFORMATION"
            r0.<init>(r1)
            throw r0
        L_0x02d2:
            if (r9 == 0) goto L_0x02f4
            java.util.Iterator r3 = r9.iterator()
        L_0x02d8:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x02f4
            java.lang.Object r5 = r3.next()
            oOOO0O0O.o0OO0o0.BsUTWEAMAI r5 = (oOOO0O0O.o0OO0o0.C3973BsUTWEAMAI) r5
            int r5 = r5.Wja3o2vx62
            r6 = 1
            if (r6 != r5) goto L_0x02d8
            if (r11 == 0) goto L_0x02ec
            goto L_0x02d8
        L_0x02ec:
            org.json.JSONException r0 = new org.json.JSONException
            java.lang.String r1 = "iu is required when informationIconClickChoiceType is OPEN_URL_OF_INFORMATION"
            r0.<init>(r1)
            throw r0
        L_0x02f4:
            r25 = r4
            goto L_0x032a
        L_0x02f7:
            r32 = r3
            r31 = r5
            r17 = r7
            r34 = r12
            r33 = r15
            r7 = 3
            int r4 = r4 + 1
            r7 = r17
            r6 = r29
            r14 = r30
            r25 = 2
            goto L_0x01c5
        L_0x030e:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_INFORMATION_ICON_CLICK_ACTION_TYPE
            r0.<init>(r1, r10)
            throw r0
        L_0x0316:
            r32 = r3
            r28 = r4
            r31 = r5
            r27 = r6
            r17 = r7
            r24 = r10
            r34 = r12
            r26 = r14
            r33 = r15
            r25 = 0
        L_0x032a:
            java.lang.String r3 = "an"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L_0x0339
            java.lang.String r3 = r0.getString(r3)
            r29 = r3
            goto L_0x033b
        L_0x0339:
            r29 = 0
        L_0x033b:
            java.lang.String r3 = "ti"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L_0x034a
            java.lang.String r3 = r0.getString(r3)
            r30 = r3
            goto L_0x034c
        L_0x034a:
            r30 = 0
        L_0x034c:
            java.lang.String r3 = "bt"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L_0x035b
            java.lang.String r3 = r0.getString(r3)
            r35 = r3
            goto L_0x035d
        L_0x035b:
            r35 = 0
        L_0x035d:
            java.lang.String r3 = "dt"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L_0x036c
            java.lang.String r3 = r0.getString(r3)
            r36 = r3
            goto L_0x036e
        L_0x036c:
            r36 = 0
        L_0x036e:
            java.lang.String r3 = "ldt"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L_0x0379
            r0.getString(r3)
        L_0x0379:
            java.util.List r3 = java.util.Collections.emptyList()
            java.lang.String r4 = "tr"
            boolean r5 = r0.has(r4)
            java.lang.String r6 = "c"
            if (r5 == 0) goto L_0x03de
            org.json.JSONArray r3 = r0.getJSONArray(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
        L_0x0391:
            int r7 = r3.length()
            if (r5 >= r7) goto L_0x03db
            org.json.JSONObject r7 = r3.getJSONObject(r5)
            java.lang.String r8 = "ev"
            int r8 = r7.getInt(r8)
            com.five_corp.ad.internal.ad.beacon.e[] r9 = com.five_corp.ad.internal.ad.beacon.e.values()
            int r10 = r9.length
            r12 = 0
        L_0x03a7:
            if (r12 >= r10) goto L_0x03d3
            r14 = r9[r12]
            int r15 = r14.a
            if (r15 != r8) goto L_0x03d0
            java.lang.String r8 = "u"
            java.lang.String r8 = r7.getString(r8)
            boolean r9 = r7.has(r6)
            if (r9 == 0) goto L_0x03c4
            org.json.JSONObject r7 = r7.getJSONObject(r6)
            oOOO0O0O.o0OO0o0O.HISPj7KHQ7 r7 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.BsUTWEAMAI(r7)
            goto L_0x03c5
        L_0x03c4:
            r7 = 0
        L_0x03c5:
            oOOO0O0O.o0OO0o0O.Wja3o2vx62 r9 = new oOOO0O0O.o0OO0o0O.Wja3o2vx62
            r9.<init>(r14, r8, r7)
            r4.add(r9)
            int r5 = r5 + 1
            goto L_0x0391
        L_0x03d0:
            int r12 = r12 + 1
            goto L_0x03a7
        L_0x03d3:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_EXTRA_TRACKING_EVENT_TYPE
            r0.<init>(r1, r8)
            throw r0
        L_0x03db:
            r37 = r4
            goto L_0x03e0
        L_0x03de:
            r37 = r3
        L_0x03e0:
            java.lang.String r3 = "scfg"
            org.json.JSONArray r3 = r0.getJSONArray(r3)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r4 = 0
        L_0x03ec:
            int r5 = r3.length()
            if (r4 >= r5) goto L_0x040b
            org.json.JSONObject r5 = r3.getJSONObject(r4)
            java.lang.String r7 = "s"
            java.lang.String r7 = r5.getString(r7)
            int r5 = r5.getInt(r6)
            oOOO0O0O.o0OO0o0.SJowARcXwM r8 = new oOOO0O0O.o0OO0o0.SJowARcXwM
            r8.<init>(r5, r7)
            r15.add(r8)
            int r4 = r4 + 1
            goto L_0x03ec
        L_0x040b:
            java.lang.String r3 = "cfgs"
            org.json.JSONArray r3 = r0.getJSONArray(r3)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            r4 = 0
        L_0x0417:
            int r5 = r3.length()
            if (r4 >= r5) goto L_0x069b
            org.json.JSONObject r5 = r3.getJSONObject(r4)
            java.lang.String r7 = "id"
            int r7 = r5.getInt(r7)
            java.lang.String r8 = "lo"
            boolean r9 = r5.has(r8)
            if (r9 == 0) goto L_0x0438
            org.json.JSONObject r9 = r5.getJSONObject(r8)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r9 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(r9)
            goto L_0x0439
        L_0x0438:
            r9 = 0
        L_0x0439:
            java.lang.String r10 = "fs"
            boolean r12 = r5.has(r10)
            if (r12 == 0) goto L_0x0638
            org.json.JSONObject r10 = r5.getJSONObject(r10)
            java.lang.String r12 = "ori"
            boolean r38 = r10.has(r12)
            if (r38 == 0) goto L_0x0458
            int r12 = r10.getInt(r12)
            int r12 = oOOO0O0O.o00O00O.HISPj7KHQ7.OyIbF7L6XB(r12)
            r38 = r3
            goto L_0x045b
        L_0x0458:
            r38 = r3
            r12 = 0
        L_0x045b:
            java.lang.String r3 = "fmid"
            org.json.JSONObject r3 = r10.getJSONObject(r3)
            r39 = r15
            int r15 = r3.getInt(r13)
            r40 = r13
            r13 = 1
            if (r13 == r15) goto L_0x062e
            r41 = 2
            int[] r13 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r41)
            r42 = r11
            int r11 = r13.length
            r43 = r1
            r1 = 0
        L_0x0478:
            if (r1 >= r11) goto L_0x0626
            r2 = r13[r1]
            r45 = r11
            r11 = 1
            if (r2 == r11) goto L_0x0489
            r11 = r41
            if (r2 != r11) goto L_0x0487
            r2 = 2
            goto L_0x048a
        L_0x0487:
            r2 = 0
            throw r2
        L_0x0489:
            r2 = 1
        L_0x048a:
            if (r2 != r15) goto L_0x060f
            java.lang.String r1 = "cf"
            org.json.JSONObject r2 = r3.getJSONObject(r1)
            java.lang.String r3 = "o"
            int r11 = r2.getInt(r3)
            int r46 = oOOO0O0O.o00O00O.HISPj7KHQ7.OyIbF7L6XB(r11)
            boolean r11 = r2.has(r6)
            if (r11 == 0) goto L_0x04a9
            boolean r11 = r2.getBoolean(r6)
            r47 = r11
            goto L_0x04ab
        L_0x04a9:
            r47 = 0
        L_0x04ab:
            java.lang.String r11 = "ex"
            boolean r13 = r2.has(r11)
            if (r13 == 0) goto L_0x04be
            org.json.JSONObject r13 = r2.getJSONObject(r11)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0OO(r13)
            r48 = r13
            goto L_0x04c0
        L_0x04be:
            r48 = 0
        L_0x04c0:
            java.lang.String r13 = "bg"
            boolean r15 = r2.has(r13)
            if (r15 == 0) goto L_0x04d3
            org.json.JSONObject r15 = r2.getJSONObject(r13)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r15 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r15)
            r49 = r15
            goto L_0x04d5
        L_0x04d3:
            r49 = 0
        L_0x04d5:
            org.json.JSONObject r15 = r2.getJSONObject(r8)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r50 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(r15)
            java.lang.String r15 = "lbg"
            boolean r41 = r2.has(r15)
            if (r41 == 0) goto L_0x04f0
            org.json.JSONObject r41 = r2.getJSONObject(r15)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r41 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r41)
            r51 = r41
            goto L_0x04f2
        L_0x04f0:
            r51 = 0
        L_0x04f2:
            java.lang.String r0 = "llo"
            boolean r41 = r2.has(r0)
            if (r41 == 0) goto L_0x0505
            org.json.JSONObject r2 = r2.getJSONObject(r0)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r2 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(r2)
            r52 = r2
            goto L_0x0507
        L_0x0505:
            r52 = 0
        L_0x0507:
            oOOO0O0O.o0OO0oO0.eyd3OXAZgV r2 = new oOOO0O0O.o0OO0oO0.eyd3OXAZgV
            r45 = r2
            r45.<init>(r46, r47, r48, r49, r50, r51, r52)
            r41 = r4
            oOOO0O0O.o0OO.SJowARcXwM r4 = new oOOO0O0O.o0OO.SJowARcXwM
            r46 = r14
            r14 = 3
            r4.<init>(r2, r14)
            java.lang.String r2 = "fpost"
            org.json.JSONObject r2 = r10.getJSONObject(r2)
            java.lang.String r14 = "tp"
            int r14 = r2.getInt(r14)
            r47 = r7
            r7 = 1
            if (r7 == r14) goto L_0x0605
            r18 = 2
            int[] r7 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r18)
            r49 = r9
            int r9 = r7.length
            r50 = r5
            r5 = 0
        L_0x0535:
            if (r5 >= r9) goto L_0x05fd
            r45 = r9
            r9 = r7[r5]
            r51 = r7
            r7 = 1
            if (r9 == r7) goto L_0x054a
            r7 = r18
            if (r9 != r7) goto L_0x0548
            r9 = r20
            r7 = 0
            goto L_0x054c
        L_0x0548:
            r7 = 0
            throw r7
        L_0x054a:
            r7 = 0
            r9 = 1
        L_0x054c:
            if (r9 != r14) goto L_0x05f3
            org.json.JSONObject r1 = r2.getJSONObject(r1)
            int r2 = r1.getInt(r3)
            oOOO0O0O.o00O00O.HISPj7KHQ7.OyIbF7L6XB(r2)
            boolean r2 = r1.has(r6)
            if (r2 == 0) goto L_0x0566
            boolean r2 = r1.getBoolean(r6)
            r52 = r2
            goto L_0x0568
        L_0x0566:
            r52 = 0
        L_0x0568:
            java.lang.String r2 = "i"
            boolean r2 = r1.has(r2)
            if (r2 == 0) goto L_0x057d
            java.lang.String r2 = "i"
            org.json.JSONObject r2 = r1.getJSONObject(r2)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r2)
            r53 = r2
            goto L_0x057f
        L_0x057d:
            r53 = r7
        L_0x057f:
            boolean r2 = r1.has(r11)
            if (r2 == 0) goto L_0x0590
            org.json.JSONObject r2 = r1.getJSONObject(r11)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0OO(r2)
            r54 = r11
            goto L_0x0592
        L_0x0590:
            r54 = r7
        L_0x0592:
            boolean r2 = r1.has(r13)
            if (r2 == 0) goto L_0x05a3
            org.json.JSONObject r2 = r1.getJSONObject(r13)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r2)
            r55 = r11
            goto L_0x05a5
        L_0x05a3:
            r55 = r7
        L_0x05a5:
            org.json.JSONObject r2 = r1.getJSONObject(r8)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r56 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(r2)
            boolean r2 = r1.has(r15)
            if (r2 == 0) goto L_0x05be
            org.json.JSONObject r2 = r1.getJSONObject(r15)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r2)
            r57 = r11
            goto L_0x05c0
        L_0x05be:
            r57 = r7
        L_0x05c0:
            boolean r2 = r1.has(r0)
            if (r2 == 0) goto L_0x05d1
            org.json.JSONObject r0 = r1.getJSONObject(r0)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r11 = oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(r0)
            r58 = r11
            goto L_0x05d3
        L_0x05d1:
            r58 = r7
        L_0x05d3:
            oOOO0O0O.o0OO0oO0.DxDJysLV5r r0 = new oOOO0O0O.o0OO0oO0.DxDJysLV5r
            r51 = r0
            r51.<init>(r52, r53, r54, r55, r56, r57, r58)
            oOOO0O0O.o0OO.SJowARcXwM r1 = new oOOO0O0O.o0OO.SJowARcXwM
            r2 = 4
            r1.<init>(r0, r2)
            boolean r0 = r10.has(r13)
            if (r0 == 0) goto L_0x05eb
            java.lang.String r0 = r10.getString(r13)
            goto L_0x05ed
        L_0x05eb:
            java.lang.String r0 = "FF000000"
        L_0x05ed:
            oOOO0O0O.o00OOO.Oooo0OO r11 = new oOOO0O0O.o00OOO.Oooo0OO
            r11.<init>((int) r12, (oOOO0O0O.o0OO.SJowARcXwM) r4, (oOOO0O0O.o0OO.SJowARcXwM) r1, (java.lang.String) r0)
            goto L_0x064e
        L_0x05f3:
            int r5 = r5 + 1
            r9 = r45
            r7 = r51
            r18 = 2
            goto L_0x0535
        L_0x05fd:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_POST_TYPE
            r0.<init>(r1, r14)
            throw r0
        L_0x0605:
            com.five_corp.ad.internal.exception.b r0 = new com.five_corp.ad.internal.exception.b
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNSUPPORT_POST_TYPE
            java.lang.String r2 = ""
            r0.<init>(r1, r2)
            throw r0
        L_0x060f:
            r41 = r4
            r50 = r5
            r47 = r7
            r49 = r9
            r46 = r14
            r7 = 0
            int r1 = r1 + 1
            r0 = r59
            r11 = r45
            r7 = r47
            r41 = 2
            goto L_0x0478
        L_0x0626:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_MID_TYPE
            r0.<init>(r1, r15)
            throw r0
        L_0x062e:
            com.five_corp.ad.internal.exception.b r0 = new com.five_corp.ad.internal.exception.b
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_MID_TYPE
            java.lang.String r2 = ""
            r0.<init>(r1, r2)
            throw r0
        L_0x0638:
            r43 = r1
            r38 = r3
            r41 = r4
            r50 = r5
            r47 = r7
            r49 = r9
            r42 = r11
            r40 = r13
            r46 = r14
            r39 = r15
            r7 = 0
            r11 = r7
        L_0x064e:
            java.lang.String r0 = "vcm"
            r1 = r50
            boolean r0 = r1.has(r0)
            if (r0 == 0) goto L_0x067b
            java.lang.String r0 = "vcm"
            int r0 = r1.getInt(r0)
            r1 = 2
            int[] r2 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r1)
            int r1 = r2.length
            r3 = 0
        L_0x0665:
            if (r3 >= r1) goto L_0x0673
            r14 = r2[r3]
            int r4 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r14)
            if (r4 != r0) goto L_0x0670
            goto L_0x067c
        L_0x0670:
            int r3 = r3 + 1
            goto L_0x0665
        L_0x0673:
            com.five_corp.ad.internal.exception.a r1 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r2 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_VIEWABILITY_CALCULATION_MODE
            r1.<init>(r2, r0)
            throw r1
        L_0x067b:
            r14 = 1
        L_0x067c:
            oOOO0O0O.o0OO0o.HISPj7KHQ7 r0 = new oOOO0O0O.o0OO0o.HISPj7KHQ7
            r1 = r47
            r9 = r49
            r0.<init>(r1, r9, r11, r14)
            r1 = r46
            r1.add(r0)
            int r4 = r41 + 1
            r0 = r59
            r14 = r1
            r3 = r38
            r15 = r39
            r13 = r40
            r11 = r42
            r1 = r43
            goto L_0x0417
        L_0x069b:
            r43 = r1
            r42 = r11
            r1 = r14
            r39 = r15
            r7 = 0
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r0 = oOOO0O0O.o0OO0o0O.C3984BsUTWEAMAI.BsUTWEAMAI
            com.five_corp.ad.internal.ad.beacon.k r2 = r0.HISPj7KHQ7
            java.lang.String r3 = "vvty"
            r4 = r59
            boolean r3 = r4.has(r3)
            if (r3 == 0) goto L_0x06d2
            java.lang.String r2 = "vvty"
            int r2 = r4.getInt(r2)
            com.five_corp.ad.internal.ad.beacon.k[] r3 = com.five_corp.ad.internal.ad.beacon.k.values()
            int r5 = r3.length
            r6 = 0
        L_0x06bd:
            if (r6 >= r5) goto L_0x06ca
            r8 = r3[r6]
            int r9 = r8.a
            if (r9 != r2) goto L_0x06c7
            r2 = r8
            goto L_0x06d2
        L_0x06c7:
            int r6 = r6 + 1
            goto L_0x06bd
        L_0x06ca:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_VIEWABILITY_TYPE
            r0.<init>(r1, r2)
            throw r0
        L_0x06d2:
            java.lang.String r3 = "vtar"
            boolean r3 = r4.has(r3)
            if (r3 == 0) goto L_0x06e1
            java.lang.String r3 = "vtar"
            double r5 = r4.getDouble(r3)
            goto L_0x06e3
        L_0x06e1:
            double r5 = r0.eyd3OXAZgV
        L_0x06e3:
            java.lang.String r3 = "vvct"
            boolean r3 = r4.has(r3)
            if (r3 == 0) goto L_0x070b
            java.lang.String r0 = "vvct"
            int r0 = r4.getInt(r0)
            com.five_corp.ad.internal.ad.beacon.i[] r3 = com.five_corp.ad.internal.ad.beacon.i.values()
            int r8 = r3.length
            r9 = 0
        L_0x06f7:
            if (r9 >= r8) goto L_0x0703
            r10 = r3[r9]
            int r11 = r10.a
            if (r11 != r0) goto L_0x0700
            goto L_0x070d
        L_0x0700:
            int r9 = r9 + 1
            goto L_0x06f7
        L_0x0703:
            com.five_corp.ad.internal.exception.a r1 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r2 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_VIEWABILITY_CHECK_TARGET
            r1.<init>(r2, r0)
            throw r1
        L_0x070b:
            com.five_corp.ad.internal.ad.beacon.i r10 = r0.Wja3o2vx62
        L_0x070d:
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r0 = new oOOO0O0O.o0OO0o0O.BsUTWEAMAI
            r0.<init>(r2, r10, r5)
            java.lang.String r2 = "imp"
            org.json.JSONObject r2 = r4.getJSONObject(r2)
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r38 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.SJowARcXwM(r2)
            java.lang.String r2 = "vimp"
            org.json.JSONObject r2 = r4.getJSONObject(r2)
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r40 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.SJowARcXwM(r2)
            java.lang.String r2 = "bcns"
            boolean r2 = r4.has(r2)
            if (r2 == 0) goto L_0x0751
            java.lang.String r2 = "bcns"
            org.json.JSONArray r2 = r4.getJSONArray(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r5 = 0
        L_0x073a:
            int r6 = r2.length()
            if (r5 >= r6) goto L_0x074e
            org.json.JSONObject r6 = r2.getJSONObject(r5)
            oOOO0O0O.o0OO0o0O.eyd3OXAZgV r6 = oOOO0O0O.oO0oOO0O.C8252OooO0OO.SJowARcXwM(r6)
            r3.add(r6)
            int r5 = r5 + 1
            goto L_0x073a
        L_0x074e:
            r41 = r3
            goto L_0x0753
        L_0x0751:
            r41 = r7
        L_0x0753:
            java.lang.String r2 = "ext"
            boolean r2 = r4.has(r2)
            if (r2 == 0) goto L_0x0764
            java.lang.String r2 = "ext"
            java.lang.String r2 = r4.getString(r2)
            r45 = r2
            goto L_0x0766
        L_0x0764:
            r45 = r7
        L_0x0766:
            com.five_corp.ad.CreativeType r2 = com.five_corp.ad.CreativeType.MOVIE
            java.lang.String r3 = "ct"
            boolean r3 = r4.has(r3)
            if (r3 == 0) goto L_0x077a
            java.lang.String r2 = "ct"
            int r2 = r4.getInt(r2)
            com.five_corp.ad.CreativeType r2 = com.five_corp.ad.CreativeType.get(r2)
        L_0x077a:
            r3 = r2
            java.lang.String r2 = "dmc"
            boolean r2 = r4.has(r2)
            if (r2 == 0) goto L_0x07be
            java.lang.String r2 = "dmc"
            org.json.JSONObject r2 = r4.getJSONObject(r2)
            java.lang.String r4 = "vdm"
            boolean r4 = r2.has(r4)
            if (r4 == 0) goto L_0x07b5
            java.lang.String r4 = "vdm"
            int r2 = r2.getInt(r4)
            r4 = 2
            int[] r4 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r4)
            int r5 = r4.length
            r10 = 0
        L_0x079e:
            if (r10 >= r5) goto L_0x07ad
            r6 = r4[r10]
            int r7 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r6)
            if (r7 != r2) goto L_0x07aa
            r10 = r6
            goto L_0x07b6
        L_0x07aa:
            int r10 = r10 + 1
            goto L_0x079e
        L_0x07ad:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_VIEWABILITY_DEBUG_MODE
            r0.<init>(r1, r2)
            throw r0
        L_0x07b5:
            r10 = 0
        L_0x07b6:
            oOOO0O0O.o00O000.Oooo000 r2 = new oOOO0O0O.o00O000.Oooo000
            r2.<init>(r10)
            r46 = r2
            goto L_0x07c0
        L_0x07be:
            r46 = r7
        L_0x07c0:
            java.lang.Long r5 = java.lang.Long.valueOf(r43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r32)
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            r12 = r34
            r15.add(r12)
            r14 = r33
            if (r33 == 0) goto L_0x07d9
            r15.add(r14)
        L_0x07d9:
            r9 = r17
            if (r17 == 0) goto L_0x07e0
            r15.add(r9)
        L_0x07e0:
            r6 = r31
            if (r31 == 0) goto L_0x07e7
            r15.add(r6)
        L_0x07e7:
            java.util.Iterator r2 = r1.iterator()
        L_0x07eb:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x08e1
            java.lang.Object r4 = r2.next()
            oOOO0O0O.o0OO0o.HISPj7KHQ7 r4 = (oOOO0O0O.o0OO0o.HISPj7KHQ7) r4
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r10 = r4.Wja3o2vx62
            if (r10 == 0) goto L_0x0803
            r8.add(r10)
        L_0x0803:
            oOOO0O0O.o00OOO.Oooo0OO r4 = r4.eyd3OXAZgV
            if (r4 == 0) goto L_0x087c
            java.lang.Object r10 = r4.eyd3OXAZgV
            oOOO0O0O.o0OO.SJowARcXwM r10 = (oOOO0O0O.o0OO.SJowARcXwM) r10
            java.lang.Object r11 = r10.o0000OO
            oOOO0O0O.o0OO0oO0.eyd3OXAZgV r11 = (oOOO0O0O.o0OO0oO0.eyd3OXAZgV) r11
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r11 = r11.eyd3OXAZgV
            if (r11 == 0) goto L_0x0820
            java.lang.Object r11 = r11.o0000OOo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r11 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB) r11
            java.lang.Object r11 = r11.o0000OOo
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r11
            if (r11 == 0) goto L_0x0820
            r15.add(r11)
        L_0x0820:
            java.lang.Object r10 = r10.o0000OO
            oOOO0O0O.o0OO0oO0.eyd3OXAZgV r10 = (oOOO0O0O.o0OO0oO0.eyd3OXAZgV) r10
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = r10.DxDJysLV5r
            if (r11 == 0) goto L_0x082b
            r15.add(r11)
        L_0x082b:
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = r10.R7N8DF4OVS
            if (r11 == 0) goto L_0x0832
            r15.add(r11)
        L_0x0832:
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r11 = r10.BsUTWEAMAI
            r8.add(r11)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r10 = r10.cWbN6pumKk
            if (r10 == 0) goto L_0x083e
            r8.add(r10)
        L_0x083e:
            java.lang.Object r4 = r4.DxDJysLV5r
            oOOO0O0O.o0OO.SJowARcXwM r4 = (oOOO0O0O.o0OO.SJowARcXwM) r4
            java.lang.Object r10 = r4.o0000OO
            oOOO0O0O.o0OO0oO0.DxDJysLV5r r10 = (oOOO0O0O.o0OO0oO0.DxDJysLV5r) r10
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r10 = r10.eyd3OXAZgV
            if (r10 == 0) goto L_0x0857
            java.lang.Object r10 = r10.o0000OOo
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r10 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB) r10
            java.lang.Object r10 = r10.o0000OOo
            oOOO0O0O.o0OO0o0.cWbN6pumKk r10 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r10
            if (r10 == 0) goto L_0x0857
            r15.add(r10)
        L_0x0857:
            java.lang.Object r4 = r4.o0000OO
            oOOO0O0O.o0OO0oO0.DxDJysLV5r r4 = (oOOO0O0O.o0OO0oO0.DxDJysLV5r) r4
            oOOO0O0O.o0OO0o0.cWbN6pumKk r10 = r4.Wja3o2vx62
            if (r10 == 0) goto L_0x0862
            r15.add(r10)
        L_0x0862:
            oOOO0O0O.o0OO0o0.cWbN6pumKk r10 = r4.DxDJysLV5r
            if (r10 == 0) goto L_0x0869
            r15.add(r10)
        L_0x0869:
            oOOO0O0O.o0OO0o0.cWbN6pumKk r10 = r4.R7N8DF4OVS
            if (r10 == 0) goto L_0x0870
            r15.add(r10)
        L_0x0870:
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r10 = r4.BsUTWEAMAI
            r8.add(r10)
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r4 = r4.cWbN6pumKk
            if (r4 == 0) goto L_0x087c
            r8.add(r4)
        L_0x087c:
            java.util.Iterator r4 = r8.iterator()
        L_0x0880:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x07eb
            java.lang.Object r8 = r4.next()
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r8 = (oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62) r8
            java.util.ArrayList r8 = r8.eyd3OXAZgV
            java.util.Iterator r8 = r8.iterator()
        L_0x0892:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x0880
            java.lang.Object r10 = r8.next()
            oOOO0O0O.o0OO0o0o.BsUTWEAMAI r10 = (oOOO0O0O.o0OO0o0o.C3989BsUTWEAMAI) r10
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r11 = r10.HISPj7KHQ7
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = r11.eyd3OXAZgV
            if (r11 == 0) goto L_0x08a7
            r15.add(r11)
        L_0x08a7:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r10 = r10.HISPj7KHQ7
            oOOO0O0O.o0OO0o0o.DxDJysLV5r r11 = r10.BsUTWEAMAI
            if (r11 == 0) goto L_0x08b2
            java.util.ArrayList r11 = r11.Wja3o2vx62
            r15.addAll(r11)
        L_0x08b2:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r11 = r10.DxDJysLV5r
            if (r11 == 0) goto L_0x08bf
            java.lang.Object r11 = r11.o0000OOO
            java.util.ArrayList r11 = (java.util.ArrayList) r11
            if (r11 == 0) goto L_0x08bf
            r15.addAll(r11)
        L_0x08bf:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r11 = r10.R7N8DF4OVS
            if (r11 == 0) goto L_0x08ca
            java.lang.Object r11 = r11.o0000OO
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r11
            r15.add(r11)
        L_0x08ca:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r11 = r10.R7N8DF4OVS
            if (r11 == 0) goto L_0x08d5
            java.lang.Object r11 = r11.o0000OOO
            oOOO0O0O.o0OO0o0.cWbN6pumKk r11 = (oOOO0O0O.o0OO0o0.C3979cWbN6pumKk) r11
            r15.add(r11)
        L_0x08d5:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r10 = r10.SJowARcXwM
            if (r10 == 0) goto L_0x0892
            java.lang.Object r10 = r10.o0000OO
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            r15.addAll(r10)
            goto L_0x0892
        L_0x08e1:
            oOOO0O0O.o0OO0o0.HISPj7KHQ7 r32 = new oOOO0O0O.o0OO0o0.HISPj7KHQ7
            r2 = r32
            r4 = r28
            r16 = r6
            r6 = r27
            r17 = r9
            r8 = r26
            r9 = r23
            r10 = r24
            r11 = r42
            r13 = r22
            r31 = r15
            r22 = r39
            r15 = r17
            r17 = r25
            r18 = r29
            r19 = r30
            r20 = r35
            r21 = r36
            r23 = r1
            r24 = r37
            r25 = r0
            r26 = r38
            r27 = r40
            r28 = r41
            r29 = r45
            r30 = r31
            r31 = r46
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            return r32
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOoOO(org.json.JSONObject):oOOO0O0O.o0OO0o0.HISPj7KHQ7");
    }

    public static void OooOoo(Animator animator) {
        animator.pause();
    }

    /* JADX WARNING: Removed duplicated region for block: B:108:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x0150  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x050c  */
    /* JADX WARNING: Removed duplicated region for block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x0114  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooOoo0(long r47, long r49, oOOO0O0O.o000000o.OooO0O0 r51, float r52, float r53, kotlin.jvm.functions.Function0 r54, java.lang.String r55, androidx.lifecycle.LifecycleOwner r56, oOOO0O0O.oO0oOoO0.C8365OooOo0 r57, int r58, int r59, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r60, int r61, int r62, int r63) {
        /*
            r8 = r54
            r9 = r55
            r13 = r59
            r14 = r61
            r15 = r63
            java.lang.String r0 = "onTimerFinish"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            java.lang.String r0 = "customTimerString"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            r6 = r60
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r0 = -1791099148(0xffffffff953dfef4, float:-3.836937E-26)
            r6.o0ooOOo(r0)
            r0 = r15 & 1
            if (r0 == 0) goto L_0x0027
            r0 = r14 | 6
            r10 = r47
            goto L_0x0039
        L_0x0027:
            r0 = r14 & 14
            r10 = r47
            if (r0 != 0) goto L_0x0038
            boolean r0 = r6.OooO0o(r10)
            if (r0 == 0) goto L_0x0035
            r0 = 4
            goto L_0x0036
        L_0x0035:
            r0 = 2
        L_0x0036:
            r0 = r0 | r14
            goto L_0x0039
        L_0x0038:
            r0 = r14
        L_0x0039:
            r2 = r15 & 2
            if (r2 == 0) goto L_0x0042
            r0 = r0 | 48
            r4 = r49
            goto L_0x0054
        L_0x0042:
            r2 = r14 & 112(0x70, float:1.57E-43)
            r4 = r49
            if (r2 != 0) goto L_0x0054
            boolean r2 = r6.OooO0o(r4)
            if (r2 == 0) goto L_0x0051
            r2 = 32
            goto L_0x0053
        L_0x0051:
            r2 = 16
        L_0x0053:
            r0 = r0 | r2
        L_0x0054:
            r2 = r15 & 4
            if (r2 == 0) goto L_0x005d
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x005a:
            r3 = r51
            goto L_0x006f
        L_0x005d:
            r3 = r14 & 896(0x380, float:1.256E-42)
            if (r3 != 0) goto L_0x005a
            r3 = r51
            boolean r12 = r6.OooO0oO(r3)
            if (r12 == 0) goto L_0x006c
            r12 = 256(0x100, float:3.59E-43)
            goto L_0x006e
        L_0x006c:
            r12 = 128(0x80, float:1.794E-43)
        L_0x006e:
            r0 = r0 | r12
        L_0x006f:
            r12 = r15 & 8
            if (r12 == 0) goto L_0x0078
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x0075:
            r1 = r52
            goto L_0x008b
        L_0x0078:
            r1 = r14 & 7168(0x1c00, float:1.0045E-41)
            if (r1 != 0) goto L_0x0075
            r1 = r52
            boolean r16 = r6.OooO0Oo(r1)
            if (r16 == 0) goto L_0x0087
            r16 = 2048(0x800, float:2.87E-42)
            goto L_0x0089
        L_0x0087:
            r16 = 1024(0x400, float:1.435E-42)
        L_0x0089:
            r0 = r0 | r16
        L_0x008b:
            r16 = r15 & 16
            if (r16 == 0) goto L_0x0094
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r7 = r53
            goto L_0x00aa
        L_0x0094:
            r17 = 57344(0xe000, float:8.0356E-41)
            r17 = r14 & r17
            r7 = r53
            if (r17 != 0) goto L_0x00aa
            boolean r17 = r6.OooO0Oo(r7)
            if (r17 == 0) goto L_0x00a6
            r17 = 16384(0x4000, float:2.2959E-41)
            goto L_0x00a8
        L_0x00a6:
            r17 = 8192(0x2000, float:1.14794E-41)
        L_0x00a8:
            r0 = r0 | r17
        L_0x00aa:
            r17 = r15 & 32
            if (r17 == 0) goto L_0x00b3
            r17 = 196608(0x30000, float:2.75506E-40)
        L_0x00b0:
            r0 = r0 | r17
            goto L_0x00c5
        L_0x00b3:
            r17 = 458752(0x70000, float:6.42848E-40)
            r17 = r14 & r17
            if (r17 != 0) goto L_0x00c5
            boolean r17 = r6.OooO0oO(r8)
            if (r17 == 0) goto L_0x00c2
            r17 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00b0
        L_0x00c2:
            r17 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00b0
        L_0x00c5:
            r17 = r15 & 64
            if (r17 == 0) goto L_0x00ce
            r17 = 1572864(0x180000, float:2.204052E-39)
        L_0x00cb:
            r0 = r0 | r17
            goto L_0x00e0
        L_0x00ce:
            r17 = 3670016(0x380000, float:5.142788E-39)
            r17 = r14 & r17
            if (r17 != 0) goto L_0x00e0
            boolean r17 = r6.OooO0oO(r9)
            if (r17 == 0) goto L_0x00dd
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L_0x00cb
        L_0x00dd:
            r17 = 524288(0x80000, float:7.34684E-40)
            goto L_0x00cb
        L_0x00e0:
            r1 = r15 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x00e8
            r17 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 | r17
        L_0x00e8:
            r3 = r15 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L_0x00f0
            r17 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 | r17
        L_0x00f0:
            r4 = r15 & 512(0x200, float:7.175E-43)
            if (r4 == 0) goto L_0x00fa
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r0 = r0 | r4
            r5 = r58
            goto L_0x010d
        L_0x00fa:
            r4 = 1879048192(0x70000000, float:1.58456325E29)
            r4 = r4 & r14
            r5 = r58
            if (r4 != 0) goto L_0x010d
            boolean r4 = r6.OooO0o0(r5)
            if (r4 == 0) goto L_0x010a
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x010c
        L_0x010a:
            r4 = 268435456(0x10000000, float:2.5243549E-29)
        L_0x010c:
            r0 = r0 | r4
        L_0x010d:
            r4 = r15 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L_0x0114
            r4 = r62 | 6
            goto L_0x0126
        L_0x0114:
            r4 = r62 & 14
            if (r4 != 0) goto L_0x0124
            boolean r4 = r6.OooO0o0(r13)
            if (r4 == 0) goto L_0x0120
            r4 = 4
            goto L_0x0121
        L_0x0120:
            r4 = 2
        L_0x0121:
            r4 = r62 | r4
            goto L_0x0126
        L_0x0124:
            r4 = r62
        L_0x0126:
            r5 = r15 & 384(0x180, float:5.38E-43)
            r7 = 384(0x180, float:5.38E-43)
            if (r5 != r7) goto L_0x0150
            r5 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r5 = r5 & r0
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r7) goto L_0x0150
            r4 = r4 & 11
            r5 = 2
            if (r4 != r5) goto L_0x0150
            boolean r4 = r6.OoooO0()
            if (r4 != 0) goto L_0x0141
            goto L_0x0150
        L_0x0141:
            r6.o0OoOo0()
            r5 = r51
            r40 = r52
            r7 = r53
            r10 = r56
            r11 = r57
            goto L_0x0505
        L_0x0150:
            r6.o00O0O()
            r4 = r14 & 1
            oOOO0O0O.o000000o.OyIbF7L6XB r7 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            if (r4 == 0) goto L_0x0180
            boolean r4 = r6.Oooo0oO()
            if (r4 == 0) goto L_0x0166
            goto L_0x0180
        L_0x0166:
            r6.o0OoOo0()
            if (r1 == 0) goto L_0x016d
            r0 = r0 & r17
        L_0x016d:
            if (r3 == 0) goto L_0x0173
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r0 & r1
        L_0x0173:
            r12 = r51
            r40 = r52
            r5 = r53
            r4 = r56
            r3 = r57
            r17 = r0
            goto L_0x01db
        L_0x0180:
            if (r2 == 0) goto L_0x0184
            r2 = r7
            goto L_0x0186
        L_0x0184:
            r2 = r51
        L_0x0186:
            if (r12 == 0) goto L_0x018b
            r4 = 5
            float r4 = (float) r4
            goto L_0x018d
        L_0x018b:
            r4 = r52
        L_0x018d:
            if (r16 == 0) goto L_0x0193
            r12 = 30
            float r12 = (float) r12
            goto L_0x0195
        L_0x0193:
            r12 = r53
        L_0x0195:
            if (r1 == 0) goto L_0x01a4
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            java.lang.Object r1 = r6.OooOOOO(r1)
            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
            r0 = r0 & r17
            goto L_0x01a6
        L_0x01a4:
            r1 = r56
        L_0x01a6:
            if (r3 == 0) goto L_0x01d8
            r3 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.Object r3 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r6, r3, r5)
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r5) goto L_0x01bf
            kotlin.coroutines.EmptyCoroutineContext r3 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r3 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r3, r6)
            androidx.compose.runtime.R7N8DF4OVS r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r3, r6)
        L_0x01bf:
            r5 = 0
            r6.OooOo(r5)
            androidx.compose.runtime.R7N8DF4OVS r3 = (androidx.compose.runtime.R7N8DF4OVS) r3
            oOOO0O0O.oO0oOoO0.OooOo0 r3 = r3.eyd3OXAZgV()
            r6.OooOo(r5)
            r5 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r0 = r0 & r5
        L_0x01d0:
            r17 = r0
            r40 = r4
            r5 = r12
            r4 = r1
            r12 = r2
            goto L_0x01db
        L_0x01d8:
            r3 = r57
            goto L_0x01d0
        L_0x01db:
            r6.OooOoO0()
            r2 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r6.o0ooOO0(r2)
            java.lang.Object r0 = r6.OooooOo()
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            oOOO0O0O.o00oO0o.Oooo00o r2 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            if (r0 != r1) goto L_0x0204
            long r0 = oOOO0O0O.o000Ooo.C1488OyIbF7L6XB.Zero
            r51 = r3
            oOOO0O0O.o000Ooo.OyIbF7L6XB r3 = new oOOO0O0O.o000Ooo.OyIbF7L6XB
            r3.<init>(r0)
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r3, r2)
            r6.o000000(r0)
        L_0x0202:
            r1 = 0
            goto L_0x0207
        L_0x0204:
            r51 = r3
            goto L_0x0202
        L_0x0207:
            r6.OooOo(r1)
            r3 = r0
            oOOO0O0O.o00oO0o.Oooo0oO r3 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r3
            r1 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r1)
            boolean r0 = r6.OooO0oO(r4)
            java.lang.Object r1 = r6.OooooOo()
            if (r0 != 0) goto L_0x0226
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x0224
            goto L_0x0226
        L_0x0224:
            r2 = 0
            goto L_0x0230
        L_0x0226:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r0, r2)
            r6.o000000(r1)
            goto L_0x0224
        L_0x0230:
            r6.OooOo(r2)
            oOOO0O0O.o00oO0o.Oooo0oO r1 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r1
            java.lang.Object[] r0 = new java.lang.Object[r2]
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$h r18 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$h.a
            r19 = 6
            r20 = 0
            r21 = 3080(0xc08, float:4.316E-42)
            r52 = r1
            r1 = r20
            r16 = r2
            r20 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r2 = r18
            r41 = r51
            r42 = r3
            r3 = r6
            r43 = r4
            r4 = r21
            r44 = r5
            r10 = r16
            r11 = r20
            r5 = r19
            java.lang.Object r0 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r0, r1, r2, r3, r4, r5)
            oOOO0O0O.o00oO0o.Oooo0oO r0 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r0
            double r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r59)
            float r1 = (float) r1
            double r2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r58)
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r1 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo0o(r1, r2)
            r6.o0ooOO0(r11)
            java.lang.Object r2 = r6.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r3) goto L_0x028e
            androidx.compose.animation.core.HISPj7KHQ7 r2 = oOOO0O0O.o00O0O.SJowARcXwM.Wja3o2vx62(r1)
            r6.o000000(r2)
        L_0x028e:
            r6.OooOo(r10)
            r1 = r2
            androidx.compose.animation.core.HISPj7KHQ7 r1 = (androidx.compose.animation.core.HISPj7KHQ7) r1
            java.lang.Object r2 = r1.OooO00o()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.setValue(r2)
            java.lang.Object r0 = r52.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            oOOO0O0O.oO0oO00o.OooO0oO r2 = new oOOO0O0O.oO0oO00o.OooO0oO
            r2.<init>(r13)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$a r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$a
            r4 = 0
            r5 = r52
            r3.<init>(r1, r13, r5, r4)
            oOOO0O0O.o00oO0o.C3017OooOo.DxDJysLV5r(r0, r2, r3, r6)
            oOOO0O0O.oO0oO00o.OooO0oO r0 = new oOOO0O0O.oO0oO00o.OooO0oO
            r0.<init>(r13)
            oOOO0O0O.oO0oO00o.OooO0oO r2 = new oOOO0O0O.oO0oO00o.OooO0oO
            r2.<init>(r13)
            r3 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r6.o0ooOO0(r3)
            boolean r2 = r6.OooO0oO(r2)
            boolean r3 = r6.OooO0oO(r8)
            r2 = r2 | r3
            java.lang.Object r3 = r6.OooooOo()
            if (r2 != 0) goto L_0x02e3
            java.lang.Object r2 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r2) goto L_0x02eb
        L_0x02e3:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$b r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$b
            r3.<init>(r13, r8, r4)
            r6.o000000(r3)
        L_0x02eb:
            r6.OooOo(r10)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r0, r3, r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$3 r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$RewardedCountDownTimerCustom$3
            r3 = r41
            r2 = r43
            r0.<init>(r2, r3, r1, r5)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r2, r0, r6)
            oOOO0O0O.o000000o.eyd3OXAZgV r0 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OyIbF7L6XB()
            r5 = 8
            float r5 = (float) r5
            oOOO0O0O.OooooOo.OooO0O0 r5 = androidx.compose.foundation.layout.Wja3o2vx62.OooO0Oo(r5)
            r11 = 693286680(0x2952b718, float:4.6788176E-14)
            r6.o0ooOO0(r11)
            oOOO0O0O.o0000OO.OooOOO0 r0 = androidx.compose.foundation.layout.C0297OooO0oo.HISPj7KHQ7(r5, r0, r6)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r11 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r6, r5)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r11 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r11
            oOOO0O0O.o00oO0o.OoooOo0 r4 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r4 = r6.OooOOOO(r4)
            androidx.compose.ui.unit.LayoutDirection r4 = (androidx.compose.ui.unit.LayoutDirection) r4
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r5 = r6.OooOOOO(r5)
            oOOO0O0O.o0000Oo0.o00O0O r5 = (oOOO0O0O.o0000Oo0.o00O0O) r5
            androidx.compose.ui.node.HISPj7KHQ7 r16 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r16.getClass()
            kotlin.jvm.functions.Function0 r10 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            r43 = r2
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r12)
            r53 = r3
            oOOO0O0O.o00oO0o.DxDJysLV5r r3 = r6.Oooo00O()
            boolean r3 = r3 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r3 == 0) goto L_0x0537
            r6.o0OOO0o()
            boolean r3 = r6.Oooo()
            if (r3 == 0) goto L_0x0357
            r6.OooOOOo(r10)
            goto L_0x035a
        L_0x0357:
            r6.o00000()
        L_0x035a:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r6, r6, r0, r6, r11)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r4, r0, r6)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r5, r0, r6)
            r6.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r6)
            r3 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r4 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r4, r2, r0, r6, r3)
            r0 = -678309503(0xffffffffd791d181, float:-3.20657997E14)
            r6.o0ooOO0(r0)
            java.lang.String r0 = java.lang.Integer.toUnsignedString(r59)
            java.lang.String r2 = "[SECONDS_LEFT]"
            java.lang.String r16 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r9, r2, r0, r4)
            long r20 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.Wja3o2vx62
            int r0 = oOOO0O0O.o000O0o.cWbN6pumKk.Start
            r2 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r2)
            java.lang.String r4 = "custom_countdown_timer_text"
            boolean r5 = r6.OooO0oO(r4)
            java.lang.Object r10 = r6.OooooOo()
            if (r5 != 0) goto L_0x03a8
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r10 != r5) goto L_0x03a6
            goto L_0x03a8
        L_0x03a6:
            r4 = 0
            goto L_0x03b1
        L_0x03a8:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$c r10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$c
            r10.<init>(r4)
            r6.o000000(r10)
            goto L_0x03a6
        L_0x03b1:
            r6.OooOo(r4)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r7, r4, r10)
            oOOO0O0O.o000O0o.cWbN6pumKk r4 = new oOOO0O0O.o000O0o.cWbN6pumKk
            r4.<init>(r0)
            int r0 = r17 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r37 = r0
            r34 = 0
            r35 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 2
            r38 = 3072(0xc00, float:4.305E-42)
            r39 = 56816(0xddf0, float:7.9616E-41)
            r17 = r5
            r18 = r49
            r28 = r4
            r36 = r6
            androidx.compose.material.C0341Ooooo00.eyd3OXAZgV(r16, r17, r18, r20, r22, r23, r24, r25, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            oOOO0O0O.o000000o.DxDJysLV5r r0 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            r4 = r44
            oOOO0O0O.o000000o.OooO0O0 r5 = androidx.compose.foundation.layout.OooO.OooO0O0(r7, r4)
            r10 = 2
            float r10 = (float) r10
            oOOO0O0O.o000000o.OooO0O0 r5 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.Oooo0oO(r5, r10)
            r6.o0ooOO0(r2)
            r10 = r42
            boolean r11 = r6.OooO0oO(r10)
            java.lang.Object r3 = r6.OooooOo()
            if (r11 != 0) goto L_0x0415
            java.lang.Object r11 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r11) goto L_0x0413
            goto L_0x0415
        L_0x0413:
            r11 = 0
            goto L_0x041e
        L_0x0415:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$d r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$d
            r3.<init>(r10)
            r6.o000000(r3)
            goto L_0x0413
        L_0x041e:
            r6.OooOo(r11)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            oOOO0O0O.o000000o.OooO0O0 r3 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOOoo(r5, r3)
            r57 = r3
            long r2 = oOOO0O0O.o00000Oo.OooOO0O.White
            r5 = 1063675494(0x3f666666, float:0.9)
            long r2 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r2, r5)
            oOOO0O0O.ooOO.R7N8DF4OVS r5 = oOOO0O0O.ooOO.C3551cWbN6pumKk.Wja3o2vx62()
            r11 = r57
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r11, r2, r5)
            r3 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r3)
            java.lang.String r3 = "custom_timer_container"
            boolean r5 = r6.OooO0oO(r3)
            java.lang.Object r11 = r6.OooooOo()
            if (r5 != 0) goto L_0x0459
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r11 != r5) goto L_0x0457
            goto L_0x0459
        L_0x0457:
            r3 = 0
            goto L_0x0462
        L_0x0459:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$e r11 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$e
            r11.<init>(r3)
            r6.o000000(r11)
            goto L_0x0457
        L_0x0462:
            r6.OooOo(r3)
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r2, r3, r11)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r6.o0ooOO0(r5)
            oOOO0O0O.o0000OO.OooOOO0 r0 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r0, r3, r6)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r6, r3)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r3 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r3
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r5 = r6.OooOOOO(r5)
            androidx.compose.ui.unit.LayoutDirection r5 = (androidx.compose.ui.unit.LayoutDirection) r5
            oOOO0O0O.o00oO0o.OoooOo0 r11 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r11 = r6.OooOOOO(r11)
            oOOO0O0O.o0000Oo0.o00O0O r11 = (oOOO0O0O.o0000Oo0.o00O0O) r11
            r44 = r4
            kotlin.jvm.functions.Function0 r4 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r8 = r6.Oooo00O()
            boolean r8 = r8 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r8 == 0) goto L_0x0532
            r6.o0OOO0o()
            boolean r8 = r6.Oooo()
            if (r8 == 0) goto L_0x04b1
            r6.OooOOOo(r4)
            goto L_0x04b4
        L_0x04b1:
            r6.o00000()
        L_0x04b4:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r6, r6, r0, r6, r3)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r5, r0, r6)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r11, r0, r6)
            r6.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r6)
            r3 = 0
            r4 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r3, r2, r0, r6, r4)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r6.o0ooOO0(r0)
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.BsUTWEAMAI(r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$f r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$f
            r16 = r2
            r17 = r47
            r19 = r40
            r20 = r1
            r21 = r49
            r23 = r10
            r16.<init>(r17, r19, r20, r21, r23)
            r1 = 6
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r0, r2, r6, r1)
            r0 = 1
            r1 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r6, r1, r1, r0, r1)
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r6, r1, r1, r1, r0)
            r6.OooOo(r1)
            r6.OooOo(r1)
            r11 = r53
            r5 = r12
            r10 = r43
            r7 = r44
        L_0x0505:
            androidx.compose.runtime.OooO0Oo r12 = r6.OooOoo0()
            if (r12 != 0) goto L_0x050c
            goto L_0x0531
        L_0x050c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$g r8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerCustomKt$g
            r0 = r8
            r1 = r47
            r3 = r49
            r6 = r40
            r45 = r8
            r8 = r54
            r9 = r55
            r46 = r12
            r12 = r58
            r13 = r59
            r14 = r61
            r15 = r62
            r16 = r63
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r1 = r45
            r0 = r46
            r0.OooOoO0(r1)
        L_0x0531:
            return
        L_0x0532:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        L_0x0537:
            r0 = 0
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOoo0(long, long, oOOO0O0O.o000000o.OooO0O0, float, float, kotlin.jvm.functions.Function0, java.lang.String, androidx.lifecycle.LifecycleOwner, oOOO0O0O.oO0oOoO0.OooOo0, int, int, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int, int):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0056 A[SYNTHETIC, Splitter:B:17:0x0056] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object OooOooo(com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62 r7, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            boolean r0 = r9 instanceof com.moloco.sdk.internal.publisher.nativead.parser.c$a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.moloco.sdk.internal.publisher.nativead.parser.c$a r0 = (com.moloco.sdk.internal.publisher.nativead.parser.c$a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.c = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.nativead.parser.c$a r0 = new com.moloco.sdk.internal.publisher.nativead.parser.c$a
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.f6335b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r7 = r0.a
            com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62 r7 = (com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0050
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.String r9 = r7.eyd3OXAZgV
            r0.a = r7
            r0.c = r3
            r8.getClass()
            kotlinx.coroutines.eyd3OXAZgV r2 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$b r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.j$b
            r4 = 0
            r3.<init>(r9, r8, r4)
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r2, r3, r0)
            if (r9 != r1) goto L_0x0050
            return r1
        L_0x0050:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.cWbN6pumKk) r9
            boolean r8 = r9 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS
            if (r8 == 0) goto L_0x009c
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE     // Catch:{ Exception -> 0x0085 }
            java.lang.String r1 = "PrepareNativeAssets"
            java.lang.String r2 = "Successfully loaded image asset media"
            r3 = 0
            r4 = 0
            r5 = 12
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r0, r1, r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x0085 }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS r9 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.R7N8DF4OVS) r9     // Catch:{ Exception -> 0x0085 }
            java.io.File r8 = r9.HISPj7KHQ7     // Catch:{ Exception -> 0x0085 }
            java.lang.String r8 = r8.getAbsolutePath()     // Catch:{ Exception -> 0x0085 }
            java.lang.String r9 = "mediaCacheResult.file.absolutePath"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r9)     // Catch:{ Exception -> 0x0085 }
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch:{ Exception -> 0x0085 }
            java.lang.String r9 = "parse(this)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r9)     // Catch:{ Exception -> 0x0085 }
            com.moloco.sdk.internal.OooOO0o r9 = new com.moloco.sdk.internal.OooOO0o
            com.moloco.sdk.internal.publisher.nativead.model.OooO00o r0 = new com.moloco.sdk.internal.publisher.nativead.model.OooO00o
            r0.<init>(r7, r8)
            r9.<init>(r0)
            goto L_0x00b1
        L_0x0085:
            r7 = move-exception
            r3 = r7
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.String r2 = "Failed to prepare image asset"
            r4 = 0
            java.lang.String r1 = "PrepareNativeAssets"
            r5 = 8
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.OooOO0O r7 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r8 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_IMAGE_PREPARE_ASSET_UNKNOWN_ERROR
            r7.<init>(r8)
            return r7
        L_0x009c:
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r3 = 0
            r4 = 0
            java.lang.String r1 = "PrepareNativeAssets"
            java.lang.String r2 = "Failed to fetch image asset media"
            r5 = 12
            r6 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.OooOO0O r9 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_IMAGE_ASSET_MEDIA_FETCH_ERROR
            r9.<init>(r7)
        L_0x00b1:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooOo.C5505OooOOO0.OooOooo(com.moloco.sdk.internal.publisher.nativead.model.Wja3o2vx62, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static void Oooo(boolean z, String str, long j, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, Long.valueOf(j), obj));
        }
    }

    public static final String Oooo0(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Oooo000(com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r r11, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV r12, long r13, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            boolean r0 = r15 instanceof com.moloco.sdk.internal.publisher.nativead.parser.c$f
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.moloco.sdk.internal.publisher.nativead.parser.c$f r0 = (com.moloco.sdk.internal.publisher.nativead.parser.c$f) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.e = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.internal.publisher.nativead.parser.c$f r0 = new com.moloco.sdk.internal.publisher.nativead.parser.c$f
            r0.<init>(r15)
        L_0x0018:
            java.lang.Object r15 = r0.d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.e
            java.lang.String r3 = "Failed to fetch video asset media: "
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0047
            if (r2 == r5) goto L_0x0038
            if (r2 != r4) goto L_0x0030
            java.lang.Object r11 = r0.a
            com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r r11 = (com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x008d
        L_0x0030:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x0038:
            long r13 = r0.c
            java.lang.Object r11 = r0.f6341b
            r12 = r11
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV) r12
            java.lang.Object r11 = r0.a
            com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r r11 = (com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            goto L_0x0060
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r15)
            java.lang.String r15 = r11.eyd3OXAZgV
            r0.a = r11
            r0.f6341b = r12
            r0.c = r13
            r0.e = r5
            r2 = r12
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO) r2
            java.lang.String r6 = "UNKNOWN_MTID"
            java.lang.Object r15 = r2.OyIbF7L6XB(r15, r6, r5, r0)
            if (r15 != r1) goto L_0x0060
            return r1
        L_0x0060:
            com.moloco.sdk.internal.OooOOO0 r15 = (com.moloco.sdk.internal.OooOOO0) r15
            boolean r2 = r15 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r2 == 0) goto L_0x00e0
            long r13 = oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7.R7N8DF4OVS(r13)
            double r13 = (double) r13
            r5 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r13 = r13 * r5
            kotlin.time.DurationUnit r2 = kotlin.time.DurationUnit.MILLISECONDS
            long r13 = oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV.R7N8DF4OVS(r13, r2)
            com.moloco.sdk.internal.OooOO0o r15 = (com.moloco.sdk.internal.C6861OooOO0o) r15
            java.lang.Object r15 = r15.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r15 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r15
            r0.a = r11
            r2 = 0
            r0.f6341b = r2
            r0.e = r4
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO r12 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OooO0OO) r12
            java.lang.Object r15 = r12.SJowARcXwM(r15, r13, r0)
            if (r15 != r1) goto L_0x008d
            return r1
        L_0x008d:
            com.moloco.sdk.internal.OooOOO0 r15 = (com.moloco.sdk.internal.OooOOO0) r15
            boolean r12 = r15 instanceof com.moloco.sdk.internal.C6861OooOO0o
            if (r12 == 0) goto L_0x00b2
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 12
            r10 = 0
            java.lang.String r5 = "PrepareNativeAssets"
            java.lang.String r6 = "Successfully loaded video asset media"
            r7 = 0
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r4, r5, r6, r7, r8, r9, r10)
            com.moloco.sdk.internal.OooOO0o r12 = new com.moloco.sdk.internal.OooOO0o
            com.moloco.sdk.internal.publisher.nativead.model.OooO0OO r13 = new com.moloco.sdk.internal.publisher.nativead.model.OooO0OO
            com.moloco.sdk.internal.OooOO0o r15 = (com.moloco.sdk.internal.C6861OooOO0o) r15
            java.lang.Object r14 = r15.HISPj7KHQ7
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 r14 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) r14
            r13.<init>(r11, r14)
            r12.<init>(r13)
            goto L_0x00d9
        L_0x00b2:
            boolean r11 = r15 instanceof com.moloco.sdk.internal.OooOO0O
            if (r11 == 0) goto L_0x00da
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r3)
            com.moloco.sdk.internal.OooOO0O r15 = (com.moloco.sdk.internal.OooOO0O) r15
            java.lang.Object r12 = r15.HISPj7KHQ7
            r11.append(r12)
            java.lang.String r6 = r11.toString()
            r9 = 12
            r10 = 0
            java.lang.String r5 = "PrepareNativeAssets"
            r7 = 0
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r4, r5, r6, r7, r8, r9, r10)
            com.moloco.sdk.internal.OooOO0O r12 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r11 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_VIDEO_ASSET_MEDIA_NOT_ENOUGH_ERROR
            r12.<init>(r11)
        L_0x00d9:
            return r12
        L_0x00da:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L_0x00e0:
            boolean r11 = r15 instanceof com.moloco.sdk.internal.OooOO0O
            if (r11 == 0) goto L_0x0108
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r3)
            com.moloco.sdk.internal.OooOO0O r15 = (com.moloco.sdk.internal.OooOO0O) r15
            java.lang.Object r12 = r15.HISPj7KHQ7
            r11.append(r12)
            java.lang.String r6 = r11.toString()
            r9 = 12
            r10 = 0
            java.lang.String r5 = "PrepareNativeAssets"
            r7 = 0
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.warn$default(r4, r5, r6, r7, r8, r9, r10)
            com.moloco.sdk.internal.OooOO0O r11 = new com.moloco.sdk.internal.OooOO0O
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r12 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.NATIVE_AD_VIDEO_ASSET_MEDIA_FETCH_ERROR
            r11.<init>(r12)
            return r11
        L_0x0108:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoooOo.C5505OooOOO0.Oooo000(com.moloco.sdk.internal.publisher.nativead.model.DxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.eyd3OXAZgV, long, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static void Oooo00O(Animator animator) {
        animator.resume();
    }

    public static String Oooo00o(int i, int i2, String str) {
        if (i < 0) {
            return C6676OooO0o.o0Oo0oo("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return C6676OooO0o.o0Oo0oo("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "negative size: "));
    }

    public static void Oooo0O0(int i, int i2, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }

    public static void Oooo0OO(int i, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, Integer.valueOf(i)));
        }
    }

    public static void Oooo0o(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void Oooo0o0(Object obj, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, obj));
        }
    }

    public static void Oooo0oO(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void Oooo0oo(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, Long.valueOf(j)));
        }
    }

    public static void OoooO(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(Oooo00o(i, i2, FirebaseAnalytics.Param.INDEX));
        }
    }

    public static void OoooO0(int i, int i2) {
        String str;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                str = C6676OooO0o.o0Oo0oo("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i));
            } else if (i2 >= 0) {
                str = C6676OooO0o.o0Oo0oo("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i), Integer.valueOf(i2));
            } else {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "negative size: "));
            }
            throw new IndexOutOfBoundsException(str);
        }
    }

    public static void OoooO00(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(C6676OooO0o.o0Oo0oo(str, obj, obj2));
        }
    }

    public static void OoooO0O(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(String.valueOf(obj2));
        }
    }

    public static void OoooOO0(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? Oooo00o(i, i3, "start index") : (i2 < 0 || i2 > i3) ? Oooo00o(i2, i3, "end index") : C6676OooO0o.o0Oo0oo("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void OoooOOO(int i, String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(C6676OooO0o.o0Oo0oo(str, Integer.valueOf(i)));
        }
    }

    public static void OoooOOo(Object obj, String str, boolean z) {
        if (!z) {
            throw new IllegalStateException(C6676OooO0o.o0Oo0oo(str, obj));
        }
    }

    public static void OoooOo0(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void OoooOoO(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void OoooOoo(boolean z, String str, long j) {
        if (!z) {
            throw new IllegalStateException(C6676OooO0o.o0Oo0oo(str, Long.valueOf(j)));
        }
    }

    public static boolean Ooooo00(View view) {
        return view != null && view.getVisibility() == 0;
    }

    public static void Ooooo0o(int i, long[] jArr, long[] jArr2) {
        jArr2[i] = jArr[0];
        jArr2[i + 1] = jArr[1];
        jArr2[i + 2] = jArr[2];
        jArr2[i + 3] = jArr[3];
        jArr2[i + 4] = jArr[4];
        jArr2[i + 5] = jArr[5];
        jArr2[i + 6] = jArr[6];
        jArr2[i + 7] = jArr[7];
        jArr2[i + 8] = jArr[8];
    }

    public static Hashtable OooooO0(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    public static File OooooOO(Context context, String str, String str2) {
        try {
            File file = new File(context.getCacheDir(), "temp_print");
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "temp_print_" + System.currentTimeMillis() + ".pdf");
            try {
                C7386Wja3o2vx62 OooOOO = C7386Wja3o2vx62.OooOOO(new File(str), str2);
                OooOOO.OooOOoo();
                OooOOO.OooOOOo(file2);
                OooOOO.close();
                return file2;
            } catch (Exception e) {
                try {
                    OooooOo(context, str, file2, str2);
                    return file2;
                } catch (Exception e2) {
                    e.printStackTrace();
                    e2.printStackTrace();
                    return null;
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public static void OooooOo(Context context, String str, File file, String str2) {
        MuPDFCore muPDFCore = new MuPDFCore(context, str);
        boolean authenticatePassword = muPDFCore.authenticatePassword(str2);
        muPDFCore.onDestroy();
        if (authenticatePassword) {
            o000000O o000000o = new o000000O(str, str2.getBytes());
            new o00000O0(o000000o, new FileOutputStream(file)).HISPj7KHQ7();
            o000000o.R7N8DF4OVS();
            return;
        }
        throw new Exception("Invalid password");
    }

    public static final void Oooooo(C8787OooOo oooOo, C8768OooO oooO) {
        try {
            IOException iOException = null;
            for (C8787OooOo oooOo2 : oooO.SJowARcXwM(oooOo)) {
                try {
                    if (oooO.OooO00o(oooOo2).BsUTWEAMAI()) {
                        Oooooo(oooOo2, oooO);
                    }
                    oooO.BsUTWEAMAI(oooOo2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static void OoooooO(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            try {
                Runtime runtime = Runtime.getRuntime();
                runtime.exec("find " + str + " -xdev -mindepth 1 -delete");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean Ooooooo(Class cls, Method method) {
        C8255OooO0o0.OooOOO0(cls, "clazz");
        return method.getReturnType().equals(cls);
    }

    public static String o0000(String str) {
        String property = System.getProperty("file.separator");
        if (property == null) {
            property = RemoteSettings.FORWARD_SLASH_STRING;
        }
        int lastIndexOf = str.lastIndexOf(property);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        int lastIndexOf2 = str.lastIndexOf(".");
        return lastIndexOf2 == -1 ? str : str.substring(0, lastIndexOf2);
    }

    public static boolean o00000(oOOO0O0O.oOOOOOoo.eyd3OXAZgV eyd3oxazgv, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            eyd3oxazgv.onNext(obj);
            if (atomicInteger.decrementAndGet() == 0) {
                return true;
            }
            atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
        }
        return false;
    }

    public static void o000000(C8081OooO0Oo oooO0Oo, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.tryAddThrowableOrReport(th) && atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(oooO0Oo);
        }
    }

    public static void o000000O(oOOO0O0O.oOOOOOoo.eyd3OXAZgV eyd3oxazgv, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicThrowable.tryAddThrowableOrReport(th) && atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
        }
    }

    public static void o000000o(C8081OooO0Oo oooO0Oo, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            oooO0Oo.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                atomicThrowable.tryTerminateConsumer(oooO0Oo);
            }
        }
    }

    public static void o00000O(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            j = Math.max(j, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, 0});
        ofInt.setDuration(j);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    public static void o00000O0(Context context, File file, String str, long j, oOOO0O0O.Oooo0.DxDJysLV5r dxDJysLV5r) {
        if (file != null) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            int i = OpeningDocumentActivity.o0000OO;
            C8275HISPj7KHQ7.Oooo0o(context, new C6379OyIbF7L6XB(context, file, j, str, dxDJysLV5r, activity));
        }
    }

    public static void o00000OO(Activity activity, String str, String str2) {
        boolean z;
        if (activity != null) {
            try {
                MuPDFCore muPDFCore = new MuPDFCore(activity, str);
                z = muPDFCore.authenticatePassword(str2);
                muPDFCore.stopAlerts();
                muPDFCore.onDestroy();
            } catch (Exception unused) {
                z = true;
            }
            if (z) {
                try {
                    File OooooOO = OooooOO(activity, str, str2);
                    if (OooooOO == null || !OooooOO.exists()) {
                        Toast.makeText(activity, "Failed to prepare PDF for printing.", 1).show();
                        return;
                    }
                    C8258OooOO0.OooOo(activity, FileProvider.getUriForFile(activity, "com.pdf.read.view.pdfreader.pdfviewer.editor.provider", OooooOO));
                    new Handler(Looper.getMainLooper()).postDelayed(new C4299cWbN6pumKk(OooooOO, 14), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(activity, "Failed to prepare PDF for printing: " + e.getMessage(), 1).show();
                }
            } else {
                Toast.makeText(activity, R.string.incorrect_password, 0).show();
            }
        }
    }

    public static void o00000Oo(Activity activity, String str, String str2) {
        boolean z;
        if (activity != null && !activity.isFinishing()) {
            if (TextUtils.isEmpty(str)) {
                C8255OooO0o0.OooooO0(activity, R.string.error_invalid_file_path, 0);
                return;
            }
            File file = new File(str);
            if (!file.exists()) {
                C8255OooO0o0.OooooO0(activity, R.string.error_file_not_found, 0);
            } else if (!file.canRead()) {
                C8255OooO0o0.OooooO0(activity, R.string.error_cannot_read_file, 0);
            } else {
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(activity, str);
                    z = muPDFCore.needsPassword();
                    muPDFCore.stopAlerts();
                    muPDFCore.onDestroy();
                } catch (Exception unused) {
                    z = true;
                }
                if (z) {
                    try {
                        o00000OO(activity, str, str2);
                    } catch (Exception unused2) {
                        C8255OooO0o0.OooooO0(activity, R.string.error_print_preparation_failed, 0);
                    }
                } else {
                    try {
                        C8258OooOO0.OooOo(activity, FileProvider.getUriForFile(activity, "com.pdf.read.view.pdfreader.pdfviewer.editor.provider", file));
                    } catch (IllegalArgumentException unused3) {
                        C8255OooO0o0.OooooO0(activity, R.string.error_cannot_print_location, 1);
                    } catch (Exception unused4) {
                        C8255OooO0o0.OooooO0(activity, R.string.error_unable_to_print, 0);
                    }
                }
            }
        }
    }

    public static final Cursor o00000o0(androidx.room.BsUTWEAMAI bsUTWEAMAI, C2484OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, UserDataStore.DATE_OF_BIRTH);
        bsUTWEAMAI.DxDJysLV5r();
        bsUTWEAMAI.BsUTWEAMAI();
        return bsUTWEAMAI.OooO0o().getWritableDatabase().Oooo0O0(oooOooO);
    }

    public static final void o00000oO(C7750eyd3OXAZgV eyd3oxazgv, C7739HISPj7KHQ7 hISPj7KHQ7, int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (i <= hISPj7KHQ7.cWbN6pumKk() - hISPj7KHQ7.OooO0O0()) {
            ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
            int OyIbF7L6XB = eyd3oxazgv.OyIbF7L6XB();
            if (eyd3oxazgv.OooO0O0() - OyIbF7L6XB >= i) {
                C9763eyd3OXAZgV.eyd3OXAZgV(SJowARcXwM, hISPj7KHQ7.SJowARcXwM(), OyIbF7L6XB, i, hISPj7KHQ7.OooO0O0());
                hISPj7KHQ7.HISPj7KHQ7(i);
                Unit unit = Unit.INSTANCE;
                eyd3oxazgv.eyd3OXAZgV(i);
                return;
            }
            throw new EOFException(C0810OooO0o.OooO0Oo("Not enough bytes to read a buffer content of size ", i, '.'));
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public static final void o00000oo(C7750eyd3OXAZgV eyd3oxazgv, byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "destination");
        ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
        int OyIbF7L6XB = eyd3oxazgv.OyIbF7L6XB();
        if (eyd3oxazgv.OooO0O0() - OyIbF7L6XB >= i2) {
            C8255OooO0o0.OooOOO0(SJowARcXwM, "$this$copyTo");
            if (!SJowARcXwM.hasArray() || SJowARcXwM.isReadOnly()) {
                SJowARcXwM.duplicate().get(bArr, i, i2);
            } else {
                System.arraycopy(SJowARcXwM.array(), SJowARcXwM.arrayOffset() + OyIbF7L6XB, bArr, i, i2);
            }
            Unit unit = Unit.INSTANCE;
            eyd3oxazgv.eyd3OXAZgV(i2);
            return;
        }
        throw new EOFException(C0810OooO0o.OooO0Oo("Not enough bytes to read a byte array of size ", i2, '.'));
    }

    public static final String o0000O(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        String name = obj.getClass().isAnonymousClass() ? obj.getClass().getName() : obj.getClass().getSimpleName();
        return name + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static void o0000O0(int i, Activity activity, MasterDocsEntity masterDocsEntity, C6412SJowARcXwM sJowARcXwM) {
        if (activity != null) {
            C6472OooO0Oo oooO0Oo = new C6472OooO0Oo(i, activity, masterDocsEntity, sJowARcXwM);
            Window window = oooO0Oo.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setLayout(-1, -2);
            }
            oooO0Oo.show();
        }
    }

    public static void o0000O00(Class cls) {
        String name = cls.getName();
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(new ProtocolViolationException(C2371HISPj7KHQ7.OooO00o("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public static void o0000O0O(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) view.getHeight(), 0.0f);
        translateAnimation.setDuration(200);
        translateAnimation.setAnimationListener(new C6380R7N8DF4OVS(0, view));
        view.startAnimation(translateAnimation);
    }

    public static final void o0000OO(oOOO0O0O.o000OO.OooO0O0 oooO0O0, long j, Function1 function1, boolean z) {
        MotionEvent DxDJysLV5r = oooO0O0.DxDJysLV5r();
        if (DxDJysLV5r != null) {
            int action = DxDJysLV5r.getAction();
            if (z) {
                DxDJysLV5r.setAction(3);
            }
            DxDJysLV5r.offsetLocation(-oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j), -oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j));
            function1.invoke(DxDJysLV5r);
            DxDJysLV5r.offsetLocation(oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(j), oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(j));
            DxDJysLV5r.setAction(action);
            return;
        }
        throw new IllegalArgumentException("The PointerEvent receiver cannot have a null MotionEvent.".toString());
    }

    public static ObjectAnimator o0000OO0(View view) {
        int dimensionPixelOffset = view.getResources().getDimensionPixelOffset(R.dimen.dp_5);
        float f = (float) (-dimensionPixelOffset);
        float f2 = (float) dimensionPixelOffset;
        return ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe(View.TRANSLATION_X, new Keyframe[]{Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.1f, f), Keyframe.ofFloat(0.26f, f2), Keyframe.ofFloat(0.42f, f), Keyframe.ofFloat(0.58f, f2), Keyframe.ofFloat(0.74f, f), Keyframe.ofFloat(0.9f, f2), Keyframe.ofFloat(1.0f, 0.0f)})}).setDuration(500);
    }

    public static final boolean o0000OOO(String str, Function0 function0) {
        C8255OooO0o0.OooOOO0(function0, "block");
        try {
            boolean booleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static void o0000OOo(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf > 0) {
            String substring = str.substring(0, indexOf);
            if (C6845SJowARcXwM.DxDJysLV5r(substring)) {
                if (((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).eyd3OXAZgV(substring) == null) {
                    throw new XMPException("Unknown namespace prefix for qualified name", 102);
                }
                return;
            }
        }
        throw new XMPException("Ill-formed qualified name", 102);
    }

    public static String o0000Oo(String str, String str2) {
        if (str.length() == 0) {
            throw new XMPException("Schema namespace URI is required", 101);
        } else if (str2.charAt(0) == '?' || str2.charAt(0) == '@') {
            throw new XMPException("Top level name must not be a qualifier", 102);
        } else if (str2.indexOf(47) >= 0 || str2.indexOf(91) >= 0) {
            throw new XMPException("Top level name must be simple", 102);
        } else {
            String Wja3o2vx62 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).Wja3o2vx62(str);
            if (Wja3o2vx62 != null) {
                int indexOf = str2.indexOf(58);
                if (indexOf < 0) {
                    o0000Oo0(str2);
                    return Wja3o2vx62.concat(str2);
                }
                o0000Oo0(str2.substring(0, indexOf));
                o0000Oo0(str2.substring(indexOf));
                String substring = str2.substring(0, indexOf + 1);
                String Wja3o2vx622 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).Wja3o2vx62(str);
                if (Wja3o2vx622 == null) {
                    throw new XMPException("Unknown schema namespace prefix", 101);
                } else if (substring.equals(Wja3o2vx622)) {
                    return str2;
                } else {
                    throw new XMPException("Schema namespace URI and prefix mismatch", 101);
                }
            } else {
                throw new XMPException("Unregistered schema namespace URI", 101);
            }
        }
    }

    public static void o0000Oo0(String str) {
        int i = C6845SJowARcXwM.HISPj7KHQ7;
        if (str.length() <= 0 || C6845SJowARcXwM.eyd3OXAZgV(str.charAt(0))) {
            int i2 = 1;
            while (i2 < str.length()) {
                if (C6845SJowARcXwM.Wja3o2vx62(str.charAt(i2))) {
                    i2++;
                }
            }
            return;
        }
        throw new XMPException("Bad XML name", 102);
    }

    public static final void o0000OoO(C7750eyd3OXAZgV eyd3oxazgv, C7739HISPj7KHQ7 hISPj7KHQ7, int i) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "length shouldn't be negative: ").toString());
        } else if (i > hISPj7KHQ7.OooO0O0() - hISPj7KHQ7.OyIbF7L6XB()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "length shouldn't be greater than the source read remaining: ", " > ");
            OooOO0.append(hISPj7KHQ7.OooO0O0() - hISPj7KHQ7.OyIbF7L6XB());
            throw new IllegalArgumentException(OooOO0.toString().toString());
        } else if (i <= eyd3oxazgv.cWbN6pumKk() - eyd3oxazgv.OooO0O0()) {
            ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
            int OooO0O0 = eyd3oxazgv.OooO0O0();
            int cWbN6pumKk = eyd3oxazgv.cWbN6pumKk() - OooO0O0;
            if (cWbN6pumKk >= i) {
                C9763eyd3OXAZgV.eyd3OXAZgV(hISPj7KHQ7.SJowARcXwM(), SJowARcXwM, hISPj7KHQ7.OyIbF7L6XB(), i, OooO0O0);
                hISPj7KHQ7.eyd3OXAZgV(i);
                eyd3oxazgv.HISPj7KHQ7(i);
                return;
            }
            throw new InsufficientSpaceException("buffer readable content", i, cWbN6pumKk);
        } else {
            StringBuilder OooOO02 = C2371HISPj7KHQ7.OooOO0(i, "length shouldn't be greater than the destination write remaining space: ", " > ");
            OooOO02.append(eyd3oxazgv.cWbN6pumKk() - eyd3oxazgv.OooO0O0());
            throw new IllegalArgumentException(OooOO02.toString().toString());
        }
    }

    public static boolean o0000Ooo(oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx62, oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx622) {
        if (wja3o2vx62.size() != wja3o2vx622.size()) {
            return false;
        }
        oOOO0O0O.oOO00OO0.HISPj7KHQ7[] OooO0OO = wja3o2vx62.OooO0OO();
        oOOO0O0O.oOO00OO0.HISPj7KHQ7[] OooO0OO2 = wja3o2vx622.OooO0OO();
        if (OooO0OO.length != OooO0OO2.length) {
            return false;
        }
        for (int i = 0; i != OooO0OO.length; i++) {
            oOOO0O0O.oOO00OO0.HISPj7KHQ7 hISPj7KHQ7 = OooO0OO[i];
            oOOO0O0O.oOO00OO0.HISPj7KHQ7 hISPj7KHQ72 = OooO0OO2[i];
            if (hISPj7KHQ7 != hISPj7KHQ72 && (hISPj7KHQ7 == null || hISPj7KHQ72 == null || !hISPj7KHQ7.OooO0O0().OooO0oO(hISPj7KHQ72.OooO0O0()) || !C6676OooO0o.Oooo00o(hISPj7KHQ7.OooO0OO()).equals(C6676OooO0o.Oooo00o(hISPj7KHQ72.OooO0OO())))) {
                return false;
            }
        }
        return true;
    }

    public static final void o0000o0(C7750eyd3OXAZgV eyd3oxazgv, byte[] bArr, int i, int i2) {
        C8255OooO0o0.OooOOO0(bArr, "source");
        ByteBuffer SJowARcXwM = eyd3oxazgv.SJowARcXwM();
        int OooO0O0 = eyd3oxazgv.OooO0O0();
        int cWbN6pumKk = eyd3oxazgv.cWbN6pumKk() - OooO0O0;
        if (cWbN6pumKk >= i2) {
            ByteBuffer order = ByteBuffer.wrap(bArr, i, i2).slice().order(ByteOrder.BIG_ENDIAN);
            C8255OooO0o0.OooOO0o(order, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
            C9763eyd3OXAZgV.eyd3OXAZgV(order, SJowARcXwM, 0, i2, OooO0O0);
            eyd3oxazgv.HISPj7KHQ7(i2);
            return;
        }
        throw new InsufficientSpaceException("byte array", i2, cWbN6pumKk);
    }

    public static void o0000oO(Context context, File file) {
        try {
            MediaScannerConnection.scanFile(context, new String[]{file.getPath()}, (String[]) null, new C6383cWbN6pumKk(context));
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, context.getString(R.string.toast_error_share_file), 0).show();
        }
    }

    public static Bitmap o0000oo(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        switch (i) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                break;
            case 3:
                matrix.setRotate(180.0f);
                break;
            case 4:
                matrix.setRotate(180.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                break;
            case 7:
                matrix.setRotate(-90.0f);
                matrix.postScale(-1.0f, 1.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                break;
            default:
                return bitmap;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
            return createBitmap;
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void o000OO(View view, View view2) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) (-view.getHeight()), 0.0f);
        translateAnimation.setDuration(200);
        translateAnimation.setAnimationListener(new C6376BsUTWEAMAI(view, view2));
        view.startAnimation(translateAnimation);
    }

    public static void o000OOo(oOOO0O0O.oOOOOOoo.eyd3OXAZgV eyd3oxazgv, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
        }
    }

    public static final void o000oOoO(long j, Orientation orientation) {
        C8255OooO0o0.OooOOO0(orientation, d9.h.n);
        if (orientation == Orientation.Vertical) {
            if (C1483HISPj7KHQ7.SJowARcXwM(j) == Integer.MAX_VALUE) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else if (C1483HISPj7KHQ7.OyIbF7L6XB(j) == Integer.MAX_VALUE) {
            throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
        }
    }

    public static String o00O0O(String str, Object obj, Object obj2) {
        String str2 = "";
        if (str != null && !str2.equals(str)) {
            str2 = str.concat(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
        String valueOf = String.valueOf(obj);
        String valueOf2 = String.valueOf(obj2);
        if (valueOf.equals(valueOf2)) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str2, "expected: ");
            OooOO0o.append(o00Oo0(obj, valueOf));
            OooOO0o.append(" but was: ");
            OooOO0o.append(o00Oo0(obj2, valueOf2));
            return OooOO0o.toString();
        }
        return str2 + "expected:<" + valueOf + "> but was:<" + valueOf2 + ">";
    }

    public static String o00Oo0(Object obj, String str) {
        return C3038OoooO.OooO0o(obj == null ? "null" : obj.getClass().getName(), "<", str, ">");
    }

    public static final C9869SJowARcXwM o00Ooo(androidx.room.BsUTWEAMAI bsUTWEAMAI, boolean z, C9872eyd3OXAZgV eyd3oxazgv) {
        C9863BsUTWEAMAI eyd3OXAZgV;
        C9869SJowARcXwM plus;
        if (!bsUTWEAMAI.OooOOO()) {
            return bsUTWEAMAI.OooO0Oo().getCoroutineContext();
        }
        C2487Oooo00o oooo00o = (C2487Oooo00o) eyd3oxazgv.getContext().get(C2487Oooo00o.o0000OO0);
        return (oooo00o == null || (eyd3OXAZgV = oooo00o.eyd3OXAZgV()) == null || (plus = bsUTWEAMAI.OooO0oO().plus(eyd3OXAZgV)) == null) ? z ? bsUTWEAMAI.OooOO0O() : bsUTWEAMAI.OooO0oO() : plus;
    }

    public static Set o00o0O() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", (Class[]) null).invoke((Object) null, (Object[]) null);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set<Object> set = (Set) invoke;
            for (Object obj : set) {
                if (!(obj instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static final boolean o00oO0O(char c) {
        return '0' <= c && c < ':';
    }

    public static final boolean o00oO0o(char c) {
        return c == 9 || (' ' <= c && c < '0') || ((';' <= c && c < 'A') || (('[' <= c && c < 'a') || ('{' <= c && c < 127)));
    }

    public static void o00ooo(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, (float) view.getHeight());
        translateAnimation.setDuration(200);
        translateAnimation.setAnimationListener(new C6380R7N8DF4OVS(1, view));
        view.startAnimation(translateAnimation);
    }

    public static void o0O0O00(C8081OooO0Oo oooO0Oo, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            atomicThrowable.tryTerminateConsumer(oooO0Oo);
        }
    }

    public static final C3499OooOOO0 o0OO00O(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "optionsBuilder");
        C3498OooOOO oooOOO = new C3498OooOOO();
        function1.invoke(oooOOO);
        return oooOOO.Wja3o2vx62();
    }

    public static boolean o0OOO0o(Method method) {
        return Modifier.isPublic(method.getModifiers());
    }

    public static boolean o0Oo0oo(long[] jArr) {
        for (int i = 0; i < 9; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final void o0OoOo0(C2641eyd3OXAZgV eyd3oxazgv) {
        C2509HISPj7KHQ7 hISPj7KHQ7 = new C2509HISPj7KHQ7(eyd3oxazgv);
        ListBuilder OooOo0o = C8368OooOo0o.OooOo0o();
        C2511SJowARcXwM eyd3OXAZgV = hISPj7KHQ7.o0000("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (eyd3OXAZgV.OooO0O0()) {
            try {
                OooOo0o.add(eyd3OXAZgV.DxDJysLV5r(0));
            } catch (Throwable th) {
                C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV, th);
                throw th;
            }
        }
        Unit unit = Unit.INSTANCE;
        C3607eyd3OXAZgV.OooO0oo(eyd3OXAZgV, (Throwable) null);
        for (String str : OooOo0o.build()) {
            if (C8337OooOOo0.o0ooOOo(str, "room_fts_content_sync_", false)) {
                oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOo0O(hISPj7KHQ7, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final boolean o0ooOO0(char c) {
        return (c >= 0 && c < 9) || (10 <= c && c < ' ') || (('0' <= c && c < ':') || c == ':' || (('a' <= c && c < '{') || (('A' <= c && c < '[') || (127 <= c && c < 256))));
    }

    public static final boolean o0ooOOo(char c) {
        return (c >= 0 && c < '0') || ('J' <= c && c < 256);
    }

    public static boolean o0ooOoO(Constructor constructor) {
        return Modifier.isPublic(constructor.getModifiers());
    }

    public static void oo000o(View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, (float) (-view.getHeight()));
        translateAnimation.setDuration(200);
        translateAnimation.setAnimationListener(new C6376BsUTWEAMAI(view));
        view.startAnimation(translateAnimation);
    }

    public static final int oo0o0Oo(kotlin.random.HISPj7KHQ7 hISPj7KHQ7, C8302SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        if (!sJowARcXwM.isEmpty()) {
            return sJowARcXwM.DxDJysLV5r() < Integer.MAX_VALUE ? hISPj7KHQ7.nextInt(sJowARcXwM.HISPj7KHQ7(), sJowARcXwM.DxDJysLV5r() + 1) : sJowARcXwM.HISPj7KHQ7() > Integer.MIN_VALUE ? hISPj7KHQ7.nextInt(sJowARcXwM.HISPj7KHQ7() - 1, sJowARcXwM.DxDJysLV5r()) + 1 : hISPj7KHQ7.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + sJowARcXwM);
    }

    public static C6853HISPj7KHQ7 ooOO(String str, String str2) {
        int i;
        C6854Wja3o2vx62 wja3o2vx62;
        int i2;
        char c;
        String str3 = str;
        String str4 = str2;
        C6853HISPj7KHQ7 hISPj7KHQ7 = new C6853HISPj7KHQ7();
        int i3 = 0;
        while (i < str2.length() && "/[*".indexOf(str4.charAt(i)) < 0) {
            i3 = i + 1;
        }
        if (i != 0) {
            String o0000Oo = o0000Oo(str3, str4.substring(0, i));
            C6841OooO0o0 HISPj7KHQ7 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).HISPj7KHQ7(o0000Oo);
            if (HISPj7KHQ7 == null) {
                hISPj7KHQ7.HISPj7KHQ7(new C6854Wja3o2vx62(str3, Integer.MIN_VALUE));
                hISPj7KHQ7.HISPj7KHQ7(new C6854Wja3o2vx62(o0000Oo, 1));
            } else {
                String str5 = HISPj7KHQ7.HISPj7KHQ7;
                hISPj7KHQ7.HISPj7KHQ7(new C6854Wja3o2vx62(str5, Integer.MIN_VALUE));
                C6854Wja3o2vx62 wja3o2vx622 = new C6854Wja3o2vx62(o0000Oo(str5, HISPj7KHQ7.eyd3OXAZgV), 1);
                wja3o2vx622.BsUTWEAMAI();
                C6850HISPj7KHQ7 hISPj7KHQ72 = HISPj7KHQ7.DxDJysLV5r;
                wja3o2vx622.R7N8DF4OVS(hISPj7KHQ72.BsUTWEAMAI());
                hISPj7KHQ7.HISPj7KHQ7(wja3o2vx622);
                if (hISPj7KHQ72.DxDJysLV5r(4096)) {
                    C6854Wja3o2vx62 wja3o2vx623 = new C6854Wja3o2vx62("[?xml:lang='x-default']", 5);
                    wja3o2vx623.BsUTWEAMAI();
                    wja3o2vx623.R7N8DF4OVS(hISPj7KHQ72.BsUTWEAMAI());
                    hISPj7KHQ7.HISPj7KHQ7(wja3o2vx623);
                } else if (hISPj7KHQ72.DxDJysLV5r(512)) {
                    C6854Wja3o2vx62 wja3o2vx624 = new C6854Wja3o2vx62("[1]", 3);
                    wja3o2vx624.BsUTWEAMAI();
                    wja3o2vx624.R7N8DF4OVS(hISPj7KHQ72.BsUTWEAMAI());
                    hISPj7KHQ7.HISPj7KHQ7(wja3o2vx624);
                }
            }
            int i4 = 0;
            int i5 = 0;
            while (i < str2.length()) {
                if (str4.charAt(i) == '/' && (i = i + 1) >= str2.length()) {
                    throw new XMPException("Empty XMPPath segment", 102);
                } else if (str4.charAt(i) != '*' || ((i = i + 1) < str2.length() && str4.charAt(i) == '[')) {
                    if (str4.charAt(i) != '[') {
                        int i6 = i;
                        while (i6 < str2.length() && "/[*".indexOf(str4.charAt(i6)) < 0) {
                            i6++;
                        }
                        if (i6 != i) {
                            wja3o2vx62 = new C6854Wja3o2vx62(str4.substring(i, i6), 1);
                            i2 = i6;
                            i4 = i;
                            i = i2;
                        } else {
                            throw new XMPException("Empty XMPPath segment", 102);
                        }
                    } else {
                        int i7 = i + 1;
                        if ('0' > str4.charAt(i7) || str4.charAt(i7) > '9') {
                            i2 = i7;
                            while (i2 < str2.length() && str4.charAt(i2) != ']' && str4.charAt(i2) != '=') {
                                i2++;
                            }
                            if (i2 >= str2.length()) {
                                throw new XMPException("Missing ']' or '=' for array index", 102);
                            } else if (str4.charAt(i2) != ']') {
                                char charAt = str4.charAt(i2 + 1);
                                if (charAt == '\'' || charAt == '\"') {
                                    int i8 = i2 + 2;
                                    while (i8 < str2.length()) {
                                        if (str4.charAt(i8) == charAt) {
                                            int i9 = i8 + 1;
                                            if (i9 >= str2.length() || str4.charAt(i9) != charAt) {
                                                break;
                                            }
                                            i8 = i9;
                                        }
                                        i8++;
                                    }
                                    if (i8 < str2.length()) {
                                        int i10 = i8 + 1;
                                        wja3o2vx62 = new C6854Wja3o2vx62((String) null, 6);
                                        int i11 = i7;
                                        i7 = i10;
                                        i4 = i11;
                                    } else {
                                        throw new XMPException("No terminating quote for array selector", 102);
                                    }
                                } else {
                                    throw new XMPException("Invalid quote in array selector", 102);
                                }
                            } else if ("[last()".equals(str4.substring(i, i2))) {
                                i7 = i2;
                                i2 = i5;
                                wja3o2vx62 = new C6854Wja3o2vx62((String) null, 4);
                            } else {
                                throw new XMPException("Invalid non-numeric array index", 102);
                            }
                        } else {
                            while (i7 < str2.length() && '0' <= str4.charAt(i7) && str4.charAt(i7) <= '9') {
                                i7++;
                            }
                            int i12 = i5;
                            wja3o2vx62 = new C6854Wja3o2vx62((String) null, 3);
                            i2 = i12;
                        }
                        if (i7 >= str2.length() || str4.charAt(i7) != ']') {
                            throw new XMPException("Missing ']' for array index", 102);
                        }
                        int i13 = i7 + 1;
                        wja3o2vx62.SJowARcXwM(str4.substring(i, i13));
                        i = i13;
                    }
                    if (wja3o2vx62.Wja3o2vx62() == 1) {
                        if (wja3o2vx62.eyd3OXAZgV().charAt(0) == '@') {
                            wja3o2vx62.SJowARcXwM("?" + wja3o2vx62.eyd3OXAZgV().substring(1));
                            if (!"?xml:lang".equals(wja3o2vx62.eyd3OXAZgV())) {
                                throw new XMPException("Only xml:lang allowed with '@'", 102);
                            }
                        }
                        if (wja3o2vx62.eyd3OXAZgV().charAt(0) == '?') {
                            i4++;
                            wja3o2vx62.cWbN6pumKk(2);
                        }
                        o0000OOo(str4.substring(i4, i2));
                    } else if (wja3o2vx62.Wja3o2vx62() == 6) {
                        if (wja3o2vx62.eyd3OXAZgV().charAt(1) == '@') {
                            wja3o2vx62.SJowARcXwM("[?" + wja3o2vx62.eyd3OXAZgV().substring(2));
                            if (!wja3o2vx62.eyd3OXAZgV().startsWith("[?xml:lang=")) {
                                throw new XMPException("Only xml:lang allowed with '@'", 102);
                            }
                        }
                        if (wja3o2vx62.eyd3OXAZgV().charAt(1) == '?') {
                            i4++;
                            c = 5;
                            wja3o2vx62.cWbN6pumKk(5);
                            o0000OOo(str4.substring(i4, i2));
                            hISPj7KHQ7.HISPj7KHQ7(wja3o2vx62);
                            i5 = i2;
                            char c2 = c;
                        }
                    }
                    c = 5;
                    hISPj7KHQ7.HISPj7KHQ7(wja3o2vx62);
                    i5 = i2;
                    char c22 = c;
                } else {
                    throw new XMPException("Missing '[' after '*'", 102);
                }
            }
            return hISPj7KHQ7;
        }
        throw new XMPException("Empty initial XMPPath step", 102);
    }

    public int BsUTWEAMAI(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        Oooooo0();
        throw null;
    }

    public float OooO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooO0oo();
    }

    public Object OooO00o(SerialDescriptor serialDescriptor, int i, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        if (hISPj7KHQ7.getDescriptor().Wja3o2vx62() || OooOo00()) {
            return OooOOoo(hISPj7KHQ7);
        }
        return null;
    }

    public abstract long OooO0O0();

    public String OooO0OO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOOOO();
    }

    public Decoder OooO0o(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooO0o0(serialDescriptor.cWbN6pumKk(i));
    }

    public Decoder OooO0o0(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this;
    }

    public abstract short OooO0oO();

    public float OooO0oo() {
        Oooooo0();
        throw null;
    }

    public double OooOO0() {
        Oooooo0();
        throw null;
    }

    public boolean OooOO0O() {
        Oooooo0();
        throw null;
    }

    public char OooOO0o() {
        Oooooo0();
        throw null;
    }

    public Object OooOOO0(SerialDescriptor serialDescriptor, int i, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        return OooOOoo(hISPj7KHQ7);
    }

    public String OooOOOO() {
        Oooooo0();
        throw null;
    }

    public char OooOOOo(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOO0o();
    }

    public boolean OooOOo(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOO0O();
    }

    public byte OooOOo0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOo0o();
    }

    public Object OooOOoo(C8600HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        return hISPj7KHQ7.deserialize(this);
    }

    public short OooOo0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooO0oO();
    }

    public boolean OooOo00() {
        return true;
    }

    public double OooOo0O(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooOO0();
    }

    public abstract byte OooOo0o();

    public boolean OooOooO(oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv, oOOO0O0O.oOO00OO0.eyd3OXAZgV eyd3oxazgv2) {
        oOOO0O0O.oOO00OO0.Wja3o2vx62[] OooO0OO = eyd3oxazgv.OooO0OO();
        oOOO0O0O.oOO00OO0.Wja3o2vx62[] OooO0OO2 = eyd3oxazgv2.OooO0OO();
        if (OooO0OO.length != OooO0OO2.length) {
            return false;
        }
        boolean z = (OooO0OO[0].OooO00o() == null || OooO0OO2[0].OooO00o() == null) ? false : !OooO0OO[0].OooO00o().OooO0O0().OooO0oO(OooO0OO2[0].OooO00o().OooO0O0());
        for (int i = 0; i != OooO0OO.length; i++) {
            oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx62 = OooO0OO[i];
            if (z) {
                int length = OooO0OO2.length - 1;
                while (length >= 0) {
                    oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx622 = OooO0OO2[length];
                    if (wja3o2vx622 == null || !o0000Ooo(wja3o2vx62, wja3o2vx622)) {
                        length--;
                    } else {
                        OooO0OO2[length] = null;
                    }
                }
                return false;
            }
            int i2 = 0;
            while (i2 != OooO0OO2.length) {
                oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx623 = OooO0OO2[i2];
                if (wja3o2vx623 == null || !o0000Ooo(wja3o2vx62, wja3o2vx623)) {
                    i2++;
                } else {
                    OooO0OO2[i2] = null;
                }
            }
            return false;
        }
        return true;
    }

    public void Oooooo0() {
        throw new SerializationException(C8256OooO0oO.Wja3o2vx62(getClass()) + " can't retrieve untyped values");
    }

    public int OyIbF7L6XB(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return SJowARcXwM();
    }

    public long R7N8DF4OVS(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return OooO0O0();
    }

    public abstract int SJowARcXwM();

    public C8534HISPj7KHQ7 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this;
    }

    public void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
    }
}
