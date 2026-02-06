package com.mbridge.msdk.foundation.download.core;

import android.text.TextUtils;
import com.ironsource.e4;
import com.mbridge.msdk.foundation.download.DownloadError;
import com.mbridge.msdk.foundation.download.DownloadMessage;
import com.mbridge.msdk.foundation.download.DownloadProgress;
import com.mbridge.msdk.foundation.download.DownloadResponse;
import com.mbridge.msdk.foundation.download.DownloadStatus;
import com.mbridge.msdk.foundation.download.core.DownloaderReporter;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.resource.MBResourceManager;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.download.utils.Utils;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.tracker.network.p;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

class OkHTTPFileDownloadTask implements IDownloadTask {
    private static final String CLOSE = "close";
    private static final String CONNECTION = "Connection";
    private static final String FORMAT_RANGE = "bytes=%d-";
    private static final String RESPONSE_BODY_IS_NULL = "response body is null";
    private static final String RESPONSE_CODE = "responseCode ";
    private static final String RESPONSE_CONTENT_LENGTH_IS_NULL = "response content length is null";
    private static final String RESPONSE_INPUTSTREAM_IS_NULL = "response inputStream is null";
    private static final String RESPONSE_IS_NULL = "response is null";
    private final IDatabaseHelper _databaseHelper;
    private volatile DownloadMessage _downloadMessage;
    private DownloadModel _downloadModel;
    private final DownloadRequest _downloadRequest;
    private DownloadResponse _downloadResponse;
    private DownloaderReporter.Builder _downloaderReporter;
    private String _etag = "";
    private InputStream _inputStream;
    private DownloadFileOutputStream _outputStream;
    private z _responseBody;
    private p monitor;

    private OkHTTPFileDownloadTask(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        this._downloadRequest = downloadRequest;
        this._downloadModel = downloadModel;
        this._databaseHelper = iDatabaseHelper;
        this._downloadMessage = downloadMessage;
        this._downloaderReporter = builder;
    }

