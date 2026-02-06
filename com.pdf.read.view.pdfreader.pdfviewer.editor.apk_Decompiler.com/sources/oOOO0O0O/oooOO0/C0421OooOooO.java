package oOOO0O0O.OooOO0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: oOOO0O0O.OooOO0.OooOooO  reason: case insensitive filesystem */
public final class C0421OooOooO implements Iterable {
    private static final String TAG = "TaskStackBuilder";
    private final ArrayList<Intent> mIntents = new ArrayList<>();
    private final Context mSourceContext;

    public C0421OooOooO(Context context) {
        this.mSourceContext = context;
    }

    public final void DxDJysLV5r() {
        if (!this.mIntents.isEmpty()) {
            ArrayList<Intent> arrayList = this.mIntents;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            this.mSourceContext.startActivities(intentArr, (Bundle) null);
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    public final void HISPj7KHQ7(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.mSourceContext.getPackageManager());
        }
        if (component != null) {
            Wja3o2vx62(component);
        }
        this.mIntents.add(intent);
    }

    public final void Wja3o2vx62(ComponentName componentName) {
        Intent intent;
        int size = this.mIntents.size();
        try {
            Context context = this.mSourceContext;
            while (true) {
                String HISPj7KHQ7 = C0420OooOoo0.HISPj7KHQ7(context, componentName);
                if (HISPj7KHQ7 == null) {
                    intent = null;
                } else {
                    ComponentName componentName2 = new ComponentName(componentName.getPackageName(), HISPj7KHQ7);
                    intent = C0420OooOoo0.HISPj7KHQ7(context, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
                }
                if (intent != null) {
                    this.mIntents.add(size, intent);
                    context = this.mSourceContext;
                    componentName = intent.getComponent();
                } else {
                    return;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public final Iterator iterator() {
        return this.mIntents.iterator();
    }
}
