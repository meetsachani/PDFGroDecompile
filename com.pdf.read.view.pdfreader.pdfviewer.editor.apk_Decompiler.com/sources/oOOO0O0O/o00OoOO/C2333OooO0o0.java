package oOOO0O0O.o00OOoo;

import android.widget.SeekBar;
import androidx.preference.SeekBarPreference;

/* renamed from: oOOO0O0O.o00OOoo.OooO0o0  reason: case insensitive filesystem */
public final class C2333OooO0o0 implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ SeekBarPreference HISPj7KHQ7;

    public C2333OooO0o0(SeekBarPreference seekBarPreference) {
        this.HISPj7KHQ7 = seekBarPreference;
    }

    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        SeekBarPreference seekBarPreference = this.HISPj7KHQ7;
        if (!z || (!seekBarPreference.o0000Oo0 && seekBarPreference.o0000OOO)) {
            seekBarPreference.OooO(i + seekBarPreference.o0000OO);
        } else {
            seekBarPreference.OooO0oo(seekBar);
        }
    }

    public final void onStartTrackingTouch(SeekBar seekBar) {
        this.HISPj7KHQ7.o0000OOO = true;
    }

    public final void onStopTrackingTouch(SeekBar seekBar) {
        SeekBarPreference seekBarPreference = this.HISPj7KHQ7;
        seekBarPreference.o0000OOO = false;
        if (seekBar.getProgress() + seekBarPreference.o0000OO != seekBarPreference.o0000OO0) {
            seekBarPreference.OooO0oo(seekBar);
        }
    }
}
