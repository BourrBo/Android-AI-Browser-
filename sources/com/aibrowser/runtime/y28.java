package com.aibrowser.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y28 implements v44, n44 {
    public final /* synthetic */ byte k;
    public final Executor l;
    public final Object m;
    public final Object n;

    public y28(Executor executor, h44 h44Var) {
        this.k = (byte) 1;
        this.m = new Object();
        this.l = executor;
        this.n = h44Var;
    }

    @Override // com.aibrowser.runtime.n44
    public void B0(Exception exc) {
        ((pt8) this.n).f(exc);
    }

    public final void a(pt8 pt8Var) {
        switch (this.k) {
            case 0:
                if (pt8Var.d) {
                    synchronized (this.m) {
                        break;
                    }
                    this.l.execute(new mc(this, (byte) 17));
                    return;
                }
                return;
            case 1:
                synchronized (this.m) {
                    break;
                }
                this.l.execute(new j4(this, pt8Var, (byte) 13));
                return;
            case 2:
                if (pt8Var.e() || pt8Var.d) {
                    return;
                }
                synchronized (this.m) {
                    break;
                }
                this.l.execute(new j4(this, pt8Var, (byte) 14));
                return;
            case 3:
                if (pt8Var.e()) {
                    synchronized (this.m) {
                        break;
                    }
                    this.l.execute(new j4(this, pt8Var, (byte) 16));
                    return;
                }
                return;
            default:
                this.l.execute(new j4(this, pt8Var, (byte) 17));
                return;
        }
    }

    @Override // com.aibrowser.runtime.v44
    public void g(Object obj) {
        ((pt8) this.n).g(obj);
    }

    public y28(Executor executor, n44 n44Var) {
        this.k = (byte) 2;
        this.m = new Object();
        this.l = executor;
        this.n = n44Var;
    }

    public y28(Executor executor, v44 v44Var) {
        this.k = (byte) 3;
        this.m = new Object();
        this.l = executor;
        this.n = v44Var;
    }

    public y28(Executor executor, ev6 ev6Var, pt8 pt8Var) {
        this.k = (byte) 4;
        this.l = executor;
        this.m = ev6Var;
        this.n = pt8Var;
    }

    public y28(Executor executor, y28 y28Var) {
        this.k = (byte) 0;
        this.m = new Object();
        this.l = executor;
        this.n = y28Var;
    }
}
