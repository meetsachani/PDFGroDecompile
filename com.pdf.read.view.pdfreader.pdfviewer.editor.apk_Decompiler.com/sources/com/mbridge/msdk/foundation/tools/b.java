package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

public class b {

    /* renamed from: com.mbridge.msdk.foundation.tools.b$b  reason: collision with other inner class name */
    public final class C0182b {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5625b;

        public C0182b(String str, boolean z) {
            this.a = str;
            this.f5625b = z;
        }

        public String a() {
            return this.a;
        }

        public boolean b() {
            return this.f5625b;
        }
    }

    public final class c implements ServiceConnection {
        private final LinkedBlockingQueue<IBinder> a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5626b;

        private c() {
            this.a = new LinkedBlockingQueue<>(1);
            this.f5626b = false;
        }

        public IBinder a() throws InterruptedException {
            if (!this.f5626b) {
                this.f5626b = true;
                return this.a.take();
            }
            throw new IllegalStateException();
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.a.put(iBinder);
            } catch (InterruptedException e) {
                o0.b("AdvertisingIdClient", e.getMessage());
            }
        }

        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public final class d implements IInterface {
        private IBinder a;

        public d(IBinder iBinder) {
            this.a = iBinder;
        }

        public boolean a(boolean z) throws RemoteException {
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            boolean z2 = false;
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                obtain.writeInt(z ? 1 : 0);
                this.a.transact(2, obtain, obtain2, 0);
                obtain2.readException();
                if (obtain2.readInt() != 0) {
                    z2 = true;
                }
            } catch (Throwable th) {
                o0.b("AdvertisingIdClient", th.getMessage());
            } finally {
                obtain2.recycle();
                obtain.recycle();
            }
            return z2;
        }

        public IBinder asBinder() {
            return this.a;
        }

        public String getId() throws RemoteException {
            String str;
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            try {
                obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.a.transact(1, obtain, obtain2, 0);
                obtain2.readException();
                str = obtain2.readString();
            } catch (Throwable th) {
                obtain2.recycle();
                obtain.recycle();
                throw th;
            }
            obtain2.recycle();
            obtain.recycle();
            return str;
        }
    }

    public C0182b a(Context context) throws Exception {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            context.getPackageManager().getPackageInfo("com.android.vending", 0);
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            if (context.bindService(intent, cVar, 1)) {
                try {
                    d dVar = new d(cVar.a());
                    C0182b bVar = new C0182b(dVar.getId(), dVar.a(true));
                    context.unbindService(cVar);
                    return bVar;
                } catch (Exception e) {
                    throw e;
                } catch (Throwable th) {
                    context.unbindService(cVar);
                    throw th;
                }
            } else {
                throw new IOException("Google Play connection failed");
            }
        } else {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
    }
}
