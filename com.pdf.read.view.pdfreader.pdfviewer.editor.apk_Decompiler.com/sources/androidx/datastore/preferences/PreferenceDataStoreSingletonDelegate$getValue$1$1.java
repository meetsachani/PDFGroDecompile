package androidx.datastore.preferences;

import android.content.Context;
import com.ironsource.vc;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PreferenceDataStoreSingletonDelegate$getValue$1$1 extends Lambda implements Function0<File> {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PreferenceDataStoreSingletonDelegate$getValue$1$1(Context context, Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.$applicationContext = context;
        this.this$0 = wja3o2vx62;
    }

    public final File invoke() {
        Context context = this.$applicationContext;
        C8255OooO0o0.OooOO0o(context, "applicationContext");
        String HISPj7KHQ7 = this.this$0.name;
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "name");
        String concat = HISPj7KHQ7.concat(".preferences_pb");
        C8255OooO0o0.OooOOO0(concat, vc.c.f5292b);
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(concat));
    }
}
