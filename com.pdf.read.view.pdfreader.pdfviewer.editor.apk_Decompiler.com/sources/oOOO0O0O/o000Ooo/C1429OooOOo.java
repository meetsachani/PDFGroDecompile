package oOOO0O0O.o000OOO;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.SJowARcXwM.HISPj7KHQ7;
import oOOO0O0O.SJowARcXwM.Wja3o2vx62;
import oOOO0O0O.SJowARcXwM.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000OOO.OooOOo  reason: case insensitive filesystem */
public final class C1429OooOOo implements Handler.Callback, ServiceConnection {
    private static final int MSG_QUEUE_TASK = 0;
    private static final int MSG_RETRY_LISTENER_QUEUE = 3;
    private static final int MSG_SERVICE_CONNECTED = 1;
    private static final int MSG_SERVICE_DISCONNECTED = 2;
    private Set<String> mCachedEnabledPackages = new HashSet();
    private final Context mContext;
    private final Handler mHandler;
    private final HandlerThread mHandlerThread;
    private final Map<ComponentName, C1430OooOOo0> mRecordMap = new HashMap();

    public C1429OooOOo(Context context) {
        this.mContext = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(handlerThread.getLooper(), this);
    }

    public final void HISPj7KHQ7(C1430OooOOo0 oooOOo0) {
        boolean z;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = oooOOo0.HISPj7KHQ7;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + oooOOo0.DxDJysLV5r.size() + " queued tasks");
        }
        if (!oooOOo0.DxDJysLV5r.isEmpty()) {
            if (oooOOo0.Wja3o2vx62) {
                z = true;
            } else {
                boolean bindService = this.mContext.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName), this, 33);
                oooOOo0.Wja3o2vx62 = bindService;
                if (bindService) {
                    oooOOo0.BsUTWEAMAI = 0;
                } else {
                    Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                    this.mContext.unbindService(this);
                }
                z = oooOOo0.Wja3o2vx62;
            }
            if (!z || oooOOo0.eyd3OXAZgV == null) {
                eyd3OXAZgV(oooOOo0);
                return;
            }
            while (true) {
                arrayDeque = oooOOo0.DxDJysLV5r;
                OooOOOO oooOOOO = (OooOOOO) arrayDeque.peek();
                if (oooOOOO == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Sending task " + oooOOOO);
                    }
                    eyd3OXAZgV eyd3oxazgv = oooOOo0.eyd3OXAZgV;
                    ((HISPj7KHQ7) eyd3oxazgv).SJowARcXwM(oooOOOO.HISPj7KHQ7, oooOOOO.DxDJysLV5r);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Remote service has died: " + componentName);
                    }
                } catch (RemoteException e) {
                    Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
                }
            }
            if (!arrayDeque.isEmpty()) {
                eyd3OXAZgV(oooOOo0);
            }
        }
    }

    public final void Wja3o2vx62(OooOOOO oooOOOO) {
        this.mHandler.obtainMessage(0, oooOOOO).sendToTarget();
    }

    public final void eyd3OXAZgV(C1430OooOOo0 oooOOo0) {
        Handler handler = this.mHandler;
        ComponentName componentName = oooOOo0.HISPj7KHQ7;
        if (!handler.hasMessages(3, componentName)) {
            int i = oooOOo0.BsUTWEAMAI;
            int i2 = i + 1;
            oooOOo0.BsUTWEAMAI = i2;
            if (i2 > 6) {
                StringBuilder sb = new StringBuilder("Giving up on delivering ");
                ArrayDeque arrayDeque = oooOOo0.DxDJysLV5r;
                sb.append(arrayDeque.size());
                sb.append(" tasks to ");
                sb.append(componentName);
                sb.append(" after ");
                sb.append(oooOOo0.BsUTWEAMAI);
                sb.append(" retries");
                Log.w("NotifManCompat", sb.toString());
                arrayDeque.clear();
                return;
            }
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(3, componentName), (long) i3);
        }
    }

    public final boolean handleMessage(Message message) {
        int i = message.what;
        eyd3OXAZgV eyd3oxazgv = null;
        if (i == 0) {
            OooOOOO oooOOOO = (OooOOOO) message.obj;
            Set<String> Wja3o2vx62 = C1431OooOOoo.Wja3o2vx62(this.mContext);
            if (!Wja3o2vx62.equals(this.mCachedEnabledPackages)) {
                this.mCachedEnabledPackages = Wja3o2vx62;
                List<ResolveInfo> queryIntentServices = this.mContext.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet = new HashSet();
                for (ResolveInfo next : queryIntentServices) {
                    if (Wja3o2vx62.contains(next.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = next.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (next.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it2.next();
                    if (!this.mRecordMap.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.mRecordMap.put(componentName2, new C1430OooOOo0(componentName2));
                    }
                }
                Iterator<Map.Entry<ComponentName, C1430OooOOo0>> it3 = this.mRecordMap.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry next2 = it3.next();
                    if (!hashSet.contains(next2.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + next2.getKey());
                        }
                        C1430OooOOo0 oooOOo0 = (C1430OooOOo0) next2.getValue();
                        if (oooOOo0.Wja3o2vx62) {
                            this.mContext.unbindService(this);
                            oooOOo0.Wja3o2vx62 = false;
                        }
                        oooOOo0.eyd3OXAZgV = null;
                        it3.remove();
                    }
                }
            }
            for (C1430OooOOo0 next3 : this.mRecordMap.values()) {
                next3.DxDJysLV5r.add(oooOOOO);
                HISPj7KHQ7(next3);
            }
            return true;
        } else if (i == 1) {
            C1428OooOOOo oooOOOo = (C1428OooOOOo) message.obj;
            C1430OooOOo0 oooOOo02 = this.mRecordMap.get(oooOOOo.HISPj7KHQ7);
            if (oooOOo02 != null) {
                int i2 = Wja3o2vx62.o0000OO0;
                IBinder iBinder = oooOOOo.Wja3o2vx62;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(eyd3OXAZgV.Wja3o2vx62);
                    eyd3oxazgv = (queryLocalInterface == null || !(queryLocalInterface instanceof eyd3OXAZgV)) ? new HISPj7KHQ7(iBinder) : (eyd3OXAZgV) queryLocalInterface;
                }
                oooOOo02.eyd3OXAZgV = eyd3oxazgv;
                oooOOo02.BsUTWEAMAI = 0;
                HISPj7KHQ7(oooOOo02);
            }
            return true;
        } else if (i == 2) {
            C1430OooOOo0 oooOOo03 = this.mRecordMap.get((ComponentName) message.obj);
            if (oooOOo03 != null) {
                if (oooOOo03.Wja3o2vx62) {
                    this.mContext.unbindService(this);
                    oooOOo03.Wja3o2vx62 = false;
                }
                oooOOo03.eyd3OXAZgV = null;
            }
            return true;
        } else if (i != 3) {
            return false;
        } else {
            C1430OooOOo0 oooOOo04 = this.mRecordMap.get((ComponentName) message.obj);
            if (oooOOo04 != null) {
                HISPj7KHQ7(oooOOo04);
            }
            return true;
        }
    }

    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.mHandler.obtainMessage(1, new C1428OooOOOo(componentName, iBinder)).sendToTarget();
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.mHandler.obtainMessage(2, componentName).sendToTarget();
    }
}
