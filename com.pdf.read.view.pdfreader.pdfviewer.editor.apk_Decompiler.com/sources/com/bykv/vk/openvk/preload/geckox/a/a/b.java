package com.bykv.vk.openvk.preload.geckox.a.a;

import java.io.File;
import java.util.List;

public abstract class b {
    public static final b a = new d();

    /* renamed from: b  reason: collision with root package name */
    public static final b f4033b = new e();
    protected a c;
    protected File d;
    protected List<String> e;

    static {
        new f();
    }

    public abstract void a();

    public void a(a aVar, File file, List<String> list) {
        this.c = aVar;
        this.d = file;
        this.e = list;
    }
}
