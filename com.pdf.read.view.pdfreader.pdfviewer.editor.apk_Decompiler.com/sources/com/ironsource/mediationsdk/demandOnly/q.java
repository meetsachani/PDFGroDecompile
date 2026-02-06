package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface q {

    public static final class a {
        @NotNull
        private final String a;

        public a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "adFormat");
            this.a = str;
        }

        @Nullable
        public final IronSourceError a(@NotNull h hVar) {
            C8255OooO0o0.OooOOO0(hVar, "loadParams");
            h.b bVar = (h.b) hVar;
            if (bVar.f() == null) {
                return new IronSourceError(1060, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.a, " was initialized and loaded without Activity"));
            }
            if (bVar.g() == null) {
                return new IronSourceError(510, "Missing banner layout");
            }
            if (bVar.g().isDestroyed()) {
                return new IronSourceError(510, "Banner layout is destroyed");
            }
            ISBannerSize size = bVar.g().getSize();
            if (size == null) {
                return new IronSourceError(510, "Missing banner size");
            }
            if (l.f == size.getDescription() && (size.getHeight() <= 0 || size.getWidth() <= 0)) {
                return new IronSourceError(510, "Unsupported banner size. Height and width must be bigger than 0");
            }
            if (bVar.c() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String b2 = bVar.b();
            if ((b2 == null || b2.length() == 0) && hVar.d()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    public static final class b {
        @NotNull
        private final String a;

        public b(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "adFormat");
            this.a = str;
        }

        @Nullable
        public final IronSourceError a(@NotNull h.d dVar) {
            C8255OooO0o0.OooOOO0(dVar, "loadParams");
            if (dVar.e() == null) {
                return new IronSourceError(1060, C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), this.a, " was initialized and loaded without Activity"));
            }
            if (dVar.c() == null) {
                return new IronSourceError(510, "Missing instance Id");
            }
            String b2 = dVar.b();
            if ((b2 == null || b2.length() == 0) && dVar.d()) {
                return new IronSourceError(510, "Missing adm");
            }
            return null;
        }
    }

    @Nullable
    IronSourceError a();
}
