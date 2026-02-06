package oOOO0O0O.o0000oo0;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.compose.ui.text.input.DxDJysLV5r;
import androidx.compose.ui.text.input.HISPj7KHQ7;
import androidx.compose.ui.text.input.Wja3o2vx62;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooOO0  reason: case insensitive filesystem */
public final class C1379OooOO0 implements InputConnection {
    private final boolean autoCorrect;
    private int batchDepth;
    private int currentExtractedTextRequestToken;
    private final List<C1368DxDJysLV5r> editCommands = new ArrayList();
    private final C1372OooO0O0 eventCallback;
    private boolean extractedTextMonitorMode;
    private boolean isActive = true;
    private Wja3o2vx62 mTextFieldValue;

    public C1379OooOO0(Wja3o2vx62 wja3o2vx62, eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "initState");
        this.eventCallback = eyd3oxazgv;
        this.autoCorrect = z;
        this.mTextFieldValue = wja3o2vx62;
    }

    public final void BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, C1373OooO0OO oooO0OO, View view) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "state");
        C8255OooO0o0.OooOOO0(oooO0OO, "inputMethodManager");
        C8255OooO0o0.OooOOO0(view, "view");
        if (this.isActive) {
            this.mTextFieldValue = wja3o2vx62;
            if (this.extractedTextMonitorMode) {
                ((HISPj7KHQ7) oooO0OO).HISPj7KHQ7().updateExtractedText(view, this.currentExtractedTextRequestToken, oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoOO(wja3o2vx62));
            }
            OooOOO0 DxDJysLV5r = wja3o2vx62.DxDJysLV5r();
            int i = -1;
            int BsUTWEAMAI = DxDJysLV5r != null ? OooOOO0.BsUTWEAMAI(DxDJysLV5r.SJowARcXwM()) : -1;
            OooOOO0 DxDJysLV5r2 = wja3o2vx62.DxDJysLV5r();
            if (DxDJysLV5r2 != null) {
                i = OooOOO0.DxDJysLV5r(DxDJysLV5r2.SJowARcXwM());
            }
            ((HISPj7KHQ7) oooO0OO).HISPj7KHQ7().updateSelection(view, OooOOO0.BsUTWEAMAI(wja3o2vx62.BsUTWEAMAI()), OooOOO0.DxDJysLV5r(wja3o2vx62.BsUTWEAMAI()), BsUTWEAMAI, i);
        }
    }

    public final void DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        this.mTextFieldValue = wja3o2vx62;
    }

    public final void HISPj7KHQ7(C1368DxDJysLV5r dxDJysLV5r) {
        this.batchDepth++;
        try {
            this.editCommands.add(dxDJysLV5r);
        } finally {
            Wja3o2vx62();
        }
    }

    public final boolean Wja3o2vx62() {
        int i = this.batchDepth - 1;
        this.batchDepth = i;
        if (i == 0 && (!this.editCommands.isEmpty())) {
            C1372OooO0O0 oooO0O0 = this.eventCallback;
            ArrayList o0000ooO = OooOO0.o0000ooO(this.editCommands);
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) oooO0O0;
            eyd3oxazgv.getClass();
            ((DxDJysLV5r) eyd3oxazgv.o0000OO).onEditCommand.invoke(o0000ooO);
            this.editCommands.clear();
        }
        return this.batchDepth > 0;
    }

    public final boolean beginBatchEdit() {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        this.batchDepth++;
        return true;
    }

    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.isActive;
        if (z) {
            return false;
        }
        return z;
    }

    public final void closeConnection() {
        this.editCommands.clear();
        this.batchDepth = 0;
        this.isActive = false;
    }

    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.isActive;
        if (z) {
            return false;
        }
        return z;
    }

    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        C8255OooO0o0.OooOOO0(inputContentInfo, "inputContentInfo");
        boolean z = this.isActive;
        if (z) {
            return false;
        }
        return z;
    }

    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.isActive;
        return z ? this.autoCorrect : z;
    }

    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.isActive;
        if (z) {
            HISPj7KHQ7(new C1369HISPj7KHQ7(String.valueOf(charSequence), i));
        }
        return z;
    }

    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        HISPj7KHQ7(new C1391Wja3o2vx62(i, i2));
        return true;
    }

    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        HISPj7KHQ7(new C1393eyd3OXAZgV(i, i2));
        return true;
    }

    public final boolean endBatchEdit() {
        return Wja3o2vx62();
    }

    public final void eyd3OXAZgV(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.o0000oo0.DxDJysLV5r, java.lang.Object] */
    public final boolean finishComposingText() {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        HISPj7KHQ7(new Object());
        return true;
    }

    public final int getCursorCapsMode(int i) {
        return TextUtils.getCapsMode(this.mTextFieldValue.R7N8DF4OVS(), OooOOO0.BsUTWEAMAI(this.mTextFieldValue.BsUTWEAMAI()), i);
    }

    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = true;
        int i2 = 0;
        if ((i & 1) == 0) {
            z = false;
        }
        this.extractedTextMonitorMode = z;
        if (z) {
            if (extractedTextRequest != null) {
                i2 = extractedTextRequest.token;
            }
            this.currentExtractedTextRequestToken = i2;
        }
        return oOOO0O0O.o00O00O.HISPj7KHQ7.OooOoOO(this.mTextFieldValue);
    }

    public final Handler getHandler() {
        return null;
    }

    public final CharSequence getSelectedText(int i) {
        if (OooOOO0.eyd3OXAZgV(this.mTextFieldValue.BsUTWEAMAI())) {
            return null;
        }
        return SJowARcXwM.OooOOo0(this.mTextFieldValue).toString();
    }

    public final CharSequence getTextAfterCursor(int i, int i2) {
        return SJowARcXwM.OooOOo(this.mTextFieldValue, i).toString();
    }

    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return SJowARcXwM.OooOOoo(this.mTextFieldValue, i).toString();
    }

    public final boolean performContextMenuAction(int i) {
        boolean z = this.isActive;
        if (z) {
            z = false;
            switch (i) {
                case 16908319:
                    HISPj7KHQ7(new C1383OooOOO0(0, this.mTextFieldValue.R7N8DF4OVS().length()));
                    break;
                case 16908320:
                    eyd3OXAZgV(277);
                    break;
                case 16908321:
                    eyd3OXAZgV(278);
                    break;
                case 16908322:
                    eyd3OXAZgV(279);
                    break;
            }
        }
        return z;
    }

    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        if (i != 0) {
            switch (i) {
                case 2:
                    i2 = C1388OyIbF7L6XB.Go;
                    break;
                case 3:
                    i2 = C1388OyIbF7L6XB.Search;
                    break;
                case 4:
                    i2 = C1388OyIbF7L6XB.Send;
                    break;
                case 5:
                    i2 = C1388OyIbF7L6XB.Next;
                    break;
                case 6:
                    i2 = C1388OyIbF7L6XB.Done;
                    break;
                case 7:
                    i2 = C1388OyIbF7L6XB.Previous;
                    break;
                default:
                    Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                    i2 = C1388OyIbF7L6XB.Default;
                    break;
            }
        } else {
            i2 = C1388OyIbF7L6XB.Default;
        }
        ((DxDJysLV5r) ((eyd3OXAZgV) this.eventCallback).o0000OO).onImeActionPerformed.invoke(new C1388OyIbF7L6XB(i2));
        return true;
    }

    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.isActive;
        if (z) {
            return true;
        }
        return z;
    }

    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    public final boolean requestCursorUpdates(int i) {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        Log.w("RecordingIC", "requestCursorUpdates is not supported");
        return false;
    }

    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.eventCallback;
        eyd3oxazgv.getClass();
        DxDJysLV5r.HISPj7KHQ7((DxDJysLV5r) eyd3oxazgv.o0000OO).sendKeyEvent(keyEvent);
        return true;
    }

    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.isActive;
        if (z) {
            HISPj7KHQ7(new C1380OooOO0O(i, i2));
        }
        return z;
    }

    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.isActive;
        if (z) {
            HISPj7KHQ7(new C1381OooOO0o(String.valueOf(charSequence), i));
        }
        return z;
    }

    public final boolean setSelection(int i, int i2) {
        boolean z = this.isActive;
        if (!z) {
            return z;
        }
        HISPj7KHQ7(new C1383OooOOO0(i, i2));
        return true;
    }
}
