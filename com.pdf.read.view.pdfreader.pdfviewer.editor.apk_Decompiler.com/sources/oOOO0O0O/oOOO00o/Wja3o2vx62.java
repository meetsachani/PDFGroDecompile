package oOOO0O0O.OooO00o;

import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.os.ResultReceiver;
import android.supportv1.v4.media.MediaBrowserCompat$MediaItem;
import android.supportv1.v4.media.MediaDescriptionCompat;
import android.supportv1.v4.media.MediaMetadataCompat;
import android.supportv1.v4.media.RatingCompat;
import android.supportv1.v4.media.session.MediaSessionCompat$ResultReceiverWrapper;
import android.supportv1.v7.widget.LinearLayoutManager$SavedState;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.BinaryFrame;
import androidx.media3.extractor.metadata.id3.ChapterFrame;
import androidx.media3.extractor.metadata.id3.ChapterTocFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.GeobFrame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.MlltFrame;

public final class Wja3o2vx62 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ Wja3o2vx62(int i) {
        this.HISPj7KHQ7 = i;
    }

    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v3, types: [android.support.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, android.support.v4.os.ResultReceiver] */
    /* JADX WARNING: type inference failed for: r0v5, types: [oOOO0O0O.OooO0O0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r1v7, types: [android.supportv1.v4.os.ResultReceiver, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v14, types: [oOOO0O0O.OooOOo.eyd3OXAZgV] */
    /* JADX WARNING: type inference failed for: r0v20, types: [java.lang.Object, android.supportv1.v4.media.session.MediaSessionCompat$ResultReceiverWrapper] */
    /* JADX WARNING: type inference failed for: r0v22, types: [android.supportv1.v4.media.session.ParcelableVolumeInfo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v24, types: [java.lang.Object, android.supportv1.v7.widget.LinearLayoutManager$SavedState] */
    /* JADX WARNING: type inference failed for: r0v25, types: [android.content.Intent] */
    /* JADX WARNING: type inference failed for: r0v43 */
    /* JADX WARNING: type inference failed for: r0v44 */
    /* JADX WARNING: type inference failed for: r0v45 */
    /* JADX WARNING: type inference failed for: r0v46 */
    /* JADX WARNING: type inference failed for: r0v47 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createFromParcel(android.os.Parcel r5) {
        /*
            r4 = this;
            r0 = 0
            int r1 = r4.HISPj7KHQ7
            switch(r1) {
                case 0: goto L_0x01b2;
                case 1: goto L_0x01a8;
                case 2: goto L_0x0184;
                case 3: goto L_0x017e;
                case 4: goto L_0x0159;
                case 5: goto L_0x0153;
                case 6: goto L_0x0148;
                case 7: goto L_0x0142;
                case 8: goto L_0x0134;
                case 9: goto L_0x010f;
                case 10: goto L_0x0109;
                case 11: goto L_0x00f9;
                case 12: goto L_0x00ef;
                case 13: goto L_0x00cb;
                case 14: goto L_0x00c5;
                case 15: goto L_0x00a8;
                case 16: goto L_0x0089;
                case 17: goto L_0x005b;
                case 18: goto L_0x0055;
                case 19: goto L_0x004a;
                case 20: goto L_0x0044;
                case 21: goto L_0x0036;
                case 22: goto L_0x0030;
                case 23: goto L_0x002a;
                case 24: goto L_0x0024;
                case 25: goto L_0x001e;
                case 26: goto L_0x0018;
                case 27: goto L_0x0012;
                case 28: goto L_0x000c;
                default: goto L_0x0006;
            }
        L_0x0006:
            androidx.media3.extractor.metadata.id3.MlltFrame r0 = new androidx.media3.extractor.metadata.id3.MlltFrame
            r0.<init>(r5)
            return r0
        L_0x000c:
            androidx.media3.extractor.metadata.id3.InternalFrame r0 = new androidx.media3.extractor.metadata.id3.InternalFrame
            r0.<init>(r5)
            return r0
        L_0x0012:
            androidx.media3.extractor.metadata.id3.GeobFrame r0 = new androidx.media3.extractor.metadata.id3.GeobFrame
            r0.<init>(r5)
            return r0
        L_0x0018:
            androidx.media3.extractor.metadata.id3.CommentFrame r0 = new androidx.media3.extractor.metadata.id3.CommentFrame
            r0.<init>(r5)
            return r0
        L_0x001e:
            androidx.media3.extractor.metadata.id3.ChapterTocFrame r0 = new androidx.media3.extractor.metadata.id3.ChapterTocFrame
            r0.<init>(r5)
            return r0
        L_0x0024:
            androidx.media3.extractor.metadata.id3.ChapterFrame r0 = new androidx.media3.extractor.metadata.id3.ChapterFrame
            r0.<init>(r5)
            return r0
        L_0x002a:
            androidx.media3.extractor.metadata.id3.BinaryFrame r0 = new androidx.media3.extractor.metadata.id3.BinaryFrame
            r0.<init>(r5)
            return r0
        L_0x0030:
            androidx.media3.extractor.metadata.id3.ApicFrame r0 = new androidx.media3.extractor.metadata.id3.ApicFrame
            r0.<init>(r5)
            return r0
        L_0x0036:
            android.support.v4.media.RatingCompat r0 = new android.support.v4.media.RatingCompat
            int r1 = r5.readInt()
            float r5 = r5.readFloat()
            r0.<init>(r1, r5)
            return r0
        L_0x0044:
            android.support.v4.media.MediaMetadataCompat r0 = new android.support.v4.media.MediaMetadataCompat
            r0.<init>(r5)
            return r0
        L_0x004a:
            android.os.Parcelable$Creator r0 = android.media.MediaDescription.CREATOR
            java.lang.Object r5 = r0.createFromParcel(r5)
            android.support.v4.media.MediaDescriptionCompat r5 = android.support.v4.media.MediaDescriptionCompat.HISPj7KHQ7(r5)
            return r5
        L_0x0055:
            android.support.v4.media.MediaBrowserCompat$MediaItem r0 = new android.support.v4.media.MediaBrowserCompat$MediaItem
            r0.<init>(r5)
            return r0
        L_0x005b:
            java.lang.String r0 = "inParcel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            androidx.activity.result.IntentSenderRequest r0 = new androidx.activity.result.IntentSenderRequest
            java.lang.Class<android.content.IntentSender> r1 = android.content.IntentSender.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            android.os.Parcelable r1 = r5.readParcelable(r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)
            android.content.IntentSender r1 = (android.content.IntentSender) r1
            java.lang.Class<android.content.Intent> r2 = android.content.Intent.class
            java.lang.ClassLoader r2 = r2.getClassLoader()
            android.os.Parcelable r2 = r5.readParcelable(r2)
            android.content.Intent r2 = (android.content.Intent) r2
            int r3 = r5.readInt()
            int r5 = r5.readInt()
            r0.<init>(r1, r2, r3, r5)
            return r0
        L_0x0089:
            java.lang.String r1 = "parcel"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r1)
            androidx.activity.result.ActivityResult r1 = new androidx.activity.result.ActivityResult
            int r2 = r5.readInt()
            int r3 = r5.readInt()
            if (r3 != 0) goto L_0x009b
            goto L_0x00a4
        L_0x009b:
            android.os.Parcelable$Creator r0 = android.content.Intent.CREATOR
            java.lang.Object r5 = r0.createFromParcel(r5)
            r0 = r5
            android.content.Intent r0 = (android.content.Intent) r0
        L_0x00a4:
            r1.<init>(r2, r0)
            return r1
        L_0x00a8:
            android.supportv1.v7.widget.LinearLayoutManager$SavedState r0 = new android.supportv1.v7.widget.LinearLayoutManager$SavedState
            r0.<init>()
            int r1 = r5.readInt()
            r0.o0000OOO = r1
            int r1 = r5.readInt()
            r0.o0000OO = r1
            int r5 = r5.readInt()
            r1 = 1
            if (r5 != r1) goto L_0x00c1
            goto L_0x00c2
        L_0x00c1:
            r1 = 0
        L_0x00c2:
            r0.o0000OO0 = r1
            return r0
        L_0x00c5:
            android.supportv1.v4.media.session.PlaybackStateCompat r0 = new android.supportv1.v4.media.session.PlaybackStateCompat
            r0.<init>(r5)
            return r0
        L_0x00cb:
            android.supportv1.v4.media.session.ParcelableVolumeInfo r0 = new android.supportv1.v4.media.session.ParcelableVolumeInfo
            r0.<init>()
            int r1 = r5.readInt()
            r0.o0000Oo0 = r1
            int r1 = r5.readInt()
            r0.o0000OO = r1
            int r1 = r5.readInt()
            r0.o0000OOo = r1
            int r1 = r5.readInt()
            r0.o0000OOO = r1
            int r5 = r5.readInt()
            r0.o0000OO0 = r5
            return r0
        L_0x00ef:
            android.os.Parcelable r5 = r5.readParcelable(r0)
            android.supportv1.v4.media.session.MediaSessionCompat$Token r0 = new android.supportv1.v4.media.session.MediaSessionCompat$Token
            r0.<init>(r5)
            return r0
        L_0x00f9:
            android.supportv1.v4.media.session.MediaSessionCompat$ResultReceiverWrapper r0 = new android.supportv1.v4.media.session.MediaSessionCompat$ResultReceiverWrapper
            r0.<init>()
            android.os.Parcelable$Creator r1 = android.os.ResultReceiver.CREATOR
            java.lang.Object r5 = r1.createFromParcel(r5)
            android.os.ResultReceiver r5 = (android.os.ResultReceiver) r5
            r0.o0000OO0 = r5
            return r0
        L_0x0109:
            android.supportv1.v4.media.session.MediaSessionCompat$QueueItem r0 = new android.supportv1.v4.media.session.MediaSessionCompat$QueueItem
            r0.<init>(r5)
            return r0
        L_0x010f:
            android.supportv1.v4.os.ResultReceiver r1 = new android.supportv1.v4.os.ResultReceiver
            r1.<init>()
            android.os.IBinder r5 = r5.readStrongBinder()
            int r2 = oOOO0O0O.OooOOo.C0426Wja3o2vx62.o0000OO0
            if (r5 != 0) goto L_0x011d
            goto L_0x0131
        L_0x011d:
            java.lang.String r0 = "android.supportv1.v4.os.IResultReceiver"
            android.os.IInterface r0 = r5.queryLocalInterface(r0)
            if (r0 == 0) goto L_0x012c
            boolean r2 = r0 instanceof oOOO0O0O.OooOOo.C0427eyd3OXAZgV
            if (r2 == 0) goto L_0x012c
            oOOO0O0O.OooOOo.eyd3OXAZgV r0 = (oOOO0O0O.OooOOo.C0427eyd3OXAZgV) r0
            goto L_0x0131
        L_0x012c:
            oOOO0O0O.OooOOo.HISPj7KHQ7 r0 = new oOOO0O0O.OooOOo.HISPj7KHQ7
            r0.<init>(r5)
        L_0x0131:
            r1.o0000OO0 = r0
            return r1
        L_0x0134:
            android.supportv1.v4.media.RatingCompat r0 = new android.supportv1.v4.media.RatingCompat
            int r1 = r5.readInt()
            float r5 = r5.readFloat()
            r0.<init>(r1, r5)
            return r0
        L_0x0142:
            android.supportv1.v4.media.MediaMetadataCompat r0 = new android.supportv1.v4.media.MediaMetadataCompat
            r0.<init>(r5)
            return r0
        L_0x0148:
            android.os.Parcelable$Creator r0 = android.media.MediaDescription.CREATOR
            java.lang.Object r5 = r0.createFromParcel(r5)
            android.supportv1.v4.media.MediaDescriptionCompat r5 = android.supportv1.v4.media.MediaDescriptionCompat.HISPj7KHQ7(r5)
            return r5
        L_0x0153:
            android.supportv1.v4.media.MediaBrowserCompat$MediaItem r0 = new android.supportv1.v4.media.MediaBrowserCompat$MediaItem
            r0.<init>(r5)
            return r0
        L_0x0159:
            android.support.v4.os.ResultReceiver r1 = new android.support.v4.os.ResultReceiver
            r1.<init>()
            android.os.IBinder r5 = r5.readStrongBinder()
            int r2 = oOOO0O0O.OooO0O0.eyd3OXAZgV.o0000OO
            if (r5 != 0) goto L_0x0167
            goto L_0x017b
        L_0x0167:
            java.lang.String r0 = oOOO0O0O.OooO0O0.Wja3o2vx62.HISPj7KHQ7
            android.os.IInterface r0 = r5.queryLocalInterface(r0)
            if (r0 == 0) goto L_0x0176
            boolean r2 = r0 instanceof oOOO0O0O.OooO0O0.Wja3o2vx62
            if (r2 == 0) goto L_0x0176
            oOOO0O0O.OooO0O0.Wja3o2vx62 r0 = (oOOO0O0O.OooO0O0.Wja3o2vx62) r0
            goto L_0x017b
        L_0x0176:
            oOOO0O0O.OooO0O0.HISPj7KHQ7 r0 = new oOOO0O0O.OooO0O0.HISPj7KHQ7
            r0.<init>(r5)
        L_0x017b:
            r1.o0000OO0 = r0
            return r1
        L_0x017e:
            android.support.v4.media.session.PlaybackStateCompat r0 = new android.support.v4.media.session.PlaybackStateCompat
            r0.<init>(r5)
            return r0
        L_0x0184:
            android.support.v4.media.session.ParcelableVolumeInfo r0 = new android.support.v4.media.session.ParcelableVolumeInfo
            r0.<init>()
            int r1 = r5.readInt()
            r0.o0000OO0 = r1
            int r1 = r5.readInt()
            r0.o0000OOO = r1
            int r1 = r5.readInt()
            r0.o0000OOo = r1
            int r1 = r5.readInt()
            r0.o0000Oo0 = r1
            int r5 = r5.readInt()
            r0.o0000OO = r5
            return r0
        L_0x01a8:
            android.os.Parcelable r5 = r5.readParcelable(r0)
            android.support.v4.media.session.MediaSessionCompat$Token r0 = new android.support.v4.media.session.MediaSessionCompat$Token
            r0.<init>(r5)
            return r0
        L_0x01b2:
            android.support.v4.media.session.MediaSessionCompat$QueueItem r0 = new android.support.v4.media.session.MediaSessionCompat$QueueItem
            r0.<init>(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooO00o.Wja3o2vx62.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new MediaSessionCompat$QueueItem[i];
            case 1:
                return new MediaSessionCompat$Token[i];
            case 2:
                return new ParcelableVolumeInfo[i];
            case 3:
                return new PlaybackStateCompat[i];
            case 4:
                return new ResultReceiver[i];
            case 5:
                return new MediaBrowserCompat$MediaItem[i];
            case 6:
                return new MediaDescriptionCompat[i];
            case 7:
                return new MediaMetadataCompat[i];
            case 8:
                return new RatingCompat[i];
            case 9:
                return new android.supportv1.v4.os.ResultReceiver[i];
            case 10:
                return new android.supportv1.v4.media.session.MediaSessionCompat$QueueItem[i];
            case 11:
                return new MediaSessionCompat$ResultReceiverWrapper[i];
            case 12:
                return new android.supportv1.v4.media.session.MediaSessionCompat$Token[i];
            case 13:
                return new android.supportv1.v4.media.session.ParcelableVolumeInfo[i];
            case 14:
                return new android.supportv1.v4.media.session.PlaybackStateCompat[i];
            case 15:
                return new LinearLayoutManager$SavedState[i];
            case 16:
                return new ActivityResult[i];
            case 17:
                return new IntentSenderRequest[i];
            case 18:
                return new android.support.v4.media.MediaBrowserCompat$MediaItem[i];
            case 19:
                return new android.support.v4.media.MediaDescriptionCompat[i];
            case 20:
                return new android.support.v4.media.MediaMetadataCompat[i];
            case 21:
                return new android.support.v4.media.RatingCompat[i];
            case 22:
                return new ApicFrame[i];
            case 23:
                return new BinaryFrame[i];
            case 24:
                return new ChapterFrame[i];
            case 25:
                return new ChapterTocFrame[i];
            case 26:
                return new CommentFrame[i];
            case 27:
                return new GeobFrame[i];
            case 28:
                return new InternalFrame[i];
            default:
                return new MlltFrame[i];
        }
    }
}
