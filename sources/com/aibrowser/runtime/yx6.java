package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class yx6 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(yx6.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c;
    public static final /* synthetic */ AtomicIntegerFieldUpdater d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    public static final /* synthetic */ long g;
    public static final /* synthetic */ long h;
    public final AtomicReferenceArray a = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    static {
        Unsafe unsafe = mx.a;
        g = unsafe.objectFieldOffset(yx6.class.getDeclaredField("lastScheduledTask$volatile"));
        c = AtomicIntegerFieldUpdater.newUpdater(yx6.class, "producerIndex$volatile");
        h = unsafe.objectFieldOffset(yx6.class.getDeclaredField("producerIndex$volatile"));
        f = unsafe.objectFieldOffset(yx6.class.getDeclaredField("consumerIndex$volatile"));
        d = AtomicIntegerFieldUpdater.newUpdater(yx6.class, "blockingTasksInBuffer$volatile");
        e = unsafe.objectFieldOffset(yx6.class.getDeclaredField("blockingTasksInBuffer$volatile"));
    }

    public final j56 a(j56 j56Var) {
        if (b() == 127) {
            return j56Var;
        }
        if (j56Var.l) {
            d.incrementAndGet(this);
        }
        int intVolatile = mx.a.getIntVolatile(this, h) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.a;
            if (atomicReferenceArray.get(intVolatile) == null) {
                atomicReferenceArray.lazySet(intVolatile, j56Var);
                c.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    public final int b() {
        return mx.a.getIntVolatile(this, h) - mx.a.getIntVolatile(this, f);
    }

    public final j56 c() {
        j56 j56Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = f;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile - unsafe.getIntVolatile(this, h) == 0) {
                return null;
            }
            int i = intVolatile & 127;
            yx6 yx6Var = this;
            if (unsafe.compareAndSwapInt(yx6Var, j, intVolatile, intVolatile + 1) && (j56Var = (j56) yx6Var.a.getAndSet(i, null)) != null) {
                if (j56Var.l) {
                    d.decrementAndGet(yx6Var);
                }
                return j56Var;
            }
            this = yx6Var;
        }
    }

    public final j56 d(int i, boolean z) {
        int i2 = i & 127;
        AtomicReferenceArray atomicReferenceArray = this.a;
        j56 j56Var = (j56) atomicReferenceArray.get(i2);
        if (j56Var == null || j56Var.l != z || !gt2.w(atomicReferenceArray, i2, j56Var)) {
            return null;
        }
        if (z) {
            d.decrementAndGet(this);
        }
        return j56Var;
    }
}
