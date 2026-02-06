package com.ironsource;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public final class c5 {
    @Nullable
    private List<String> a = new ArrayList();
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<String> f4662b = new ArrayList();
    @Nullable
    private List<String> c = new ArrayList();

    @Nullable
    public final List<String> a() {
        return this.c;
    }

    @Nullable
    public final List<String> b() {
        return this.f4662b;
    }

    @Nullable
    public final List<String> c() {
        return this.a;
    }

    public final void a(@Nullable List<String> list) {
        this.c = list;
    }

    public final void b(@Nullable List<String> list) {
        this.f4662b = list;
    }

    public final void c(@Nullable List<String> list) {
        this.a = list;
    }
}
