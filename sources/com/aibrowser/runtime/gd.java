package com.aibrowser.runtime;

import android.os.Trace;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gd implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ sd l;

    public /* synthetic */ gd(sd sdVar, byte b) {
        this.k = b;
        this.l = sdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        sd sdVar = this.l;
        switch (b) {
            case 0:
                uw uwVar = sdVar.s;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!uwVar.isEmpty()) {
                    try {
                        ((z72) uwVar.removeLast()).a();
                    } catch (Throwable th) {
                        Trace.endSection();
                        throw th;
                    }
                }
                Trace.endSection();
                return;
            default:
                sdVar.H0 = false;
                MotionEvent motionEvent = sdVar.x0;
                motionEvent.getClass();
                if (motionEvent.getActionMasked() == 10) {
                    sdVar.G(motionEvent);
                    return;
                } else {
                    lw.r("The ACTION_HOVER_EXIT event was not cleared.");
                    return;
                }
        }
    }
}
