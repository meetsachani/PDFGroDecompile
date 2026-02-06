package com.box.androidsdk.content.requests;

import com.box.androidsdk.content.models.BoxSession;
import com.box.androidsdk.content.models.BoxUser;
import com.box.androidsdk.content.requests.BoxRequest;

public class BoxRequestsUser$GetUserInfo extends BoxRequestItem<BoxUser, BoxRequestsUser$GetUserInfo> {
    public BoxRequestsUser$GetUserInfo(String str, BoxSession boxSession) {
        super(BoxUser.class, (String) null, str, boxSession);
        this.mRequestMethod = BoxRequest.Methods.GET;
    }
}
