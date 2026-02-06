package oOOO0O0O.oO00oO0O;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.iab.omid.library.vungle.Omid;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.C7827OooOoO;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oO0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7506Wja3o2vx62 {
    @NotNull
    public static final C7505HISPj7KHQ7 Companion = new C7505HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String OM_SDK_JS = "omsdk.js";
    @NotNull
    private static final String OM_SESSION_JS = "omsdk-session.js";
    @NotNull
    private AtomicReference<String> cachedOMSDKJS = new AtomicReference<>((Object) null);
    @NotNull
    private AtomicReference<String> cachedOMSessionJS = new AtomicReference<>((Object) null);
    @NotNull
    private final Context context;
    @NotNull
    private final Handler uiHandler = new Handler(Looper.getMainLooper());

    public C7506Wja3o2vx62(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
    }

    private final String getOMSessionJS() {
        String str = this.cachedOMSessionJS.get();
        if (str != null) {
            return str;
        }
        String loadJsFromRaw = loadJsFromRaw(C7827OooOoO.omid_session_client_v1_5_3);
        this.cachedOMSessionJS.set(loadJsFromRaw);
        return loadJsFromRaw;
    }

    /* access modifiers changed from: private */
    /* renamed from: init$lambda-2  reason: not valid java name */
    public static final void m4406init$lambda2(C7506Wja3o2vx62 wja3o2vx62) {
        Object obj;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        try {
            if (!Omid.isActive()) {
                Omid.activate(wja3o2vx62.context);
            }
            obj = Result.m4391constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
        }
        Throwable r3 = Result.m4394exceptionOrNullimpl(obj);
        if (r3 != null) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e("OMSDK", "error: " + r3.getLocalizedMessage());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0032, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.String loadJsFromRaw(int r4) {
        /*
            r3 = this;
            r0 = 0
            android.content.Context r1 = r3.context     // Catch:{ all -> 0x002a }
            android.content.res.Resources r1 = r1.getResources()     // Catch:{ all -> 0x002a }
            java.io.InputStream r4 = r1.openRawResource(r4)     // Catch:{ all -> 0x002a }
            java.lang.String r1 = "context.resources.openRawResource(resId)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r1)     // Catch:{ all -> 0x002a }
            java.nio.charset.Charset r1 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x002a }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ all -> 0x002a }
            r2.<init>(r4, r1)     // Catch:{ all -> 0x002a }
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch:{ all -> 0x002a }
            r1 = 8192(0x2000, float:1.14794E-41)
            r4.<init>(r2, r1)     // Catch:{ all -> 0x002a }
            java.lang.String r1 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Ooooooo(r4)     // Catch:{ all -> 0x002c }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r0)     // Catch:{ all -> 0x002a }
            java.lang.Object r4 = kotlin.Result.m4391constructorimpl(r1)     // Catch:{ all -> 0x002a }
            goto L_0x003b
        L_0x002a:
            r4 = move-exception
            goto L_0x0033
        L_0x002c:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x002e }
        L_0x002e:
            r2 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r1)     // Catch:{ all -> 0x002a }
            throw r2     // Catch:{ all -> 0x002a }
        L_0x0033:
            kotlin.Result$Failure r4 = kotlin.Wja3o2vx62.HISPj7KHQ7(r4)
            java.lang.Object r4 = kotlin.Result.m4391constructorimpl(r4)
        L_0x003b:
            boolean r1 = kotlin.Result.m4397isFailureimpl(r4)
            if (r1 == 0) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r0 = r4
        L_0x0043:
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0O.C7506Wja3o2vx62.loadJsFromRaw(int):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        r3 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.io.File writeToFile(java.lang.String r2, java.io.File r3) {
        /*
            r1 = this;
            if (r2 == 0) goto L_0x0019
            java.io.FileWriter r0 = new java.io.FileWriter
            r0.<init>(r3)
            r0.write(r2)     // Catch:{ all -> 0x0012 }
            r0.flush()     // Catch:{ all -> 0x0012 }
            r2 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)
            return r3
        L_0x0012:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0014 }
        L_0x0014:
            r3 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r2)
            throw r3
        L_0x0019:
            java.io.IOException r2 = new java.io.IOException
            java.lang.String r3 = "omsdk js must not be null"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0O.C7506Wja3o2vx62.writeToFile(java.lang.String, java.io.File):java.io.File");
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final String getOMSDKJS$vungle_ads_release() {
        String str = this.cachedOMSDKJS.get();
        if (str != null) {
            return str;
        }
        String loadJsFromRaw = loadJsFromRaw(C7827OooOoO.omsdk_v1_5_3);
        this.cachedOMSDKJS.set(loadJsFromRaw);
        return loadJsFromRaw;
    }

    public final void init() {
        this.uiHandler.post(new C6600OooOo00((Object) this, 18));
    }

    @NotNull
    public final List<File> injectJsFiles$vungle_ads_release(@NotNull File file) {
        C8255OooO0o0.OooOOO0(file, "dir");
        String oMSDKJS$vungle_ads_release = getOMSDKJS$vungle_ads_release();
        File file2 = null;
        File writeToFile = oMSDKJS$vungle_ads_release != null ? writeToFile(oMSDKJS$vungle_ads_release, new File(file, OM_SDK_JS)) : null;
        String oMSessionJS = getOMSessionJS();
        if (oMSessionJS != null) {
            file2 = writeToFile(oMSessionJS, new File(file, OM_SESSION_JS));
        }
        return C8179OooO0oO.o00o0O(new File[]{writeToFile, file2});
    }
}
