package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.mbsignalcommon.base.e;
import com.mbridge.msdk.mbsignalcommon.mapping.a;
import com.mbridge.msdk.mbsignalcommon.mapping.b;
import com.mbridge.msdk.mbsignalcommon.mraid.c;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class h implements b, Handler.Callback {
    protected Pattern a;

    /* renamed from: b  reason: collision with root package name */
    protected String f5754b;
    protected final int c = 1;
    protected Context d;
    protected WindVaneWebView e;
    protected Handler f;

    public h(Context context) {
        this.d = context;
        this.f = new Handler(Looper.getMainLooper(), this);
    }

    public void a(WindVaneWebView windVaneWebView) {
        this.e = windVaneWebView;
    }

    public boolean b(String str) {
        if (!i.f(str)) {
            return false;
        }
        a(i.c(str));
        d(str);
        return true;
    }

    public a c(String str) {
        if (str == null) {
            return null;
        }
        a a2 = c.a(this.e, str);
        if (a2 != null) {
            a2.f5750b = this.e;
            return a2;
        }
        Matcher matcher = this.a.matcher(str);
        if (matcher.matches()) {
            a aVar = new a();
            int groupCount = matcher.groupCount();
            if (groupCount >= 5) {
                aVar.f = matcher.group(5);
            }
            if (groupCount >= 3) {
                aVar.d = matcher.group(1);
                aVar.g = matcher.group(2);
                String group = matcher.group(3);
                aVar.e = group;
                HashMap<String, String> hashMap = e.k;
                if (hashMap != null && hashMap.containsKey(group)) {
                    aVar.e = e.k.get(aVar.e);
                }
                aVar.f5750b = this.e;
                return aVar;
            }
        }
        return null;
    }

    public void d(String str) {
        this.f5754b = str;
    }

    public boolean handleMessage(Message message) {
        a aVar = (a) message.obj;
        if (aVar == null) {
            return false;
        }
        try {
            if (message.what != 1) {
                return false;
            }
            Object obj = aVar.c;
            b.C0201b bVar = aVar.a;
            if (!(bVar == null || obj == null)) {
                bVar.a(obj, aVar, TextUtils.isEmpty(aVar.f) ? JsonUtils.EMPTY_JSON : aVar.f);
            }
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str) {
        a c2;
        if (!TextUtils.isEmpty(str) && (c2 = c(str)) != null) {
            a(c2);
        }
    }

    public void a(a aVar) {
        WindVaneWebView windVaneWebView = aVar.f5750b;
        Object jsObject = windVaneWebView == null ? null : windVaneWebView.getJsObject(aVar.d);
        if (jsObject != null) {
            try {
                b.C0201b a2 = b.a(this.d.getClassLoader(), jsObject.getClass().getName()).a(aVar.e, Object.class, String.class);
                a2.a();
                if (jsObject instanceof g) {
                    aVar.a = a2;
                    aVar.c = jsObject;
                    a(1, aVar);
                }
            } catch (a e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    public void a(int i, a aVar) {
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = aVar;
        this.f.sendMessage(obtain);
    }

    public void a(Pattern pattern) {
        this.a = pattern;
    }
}
