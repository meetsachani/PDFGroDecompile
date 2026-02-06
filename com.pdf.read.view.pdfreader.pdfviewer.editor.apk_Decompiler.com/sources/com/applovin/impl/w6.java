package com.applovin.impl;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

public class w6 {
    private final Intent a = new Intent();

    public w6 a(String str, String str2) {
        boolean isValidString = StringUtils.isValidString(str);
        boolean isValidString2 = StringUtils.isValidString(str2);
        if (isValidString && isValidString2) {
            this.a.setDataAndType(Uri.parse(str), str2);
        } else if (isValidString) {
            this.a.setData(Uri.parse(str));
        } else if (isValidString2) {
            this.a.setType(str2);
        }
        return this;
    }

    public w6 b(String str) {
        if (StringUtils.isValidString(str)) {
            this.a.addFlags(Integer.parseInt(str));
        }
        return this;
    }

    public Intent c(String str) {
        Intent createChooser = Intent.createChooser(this.a, StringUtils.emptyIfNull(str));
        createChooser.addFlags(this.a.getFlags());
        return createChooser;
    }

    public w6 d(String str) {
        if (StringUtils.isValidString(str)) {
            this.a.setAction(str);
        }
        return this;
    }

    public w6 e(String str) {
        if (StringUtils.isValidString(str)) {
            this.a.putExtras(JsonUtils.toBundle(JsonUtils.jsonObjectFromJsonString(str, new JSONObject())));
        }
        return this;
    }

    public w6 f(String str) {
        if (StringUtils.isValidString(str) && k0.i()) {
            this.a.setIdentifier(str);
        }
        return this;
    }

    public w6 g(String str) {
        if (StringUtils.isValidString(str)) {
            this.a.setSelector(new Intent(str));
        }
        return this;
    }

    public w6 h(String str) {
        if (StringUtils.isValidString(str)) {
            String[] split = str.split(",");
            if (split.length == 4) {
                this.a.setSourceBounds(new Rect(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), Integer.parseInt(split[3])));
            }
        }
        return this;
    }

    public w6 b(String str, String str2, String str3) {
        if (StringUtils.isValidString(str)) {
            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
            if (unflattenFromString != null) {
                this.a.setComponent(unflattenFromString);
            }
        } else if (StringUtils.isValidString(str2) && StringUtils.isValidString(str3)) {
            this.a.setClassName(str3, str2);
        } else if (StringUtils.isValidString(str3)) {
            this.a.setPackage(str3);
        }
        return this;
    }

    public w6 a(String str) {
        if (StringUtils.isValidString(str)) {
            for (String addCategory : str.split(",")) {
                this.a.addCategory(addCategory);
            }
        }
        return this;
    }

    public w6 a(String str, String str2, String str3) {
        ClipData clipData;
        if (StringUtils.isValidString(str)) {
            Uri parse = Uri.parse(str);
            if (StringUtils.isValidString(str2)) {
                clipData = new ClipData(new ClipDescription(StringUtils.emptyIfNull(str3), new String[]{str2}), new ClipData.Item(parse));
            } else {
                clipData = ClipData.newRawUri(StringUtils.emptyIfNull(str3), parse);
            }
            this.a.setClipData(clipData);
        }
        return this;
    }

    public Intent a() {
        return this.a;
    }
}
