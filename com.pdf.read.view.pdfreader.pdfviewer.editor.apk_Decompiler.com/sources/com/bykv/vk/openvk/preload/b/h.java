package com.bykv.vk.openvk.preload.b;

public final class h {
    Class<? extends d> a;

    /* renamed from: b  reason: collision with root package name */
    private com.bykv.vk.openvk.preload.b.b.a f4024b;
    private Object[] c;

    public static final class a {
        /* access modifiers changed from: private */
        public Class<? extends d> a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public com.bykv.vk.openvk.preload.b.b.a f4025b;
        /* access modifiers changed from: private */
        public Object[] c;

        private a() {
        }

        public static a a() {
            return new a();
        }

        public final h b() {
            return new h(this, (byte) 0);
        }

        public final a a(Class<? extends d> cls) {
            if (cls != null) {
                this.a = cls;
                return this;
            }
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final a a(com.bykv.vk.openvk.preload.b.b.a aVar) {
            this.f4025b = aVar;
            return this;
        }

        public final a a(Object... objArr) {
            this.c = objArr;
            return this;
        }
    }

    public /* synthetic */ h(a aVar, byte b2) {
        this(aVar);
    }

    public final com.bykv.vk.openvk.preload.b.b.a a() {
        return this.f4024b;
    }

    public final Object[] b() {
        return this.c;
    }

    private h(a aVar) {
        this.a = aVar.a;
        this.f4024b = aVar.f4025b;
        this.c = aVar.c;
        if (this.a == null) {
            throw new IllegalArgumentException("Interceptor class == null");
        }
    }
}
