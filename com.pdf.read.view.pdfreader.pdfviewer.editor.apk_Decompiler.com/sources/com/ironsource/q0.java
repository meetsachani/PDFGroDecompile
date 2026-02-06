package com.ironsource;

import com.ironsource.o0;
import com.ironsource.sdk.controller.f;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class q0 implements o0, o0.a {
    @NotNull
    private final ReadWriteLock a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, n0> f5070b;

    public q0() {
        this((ReadWriteLock) null, 1, (C8263OyIbF7L6XB) null);
    }

    @Nullable
    public n0 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, f.b.c);
        this.a.readLock().lock();
        try {
            return this.f5070b.get(str);
        } finally {
            this.a.readLock().unlock();
        }
    }

    public q0(@NotNull ReadWriteLock readWriteLock) {
        C8255OooO0o0.OooOOO0(readWriteLock, "readWriteLock");
        this.a = readWriteLock;
        this.f5070b = new LinkedHashMap();
    }

    @NotNull
    public List<n0> a() {
        this.a.readLock().lock();
        List<n0> o0000oo0 = OooOO0.o0000oo0(this.f5070b.values());
        this.a.readLock().unlock();
        return o0000oo0;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(ReadWriteLock readWriteLock, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? new ReentrantReadWriteLock() : readWriteLock);
    }

    public void a(@NotNull l1 l1Var, @NotNull String str) {
        C8255OooO0o0.OooOOO0(l1Var, "adStatus");
        C8255OooO0o0.OooOOO0(str, f.b.c);
        this.a.writeLock().lock();
        try {
            n0 n0Var = this.f5070b.get(str);
            if (n0Var != null) {
                n0Var.a(l1Var);
                n0Var.a(((double) System.currentTimeMillis()) / 1000.0d);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void a(@NotNull n0 n0Var) {
        C8255OooO0o0.OooOOO0(n0Var, "adInfo");
        this.a.writeLock().lock();
        try {
            if (this.f5070b.get(n0Var.c()) == null) {
                this.f5070b.put(n0Var.c(), n0Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void a(@NotNull JSONObject jSONObject, @NotNull l1 l1Var, @NotNull String str) {
        C8255OooO0o0.OooOOO0(jSONObject, "json");
        C8255OooO0o0.OooOOO0(l1Var, "adStatus");
        C8255OooO0o0.OooOOO0(str, f.b.c);
        this.a.writeLock().lock();
        try {
            n0 n0Var = this.f5070b.get(str);
            if (n0Var != null) {
                String optString = jSONObject.optString("bundleId");
                C8255OooO0o0.OooOO0o(optString, "bundleId");
                if (optString.length() > 0) {
                    n0Var.a(optString);
                }
                String optString2 = jSONObject.optString("dynamicDemandSource");
                C8255OooO0o0.OooOO0o(optString2, "dynamicDemandSourceId");
                if (optString2.length() > 0) {
                    n0Var.a(qg.f5084b.a(optString2));
                }
                n0Var.a(l1Var);
            }
            this.a.writeLock().unlock();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }
}
