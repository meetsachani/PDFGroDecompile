package com.bytedance.sdk.component.adexpress.EM;

import android.net.Uri;
import android.text.TextUtils;

public class VH {

    public enum Is {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");
        
        private String eV;

        private Is(String str) {
            this.eV = str;
        }

        public String Is() {
            return this.eV;
        }
    }

    public static Is Is(String str) {
        Is is = Is.IMAGE;
        if (TextUtils.isEmpty(str)) {
            return is;
        }
        try {
            String path = Uri.parse(str).getPath();
            return path != null ? path.endsWith(".css") ? Is.CSS : path.endsWith(".js") ? Is.JS : (path.endsWith(".jpg") || path.endsWith(".gif") || path.endsWith(".png") || path.endsWith(".jpeg") || path.endsWith(".webp") || path.endsWith(".bmp")) ? is : path.endsWith(".ico") ? is : path.endsWith(".html") ? Is.HTML : is : is;
        } catch (Throwable unused) {
            return is;
        }
    }

    public static boolean vDE(String str) {
        Uri parse;
        if (TextUtils.isEmpty(str) || (parse = Uri.parse(str)) == null) {
            return false;
        }
        String path = parse.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
