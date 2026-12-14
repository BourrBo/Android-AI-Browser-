package com.aibrowser.runtime;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class c31 implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(c31.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater s = AtomicLongFieldUpdater.newUpdater(c31.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater t = AtomicIntegerFieldUpdater.newUpdater(c31.class, "_isTerminated$volatile");
    public static final nv5 u = new nv5("NOT_IN_STACK", (byte) 6);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int k;
    public final int l;
    public final long m;
    public final String n;
    public final jb2 o;
    public final jb2 p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final e55 q;

    public c31(int i, int i2, long j, String str) {
        this.k = i;
        this.l = i2;
        this.m = j;
        this.n = str;
        if (i < 1) {
            lw.e(ps4.i("Core pool size ", i, " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            lw.e(ps4.g(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            lw.e(ps4.i("Max pool size ", i2, " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            lw.h("Idle worker keep alive time ", j, " must be positive");
            throw null;
        }
        this.o = new jb2();
        this.p = new jb2();
        this.q = new e55((i + 1) * 2);
        this.controlState$volatile = ((long) i) << 42;
    }

    public static /* synthetic */ void d(c31 c31Var, Runnable runnable, int i) {
        c31Var.b(runnable, false, (i & 4) == 0);
    }

    public final int a() {
        synchronized (this.q) {
            try {
                if (t.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = s;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.k) {
                    return 0;
                }
                if (i >= this.l) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.q.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                a31 a31Var = new a31(this, i3);
                this.q.c(i3, a31Var);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                a31Var.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, boolean z, boolean z2) {
        j56 n56Var;
        b31 b31Var;
        r56.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof j56) {
            n56Var = (j56) runnable;
            n56Var.k = jNanoTime;
            n56Var.l = z;
        } else {
            n56Var = new n56(runnable, jNanoTime, z);
        }
        boolean z3 = n56Var.l;
        AtomicLongFieldUpdater atomicLongFieldUpdater = s;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        a31 a31Var = threadCurrentThread instanceof a31 ? (a31) threadCurrentThread : null;
        if (a31Var == null || a31Var.r != this) {
            a31Var = null;
        }
        if (a31Var != null && (b31Var = a31Var.m) != b31.o && (n56Var.l || b31Var != b31.l)) {
            a31Var.q = true;
            yx6 yx6Var = a31Var.k;
            if (z2) {
                n56Var = yx6Var.a(n56Var);
            } else {
                yx6Var.getClass();
                j56 j56Var = (j56) mx.a.getAndSetObject(yx6Var, yx6.g, n56Var);
                n56Var = j56Var == null ? null : yx6Var.a(j56Var);
            }
        }
        if (n56Var != null) {
            if (!(n56Var.l ? this.p.a(n56Var) : this.o.a(n56Var))) {
                throw new RejectedExecutionException(ps4.n(new StringBuilder(), this.n, " was terminated"));
            }
        }
        if (z3) {
            if (t() || m(jAddAndGet)) {
                return;
            }
            t();
            return;
        }
        if (t() || m(atomicLongFieldUpdater.get(this))) {
            return;
        }
        t();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i;
        j56 j56VarA;
        if (t.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            a31 a31Var = threadCurrentThread instanceof a31 ? (a31) threadCurrentThread : null;
            if (a31Var == null || a31Var.r != this) {
                a31Var = null;
            }
            synchronized (this.q) {
                i = (int) (s.get(this) & 2097151);
            }
            if (1 <= i) {
                int i2 = 1;
                while (true) {
                    Object objB = this.q.b(i2);
                    objB.getClass();
                    a31 a31Var2 = (a31) objB;
                    if (a31Var2 != a31Var) {
                        while (a31Var2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(a31Var2);
                            a31Var2.join(10000L);
                        }
                        yx6 yx6Var = a31Var2.k;
                        jb2 jb2Var = this.p;
                        yx6Var.getClass();
                        j56 j56Var = (j56) mx.a.getAndSetObject(yx6Var, yx6.g, (Object) null);
                        if (j56Var != null) {
                            jb2Var.a(j56Var);
                        }
                        while (true) {
                            j56 j56VarC = yx6Var.c();
                            if (j56VarC == null) {
                                break;
                            } else {
                                jb2Var.a(j56VarC);
                            }
                        }
                    }
                    if (i2 == i) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            jb2 jb2Var2 = this.p;
            while (true) {
                gi3 gi3Var = (gi3) mx.a.getObjectVolatile(jb2Var2, ei3.b);
                if (gi3Var.b()) {
                    break;
                } else {
                    gt2.p(jb2Var2, gi3Var, gi3Var.c());
                }
            }
            jb2 jb2Var3 = this.o;
            while (true) {
                gi3 gi3Var2 = (gi3) mx.a.getObjectVolatile(jb2Var3, ei3.b);
                if (gi3Var2.b()) {
                    break;
                } else {
                    gt2.p(jb2Var3, gi3Var2, gi3Var2.c());
                }
            }
            while (true) {
                if (a31Var != null) {
                    j56VarA = a31Var.a(true);
                    if (j56VarA == null) {
                        j56VarA = (j56) this.o.c();
                        if (j56VarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    j56VarA = (j56) this.o.c();
                    if (j56VarA == null && (j56VarA = (j56) this.p.c()) == null) {
                        break;
                    }
                }
                try {
                    j56VarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (a31Var != null) {
                a31Var.h(b31.o);
            }
            r.set(this, 0L);
            s.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        d(this, runnable, 6);
    }

    public final void j(a31 a31Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object objC = a31Var.c();
                    while (true) {
                        if (objC == u) {
                            i3 = -1;
                            break;
                        }
                        if (objC == null) {
                            i3 = 0;
                            break;
                        }
                        a31 a31Var2 = (a31) objC;
                        int iB = a31Var2.b();
                        if (iB != 0) {
                            i3 = iB;
                            break;
                        }
                        objC = a31Var2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                long j3 = j2 | ((long) i3);
                c31 c31Var = this;
                if (atomicLongFieldUpdater.compareAndSet(c31Var, j, j3)) {
                    return;
                } else {
                    this = c31Var;
                }
            }
        }
    }

    public final boolean m(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.k;
        if (i < i2) {
            int iA = a();
            if (iA == 1 && i2 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean t() {
        c31 c31Var;
        nv5 nv5Var;
        int iB;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            a31 a31Var = (a31) this.q.b((int) (2097151 & j));
            if (a31Var == null) {
                a31Var = null;
                c31Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object objC = a31Var.c();
                while (true) {
                    nv5Var = u;
                    if (objC == nv5Var) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    a31 a31Var2 = (a31) objC;
                    iB = a31Var2.b();
                    if (iB != 0) {
                        break;
                    }
                    objC = a31Var2.c();
                    atomicLongFieldUpdater = atomicLongFieldUpdater;
                    this = this;
                }
                if (iB >= 0) {
                    c31 c31Var2 = this;
                    boolean zCompareAndSet = atomicLongFieldUpdater.compareAndSet(c31Var2, j, j2 | ((long) iB));
                    c31Var = c31Var2;
                    if (zCompareAndSet) {
                        a31Var.g(nv5Var);
                    }
                    this = c31Var;
                } else {
                    continue;
                }
            }
            if (a31Var == null) {
                return false;
            }
            if (a31.s.compareAndSet(a31Var, -1, 0)) {
                LockSupport.unpark(a31Var);
                return true;
            }
            this = c31Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        e55 e55Var = this.q;
        int iA = e55Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < iA; i6++) {
            a31 a31Var = (a31) e55Var.b(i6);
            if (a31Var != null) {
                yx6 yx6Var = a31Var.k;
                yx6Var.getClass();
                Object objectVolatile = mx.a.getObjectVolatile(yx6Var, yx6.g);
                int iB = yx6Var.b();
                if (objectVolatile != null) {
                    iB++;
                }
                int iOrdinal = a31Var.m.ordinal();
                if (iOrdinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iB);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iOrdinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iB);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iOrdinal == 2) {
                    i3++;
                } else if (iOrdinal == 3) {
                    i4++;
                    if (iB > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iB);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (iOrdinal != 4) {
                        lw.q();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = s.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.n);
        sb4.append('@');
        sb4.append(b91.z(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.k;
        sb4.append(i7);
        sb4.append(", max = ");
        sb4.append(this.l);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.o.b());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.p.b());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
