package com.bytedance.sdk.openadsdk.multipro.Eq;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.rJU.Is.rJU;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.text.pdf.PdfBoolean;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Is implements com.bytedance.sdk.openadsdk.multipro.Is {
    private static rJU EM() {
        try {
            if (uQ.Is() != null) {
                return com.bytedance.sdk.openadsdk.multipro.Is.Is.Is(uQ.Is());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String Eq() {
        if (uQ.Is() == null) {
            return null;
        }
        try {
            rJU EM = EM();
            if (EM != null) {
                return EM.Is(Uri.parse(eV() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String eV() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), EM.vDE, "/t_frequent/");
    }

    public static boolean vDE() {
        if (uQ.Is() == null) {
            return false;
        }
        try {
            rJU EM = EM();
            if (EM != null) {
                return "true".equals(EM.Is(Uri.parse(eV() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public int Is(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public int Is(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    public Cursor Is(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    public Uri Is(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    public static boolean Is(String str) {
        if (uQ.Is() == null) {
            return false;
        }
        try {
            rJU EM = EM();
            if (EM != null) {
                return "true".equals(EM.Is(Uri.parse(eV() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @NonNull
    public String Is() {
        return "t_frequent";
    }

    public String Is(@NonNull Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING)[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.bTR.Is.Is().Is(uri.getQueryParameter("rit")) ? "true" : PdfBoolean.FALSE;
        } else if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.bTR.Is.Is().vDE() ? "true" : PdfBoolean.FALSE;
        } else {
            if ("maxRit".equals(str)) {
                return com.bytedance.sdk.openadsdk.core.bTR.Is.Is().Eq();
            }
            return null;
        }
    }
}
