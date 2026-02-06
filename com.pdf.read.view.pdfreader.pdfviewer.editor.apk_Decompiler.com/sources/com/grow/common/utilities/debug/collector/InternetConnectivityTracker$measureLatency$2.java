package com.grow.common.utilities.debug.collector;

import android.util.Log;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.debug.collector.InternetConnectivityTracker$measureLatency$2", f = "InternetConnectivityTracker.kt", l = {}, m = "invokeSuspend")
public final class InternetConnectivityTracker$measureLatency$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Long>, Object> {
    int label;

    public InternetConnectivityTracker$measureLatency$2(C9872eyd3OXAZgV<? super InternetConnectivityTracker$measureLatency$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new InternetConnectivityTracker$measureLatency$2(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            for (String str : OooOO0O.o00Ooo("8.8.8.8", "1.1.1.1", "208.67.222.222")) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    Socket socket = new Socket();
                    socket.connect(new InetSocketAddress(InetAddress.getByName(str), 53), 5000);
                    socket.close();
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (currentTimeMillis2 < ((long) 5000)) {
                        return new Long(currentTimeMillis2);
                    }
                } catch (Exception e) {
                    String message = e.getMessage();
                    Log.d("InternetConnectivityTracker", "Failed to measure latency with " + str + ": " + message);
                }
            }
            Log.w("InternetConnectivityTracker", "All latency measurements failed");
            return new Long(5000);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Long> eyd3oxazgv) {
        return ((InternetConnectivityTracker$measureLatency$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
