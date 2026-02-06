package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class d7 implements uw {
    @Nullable
    private final en a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final AdSize f4686b;

    public static final class a extends Lambda implements Function0<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.a("Load task config is null");
        }
    }

    public static final class b extends Lambda implements Function0<IronSourceError> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.l();
        }
    }

    public d7(@Nullable en enVar, @Nullable AdSize adSize) {
        this.a = enVar;
        this.f4686b = adSize;
    }

    public void a() {
        boolean z = false;
        a(this.a != null, a.a);
        if (this.f4686b != null) {
            z = true;
        }
        a(z, b.a);
    }
}
