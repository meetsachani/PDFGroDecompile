package com.moloco.sdk.internal.ortb.model;

import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import org.jetbrains.annotations.NotNull;

@C8599DxDJysLV5r
public enum l {
    Start,
    Center,
    End,
    Left,
    Right;
    
    @NotNull
    public static final c Companion = null;
    @NotNull
    public static final C8218SJowARcXwM a = null;

    public static final class b extends Lambda implements Function0<KSerializer> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final KSerializer invoke() {
            return OooOO0O.HISPj7KHQ7;
        }
    }

    public static final class c {
        @NotNull
        public final KSerializer serializer() {
            return (KSerializer) l.a.getValue();
        }
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [com.moloco.sdk.internal.ortb.model.l$c, java.lang.Object] */
    static {
        Companion = new Object();
        a = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.PUBLICATION, b.a);
    }
}
