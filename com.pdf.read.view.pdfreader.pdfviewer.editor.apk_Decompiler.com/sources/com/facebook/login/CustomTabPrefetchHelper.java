package com.facebook.login;

import android.content.ComponentName;
import android.net.Uri;
import java.util.ArrayList;
import java.util.concurrent.locks.ReentrantLock;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CustomTabPrefetchHelper extends C1651OooO {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public static C1653OooO0O0 client;
    /* access modifiers changed from: private */
    @NotNull
    public static final ReentrantLock lock = new ReentrantLock();
    /* access modifiers changed from: private */
    @Nullable
    public static C1662OooOO0o session;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static void HISPj7KHQ7() {
            C1653OooO0O0 access$getClient$cp;
            CustomTabPrefetchHelper.lock.lock();
            if (CustomTabPrefetchHelper.session == null && (access$getClient$cp = CustomTabPrefetchHelper.client) != null) {
                CustomTabPrefetchHelper.session = access$getClient$cp.eyd3OXAZgV((C1669eyd3OXAZgV) null);
            }
            CustomTabPrefetchHelper.lock.unlock();
        }

        public static final /* synthetic */ void access$prepareSession(Companion companion) {
            companion.getClass();
            HISPj7KHQ7();
        }

        @Nullable
        public final C1662OooOO0o getPreparedSessionOnce() {
            CustomTabPrefetchHelper.lock.lock();
            C1662OooOO0o access$getSession$cp = CustomTabPrefetchHelper.session;
            CustomTabPrefetchHelper.session = null;
            CustomTabPrefetchHelper.lock.unlock();
            return access$getSession$cp;
        }

        public final void mayLaunchUrl(@NotNull Uri uri) {
            C8255OooO0o0.OooOOO0(uri, "url");
            HISPj7KHQ7();
            CustomTabPrefetchHelper.lock.lock();
            C1662OooOO0o access$getSession$cp = CustomTabPrefetchHelper.session;
            if (access$getSession$cp != null) {
                access$getSession$cp.R7N8DF4OVS(uri, (ArrayList) null);
            }
            CustomTabPrefetchHelper.lock.unlock();
        }
    }

    @Nullable
    public static final C1662OooOO0o getPreparedSessionOnce() {
        return Companion.getPreparedSessionOnce();
    }

    public static final void mayLaunchUrl(@NotNull Uri uri) {
        Companion.mayLaunchUrl(uri);
    }

    public void onCustomTabsServiceConnected(@NotNull ComponentName componentName, @NotNull C1653OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(componentName, "name");
        C8255OooO0o0.OooOOO0(oooO0O0, "newClient");
        oooO0O0.DxDJysLV5r();
        client = oooO0O0;
        Companion.access$prepareSession(Companion);
    }

    public void onServiceDisconnected(@NotNull ComponentName componentName) {
        C8255OooO0o0.OooOOO0(componentName, "componentName");
    }
}
