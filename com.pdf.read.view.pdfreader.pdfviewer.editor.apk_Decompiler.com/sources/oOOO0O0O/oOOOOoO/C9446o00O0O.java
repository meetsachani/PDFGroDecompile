package oOOO0O0O.oOOOOoo;

import com.applovin.impl.sdk.utils.JsonUtils;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;
import zendesk.core.AuthenticationType;

/* renamed from: oOOO0O0O.oOOOOoo.o00O0O  reason: case insensitive filesystem */
public final class C9446o00O0O implements Interceptor {
    private C9385eyd3OXAZgV accessProvider;
    private C9347OooOoo0 coreSettingsStorage;
    private C9354Oooo00o identityManager;
    private C9377Oooooo0 storage;

    public C9446o00O0O(C9354Oooo00o oooo00o, C9385eyd3OXAZgV eyd3oxazgv, C9377Oooooo0 oooooo0, C9347OooOoo0 oooOoo0) {
        this.identityManager = oooo00o;
        this.accessProvider = eyd3oxazgv;
        this.storage = oooooo0;
        this.coreSettingsStorage = oooOoo0;
    }

    public final Response intercept(Interceptor.Chain chain) {
        C9353Oooo00O Wja3o2vx62 = ((C9388o00000o0) this.identityManager).Wja3o2vx62();
        if (((C9388o00000o0) this.identityManager).DxDJysLV5r() == null) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessIntercepto", "Access token is required, intercepting.", new Object[0]);
            AuthenticationType HISPj7KHQ7 = ((o00000OO) this.coreSettingsStorage).Wja3o2vx62().HISPj7KHQ7();
            AuthenticationType authenticationType = AuthenticationType.ANONYMOUS;
            if (authenticationType != HISPj7KHQ7 || !(Wja3o2vx62 instanceof C9380OyIbF7L6XB)) {
                AuthenticationType authenticationType2 = AuthenticationType.JWT;
                if (authenticationType2 != HISPj7KHQ7 || !(Wja3o2vx62 instanceof C9355Oooo0O0)) {
                    ((C9419o000OoOO) this.storage).HISPj7KHQ7();
                    StringBuilder sb = new StringBuilder(160);
                    sb.append("The expected type of authentication is ");
                    if (HISPj7KHQ7 == null) {
                        sb.append("null. Check that settings have been downloaded.");
                    } else if (HISPj7KHQ7 == authenticationType) {
                        sb.append("anonymous.");
                    } else if (HISPj7KHQ7 == authenticationType2) {
                        sb.append("jwt.");
                    }
                    sb.append("\nThe local identity is");
                    if (Wja3o2vx62 == null) {
                        sb.append(" not");
                    }
                    sb.append(" present.\n");
                    if (Wja3o2vx62 != null) {
                        sb.append("The local identity is ");
                        if (Wja3o2vx62 instanceof C9380OyIbF7L6XB) {
                            sb.append("anonymous.");
                        } else if (Wja3o2vx62 instanceof C9355Oooo0O0) {
                            sb.append("jwt.");
                        } else {
                            sb.append("unknown.");
                        }
                    }
                    String sb2 = sb.toString();
                    C7543eyd3OXAZgV.DxDJysLV5r("ZendeskAccessIntercepto", sb2, new Object[0]);
                    return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_2).code(400).message(sb2).body(ResponseBody.create(MediaType.parse("txt/json"), JsonUtils.EMPTY_JSON)).build();
                }
                C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessIntercepto", "JWT Identity found. Requesting and storing auth token.", new Object[0]);
                ((C9447o00Oo0) this.accessProvider).Wja3o2vx62((C9355Oooo0O0) Wja3o2vx62);
            } else {
                C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessIntercepto", "Anonymous Identity found. Requesting and storing auth token.", new Object[0]);
                ((C9447o00Oo0) this.accessProvider).HISPj7KHQ7((C9380OyIbF7L6XB) Wja3o2vx62);
            }
        } else {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessIntercepto", "Access token present, no need to intercept.", new Object[0]);
        }
        return chain.proceed(chain.request());
    }
}
