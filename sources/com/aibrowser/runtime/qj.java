package com.aibrowser.runtime;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qj extends w21 {
    public static final o36 w = new o36(new i5(9));
    public static final oj x = new oj();
    public final Choreographer m;
    public final Handler n;
    public boolean s;
    public boolean t;
    public final tj v;
    public final Object o = new Object();
    public final uw p = new uw();
    public ArrayList q = new ArrayList();
    public ArrayList r = new ArrayList();
    public final pj u = new pj(this);

    public qj(Choreographer choreographer, Handler handler) {
        this.m = choreographer;
        this.n = handler;
        this.v = new tj(choreographer, this);
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        synchronized (this.o) {
            this.p.addLast(runnable);
            if (!this.s) {
                this.s = true;
                this.n.post(this.u);
                if (!this.t) {
                    this.t = true;
                    this.m.postFrameCallback(this.u);
                }
            }
        }
    }

    public final void i0() {
        Runnable runnable;
        boolean z;
        do {
            synchronized (this.o) {
                uw uwVar = this.p;
                runnable = (Runnable) (uwVar.isEmpty() ? null : uwVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (this.o) {
                    uw uwVar2 = this.p;
                    runnable = (Runnable) (uwVar2.isEmpty() ? null : uwVar2.removeFirst());
                }
            }
            synchronized (this.o) {
                if (this.p.isEmpty()) {
                    z = false;
                    this.s = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }
}
