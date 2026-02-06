package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.IDislikeClosedListener;
import java.util.concurrent.ConcurrentHashMap;

public class EM extends Is {
    public static ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> Is = new ConcurrentHashMap<>();
    private static volatile EM vDE;

    public static EM Is() {
        if (vDE == null) {
            synchronized (EM.class) {
                try {
                    if (vDE == null) {
                        vDE = new EM();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void executeDisLikeClosedCallback(String str, String str2) throws RemoteException {
        Is(str, str2);
    }

    public synchronized void registerDisLikeClosedListener(String str, IDislikeClosedListener iDislikeClosedListener) throws RemoteException {
        RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
        remoteCallbackList.register(iDislikeClosedListener);
        Is.put(str, remoteCallbackList);
    }

    public void unregisterDisLikeClosedListener(String str) throws RemoteException {
        if (!TextUtils.isEmpty(str)) {
            Is.remove(str);
        }
    }

    private synchronized void Is(String str, String str2) {
        RemoteCallbackList remoteCallbackList;
        try {
            ConcurrentHashMap<String, RemoteCallbackList<IDislikeClosedListener>> concurrentHashMap = Is;
            if (!(concurrentHashMap == null || (remoteCallbackList = concurrentHashMap.get(str)) == null)) {
                int beginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < beginBroadcast; i++) {
                    IDislikeClosedListener iDislikeClosedListener = (IDislikeClosedListener) remoteCallbackList.getBroadcastItem(i);
                    if (iDislikeClosedListener != null && "onItemClickClosed".equals(str2)) {
                        iDislikeClosedListener.onItemClickClosed();
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th) {
            ySz.Is("MultiProcess", "dislike '" + str2 + "'  throws Exception :", th);
        }
    }
}
