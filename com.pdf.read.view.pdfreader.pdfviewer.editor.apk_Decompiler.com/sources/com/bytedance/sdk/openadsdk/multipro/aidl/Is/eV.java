package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class eV extends Is {
    private static final Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> Is = C0810OooO0o.OooOOO0();
    private static volatile eV vDE;

    public static eV Is() {
        if (vDE == null) {
            synchronized (eV.class) {
                try {
                    if (vDE == null) {
                        vDE = new eV();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void executeFullVideoCallback(String str, String str2) throws RemoteException {
        Is(str, str2);
    }

    public synchronized void registerFullVideoListener(String str, IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener) throws RemoteException {
        RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
        remoteCallbackList.register(iFullScreenVideoAdInteractionListener);
        Is.put(str, remoteCallbackList);
    }

    private synchronized void Is(String str, String str2) {
        RemoteCallbackList remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IFullScreenVideoAdInteractionListener>> map = Is;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackList = map.remove(str);
                } else {
                    remoteCallbackList = map.get(str);
                }
                if (remoteCallbackList != null) {
                    int beginBroadcast = remoteCallbackList.beginBroadcast();
                    for (int i = 0; i < beginBroadcast; i++) {
                        try {
                            IFullScreenVideoAdInteractionListener iFullScreenVideoAdInteractionListener = (IFullScreenVideoAdInteractionListener) remoteCallbackList.getBroadcastItem(i);
                            if (iFullScreenVideoAdInteractionListener != null) {
                                if ("onAdShow".equals(str2)) {
                                    iFullScreenVideoAdInteractionListener.onAdShow();
                                } else if ("onAdClose".equals(str2)) {
                                    iFullScreenVideoAdInteractionListener.onAdClose();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    iFullScreenVideoAdInteractionListener.onAdVideoBarClick();
                                } else if ("recycleRes".equals(str2)) {
                                    iFullScreenVideoAdInteractionListener.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            ySz.Is("MultiProcess", "fullScreen2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            ySz.Is("MultiProcess", "fullScreen1 method " + str2 + " throws Exception :", th2);
        }
    }
}
