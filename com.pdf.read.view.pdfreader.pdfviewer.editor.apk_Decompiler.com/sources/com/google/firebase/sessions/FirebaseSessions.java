package com.google.firebase.sessions;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseKt;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.sessions.settings.SessionsSettings;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FirebaseSessions {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "FirebaseSessions";
    /* access modifiers changed from: private */
    @NotNull
    public final FirebaseApp firebaseApp;
    /* access modifiers changed from: private */
    @NotNull
    public final SessionsSettings settings;

    @C8241eyd3OXAZgV(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", l = {51, 55}, m = "invokeSuspend")
    /* renamed from: com.google.firebase.sessions.FirebaseSessions$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;
        final /* synthetic */ FirebaseSessions this$0;

        {
            this.this$0 = r1;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(String str, FirebaseOptions firebaseOptions) {
            Log.w("FirebaseSessions", "FirebaseApp instance deleted. Sessions library will stop collecting data.");
            SessionsActivityLifecycleCallbacks.INSTANCE.setLifecycleClient((SessionLifecycleClient) null);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(this.this$0, sJowARcXwM, sessionLifecycleServiceBinder, eyd3oxazgv);
        }

        /* JADX WARNING: type inference failed for: r0v4, types: [com.google.firebase.FirebaseAppLifecycleListener, java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:25:0x0073  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0079  */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r5.label
                java.lang.String r2 = "FirebaseSessions"
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x001e
                if (r1 == r4) goto L_0x001a
                if (r1 != r3) goto L_0x0012
                kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                goto L_0x0067
            L_0x0012:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x001a:
                kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                goto L_0x002c
            L_0x001e:
                kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                com.google.firebase.sessions.api.FirebaseSessionsDependencies r6 = com.google.firebase.sessions.api.FirebaseSessionsDependencies.INSTANCE
                r5.label = r4
                java.lang.Object r6 = r6.getRegisteredSubscribers$com_google_firebase_firebase_sessions(r5)
                if (r6 != r0) goto L_0x002c
                return r0
            L_0x002c:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                boolean r1 = r6 instanceof java.util.Collection
                if (r1 == 0) goto L_0x0042
                r1 = r6
                java.util.Collection r1 = (java.util.Collection) r1
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L_0x0042
                goto L_0x0099
            L_0x0042:
                java.util.Iterator r6 = r6.iterator()
            L_0x0046:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L_0x0099
                java.lang.Object r1 = r6.next()
                com.google.firebase.sessions.api.SessionSubscriber r1 = (com.google.firebase.sessions.api.SessionSubscriber) r1
                boolean r1 = r1.isDataCollectionEnabled()
                if (r1 == 0) goto L_0x0046
                com.google.firebase.sessions.FirebaseSessions r6 = r5.this$0
                com.google.firebase.sessions.settings.SessionsSettings r6 = r6.settings
                r5.label = r3
                java.lang.Object r6 = r6.updateSettings(r5)
                if (r6 != r0) goto L_0x0067
                return r0
            L_0x0067:
                com.google.firebase.sessions.FirebaseSessions r6 = r5.this$0
                com.google.firebase.sessions.settings.SessionsSettings r6 = r6.settings
                boolean r6 = r6.getSessionsEnabled()
                if (r6 != 0) goto L_0x0079
                java.lang.String r6 = "Sessions SDK disabled. Not listening to lifecycle events."
                android.util.Log.d(r2, r6)
                goto L_0x009e
            L_0x0079:
                com.google.firebase.sessions.SessionLifecycleClient r6 = new com.google.firebase.sessions.SessionLifecycleClient
                oOOO0O0O.oOo00OoO.SJowARcXwM r0 = r4
                r6.<init>(r0)
                com.google.firebase.sessions.SessionLifecycleServiceBinder r0 = r5
                r6.bindToService(r0)
                com.google.firebase.sessions.SessionsActivityLifecycleCallbacks r0 = com.google.firebase.sessions.SessionsActivityLifecycleCallbacks.INSTANCE
                r0.setLifecycleClient(r6)
                com.google.firebase.sessions.FirebaseSessions r6 = r5.this$0
                com.google.firebase.FirebaseApp r6 = r6.firebaseApp
                com.google.firebase.sessions.HISPj7KHQ7 r0 = new com.google.firebase.sessions.HISPj7KHQ7
                r0.<init>()
                r6.addLifecycleEventListener(r0)
                goto L_0x009e
            L_0x0099:
                java.lang.String r6 = "No Sessions subscribers. Not listening to lifecycle events."
                android.util.Log.d(r2, r6)
            L_0x009e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.FirebaseSessions.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final FirebaseSessions getInstance() {
            Object obj = FirebaseKt.getApp(Firebase.INSTANCE).get(FirebaseSessions.class);
            C8255OooO0o0.OooOO0o(obj, "Firebase.app[FirebaseSessions::class.java]");
            return (FirebaseSessions) obj;
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public FirebaseSessions(@NotNull FirebaseApp firebaseApp2, @NotNull SessionsSettings sessionsSettings, @NotNull @Background final C9869SJowARcXwM sJowARcXwM, @NotNull final SessionLifecycleServiceBinder sessionLifecycleServiceBinder) {
        C8255OooO0o0.OooOOO0(firebaseApp2, "firebaseApp");
        C8255OooO0o0.OooOOO0(sessionsSettings, "settings");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "backgroundDispatcher");
        C8255OooO0o0.OooOOO0(sessionLifecycleServiceBinder, "lifecycleServiceBinder");
        this.firebaseApp = firebaseApp2;
        this.settings = sessionsSettings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions SDK.");
        Context applicationContext = firebaseApp2.getApplicationContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(SessionsActivityLifecycleCallbacks.INSTANCE);
            HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(sJowARcXwM), (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1(this, (C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
