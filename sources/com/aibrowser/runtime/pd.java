package com.aibrowser.runtime;

import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pd implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ pd(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int actionMasked;
        int i;
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                sd sdVar = (sd) obj;
                sdVar.removeCallbacks(this);
                MotionEvent motionEvent = sdVar.x0;
                if (motionEvent != null && (actionMasked = motionEvent.getActionMasked()) != 10 && actionMasked != 1) {
                    int i2 = 7;
                    if (actionMasked == 7) {
                        i = i2;
                    } else if (actionMasked != 8) {
                        if (actionMasked != 9) {
                            i2 = 2;
                        }
                        i = i2;
                    } else {
                        i = 9;
                    }
                    sdVar.H(motionEvent, i, sdVar.y0, false);
                    break;
                }
                break;
            default:
                ((a72) obj).A(true);
                break;
        }
    }
}
