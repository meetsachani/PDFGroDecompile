package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.intercept.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oOO.C3088eyd3OXAZgV;
import oOOO0O0O.o00oOOOO.C3101HISPj7KHQ7;
import oOOO0O0O.o00oOOOO.C3104OooO0OO;
import oOOO0O0O.o00oOOo0.C3116HISPj7KHQ7;
import oOOO0O0O.o00oOOoO.C3119HISPj7KHQ7;
import oOOO0O0O.o00oOo00.C3121BsUTWEAMAI;
import oOOO0O0O.o00oOo00.C3129cWbN6pumKk;
import oOOO0O0O.o00oOo0O.C3132DxDJysLV5r;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.C3142Wja3o2vx62;
import oOOO0O0O.o00oOo0O.OooO0o;
import oOOO0O0O.o00oOoO.C3155HISPj7KHQ7;
import oOOO0O0O.o00oOoO0.C3157HISPj7KHQ7;
import oOOO0O0O.o00oOoOO.C3161OooO00o;
import oOOO0O0O.o00oOoOO.C3163OooO0OO;
import oOOO0O0O.o00oOoOO.C3165OooO0o0;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0oOOo.BsUTWEAMAI;
import oOOO0O0O.o0oOOo.OyIbF7L6XB;
import oOOO0O0O.o0oOOo.R7N8DF4OVS;
import oOOO0O0O.o0oOOo.cWbN6pumKk;
import oOOO0O0O.o0oOOo.eyd3OXAZgV;
import oOOO0O0O.o0ooOO.C3472SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8417o0ooOoO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.HttpUrl;

public final class Wja3o2vx62 implements cWbN6pumKk {
    private static final int REQUEST_TYPE_ENQUEUE = 0;
    private static final int REQUEST_TYPE_EXECUTE = 1;
    private static final String TAG = "RealImageLoader";
    private final C8218SJowARcXwM callFactoryLazy;
    private final eyd3OXAZgV componentRegistry;
    private final eyd3OXAZgV components;
    private final Context context;
    private final C3142Wja3o2vx62 defaults;
    private final C8218SJowARcXwM diskCache$delegate;
    private final C8218SJowARcXwM diskCacheLazy;
    private final BsUTWEAMAI eventListenerFactory;
    /* access modifiers changed from: private */
    public final List<HISPj7KHQ7> interceptors;
    private final AtomicBoolean isShutdown = new AtomicBoolean(false);
    private final C3163OooO0OO logger;
    private final C8218SJowARcXwM memoryCache$delegate;
    private final C8218SJowARcXwM memoryCacheLazy;
    private final C3161OooO00o options;
    private final OooO0o requestService;
    private final C8365OooOo0 scope;
    private final C3165OooO0o0 systemCallbacks;

