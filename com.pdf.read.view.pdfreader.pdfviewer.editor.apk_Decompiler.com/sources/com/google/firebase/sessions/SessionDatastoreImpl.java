package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.preferences.HISPj7KHQ7;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.google.firebase.annotations.concurrent.Background;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.C7020OooO0Oo;
import oOOO0O0O.o000o0OO.C1625cWbN6pumKk;
import oOOO0O0O.o000o0Oo.C1627HISPj7KHQ7;
import oOOO0O0O.o000o0oo.C1643DxDJysLV5r;
import oOOO0O0O.o000o0oo.C1646Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOOO.C8278Wja3o2vx62;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionDatastoreImpl implements SessionDatastore {
    /* access modifiers changed from: private */
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "FirebaseSessionsRepo";
    /* access modifiers changed from: private */
    @NotNull
    public static final C8278Wja3o2vx62 dataStore$delegate = HISPj7KHQ7.HISPj7KHQ7(SessionDataStoreConfigs.INSTANCE.getSESSIONS_CONFIG_NAME(), new C1627HISPj7KHQ7(SessionDatastoreImpl$Companion$dataStore$2.INSTANCE));
    /* access modifiers changed from: private */
    @NotNull
    public final Context appContext;
    @NotNull
    private final C9869SJowARcXwM backgroundDispatcher;
    /* access modifiers changed from: private */
    @NotNull
    public final AtomicReference<FirebaseSessionsData> currentSessionFromDatastore = new AtomicReference<>();
    /* access modifiers changed from: private */
    @NotNull
    public final C8507R7N8DF4OVS firebaseSessionDataFlow;

    @C8241eyd3OXAZgV(c = "com.google.firebase.sessions.SessionDatastoreImpl$1", f = "SessionDatastore.kt", l = {88}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.SessionDatastoreImpl$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;
        final /* synthetic */ SessionDatastoreImpl this$0;

        {
            this.this$0 = r1;
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(this.this$0, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                C8507R7N8DF4OVS access$getFirebaseSessionDataFlow$p = this.this$0.firebaseSessionDataFlow;
                final SessionDatastoreImpl sessionDatastoreImpl = this.this$0;
                AnonymousClass1 r1 = new C8510cWbN6pumKk() {
                    @Nullable
                    public final Object emit(@NotNull FirebaseSessionsData firebaseSessionsData, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
                        sessionDatastoreImpl.currentSessionFromDatastore.set(firebaseSessionsData);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (access$getFirebaseSessionDataFlow$p.collect(r1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final class Companion {
        static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;

        static {
            PropertyReference2Impl propertyReference2Impl = new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
            C8256OooO0oO.OooO00o(propertyReference2Impl);
            $$delegatedProperties = new KProperty[]{propertyReference2Impl};
        }

        private Companion() {
        }

        /* access modifiers changed from: private */
        public final C1625cWbN6pumKk getDataStore(Context context) {
            return (C1625cWbN6pumKk) SessionDatastoreImpl.dataStore$delegate.getValue(context, $$delegatedProperties[0]);
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class FirebaseSessionDataKeys {
        @NotNull
        public static final FirebaseSessionDataKeys INSTANCE = new FirebaseSessionDataKeys();
        @NotNull
        private static final C1646Wja3o2vx62 SESSION_ID = new C1646Wja3o2vx62(SDKAnalyticsEvents.PARAMETER_SESSION_ID);

        private FirebaseSessionDataKeys() {
        }

        @NotNull
        public final C1646Wja3o2vx62 getSESSION_ID() {
            return SESSION_ID;
        }
    }

    public SessionDatastoreImpl(@NotNull Context context, @NotNull @Background C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(context, "appContext");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "backgroundDispatcher");
        this.appContext = context;
        this.backgroundDispatcher = sJowARcXwM;
        this.firebaseSessionDataFlow = new SessionDatastoreImpl$special$$inlined$map$1(new C7020OooO0Oo(Companion.getDataStore(context).getData(), new SessionDatastoreImpl$firebaseSessionDataFlow$1((C9872eyd3OXAZgV<? super SessionDatastoreImpl$firebaseSessionDataFlow$1>) null)), this);
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(sJowARcXwM), (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1(this, (C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
    }

    /* access modifiers changed from: private */
    public final FirebaseSessionsData mapSessionsData(C1643DxDJysLV5r dxDJysLV5r) {
        return new FirebaseSessionsData((String) dxDJysLV5r.Wja3o2vx62(FirebaseSessionDataKeys.INSTANCE.getSESSION_ID()));
    }

    @Nullable
    public String getCurrentSessionId() {
        FirebaseSessionsData firebaseSessionsData = this.currentSessionFromDatastore.get();
        if (firebaseSessionsData != null) {
            return firebaseSessionsData.getSessionId();
        }
        return null;
    }

    public void updateSessionId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "sessionId");
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(this.backgroundDispatcher), (C9869SJowARcXwM) null, (CoroutineStart) null, new SessionDatastoreImpl$updateSessionId$1(this, str, (C9872eyd3OXAZgV<? super SessionDatastoreImpl$updateSessionId$1>) null), 3);
    }
}
