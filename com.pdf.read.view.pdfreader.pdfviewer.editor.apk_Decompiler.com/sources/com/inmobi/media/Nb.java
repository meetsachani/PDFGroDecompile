package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class Nb extends Lambda implements Function0 {
    public static final Nb a = new Nb();

    public Nb() {
        super(0);
    }

    public final Object invoke() {
        Pb.a.getClass();
        C5796e6 e6Var = Pb.j;
        int i = 0;
        if (e6Var != null) {
            i = e6Var.a.getInt("cnt", 0);
        }
        return Integer.valueOf(i);
    }
}
