package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.i;

public abstract class k<IN, OUT> extends d<IN, OUT> {
    private IN d;

    public final Object a(b<OUT> bVar, IN in) throws Throwable {
        this.d = in;
        try {
            return bVar.a(a());
        } catch (i.a e) {
            return a(bVar, e.getCause());
        } catch (Throwable th) {
            return a(bVar, th);
        }
    }

    public abstract boolean a(Throwable th);

    public final IN g() {
        return this.d;
    }

    private Object a(b<OUT> bVar, Throwable th) throws Throwable {
        while (a(th)) {
            try {
                return bVar.a(a());
            } catch (i.a e) {
                th = e.getCause();
            } catch (Throwable th2) {
                th = th2;
            }
        }
        throw th;
    }

    public OUT a() {
        return this.d;
    }
}
