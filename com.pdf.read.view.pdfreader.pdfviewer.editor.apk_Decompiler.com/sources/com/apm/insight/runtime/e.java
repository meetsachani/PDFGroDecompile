package com.apm.insight.runtime;

import com.apm.insight.entity.Header;

public class e {

    /* renamed from: b  reason: collision with root package name */
    private static final e f3237b = new e() {
        private Header a = null;

        public final Object b(String str) {
            if (this.a == null) {
                this.a = Header.b(com.apm.insight.e.g());
            }
            return this.a.f().opt(str);
        }
    };
    private e a;

    public e() {
        this(f3237b);
    }

    public Object a(String str) {
        e eVar = this.a;
        if (eVar != null) {
            return eVar.a(str);
        }
        return null;
    }

    public Object b(String str) {
        e eVar = this.a;
        if (eVar != null) {
            return eVar.b(str);
        }
        return null;
    }

    private e(e eVar) {
        this.a = eVar;
    }
}
