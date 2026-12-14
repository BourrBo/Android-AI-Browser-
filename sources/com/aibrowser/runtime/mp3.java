package com.aibrowser.runtime;

import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mp3 implements Closeable, nd3 {
    public static final hc2 o = new hc2("MobileVisionBase");
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final cc6 l;
    public final ml0 m;
    public final Executor n;

    public mp3(cc6 cc6Var, Executor executor) {
        this.l = cc6Var;
        ml0 ml0Var = new ml0();
        this.m = ml0Var;
        this.n = executor;
        cc6Var.b.incrementAndGet();
        pt8 pt8VarA = cc6Var.a(executor, sl7.a, ml0Var.a);
        pm8 pm8Var = pm8.y;
        pt8VarA.getClass();
        pt8VarA.b.a(new y28(m56.a, pm8Var));
        pt8VarA.k();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @r44(bd3.ON_DESTROY)
    public synchronized void close() {
        if (this.k.getAndSet(true)) {
            return;
        }
        this.m.a();
        cc6 cc6Var = this.l;
        Executor executor = this.n;
        if (cc6Var.b.get() <= 0) {
            throw new IllegalStateException();
        }
        cc6Var.a.n(executor, new j4((byte) 15, cc6Var, new l56(), false));
    }
}
