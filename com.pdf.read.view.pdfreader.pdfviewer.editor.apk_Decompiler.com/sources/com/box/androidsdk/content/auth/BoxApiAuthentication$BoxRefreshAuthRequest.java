package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;
import com.box.androidsdk.content.requests.BoxResponse;
import com.box.androidsdk.content.utils.HISPj7KHQ7;

class BoxApiAuthentication$BoxRefreshAuthRequest extends BoxRequest<BoxAuthentication$BoxAuthenticationInfo, BoxApiAuthentication$BoxRefreshAuthRequest> {
    private static final long serialVersionUID = 8123965031279971570L;

    public BoxApiAuthentication$BoxRefreshAuthRequest(BoxSession boxSession, String str, String str2, String str3, String str4) {
        super(BoxAuthentication$BoxAuthenticationInfo.class, str, boxSession);
        this.mContentType = BoxRequest.ContentTypes.URL_ENCODED;
        this.mRequestMethod = BoxRequest.Methods.POST;
        this.mBodyMap.put("grant_type", "refresh_token");
        this.mBodyMap.put("refresh_token", str2);
        this.mBodyMap.put("client_id", str3);
        this.mBodyMap.put("client_secret", str4);
        if (boxSession.h() != null) {
            a(boxSession.h(), boxSession.i());
        }
        if (boxSession.l() != null) {
            a(boxSession.l().longValue());
        }
    }

    public BoxApiAuthentication$BoxRefreshAuthRequest a(long j) {
        this.mBodyMap.put("box_refresh_token_expires_at", Long.toString(j));
        return this;
    }

    public BoxApiAuthentication$BoxRefreshAuthRequest a(String str, String str2) {
        if (!HISPj7KHQ7.BsUTWEAMAI(str)) {
            this.mBodyMap.put("device_id", str);
        }
        if (!HISPj7KHQ7.BsUTWEAMAI(str2)) {
            this.mBodyMap.put("device_name", str2);
        }
        return this;
    }

    public void a(BoxResponse<BoxAuthentication$BoxAuthenticationInfo> boxResponse) throws BoxException {
        super.a(boxResponse);
        if (boxResponse.c()) {
            boxResponse.a().a(this.mSession.d());
        }
    }
}
