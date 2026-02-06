package com.ironsource;

import kotlin.Result;
import kotlin.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class h8 implements mf {
    @Nullable
    private final Boolean a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f4810b;
    @Nullable
    private final o8 c;

    public h8(@Nullable Boolean bool, @Nullable Integer num, @Nullable o8 o8Var) {
        this.a = bool;
        this.f4810b = num;
        this.c = o8Var;
    }

    @NotNull
    public Object a() {
        Exception exc;
        Object obj;
        Boolean bool = this.a;
        if (bool == null) {
            exc = new Exception("enabled flag is not provided or invalid");
        } else {
            if (!bool.booleanValue()) {
                obj = Boolean.FALSE;
            } else {
                Integer num = this.f4810b;
                if (num == null || num.intValue() <= 0) {
                    exc = new Exception("limit flag is not provided or invalid");
                } else if (this.c == null) {
                    exc = new Exception("unit flag is not provided or invalid");
                } else {
                    obj = Boolean.TRUE;
                }
            }
            return Result.m4391constructorimpl(obj);
        }
        obj = Wja3o2vx62.HISPj7KHQ7(exc);
        return Result.m4391constructorimpl(obj);
    }
}
