package com.box.androidsdk.content.auth;

import com.box.androidsdk.content.models.BoxEntity;
import com.box.androidsdk.content.models.BoxJsonObject;
import com.box.androidsdk.content.models.BoxUser;
import com.facebook.AccessToken;

public class BoxAuthentication$BoxAuthenticationInfo extends BoxJsonObject {
    private static final long serialVersionUID = 2878150977399126399L;

    /* renamed from: a */
    public BoxAuthentication$BoxAuthenticationInfo clone() {
        BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo = new BoxAuthentication$BoxAuthenticationInfo();
        a(boxAuthentication$BoxAuthenticationInfo, this);
        return boxAuthentication$BoxAuthenticationInfo;
    }

    public String b() {
        return g("access_token");
    }

    public String c() {
        return g("refresh_token");
    }

    public Long d() {
        return i(AccessToken.EXPIRES_IN_KEY);
    }

    public Long e() {
        return i("refresh_time");
    }

    @Deprecated
    public String f() {
        return g("base_domain");
    }

    public BoxUser g() {
        return (BoxUser) b(BoxEntity.c(), "user");
    }

    public void h() {
        j("user");
        j("client_id");
        j("access_token");
        j("refresh_token");
    }

    public static void a(BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo, BoxAuthentication$BoxAuthenticationInfo boxAuthentication$BoxAuthenticationInfo2) {
        boxAuthentication$BoxAuthenticationInfo.a_(boxAuthentication$BoxAuthenticationInfo2.i());
    }

    public void b(Long l) {
        a("refresh_time", l);
    }

    public void c(String str) {
        a("refresh_token", str);
    }

    @Deprecated
    public void d(String str) {
        a("base_domain", str);
    }

    public void a(BoxUser boxUser) {
        a("user", (BoxJsonObject) boxUser);
    }

    public void b(String str) {
        a("access_token", str);
    }

    public void a(Long l) {
        a(AccessToken.EXPIRES_IN_KEY, l);
    }

    public void a(String str) {
        a("client_id", str);
    }
}
