package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.multipro.EM.Eq;
import com.bytedance.sdk.openadsdk.multipro.Eq.Is;
import com.bytedance.sdk.openadsdk.multipro.Is.vDE;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class eV implements Is {
    private static final List<Is> Eq;
    private static volatile eV Is;
    private static WeakReference<Context> vDE;

    static {
        List<Is> synchronizedList = Collections.synchronizedList(new ArrayList());
        Eq = synchronizedList;
        synchronizedList.add(new Eq());
        synchronizedList.add(new vDE());
        synchronizedList.add(new Is());
        synchronizedList.add(new com.bytedance.sdk.openadsdk.EM.Is.eV(new com.bytedance.sdk.component.rJU.Is.vDE.vDE.vDE()));
        Iterator<Is> it2 = synchronizedList.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private eV() {
    }

    private boolean Eq(Uri uri) {
        return true;
    }

    public static eV Is(Context context) {
        if (context != null) {
            vDE = new WeakReference<>(context.getApplicationContext());
        }
        if (Is == null) {
            synchronized (eV.class) {
                try {
                    if (Is == null) {
                        Is = new eV();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    private Is vDE(Uri uri) {
        if (uri == null || !Eq(uri)) {
            return null;
        }
        String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (Is next : Eq) {
            if (str.equals(next.Is())) {
                return next;
            }
        }
        return null;
    }

    @NonNull
    public String Is() {
        return "";
    }

    public Cursor Is(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        try {
            Is vDE2 = vDE(uri);
            if (vDE2 != null) {
                return vDE2.Is(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String Is(@NonNull Uri uri) {
        try {
            Is vDE2 = vDE(uri);
            if (vDE2 != null) {
                return vDE2.Is(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public Uri Is(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        try {
            Is vDE2 = vDE(uri);
            if (vDE2 != null) {
                return vDE2.Is(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public int Is(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        try {
            Is vDE2 = vDE(uri);
            if (vDE2 != null) {
                return vDE2.Is(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public int Is(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        try {
            Is vDE2 = vDE(uri);
            if (vDE2 != null) {
                return vDE2.Is(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
