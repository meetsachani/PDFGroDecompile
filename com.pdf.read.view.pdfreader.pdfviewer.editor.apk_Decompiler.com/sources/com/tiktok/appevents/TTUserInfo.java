package com.tiktok.appevents;

import android.content.Context;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.Serializable;
import java.security.MessageDigest;
import oOOO0O0O.oO00Oo0o.DxDJysLV5r;
import org.json.JSONObject;

public class TTUserInfo implements Cloneable, Serializable {
    static final String TAG = "com.tiktok.appevents.TTUserInfo";
    public static volatile TTUserInfo sharedInstance = new TTUserInfo();
    String anonymousId;
    String email;
    String externalId;
    String externalUserName;
    transient boolean isIdentified = false;
    String phoneNumber;

    public static void reset(Context context, boolean z) {
        sharedInstance.anonymousId = DxDJysLV5r.Wja3o2vx62(context, z);
        sharedInstance.externalId = null;
        sharedInstance.externalUserName = null;
        sharedInstance.phoneNumber = null;
        sharedInstance.email = null;
        sharedInstance.isIdentified = false;
    }

    private String toSha256(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest instance = MessageDigest.getInstance("SHA-256");
            instance.update(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b2 : instance.digest()) {
                sb.append(Integer.toString((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + PublisherCallbacks.NORMAL_FLOW, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception e) {
            HISPj7KHQ7.HISPj7KHQ7(TAG, e);
            return null;
        }
    }

    public boolean isIdentified() {
        return this.isIdentified;
    }

    public void setEmail(String str) {
        this.email = toSha256(str);
    }

    public void setExternalId(String str) {
        this.externalId = toSha256(str);
    }

    public void setExternalUserName(String str) {
        this.externalUserName = toSha256(str);
    }

    public void setIdentified() {
        this.isIdentified = true;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = toSha256(str);
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("anonymous_id", this.anonymousId);
            String str = this.externalId;
            if (str != null) {
                jSONObject.put("external_id", str);
            }
            String str2 = this.externalUserName;
            if (str2 != null) {
                jSONObject.put("external_username", str2);
            }
            String str3 = this.phoneNumber;
            if (str3 != null) {
                jSONObject.put("phone_number", str3);
            }
            String str4 = this.email;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
        } catch (Exception e) {
            HISPj7KHQ7.HISPj7KHQ7(TAG, e);
        }
        return jSONObject;
    }

    public TTUserInfo clone() {
        try {
            return (TTUserInfo) super.clone();
        } catch (Exception unused) {
            return new TTUserInfo();
        }
    }
}
