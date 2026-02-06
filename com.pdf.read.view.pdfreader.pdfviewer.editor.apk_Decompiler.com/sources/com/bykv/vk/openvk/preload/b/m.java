package com.bykv.vk.openvk.preload.b;

final class m<IN> implements b<IN> {
    private b<IN> a;

    public m(b<IN> bVar) {
        this.a = bVar;
    }

    public final Object a(IN in) throws Exception {
        throw new UnsupportedOperationException();
    }

    public final <O> O b(Class<? extends d<?, O>> cls) {
        return this.a.b(cls);
    }

    public final <I> I a(Class<? extends d<I, ?>> cls) {
        return this.a.a(cls);
    }
}
