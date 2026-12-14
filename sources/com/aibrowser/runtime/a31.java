package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class a31 extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(a31.class, "workerCtl$volatile");
    public static final /* synthetic */ long t = mx.a.objectFieldOffset(a31.class.getDeclaredField("workerCtl$volatile"));
    private volatile int indexInArray;
    public final yx6 k;
    public final m15 l;
    public b31 m;
    public long n;
    private volatile Object nextParkedWorker;
    public long o;
    public int p;
    public boolean q;
    public final /* synthetic */ c31 r;
    private volatile /* synthetic */ int workerCtl$volatile;

    public a31(c31 c31Var, int i) {
        this.r = c31Var;
        setDaemon(true);
        setContextClassLoader(c31.class.getClassLoader());
        this.k = new yx6();
        this.l = new m15();
        this.m = b31.n;
        this.nextParkedWorker = c31.u;
        int iNanoTime = (int) System.nanoTime();
        this.p = iNanoTime == 0 ? 42 : iNanoTime;
        f(i);
    }

    public final j56 a(boolean z) {
        j56 j56VarE;
        j56 j56VarE2;
        long j;
        b31 b31Var = this.m;
        c31 c31Var = this.r;
        j56 j56Var = null;
        yx6 yx6Var = this.k;
        b31 b31Var2 = b31.k;
        if (b31Var != b31Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = c31.s;
            do {
                j = atomicLongFieldUpdater.get(c31Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    yx6Var.getClass();
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = yx6.b;
                        Unsafe unsafe = mx.a;
                        j56 j56Var2 = (j56) unsafe.getObjectVolatile(yx6Var, yx6.g);
                        if (j56Var2 == null || !j56Var2.l) {
                            int intVolatile = unsafe.getIntVolatile(yx6Var, yx6.f);
                            int intVolatile2 = unsafe.getIntVolatile(yx6Var, yx6.h);
                            while (intVolatile != intVolatile2 && mx.a.getIntVolatile(yx6Var, yx6.e) != 0) {
                                intVolatile2--;
                                j56 j56VarD = yx6Var.d(intVolatile2, true);
                                if (j56VarD != null) {
                                    j56Var = j56VarD;
                                    break;
                                }
                            }
                            break;
                        }
                        if (gt2.u(yx6Var, j56Var2)) {
                            j56Var = j56Var2;
                            break;
                        }
                    }
                    if (j56Var != null) {
                        return j56Var;
                    }
                    j56 j56Var3 = (j56) c31Var.p.c();
                    return j56Var3 == null ? i(1) : j56Var3;
                }
            } while (!c31.s.compareAndSet(c31Var, j, j - 4398046511104L));
            this.m = b31Var2;
        }
        if (z) {
            boolean z2 = d(c31Var.k * 2) == 0;
            if (z2 && (j56VarE2 = e()) != null) {
                return j56VarE2;
            }
            yx6Var.getClass();
            j56 j56VarC = (j56) mx.a.getAndSetObject(yx6Var, yx6.g, (Object) null);
            if (j56VarC == null) {
                j56VarC = yx6Var.c();
            }
            if (j56VarC != null) {
                return j56VarC;
            }
            if (!z2 && (j56VarE = e()) != null) {
                return j56VarE;
            }
        } else {
            j56 j56VarE3 = e();
            if (j56VarE3 != null) {
                return j56VarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.p;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.p = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final j56 e() {
        int iD = d(2);
        c31 c31Var = this.r;
        jb2 jb2Var = c31Var.p;
        jb2 jb2Var2 = c31Var.o;
        if (iD == 0) {
            j56 j56Var = (j56) jb2Var2.c();
            return j56Var != null ? j56Var : (j56) jb2Var.c();
        }
        j56 j56Var2 = (j56) jb2Var.c();
        return j56Var2 != null ? j56Var2 : (j56) jb2Var2.c();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.r.n);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(b31 b31Var) {
        b31 b31Var2 = this.m;
        boolean z = b31Var2 == b31.k;
        if (z) {
            c31.s.addAndGet(this.r, 4398046511104L);
        }
        if (b31Var2 != b31Var) {
            this.m = b31Var;
        }
        return z;
    }

    public final j56 i(int i) {
        int i2;
        long j;
        j56 j56VarC;
        long j2;
        long j3;
        Unsafe unsafe;
        AtomicLongFieldUpdater atomicLongFieldUpdater = c31.s;
        c31 c31Var = this.r;
        int i3 = (int) (atomicLongFieldUpdater.get(c31Var) & 2097151);
        j56 j56Var = null;
        if (i3 < 2) {
            return null;
        }
        int iD = d(i3);
        int i4 = 0;
        long jMin = Long.MAX_VALUE;
        while (i4 < i3) {
            iD++;
            if (iD > i3) {
                iD = 1;
            }
            a31 a31Var = (a31) c31Var.q.b(iD);
            if (a31Var == null || a31Var == this) {
                i2 = i3;
            } else {
                yx6 yx6Var = a31Var.k;
                yx6Var.getClass();
                if (i != 3) {
                    boolean z = i == 1;
                    Unsafe unsafe2 = mx.a;
                    j = 0;
                    int intVolatile = unsafe2.getIntVolatile(yx6Var, yx6.f);
                    int intVolatile2 = unsafe2.getIntVolatile(yx6Var, yx6.h);
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i3;
                                if (mx.a.getIntVolatile(yx6Var, yx6.e) == 0) {
                                }
                            } else {
                                i2 = i3;
                            }
                            int i5 = intVolatile + 1;
                            j56 j56VarD = yx6Var.d(intVolatile, z);
                            if (j56VarD != null) {
                                j56VarC = j56VarD;
                                break;
                            }
                            intVolatile = i5;
                            i3 = i2;
                        } else {
                            i2 = i3;
                        }
                        j56VarC = j56Var;
                        break;
                    }
                } else {
                    j56VarC = yx6Var.c();
                    i2 = i3;
                    j = 0;
                }
                m15 m15Var = this.l;
                if (j56VarC == null) {
                    j2 = -1;
                    long j4 = yx6.g;
                    while (true) {
                        j56 j56Var2 = (j56) mx.a.getObjectVolatile(yx6Var, j4);
                        if (j56Var2 != null) {
                            if (((j56Var2.l ? 1 : 2) & i) != 0) {
                                r56.f.getClass();
                                yx6 yx6Var2 = yx6Var;
                                long jNanoTime = System.nanoTime() - j56Var2.k;
                                long j5 = r56.b;
                                if (jNanoTime < j5) {
                                    j3 = j5 - jNanoTime;
                                    break;
                                }
                                do {
                                    unsafe = mx.a;
                                    if (unsafe.compareAndSwapObject(yx6Var2, yx6.g, j56Var2, (Object) null)) {
                                        m15Var.k = j56Var2;
                                        j3 = -1;
                                        break;
                                    }
                                } while (unsafe.getObjectVolatile(yx6Var2, j4) == j56Var2);
                                yx6Var = yx6Var2;
                            }
                        }
                        j3 = -2;
                        break;
                    }
                } else {
                    m15Var.k = j56VarC;
                    j3 = -1;
                    j2 = -1;
                }
                if (j3 == j2) {
                    j56 j56Var3 = (j56) m15Var.k;
                    m15Var.k = null;
                    return j56Var3;
                }
                if (j3 > j) {
                    jMin = Math.min(jMin, j3);
                }
            }
            i4++;
            i3 = i2;
            j56Var = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.o = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (c31.t.get(this.r) != 1) {
                    b31 b31Var = this.m;
                    b31 b31Var2 = b31.o;
                    if (b31Var == b31Var2) {
                        break loop0;
                    }
                    j56 j56VarA = a(this.q);
                    if (j56VarA != null) {
                        this.o = 0L;
                        c31 c31Var = this.r;
                        this.n = 0L;
                        if (this.m == b31.m) {
                            this.m = b31.l;
                        }
                        if (!j56VarA.l) {
                            try {
                                j56VarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (h(b31.l) && !c31Var.t() && !c31Var.m(c31.s.get(c31Var))) {
                            c31Var.t();
                        }
                        try {
                            j56VarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        c31.s.addAndGet(c31Var, -2097152L);
                        if (this.m == b31Var2) {
                            break;
                        }
                        this.m = b31.n;
                        break;
                    }
                    this.q = false;
                    if (this.o == 0) {
                        Object obj = this.nextParkedWorker;
                        nv5 nv5Var = c31.u;
                        if (obj != nv5Var) {
                            int i = -1;
                            mx.a.putIntVolatile(this, t, -1);
                            while (this.nextParkedWorker != c31.u) {
                                Unsafe unsafe = mx.a;
                                long j = t;
                                if (unsafe.getIntVolatile(this, j) != i) {
                                    break;
                                }
                                c31 c31Var2 = this.r;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c31.t;
                                if (atomicIntegerFieldUpdater.get(c31Var2) == 1) {
                                    break;
                                }
                                b31 b31Var3 = this.m;
                                b31 b31Var4 = b31.o;
                                if (b31Var3 == b31Var4) {
                                    break;
                                }
                                h(b31.m);
                                Thread.interrupted();
                                if (this.n == 0) {
                                    this.n = System.nanoTime() + this.r.m;
                                }
                                LockSupport.parkNanos(this.r.m);
                                if (System.nanoTime() - this.n >= 0) {
                                    this.n = 0L;
                                    c31 c31Var3 = this.r;
                                    synchronized (c31Var3.q) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater.get(c31Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = c31.s;
                                                if (((int) (atomicLongFieldUpdater.get(c31Var3) & 2097151)) > c31Var3.k && unsafe.compareAndSwapInt(this, j, -1, 1)) {
                                                    int i2 = this.indexInArray;
                                                    f(0);
                                                    c31Var3.j(this, i2, 0);
                                                    int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(c31Var3) & 2097151);
                                                    if (andDecrement != i2) {
                                                        Object objB = c31Var3.q.b(andDecrement);
                                                        objB.getClass();
                                                        a31 a31Var = (a31) objB;
                                                        c31Var3.q.c(i2, a31Var);
                                                        a31Var.f(i2);
                                                        c31Var3.j(a31Var, andDecrement, i2);
                                                    }
                                                    c31Var3.q.c(andDecrement, null);
                                                    this.m = b31Var4;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                                i = -1;
                            }
                        } else {
                            c31 c31Var4 = this.r;
                            AtomicLongFieldUpdater atomicLongFieldUpdater2 = c31.r;
                            if (this.nextParkedWorker == nv5Var) {
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(c31Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = c31Var4.q.b((int) (j2 & 2097151));
                                    c31 c31Var5 = c31Var4;
                                    AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
                                    if (atomicLongFieldUpdater3.compareAndSet(c31Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    }
                                    atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
                                    c31Var4 = c31Var5;
                                }
                            }
                        }
                    } else {
                        if (z) {
                            h(b31.m);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.o);
                            this.o = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        h(b31.o);
    }
}