    /* JADX WARNING: type inference failed for: r5v7, types: [oOOO0O0O.o00oOOo0.Wja3o2vx62, java.lang.Object] */
    public Wja3o2vx62(Context context2, C3142Wja3o2vx62 wja3o2vx62, C8218SJowARcXwM sJowARcXwM, C8218SJowARcXwM sJowARcXwM2, C8218SJowARcXwM sJowARcXwM3, BsUTWEAMAI bsUTWEAMAI, eyd3OXAZgV eyd3oxazgv, C3161OooO00o oooO00o) {
        Context context3 = context2;
        C8218SJowARcXwM sJowARcXwM4 = sJowARcXwM;
        C8218SJowARcXwM sJowARcXwM5 = sJowARcXwM2;
        C8218SJowARcXwM sJowARcXwM6 = sJowARcXwM3;
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        this.context = context3;
        this.defaults = wja3o2vx62;
        this.memoryCacheLazy = sJowARcXwM4;
        this.diskCacheLazy = sJowARcXwM5;
        this.callFactoryLazy = sJowARcXwM6;
        this.eventListenerFactory = bsUTWEAMAI;
        this.componentRegistry = eyd3oxazgv2;
        this.options = oooO00o;
        C8417o0ooOoO HISPj7KHQ7 = OooO0O0.HISPj7KHQ7();
        int i = C8374OooOooO.HISPj7KHQ7;
        this.scope = C6887OooO0oo.HISPj7KHQ7(oOOO0O0O.o00O00O.HISPj7KHQ7.OooOo0o(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), HISPj7KHQ7).plus(new OyIbF7L6XB(this)));
        C3165OooO0o0 oooO0o0 = new C3165OooO0o0(this, context3, oooO00o.DxDJysLV5r());
        this.systemCallbacks = oooO0o0;
        OooO0o oooO0o = new OooO0o(this, oooO0o0);
        this.requestService = oooO0o;
        this.memoryCache$delegate = sJowARcXwM4;
        this.diskCache$delegate = sJowARcXwM5;
        oOOO0O0O.o0oOOo.Wja3o2vx62 wja3o2vx622 = new oOOO0O0O.o0oOOo.Wja3o2vx62(eyd3oxazgv2);
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(2), HttpUrl.class);
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(5), String.class);
        Class<Uri> cls = Uri.class;
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(1), cls);
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(4), cls);
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(3), Integer.class);
        wja3o2vx622.DxDJysLV5r(new C3119HISPj7KHQ7(0), byte[].class);
        wja3o2vx622.eyd3OXAZgV(new Object(), cls);
        Class<File> cls2 = File.class;
        wja3o2vx622.eyd3OXAZgV(new C3116HISPj7KHQ7(oooO00o.HISPj7KHQ7()), cls2);
        wja3o2vx622.Wja3o2vx62(new C3104OooO0OO(sJowARcXwM6, sJowARcXwM5, oooO00o.BsUTWEAMAI()), cls);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(5), cls2);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(0), cls);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(3), cls);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(6), cls);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(4), Drawable.class);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(1), Bitmap.class);
        wja3o2vx622.Wja3o2vx62(new C3101HISPj7KHQ7(2), ByteBuffer.class);
        wja3o2vx622.HISPj7KHQ7(new C3088eyd3OXAZgV(oooO00o.eyd3OXAZgV(), oooO00o.Wja3o2vx62()));
        eyd3OXAZgV BsUTWEAMAI = wja3o2vx622.BsUTWEAMAI();
        this.components = BsUTWEAMAI;
        this.interceptors = OooOO0.o0000Oo0(new HISPj7KHQ7(this, oooO0o), BsUTWEAMAI.eyd3OXAZgV());
        oooO0o0.eyd3OXAZgV();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x01fb A[SYNTHETIC, Splitter:B:103:0x01fb] */
    /* JADX WARNING: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f3 A[Catch:{ all -> 0x010c }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0111 A[Catch:{ all -> 0x010c }] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011f A[Catch:{ all -> 0x010c }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0129 A[Catch:{ all -> 0x010c }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x017c A[Catch:{ all -> 0x01a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01ab A[Catch:{ all -> 0x01a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x01d0 A[Catch:{ all -> 0x01f9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(coil.Wja3o2vx62 r18, oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB r19, int r20, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r21) {
        /*
            r1 = r18
            r0 = r21
            r18.getClass()
            boolean r2 = r0 instanceof coil.RealImageLoader$executeMain$1
            if (r2 == 0) goto L_0x001a
            r2 = r0
            coil.RealImageLoader$executeMain$1 r2 = (coil.RealImageLoader$executeMain$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001f
        L_0x001a:
            coil.RealImageLoader$executeMain$1 r2 = new coil.RealImageLoader$executeMain$1
            r2.<init>(r1, r0)
        L_0x001f:
            java.lang.Object r0 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 3
            r6 = 2
            r7 = 1
            r8 = 0
            if (r4 == 0) goto L_0x0093
            if (r4 == r7) goto L_0x0079
            if (r4 == r6) goto L_0x0056
            if (r4 != r5) goto L_0x004e
            java.lang.Object r1 = r2.L$3
            oOOO0O0O.o0oOOo.R7N8DF4OVS r1 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r1
            java.lang.Object r3 = r2.L$2
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r3 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r3
            java.lang.Object r4 = r2.L$1
            oOOO0O0O.o00oOo0O.HISPj7KHQ7 r4 = (oOOO0O0O.o00oOo0O.C3133HISPj7KHQ7) r4
            java.lang.Object r2 = r2.L$0
            coil.Wja3o2vx62 r2 = (coil.Wja3o2vx62) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0049 }
            r7 = r4
            r4 = r1
            r1 = r2
            goto L_0x0176
        L_0x0049:
            r0 = move-exception
            r10 = r1
            r1 = r2
            goto L_0x01cc
        L_0x004e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0056:
            java.lang.Object r1 = r2.L$4
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            java.lang.Object r4 = r2.L$3
            oOOO0O0O.o0oOOo.R7N8DF4OVS r4 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r4
            java.lang.Object r6 = r2.L$2
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r6 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r6
            java.lang.Object r7 = r2.L$1
            oOOO0O0O.o00oOo0O.HISPj7KHQ7 r7 = (oOOO0O0O.o00oOo0O.C3133HISPj7KHQ7) r7
            java.lang.Object r9 = r2.L$0
            coil.Wja3o2vx62 r9 = (coil.Wja3o2vx62) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x0072 }
            r16 = r1
            r1 = r9
            goto L_0x014c
        L_0x0072:
            r0 = move-exception
            r10 = r4
            r3 = r6
        L_0x0075:
            r4 = r7
            r1 = r9
            goto L_0x01cc
        L_0x0079:
            java.lang.Object r1 = r2.L$3
            oOOO0O0O.o0oOOo.R7N8DF4OVS r1 = (oOOO0O0O.o0oOOo.R7N8DF4OVS) r1
            java.lang.Object r4 = r2.L$2
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r4 = (oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB) r4
            java.lang.Object r7 = r2.L$1
            oOOO0O0O.o00oOo0O.HISPj7KHQ7 r7 = (oOOO0O0O.o00oOo0O.C3133HISPj7KHQ7) r7
            java.lang.Object r9 = r2.L$0
            coil.Wja3o2vx62 r9 = (coil.Wja3o2vx62) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ all -> 0x008f }
            r10 = r1
            r1 = r9
            goto L_0x00ed
        L_0x008f:
            r0 = move-exception
            r10 = r1
            r3 = r4
            goto L_0x0075
        L_0x0093:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            oOOO0O0O.o00oOo0O.OooO0o r0 = r1.requestService
            oOOO0O0O.oOo00OoO.SJowARcXwM r4 = r2.getContext()
            oOOO0O0O.oO0oOoO0.OoooOoO r4 = oOOO0O0O.o00O0O.SJowARcXwM.OooOOOO(r4)
            r0.getClass()
            androidx.lifecycle.Lifecycle r0 = r19.OooOOo0()
            oOOO0O0O.o00oOo0O.HISPj7KHQ7 r9 = new oOOO0O0O.o00oOo0O.HISPj7KHQ7
            r9.<init>(r0, r4)
            oOOO0O0O.o00oOo0O.cWbN6pumKk r0 = oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB.Oooo00o(r19)
            oOOO0O0O.o00oOo0O.Wja3o2vx62 r4 = r1.defaults
            r0.eyd3OXAZgV(r4)
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r4 = r0.HISPj7KHQ7()
            oOOO0O0O.o0oOOo.BsUTWEAMAI r0 = r1.eventListenerFactory
            r0.getClass()
            oOOO0O0O.o0oOOo.DxDJysLV5r r10 = oOOO0O0O.o0oOOo.R7N8DF4OVS.HISPj7KHQ7
            java.lang.Object r0 = r4.OooO0Oo()     // Catch:{ all -> 0x00e7 }
            oOOO0O0O.o00oOo0O.OooO0O0 r11 = oOOO0O0O.o00oOo0O.OooO0O0.HISPj7KHQ7     // Catch:{ all -> 0x00e7 }
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r11)     // Catch:{ all -> 0x00e7 }
            if (r0 != 0) goto L_0x01c6
            r9.Wja3o2vx62()     // Catch:{ all -> 0x00e7 }
            if (r20 != 0) goto L_0x00ec
            androidx.lifecycle.Lifecycle r0 = r4.OooOOo0()     // Catch:{ all -> 0x00e7 }
            r2.L$0 = r1     // Catch:{ all -> 0x00e7 }
            r2.L$1 = r9     // Catch:{ all -> 0x00e7 }
            r2.L$2 = r4     // Catch:{ all -> 0x00e7 }
            r2.L$3 = r10     // Catch:{ all -> 0x00e7 }
            r2.label = r7     // Catch:{ all -> 0x00e7 }
            java.lang.Object r0 = coil.util.HISPj7KHQ7.HISPj7KHQ7(r0, r2)     // Catch:{ all -> 0x00e7 }
            if (r0 != r3) goto L_0x00ec
            goto L_0x01f8
        L_0x00e7:
            r0 = move-exception
            r3 = r4
            r4 = r9
            goto L_0x01cc
        L_0x00ec:
            r7 = r9
        L_0x00ed:
            oOOO0O0O.o00oOo00.BsUTWEAMAI r0 = r1.R7N8DF4OVS()     // Catch:{ all -> 0x010c }
            if (r0 == 0) goto L_0x010e
            coil.memory.MemoryCache$Key r9 = r4.OooOo()     // Catch:{ all -> 0x010c }
            if (r9 == 0) goto L_0x0104
            oOOO0O0O.o00oOo00.cWbN6pumKk r0 = (oOOO0O0O.o00oOo00.C3129cWbN6pumKk) r0     // Catch:{ all -> 0x010c }
            oOOO0O0O.o00oOo00.DxDJysLV5r r0 = r0.HISPj7KHQ7(r9)     // Catch:{ all -> 0x010c }
            goto L_0x0105
        L_0x0100:
            r3 = r4
        L_0x0101:
            r4 = r7
            goto L_0x01cc
        L_0x0104:
            r0 = r8
        L_0x0105:
            if (r0 == 0) goto L_0x010e
            android.graphics.Bitmap r0 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x010c }
            goto L_0x010f
        L_0x010c:
            r0 = move-exception
            goto L_0x0100
        L_0x010e:
            r0 = r8
        L_0x010f:
            if (r0 == 0) goto L_0x011f
            android.content.Context r9 = r4.OooO0OO()     // Catch:{ all -> 0x010c }
            android.content.res.Resources r9 = r9.getResources()     // Catch:{ all -> 0x010c }
            android.graphics.drawable.BitmapDrawable r11 = new android.graphics.drawable.BitmapDrawable     // Catch:{ all -> 0x010c }
            r11.<init>(r9, r0)     // Catch:{ all -> 0x010c }
            goto L_0x0123
        L_0x011f:
            android.graphics.drawable.Drawable r11 = r4.OooOo0o()     // Catch:{ all -> 0x010c }
        L_0x0123:
            oOOO0O0O.o00oOoO0.HISPj7KHQ7 r9 = r4.OooOooO()     // Catch:{ all -> 0x010c }
            if (r9 == 0) goto L_0x012c
            r9.cWbN6pumKk(r11)     // Catch:{ all -> 0x010c }
        L_0x012c:
            r10.getClass()     // Catch:{ all -> 0x010c }
            oOOO0O0O.o00oOo0o.SJowARcXwM r9 = r4.OooOoo0()     // Catch:{ all -> 0x010c }
            r2.L$0 = r1     // Catch:{ all -> 0x010c }
            r2.L$1 = r7     // Catch:{ all -> 0x010c }
            r2.L$2 = r4     // Catch:{ all -> 0x010c }
            r2.L$3 = r10     // Catch:{ all -> 0x010c }
            r2.L$4 = r0     // Catch:{ all -> 0x010c }
            r2.label = r6     // Catch:{ all -> 0x010c }
            java.lang.Object r6 = r9.R7N8DF4OVS(r2)     // Catch:{ all -> 0x010c }
            if (r6 != r3) goto L_0x0147
            goto L_0x01f8
        L_0x0147:
            r16 = r0
            r0 = r6
            r6 = r4
            r4 = r10
        L_0x014c:
            r14 = r0
            oOOO0O0O.o00oOo0o.cWbN6pumKk r14 = (oOOO0O0O.o00oOo0o.C3153cWbN6pumKk) r14     // Catch:{ all -> 0x01c1 }
            r4.getClass()     // Catch:{ all -> 0x01c1 }
            kotlinx.coroutines.eyd3OXAZgV r0 = r6.OooOOOo()     // Catch:{ all -> 0x01c1 }
            coil.RealImageLoader$executeMain$result$1 r9 = new coil.RealImageLoader$executeMain$result$1     // Catch:{ all -> 0x01c1 }
            r17 = 0
            r11 = r9
            r12 = r6
            r13 = r1
            r15 = r4
            r11.<init>(r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x01c1 }
            r2.L$0 = r1     // Catch:{ all -> 0x01c1 }
            r2.L$1 = r7     // Catch:{ all -> 0x01c1 }
            r2.L$2 = r6     // Catch:{ all -> 0x01c1 }
            r2.L$3 = r4     // Catch:{ all -> 0x01c1 }
            r2.L$4 = r8     // Catch:{ all -> 0x01c1 }
            r2.label = r5     // Catch:{ all -> 0x01c1 }
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r9, r2)     // Catch:{ all -> 0x01c1 }
            if (r0 != r3) goto L_0x0175
            goto L_0x01f8
        L_0x0175:
            r3 = r6
        L_0x0176:
            oOOO0O0O.o00oOo0O.OooO00o r0 = (oOOO0O0O.o00oOo0O.C3134OooO00o) r0     // Catch:{ all -> 0x01a9 }
            boolean r2 = r0 instanceof oOOO0O0O.o00oOo0O.C3137OooO0oO     // Catch:{ all -> 0x01a9 }
            if (r2 == 0) goto L_0x01ab
            r2 = r0
            oOOO0O0O.o00oOo0O.OooO0oO r2 = (oOOO0O0O.o00oOo0O.C3137OooO0oO) r2     // Catch:{ all -> 0x01a9 }
            oOOO0O0O.o00oOoO0.HISPj7KHQ7 r5 = r3.OooOooO()     // Catch:{ all -> 0x01a9 }
            r1.getClass()     // Catch:{ all -> 0x01a9 }
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r6 = r2.Wja3o2vx62()     // Catch:{ all -> 0x01a9 }
            boolean r8 = r5 instanceof oOOO0O0O.o0ooOO.C3472SJowARcXwM     // Catch:{ all -> 0x01a9 }
            if (r8 != 0) goto L_0x018f
            goto L_0x019f
        L_0x018f:
            oOOO0O0O.o00oOo0O.OyIbF7L6XB r2 = r2.Wja3o2vx62()     // Catch:{ all -> 0x01a9 }
            oOOO0O0O.o00oOoO.Wja3o2vx62 r2 = r2.Oooo00O()     // Catch:{ all -> 0x01a9 }
            oOOO0O0O.o00oOoO.HISPj7KHQ7 r2 = (oOOO0O0O.o00oOoO.C3155HISPj7KHQ7) r2     // Catch:{ all -> 0x01a9 }
            r2.getClass()     // Catch:{ all -> 0x01a9 }
            r5.getClass()     // Catch:{ all -> 0x01a9 }
        L_0x019f:
            r4.getClass()     // Catch:{ all -> 0x01a9 }
            r6.getClass()     // Catch:{ all -> 0x01a9 }
            goto L_0x01bc
        L_0x01a6:
            r10 = r4
            goto L_0x0101
        L_0x01a9:
            r0 = move-exception
            goto L_0x01a6
        L_0x01ab:
            boolean r2 = r0 instanceof oOOO0O0O.o00oOo0O.C3132DxDJysLV5r     // Catch:{ all -> 0x01a9 }
            if (r2 == 0) goto L_0x01bc
            r2 = r0
            oOOO0O0O.o00oOo0O.DxDJysLV5r r2 = (oOOO0O0O.o00oOo0O.C3132DxDJysLV5r) r2     // Catch:{ all -> 0x01a9 }
            oOOO0O0O.o00oOoO0.HISPj7KHQ7 r5 = r3.OooOooO()     // Catch:{ all -> 0x01a9 }
            r1.getClass()     // Catch:{ all -> 0x01a9 }
            cWbN6pumKk(r2, r5, r4)     // Catch:{ all -> 0x01a9 }
        L_0x01bc:
            r7.HISPj7KHQ7()
            r3 = r0
            goto L_0x01f8
        L_0x01c1:
            r0 = move-exception
            r10 = r4
            r3 = r6
            goto L_0x0101
        L_0x01c6:
            coil.request.NullRequestDataException r0 = new coil.request.NullRequestDataException     // Catch:{ all -> 0x00e7 }
            r0.<init>()     // Catch:{ all -> 0x00e7 }
            throw r0     // Catch:{ all -> 0x00e7 }
        L_0x01cc:
            boolean r2 = r0 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x01f9 }
            if (r2 != 0) goto L_0x01fb
            oOOO0O0O.o00oOo0O.OooO0o r1 = r1.requestService     // Catch:{ all -> 0x01f9 }
            r1.getClass()     // Catch:{ all -> 0x01f9 }
            oOOO0O0O.o00oOo0O.DxDJysLV5r r1 = new oOOO0O0O.o00oOo0O.DxDJysLV5r     // Catch:{ all -> 0x01f9 }
            boolean r2 = r0 instanceof coil.request.NullRequestDataException     // Catch:{ all -> 0x01f9 }
            if (r2 == 0) goto L_0x01e6
            android.graphics.drawable.Drawable r2 = r3.OooOO0o()     // Catch:{ all -> 0x01f9 }
            if (r2 != 0) goto L_0x01ea
            android.graphics.drawable.Drawable r2 = r3.OooOO0O()     // Catch:{ all -> 0x01f9 }
            goto L_0x01ea
        L_0x01e6:
            android.graphics.drawable.Drawable r2 = r3.OooOO0O()     // Catch:{ all -> 0x01f9 }
        L_0x01ea:
            r1.<init>(r2, r3, r0)     // Catch:{ all -> 0x01f9 }
            oOOO0O0O.o00oOoO0.HISPj7KHQ7 r0 = r3.OooOooO()     // Catch:{ all -> 0x01f9 }
            cWbN6pumKk(r1, r0, r10)     // Catch:{ all -> 0x01f9 }
            r4.HISPj7KHQ7()
            r3 = r1
        L_0x01f8:
            return r3
        L_0x01f9:
            r0 = move-exception
            goto L_0x0205
        L_0x01fb:
            r1.getClass()     // Catch:{ all -> 0x01f9 }
            r10.getClass()     // Catch:{ all -> 0x01f9 }
            r3.getClass()     // Catch:{ all -> 0x01f9 }
            throw r0     // Catch:{ all -> 0x01f9 }
        L_0x0205:
            r4.HISPj7KHQ7()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.Wja3o2vx62.HISPj7KHQ7(coil.Wja3o2vx62, oOOO0O0O.o00oOo0O.OyIbF7L6XB, int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static void cWbN6pumKk(C3132DxDJysLV5r dxDJysLV5r, C3157HISPj7KHQ7 hISPj7KHQ7, R7N8DF4OVS r7n8df4ovs) {
        C3139OyIbF7L6XB Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
        if (hISPj7KHQ7 instanceof C3472SJowARcXwM) {
            ((C3155HISPj7KHQ7) dxDJysLV5r.Wja3o2vx62().Oooo00O()).getClass();
            hISPj7KHQ7.getClass();
        }
        r7n8df4ovs.getClass();
        Wja3o2vx62.getClass();
    }

    public final C3142Wja3o2vx62 BsUTWEAMAI() {
        return this.defaults;
    }

    public final eyd3OXAZgV DxDJysLV5r() {
        return this.components;
    }

    public final C3121BsUTWEAMAI R7N8DF4OVS() {
        return (C3121BsUTWEAMAI) this.memoryCache$delegate.getValue();
    }

    public final void SJowARcXwM(int i) {
        C3121BsUTWEAMAI bsUTWEAMAI;
        C8218SJowARcXwM sJowARcXwM = this.memoryCacheLazy;
        if (sJowARcXwM != null && (bsUTWEAMAI = (C3121BsUTWEAMAI) sJowARcXwM.getValue()) != null) {
            ((C3129cWbN6pumKk) bsUTWEAMAI).eyd3OXAZgV(i);
        }
    }

    public final Object eyd3OXAZgV(C3139OyIbF7L6XB oyIbF7L6XB, C9872eyd3OXAZgV eyd3oxazgv) {
        return C6887OooO0oo.OooOo0O(new RealImageLoader$execute$2(oyIbF7L6XB, this, (C9872eyd3OXAZgV<? super RealImageLoader$execute$2>) null), eyd3oxazgv);
    }
}
