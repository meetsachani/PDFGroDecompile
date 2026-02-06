package oOOO0O0O.o00o0Ooo;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.o00o0Oo.C2806DxDJysLV5r;
import oOOO0O0O.o00o0Oo.OooO00o;
import oOOO0O0O.o00o0Oo.OooO0o;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;
import oOOO0O0O.o00o0oOO.C2925OooO0oO;
import oOOO0O0O.o00o0oOO.C2927OooOO0;
import oOOO0O0O.o00o0oOO.C2934OooOOo0;
import oOOO0O0O.o00o0oo0.C2950HISPj7KHQ7;
import oOOO0O0O.o00o0oo0.C2951Wja3o2vx62;

/* renamed from: oOOO0O0O.o00o0Ooo.OooO0O0  reason: case insensitive filesystem */
public final class C2855OooO0O0 implements C2806DxDJysLV5r {
    private static final int DEFAULT_START_ID = 0;
    private static final String KEY_START_ID = "KEY_START_ID";
    private static final String PROCESS_COMMAND_TAG = "ProcessCommand";
    public static final String o0000Oo = C2830OooO0oo.OyIbF7L6XB("SystemAlarmDispatcher");
    private C2856OyIbF7L6XB mCompletedListener;
    private final OooO00o mProcessor;
    private OooO0o mStartStopTokens = new OooO0o();
    private final OooOOO0 mWorkManager;
    private final C2934OooOOo0 mWorkTimer;
    public final C2950HISPj7KHQ7 o0000OO;
    public final Context o0000OO0;
    public final C2861eyd3OXAZgV o0000OOO;
    public final ArrayList o0000OOo;
    public Intent o0000Oo0;

    public C2855OooO0O0(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.o0000OO0 = applicationContext;
        this.o0000OOO = new C2861eyd3OXAZgV(applicationContext, this.mStartStopTokens);
        OooOOO0 Ooooooo = OooOOO0.Ooooooo(context);
        this.mWorkManager = Ooooooo;
        this.mWorkTimer = new C2934OooOOo0(Ooooooo.OoooooO().BsUTWEAMAI);
        OooO00o ooOO = Ooooooo.ooOO();
        this.mProcessor = ooOO;
        this.o0000OO = Ooooooo.o00o0O();
        ooOO.eyd3OXAZgV(this);
        this.o0000OOo = new ArrayList();
        this.o0000Oo0 = null;
    }

    public static void eyd3OXAZgV() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final OooO00o BsUTWEAMAI() {
        return this.mProcessor;
    }

    public final void DxDJysLV5r() {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = o0000Oo;
        BsUTWEAMAI.HISPj7KHQ7(str, "Checking if commands are complete.");
        eyd3OXAZgV();
        synchronized (this.o0000OOo) {
            try {
                if (this.o0000Oo0 != null) {
                    C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                    BsUTWEAMAI2.HISPj7KHQ7(str, "Removing command " + this.o0000Oo0);
                    if (((Intent) this.o0000OOo.remove(0)).equals(this.o0000Oo0)) {
                        this.o0000Oo0 = null;
                    } else {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                }
                C2925OooO0oO eyd3OXAZgV = ((C2951Wja3o2vx62) this.o0000OO).eyd3OXAZgV();
                if (!this.o0000OOO.HISPj7KHQ7() && this.o0000OOo.isEmpty() && !eyd3OXAZgV.HISPj7KHQ7()) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(str, "No more commands & intents.");
                    C2856OyIbF7L6XB oyIbF7L6XB = this.mCompletedListener;
                    if (oyIbF7L6XB != null) {
                        ((SystemAlarmService) oyIbF7L6XB).HISPj7KHQ7();
                    }
                } else if (!this.o0000OOo.isEmpty()) {
                    OyIbF7L6XB();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void HISPj7KHQ7(int i, Intent intent) {
        C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
        String str = o0000Oo;
        BsUTWEAMAI.HISPj7KHQ7(str, "Adding command " + intent + " (" + i + ")");
        eyd3OXAZgV();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            C2830OooO0oo.BsUTWEAMAI().OooO0O0(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            eyd3OXAZgV();
            synchronized (this.o0000OOo) {
                try {
                    Iterator it2 = this.o0000OOo.iterator();
                    while (it2.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it2.next()).getAction())) {
                            return;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        intent.putExtra(KEY_START_ID, i);
        synchronized (this.o0000OOo) {
            try {
                boolean z = !this.o0000OOo.isEmpty();
                this.o0000OOo.add(intent);
                if (!z) {
                    OyIbF7L6XB();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void OooO00o(C2856OyIbF7L6XB oyIbF7L6XB) {
        if (this.mCompletedListener != null) {
            C2830OooO0oo.BsUTWEAMAI().eyd3OXAZgV(o0000Oo, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            this.mCompletedListener = oyIbF7L6XB;
        }
    }

    public final void OyIbF7L6XB() {
        eyd3OXAZgV();
        PowerManager.WakeLock Wja3o2vx62 = C2927OooOO0.Wja3o2vx62(this.o0000OO0, PROCESS_COMMAND_TAG);
        try {
            Wja3o2vx62.acquire();
            this.mWorkManager.o00o0O().HISPj7KHQ7(new C0404OooO0Oo((Object) this, 22));
        } finally {
            Wja3o2vx62.release();
        }
    }

    public final OooOOO0 R7N8DF4OVS() {
        return this.mWorkManager;
    }

    public final void SJowARcXwM() {
        C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(o0000Oo, "Destroying SystemAlarmDispatcher");
        this.mProcessor.OyIbF7L6XB(this);
        this.mCompletedListener = null;
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB, boolean z) {
        Executor Wja3o2vx62 = ((C2951Wja3o2vx62) this.o0000OO).Wja3o2vx62();
        int i = C2861eyd3OXAZgV.o0000OO0;
        Intent intent = new Intent(this.o0000OO0, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        C2861eyd3OXAZgV.BsUTWEAMAI(intent, oyIbF7L6XB);
        Wja3o2vx62.execute(new C2858SJowARcXwM(0, intent, this));
    }

    public final C2934OooOOo0 cWbN6pumKk() {
        return this.mWorkTimer;
    }
}
