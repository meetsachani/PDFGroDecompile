package com.facebook.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookContentProvider;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NativeAppCallAttachmentStore {
    @NotNull
    public static final String ATTACHMENTS_DIR_NAME = "com.facebook.NativeAppCallAttachmentStore.files";
    @NotNull
    public static final NativeAppCallAttachmentStore INSTANCE = new Object();
    private static final String TAG = "com.facebook.internal.NativeAppCallAttachmentStore";
    @Nullable
    private static File attachmentsDirectory;

    public static final class Attachment {
        @Nullable
        private final String attachmentName;
        @NotNull
        private final String attachmentUrl;
        @Nullable
        private final Bitmap bitmap;
        @NotNull
        private final UUID callId;
        private boolean isContentUri;
        @Nullable
        private final Uri originalUri;
        private boolean shouldCreateFile;

        public Attachment(@NotNull UUID uuid, @Nullable Bitmap bitmap2, @Nullable Uri uri) {
            C8255OooO0o0.OooOOO0(uuid, "callId");
            this.callId = uuid;
            this.bitmap = bitmap2;
            this.originalUri = uri;
            boolean z = true;
            if (uri != null) {
                String scheme = uri.getScheme();
                if ("content".equalsIgnoreCase(scheme)) {
                    this.isContentUri = true;
                    String authority = uri.getAuthority();
                    this.shouldCreateFile = (authority == null || C8337OooOOo0.o0ooOOo(authority, "media", false)) ? false : z;
                } else if ("file".equalsIgnoreCase(uri.getScheme())) {
                    this.shouldCreateFile = true;
                } else if (!Utility.isWebUri(uri)) {
                    throw new FacebookException(C0810OooO0o.OooO0o("Unsupported scheme for media Uri : ", scheme));
                }
            } else if (bitmap2 != null) {
                this.shouldCreateFile = true;
            } else {
                throw new FacebookException("Cannot share media without a bitmap or Uri set");
            }
            String uuid2 = !this.shouldCreateFile ? null : UUID.randomUUID().toString();
            this.attachmentName = uuid2;
            this.attachmentUrl = !this.shouldCreateFile ? String.valueOf(uri) : FacebookContentProvider.Companion.getAttachmentUrl(FacebookSdk.getApplicationId(), uuid, uuid2);
        }

        @Nullable
        public final String getAttachmentName() {
            return this.attachmentName;
        }

        @NotNull
        public final String getAttachmentUrl() {
            return this.attachmentUrl;
        }

        @Nullable
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        public final UUID getCallId() {
            return this.callId;
        }

        @Nullable
        public final Uri getOriginalUri() {
            return this.originalUri;
        }

        public final boolean getShouldCreateFile() {
            return this.shouldCreateFile;
        }

        public final boolean isContentUri() {
            return this.isContentUri;
        }

        public final void setContentUri(boolean z) {
            this.isContentUri = z;
        }

        public final void setShouldCreateFile(boolean z) {
            this.shouldCreateFile = z;
        }
    }

    public static final void addAttachments(@Nullable Collection<Attachment> collection) throws FacebookException {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (collection != null && !collection.isEmpty()) {
            if (attachmentsDirectory == null) {
                cleanupAllAttachments();
            }
            ensureAttachmentsDirectoryExists();
            ArrayList<File> arrayList = new ArrayList<>();
            try {
                for (Attachment next : collection) {
                    if (next.getShouldCreateFile()) {
                        File attachmentFile = getAttachmentFile(next.getCallId(), next.getAttachmentName(), true);
                        if (attachmentFile != null) {
                            arrayList.add(attachmentFile);
                            if (next.getBitmap() != null) {
                                NativeAppCallAttachmentStore nativeAppCallAttachmentStore = INSTANCE;
                                Bitmap bitmap = next.getBitmap();
                                nativeAppCallAttachmentStore.getClass();
                                fileOutputStream2 = new FileOutputStream(attachmentFile);
                                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                                Utility.closeQuietly(fileOutputStream2);
                            } else if (next.getOriginalUri() != null) {
                                NativeAppCallAttachmentStore nativeAppCallAttachmentStore2 = INSTANCE;
                                Uri originalUri = next.getOriginalUri();
                                boolean isContentUri = next.isContentUri();
                                nativeAppCallAttachmentStore2.getClass();
                                fileOutputStream = new FileOutputStream(attachmentFile);
                                Utility.copyAndCloseInputStream(!isContentUri ? new FileInputStream(originalUri.getPath()) : FacebookSdk.getApplicationContext().getContentResolver().openInputStream(originalUri), fileOutputStream);
                                Utility.closeQuietly(fileOutputStream);
                            }
                        }
                    }
                }
            } catch (IOException e) {
                String str = TAG;
                Log.e(str, "Got unexpected exception:" + e);
                for (File file : arrayList) {
                    if (file != null) {
                        try {
                            file.delete();
                        } catch (Exception unused) {
                        }
                    }
                }
                throw new FacebookException((Throwable) e);
            } catch (Throwable th) {
                Utility.closeQuietly(fileOutputStream2);
                throw th;
            }
        }
    }

    public static final void cleanupAllAttachments() {
        File attachmentsDirectory2 = getAttachmentsDirectory();
        if (attachmentsDirectory2 != null) {
            OyIbF7L6XB.Oooo00o(attachmentsDirectory2);
        }
    }

    public static final void cleanupAttachmentsForCall(@NotNull UUID uuid) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        File attachmentsDirectoryForCall = getAttachmentsDirectoryForCall(uuid, false);
        if (attachmentsDirectoryForCall != null) {
            OyIbF7L6XB.Oooo00o(attachmentsDirectoryForCall);
        }
    }

    @NotNull
    public static final Attachment createAttachment(@NotNull UUID uuid, @NotNull Bitmap bitmap) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        C8255OooO0o0.OooOOO0(bitmap, "attachmentBitmap");
        return new Attachment(uuid, bitmap, (Uri) null);
    }

    @Nullable
    public static final File ensureAttachmentsDirectoryExists() {
        File attachmentsDirectory2 = getAttachmentsDirectory();
        if (attachmentsDirectory2 != null) {
            attachmentsDirectory2.mkdirs();
        }
        return attachmentsDirectory2;
    }

    @Nullable
    public static final File getAttachmentFile(@NotNull UUID uuid, @Nullable String str, boolean z) throws IOException {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        File attachmentsDirectoryForCall = getAttachmentsDirectoryForCall(uuid, z);
        if (attachmentsDirectoryForCall == null) {
            return null;
        }
        try {
            return new File(attachmentsDirectoryForCall, URLEncoder.encode(str, C.UTF8_NAME));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    @Nullable
    public static final synchronized File getAttachmentsDirectory() {
        File file;
        synchronized (NativeAppCallAttachmentStore.class) {
            try {
                if (attachmentsDirectory == null) {
                    attachmentsDirectory = new File(FacebookSdk.getApplicationContext().getCacheDir(), ATTACHMENTS_DIR_NAME);
                }
                file = attachmentsDirectory;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    @Nullable
    public static final File getAttachmentsDirectoryForCall(@NotNull UUID uuid, boolean z) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        if (attachmentsDirectory == null) {
            return null;
        }
        File file = new File(attachmentsDirectory, uuid.toString());
        if (z && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @Nullable
    public static final File openAttachment(@Nullable UUID uuid, @Nullable String str) throws FileNotFoundException {
        if (Utility.isNullOrEmpty(str) || uuid == null) {
            throw new FileNotFoundException();
        }
        try {
            return getAttachmentFile(uuid, str, false);
        } catch (IOException unused) {
            throw new FileNotFoundException();
        }
    }

    @NotNull
    public static final Attachment createAttachment(@NotNull UUID uuid, @NotNull Uri uri) {
        C8255OooO0o0.OooOOO0(uuid, "callId");
        C8255OooO0o0.OooOOO0(uri, "attachmentUri");
        return new Attachment(uuid, (Bitmap) null, uri);
    }
}
