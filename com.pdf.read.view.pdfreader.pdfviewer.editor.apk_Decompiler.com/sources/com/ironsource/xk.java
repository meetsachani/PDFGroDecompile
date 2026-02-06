package com.ironsource;

import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

public class xk {
    private static xk c;
    private final HashSet<ImpressionDataListener> a = new HashSet<>();

    /* renamed from: b  reason: collision with root package name */
    private ConcurrentHashMap<String, List<String>> f5348b = new ConcurrentHashMap<>();

    public static synchronized xk b() {
        xk xkVar;
        synchronized (xk.class) {
            try {
                if (c == null) {
                    c = new xk();
                }
                xkVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return xkVar;
    }

    public HashSet<ImpressionDataListener> a() {
        return this.a;
    }

    public ConcurrentHashMap<String, List<String>> c() {
        return this.f5348b;
    }

    public void d() {
        synchronized (this) {
            this.a.clear();
        }
    }

    public void a(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.a.add(impressionDataListener);
        }
    }

    public void b(@NotNull ImpressionDataListener impressionDataListener) {
        synchronized (this) {
            this.a.remove(impressionDataListener);
        }
    }

    public void a(String str, List<String> list) {
        this.f5348b.put(str, list);
    }
}
