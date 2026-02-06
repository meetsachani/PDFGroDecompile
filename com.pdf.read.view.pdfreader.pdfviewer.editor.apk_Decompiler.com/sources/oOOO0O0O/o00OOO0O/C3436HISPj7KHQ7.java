package oOOO0O0O.o00ooo0O;

import com.applovin.impl.sdk.ad.a;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v4;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o00ooo0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3436HISPj7KHQ7 implements C1505Wja3o2vx62 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3436HISPj7KHQ7(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((a) this.o0000OO).t((v4) obj);
                return;
            default:
                JsonUtils.putString(((v4) obj).a("video_button_properties", (JSONObject) null), "video_button_html", (String) this.o0000OO);
                return;
        }
    }
}
