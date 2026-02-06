package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IAppOpenAdInteractionListener;
import com.ironsource.sv;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class vDE extends Is {
    private static final Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> Is = C0810OooO0o.OooOOO0();
    private static volatile vDE vDE;

    public static vDE Is() {
        if (vDE == null) {
            synchronized (vDE.class) {
                try {
                    if (vDE == null) {
                        vDE = new vDE();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void executeAppOpenAdCallback(String str, String str2) throws RemoteException {
        Is(str, str2);
    }

    public synchronized void registerAppOpenAdListener(String str, IAppOpenAdInteractionListener iAppOpenAdInteractionListener) throws RemoteException {
        RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
        remoteCallbackList.register(iAppOpenAdInteractionListener);
        Is.put(str, remoteCallbackList);
    }

    private synchronized void Is(String str, String str2) {
        RemoteCallbackList remoteCallbackList;
        try {
            Map<String, RemoteCallbackList<IAppOpenAdInteractionListener>> map = Is;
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
                            IAppOpenAdInteractionListener iAppOpenAdInteractionListener = (IAppOpenAdInteractionListener) remoteCallbackList.getBroadcastItem(i);
                            if (iAppOpenAdInteractionListener != null) {
                                if ("onAdShow".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdShow();
                                } else if (sv.f.equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdClicked();
                                } else if ("onAdSkip".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdSkip();
                                } else if ("onAdTimeOver".equals(str2)) {
                                    iAppOpenAdInteractionListener.onAdTimeOver();
                                } else if ("recycleRes".equals(str2)) {
                                    iAppOpenAdInteractionListener.onDestroy();
                                }
                            }
                        } catch (Throwable th) {
                            ySz.Is("MultiProcess", "appOpenAd2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackList.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            ySz.Is("MultiProcess", "appOpenAd1 method " + str2 + " throws Exception :", th2);
        }
    }
}
