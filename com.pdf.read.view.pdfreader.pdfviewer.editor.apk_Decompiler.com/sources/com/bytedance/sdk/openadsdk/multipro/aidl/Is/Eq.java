package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.ICommonPermissionListener;
import java.util.HashMap;

public class Eq extends Is {
    private static final HashMap<String, RemoteCallbackList<ICommonPermissionListener>> Is = new HashMap<>();
    private static volatile Eq vDE;

    public static Eq Is() {
        if (vDE == null) {
            synchronized (Eq.class) {
                try {
                    if (vDE == null) {
                        vDE = new Eq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return vDE;
    }

    public void broadcastPermissionListener(String str, String str2) throws RemoteException {
        RemoteCallbackList remove = Is.remove(str);
        if (remove != null) {
            int beginBroadcast = remove.beginBroadcast();
            for (int i = 0; i < beginBroadcast; i++) {
                ICommonPermissionListener iCommonPermissionListener = (ICommonPermissionListener) remove.getBroadcastItem(i);
                if (iCommonPermissionListener != null) {
                    if (str2 == null) {
                        iCommonPermissionListener.onGranted();
                    } else {
                        iCommonPermissionListener.onDenied(str2);
                    }
                }
            }
            remove.finishBroadcast();
            remove.kill();
        }
    }

    public void registerPermissionListener(String str, ICommonPermissionListener iCommonPermissionListener) throws RemoteException {
        if (iCommonPermissionListener != null) {
            RemoteCallbackList remoteCallbackList = new RemoteCallbackList();
            remoteCallbackList.register(iCommonPermissionListener);
            Is.put(str, remoteCallbackList);
        }
    }
}
