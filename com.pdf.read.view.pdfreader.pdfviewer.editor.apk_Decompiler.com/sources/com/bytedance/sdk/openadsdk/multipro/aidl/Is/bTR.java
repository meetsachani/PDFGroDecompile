package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IRewardAdInteractionListener;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class bTR extends Is {
    private static final Map<String, RemoteCallbackList<IRewardAdInteractionListener>> Is = C0810OooO0o.OooOOO0();
    private static volatile bTR vDE;

    public static bTR Is() {
        if (vDE == null) {
            synchronized (bTR.class) {
                try {
                    if (vDE == null) {
                        vDE = new bTR();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void executeRewardVideoCallback(String str, String str2, boolean z, int i, String str3, int i2, String str4) throws RemoteException {
        Is(str, str2, z, i, str3, i2, str4);
    }

    public synchronized void registerRewardVideoListener(String str, IRewardAdInteractionListener iRewardAdInteractionListener) throws RemoteException {
        RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
        remoteCallbackList.register(iRewardAdInteractionListener);
        Is.put(str, remoteCallbackList);
    }

    private synchronized void Is(String str, String str2, boolean z, int i, String str3, int i2, String str4) {
        RemoteCallbackList remoteCallbackList;
        String str5 = str;
        String str6 = str2;
        synchronized (this) {
            try {
                Map<String, RemoteCallbackList<IRewardAdInteractionListener>> map = Is;
                if (map != null) {
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackList = map.remove(str);
                    } else {
                        remoteCallbackList = map.get(str);
                    }
                    RemoteCallbackList remoteCallbackList2 = remoteCallbackList;
                    if (remoteCallbackList2 != null) {
                        int beginBroadcast = remoteCallbackList2.beginBroadcast();
                        for (int i3 = 0; i3 < beginBroadcast; i3++) {
                            try {
                                IRewardAdInteractionListener iRewardAdInteractionListener = (IRewardAdInteractionListener) remoteCallbackList2.getBroadcastItem(i3);
                                if (iRewardAdInteractionListener != null) {
                                    if ("onAdShow".equals(str2)) {
                                        iRewardAdInteractionListener.onAdShow();
                                    } else if ("onAdClose".equals(str2)) {
                                        iRewardAdInteractionListener.onAdClose();
                                    } else if ("onAdVideoBarClick".equals(str2)) {
                                        iRewardAdInteractionListener.onAdVideoBarClick();
                                    } else if ("onRewardVerify".equals(str2)) {
                                        iRewardAdInteractionListener.onRewardVerify(z, i, str3, i2, str4);
                                    } else if ("recycleRes".equals(str2)) {
                                        iRewardAdInteractionListener.onDestroy();
                                    }
                                }
                            } catch (Throwable th) {
                                ySz.Is("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                            }
                        }
                        remoteCallbackList2.finishBroadcast();
                        if ("recycleRes".equals(str2)) {
                            remoteCallbackList2.kill();
                        }
                    }
                }
            } catch (Throwable th2) {
                ySz.Is("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
            }
        }
    }
}
