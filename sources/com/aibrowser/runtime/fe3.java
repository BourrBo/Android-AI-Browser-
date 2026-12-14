package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fe3 extends w21 implements fc1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(fe3.class, "runningWorkers$volatile");
    public static final /* synthetic */ long s = mx.a.objectFieldOffset(fe3.class.getDeclaredField("runningWorkers$volatile"));
    public final /* synthetic */ fc1 m;
    public final w21 n;
    public final int o;
    public final ei3 p;
    public final Object q;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public fe3(w21 w21Var, int i) {
        fc1 fc1Var = w21Var instanceof fc1 ? (fc1) w21Var : null;
        this.m = fc1Var == null ? ja1.a : fc1Var;
        this.n = w21Var;
        this.o = i;
        this.p = new ei3();
        this.q = new Object();
    }

    @Override // com.aibrowser.runtime.fc1
    public final void H(long j, jl0 jl0Var) {
        this.m.H(j, jl0Var);
    }

    @Override // com.aibrowser.runtime.w21
    public final void c0(u21 u21Var, Runnable runnable) {
        Runnable runnableI0;
        this.p.a(runnable);
        if (mx.a.getIntVolatile(this, s) >= this.o || !j0() || (runnableI0 = i0()) == null) {
            return;
        }
        try {
            he.h0(this.n, this, new ee3(this, runnableI0));
        } catch (Throwable th) {
            r.decrementAndGet(this);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final void f0(u21 u21Var, Runnable runnable) {
        Runnable runnableI0;
        this.p.a(runnable);
        if (mx.a.getIntVolatile(this, s) >= this.o || !j0() || (runnableI0 = i0()) == null) {
            return;
        }
        try {
            this.n.f0(this, new ee3(this, runnableI0));
        } catch (Throwable th) {
            r.decrementAndGet(this);
            throw th;
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final w21 h0(int i) {
        ip2.k(i);
        return i >= this.o ? this : super.h0(i);
    }

    public final Runnable i0() {
        while (true) {
            Runnable runnable = (Runnable) this.p.c();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.q) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.p.b() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean j0() {
        synchronized (this.q) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = r;
            if (mx.a.getIntVolatile(this, s) >= this.o) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // com.aibrowser.runtime.w21
    public final String toString() {
        return this.n + ".limitedParallelism(" + this.o + ')';
    }

    @Override // com.aibrowser.runtime.fc1
    public final gj1 w(long j, Runnable runnable, u21 u21Var) {
        return this.m.w(j, runnable, u21Var);
    }
}
