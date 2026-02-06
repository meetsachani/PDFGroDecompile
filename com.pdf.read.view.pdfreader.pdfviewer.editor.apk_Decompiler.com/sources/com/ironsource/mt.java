package com.ironsource;

import java.util.List;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.Nullable;

public final class mt {
    @Nullable
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f5007b;
    private final boolean c;

    public mt(@Nullable String str, @Nullable List<String> list, boolean z) {
        this.a = str;
        this.f5007b = list;
        this.c = z;
    }

    public final boolean a() {
        if (this.c) {
            List<String> list = this.f5007b;
            if (list != null && !list.isEmpty()) {
                for (String str : list) {
                    String str2 = this.a;
                    if (str2 != null && C8337OooOOo0.o0ooOOo(str2, str, false)) {
                        return true;
                    }
                }
            }
        } else {
            List<String> list2 = this.f5007b;
            if (list2 != null && !list2.isEmpty()) {
                for (String str3 : list2) {
                    String str4 = this.a;
                    if (str4 != null && OooOO0.o0Oo0oo(str4, str3, false)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt(String str, List list, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, list, (i & 4) != 0 ? false : z);
    }
}