    public static IDownloadTask create(DownloadRequest downloadRequest, DownloadModel downloadModel, IDatabaseHelper iDatabaseHelper, DownloadMessage downloadMessage, DownloaderReporter.Builder builder) {
        if (Objects.isNull(builder)) {
            builder = new DownloaderReporter.Builder(DownloadCommon.DOWNLOAD_REPORT_KEY);
        }
        return new OkHTTPFileDownloadTask(downloadRequest, downloadModel, iDatabaseHelper, downloadMessage, builder);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0212 A[SYNTHETIC, Splitter:B:56:0x0212] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02a8  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x01b7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.foundation.download.DownloadResponse handleInputStream(java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31) throws java.io.IOException, java.lang.IllegalAccessException {
        /*
            r27 = this;
            r9 = r27
            r8 = r29
            java.lang.String r23 = ""
            java.lang.String r6 = "DownloadTask"
            com.mbridge.msdk.foundation.download.DownloadResponse r7 = new com.mbridge.msdk.foundation.download.DownloadResponse
            r7.<init>()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            boolean r0 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r0)
            r4 = 1
            if (r0 == 0) goto L_0x0054
            com.mbridge.msdk.foundation.download.core.DownloadRequest r0 = r9._downloadRequest
            java.lang.String r10 = r0.getDownloadId()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            java.lang.String r11 = r0.getDownloadUrl()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            java.lang.String r12 = r0.getResourceUrl()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            java.lang.String r15 = r0.getSaveFileName()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r0 = r9._downloadRequest
            long r16 = r0.getTotalBytes()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            int r20 = r0.getDownloadRate()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            com.mbridge.msdk.foundation.download.DownloadResourceType r22 = r0.getDownloadResourceType()
            r18 = 0
            r21 = 1
            r13 = r31
            r14 = r29
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = com.mbridge.msdk.foundation.download.database.DownloadModel.create(r10, r11, r12, r13, r14, r15, r16, r18, r20, r21, r22)
            r9._downloadModel = r0
            com.mbridge.msdk.foundation.download.database.IDatabaseHelper r1 = r9._databaseHelper
            r1.insert(r0)
            goto L_0x00a3
        L_0x0054:
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            java.lang.String r10 = r0.getDownloadId()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            java.lang.String r11 = r0.getDownloadUrl()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            java.lang.String r12 = r0.getResourceUrl()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            java.lang.String r13 = r0.getEtag()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            java.lang.String r14 = r0.getSaveDirectorPath()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            java.lang.String r15 = r0.getSaveFileName()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r0 = r9._downloadRequest
            long r16 = r0.getTotalBytes()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            long r18 = r0.getDownloadedBytes()
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            int r20 = r0.getDownloadRate()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = r9._downloadModel
            int r0 = r0.getUsageCounter()
            int r21 = r0 + 1
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage
            com.mbridge.msdk.foundation.download.DownloadResourceType r22 = r0.getDownloadResourceType()
            com.mbridge.msdk.foundation.download.database.DownloadModel r0 = com.mbridge.msdk.foundation.download.database.DownloadModel.create(r10, r11, r12, r13, r14, r15, r16, r18, r20, r21, r22)
            r9._downloadModel = r0
            com.mbridge.msdk.foundation.download.database.IDatabaseHelper r1 = r9._databaseHelper
            r1.update(r0, r8)
        L_0x00a3:
            com.mbridge.msdk.foundation.download.resource.MBResourceManager r0 = com.mbridge.msdk.foundation.download.resource.MBResourceManager.getInstance()
            java.io.File r1 = new java.io.File
            r2 = r28
            r1.<init>(r8, r2)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r0 = r0.getDownloadFileOutputStream(r1)
            r9._outputStream = r0
            com.mbridge.msdk.foundation.download.core.DownloadRequest r1 = r9._downloadRequest
            long r1 = r1.getDownloadedBytes()
            r0.seek(r1)
            r10 = 100
            r11 = 0
            r1 = 0
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x00ff }
            if (r0 == 0) goto L_0x0103
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x00ff }
            boolean r0 = r0.isCheckMD5()     // Catch:{ all -> 0x00ff }
            if (r0 == 0) goto L_0x0103
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x00ff }
            java.lang.String r0 = r0.getMd5()     // Catch:{ all -> 0x00ff }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x00ff }
            if (r0 != 0) goto L_0x0103
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x00ff }
            java.lang.String r2 = r0.getMd5()     // Catch:{ all -> 0x00ff }
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r0)     // Catch:{ all -> 0x00f8 }
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x00f8 }
            int r0 = r0.getDownloadRate()     // Catch:{ all -> 0x00f8 }
            if (r0 != r10) goto L_0x00fa
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x00f8 }
            if (r0 != 0) goto L_0x00fa
            r0 = r1
            r15 = r2
            r24 = r4
            goto L_0x0119
        L_0x00f8:
            r0 = move-exception
            goto L_0x0109
        L_0x00fa:
            r0 = r1
            r15 = r2
            r24 = r11
            goto L_0x0119
        L_0x00ff:
            r0 = move-exception
            r2 = r23
            goto L_0x0109
        L_0x0103:
            r0 = r1
            r24 = r11
            r15 = r23
            goto L_0x0119
        L_0x0109:
            com.mbridge.msdk.foundation.download.core.GlobalComponent r3 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()
            com.mbridge.msdk.foundation.download.utils.ILogger r3 = r3.getLogger()
            java.lang.String r0 = r0.getMessage()
            r3.log((java.lang.String) r6, (java.lang.String) r0)
            goto L_0x00fa
        L_0x0119:
            com.mbridge.msdk.tracker.network.p r1 = r9.monitor
            if (r1 == 0) goto L_0x0122
            java.lang.String r2 = "process_data_start"
            r1.d((java.lang.String) r2)
        L_0x0122:
            com.mbridge.msdk.foundation.download.core.GlobalComponent r1 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()
            int r1 = r1.getByteBufferSize()
            byte[] r12 = new byte[r1]
        L_0x012c:
            java.io.InputStream r1 = r9._inputStream
            int r1 = r1.read(r12)
            r2 = -1
            if (r1 == r2) goto L_0x01b7
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r2 = r9._outputStream
            r2.write(r12, r11, r1)
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r9._downloadRequest
            long r13 = r2.getDownloadedBytes()
            long r4 = (long) r1
            long r13 = r13 + r4
            r2.setDownloadedBytes(r13)
            if (r24 == 0) goto L_0x014c
            if (r0 == 0) goto L_0x014c
            r0.update(r12, r11, r1)     // Catch:{ Exception -> 0x014c }
        L_0x014c:
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r1 = r9._outputStream
            r1.flushAndSync()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r1 = r9._downloadRequest
            long r1 = r1.getTotalBytes()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r9._downloadRequest
            long r3 = r3.getDownloadedBytes()
            int r13 = com.mbridge.msdk.foundation.download.utils.Utils.getDownloadRate(r1, r3)
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r9._downloadRequest
            com.mbridge.msdk.foundation.download.DownloadMessage r3 = r9._downloadMessage
            com.mbridge.msdk.foundation.download.core.DownloadRequest r1 = r9._downloadRequest
            long r4 = r1.getDownloadedBytes()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r1 = r9._downloadRequest
            long r17 = r1.getTotalBytes()
            r1 = r27
            r14 = 1
            r25 = r6
            r26 = r7
            r6 = r17
            r8 = r13
            r1.sendProgress(r2, r3, r4, r6, r8)
            com.mbridge.msdk.tracker.network.p r1 = r9.monitor
            if (r1 == 0) goto L_0x018b
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r9._downloadRequest
            long r2 = r2.getDownloadedBytes()
            r1.c((long) r2)
        L_0x018b:
            com.mbridge.msdk.foundation.download.DownloadMessage r1 = r9._downloadMessage
            int r1 = r1.getDownloadRate()
            if (r1 == r10) goto L_0x019e
            com.mbridge.msdk.foundation.download.DownloadMessage r1 = r9._downloadMessage
            int r1 = r1.getDownloadRate()
            if (r13 < r1) goto L_0x019e
            r1 = r26
            goto L_0x01bb
        L_0x019e:
            com.mbridge.msdk.foundation.download.core.DownloadRequest r1 = r9._downloadRequest
            com.mbridge.msdk.foundation.download.DownloadStatus r1 = r1.getStatus()
            com.mbridge.msdk.foundation.download.DownloadStatus r2 = com.mbridge.msdk.foundation.download.DownloadStatus.CANCELLED
            if (r1 != r2) goto L_0x01ae
            r1 = r26
            r1.setCancelled(r14)
            goto L_0x01bb
        L_0x01ae:
            r8 = r29
            r4 = r14
            r6 = r25
            r7 = r26
            goto L_0x012c
        L_0x01b7:
            r14 = r4
            r25 = r6
            r1 = r7
        L_0x01bb:
            com.mbridge.msdk.tracker.network.p r2 = r9.monitor
            if (r2 == 0) goto L_0x01c4
            java.lang.String r3 = "process_data_end"
            r2.d((java.lang.String) r3)
        L_0x01c4:
            com.mbridge.msdk.foundation.download.core.GlobalComponent r2 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()
            com.mbridge.msdk.foundation.download.database.IDatabaseHelper r2 = r2.getDatabaseHelper()
            com.mbridge.msdk.foundation.download.DownloadMessage r3 = r9._downloadMessage
            java.lang.String r11 = r3.getDownloadUrl()
            com.mbridge.msdk.foundation.download.DownloadMessage r3 = r9._downloadMessage
            java.lang.String r12 = r3.getResourceUrl()
            com.mbridge.msdk.foundation.download.DownloadMessage r3 = r9._downloadMessage
            java.lang.String r3 = r3.getSaveFileName()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r4 = r9._downloadRequest
            long r16 = r4.getTotalBytes()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r4 = r9._downloadRequest
            long r18 = r4.getDownloadedBytes()
            com.mbridge.msdk.foundation.download.DownloadMessage r4 = r9._downloadMessage
            int r20 = r4.getDownloadRate()
            com.mbridge.msdk.foundation.download.database.DownloadModel r4 = r9._downloadModel
            int r21 = r4.getUsageCounter()
            com.mbridge.msdk.foundation.download.DownloadMessage r4 = r9._downloadMessage
            com.mbridge.msdk.foundation.download.DownloadResourceType r22 = r4.getDownloadResourceType()
            r10 = r30
            r13 = r31
            r4 = r14
            r14 = r29
            r5 = r15
            r15 = r3
            com.mbridge.msdk.foundation.download.database.DownloadModel r3 = com.mbridge.msdk.foundation.download.database.DownloadModel.create(r10, r11, r12, r13, r14, r15, r16, r18, r20, r21, r22)
            r6 = r29
            r7 = r30
            r2.updateProgress(r7, r6, r3)
            if (r24 == 0) goto L_0x02a2
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r9._downloadRequest     // Catch:{ all -> 0x0226 }
            com.mbridge.msdk.foundation.download.DownloadStatus r2 = r2.getStatus()     // Catch:{ all -> 0x0226 }
            com.mbridge.msdk.foundation.download.DownloadStatus r3 = com.mbridge.msdk.foundation.download.DownloadStatus.CANCELLED     // Catch:{ all -> 0x0226 }
            if (r2 == r3) goto L_0x02a2
            com.mbridge.msdk.tracker.network.p r2 = r9.monitor     // Catch:{ all -> 0x0226 }
            if (r2 == 0) goto L_0x022a
            java.lang.String r3 = "validate_data_start"
            r2.d((java.lang.String) r3)     // Catch:{ all -> 0x0226 }
            goto L_0x022a
        L_0x0226:
            r0 = move-exception
            r6 = r25
            goto L_0x0293
        L_0x022a:
            byte[] r0 = r0.digest()     // Catch:{ all -> 0x0226 }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.SameMD5.hexEncode(r0)     // Catch:{ all -> 0x0226 }
            boolean r2 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0226 }
            if (r2 == 0) goto L_0x023b
        L_0x0238:
            r2 = r23
            goto L_0x0242
        L_0x023b:
            java.util.Locale r2 = java.util.Locale.US     // Catch:{ all -> 0x0226 }
            java.lang.String r23 = r5.toLowerCase(r2)     // Catch:{ all -> 0x0226 }
            goto L_0x0238
        L_0x0242:
            com.mbridge.msdk.foundation.download.core.GlobalComponent r3 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()     // Catch:{ all -> 0x0226 }
            com.mbridge.msdk.foundation.download.utils.ILogger r3 = r3.getLogger()     // Catch:{ all -> 0x0226 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0226 }
            r5.<init>()     // Catch:{ all -> 0x0226 }
            r5.append(r0)     // Catch:{ all -> 0x0226 }
            java.lang.String r6 = " "
            r5.append(r6)     // Catch:{ all -> 0x0226 }
            r5.append(r2)     // Catch:{ all -> 0x0226 }
            java.lang.String r5 = r5.toString()     // Catch:{ all -> 0x0226 }
            r6 = r25
            r3.log((java.lang.String) r6, (java.lang.String) r5)     // Catch:{ all -> 0x026d }
            com.mbridge.msdk.tracker.network.p r3 = r9.monitor     // Catch:{ all -> 0x026d }
            if (r3 == 0) goto L_0x026f
            java.lang.String r5 = "validate_data_end"
            r3.d((java.lang.String) r5)     // Catch:{ all -> 0x026d }
            goto L_0x026f
        L_0x026d:
            r0 = move-exception
            goto L_0x0293
        L_0x026f:
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x026d }
            if (r3 != 0) goto L_0x02a2
            boolean r0 = r0.equals(r2)     // Catch:{ all -> 0x026d }
            if (r0 != 0) goto L_0x02a2
            com.mbridge.msdk.foundation.download.DownloadMessage r0 = r9._downloadMessage     // Catch:{ all -> 0x026d }
            r0.setMd5VerifyResult(r4)     // Catch:{ all -> 0x026d }
            r1.setFailed(r4)     // Catch:{ all -> 0x026d }
            com.mbridge.msdk.foundation.download.DownloadError r0 = new com.mbridge.msdk.foundation.download.DownloadError     // Catch:{ all -> 0x026d }
            java.lang.Exception r2 = new java.lang.Exception     // Catch:{ all -> 0x026d }
            java.lang.String r3 = "File MD5 check fail."
            r2.<init>(r3)     // Catch:{ all -> 0x026d }
            r0.<init>(r2)     // Catch:{ all -> 0x026d }
            r1.setError((com.mbridge.msdk.foundation.download.DownloadError) r0)     // Catch:{ all -> 0x026d }
            return r1
        L_0x0293:
            com.mbridge.msdk.foundation.download.core.GlobalComponent r2 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()
            com.mbridge.msdk.foundation.download.utils.ILogger r2 = r2.getLogger()
            java.lang.String r0 = r0.getMessage()
            r2.log((java.lang.String) r6, (java.lang.String) r0)
        L_0x02a2:
            boolean r0 = r1.isCancelled()
            if (r0 != 0) goto L_0x02ab
            r1.setSuccessful(r4)
        L_0x02ab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.core.OkHTTPFileDownloadTask.handleInputStream(java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.mbridge.msdk.foundation.download.DownloadResponse");
    }

    private void handlerException(String str, String str2, String str3, Exception exc) {
        try {
            if (Objects.isNotNull(this._databaseHelper) && Objects.isNotNull(this._downloadRequest)) {
                if (!q0.a().a("r_f_s_d_e", true)) {
                    this._databaseHelper.remove(str3, str2);
                    MBResourceManager instance = MBResourceManager.getInstance();
                    instance.deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
                }
                this._downloadRequest.setDownloadedBytes(0);
                this._downloadRequest.setTotalBytes(0);
            }
        } catch (Exception e) {
            GlobalComponent.getInstance().getLogger().log(IDownloadTask.TAG, e.getMessage());
        }
        this._downloadResponse.setError(exc);
    }

    private DownloadResponse handlerRequestSuccessful(String str, String str2, String str3, y yVar, int i) throws IOException, IllegalAccessException {
        String str4 = str2;
        String str5 = str3;
        int i2 = i;
        DownloadResponse downloadResponse = new DownloadResponse();
        boolean z = true;
        boolean z2 = !isSupportResume(i2, this._downloadModel);
        if (yVar == null || this._downloadRequest == null || i2 != 206 || yVar.d() == null || this._downloadRequest.getTotalBytes() <= 0 || yVar.d().h() == this._downloadRequest.getTotalBytes() - this._downloadRequest.getDownloadedBytes()) {
            z = false;
        }
        if (z2 && z) {
            this._downloadRequest.setDownloadedBytes(0);
            this._downloadRequest.setTotalBytes(0);
            if (Objects.isNotNull(this._databaseHelper)) {
                this._databaseHelper.remove(str5, str4);
            }
            this._downloadModel = null;
            MBResourceManager.getInstance().deleteFile(new File(this._downloadRequest.getCacheDirectoryPath() + this._downloadMessage.getSaveFileName()));
        }
        z d = yVar.d();
        this._responseBody = d;
        if (Objects.isNull(d)) {
            downloadResponse.setError((Exception) new IOException(RESPONSE_BODY_IS_NULL));
            this._downloadRequest.setTotalBytes(0);
            this._downloadRequest.setDownloadedBytes(0);
            return downloadResponse;
        }
        long h = this._responseBody.h();
        if (h <= 0) {
            downloadResponse.setError((Exception) new IOException(RESPONSE_CONTENT_LENGTH_IS_NULL));
            return downloadResponse;
        }
        if (this._downloadRequest.getTotalBytes() == 0) {
            this._downloadRequest.setTotalBytes(h);
        }
        InputStream d2 = this._responseBody.d();
        this._inputStream = d2;
        if (Objects.isNull(d2)) {
            downloadResponse.setError((Exception) new IOException(RESPONSE_INPUTSTREAM_IS_NULL));
            return downloadResponse;
        }
        return handleInputStream(str, str4, str5, this._etag);
    }

    private boolean isSupportResume(int i, DownloadModel downloadModel) {
        return i == 206 && !TextUtils.isEmpty(this._etag) && (downloadModel == null || TextUtils.equals(this._etag, downloadModel.getEtag()));
    }

    private void reportDownloadMessage() {
        boolean isSuccessful = this._downloadResponse.isSuccessful();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_SUCCESS, Boolean.toString(isSuccessful));
        boolean isCancelled = this._downloadResponse.isCancelled();
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_CANCEL, Boolean.toString(isCancelled));
        this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE, String.valueOf(Utils.getDownloadRate(this._downloadRequest.getTotalBytes(), this._downloadRequest.getDownloadedBytes())));
        if (!isSuccessful && !isCancelled) {
            this._downloaderReporter.add(DownloadCommon.DOWNLOAD_REPORT_REASON, this._downloadResponse.getErrorMessage());
        }
        p pVar = this.monitor;
        if (pVar != null) {
            if (isSuccessful) {
                pVar.a(1);
            } else {
                String errorMessage = this._downloadResponse.getErrorMessage();
                DownloadError error = this._downloadResponse.getError();
                Exception exception = error == null ? null : error.getException();
                p pVar2 = this.monitor;
                if (isCancelled) {
                    exception = new IOException("download request canceled");
                }
                pVar2.a(exception);
                if (TextUtils.equals(errorMessage, e4.f)) {
                    this.monitor.a(3);
                } else {
                    this.monitor.a(2);
                }
            }
        }
        this._downloaderReporter.build().report();
    }

    private void sendProgress(DownloadRequest downloadRequest, DownloadMessage downloadMessage, long j, long j2, int i) {
        if (downloadRequest.getStatus() != DownloadStatus.CANCELLED) {
            downloadRequest.handlerProcessEvent(downloadMessage, new DownloadProgress(j, j2, i));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0252, code lost:
        if (r8.h() == false) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x02a0, code lost:
        if (r8.h() == false) goto L_0x02a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x02a2, code lost:
        r8.cancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02a5, code lost:
        reportDownloadMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02aa, code lost:
        return r7._downloadResponse;
     */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x02c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.foundation.download.DownloadResponse run() {
        /*
            r21 = this;
            r7 = r21
            java.lang.String r0 = "User-Agent"
            java.lang.String r1 = "responseCode "
            com.mbridge.msdk.foundation.download.DownloadResponse r2 = new com.mbridge.msdk.foundation.download.DownloadResponse
            r2.<init>()
            r7._downloadResponse = r2
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r7._downloadRequest
            com.mbridge.msdk.foundation.download.DownloadStatus r2 = r2.getStatus()
            com.mbridge.msdk.foundation.download.DownloadStatus r3 = com.mbridge.msdk.foundation.download.DownloadStatus.CANCELLED
            r4 = 1
            if (r2 != r3) goto L_0x0020
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            r0.setCancelled(r4)
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            return r0
        L_0x0020:
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r7._downloadRequest
            long r2 = r2.getTotalBytes()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r5 = r7._downloadRequest
            long r5 = r5.getDownloadedBytes()
            int r8 = com.mbridge.msdk.foundation.download.utils.Utils.getDownloadRate(r2, r5)
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r9 = r7._downloaderReporter
            java.lang.String r8 = java.lang.String.valueOf(r8)
            java.lang.String r10 = "dcr"
            r9.add(r10, r8)
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r8 = r7._downloaderReporter
            java.lang.String r9 = java.lang.String.valueOf(r5)
            java.lang.String r10 = "ddb"
            r8.add(r10, r9)
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r8 = r7._downloaderReporter
            java.lang.String r9 = java.lang.String.valueOf(r2)
            java.lang.String r10 = "dtb"
            r8.add(r10, r9)
            r8 = 0
            int r10 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r10 == 0) goto L_0x0079
            int r10 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r10 == 0) goto L_0x0079
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0079
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r0 = r7._downloaderReporter
            java.lang.String r1 = "de"
            java.lang.String r2 = "t=c"
            r0.add(r1, r2)
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r0 = r7._downloaderReporter
            com.mbridge.msdk.foundation.download.core.DownloaderReporter r0 = r0.build()
            r0.report()
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            r0.setSuccessful(r4)
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            return r0
        L_0x0079:
            com.mbridge.msdk.foundation.download.DownloadMessage r2 = r7._downloadMessage
            java.lang.String r10 = r2.getSaveFileName()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r7._downloadRequest
            java.lang.String r11 = r2.getCacheDirectoryPath()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r2 = r7._downloadRequest
            java.lang.String r12 = r2.getDownloadId()
            com.mbridge.msdk.foundation.download.DownloadMessage r2 = r7._downloadMessage
            java.lang.String r2 = r2.getDownloadUrl()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            com.mbridge.msdk.tracker.network.p r3 = r3.getMonitor()
            r7.monitor = r3
            if (r3 != 0) goto L_0x00c2
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            boolean r3 = r3.canTrack()
            if (r3 == 0) goto L_0x00c2
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L_0x00c2
            com.mbridge.msdk.tracker.network.p r3 = new com.mbridge.msdk.tracker.network.p
            com.mbridge.msdk.foundation.download.core.DownloadRequest r13 = r7._downloadRequest
            java.lang.String r13 = com.mbridge.msdk.foundation.same.d.a((com.mbridge.msdk.foundation.download.core.DownloadRequest<?>) r13)
            java.lang.String r14 = "GET"
            r3.<init>(r13, r14)
            r7.monitor = r3
            r3.f((java.lang.String) r2)
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            com.mbridge.msdk.tracker.network.p r13 = r7.monitor
            r3.setMonitor(r13)
        L_0x00c2:
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            long r13 = r3.getTimeout()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            long r8 = r3.getConnectTimeout()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            r15 = r5
            long r4 = r3.getReadTimeout()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            r17 = r11
            r18 = r12
            long r11 = r3.getWriteTimeout()
            com.mbridge.msdk.foundation.download.core.DownloadRequest r3 = r7._downloadRequest
            r19 = r0
            r20 = r1
            long r0 = r3.getRequestQueueTime()
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            if (r3 == 0) goto L_0x010b
            r3.i(r13)
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            r3.e((long) r8)
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            r3.f((long) r4)
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            r3.j(r11)
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            java.lang.String r6 = "queue"
            r3.d((java.lang.String) r6)
            com.mbridge.msdk.tracker.network.p r3 = r7.monitor
            r3.a((long) r0)
        L_0x010b:
            java.util.Locale r0 = java.util.Locale.ENGLISH
            java.lang.String r0 = "bytes="
            java.lang.String r1 = "-"
            r6 = r15
            java.lang.String r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oO(r0, r1, r6)
            com.mbridge.msdk.foundation.download.core.GlobalComponent r1 = com.mbridge.msdk.foundation.download.core.GlobalComponent.getInstance()     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t r1 = r1.getOkHttpClient()     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.s()     // Catch:{ Exception -> 0x02d0 }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.b(r8, r3)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier r6 = new com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier     // Catch:{ Exception -> 0x02d0 }
            r6.<init>((java.lang.String) r2)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.a((javax.net.ssl.HostnameVerifier) r6)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.d(r4, r3)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.e(r11, r3)     // Catch:{ Exception -> 0x02d0 }
            r4 = 0
            long r4 = java.lang.Math.max(r4, r13)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.a(r4, r3)     // Catch:{ Exception -> 0x02d0 }
            com.mbridge.msdk.tracker.network.toolbox.OKHTTPEventListener r3 = new com.mbridge.msdk.tracker.network.toolbox.OKHTTPEventListener     // Catch:{ Exception -> 0x02d0 }
            r7 = r21
            com.mbridge.msdk.tracker.network.p r4 = r7.monitor     // Catch:{ Exception -> 0x02ca }
            r3.<init>(r4)     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.a((com.mbridge.msdk.thrid.okhttp.n) r3)     // Catch:{ Exception -> 0x02ca }
            r3 = 1
            com.mbridge.msdk.thrid.okhttp.t$b r1 = r1.a((boolean) r3)     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.t r1 = r1.a()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.c$a r3 = new com.mbridge.msdk.thrid.okhttp.c$a     // Catch:{ Exception -> 0x02ca }
            r3.<init>()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.c$a r3 = r3.b()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.c r3 = r3.a()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.w$a r4 = new com.mbridge.msdk.thrid.okhttp.w$a     // Catch:{ Exception -> 0x02ca }
            r4.<init>()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.w$a r4 = r4.b((java.lang.String) r2)     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.w$a r3 = r4.a((com.mbridge.msdk.thrid.okhttp.c) r3)     // Catch:{ Exception -> 0x02ca }
            java.lang.String r4 = "Connection"
            java.lang.String r5 = "close"
            com.mbridge.msdk.thrid.okhttp.w$a r3 = r3.a((java.lang.String) r4, (java.lang.String) r5)     // Catch:{ Exception -> 0x02ca }
            java.lang.String r4 = "Range"
            com.mbridge.msdk.thrid.okhttp.w$a r0 = r3.a((java.lang.String) r4, (java.lang.String) r0)     // Catch:{ Exception -> 0x02ca }
            r3 = r19
            com.mbridge.msdk.thrid.okhttp.w$a r0 = r0.a((java.lang.String) r3)     // Catch:{ Exception -> 0x02ca }
            java.lang.String r4 = "okhttp/3.12.13/MAL_16.9.81"
            com.mbridge.msdk.thrid.okhttp.w$a r0 = r0.a((java.lang.String) r3, (java.lang.String) r4)     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.thrid.okhttp.w r0 = r0.a()     // Catch:{ Exception -> 0x02ca }
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r3 = r7._downloaderReporter
            com.mbridge.msdk.thrid.okhttp.q r4 = r0.g()
            java.lang.String r4 = r4.g()
            java.lang.String r5 = "ht"
            r3.add(r5, r4)
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r3 = r7._downloaderReporter
            java.lang.String r4 = "url"
            r3.add(r4, r2)
            com.mbridge.msdk.thrid.okhttp.d r8 = r1.a((com.mbridge.msdk.thrid.okhttp.w) r0)
            r1 = 0
            com.mbridge.msdk.thrid.okhttp.y r9 = r8.d()     // Catch:{ Exception -> 0x0284 }
            boolean r0 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r9)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            if (r0 != 0) goto L_0x0255
            com.mbridge.msdk.thrid.okhttp.z r0 = r9.d()     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            boolean r0 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r0)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            if (r0 == 0) goto L_0x01c2
            goto L_0x0255
        L_0x01c2:
            int r6 = r9.k()     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            com.mbridge.msdk.tracker.network.p r0 = r7.monitor     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            if (r0 == 0) goto L_0x01da
            r0.b((int) r6)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            goto L_0x01da
        L_0x01ce:
            r0 = move-exception
            r1 = r9
            goto L_0x02ab
        L_0x01d2:
            r0 = move-exception
            r1 = r9
        L_0x01d4:
            r2 = r17
            r3 = r18
            goto L_0x0287
        L_0x01da:
            com.mbridge.msdk.foundation.download.core.DownloaderReporter$Builder r0 = r7._downloaderReporter     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.lang.String r1 = "drc"
            java.lang.String r2 = java.lang.String.valueOf(r6)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r0.add(r1, r2)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            boolean r0 = r9.n()     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            if (r0 != 0) goto L_0x0224
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.io.IOException r1 = new java.io.IOException     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r3 = r20
            r2.<init>(r3)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r2.append(r6)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r1.<init>(r2)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r0.setError((java.lang.Exception) r1)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.io.InputStream r1 = r7._inputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeInputStream(r1)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r1 = r7._outputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeOutputStream(r1)
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponse(r9)
            com.mbridge.msdk.thrid.okhttp.z r1 = r7._responseBody
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponseBody(r1)
            boolean r1 = r8.h()
            if (r1 != 0) goto L_0x0220
            r8.cancel()
        L_0x0220:
            r21.reportDownloadMessage()
            return r0
        L_0x0224:
            java.lang.String r0 = "ETag"
            java.lang.String r1 = ""
            java.lang.String r0 = r9.a(r0, r1)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r7._etag = r0     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r1 = r21
            r2 = r10
            r3 = r17
            r4 = r18
            r5 = r9
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r1.handlerRequestSuccessful(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r7._downloadResponse = r0     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.io.InputStream r0 = r7._inputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeInputStream(r0)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r0 = r7._outputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeOutputStream(r0)
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponse(r9)
            com.mbridge.msdk.thrid.okhttp.z r0 = r7._responseBody
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponseBody(r0)
            boolean r0 = r8.h()
            if (r0 != 0) goto L_0x02a5
            goto L_0x02a2
        L_0x0255:
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.io.IOException r1 = new java.io.IOException     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.lang.String r2 = "response is null"
            r1.<init>(r2)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            r0.setError((java.lang.Exception) r1)     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse     // Catch:{ Exception -> 0x01d2, all -> 0x01ce }
            java.io.InputStream r1 = r7._inputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeInputStream(r1)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r1 = r7._outputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeOutputStream(r1)
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponse(r9)
            com.mbridge.msdk.thrid.okhttp.z r1 = r7._responseBody
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponseBody(r1)
            boolean r1 = r8.h()
            if (r1 != 0) goto L_0x027e
            r8.cancel()
        L_0x027e:
            r21.reportDownloadMessage()
            return r0
        L_0x0282:
            r0 = move-exception
            goto L_0x02ab
        L_0x0284:
            r0 = move-exception
            goto L_0x01d4
        L_0x0287:
            r7.handlerException(r10, r2, r3, r0)     // Catch:{ all -> 0x0282 }
            java.io.InputStream r0 = r7._inputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeInputStream(r0)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r0 = r7._outputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeOutputStream(r0)
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponse(r1)
            com.mbridge.msdk.thrid.okhttp.z r0 = r7._responseBody
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponseBody(r0)
            boolean r0 = r8.h()
            if (r0 != 0) goto L_0x02a5
        L_0x02a2:
            r8.cancel()
        L_0x02a5:
            r21.reportDownloadMessage()
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            return r0
        L_0x02ab:
            java.io.InputStream r2 = r7._inputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeInputStream(r2)
            com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream r2 = r7._outputStream
            com.mbridge.msdk.foundation.download.utils.Objects.closeOutputStream(r2)
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponse(r1)
            com.mbridge.msdk.thrid.okhttp.z r1 = r7._responseBody
            com.mbridge.msdk.foundation.download.utils.Objects.closeResponseBody(r1)
            boolean r1 = r8.h()
            if (r1 != 0) goto L_0x02c6
            r8.cancel()
        L_0x02c6:
            r21.reportDownloadMessage()
            throw r0
        L_0x02ca:
            r0 = move-exception
        L_0x02cb:
            r2 = r17
            r3 = r18
            goto L_0x02d4
        L_0x02d0:
            r0 = move-exception
            r7 = r21
            goto L_0x02cb
        L_0x02d4:
            r7.handlerException(r10, r2, r3, r0)
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            r1 = 0
            r0.setSuccessful(r1)
            com.mbridge.msdk.foundation.download.DownloadResponse r0 = r7._downloadResponse
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.core.OkHTTPFileDownloadTask.run():com.mbridge.msdk.foundation.download.DownloadResponse");
    }
}
