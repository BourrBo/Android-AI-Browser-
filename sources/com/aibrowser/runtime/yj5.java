package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yj5 extends jy0 implements j04 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater o = AtomicIntegerFieldUpdater.newUpdater(yj5.class, "cleanedAndPointers$volatile");
    public static final /* synthetic */ long p = mx.a.objectFieldOffset(yj5.class.getDeclaredField("cleanedAndPointers$volatile"));
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long n;

    public yj5(long j, yj5 yj5Var, int i) {
        super(yj5Var);
        this.n = j;
        this.cleanedAndPointers$volatile = i << 16;
    }

    @Override // com.aibrowser.runtime.jy0
    public final boolean d() {
        return mx.a.getIntVolatile(this, p) == g() && c() != null;
    }

    public final boolean f() {
        return o.addAndGet(this, -65536) == g() && c() != null;
    }

    public abstract int g();

    public abstract void h(int i, u21 u21Var);

    public final void i() {
        if (o.incrementAndGet(this) == g()) {
            e();
        }
    }

    public final boolean j() {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile == this.g() && this.c() != null) {
                return false;
            }
            yj5 yj5Var = this;
            if (unsafe.compareAndSwapInt(yj5Var, j, intVolatile, intVolatile + 65536)) {
                return true;
            }
            this = yj5Var;
        }
    }
}
