package oOOO0O0O.o00o0oO0;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.model.WorkSpec;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0Oo.C2806DxDJysLV5r;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2845SJowARcXwM;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.o00o0o0O.C2883Wja3o2vx62;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

/* renamed from: oOOO0O0O.o00o0oO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2914eyd3OXAZgV implements C2883Wja3o2vx62, C2806DxDJysLV5r {
    private static final String ACTION_CANCEL_WORK = "ACTION_CANCEL_WORK";
    private static final String ACTION_NOTIFY = "ACTION_NOTIFY";
    private static final String ACTION_START_FOREGROUND = "ACTION_START_FOREGROUND";
    private static final String ACTION_STOP_FOREGROUND = "ACTION_STOP_FOREGROUND";
    private static final String KEY_FOREGROUND_SERVICE_TYPE = "KEY_FOREGROUND_SERVICE_TYPE";
    private static final String KEY_GENERATION = "KEY_GENERATION";
    private static final String KEY_NOTIFICATION = "KEY_NOTIFICATION";
    private static final String KEY_NOTIFICATION_ID = "KEY_NOTIFICATION_ID";
    private static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
    public static final String o0000OoO = C2830OooO0oo.OyIbF7L6XB("SystemFgDispatcher");
    private C2913Wja3o2vx62 mCallback;
    private Context mContext;
    private final C2950HISPj7KHQ7 mTaskExecutor;
    /* access modifiers changed from: private */
    public OooOOO0 mWorkManagerImpl;
    public C2904OyIbF7L6XB o0000OO;
    public final Object o0000OO0 = new Object();
    public final LinkedHashMap o0000OOO;
    public final HashMap o0000OOo;
    public final C2881DxDJysLV5r o0000Oo;
    public final HashSet o0000Oo0;

    public C2914eyd3OXAZgV(Context context) {
        this.mContext = context;
        OooOOO0 Ooooooo = OooOOO0.Ooooooo(context);
        this.mWorkManagerImpl = Ooooooo;
        this.mTaskExecutor = Ooooooo.o00o0O();
        this.o0000OO = null;
        this.o0000OOO = new LinkedHashMap();
        this.o0000Oo0 = new HashSet();
        this.o0000OOo = new HashMap();
        this.o0000Oo = new C2881DxDJysLV5r(this.mWorkManagerImpl.o00Oo0(), this);
        this.mWorkManagerImpl.ooOO().eyd3OXAZgV(this);
    }

    public static Intent BsUTWEAMAI(Context context, C2904OyIbF7L6XB oyIbF7L6XB, C2845SJowARcXwM sJowARcXwM) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(ACTION_START_FOREGROUND);
        intent.putExtra(KEY_WORKSPEC_ID, oyIbF7L6XB.Wja3o2vx62());
        intent.putExtra(KEY_GENERATION, oyIbF7L6XB.HISPj7KHQ7());
        intent.putExtra(KEY_NOTIFICATION_ID, sJowARcXwM.eyd3OXAZgV());
        intent.putExtra(KEY_FOREGROUND_SERVICE_TYPE, sJowARcXwM.HISPj7KHQ7());
        intent.putExtra(KEY_NOTIFICATION, sJowARcXwM.Wja3o2vx62());
        return intent;
    }

    public static Intent DxDJysLV5r(Context context, C2904OyIbF7L6XB oyIbF7L6XB, C2845SJowARcXwM sJowARcXwM) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(ACTION_NOTIFY);
        intent.putExtra(KEY_NOTIFICATION_ID, sJowARcXwM.eyd3OXAZgV());
        intent.putExtra(KEY_FOREGROUND_SERVICE_TYPE, sJowARcXwM.HISPj7KHQ7());
        intent.putExtra(KEY_NOTIFICATION, sJowARcXwM.Wja3o2vx62());
        intent.putExtra(KEY_WORKSPEC_ID, oyIbF7L6XB.Wja3o2vx62());
        intent.putExtra(KEY_GENERATION, oyIbF7L6XB.HISPj7KHQ7());
        return intent;
    }

    public final void HISPj7KHQ7(List list) {
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                WorkSpec workSpec = (WorkSpec) it2.next();
                String str = workSpec.HISPj7KHQ7;
                C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                BsUTWEAMAI.HISPj7KHQ7(o0000OoO, "Constraints unmet for WorkSpec " + str);
                this.mWorkManagerImpl.o0ooOOo(C8258OooOO0.OooOo0O(workSpec));
            }
        }
    }

    public final void OooO00o(C2913Wja3o2vx62 wja3o2vx62) {
        if (this.mCallback != null) {
            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(o0000OoO, "A callback already exists.");
        } else {
            this.mCallback = wja3o2vx62;
        }
    }

    public final void OyIbF7L6XB(Intent intent) {
        String action = intent.getAction();
        boolean equals = ACTION_START_FOREGROUND.equals(action);
        String str = o0000OoO;
        if (equals) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI.R7N8DF4OVS(str, "Started foreground service " + intent);
            this.mTaskExecutor.HISPj7KHQ7(new R7N8DF4OVS(this, 10, intent.getStringExtra(KEY_WORKSPEC_ID), false));
            cWbN6pumKk(intent);
        } else if (ACTION_NOTIFY.equals(action)) {
            cWbN6pumKk(intent);
        } else if (ACTION_CANCEL_WORK.equals(action)) {
            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
            BsUTWEAMAI2.R7N8DF4OVS(str, "Stopping foreground work for " + intent);
            String stringExtra = intent.getStringExtra(KEY_WORKSPEC_ID);
            if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
                this.mWorkManagerImpl.Oooooo0(UUID.fromString(stringExtra));
            }
        } else if (ACTION_STOP_FOREGROUND.equals(action)) {
            C2830OooO0oo.BsUTWEAMAI().R7N8DF4OVS(str, "Stopping foreground service");
            C2913Wja3o2vx62 wja3o2vx62 = this.mCallback;
            if (wja3o2vx62 != null) {
                ((SystemForegroundService) wja3o2vx62).R7N8DF4OVS();
            }
        }
    }

    public final void R7N8DF4OVS(List list) {
    }

    public final void SJowARcXwM() {
        this.mCallback = null;
        synchronized (this.o0000OO0) {
            this.o0000Oo.BsUTWEAMAI();
        }
        this.mWorkManagerImpl.ooOO().OyIbF7L6XB(this);
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        Map.Entry entry;
        synchronized (this.o0000OO0) {
            try {
                WorkSpec workSpec = (WorkSpec) this.o0000OOo.remove(oyIbF7L6XB);
                if (workSpec != null ? this.o0000Oo0.remove(workSpec) : false) {
                    this.o0000Oo.DxDJysLV5r(this.o0000Oo0);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        C2845SJowARcXwM sJowARcXwM = (C2845SJowARcXwM) this.o0000OOO.remove(oyIbF7L6XB);
        if (oyIbF7L6XB.equals(this.o0000OO) && this.o0000OOO.size() > 0) {
            Iterator it2 = this.o0000OOO.entrySet().iterator();
            Object next = it2.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it2.hasNext()) {
                    break;
                }
                next = it2.next();
            }
            this.o0000OO = (C2904OyIbF7L6XB) entry.getKey();
            if (this.mCallback != null) {
                C2845SJowARcXwM sJowARcXwM2 = (C2845SJowARcXwM) entry.getValue();
                ((SystemForegroundService) this.mCallback).BsUTWEAMAI(sJowARcXwM2.eyd3OXAZgV(), sJowARcXwM2.HISPj7KHQ7(), sJowARcXwM2.Wja3o2vx62());
                ((SystemForegroundService) this.mCallback).Wja3o2vx62(sJowARcXwM2.eyd3OXAZgV());
            }
        }
        C2913Wja3o2vx62 wja3o2vx62 = this.mCallback;
        if (sJowARcXwM != null && wja3o2vx62 != null) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = o0000OoO;
            BsUTWEAMAI.HISPj7KHQ7(str, "Removing Notification (id: " + sJowARcXwM.eyd3OXAZgV() + ", workSpecId: " + oyIbF7L6XB + ", notificationType: " + sJowARcXwM.HISPj7KHQ7());
            ((SystemForegroundService) wja3o2vx62).Wja3o2vx62(sJowARcXwM.eyd3OXAZgV());
        }
    }

    public final void cWbN6pumKk(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra(KEY_NOTIFICATION_ID, 0);
        int intExtra2 = intent.getIntExtra(KEY_FOREGROUND_SERVICE_TYPE, 0);
        String stringExtra = intent.getStringExtra(KEY_WORKSPEC_ID);
        C2904OyIbF7L6XB oyIbF7L6XB = new C2904OyIbF7L6XB(stringExtra, intent.getIntExtra(KEY_GENERATION, 0));
        Notification notification = (Notification) intent.getParcelableExtra(KEY_NOTIFICATION);
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        StringBuilder sb = new StringBuilder("Notifying with (id:");
        sb.append(intExtra);
        sb.append(", workSpecId: ");
        sb.append(stringExtra);
        sb.append(", notificationType :");
        BsUTWEAMAI.HISPj7KHQ7(o0000OoO, C2371HISPj7KHQ7.OooO0o0(sb, intExtra2, ")"));
        if (notification != null && this.mCallback != null) {
            C2845SJowARcXwM sJowARcXwM = new C2845SJowARcXwM(intExtra, intExtra2, notification);
            LinkedHashMap linkedHashMap = this.o0000OOO;
            linkedHashMap.put(oyIbF7L6XB, sJowARcXwM);
            if (this.o0000OO == null) {
                this.o0000OO = oyIbF7L6XB;
                ((SystemForegroundService) this.mCallback).BsUTWEAMAI(intExtra, intExtra2, notification);
                return;
            }
            ((SystemForegroundService) this.mCallback).DxDJysLV5r(notification, intExtra);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry value : linkedHashMap.entrySet()) {
                    i |= ((C2845SJowARcXwM) value.getValue()).HISPj7KHQ7();
                }
                C2845SJowARcXwM sJowARcXwM2 = (C2845SJowARcXwM) linkedHashMap.get(this.o0000OO);
                if (sJowARcXwM2 != null) {
                    ((SystemForegroundService) this.mCallback).BsUTWEAMAI(sJowARcXwM2.eyd3OXAZgV(), i, sJowARcXwM2.Wja3o2vx62());
                }
            }
        }
    }
}
