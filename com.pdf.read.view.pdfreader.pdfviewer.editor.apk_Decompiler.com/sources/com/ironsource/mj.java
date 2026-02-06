package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class mj implements uw {
    @Nullable
    private final en a;

    public static final class a extends Lambda implements Function0<IronSourceError> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.a.b("Load task config is null");
        }
    }

    public mj(@Nullable en enVar) {
        this.a = enVar;
    }

    public void a() {
        a(this.a != null, a.a);
    }
}
