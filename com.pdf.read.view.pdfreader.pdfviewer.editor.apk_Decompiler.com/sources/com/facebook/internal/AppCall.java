package com.facebook.internal;

import android.content.Intent;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.UUID;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppCall {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private static AppCall currentPendingCall;
    @NotNull
    private final UUID callId;
    private int requestCode;
    @Nullable
    private Intent requestIntent;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final boolean access$setCurrentPendingCall(Companion companion, AppCall appCall) {
            boolean z;
            synchronized (companion) {
                AppCall currentPendingCall = companion.getCurrentPendingCall();
                AppCall.access$setCurrentPendingCall$cp(appCall);
                z = currentPendingCall != null;
            }
            return z;
        }

        /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
            java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
            	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
            	at java.util.ArrayList.get(ArrayList.java:435)
            	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
            	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
            	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
            */
        @org.jetbrains.annotations.Nullable
        public final synchronized com.facebook.internal.AppCall finishPendingCall(@org.jetbrains.annotations.NotNull java.util.UUID r4, int r5) {
            /*
                r3 = this;
                monitor-enter(r3)
                java.lang.String r0 = "callId"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)     // Catch:{ all -> 0x002b }
                com.facebook.internal.AppCall r0 = r3.getCurrentPendingCall()     // Catch:{ all -> 0x002b }
                r1 = 0
                if (r0 == 0) goto L_0x002d
                java.util.UUID r2 = r0.getCallId()     // Catch:{ all -> 0x002b }
                boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r4)     // Catch:{ all -> 0x002b }
                if (r4 == 0) goto L_0x002d
                int r4 = r0.getRequestCode()     // Catch:{ all -> 0x002b }
                if (r4 == r5) goto L_0x001e
                goto L_0x002d
            L_0x001e:
                monitor-enter(r3)     // Catch:{ all -> 0x002b }
                r3.getCurrentPendingCall()     // Catch:{ all -> 0x0028 }
                com.facebook.internal.AppCall.access$setCurrentPendingCall$cp(r1)     // Catch:{ all -> 0x0028 }
                monitor-exit(r3)     // Catch:{ all -> 0x002b }
                monitor-exit(r3)
                return r0
            L_0x0028:
                r4 = move-exception
                monitor-exit(r3)     // Catch:{ all -> 0x002b }
                throw r4     // Catch:{ all -> 0x002b }
            L_0x002b:
                r4 = move-exception
                goto L_0x002f
            L_0x002d:
                monitor-exit(r3)
                return r1
            L_0x002f:
                monitor-exit(r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.AppCall.Companion.finishPendingCall(java.util.UUID, int):com.facebook.internal.AppCall");
        }

        @Nullable
        public final AppCall getCurrentPendingCall() {
            return AppCall.access$getCurrentPendingCall$cp();
        }
    }

    public AppCall(int i) {
        this(i, (UUID) null, 2, (C8263OyIbF7L6XB) null);
    }

    public static final /* synthetic */ AppCall access$getCurrentPendingCall$cp() {
        Class<AppCall> cls = AppCall.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            return currentPendingCall;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public static final /* synthetic */ void access$setCurrentPendingCall$cp(AppCall appCall) {
        Class<AppCall> cls = AppCall.class;
        if (!CrashShieldHandler.isObjectCrashing(cls)) {
            try {
                currentPendingCall = appCall;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, cls);
            }
        }
    }

    @Nullable
    public static final synchronized AppCall finishPendingCall(@NotNull UUID uuid, int i) {
        synchronized (AppCall.class) {
            if (CrashShieldHandler.isObjectCrashing(AppCall.class)) {
                return null;
            }
            try {
                AppCall finishPendingCall = Companion.finishPendingCall(uuid, i);
                return finishPendingCall;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, AppCall.class);
                return null;
            }
        }
    }

    @NotNull
    public final UUID getCallId() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.callId;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final int getRequestCode() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return 0;
        }
        try {
            return this.requestCode;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return 0;
        }
    }

    @Nullable
    public final Intent getRequestIntent() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return this.requestIntent;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }

    public final boolean setPending() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return false;
        }
        try {
            return Companion.access$setCurrentPendingCall(Companion, this);
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return false;
        }
    }

    public final void setRequestCode(int i) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                this.requestCode = i;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public final void setRequestIntent(@Nullable Intent intent) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                this.requestIntent = intent;
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    public AppCall(int i, @NotNull UUID uuid) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        this.requestCode = i;
        this.callId = uuid;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AppCall(int r1, java.util.UUID r2, int r3, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L_0x000d
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
        L_0x000d:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.internal.AppCall.<init>(int, java.util.UUID, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
