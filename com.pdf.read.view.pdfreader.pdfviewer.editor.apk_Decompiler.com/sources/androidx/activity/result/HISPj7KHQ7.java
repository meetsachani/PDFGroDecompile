package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import oOOO0O0O.Oooo0.BsUTWEAMAI;
import oOOO0O0O.Oooo0.OyIbF7L6XB;
import oOOO0O0O.Oooo0.R7N8DF4OVS;
import oOOO0O0O.Oooo0.SJowARcXwM;
import oOOO0O0O.Oooo0.cWbN6pumKk;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOoo.C8308HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8319OyIbF7L6XB;

public abstract class HISPj7KHQ7 {
    private static final cWbN6pumKk Companion = new Object();
    private static final int INITIAL_REQUEST_CODE_VALUE = 65536;
    private static final String KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_PENDING_RESULTS = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    private static final String KEY_COMPONENT_ACTIVITY_REGISTERED_RCS = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    private static final String LOG_TAG = "ActivityResultRegistry";
    private final transient Map<String, R7N8DF4OVS> keyToCallback = new LinkedHashMap();
    private final Map<String, SJowARcXwM> keyToLifecycleContainers = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final Map<String, Integer> keyToRc = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final List<String> launchedKeys = new ArrayList();
    private final Map<String, Object> parsedPendingResults = new LinkedHashMap();
    private final Bundle pendingResults = new Bundle();
    private final Map<Integer, String> rcToKey = new LinkedHashMap();

