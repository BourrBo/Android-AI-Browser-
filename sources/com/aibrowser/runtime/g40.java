package com.aibrowser.runtime;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class g40 implements Runnable {
    public final /* synthetic */ byte k;
    public final WeakReference l;

    public g40(q40 q40Var, byte b) {
        this.k = b;
        switch (b) {
            case 2:
                this.l = new WeakReference(q40Var);
                break;
            default:
                this.l = new WeakReference(q40Var);
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        WeakReference weakReference = this.l;
        switch (b) {
            case 0:
                if (weakReference.get() != null) {
                    ((h40) weakReference.get()).i0();
                }
                break;
            case 1:
                if (weakReference.get() != null) {
                    ((q40) weakReference.get()).l = false;
                }
                break;
            default:
                if (weakReference.get() != null) {
                    ((q40) weakReference.get()).m = false;
                }
                break;
        }
    }

    public g40(h40 h40Var) {
        this.k = (byte) 0;
        this.l = new WeakReference(h40Var);
    }
}
