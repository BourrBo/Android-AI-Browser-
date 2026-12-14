package com.aibrowser.runtime;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pj implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ qj k;

    public pj(qj qjVar) {
        this.k = qjVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.k.n.removeCallbacks(this);
        this.k.i0();
        qj qjVar = this.k;
        synchronized (qjVar.o) {
            if (qjVar.t) {
                qjVar.t = false;
                ArrayList arrayList = qjVar.q;
                qjVar.q = qjVar.r;
                qjVar.r = arrayList;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) arrayList.get(i)).doFrame(j);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.k.i0();
        qj qjVar = this.k;
        synchronized (qjVar.o) {
            if (qjVar.q.isEmpty()) {
                qjVar.m.removeFrameCallback(this);
                qjVar.t = false;
            }
        }
    }
}