    public static void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7, String str, oOOO0O0O.Oooo0.HISPj7KHQ7 hISPj7KHQ72, C0613Wja3o2vx62 wja3o2vx62, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(event, NotificationCompat.CATEGORY_EVENT);
        if (Lifecycle.Event.ON_START == event) {
            hISPj7KHQ7.keyToCallback.put(str, new R7N8DF4OVS(wja3o2vx62, hISPj7KHQ72));
            if (hISPj7KHQ7.parsedPendingResults.containsKey(str)) {
                Object obj = hISPj7KHQ7.parsedPendingResults.get(str);
                hISPj7KHQ7.parsedPendingResults.remove(str);
                hISPj7KHQ72.HISPj7KHQ7(obj);
            }
            ActivityResult activityResult = (ActivityResult) C8255OooO0o0.Oooo0O0(hISPj7KHQ7.pendingResults, str);
            if (activityResult != null) {
                hISPj7KHQ7.pendingResults.remove(str);
                hISPj7KHQ72.HISPj7KHQ7(wja3o2vx62.parseResult(activityResult.eyd3OXAZgV(), activityResult.HISPj7KHQ7()));
            }
        } else if (Lifecycle.Event.ON_STOP == event) {
            hISPj7KHQ7.keyToCallback.remove(str);
        } else if (Lifecycle.Event.ON_DESTROY == event) {
            hISPj7KHQ7.OooO0OO(str);
        }
    }

    public final boolean BsUTWEAMAI(int i, int i2, Intent intent) {
        String str = this.rcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = this.keyToCallback.get(str);
        if ((r7n8df4ovs != null ? r7n8df4ovs.HISPj7KHQ7() : null) == null || !this.launchedKeys.contains(str)) {
            this.parsedPendingResults.remove(str);
            this.pendingResults.putParcelable(str, new ActivityResult(i2, intent));
            return true;
        }
        r7n8df4ovs.HISPj7KHQ7().HISPj7KHQ7(r7n8df4ovs.Wja3o2vx62().parseResult(i2, intent));
        this.launchedKeys.remove(str);
        return true;
    }

    public final void DxDJysLV5r(int i, Object obj) {
        String str = this.rcToKey.get(Integer.valueOf(i));
        if (str != null) {
            R7N8DF4OVS r7n8df4ovs = this.keyToCallback.get(str);
            if ((r7n8df4ovs != null ? r7n8df4ovs.HISPj7KHQ7() : null) == null) {
                this.pendingResults.remove(str);
                this.parsedPendingResults.put(str, obj);
                return;
            }
            oOOO0O0O.Oooo0.HISPj7KHQ7 HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
            C8255OooO0o0.OooOO0O(HISPj7KHQ7, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
            if (this.launchedKeys.remove(str)) {
                HISPj7KHQ7.HISPj7KHQ7(obj);
            }
        }
    }

    public final OyIbF7L6XB OooO00o(String str, C0613Wja3o2vx62 wja3o2vx62, oOOO0O0O.Oooo0.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "contract");
        OooO0O0(str);
        this.keyToCallback.put(str, new R7N8DF4OVS(wja3o2vx62, hISPj7KHQ7));
        if (this.parsedPendingResults.containsKey(str)) {
            Object obj = this.parsedPendingResults.get(str);
            this.parsedPendingResults.remove(str);
            hISPj7KHQ7.HISPj7KHQ7(obj);
        }
        ActivityResult activityResult = (ActivityResult) C8255OooO0o0.Oooo0O0(this.pendingResults, str);
        if (activityResult != null) {
            this.pendingResults.remove(str);
            hISPj7KHQ7.HISPj7KHQ7(wja3o2vx62.parseResult(activityResult.eyd3OXAZgV(), activityResult.HISPj7KHQ7()));
        }
        return new OyIbF7L6XB(this, str, wja3o2vx62, 1);
    }

    public final void OooO0O0(String str) {
        if (this.keyToRc.get(str) == null) {
            ActivityResultRegistry$generateRandomNumber$1 activityResultRegistry$generateRandomNumber$1 = ActivityResultRegistry$generateRandomNumber$1.INSTANCE;
            C8255OooO0o0.OooOOO0(activityResultRegistry$generateRandomNumber$1, "nextFunction");
            Iterator it2 = new C8308HISPj7KHQ7(new C8319OyIbF7L6XB(activityResultRegistry$generateRandomNumber$1, new oOOO0O0O.o0oo00o.cWbN6pumKk(activityResultRegistry$generateRandomNumber$1, 6))).iterator();
            while (it2.hasNext()) {
                Number number = (Number) it2.next();
                if (!this.rcToKey.containsKey(Integer.valueOf(number.intValue()))) {
                    int intValue = number.intValue();
                    this.rcToKey.put(Integer.valueOf(intValue), str);
                    this.keyToRc.put(str, Integer.valueOf(intValue));
                    return;
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
    }

    public final void OooO0OO(String str) {
        Integer remove;
        C8255OooO0o0.OooOOO0(str, "key");
        if (!this.launchedKeys.contains(str) && (remove = this.keyToRc.remove(str)) != null) {
            this.rcToKey.remove(remove);
        }
        this.keyToCallback.remove(str);
        if (this.parsedPendingResults.containsKey(str)) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("Dropping pending result for request ", str, ": ");
            OooOOO0.append(this.parsedPendingResults.get(str));
            Log.w(LOG_TAG, OooOOO0.toString());
            this.parsedPendingResults.remove(str);
        }
        if (this.pendingResults.containsKey(str)) {
            Log.w(LOG_TAG, "Dropping pending result for request " + str + ": " + ((ActivityResult) C8255OooO0o0.Oooo0O0(this.pendingResults, str)));
            this.pendingResults.remove(str);
        }
        SJowARcXwM sJowARcXwM = this.keyToLifecycleContainers.get(str);
        if (sJowARcXwM != null) {
            sJowARcXwM.Wja3o2vx62();
            this.keyToLifecycleContainers.remove(str);
        }
    }

    public final OyIbF7L6XB OyIbF7L6XB(String str, LifecycleOwner lifecycleOwner, C0613Wja3o2vx62 wja3o2vx62, oOOO0O0O.Oooo0.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "lifecycleOwner");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "contract");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "callback");
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (!lifecycle.getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            OooO0O0(str);
            SJowARcXwM sJowARcXwM = this.keyToLifecycleContainers.get(str);
            if (sJowARcXwM == null) {
                sJowARcXwM = new SJowARcXwM(lifecycle);
            }
            sJowARcXwM.HISPj7KHQ7(new BsUTWEAMAI(this, str, hISPj7KHQ7, wja3o2vx62));
            this.keyToLifecycleContainers.put(str, sJowARcXwM);
            return new OyIbF7L6XB(this, str, wja3o2vx62, 0);
        }
        throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    public abstract void R7N8DF4OVS(int i, C0613Wja3o2vx62 wja3o2vx62, Object obj);

    public final void SJowARcXwM(Bundle bundle) {
        bundle.putIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS, new ArrayList(this.keyToRc.values()));
        bundle.putStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS, new ArrayList(this.keyToRc.keySet()));
        bundle.putStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS, new ArrayList(this.launchedKeys));
        bundle.putBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS, new Bundle(this.pendingResults));
    }

    public final void cWbN6pumKk(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_RCS);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS);
        if (stringArrayList != null && integerArrayList != null) {
            ArrayList<String> stringArrayList2 = bundle.getStringArrayList(KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS);
            if (stringArrayList2 != null) {
                this.launchedKeys.addAll(stringArrayList2);
            }
            Bundle bundle2 = bundle.getBundle(KEY_COMPONENT_ACTIVITY_PENDING_RESULTS);
            if (bundle2 != null) {
                this.pendingResults.putAll(bundle2);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (this.keyToRc.containsKey(str)) {
                    Integer remove = this.keyToRc.remove(str);
                    if (!this.pendingResults.containsKey(str)) {
                        C8259OooOO0O.OooO0O0(this.rcToKey).remove(remove);
                    }
                }
                Integer num = integerArrayList.get(i);
                C8255OooO0o0.OooOO0o(num, "rcs[i]");
                int intValue = num.intValue();
                String str2 = stringArrayList.get(i);
                C8255OooO0o0.OooOO0o(str2, "keys[i]");
                String str3 = str2;
                this.rcToKey.put(Integer.valueOf(intValue), str3);
                this.keyToRc.put(str3, Integer.valueOf(intValue));
            }
        }
    }
}
