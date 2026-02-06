package oOOO0O0O.oOOOOoo;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* renamed from: oOOO0O0O.oOOOOoo.OooOO0o  reason: case insensitive filesystem */
public final class C9330OooOO0o {
    @SerializedName("appId")
    private String appId;
    private String channel;
    @SerializedName("pageView")
    private C9328OooOO0 pageView;
    @SerializedName("schemaVersion")
    private String schemaVersion = "1";
    private String timestamp;
    private String url;
    @SerializedName("userAction")
    private C9329OooOO0O userAction;
    @SerializedName("userId")
    private Long userId;
    private String uuid;
    private String version;

    public static C9330OooOO0o HISPj7KHQ7(String str, String str2, Long l, String str3, String str4, String str5, String str6, String str7, String str8, HashMap hashMap) {
        C9330OooOO0o oooOO0o = new C9330OooOO0o();
        oooOO0o.uuid = str;
        oooOO0o.timestamp = str2;
        oooOO0o.userId = l;
        oooOO0o.appId = str3;
        oooOO0o.version = str4;
        oooOO0o.channel = str5;
        oooOO0o.url = str6;
        oooOO0o.pageView = new C9328OooOO0(str7, str8, hashMap);
        return oooOO0o;
    }

    public static C9330OooOO0o Wja3o2vx62(String str, String str2, Long l, String str3, String str4, String str5, String str6, String str7, String str8, HashMap hashMap) {
        C9330OooOO0o oooOO0o = new C9330OooOO0o();
        oooOO0o.uuid = str;
        oooOO0o.timestamp = str2;
        oooOO0o.userId = l;
        oooOO0o.appId = str3;
        oooOO0o.version = str4;
        oooOO0o.channel = str5;
        oooOO0o.userAction = new C9329OooOO0O(str6, str7, str8, hashMap);
        return oooOO0o;
    }
}
