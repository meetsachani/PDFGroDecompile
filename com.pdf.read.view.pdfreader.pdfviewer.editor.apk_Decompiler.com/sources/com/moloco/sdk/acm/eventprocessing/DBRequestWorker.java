package com.moloco.sdk.acm.eventprocessing;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.ironsource.ne;
import com.moloco.sdk.acm.db.MetricsDb;
import com.moloco.sdk.acm.db.SJowARcXwM;
import com.moloco.sdk.acm.http.a$a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DBRequestWorker extends CoroutineWorker {
    public final SJowARcXwM o0000OO;
    public final String o0000OO0 = "DBRequestWorker";
    public final String o0000OOO;
    public final a$a o0000OOo;

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.eventprocessing.DBRequestWorker", f = "DBWorkRequest.kt", l = {110}, m = "doWork")
    public final class a extends ContinuationImpl {
        public Object a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f4143b;
        public int d;

        public a(C9872eyd3OXAZgV<? super a> eyd3oxazgv) {
            super(eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4143b = obj;
            this.d |= Integer.MIN_VALUE;
            return DBRequestWorker.this.eyd3OXAZgV(this);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DBRequestWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(workerParameters, "params");
        this.o0000OO = MetricsDb.HISPj7KHQ7.OooO00o(context2).OooOo0o();
        this.o0000OOO = getInputData().Wja3o2vx62("url");
        Map SJowARcXwM = HISPj7KHQ7.SJowARcXwM(new Pair("AppKey", getInputData().Wja3o2vx62("AppKey")), new Pair("AppBundle", getInputData().Wja3o2vx62("AppBundle")), new Pair("AppVersion", getInputData().Wja3o2vx62("AppVersion")), new Pair("OS", getInputData().Wja3o2vx62("OS")), new Pair(ne.F, getInputData().Wja3o2vx62(ne.F)), new Pair("SdkVersion", getInputData().Wja3o2vx62("SdkVersion")), new Pair("Mediator", getInputData().Wja3o2vx62("Mediator")));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : SJowARcXwM.entrySet()) {
            if (((String) entry.getValue()) != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String str = (String) linkedHashMap.get("AppKey");
        this.o0000OOo = new a$a((String) linkedHashMap.get("AppBundle"), (String) linkedHashMap.get("AppVersion"), str, (String) linkedHashMap.get("SdkVersion"), (String) linkedHashMap.get("Mediator"), (String) linkedHashMap.get(ne.F));
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object eyd3OXAZgV(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.moloco.sdk.acm.eventprocessing.DBRequestWorker.a
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a r0 = (com.moloco.sdk.acm.eventprocessing.DBRequestWorker.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.d = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a r0 = new com.moloco.sdk.acm.eventprocessing.DBRequestWorker$a
            r0.<init>(r9)
        L_0x0018:
            java.lang.Object r9 = r0.f4143b
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r0 = r0.a
            com.moloco.sdk.acm.eventprocessing.DBRequestWorker r0 = (com.moloco.sdk.acm.eventprocessing.DBRequestWorker) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ Exception -> 0x0030 }
            kotlin.Result r9 = (kotlin.Result) r9     // Catch:{ Exception -> 0x0030 }
            r9.m4400unboximpl()     // Catch:{ Exception -> 0x0030 }
            goto L_0x0084
        L_0x0030:
            r9 = move-exception
            goto L_0x0089
        L_0x0032:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x003a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.String r9 = r8.o0000OOO
            if (r9 == 0) goto L_0x0083
            io.ktor.client.HISPj7KHQ7 r2 = com.moloco.sdk.acm.http.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0080 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.acm.http.Wja3o2vx62.HISPj7KHQ7     // Catch:{ Exception -> 0x0080 }
            java.lang.Object r2 = r2.getValue()     // Catch:{ Exception -> 0x0080 }
            io.ktor.client.HISPj7KHQ7 r2 = (io.ktor.client.HISPj7KHQ7) r2     // Catch:{ Exception -> 0x0080 }
            java.lang.String r4 = "httpClient"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r4)     // Catch:{ Exception -> 0x0080 }
            io.ktor.client.HISPj7KHQ7 r4 = com.moloco.sdk.acm.http.HISPj7KHQ7.HISPj7KHQ7     // Catch:{ Exception -> 0x0080 }
            if (r4 != 0) goto L_0x0058
            com.moloco.sdk.acm.http.HISPj7KHQ7.HISPj7KHQ7 = r2     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.http.HISPj7KHQ7.Wja3o2vx62 = r9     // Catch:{ Exception -> 0x0080 }
        L_0x0058:
            com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS r9 = new com.moloco.sdk.acm.eventprocessing.R7N8DF4OVS     // Catch:{ Exception -> 0x0080 }
            oOOO0O0O.oO0oO00o.SJowARcXwM r2 = com.moloco.sdk.acm.http.HISPj7KHQ7.eyd3OXAZgV     // Catch:{ Exception -> 0x0080 }
            java.lang.Object r2 = r2.getValue()     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.http.eyd3OXAZgV r2 = (com.moloco.sdk.acm.http.eyd3OXAZgV) r2     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.db.SJowARcXwM r4 = r8.o0000OO     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV r5 = new com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.db.HISPj7KHQ7 r6 = new com.moloco.sdk.acm.db.HISPj7KHQ7     // Catch:{ Exception -> 0x0080 }
            r7 = 2
            r6.<init>(r7)     // Catch:{ Exception -> 0x0080 }
            r7 = 0
            r5.<init>(r6, r7)     // Catch:{ Exception -> 0x0080 }
            com.moloco.sdk.acm.http.a$a r6 = r8.o0000OOo     // Catch:{ Exception -> 0x0080 }
            r9.<init>(r2, r4, r5, r6)     // Catch:{ Exception -> 0x0080 }
            r0.a = r8     // Catch:{ Exception -> 0x0080 }
            r0.d = r3     // Catch:{ Exception -> 0x0080 }
            java.lang.Object r9 = r9.HISPj7KHQ7(r0)     // Catch:{ Exception -> 0x0080 }
            if (r9 != r1) goto L_0x0083
            return r1
        L_0x0080:
            r9 = move-exception
            r0 = r8
            goto L_0x0089
        L_0x0083:
            r0 = r8
        L_0x0084:
            oOOO0O0O.o00o0Oo0.OooO0Oo r9 = oOOO0O0O.o00o0Oo0.C2828OooO0o0.HISPj7KHQ7()     // Catch:{ Exception -> 0x0030 }
            goto L_0x00aa
        L_0x0089:
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r1 = com.moloco.sdk.acm.services.DxDJysLV5r.HISPj7KHQ7
            java.lang.String r0 = r0.o0000OO0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Work Manager failure: "
            r1.<init>(r2)
            java.lang.String r9 = r9.getMessage()
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r1 = 12
            r2 = 0
            com.moloco.sdk.acm.services.DxDJysLV5r.eyd3OXAZgV(r0, r9, r2, r1)
            oOOO0O0O.o00o0Oo0.OooO0O0 r9 = new oOOO0O0O.o00o0Oo0.OooO0O0
            r9.<init>()
        L_0x00aa:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.DBRequestWorker.eyd3OXAZgV(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
