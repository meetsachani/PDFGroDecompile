package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

public abstract class zzbro extends zzayu implements zzbrp {
    public zzbro() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    public static zzbrp zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
        return queryLocalInterface instanceof zzbrp ? (zzbrp) queryLocalInterface : new zzbrn(iBinder);
    }

    /* JADX WARNING: type inference failed for: r2v4, types: [com.google.android.gms.internal.ads.zzbrs] */
    /* JADX WARNING: type inference failed for: r2v8, types: [com.google.android.gms.internal.ads.zzbrb] */
    /* JADX WARNING: type inference failed for: r2v9, types: [com.google.android.gms.internal.ads.zzbrd] */
    /* JADX WARNING: type inference failed for: r5v5, types: [com.google.android.gms.internal.ads.zzbrd] */
    /* JADX WARNING: type inference failed for: r2v14, types: [com.google.android.gms.internal.ads.zzbre] */
    /* JADX WARNING: type inference failed for: r2v15, types: [com.google.android.gms.internal.ads.zzbrg] */
    /* JADX WARNING: type inference failed for: r5v8, types: [com.google.android.gms.internal.ads.zzbrg] */
    /* JADX WARNING: type inference failed for: r2v19, types: [com.google.android.gms.internal.ads.zzbrk] */
    /* JADX WARNING: type inference failed for: r2v20, types: [com.google.android.gms.internal.ads.zzbrm] */
    /* JADX WARNING: type inference failed for: r5v10, types: [com.google.android.gms.internal.ads.zzbrm] */
    /* JADX WARNING: type inference failed for: r2v24, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARNING: type inference failed for: r2v25, types: [com.google.android.gms.internal.ads.zzbrj] */
    /* JADX WARNING: type inference failed for: r5v12, types: [com.google.android.gms.internal.ads.zzbrj] */
    /* JADX WARNING: type inference failed for: r2v29, types: [com.google.android.gms.internal.ads.zzbrk] */
    /* JADX WARNING: type inference failed for: r2v30, types: [com.google.android.gms.internal.ads.zzbrm] */
    /* JADX WARNING: type inference failed for: r5v14, types: [com.google.android.gms.internal.ads.zzbrm] */
    /* JADX WARNING: type inference failed for: r2v34, types: [com.google.android.gms.internal.ads.zzbrb] */
    /* JADX WARNING: type inference failed for: r2v35, types: [com.google.android.gms.internal.ads.zzbrd] */
    /* JADX WARNING: type inference failed for: r5v16, types: [com.google.android.gms.internal.ads.zzbrd] */
    /* JADX WARNING: type inference failed for: r2v39, types: [com.google.android.gms.internal.ads.zzbrh] */
    /* JADX WARNING: type inference failed for: r2v40, types: [com.google.android.gms.internal.ads.zzbrj] */
    /* JADX WARNING: type inference failed for: r5v18, types: [com.google.android.gms.internal.ads.zzbrj] */
    /* JADX WARNING: type inference failed for: r2v45, types: [com.google.android.gms.internal.ads.zzbqy] */
    /* JADX WARNING: type inference failed for: r2v46, types: [com.google.android.gms.internal.ads.zzbra] */
    /* JADX WARNING: type inference failed for: r5v21, types: [com.google.android.gms.internal.ads.zzbra] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean zzde(int r15, android.os.Parcel r16, android.os.Parcel r17, int r18) throws android.os.RemoteException {
        /*
            r14 = this;
            r8 = r14
            r0 = r15
            r1 = r16
            r9 = r17
            r10 = 1
            r2 = 0
            if (r0 == r10) goto L_0x033e
            r3 = 2
            if (r0 == r3) goto L_0x0333
            r3 = 3
            if (r0 == r3) goto L_0x0328
            r3 = 5
            if (r0 == r3) goto L_0x031c
            r3 = 10
            if (r0 == r3) goto L_0x030d
            r3 = 11
            if (r0 == r3) goto L_0x02fa
            java.lang.String r3 = "com.google.android.gms.ads.internal.mediation.client.rtb.IRewardedCallback"
            java.lang.String r4 = "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback"
            java.lang.String r5 = "com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback"
            switch(r0) {
                case 13: goto L_0x02a4;
                case 14: goto L_0x0256;
                case 15: goto L_0x023f;
                case 16: goto L_0x01f3;
                case 17: goto L_0x01dc;
                case 18: goto L_0x0191;
                case 19: goto L_0x0182;
                case 20: goto L_0x0136;
                case 21: goto L_0x00e0;
                case 22: goto L_0x008b;
                case 23: goto L_0x003d;
                case 24: goto L_0x0026;
                default: goto L_0x0024;
            }
        L_0x0024:
            r0 = 0
            return r0
        L_0x0026:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            boolean r0 = r14.zzr(r0)
            r17.writeNoException()
            r9.writeInt(r0)
            goto L_0x038d
        L_0x003d:
            java.lang.String r3 = r16.readString()
            java.lang.String r4 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r5 = r0
            com.google.android.gms.ads.internal.client.zzm r5 = (com.google.android.gms.ads.internal.client.zzm) r5
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x005e
        L_0x005c:
            r7 = r2
            goto L_0x0071
        L_0x005e:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.rtb.IAppOpenCallback"
            android.os.IInterface r2 = r0.queryLocalInterface(r2)
            boolean r7 = r2 instanceof com.google.android.gms.internal.ads.zzbra
            if (r7 == 0) goto L_0x006b
            com.google.android.gms.internal.ads.zzbra r2 = (com.google.android.gms.internal.ads.zzbra) r2
            goto L_0x005c
        L_0x006b:
            com.google.android.gms.internal.ads.zzbqy r2 = new com.google.android.gms.internal.ads.zzbqy
            r2.<init>(r0)
            goto L_0x005c
        L_0x0071:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r11 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r11
            r0.zzi(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
            goto L_0x038d
        L_0x008b:
            java.lang.String r3 = r16.readString()
            java.lang.String r4 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x00ac
        L_0x00aa:
            r5 = r2
            goto L_0x00bd
        L_0x00ac:
            android.os.IInterface r2 = r0.queryLocalInterface(r5)
            boolean r5 = r2 instanceof com.google.android.gms.internal.ads.zzbrj
            if (r5 == 0) goto L_0x00b7
            com.google.android.gms.internal.ads.zzbrj r2 = (com.google.android.gms.internal.ads.zzbrj) r2
            goto L_0x00aa
        L_0x00b7:
            com.google.android.gms.internal.ads.zzbrh r2 = new com.google.android.gms.internal.ads.zzbrh
            r2.<init>(r0)
            goto L_0x00aa
        L_0x00bd:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r11 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            android.os.Parcelable$Creator<com.google.android.gms.internal.ads.zzbge> r0 = com.google.android.gms.internal.ads.zzbge.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r12 = r0
            com.google.android.gms.internal.ads.zzbge r12 = (com.google.android.gms.internal.ads.zzbge) r12
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r4
            r3 = r6
            r4 = r7
            r6 = r11
            r7 = r12
            r0.zzn(r1, r2, r3, r4, r5, r6, r7)
            r17.writeNoException()
            goto L_0x038d
        L_0x00e0:
            java.lang.String r3 = r16.readString()
            java.lang.String r5 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x0101
        L_0x00ff:
            r11 = r2
            goto L_0x0112
        L_0x0101:
            android.os.IInterface r2 = r0.queryLocalInterface(r4)
            boolean r4 = r2 instanceof com.google.android.gms.internal.ads.zzbrd
            if (r4 == 0) goto L_0x010c
            com.google.android.gms.internal.ads.zzbrd r2 = (com.google.android.gms.internal.ads.zzbrd) r2
            goto L_0x00ff
        L_0x010c:
            com.google.android.gms.internal.ads.zzbrb r2 = new com.google.android.gms.internal.ads.zzbrb
            r2.<init>(r0)
            goto L_0x00ff
        L_0x0112:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r12 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzr> r0 = com.google.android.gms.ads.internal.client.zzr.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r13 = r0
            com.google.android.gms.ads.internal.client.zzr r13 = (com.google.android.gms.ads.internal.client.zzr) r13
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r5
            r3 = r6
            r4 = r7
            r5 = r11
            r6 = r12
            r7 = r13
            r0.zzk(r1, r2, r3, r4, r5, r6, r7)
            r17.writeNoException()
            goto L_0x038d
        L_0x0136:
            java.lang.String r4 = r16.readString()
            java.lang.String r5 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x0157
        L_0x0155:
            r11 = r2
            goto L_0x0168
        L_0x0157:
            android.os.IInterface r2 = r0.queryLocalInterface(r3)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.zzbrm
            if (r3 == 0) goto L_0x0162
            com.google.android.gms.internal.ads.zzbrm r2 = (com.google.android.gms.internal.ads.zzbrm) r2
            goto L_0x0155
        L_0x0162:
            com.google.android.gms.internal.ads.zzbrk r2 = new com.google.android.gms.internal.ads.zzbrk
            r2.<init>(r0)
            goto L_0x0155
        L_0x0168:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r12 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r4
            r2 = r5
            r3 = r6
            r4 = r7
            r5 = r11
            r6 = r12
            r0.zzo(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
            goto L_0x038d
        L_0x0182:
            java.lang.String r0 = r16.readString()
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r14.zzq(r0)
            r17.writeNoException()
            goto L_0x038d
        L_0x0191:
            java.lang.String r3 = r16.readString()
            java.lang.String r4 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x01b2
        L_0x01b0:
            r5 = r2
            goto L_0x01c3
        L_0x01b2:
            android.os.IInterface r2 = r0.queryLocalInterface(r5)
            boolean r5 = r2 instanceof com.google.android.gms.internal.ads.zzbrj
            if (r5 == 0) goto L_0x01bd
            com.google.android.gms.internal.ads.zzbrj r2 = (com.google.android.gms.internal.ads.zzbrj) r2
            goto L_0x01b0
        L_0x01bd:
            com.google.android.gms.internal.ads.zzbrh r2 = new com.google.android.gms.internal.ads.zzbrh
            r2.<init>(r0)
            goto L_0x01b0
        L_0x01c3:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r11 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r4
            r3 = r6
            r4 = r7
            r6 = r11
            r0.zzm(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
            goto L_0x038d
        L_0x01dc:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            boolean r0 = r14.zzt(r0)
            r17.writeNoException()
            r9.writeInt(r0)
            goto L_0x038d
        L_0x01f3:
            java.lang.String r4 = r16.readString()
            java.lang.String r5 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x0214
        L_0x0212:
            r11 = r2
            goto L_0x0225
        L_0x0214:
            android.os.IInterface r2 = r0.queryLocalInterface(r3)
            boolean r3 = r2 instanceof com.google.android.gms.internal.ads.zzbrm
            if (r3 == 0) goto L_0x021f
            com.google.android.gms.internal.ads.zzbrm r2 = (com.google.android.gms.internal.ads.zzbrm) r2
            goto L_0x0212
        L_0x021f:
            com.google.android.gms.internal.ads.zzbrk r2 = new com.google.android.gms.internal.ads.zzbrk
            r2.<init>(r0)
            goto L_0x0212
        L_0x0225:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r12 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r4
            r2 = r5
            r3 = r6
            r4 = r7
            r5 = r11
            r6 = r12
            r0.zzp(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
            goto L_0x038d
        L_0x023f:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r0 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            boolean r0 = r14.zzs(r0)
            r17.writeNoException()
            r9.writeInt(r0)
            goto L_0x038d
        L_0x0256:
            java.lang.String r3 = r16.readString()
            java.lang.String r4 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r5 = r0
            com.google.android.gms.ads.internal.client.zzm r5 = (com.google.android.gms.ads.internal.client.zzm) r5
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r6 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x0277
        L_0x0275:
            r7 = r2
            goto L_0x028a
        L_0x0277:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback"
            android.os.IInterface r2 = r0.queryLocalInterface(r2)
            boolean r7 = r2 instanceof com.google.android.gms.internal.ads.zzbrg
            if (r7 == 0) goto L_0x0284
            com.google.android.gms.internal.ads.zzbrg r2 = (com.google.android.gms.internal.ads.zzbrg) r2
            goto L_0x0275
        L_0x0284:
            com.google.android.gms.internal.ads.zzbre r2 = new com.google.android.gms.internal.ads.zzbre
            r2.<init>(r0)
            goto L_0x0275
        L_0x028a:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r11 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r11
            r0.zzl(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
            goto L_0x038d
        L_0x02a4:
            java.lang.String r3 = r16.readString()
            java.lang.String r5 = r16.readString()
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzm> r0 = com.google.android.gms.ads.internal.client.zzm.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            com.google.android.gms.ads.internal.client.zzm r6 = (com.google.android.gms.ads.internal.client.zzm) r6
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r7 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x02c5
        L_0x02c3:
            r11 = r2
            goto L_0x02d6
        L_0x02c5:
            android.os.IInterface r2 = r0.queryLocalInterface(r4)
            boolean r4 = r2 instanceof com.google.android.gms.internal.ads.zzbrd
            if (r4 == 0) goto L_0x02d0
            com.google.android.gms.internal.ads.zzbrd r2 = (com.google.android.gms.internal.ads.zzbrd) r2
            goto L_0x02c3
        L_0x02d0:
            com.google.android.gms.internal.ads.zzbrb r2 = new com.google.android.gms.internal.ads.zzbrb
            r2.<init>(r0)
            goto L_0x02c3
        L_0x02d6:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.internal.ads.zzbpw r12 = com.google.android.gms.internal.ads.zzbpv.zzb(r0)
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzr> r0 = com.google.android.gms.ads.internal.client.zzr.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r13 = r0
            com.google.android.gms.ads.internal.client.zzr r13 = (com.google.android.gms.ads.internal.client.zzr) r13
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r5
            r3 = r6
            r4 = r7
            r5 = r11
            r6 = r12
            r7 = r13
            r0.zzj(r1, r2, r3, r4, r5, r6, r7)
            r17.writeNoException()
            goto L_0x038d
        L_0x02fa:
            r16.createStringArray()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            java.lang.Object[] r0 = r1.createTypedArray(r0)
            android.os.Bundle[] r0 = (android.os.Bundle[]) r0
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r17.writeNoException()
            goto L_0x038d
        L_0x030d:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r17.writeNoException()
            goto L_0x038d
        L_0x031c:
            com.google.android.gms.ads.internal.client.zzed r0 = r14.zze()
            r17.writeNoException()
            com.google.android.gms.internal.ads.zzayv.zzg(r9, r0)
            goto L_0x038d
        L_0x0328:
            com.google.android.gms.internal.ads.zzbse r0 = r14.zzg()
            r17.writeNoException()
            com.google.android.gms.internal.ads.zzayv.zzf(r9, r0)
            goto L_0x038d
        L_0x0333:
            com.google.android.gms.internal.ads.zzbse r0 = r14.zzf()
            r17.writeNoException()
            com.google.android.gms.internal.ads.zzayv.zzf(r9, r0)
            goto L_0x038d
        L_0x033e:
            android.os.IBinder r0 = r16.readStrongBinder()
            com.google.android.gms.dynamic.IObjectWrapper r3 = com.google.android.gms.dynamic.IObjectWrapper.Stub.asInterface(r0)
            java.lang.String r4 = r16.readString()
            android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
            android.os.Parcelable r5 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            android.os.Bundle r5 = (android.os.Bundle) r5
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r6 = r0
            android.os.Bundle r6 = (android.os.Bundle) r6
            android.os.Parcelable$Creator<com.google.android.gms.ads.internal.client.zzr> r0 = com.google.android.gms.ads.internal.client.zzr.CREATOR
            android.os.Parcelable r0 = com.google.android.gms.internal.ads.zzayv.zza(r1, r0)
            r7 = r0
            com.google.android.gms.ads.internal.client.zzr r7 = (com.google.android.gms.ads.internal.client.zzr) r7
            android.os.IBinder r0 = r16.readStrongBinder()
            if (r0 != 0) goto L_0x036a
        L_0x0368:
            r11 = r2
            goto L_0x037d
        L_0x036a:
            java.lang.String r2 = "com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback"
            android.os.IInterface r2 = r0.queryLocalInterface(r2)
            boolean r11 = r2 instanceof com.google.android.gms.internal.ads.zzbrs
            if (r11 == 0) goto L_0x0377
            com.google.android.gms.internal.ads.zzbrs r2 = (com.google.android.gms.internal.ads.zzbrs) r2
            goto L_0x0368
        L_0x0377:
            com.google.android.gms.internal.ads.zzbrq r2 = new com.google.android.gms.internal.ads.zzbrq
            r2.<init>(r0)
            goto L_0x0368
        L_0x037d:
            com.google.android.gms.internal.ads.zzayv.zzd(r16)
            r0 = r14
            r1 = r3
            r2 = r4
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r11
            r0.zzh(r1, r2, r3, r4, r5, r6)
            r17.writeNoException()
        L_0x038d:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbro.zzde(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }
}
