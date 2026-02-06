package oOOO0O0O.oO000;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r implements CookieJar {
    @Nullable
    private List<Cookie> cookies = new ArrayList();

    public final List loadForRequest(HttpUrl httpUrl) {
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        List<Cookie> list = this.cookies;
        if (list == null) {
            return new ArrayList();
        }
        C8255OooO0o0.OooOO0(list);
        return list;
    }

    public final void saveFromResponse(HttpUrl httpUrl, List list) {
        C8255OooO0o0.OooOOO0(httpUrl, "url");
        C8255OooO0o0.OooOOO0(list, "cookies");
        this.cookies = list;
    }
}
