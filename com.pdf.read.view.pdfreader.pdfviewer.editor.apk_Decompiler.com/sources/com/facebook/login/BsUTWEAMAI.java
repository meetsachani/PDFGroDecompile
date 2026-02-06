package com.facebook.login;

import android.animation.Animator;
import android.app.Activity;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.util.Pair;
import androidx.media3.common.Wja3o2vx62;
import androidx.window.embedding.eyd3OXAZgV;
import androidx.window.extensions.core.util.function.Consumer;
import com.applovin.impl.d2;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.p0;
import com.applovin.impl.q6;
import com.facebook.FacebookSdk;
import com.facebook.appevents.codeless.CodelessManager;
import com.facebook.appevents.codeless.ViewIndexingTrigger;
import com.facebook.appevents.internal.FileDownloadTask;
import com.facebook.appevents.ml.Model;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.PlatformServiceClient;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.GetTokenLoginMethodHandler;
import com.facebook.login.LoginClient;
import com.five_corp.ad.AdLoader$LoadInterstitialAdCallback;
import com.five_corp.ad.AdLoader$LoadNativeAdCallback;
import com.five_corp.ad.AdLoader$LoadRewardAdCallback;
import com.five_corp.ad.h;
import com.five_corp.ad.internal.context.d;
import com.five_corp.ad.internal.context.k;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplayCallbacks;
import com.google.firebase.inappmessaging.internal.ImpressionStorageClient;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.inappmessaging.model.InAppMessage;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.cWbN6pumKk;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.o000OoOO.C1462Wja3o2vx62;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.o00O000.C1890Oooo0o;
import oOOO0O0O.o00O000.OooOO0;
import oOOO0O0O.o00O00O.C1908OooO0Oo;
import oOOO0O0O.o00O00O.C1909OooO0o0;
import oOOO0O0O.o00O00o.C1936DxDJysLV5r;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00o.C1949OooOO0o;
import oOOO0O0O.o00O00o.C1957Wja3o2vx62;
import oOOO0O0O.o00O00o.C1959eyd3OXAZgV;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00O0OOo.OooO0o;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2188OooOOoo;
import oOOO0O0O.o00o0O0.C2775OooO0oO;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OOo00.OooO00o;
import oOOO0O0O.o0OOo00O.C4133OooO0oO;
import oOOO0O0O.o0OOo00O.OooO;
import oOOO0O0O.o0OOo00o.C4136HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0OO.C4218DxDJysLV5r;
import oOOO0O0O.o0OOo0OO.C4220OooO0Oo;
import oOOO0O0O.o0OOo0OO.C4224Wja3o2vx62;
import oOOO0O0O.o0OOo0OO.C4225eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4628OooO0o0;
import oOOO0O0O.o0Oo0Oo.C4631OooOO0o;
import oOOO0O0O.o0Oo0Oo.OooOO0O;
import oOOO0O0O.o0Oo0Oo0.C4656OooO0Oo;
import oOOO0O0O.o0Oo0Oo0.OooO0OO;
import oOOO0O0O.o0o00oOO.C5572R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5576eyd3OXAZgV;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class BsUTWEAMAI implements PlatformServiceClient.CompletedListener, HISPj7KHQ7, OooO0OO, C1462Wja3o2vx62, C1909OooO0o0, C1908OooO0Oo, C2188OooOOoo, OooO0o, Consumer, p0.c, k2.a, ViewIndexingTrigger.OnShakeListener, FileDownloadTask.Callback, k, d, h, MolocoInitializationListener, C4136HISPj7KHQ7, C4133OooO0oO, C4631OooOO0o, OooOO0O, FirebaseInAppMessagingDisplay, C7867SJowARcXwM {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ BsUTWEAMAI(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public void BsUTWEAMAI(Object obj, OooOO0 oooOO0) {
        ((C1949OooOO0o) ((C1936DxDJysLV5r) obj)).cWbN6pumKk((C1890Oooo0o) this.o0000OOO, new C1959eyd3OXAZgV(oooOO0, ((C1942OooO0Oo) this.o0000OO).eventTimes));
    }

    public void HISPj7KHQ7(Object obj) {
        OooO00o.HISPj7KHQ7((OooO00o) this.o0000OO, (LoginManager$AndroidxActivityResultRegistryOwnerStartActivityDelegate$startActivityForResult$LauncherHolder) this.o0000OOO, (Pair) obj);
    }

    public void R7N8DF4OVS(Object obj, C4628OooO0o0 oooO0o0) {
        ((C4220OooO0Oo) ((C4218DxDJysLV5r) obj)).cWbN6pumKk((C4209o0ooOO0) this.o0000OOO, new C4225eyd3OXAZgV(oooO0o0, ((SJowARcXwM) this.o0000OO).eventTimes));
    }

    public void a(d2 d2Var, j2 j2Var) {
        ((q6) this.o0000OO).a((com.applovin.impl.sdk.k) this.o0000OOO, d2Var, j2Var);
    }

    public void accept(Object obj) {
        eyd3OXAZgV.HISPj7KHQ7((C2775OooO0oO) ((oOOO0O0O.o00o0O0.OooO0OO) this.o0000OO), (eyd3OXAZgV) this.o0000OOO, (List) obj);
    }

    /* JADX INFO: finally extract failed */
    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 22:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                OooO oooO = (OooO) this.o0000OO;
                oooO.getClass();
                sQLiteDatabase.compileStatement((String) this.o0000OOO).execute();
                Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", (String[]) null);
                try {
                    Cursor cursor = rawQuery;
                    while (cursor.moveToNext()) {
                        int i = cursor.getInt(0);
                        oooO.OooOoOO((long) i, LogEventDropped$Reason.MAX_RETRIES_REACHED, cursor.getString(1));
                    }
                    rawQuery.close();
                    sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                    return null;
                } catch (Throwable th) {
                    rawQuery.close();
                    throw th;
                }
            case 26:
                return ((ImpressionStorageClient) this.o0000OO).lambda$storeImpression$1((C5576eyd3OXAZgV) this.o0000OOO, (C5572R7N8DF4OVS) obj);
            case 27:
                return ((ImpressionStorageClient) this.o0000OO).lambda$clearImpressions$4((HashSet) this.o0000OOO, (C5572R7N8DF4OVS) obj);
            default:
                return ((InAppMessageStreamManager) this.o0000OO).lambda$createFirebaseInAppMessageStream$20((io.reactivex.internal.operators.maybe.BsUTWEAMAI) ((C7798OyIbF7L6XB) this.o0000OOO), (C5572R7N8DF4OVS) obj);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0084  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.collect.ImmutableList cWbN6pumKk(int r17, oOOO0O0O.o00O000.o000oOoO r18, int[] r19) {
        /*
            r16 = this;
            r0 = r16
            r9 = r18
            int r1 = r0.o0000OO0
            switch(r1) {
                case 7: goto L_0x0035;
                default: goto L_0x0009;
            }
        L_0x0009:
            oOOO0O0O.o0Ooo.o00O0O r8 = com.google.common.collect.ImmutableList.builder()
            r1 = 0
            r10 = r1
        L_0x000f:
            int r1 = r9.HISPj7KHQ7
            if (r10 >= r1) goto L_0x0030
            oOOO0O0O.o00O0OOo.OooO0o0 r11 = new oOOO0O0O.o00O0OOo.OooO0o0
            r6 = r19[r10]
            java.lang.Object r1 = r0.o0000OO
            r5 = r1
            oOOO0O0O.o00O0OOo.OooO0O0 r5 = (oOOO0O0O.o00O0OOo.OooO0O0) r5
            java.lang.Object r1 = r0.o0000OOO
            r7 = r1
            java.lang.String r7 = (java.lang.String) r7
            r1 = r11
            r2 = r17
            r3 = r18
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r8.Ooooo0o(r11)
            int r10 = r10 + 1
            goto L_0x000f
        L_0x0030:
            com.google.common.collect.ImmutableList r1 = r8.OoooooO()
            return r1
        L_0x0035:
            java.lang.Object r1 = r0.o0000OOO
            int[] r1 = (int[]) r1
            r10 = r1[r17]
            java.lang.Object r1 = r0.o0000OO
            r11 = r1
            oOOO0O0O.o00O0OOo.OooO0O0 r11 = (oOOO0O0O.o00O0OOo.OooO0O0) r11
            int r1 = r11.OyIbF7L6XB
            r13 = 2147483647(0x7fffffff, float:NaN)
            if (r1 == r13) goto L_0x00ab
            int r2 = r11.OooO00o
            if (r2 != r13) goto L_0x004d
            goto L_0x00ab
        L_0x004d:
            r4 = r13
            r3 = 0
        L_0x004f:
            int r5 = r9.HISPj7KHQ7
            if (r3 >= r5) goto L_0x00a9
            androidx.media3.common.Wja3o2vx62 r5 = r9.HISPj7KHQ7(r3)
            int r6 = r5.OooOO0O
            if (r6 <= 0) goto L_0x00a6
            int r7 = r5.OooOO0o
            if (r7 <= 0) goto L_0x00a6
            boolean r8 = r11.OooO0O0
            if (r8 == 0) goto L_0x0072
            if (r6 <= r7) goto L_0x0067
            r8 = 1
            goto L_0x0068
        L_0x0067:
            r8 = 0
        L_0x0068:
            if (r1 <= r2) goto L_0x006c
            r15 = 1
            goto L_0x006d
        L_0x006c:
            r15 = 0
        L_0x006d:
            if (r8 == r15) goto L_0x0072
            r8 = r1
            r15 = r2
            goto L_0x0074
        L_0x0072:
            r15 = r1
            r8 = r2
        L_0x0074:
            int r12 = r6 * r8
            int r14 = r7 * r15
            if (r12 < r14) goto L_0x0084
            android.graphics.Point r8 = new android.graphics.Point
            int r6 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r14, r6)
            r8.<init>(r15, r6)
            goto L_0x008e
        L_0x0084:
            android.graphics.Point r6 = new android.graphics.Point
            int r12 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r12, r7)
            r6.<init>(r12, r8)
            r8 = r6
        L_0x008e:
            int r5 = r5.OooOO0O
            int r6 = r5 * r7
            int r12 = r8.x
            float r12 = (float) r12
            r14 = 1065017672(0x3f7ae148, float:0.98)
            float r12 = r12 * r14
            int r12 = (int) r12
            if (r5 < r12) goto L_0x00a6
            int r5 = r8.y
            float r5 = (float) r5
            float r5 = r5 * r14
            int r5 = (int) r5
            if (r7 < r5) goto L_0x00a6
            if (r6 >= r4) goto L_0x00a6
            r4 = r6
        L_0x00a6:
            int r3 = r3 + 1
            goto L_0x004f
        L_0x00a9:
            r12 = r4
            goto L_0x00ac
        L_0x00ab:
            r12 = r13
        L_0x00ac:
            oOOO0O0O.o0Ooo.o00O0O r14 = com.google.common.collect.ImmutableList.builder()
            r15 = 0
        L_0x00b1:
            int r1 = r9.HISPj7KHQ7
            if (r15 >= r1) goto L_0x00e1
            androidx.media3.common.Wja3o2vx62 r1 = r9.HISPj7KHQ7(r15)
            int r1 = r1.Wja3o2vx62()
            if (r12 == r13) goto L_0x00c7
            r2 = -1
            if (r1 == r2) goto L_0x00c5
            if (r1 > r12) goto L_0x00c5
            goto L_0x00c7
        L_0x00c5:
            r8 = 0
            goto L_0x00c8
        L_0x00c7:
            r8 = 1
        L_0x00c8:
            oOOO0O0O.o00O0OOo.OooO0oo r7 = new oOOO0O0O.o00O0OOo.OooO0oo
            r6 = r19[r15]
            r1 = r7
            r2 = r17
            r3 = r18
            r4 = r15
            r5 = r11
            r13 = r7
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r14.Ooooo0o(r13)
            int r15 = r15 + 1
            r13 = 2147483647(0x7fffffff, float:NaN)
            goto L_0x00b1
        L_0x00e1:
            com.google.common.collect.ImmutableList r1 = r14.OoooooO()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.BsUTWEAMAI.cWbN6pumKk(int, oOOO0O0O.o00O000.o000oOoO, int[]):com.google.common.collect.ImmutableList");
    }

    public void completed(Bundle bundle) {
        GetTokenLoginMethodHandler.Companion companion = GetTokenLoginMethodHandler.Companion;
        GetTokenLoginMethodHandler getTokenLoginMethodHandler = (GetTokenLoginMethodHandler) this.o0000OO;
        C8255OooO0o0.OooOOO0(getTokenLoginMethodHandler, "this$0");
        LoginClient.Request request = (LoginClient.Request) this.o0000OOO;
        C8255OooO0o0.OooOOO0(request, "$request");
        getTokenLoginMethodHandler.getTokenCompleted(request, bundle);
    }

    public C4656OooO0Oo createDataSource() {
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OOO;
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "this$0");
        DxDJysLV5r dxDJysLV5r = new DxDJysLV5r((String) this.o0000OO, cwbn6pumkk.o0000OOO);
        cwbn6pumkk.o0000ooO = dxDJysLV5r;
        return dxDJysLV5r;
    }

    public C2185OooOOOo[] createExtractors() {
        return oOOO0O0O.o00O0OO0.OooOO0.HISPj7KHQ7((oOOO0O0O.o00O0OO0.OooOO0) this.o0000OO, (Wja3o2vx62) this.o0000OOO);
    }

    public void displayMessage(InAppMessage inAppMessage, FirebaseInAppMessagingDisplayCallbacks firebaseInAppMessagingDisplayCallbacks) {
        ((com.google.firebase.inappmessaging.display.FirebaseInAppMessagingDisplay) this.o0000OO).lambda$bindFiamToActivity$0((Activity) this.o0000OOO, inAppMessage, firebaseInAppMessagingDisplayCallbacks);
    }

    public Object execute() {
        switch (this.o0000OO0) {
            case 20:
                OooO00o.BsUTWEAMAI((OooO00o) this.o0000OO, (Iterable) this.o0000OOO);
                return null;
            default:
                OooO00o.SJowARcXwM((OooO00o) this.o0000OO, (HashMap) ((Map) this.o0000OOO));
                return null;
        }
    }

    public void invoke(Object obj) {
        switch (this.o0000OO0) {
            case 5:
                ((C1949OooOO0o) ((C1936DxDJysLV5r) obj)).R7N8DF4OVS((C1957Wja3o2vx62) this.o0000OO, (C2087OooOo0) this.o0000OOO);
                return;
            default:
                ((C4220OooO0Oo) ((C4218DxDJysLV5r) obj)).R7N8DF4OVS((C4224Wja3o2vx62) this.o0000OO, (C2087OooOo0) this.o0000OOO);
                return;
        }
    }

    public void onCancel() {
        Oooo0 oooo0 = (Oooo0) this.o0000OOO;
        C8255OooO0o0.OooOOO0(oooo0, "$operation");
        ((Animator) this.o0000OO).end();
        if (androidx.fragment.app.OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "Animator from operation " + oooo0 + " has been canceled.");
        }
    }

    public void onComplete(File file) {
        ModelManager.TaskHandler taskHandler = (ModelManager.TaskHandler) this.o0000OO;
        C8255OooO0o0.OooOOO0(taskHandler, "$slave");
        C8255OooO0o0.OooOOO0(file, "file");
        taskHandler.setModel((Model) this.o0000OOO);
        taskHandler.setRuleFile(file);
        Runnable access$getOnPostExecute$p = taskHandler.onPostExecute;
        if (access$getOnPostExecute$p != null) {
            access$getOnPostExecute$p.run();
        }
    }

    public void onMolocoInitializationStatus(MolocoInitStatus molocoInitStatus) {
        MolocoMediationAdapter.initialize$lambda$2((MolocoMediationAdapter) this.o0000OO, (InitializationCompleteCallback) this.o0000OOO, molocoInitStatus);
    }

    public void onShake() {
        boolean z;
        String str = (String) this.o0000OOO;
        CodelessManager codelessManager = CodelessManager.INSTANCE;
        Class<CodelessManager> cls = CodelessManager.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                C8255OooO0o0.OooOOO0(str, "$appId");
                FetchedAppSettings fetchedAppSettings = (FetchedAppSettings) this.o0000OO;
                if (fetchedAppSettings != null) {
                    if (fetchedAppSettings.getCodelessEventsEnabled()) {
                        z = true;
                        boolean codelessSetupEnabled = FacebookSdk.getCodelessSetupEnabled();
                        if (z && codelessSetupEnabled) {
                            CodelessManager.INSTANCE.Wja3o2vx62(str);
                            return;
                        }
                    }
                }
                z = false;
                boolean codelessSetupEnabled2 = FacebookSdk.getCodelessSetupEnabled();
                if (z) {
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    public void a(p0.b bVar) {
        ((p0) this.o0000OO).a((p0.c) this.o0000OOO, bVar);
    }

    public void a() {
        ((d) this.o0000OO).a((oOOO0O0O.o0OO.DxDJysLV5r) this.o0000OOO);
    }

    public void a(oOOO0O0O.o0OO.DxDJysLV5r dxDJysLV5r) {
        switch (this.o0000OO0) {
            case 15:
                oOOO0O0O.o0OO0Ooo.BsUTWEAMAI bsUTWEAMAI = (oOOO0O0O.o0OO0Ooo.BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI.SJowARcXwM.post(new C3429HISPj7KHQ7(bsUTWEAMAI, 8, (h) this.o0000OOO, dxDJysLV5r));
                return;
            case 16:
                oOOO0O0O.o0OO0Ooo.BsUTWEAMAI bsUTWEAMAI2 = (oOOO0O0O.o0OO0Ooo.BsUTWEAMAI) this.o0000OO;
                ((AdLoader$LoadNativeAdCallback) this.o0000OOO).onLoad(new oOOO0O0O.o0OO0Ooo.OooO0OO(bsUTWEAMAI2.HISPj7KHQ7, bsUTWEAMAI2.eyd3OXAZgV, dxDJysLV5r));
                return;
            case 17:
                oOOO0O0O.o0OO0Ooo.BsUTWEAMAI bsUTWEAMAI3 = (oOOO0O0O.o0OO0Ooo.BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI3.getClass();
                ((AdLoader$LoadInterstitialAdCallback) this.o0000OOO).onLoad(new oOOO0O0O.o0OO0Ooo.OooO00o(bsUTWEAMAI3.HISPj7KHQ7, bsUTWEAMAI3.eyd3OXAZgV, dxDJysLV5r));
                return;
            default:
                oOOO0O0O.o0OO0Ooo.BsUTWEAMAI bsUTWEAMAI4 = (oOOO0O0O.o0OO0Ooo.BsUTWEAMAI) this.o0000OO;
                bsUTWEAMAI4.getClass();
                ((AdLoader$LoadRewardAdCallback) this.o0000OOO).onLoad(new C3966OooO0Oo(bsUTWEAMAI4.HISPj7KHQ7, bsUTWEAMAI4.eyd3OXAZgV, dxDJysLV5r));
                return;
        }
    }
}
