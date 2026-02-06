package com.bykv.vk.openvk.preload.geckox.a.a;

public final class a {
    final int a;

    /* renamed from: b  reason: collision with root package name */
    final c f4031b;
    private final b c;

    /* renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a  reason: collision with other inner class name */
    public static final class C0030a {
        /* access modifiers changed from: private */
        public int a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public b f4032b = b.a;
        /* access modifiers changed from: private */
        public c c;

        public final C0030a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0030a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.f4032b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0030a aVar, byte b2) {
        this(aVar);
    }

    public final b a() {
        return this.c;
    }

    private a(C0030a aVar) {
        this.a = aVar.a;
        this.c = aVar.f4032b;
        this.f4031b = aVar.c;
    }
}
