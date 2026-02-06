package oOOO0O0O.o00o0Ooo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00o0Oo.C2806DxDJysLV5r;
import oOOO0O0O.o00o0Oo.C2809OooO0o0;
import oOOO0O0O.o00o0Oo.OooO0o;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0Ooo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2861eyd3OXAZgV implements C2806DxDJysLV5r {
    private static final String KEY_NEEDS_RESCHEDULE = "KEY_NEEDS_RESCHEDULE";
    private static final String KEY_WORKSPEC_GENERATION = "KEY_WORKSPEC_GENERATION";
    private static final String KEY_WORKSPEC_ID = "KEY_WORKSPEC_ID";
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("CommandHandler");
    public static final /* synthetic */ int o0000OO0 = 0;
    private final Context mContext;
    private final Object mLock = new Object();
    private final Map<C2904OyIbF7L6XB, C2860cWbN6pumKk> mPendingDelayMet = new HashMap();
    private final OooO0o mStartStopTokens;

    public C2861eyd3OXAZgV(Context context, OooO0o oooO0o) {
        this.mContext = context;
        this.mStartStopTokens = oooO0o;
    }

    public static void BsUTWEAMAI(Intent intent, C2904OyIbF7L6XB oyIbF7L6XB) {
        intent.putExtra(KEY_WORKSPEC_ID, oyIbF7L6XB.Wja3o2vx62());
        intent.putExtra(KEY_WORKSPEC_GENERATION, oyIbF7L6XB.HISPj7KHQ7());
    }

    public static C2904OyIbF7L6XB DxDJysLV5r(Intent intent) {
        return new C2904OyIbF7L6XB(intent.getStringExtra(KEY_WORKSPEC_ID), intent.getIntExtra(KEY_WORKSPEC_GENERATION, 0));
    }

    public final boolean HISPj7KHQ7() {
        boolean z;
        synchronized (this.mLock) {
            z = !this.mPendingDelayMet.isEmpty();
        }
        return z;
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        synchronized (this.mLock) {
            try {
                C2860cWbN6pumKk remove = this.mPendingDelayMet.remove(oyIbF7L6XB);
                this.mStartStopTokens.eyd3OXAZgV(oyIbF7L6XB);
                if (remove != null) {
                    remove.cWbN6pumKk(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV(int i, Intent intent, C2855OooO0O0 oooO0O0) {
        List<C2809OooO0o0> list;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Handling constraints changed " + intent);
            new C2851BsUTWEAMAI(this.mContext, i, oooO0O0).HISPj7KHQ7();
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            BsUTWEAMAI2.HISPj7KHQ7(str2, "Handling reschedule " + intent + ", " + i);
            oooO0O0.R7N8DF4OVS().o00oO0o();
        } else {
            Bundle extras = intent.getExtras();
            String[] strArr = {KEY_WORKSPEC_ID};
            if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
                C2830OooO0oo BsUTWEAMAI3 = C2830OooO0oo.BsUTWEAMAI();
                String str3 = TAG;
                BsUTWEAMAI3.eyd3OXAZgV(str3, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
                C2904OyIbF7L6XB DxDJysLV5r = DxDJysLV5r(intent);
                C2830OooO0oo BsUTWEAMAI4 = C2830OooO0oo.BsUTWEAMAI();
                String str4 = TAG;
                BsUTWEAMAI4.HISPj7KHQ7(str4, "Handling schedule work for " + DxDJysLV5r);
                WorkDatabase o00Ooo = oooO0O0.R7N8DF4OVS().o00Ooo();
                o00Ooo.R7N8DF4OVS();
                try {
                    WorkSpec OooO0O0 = ((C2901OooO0oo) o00Ooo.OooOoo0()).OooO0O0(DxDJysLV5r.Wja3o2vx62());
                    if (OooO0O0 == null) {
                        C2830OooO0oo BsUTWEAMAI5 = C2830OooO0oo.BsUTWEAMAI();
                        BsUTWEAMAI5.OooO0O0(str4, "Skipping scheduling " + DxDJysLV5r + " because it's no longer in the DB");
                    } else if (OooO0O0.Wja3o2vx62.isFinished()) {
                        C2830OooO0oo BsUTWEAMAI6 = C2830OooO0oo.BsUTWEAMAI();
                        BsUTWEAMAI6.OooO0O0(str4, "Skipping scheduling " + DxDJysLV5r + "because it is finished.");
                    } else {
                        long HISPj7KHQ7 = OooO0O0.HISPj7KHQ7();
                        if (!OooO0O0.DxDJysLV5r()) {
                            C2830OooO0oo BsUTWEAMAI7 = C2830OooO0oo.BsUTWEAMAI();
                            BsUTWEAMAI7.HISPj7KHQ7(str4, "Setting up Alarms for " + DxDJysLV5r + "at " + HISPj7KHQ7);
                            C2859Wja3o2vx62.eyd3OXAZgV(this.mContext, o00Ooo, DxDJysLV5r, HISPj7KHQ7);
                        } else {
                            C2830OooO0oo BsUTWEAMAI8 = C2830OooO0oo.BsUTWEAMAI();
                            BsUTWEAMAI8.HISPj7KHQ7(str4, "Opportunistically setting an alarm for " + DxDJysLV5r + "at " + HISPj7KHQ7);
                            C2859Wja3o2vx62.eyd3OXAZgV(this.mContext, o00Ooo, DxDJysLV5r, HISPj7KHQ7);
                            Intent intent2 = new Intent(this.mContext, SystemAlarmService.class);
                            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
                            ((C2951Wja3o2vx62) oooO0O0.o0000OO).Wja3o2vx62().execute(new C2858SJowARcXwM(i, intent2, oooO0O0));
                        }
                        o00Ooo.OooOo0();
                    }
                } finally {
                    o00Ooo.OooO00o();
                }
            } else if ("ACTION_DELAY_MET".equals(action)) {
                synchronized (this.mLock) {
                    try {
                        C2904OyIbF7L6XB DxDJysLV5r2 = DxDJysLV5r(intent);
                        C2830OooO0oo BsUTWEAMAI9 = C2830OooO0oo.BsUTWEAMAI();
                        String str5 = TAG;
                        BsUTWEAMAI9.HISPj7KHQ7(str5, "Handing delay met for " + DxDJysLV5r2);
                        if (!this.mPendingDelayMet.containsKey(DxDJysLV5r2)) {
                            C2860cWbN6pumKk cwbn6pumkk = new C2860cWbN6pumKk(this.mContext, i, oooO0O0, this.mStartStopTokens.DxDJysLV5r(DxDJysLV5r2));
                            this.mPendingDelayMet.put(DxDJysLV5r2, cwbn6pumkk);
                            cwbn6pumkk.BsUTWEAMAI();
                        } else {
                            C2830OooO0oo BsUTWEAMAI10 = C2830OooO0oo.BsUTWEAMAI();
                            BsUTWEAMAI10.HISPj7KHQ7(str5, "WorkSpec " + DxDJysLV5r2 + " is is already being handled for ACTION_DELAY_MET");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if ("ACTION_STOP_WORK".equals(action)) {
                Bundle extras2 = intent.getExtras();
                String string = extras2.getString(KEY_WORKSPEC_ID);
                if (extras2.containsKey(KEY_WORKSPEC_GENERATION)) {
                    int i2 = extras2.getInt(KEY_WORKSPEC_GENERATION);
                    ArrayList arrayList = new ArrayList(1);
                    C2809OooO0o0 eyd3OXAZgV = this.mStartStopTokens.eyd3OXAZgV(new C2904OyIbF7L6XB(string, i2));
                    list = arrayList;
                    if (eyd3OXAZgV != null) {
                        arrayList.add(eyd3OXAZgV);
                        list = arrayList;
                    }
                } else {
                    list = this.mStartStopTokens.Wja3o2vx62(string);
                }
                for (C2809OooO0o0 oooO0o0 : list) {
                    C2830OooO0oo BsUTWEAMAI11 = C2830OooO0oo.BsUTWEAMAI();
                    String str6 = TAG;
                    BsUTWEAMAI11.HISPj7KHQ7(str6, "Handing stopWork work for " + string);
                    oooO0O0.R7N8DF4OVS().o0ooOoO(oooO0o0);
                    C2859Wja3o2vx62.HISPj7KHQ7(this.mContext, oooO0O0.R7N8DF4OVS().o00Ooo(), oooO0o0.HISPj7KHQ7());
                    oooO0O0.Wja3o2vx62(oooO0o0.HISPj7KHQ7(), false);
                }
            } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
                C2904OyIbF7L6XB DxDJysLV5r3 = DxDJysLV5r(intent);
                boolean z = intent.getExtras().getBoolean(KEY_NEEDS_RESCHEDULE);
                C2830OooO0oo BsUTWEAMAI12 = C2830OooO0oo.BsUTWEAMAI();
                String str7 = TAG;
                BsUTWEAMAI12.HISPj7KHQ7(str7, "Handling onExecutionCompleted " + intent + ", " + i);
                Wja3o2vx62(DxDJysLV5r3, z);
            } else {
                C2830OooO0oo BsUTWEAMAI13 = C2830OooO0oo.BsUTWEAMAI();
                String str8 = TAG;
                BsUTWEAMAI13.OooO0O0(str8, "Ignoring intent " + intent);
            }
        }
    }
}
