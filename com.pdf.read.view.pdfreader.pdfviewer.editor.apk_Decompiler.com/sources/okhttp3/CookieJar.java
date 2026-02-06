package okhttp3;

import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public interface CookieJar {
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;
    @NotNull
    public static final CookieJar NO_COOKIES = new Companion.NoCookies();

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class NoCookies implements CookieJar {
            @NotNull
            public List<Cookie> loadForRequest(@NotNull HttpUrl httpUrl) {
                C8255OooO0o0.OooOOO0(httpUrl, "url");
                return EmptyList.INSTANCE;
            }

            public void saveFromResponse(@NotNull HttpUrl httpUrl, @NotNull List<Cookie> list) {
                C8255OooO0o0.OooOOO0(httpUrl, "url");
                C8255OooO0o0.OooOOO0(list, "cookies");
            }
        }

        private Companion() {
        }
    }

    @NotNull
    List<Cookie> loadForRequest(@NotNull HttpUrl httpUrl);

    void saveFromResponse(@NotNull HttpUrl httpUrl, @NotNull List<Cookie> list);
}
