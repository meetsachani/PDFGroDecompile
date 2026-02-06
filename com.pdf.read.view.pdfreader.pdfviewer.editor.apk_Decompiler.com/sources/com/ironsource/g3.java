package com.ironsource;

import com.ironsource.s9;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class g3 implements o3 {
    @NotNull
    private final j3 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final zf f4787b;
    @NotNull
    private final nn<Integer, Integer> c;
    @NotNull
    private final s9 d;
    @NotNull
    private List<l3> e;

    public g3(@NotNull j3 j3Var, @NotNull zf zfVar, @NotNull nn<Integer, Integer> nnVar, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(j3Var, "eventBaseData");
        C8255OooO0o0.OooOOO0(zfVar, "eventsManager");
        C8255OooO0o0.OooOOO0(nnVar, "eventsMapper");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = j3Var;
        this.f4787b = zfVar;
        this.c = nnVar;
        this.d = s9Var;
        this.e = new ArrayList();
    }

    public void a() {
        this.e.clear();
    }

    @NotNull
    public final List<l3> b() {
        return this.e;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g3(j3 j3Var, zf zfVar, nn nnVar, s9 s9Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(j3Var, zfVar, nnVar, (i & 8) != 0 ? new s9.a() : s9Var);
    }

    private final JSONObject b(List<? extends l3> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (l3 a2 : list) {
            a2.a(linkedHashMap);
        }
        return new JSONObject(linkedHashMap);
    }

    public void a(int i, @NotNull List<l3> list) {
        C8255OooO0o0.OooOOO0(list, "arrayList");
        try {
            for (l3 add : this.a.a()) {
                list.add(add);
            }
            for (l3 add2 : this.e) {
                list.add(add2);
            }
            this.f4787b.a(new zb(this.c.a(Integer.valueOf(i)).intValue(), this.d.a(), b(list)));
        } catch (Exception e2) {
            System.out.println(C3038OoooO.OooO0Oo(e2, C5436HISPj7KHQ7.SJowARcXwM(e2, "LogRemote | Exception: ")));
        }
    }

    public final void a(@NotNull List<l3> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.e = list;
    }

    public void a(@NotNull l3... l3VarArr) {
        C8255OooO0o0.OooOOO0(l3VarArr, "analyticsEventEntity");
        for (l3 add : l3VarArr) {
            this.e.add(add);
        }
    }
}
