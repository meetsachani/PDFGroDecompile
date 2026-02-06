package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.m5;
import com.ironsource.mediationsdk.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface a {

    /* renamed from: com.ironsource.mediationsdk.demandOnly.a$a  reason: collision with other inner class name */
    public static final class C0137a implements a {
        @NotNull
        private final List<m5> a;

        public C0137a() {
            this((List) null, 1, (C8263OyIbF7L6XB) null);
        }

        @Nullable
        public m5 a(@NotNull String str) {
            T t;
            C8255OooO0o0.OooOOO0(str, "instanceName");
            Iterator<T> it2 = this.a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    t = null;
                    break;
                }
                t = it2.next();
                if (C8255OooO0o0.OooO0o(((m5) t).c(), str)) {
                    break;
                }
            }
            return (m5) t;
        }

        @NotNull
        public String b() {
            if (this.a.isEmpty()) {
                return "";
            }
            return "1" + ((m5) OooOO0.o00000oO(this.a)).c();
        }

        @Nullable
        public m5 get(int i) {
            if (i < 0 || i >= this.a.size()) {
                return null;
            }
            return this.a.get(i);
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        public C0137a(@NotNull List<m5> list) {
            C8255OooO0o0.OooOOO0(list, d.h);
            this.a = list;
        }

        @NotNull
        public List<m5> a() {
            return this.a;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ C0137a(List list, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? new ArrayList() : list);
        }
    }

    @Nullable
    m5 a(@NotNull String str);

    @NotNull
    List<m5> a();

    @NotNull
    String b();

    @Nullable
    m5 get(int i);

    boolean isEmpty();
}
