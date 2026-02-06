package oOOO0O0O.o000OOO;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000OOo0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o000OOO.OooOoo0  reason: case insensitive filesystem */
public final class C1438OooOoo0 implements Iterable {
    private static final String TAG = "TaskStackBuilder";
    private final ArrayList<Intent> mIntents = new ArrayList<>();
    private final Context mSourceContext;

    public C1438OooOoo0(Context context) {
        this.mSourceContext = context;
    }

    public final void BsUTWEAMAI() {
        if (!this.mIntents.isEmpty()) {
            Intent[] intentArr = (Intent[]) this.mIntents.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!Wja3o2vx62.startActivities(this.mSourceContext, intentArr, (Bundle) null)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.mSourceContext.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    public final void DxDJysLV5r(ComponentName componentName) {
        int size = this.mIntents.size();
        try {
            Intent Wja3o2vx62 = OyIbF7L6XB.Wja3o2vx62(this.mSourceContext, componentName);
            while (Wja3o2vx62 != null) {
                this.mIntents.add(size, Wja3o2vx62);
                Wja3o2vx62 = OyIbF7L6XB.Wja3o2vx62(this.mSourceContext, Wja3o2vx62.getComponent());
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public final void HISPj7KHQ7(Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.mSourceContext.getPackageManager());
        }
        if (component != null) {
            DxDJysLV5r(component);
        }
        this.mIntents.add(intent);
    }

    public final void Wja3o2vx62(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof C1437OooOoOO ? ((C1437OooOoOO) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = OyIbF7L6XB.HISPj7KHQ7(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.mSourceContext.getPackageManager());
            }
            DxDJysLV5r(component);
            this.mIntents.add(supportParentActivityIntent);
        }
    }

    public final Iterator iterator() {
        return this.mIntents.iterator();
    }
}
