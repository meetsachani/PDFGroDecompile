package org.koin.androidx.scope;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public abstract class RetainedScopeActivity extends AppCompatActivity implements C9233HISPj7KHQ7 {
    @NotNull
    private final C8218SJowARcXwM scope$delegate = HISPj7KHQ7.Wja3o2vx62(new ComponentActivityExtKt$activityRetainedScope$1(this));

    public RetainedScopeActivity() {
        super(0);
    }

    public final org.koin.core.scope.HISPj7KHQ7 BsUTWEAMAI() {
        return (org.koin.core.scope.HISPj7KHQ7) this.scope$delegate.getValue();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (BsUTWEAMAI() == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }
}
