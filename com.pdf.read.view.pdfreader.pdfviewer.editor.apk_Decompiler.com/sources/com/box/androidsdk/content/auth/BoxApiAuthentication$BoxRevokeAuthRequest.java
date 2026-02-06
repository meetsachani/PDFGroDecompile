package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.requests.BoxRequest;

class BoxApiAuthentication$BoxRevokeAuthRequest extends BoxRequest<BoxAuthentication$BoxAuthenticationInfo, BoxApiAuthentication$BoxRevokeAuthRequest> {
    private static final long serialVersionUID = 8123965031279971548L;

    public BoxApiAuthentication$BoxRevokeAuthRequest(BoxSession boxSession, String str, String str2, String str3, String str4) {
        super(BoxAuthentication$BoxAuthenticationInfo.class, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.POST;
        a(BoxRequest.ContentTypes.URL_ENCODED);
        this.mBodyMap.put("client_id", str3);
        this.mBodyMap.put("client_secret", str4);
        this.mBodyMap.put("token", str2);
    }
}
