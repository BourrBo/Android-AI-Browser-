package com.aibrowser.runtime;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kp implements Executor {
    public final /* synthetic */ byte k;
    public final Object l;
    public final Object m;
    public final Object n;
    public Object o;

    public kp(lp lpVar) {
        this.k = (byte) 0;
        this.l = new Object();
        this.m = new ArrayDeque();
        this.n = lpVar;
    }

    public void a() {
        synchronized (this.l) {
            try {
                Runnable runnable = (Runnable) ((ArrayDeque) this.m).poll();
                this.o = runnable;
                if (runnable != null) {
                    ((lp) this.n).execute(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.k) {
            case 0:
                synchronized (this.l) {
                    try {
                        ((ArrayDeque) this.m).add(new ke(this, runnable, (byte) 3));
                        if (((Runnable) this.o) == null) {
                            a();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            default:
                try {
                    ((Executor) this.l).execute(runnable);
                    return;
                } catch (RuntimeException e) {
                    if (((pt8) ((ln3) this.m).l).d()) {
                        ((ml0) this.n).a();
                    } else {
                        ((l56) this.o).a.f(e);
                    }
                    throw e;
                }
        }
    }

    public /* synthetic */ kp(Executor executor, ln3 ln3Var, ml0 ml0Var, l56 l56Var) {
        this.k = (byte) 1;
        this.l = executor;
        this.m = ln3Var;
        this.n = ml0Var;
        this.o = l56Var;
    }
}
