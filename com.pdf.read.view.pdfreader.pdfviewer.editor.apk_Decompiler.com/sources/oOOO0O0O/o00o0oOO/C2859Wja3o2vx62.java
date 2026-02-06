package oOOO0O0O.o00o0Ooo;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.model.SystemIdInfo;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oO.C2906SJowARcXwM;
import oOOO0O0O.o00o0oOO.C2935OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00o0Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C2859Wja3o2vx62 {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("Alarms");

    public static void HISPj7KHQ7(Context context, WorkDatabase workDatabase, C2904OyIbF7L6XB oyIbF7L6XB) {
        C2906SJowARcXwM sJowARcXwM = (C2906SJowARcXwM) workDatabase.OooOoO0();
        SystemIdInfo Wja3o2vx62 = sJowARcXwM.Wja3o2vx62(oyIbF7L6XB);
        if (Wja3o2vx62 != null) {
            Wja3o2vx62(context, oyIbF7L6XB, Wja3o2vx62.Wja3o2vx62);
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Removing SystemIdInfo for workSpecId (" + oyIbF7L6XB + ")");
            sJowARcXwM.BsUTWEAMAI(oyIbF7L6XB.HISPj7KHQ7(), oyIbF7L6XB.Wja3o2vx62());
        }
    }

    public static void Wja3o2vx62(Context context, C2904OyIbF7L6XB oyIbF7L6XB, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i2 = C2861eyd3OXAZgV.o0000OO0;
        Intent intent = new Intent(context, SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        C2861eyd3OXAZgV.BsUTWEAMAI(intent, oyIbF7L6XB);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service != null && alarmManager != null) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Cancelling existing alarm with (workSpecId, systemId) (" + oyIbF7L6XB + ", " + i + ")");
            alarmManager.cancel(service);
        }
    }

    public static void eyd3OXAZgV(Context context, WorkDatabase workDatabase, C2904OyIbF7L6XB oyIbF7L6XB, long j) {
        C2906SJowARcXwM sJowARcXwM = (C2906SJowARcXwM) workDatabase.OooOoO0();
        SystemIdInfo Wja3o2vx62 = sJowARcXwM.Wja3o2vx62(oyIbF7L6XB);
        Class<SystemAlarmService> cls = SystemAlarmService.class;
        if (Wja3o2vx62 != null) {
            int i = Wja3o2vx62.Wja3o2vx62;
            Wja3o2vx62(context, oyIbF7L6XB, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            int i2 = C2861eyd3OXAZgV.o0000OO0;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_DELAY_MET");
            C2861eyd3OXAZgV.BsUTWEAMAI(intent, oyIbF7L6XB);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                C2853HISPj7KHQ7.HISPj7KHQ7(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        int eyd3OXAZgV = new C2935OyIbF7L6XB(workDatabase).eyd3OXAZgV();
        sJowARcXwM.DxDJysLV5r(new SystemIdInfo(oyIbF7L6XB.Wja3o2vx62(), oyIbF7L6XB.HISPj7KHQ7(), eyd3OXAZgV));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        int i3 = C2861eyd3OXAZgV.o0000OO0;
        Intent intent2 = new Intent(context, cls);
        intent2.setAction("ACTION_DELAY_MET");
        C2861eyd3OXAZgV.BsUTWEAMAI(intent2, oyIbF7L6XB);
        PendingIntent service2 = PendingIntent.getService(context, eyd3OXAZgV, intent2, 201326592);
        if (alarmManager2 != null) {
            C2853HISPj7KHQ7.HISPj7KHQ7(alarmManager2, 0, j, service2);
        }
    }
}
