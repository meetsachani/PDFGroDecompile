package oOOO0O0O.o00o0O0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.window.core.VerificationMode;
import oOOO0O0O.o00o0O00.C2784DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o {
    public static final OooO0o HISPj7KHQ7 = new Object();

    public final OooOOOO HISPj7KHQ7(Context context) {
        OooOOOO oooOOOO = OooOOOO.eyd3OXAZgV;
        C8255OooO0o0.OooOOO0(context, "context");
        try {
            PackageManager.Property property = context.getPackageManager().getProperty("android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", context.getPackageName());
            C8255OooO0o0.OooOO0o(property, "try {\n                co…OT_DECLARED\n            }");
            if (property.isBoolean()) {
                return property.getBoolean() ? OooOOOO.HISPj7KHQ7 : OooOOOO.Wja3o2vx62;
            }
            if (C2784DxDJysLV5r.HISPj7KHQ7() == VerificationMode.LOG) {
                Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must have a boolean value");
            }
            return oooOOOO;
        } catch (PackageManager.NameNotFoundException unused) {
            if (C2784DxDJysLV5r.HISPj7KHQ7() == VerificationMode.LOG) {
                Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must be set and enabled in AndroidManifest.xml to use splits APIs.");
            }
            return oooOOOO;
        } catch (Exception e) {
            if (C2784DxDJysLV5r.HISPj7KHQ7() == VerificationMode.LOG) {
                Log.e("EmbeddingBackend", "PackageManager.getProperty is not supported", e);
            }
            return oooOOOO;
        }
    }
}
