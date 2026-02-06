package oOOO0O0O.oOOOOooO;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9736BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9737DxDJysLV5r;

public final class o0000O0O {
    private final DateFormat iso8601;
    private final C9737DxDJysLV5r requestExtractor = new Wja3o2vx62(13);
    private final C9487OooOooO requestService;
    private final C9737DxDJysLV5r requestsExtractor = new Wja3o2vx62(12);

    public o0000O0O(C9487OooOooO oooOooO) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.iso8601 = simpleDateFormat;
        this.requestService = oooOooO;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    public final void HISPj7KHQ7(String str, String str2, C9533o0000oO o0000oo) {
        this.requestService.Wja3o2vx62(str, str2, "public_updated_at,last_commenting_agents,last_comment,first_comment").Oooo000(new C9736BsUTWEAMAI(o0000oo, this.requestsExtractor));
    }

    public final void Wja3o2vx62(String str, C9533o0000oO o0000oo) {
        this.requestService.HISPj7KHQ7(str, "public_updated_at,last_commenting_agents,last_comment,first_comment").Oooo000(new C9736BsUTWEAMAI(o0000oo, this.requestsExtractor));
    }
}
