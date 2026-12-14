package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class rd0 implements en0 {
    public static final /* synthetic */ long A;
    public static final /* synthetic */ long B;
    public static final /* synthetic */ AtomicLongFieldUpdater l = AtomicLongFieldUpdater.newUpdater(rd0.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater m;
    public static final /* synthetic */ AtomicLongFieldUpdater n;
    public static final /* synthetic */ AtomicLongFieldUpdater o;
    public static final /* synthetic */ AtomicReferenceFieldUpdater p;
    public static final /* synthetic */ AtomicReferenceFieldUpdater q;
    public static final /* synthetic */ AtomicReferenceFieldUpdater r;
    public static final /* synthetic */ AtomicReferenceFieldUpdater s;
    public static final /* synthetic */ long t;
    public static final /* synthetic */ long u;
    public static final /* synthetic */ long v;
    public static final /* synthetic */ long w;
    public static final /* synthetic */ long x;
    public static final /* synthetic */ long y;
    public static final /* synthetic */ long z;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int k;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = mx.a;
        B = unsafe.objectFieldOffset(rd0.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        m = AtomicLongFieldUpdater.newUpdater(rd0.class, "receivers$volatile");
        z = unsafe.objectFieldOffset(rd0.class.getDeclaredField("receivers$volatile"));
        n = AtomicLongFieldUpdater.newUpdater(rd0.class, "bufferEnd$volatile");
        u = unsafe.objectFieldOffset(rd0.class.getDeclaredField("bufferEnd$volatile"));
        o = AtomicLongFieldUpdater.newUpdater(rd0.class, "completedExpandBuffersAndPauseFlag$volatile");
        x = unsafe.objectFieldOffset(rd0.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        p = AtomicReferenceFieldUpdater.newUpdater(rd0.class, Object.class, "sendSegment$volatile");
        A = unsafe.objectFieldOffset(rd0.class.getDeclaredField("sendSegment$volatile"));
        q = AtomicReferenceFieldUpdater.newUpdater(rd0.class, Object.class, "receiveSegment$volatile");
        y = unsafe.objectFieldOffset(rd0.class.getDeclaredField("receiveSegment$volatile"));
        r = AtomicReferenceFieldUpdater.newUpdater(rd0.class, Object.class, "bufferEndSegment$volatile");
        v = unsafe.objectFieldOffset(rd0.class.getDeclaredField("bufferEndSegment$volatile"));
        t = unsafe.objectFieldOffset(rd0.class.getDeclaredField("_closeCause$volatile"));
        s = AtomicReferenceFieldUpdater.newUpdater(rd0.class, Object.class, "closeHandler$volatile");
        w = unsafe.objectFieldOffset(rd0.class.getDeclaredField("closeHandler$volatile"));
    }

    public rd0(int i) {
        this.k = i;
        if (i < 0) {
            lw.e(ps4.i("Invalid channel capacity: ", i, ", should be >=0"));
            throw null;
        }
        sn0 sn0Var = td0.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = p();
        sn0 sn0Var2 = new sn0(0L, null, this, 3);
        this.sendSegment$volatile = sn0Var2;
        this.receiveSegment$volatile = sn0Var2;
        if (B()) {
            sn0Var2 = td0.a;
            sn0Var2.getClass();
        }
        this.bufferEndSegment$volatile = sn0Var2;
        this._closeCause$volatile = td0.s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static Object F(rd0 rd0Var, h11 h11Var) {
        pd0 pd0Var;
        sn0 sn0Var;
        if (h11Var instanceof pd0) {
            pd0Var = (pd0) h11Var;
            int i = pd0Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                pd0Var.m = i - Integer.MIN_VALUE;
            } else {
                pd0Var = new pd0(rd0Var, h11Var);
            }
        } else {
            pd0Var = new pd0(rd0Var, h11Var);
        }
        pd0 pd0Var2 = pd0Var;
        Object obj = pd0Var2.k;
        int i2 = pd0Var2.m;
        if (i2 != 0) {
            if (i2 == 1) {
                et2.M(obj);
                return ((rn0) obj).a;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        sn0 sn0Var2 = (sn0) mx.a.getObjectVolatile(rd0Var, y);
        while (!rd0Var.y()) {
            long andIncrement = m.getAndIncrement(rd0Var);
            long j = td0.b;
            long j2 = andIncrement / j;
            int i3 = (int) (andIncrement % j);
            if (sn0Var2.n != j2) {
                sn0 sn0VarN = rd0Var.n(j2, sn0Var2);
                if (sn0VarN == null) {
                    continue;
                } else {
                    sn0Var = sn0VarN;
                }
            } else {
                sn0Var = sn0Var2;
            }
            rd0 rd0Var2 = rd0Var;
            Object objK = rd0Var2.K(sn0Var, i3, andIncrement, null);
            if (objK == td0.m) {
                lw.r("unexpected");
                return null;
            }
            if (objK != td0.o) {
                if (objK != td0.n) {
                    sn0Var.a();
                    return objK;
                }
                pd0Var2.m = 1;
                Object objG = rd0Var2.G(sn0Var, i3, andIncrement, pd0Var2);
                e31 e31Var = e31.k;
                return objG == e31Var ? e31Var : objG;
            }
            if (andIncrement < rd0Var2.u()) {
                sn0Var.a();
            }
            rd0Var = rd0Var2;
            sn0Var2 = sn0Var;
        }
        return new pn0(rd0Var.q());
    }

    public boolean A() {
        return false;
    }

    public final boolean B() {
        long jP = p();
        return jP == 0 || jP == Long.MAX_VALUE;
    }

    public final void C(long j, sn0 sn0Var) {
        sn0 sn0Var2;
        sn0 sn0Var3;
        while (sn0Var.n < j && (sn0Var3 = (sn0) sn0Var.c()) != null) {
            sn0Var = sn0Var3;
        }
        while (true) {
            if (!sn0Var.d() || (sn0Var2 = (sn0) sn0Var.c()) == null) {
                while (true) {
                    yj5 yj5Var = (yj5) mx.a.getObjectVolatile(this, v);
                    if (yj5Var.n >= sn0Var.n) {
                        return;
                    }
                    if (!sn0Var.j()) {
                        break;
                    }
                    if (l8.q(this, yj5Var, sn0Var)) {
                        if (yj5Var.f()) {
                            yj5Var.e();
                            return;
                        }
                        return;
                    } else if (sn0Var.f()) {
                        sn0Var.e();
                    }
                }
            } else {
                sn0Var = sn0Var2;
            }
        }
    }

    public final Object D(g11 g11Var, Object obj) throws ni1 {
        jl0 jl0Var = new jl0(1, vp2.n(g11Var));
        jl0Var.t();
        jl0Var.resumeWith(new a65(t()));
        Object objP = jl0Var.p();
        return objP == e31.k ? objP : nm6.a;
    }

    public final void E(Object obj, jl0 jl0Var) throws ni1 {
        jl0Var.resumeWith(new a65(t()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(sn0 sn0Var, int i, long j, h11 h11Var) {
        qd0 qd0Var;
        rn0 rn0Var;
        sn0 sn0Var2;
        if (h11Var instanceof qd0) {
            qd0Var = (qd0) h11Var;
            int i2 = qd0Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qd0Var.m = i2 - Integer.MIN_VALUE;
            } else {
                qd0Var = new qd0(this, h11Var);
            }
        } else {
            qd0Var = new qd0(this, h11Var);
        }
        Object objP = qd0Var.k;
        int i3 = qd0Var.m;
        if (i3 == 0) {
            et2.M(objP);
            qd0Var.m = 1;
            jl0 jl0VarF0 = pj6.f0(vp2.n(qd0Var));
            try {
                m05 m05Var = new m05(jl0VarF0);
                Object objK = K(sn0Var, i, j, m05Var);
                if (objK != td0.m) {
                    if (objK == td0.o) {
                        if (j < u()) {
                            sn0Var.a();
                        }
                        sn0 sn0Var3 = (sn0) mx.a.getObjectVolatile(this, y);
                        while (true) {
                            if (y()) {
                                jl0VarF0.resumeWith(new rn0(new pn0(q())));
                                break;
                            }
                            long andIncrement = m.getAndIncrement(this);
                            long j2 = td0.b;
                            long j3 = andIncrement / j2;
                            int i4 = (int) (andIncrement % j2);
                            if (sn0Var3.n != j3) {
                                sn0 sn0VarN = n(j3, sn0Var3);
                                if (sn0VarN != null) {
                                    sn0Var2 = sn0VarN;
                                }
                            } else {
                                sn0Var2 = sn0Var3;
                            }
                            Object objK2 = K(sn0Var2, i4, andIncrement, m05Var);
                            sn0 sn0Var4 = sn0Var2;
                            if (objK2 == td0.m) {
                                m05Var.a(sn0Var4, i4);
                                break;
                            }
                            if (objK2 == td0.o) {
                                if (andIncrement < u()) {
                                    sn0Var4.a();
                                }
                                sn0Var3 = sn0Var4;
                            } else {
                                if (objK2 == td0.n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                sn0Var4.a();
                                rn0Var = new rn0(objK2);
                            }
                        }
                    } else {
                        sn0Var.a();
                        rn0Var = new rn0(objK);
                    }
                    jl0VarF0.g(rn0Var, null);
                    break;
                }
                m05Var.a(sn0Var, i);
                objP = jl0VarF0.p();
                e31 e31Var = e31.k;
                if (objP == e31Var) {
                    return e31Var;
                }
            } catch (Throwable th) {
                jl0VarF0.A();
                throw th;
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objP);
        }
        return ((rn0) objP).a;
    }

    public final void H(ut6 ut6Var, boolean z2) throws ni1 {
        if (ut6Var instanceof il0) {
            ((g11) ut6Var).resumeWith(new a65(z2 ? r() : t()));
            return;
        }
        if (ut6Var instanceof m05) {
            ((m05) ut6Var).k.resumeWith(new rn0(new pn0(q())));
            return;
        }
        if (!(ut6Var instanceof md0)) {
            if (ut6Var instanceof fk5) {
                ((ek5) ((fk5) ut6Var)).g(this, td0.l);
                return;
            } else {
                lw.i("Unexpected waiter: ", ut6Var);
                return;
            }
        }
        md0 md0Var = (md0) ut6Var;
        jl0 jl0Var = md0Var.l;
        jl0Var.getClass();
        md0Var.l = null;
        md0Var.k = td0.l;
        Throwable thQ = md0Var.m.q();
        if (thQ == null) {
            jl0Var.resumeWith(Boolean.FALSE);
        } else {
            jl0Var.resumeWith(new a65(thQ));
        }
    }

    public final boolean I(Object obj, Object obj2) throws ni1 {
        if (obj instanceof fk5) {
            return ((ek5) ((fk5) obj)).g(this, obj2);
        }
        if (obj instanceof m05) {
            jl0 jl0Var = ((m05) obj).k;
            rn0 rn0Var = new rn0(obj2);
            sn0 sn0Var = td0.a;
            nv5 nv5VarK = jl0Var.k(rn0Var, null);
            if (nv5VarK == null) {
                return false;
            }
            jl0Var.r(nv5VarK);
            return true;
        }
        if (!(obj instanceof md0)) {
            if (!(obj instanceof il0)) {
                lw.i("Unexpected receiver type: ", obj);
                return false;
            }
            il0 il0Var = (il0) obj;
            sn0 sn0Var2 = td0.a;
            nv5 nv5VarK2 = il0Var.k(obj2, null);
            if (nv5VarK2 == null) {
                return false;
            }
            il0Var.r(nv5VarK2);
            return true;
        }
        md0 md0Var = (md0) obj;
        jl0 jl0Var2 = md0Var.l;
        jl0Var2.getClass();
        md0Var.l = null;
        md0Var.k = obj2;
        Boolean bool = Boolean.TRUE;
        md0Var.m.getClass();
        sn0 sn0Var3 = td0.a;
        nv5 nv5VarK3 = jl0Var2.k(bool, null);
        if (nv5VarK3 == null) {
            return false;
        }
        jl0Var2.r(nv5VarK3);
        return true;
    }

    public final boolean J(Object obj, sn0 sn0Var, int i) {
        if (obj instanceof il0) {
            il0 il0Var = (il0) obj;
            sn0 sn0Var2 = td0.a;
            nv5 nv5VarK = il0Var.k(nm6.a, null);
            if (nv5VarK == null) {
                return false;
            }
            il0Var.r(nv5VarK);
            return true;
        }
        if (!(obj instanceof fk5)) {
            lw.i("Unexpected waiter: ", obj);
            return false;
        }
        ei6 ei6VarH = ((ek5) obj).h(this);
        if (ei6VarH == ei6.l) {
            sn0Var.n(i, null);
        }
        return ei6VarH == ei6.k;
    }

    public final Object K(sn0 sn0Var, int i, long j, Object obj) {
        Object objL = sn0Var.l(i);
        AtomicReferenceArray atomicReferenceArray = sn0Var.r;
        long j2 = B;
        if (objL == null) {
            if (j >= (mx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                if (obj == null) {
                    return td0.n;
                }
                if (sn0Var.k(i, objL, obj)) {
                    m();
                    return td0.m;
                }
            }
        } else if (objL == td0.d && sn0Var.k(i, objL, td0.i)) {
            m();
            Object obj2 = atomicReferenceArray.get(i * 2);
            sn0Var.n(i, null);
            return obj2;
        }
        while (true) {
            Object objL2 = sn0Var.l(i);
            if (objL2 == null || objL2 == td0.e) {
                if (j < (mx.a.getLongVolatile(this, j2) & 1152921504606846975L)) {
                    if (sn0Var.k(i, objL2, td0.h)) {
                        m();
                        return td0.o;
                    }
                } else {
                    if (obj == null) {
                        return td0.n;
                    }
                    if (sn0Var.k(i, objL2, obj)) {
                        m();
                        return td0.m;
                    }
                }
            } else if (objL2 != td0.d) {
                nv5 nv5Var = td0.j;
                if (objL2 == nv5Var) {
                    return td0.o;
                }
                if (objL2 == td0.h) {
                    return td0.o;
                }
                if (objL2 == td0.l) {
                    m();
                    return td0.o;
                }
                if (objL2 != td0.g && sn0Var.k(i, objL2, td0.f)) {
                    boolean z2 = objL2 instanceof vt6;
                    if (z2) {
                        objL2 = ((vt6) objL2).a;
                    }
                    if (J(objL2, sn0Var, i)) {
                        sn0Var.o(i, td0.i);
                        m();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        sn0Var.n(i, null);
                        return obj3;
                    }
                    sn0Var.o(i, nv5Var);
                    sn0Var.i();
                    if (z2) {
                        m();
                    }
                    return td0.o;
                }
            } else if (sn0Var.k(i, objL2, td0.i)) {
                m();
                Object obj4 = atomicReferenceArray.get(i * 2);
                sn0Var.n(i, null);
                return obj4;
            }
        }
    }

    public final int L(sn0 sn0Var, int i, Object obj, long j, Object obj2, boolean z2) {
        sn0Var.n(i, obj);
        if (z2) {
            return M(sn0Var, i, obj, j, obj2, z2);
        }
        Object objL = sn0Var.l(i);
        if (objL == null) {
            if (b(j)) {
                if (sn0Var.k(i, null, td0.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (sn0Var.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof ut6) {
            sn0Var.n(i, null);
            if (I(objL, obj)) {
                sn0Var.o(i, td0.i);
                return 0;
            }
            nv5 nv5Var = td0.k;
            if (sn0Var.r.getAndSet((i * 2) + 1, nv5Var) == nv5Var) {
                return 5;
            }
            sn0Var.m(i, true);
            return 5;
        }
        return M(sn0Var, i, obj, j, obj2, z2);
    }

    public final int M(sn0 sn0Var, int i, Object obj, long j, Object obj2, boolean z2) {
        while (true) {
            Object objL = sn0Var.l(i);
            if (objL == null) {
                if (!b(j) || z2) {
                    if (z2) {
                        if (sn0Var.k(i, null, td0.j)) {
                            sn0Var.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (sn0Var.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (sn0Var.k(i, null, td0.d)) {
                    break;
                }
            } else {
                if (objL != td0.e) {
                    nv5 nv5Var = td0.k;
                    if (objL == nv5Var) {
                        sn0Var.n(i, null);
                        return 5;
                    }
                    if (objL == td0.h) {
                        sn0Var.n(i, null);
                        return 5;
                    }
                    if (objL == td0.l) {
                        sn0Var.n(i, null);
                        z();
                        return 4;
                    }
                    sn0Var.n(i, null);
                    if (objL instanceof vt6) {
                        objL = ((vt6) objL).a;
                    }
                    if (I(objL, obj)) {
                        sn0Var.o(i, td0.i);
                        return 0;
                    }
                    if (sn0Var.r.getAndSet((i * 2) + 1, nv5Var) != nv5Var) {
                        sn0Var.m(i, true);
                    }
                    return 5;
                }
                if (sn0Var.k(i, objL, td0.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void N(long j) {
        rd0 rd0Var = this;
        if (rd0Var.B()) {
            return;
        }
        while (rd0Var.p() <= j) {
            rd0Var = this;
        }
        int i = td0.c;
        int i2 = 0;
        while (true) {
            long j2 = x;
            if (i2 < i) {
                long jP = rd0Var.p();
                if (jP == (mx.a.getLongVolatile(rd0Var, j2) & 4611686018427387903L) && jP == rd0Var.p()) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    Unsafe unsafe = mx.a;
                    long longVolatile = unsafe.getLongVolatile(rd0Var, j2);
                    if (unsafe.compareAndSwapLong(rd0Var, x, longVolatile, 4611686018427387904L + (longVolatile & 4611686018427387903L))) {
                        break;
                    } else {
                        rd0Var = this;
                    }
                }
                while (true) {
                    long jP2 = rd0Var.p();
                    Unsafe unsafe2 = mx.a;
                    long longVolatile2 = unsafe2.getLongVolatile(rd0Var, j2);
                    long j3 = longVolatile2 & 4611686018427387903L;
                    boolean z2 = (longVolatile2 & 4611686018427387904L) != 0;
                    if (jP2 == j3 && jP2 == rd0Var.p()) {
                        break;
                    }
                    if (z2) {
                        rd0Var = this;
                    } else {
                        rd0Var = this;
                        unsafe2.compareAndSwapLong(rd0Var, x, longVolatile2, j3 + 4611686018427387904L);
                    }
                }
                while (true) {
                    Unsafe unsafe3 = mx.a;
                    long longVolatile3 = unsafe3.getLongVolatile(rd0Var, j2);
                    if (unsafe3.compareAndSwapLong(rd0Var, x, longVolatile3, longVolatile3 & 4611686018427387903L)) {
                        return;
                    } else {
                        rd0Var = this;
                    }
                }
            }
        }
    }

    @Override // com.aibrowser.runtime.en0
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        g(cancellationException, true);
    }

    public final boolean b(long j) {
        return j < p() || j < s() + ((long) this.k);
    }

    @Override // com.aibrowser.runtime.en0
    public final Object c(g11 g11Var) throws Throwable {
        sn0 sn0Var;
        Throwable th;
        sn0 sn0Var2;
        Unsafe unsafe = mx.a;
        long j = y;
        sn0 sn0Var3 = (sn0) unsafe.getObjectVolatile(this, j);
        while (!this.y()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = m;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = td0.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (sn0Var3.n != j3) {
                sn0 sn0VarN = this.n(j3, sn0Var3);
                if (sn0VarN == null) {
                    continue;
                } else {
                    sn0Var = sn0VarN;
                }
            } else {
                sn0Var = sn0Var3;
            }
            rd0 rd0Var = this;
            Object objK = rd0Var.K(sn0Var, i, andIncrement, null);
            nv5 nv5Var = td0.m;
            if (objK == nv5Var) {
                lw.r("unexpected");
                return null;
            }
            nv5 nv5Var2 = td0.o;
            if (objK == nv5Var2) {
                if (andIncrement < rd0Var.u()) {
                    sn0Var.a();
                }
                this = rd0Var;
                sn0Var3 = sn0Var;
            } else {
                if (objK != td0.n) {
                    sn0Var.a();
                    return objK;
                }
                jl0 jl0VarF0 = pj6.f0(vp2.n(g11Var));
                try {
                    Object objK2 = rd0Var.K(sn0Var, i, andIncrement, jl0VarF0);
                    if (objK2 != nv5Var) {
                        if (objK2 == nv5Var2) {
                            if (andIncrement < rd0Var.u()) {
                                sn0Var.a();
                            }
                            sn0 sn0Var4 = (sn0) mx.a.getObjectVolatile(rd0Var, j);
                            while (true) {
                                if (rd0Var.y()) {
                                    jl0VarF0.resumeWith(new a65(rd0Var.r()));
                                    break;
                                }
                                jl0 jl0Var = jl0VarF0;
                                try {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(rd0Var);
                                    long j4 = td0.b;
                                    long j5 = andIncrement2 / j4;
                                    int i2 = (int) (andIncrement2 % j4);
                                    if (sn0Var4.n != j5) {
                                        try {
                                            sn0 sn0VarN2 = rd0Var.n(j5, sn0Var4);
                                            if (sn0VarN2 == null) {
                                                jl0VarF0 = jl0Var;
                                            } else {
                                                sn0Var2 = sn0VarN2;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            jl0VarF0 = jl0Var;
                                            jl0VarF0.A();
                                            throw th;
                                        }
                                    } else {
                                        sn0Var2 = sn0Var4;
                                    }
                                    rd0 rd0Var2 = rd0Var;
                                    objK2 = rd0Var2.K(sn0Var2, i2, andIncrement2, jl0Var);
                                    rd0Var = rd0Var2;
                                    sn0 sn0Var5 = sn0Var2;
                                    jl0VarF0 = jl0Var;
                                    if (objK2 == td0.m) {
                                        jl0VarF0.a(sn0Var5, i2);
                                        break;
                                    }
                                    if (objK2 == td0.o) {
                                        if (andIncrement2 < rd0Var.u()) {
                                            sn0Var5.a();
                                        }
                                        sn0Var4 = sn0Var5;
                                    } else {
                                        if (objK2 == td0.n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        sn0Var5.a();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    jl0VarF0 = jl0Var;
                                    th = th;
                                    jl0VarF0.A();
                                    throw th;
                                }
                            }
                        } else {
                            sn0Var.a();
                        }
                        jl0VarF0.g(objK2, null);
                        break;
                    }
                    jl0VarF0.a(sn0Var, i);
                    return jl0VarF0.p();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        }
        Throwable thR = this.r();
        int i3 = tx5.a;
        throw thR;
    }

    public final boolean d(Throwable th) {
        return g(th, false);
    }

    @Override // com.aibrowser.runtime.en0
    public final d14 e() {
        pj6.S(3, nd0.r);
        pj6.S(3, od0.r);
        return new d14(this, (ld0) null);
    }

    @Override // com.aibrowser.runtime.en0
    public final Object f() {
        sn0 sn0Var;
        Unsafe unsafe = mx.a;
        long longVolatile = unsafe.getLongVolatile(this, z);
        long longVolatile2 = unsafe.getLongVolatile(this, B);
        if (x(longVolatile2, true)) {
            return new pn0(q());
        }
        long j = longVolatile2 & 1152921504606846975L;
        qn0 qn0Var = rn0.b;
        if (longVolatile >= j) {
            return qn0Var;
        }
        Object obj = td0.k;
        sn0 sn0Var2 = (sn0) unsafe.getObjectVolatile(this, y);
        while (!this.y()) {
            long andIncrement = m.getAndIncrement(this);
            long j2 = td0.b;
            long j3 = andIncrement / j2;
            int i = (int) (andIncrement % j2);
            if (sn0Var2.n != j3) {
                sn0 sn0VarN = this.n(j3, sn0Var2);
                if (sn0VarN == null) {
                    continue;
                } else {
                    sn0Var = sn0VarN;
                }
            } else {
                sn0Var = sn0Var2;
            }
            rd0 rd0Var = this;
            Object objK = rd0Var.K(sn0Var, i, andIncrement, obj);
            sn0Var2 = sn0Var;
            if (objK == td0.m) {
                ut6 ut6Var = obj instanceof ut6 ? (ut6) obj : null;
                if (ut6Var != null) {
                    ut6Var.a(sn0Var2, i);
                }
                rd0Var.N(andIncrement);
                sn0Var2.i();
                return qn0Var;
            }
            if (objK != td0.o) {
                if (objK != td0.n) {
                    sn0Var2.a();
                    return objK;
                }
                lw.r("unexpected");
                return null;
            }
            if (andIncrement < rd0Var.u()) {
                sn0Var2.a();
            }
            this = rd0Var;
        }
        return new pn0(this.q());
    }

    public final boolean g(Throwable th, boolean z2) {
        boolean z3;
        Unsafe unsafe;
        long j;
        long longVolatile;
        long j2;
        Object objectVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        long j3;
        long longVolatile2;
        Unsafe unsafe4;
        long j4;
        long longVolatile3;
        if (z2) {
            do {
                unsafe4 = mx.a;
                j4 = B;
                longVolatile3 = unsafe4.getLongVolatile(this, j4);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                sn0 sn0Var = td0.a;
            } while (!unsafe4.compareAndSwapLong(this, j4, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        nv5 nv5Var = td0.s;
        while (true) {
            Unsafe unsafe5 = mx.a;
            long j5 = t;
            if (unsafe5.compareAndSwapObject(this, j5, nv5Var, th)) {
                z3 = true;
                break;
            }
            if (unsafe5.getObjectVolatile(this, j5) != nv5Var) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                unsafe3 = mx.a;
                j3 = B;
                longVolatile2 = unsafe3.getLongVolatile(this, j3);
            } while (!unsafe3.compareAndSwapLong(this, j3, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe = mx.a;
                j = B;
                longVolatile = unsafe.getLongVolatile(this, j);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j2 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe.compareAndSwapLong(this, j, longVolatile, j2));
        }
        z();
        if (z3) {
            loop3: while (true) {
                Unsafe unsafe6 = mx.a;
                long j6 = w;
                objectVolatile = unsafe6.getObjectVolatile(this, j6);
                nv5 nv5Var2 = objectVolatile == null ? td0.q : td0.r;
                do {
                    unsafe2 = mx.a;
                    if (unsafe2.compareAndSwapObject(this, w, objectVolatile, nv5Var2)) {
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j6) == objectVolatile);
            }
            if (objectVolatile != null) {
                pj6.S(1, objectVolatile);
                ((k82) objectVolatile).A(q());
                return z3;
            }
        }
        return z3;
    }

    @Override // com.aibrowser.runtime.en0
    public final Object h(lt0 lt0Var) {
        return F(this, lt0Var);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0162  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165 A[RETURN] */
    @Override // com.aibrowser.runtime.dn5
    public Object i(g11 g11Var, Object obj) throws ni1 {
        nm6 nm6Var;
        Object objP;
        e31 e31Var;
        int i;
        rd0 rd0Var = this;
        Unsafe unsafe = mx.a;
        long j = A;
        sn0 sn0Var = (sn0) unsafe.getObjectVolatile(rd0Var, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = l;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(rd0Var);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zX = rd0Var.x(andIncrement, false);
            int i2 = td0.b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = sn0Var.n;
            e31 e31Var2 = e31.k;
            nm6Var = nm6.a;
            if (j5 != j4) {
                sn0 sn0VarO = rd0Var.o(j4, sn0Var);
                if (sn0VarO != null) {
                    sn0Var = sn0VarO;
                } else if (zX) {
                    Object objD = D(g11Var, obj);
                    if (objD == e31Var2) {
                        return objD;
                    }
                }
            }
            int iL = rd0Var.L(sn0Var, i3, obj, j2, null, zX);
            if (iL == 0) {
                sn0Var.a();
                return nm6Var;
            }
            if (iL != 1) {
                if (iL == 2) {
                    if (!zX) {
                        break;
                    }
                    sn0Var.i();
                    Object objD2 = D(g11Var, obj);
                    if (objD2 == e31Var2) {
                        return objD2;
                    }
                } else if (iL == 3) {
                    jl0 jl0VarF0 = pj6.f0(vp2.n(g11Var));
                    try {
                        int iL2 = L(sn0Var, i3, obj, j2, jl0VarF0, false);
                        if (iL2 != 0) {
                            if (iL2 == 1) {
                                e31Var2 = e31Var2;
                                jl0VarF0.resumeWith(nm6Var);
                            } else if (iL2 != 2) {
                                if (iL2 != 4) {
                                    String str = "unexpected";
                                    if (iL2 != 5) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    sn0Var.a();
                                    sn0 sn0Var2 = (sn0) mx.a.getObjectVolatile(this, j);
                                    while (true) {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j6 = andIncrement2 & 1152921504606846975L;
                                        boolean zX2 = x(andIncrement2, false);
                                        int i4 = td0.b;
                                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                                        long j7 = i4;
                                        e31Var2 = e31Var2;
                                        long j8 = j6 / j7;
                                        int i5 = (int) (j6 % j7);
                                        if (sn0Var2.n != j8) {
                                            sn0 sn0VarO2 = o(j8, sn0Var2);
                                            if (sn0VarO2 != null) {
                                                i = i5;
                                                sn0Var2 = sn0VarO2;
                                            } else if (zX2) {
                                            }
                                        } else {
                                            i = i5;
                                        }
                                        int iL3 = L(sn0Var2, i, obj, j6, jl0VarF0, zX2);
                                        if (iL3 == 0) {
                                            sn0Var2.a();
                                        } else if (iL3 != 1) {
                                            if (iL3 == 2) {
                                                if (!zX2) {
                                                    jl0VarF0.a(sn0Var2, i + i4);
                                                    break;
                                                }
                                                sn0Var2.i();
                                            } else {
                                                if (iL3 == 3) {
                                                    throw new IllegalStateException(str);
                                                }
                                                if (iL3 != 4) {
                                                    if (iL3 == 5) {
                                                        sn0Var2.a();
                                                    }
                                                    str = str;
                                                } else if (j6 < s()) {
                                                    sn0Var2.a();
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    e31Var2 = e31Var2;
                                    if (j2 < s()) {
                                        sn0Var.a();
                                    }
                                }
                                E(obj, jl0VarF0);
                                break;
                            } else {
                                e31Var2 = e31Var2;
                                jl0VarF0.a(sn0Var, i3 + i2);
                            }
                            objP = jl0VarF0.p();
                            e31Var = e31Var2;
                            if (objP != e31Var) {
                                objP = nm6Var;
                            }
                            if (objP == e31Var) {
                                return objP;
                            }
                        } else {
                            e31Var2 = e31Var2;
                            sn0Var.a();
                        }
                        jl0VarF0.resumeWith(nm6Var);
                        objP = jl0VarF0.p();
                        e31Var = e31Var2;
                        if (objP != e31Var) {
                            objP = nm6Var;
                        }
                        if (objP == e31Var) {
                            return objP;
                        }
                    } catch (Throwable th) {
                        jl0VarF0.A();
                        throw th;
                    }
                } else if (iL != 4) {
                    if (iL == 5) {
                        sn0Var.a();
                    }
                    rd0Var = this;
                } else {
                    if (j2 < s()) {
                        sn0Var.a();
                    }
                    Object objD3 = D(g11Var, obj);
                    if (objD3 == e31Var2) {
                        return objD3;
                    }
                }
            } else {
                break;
            }
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.en0
    public final md0 iterator() {
        return new md0(this);
    }

    public final sn0 j(long j) throws ni1 {
        jy0 jy0Var;
        long j2;
        Unsafe unsafe;
        long j3;
        Unsafe unsafe2 = mx.a;
        Object objectVolatile = unsafe2.getObjectVolatile(this, v);
        sn0 sn0Var = (sn0) unsafe2.getObjectVolatile(this, A);
        if (sn0Var.n > ((sn0) objectVolatile).n) {
            objectVolatile = sn0Var;
        }
        sn0 sn0Var2 = (sn0) unsafe2.getObjectVolatile(this, y);
        if (sn0Var2.n > ((sn0) objectVolatile).n) {
            objectVolatile = sn0Var2;
        }
        jy0 jy0Var2 = (jy0) objectVolatile;
        loop0: while (true) {
            jy0Var = jy0Var2;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jy0.k;
                jy0Var.getClass();
                Object objectVolatile2 = mx.a.getObjectVolatile(jy0Var, jy0.l);
                nv5 nv5Var = qp2.a;
                if (objectVolatile2 == nv5Var) {
                    break loop0;
                }
                jy0Var2 = (jy0) objectVolatile2;
                if (jy0Var2 == null) {
                    do {
                        unsafe = mx.a;
                        j3 = jy0.l;
                        if (unsafe.compareAndSwapObject(jy0Var, j3, (Object) null, nv5Var)) {
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(jy0Var, j3) == null);
                }
            }
        }
        sn0 sn0Var3 = (sn0) jy0Var;
        if (A()) {
            sn0 sn0Var4 = sn0Var3;
            loop3: while (true) {
                int i = td0.b - 1;
                while (true) {
                    if (-1 < i) {
                        j2 = (sn0Var4.n * ((long) td0.b)) + ((long) i);
                        if (j2 >= s()) {
                            while (true) {
                                Object objL = sn0Var4.l(i);
                                if (objL != null && objL != td0.e) {
                                    if (objL != td0.d) {
                                        break;
                                    }
                                    break loop3;
                                }
                                if (sn0Var4.k(i, objL, td0.l)) {
                                    sn0Var4.i();
                                    break;
                                }
                            }
                            i--;
                        }
                    } else {
                        sn0Var4 = (sn0) ((jy0) mx.a.getObjectVolatile(sn0Var4, jy0.m));
                        if (sn0Var4 == null) {
                        }
                    }
                    j2 = -1;
                    break;
                }
            }
            if (j2 != -1) {
                k(j2);
            }
        }
        Object objD0 = null;
        loop6: for (sn0 sn0Var5 = sn0Var3; sn0Var5 != null; sn0Var5 = (sn0) ((jy0) mx.a.getObjectVolatile(sn0Var5, jy0.m))) {
            for (int i2 = td0.b - 1; -1 < i2; i2--) {
                if ((sn0Var5.n * ((long) td0.b)) + ((long) i2) < j) {
                    break loop6;
                }
                while (true) {
                    Object objL2 = sn0Var5.l(i2);
                    if (objL2 != null && objL2 != td0.e) {
                        if (!(objL2 instanceof vt6)) {
                            if (!(objL2 instanceof ut6)) {
                                break;
                            }
                            if (sn0Var5.k(i2, objL2, td0.l)) {
                                objD0 = ds3.d0(objD0, objL2);
                                sn0Var5.m(i2, true);
                                break;
                            }
                        } else {
                            if (sn0Var5.k(i2, objL2, td0.l)) {
                                objD0 = ds3.d0(objD0, ((vt6) objL2).a);
                                sn0Var5.m(i2, true);
                                break;
                            }
                        }
                    } else {
                        if (sn0Var5.k(i2, objL2, td0.l)) {
                            sn0Var5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objD0 != null) {
            if (!(objD0 instanceof ArrayList)) {
                H((ut6) objD0, true);
                return sn0Var3;
            }
            ArrayList arrayList = (ArrayList) objD0;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                H((ut6) arrayList.get(size), true);
            }
        }
        return sn0Var3;
    }

    public final void k(long j) {
        sn0 sn0Var = (sn0) mx.a.getObjectVolatile(this, y);
        while (true) {
            Unsafe unsafe = mx.a;
            long j2 = z;
            long longVolatile = unsafe.getLongVolatile(this, j2);
            if (j < Math.max(((long) this.k) + longVolatile, this.p())) {
                return;
            }
            this = this;
            if (unsafe.compareAndSwapLong(this, j2, longVolatile, 1 + longVolatile)) {
                long j3 = td0.b;
                long j4 = longVolatile / j3;
                int i = (int) (longVolatile % j3);
                if (sn0Var.n != j4) {
                    sn0 sn0VarN = this.n(j4, sn0Var);
                    if (sn0VarN != null) {
                        sn0Var = sn0VarN;
                    }
                }
                sn0 sn0Var2 = sn0Var;
                if (this.K(sn0Var2, i, longVolatile, null) != td0.o || longVolatile < this.u()) {
                    sn0Var2.a();
                }
                sn0Var = sn0Var2;
            }
        }
    }

    @Override // com.aibrowser.runtime.dn5
    public Object l(Object obj) throws ni1 {
        rd0 rd0Var = this;
        Unsafe unsafe = mx.a;
        long longVolatile = unsafe.getLongVolatile(rd0Var, B);
        long j = 1152921504606846975L;
        boolean z2 = rd0Var.x(longVolatile, false) ? false : !rd0Var.b(longVolatile & 1152921504606846975L);
        qn0 qn0Var = rn0.b;
        if (z2) {
            return qn0Var;
        }
        Object obj2 = td0.j;
        sn0 sn0Var = (sn0) unsafe.getObjectVolatile(rd0Var, A);
        while (true) {
            long andIncrement = l.getAndIncrement(rd0Var);
            long j2 = andIncrement & j;
            boolean zX = rd0Var.x(andIncrement, false);
            int i = td0.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (sn0Var.n != j4) {
                sn0 sn0VarO = rd0Var.o(j4, sn0Var);
                if (sn0VarO != null) {
                    sn0Var = sn0VarO;
                } else {
                    if (zX) {
                        return new pn0(rd0Var.t());
                    }
                    j = 1152921504606846975L;
                }
            }
            int iL = rd0Var.L(sn0Var, i2, obj, j2, obj2, zX);
            nm6 nm6Var = nm6.a;
            if (iL == 0) {
                sn0Var.a();
                return nm6Var;
            }
            if (iL == 1) {
                return nm6Var;
            }
            if (iL == 2) {
                if (zX) {
                    sn0Var.i();
                    return new pn0(t());
                }
                ut6 ut6Var = obj2 instanceof ut6 ? (ut6) obj2 : null;
                if (ut6Var != null) {
                    ut6Var.a(sn0Var, i2 + i);
                }
                sn0Var.i();
                return qn0Var;
            }
            if (iL == 3) {
                lw.r("unexpected");
                return null;
            }
            if (iL == 4) {
                if (j2 < s()) {
                    sn0Var.a();
                }
                return new pn0(t());
            }
            if (iL == 5) {
                sn0Var.a();
            }
            j = 1152921504606846975L;
            rd0Var = this;
        }
    }

    public final void m() {
        long j;
        Object objK;
        if (B()) {
            return;
        }
        Unsafe unsafe = mx.a;
        long j2 = v;
        sn0 sn0Var = (sn0) unsafe.getObjectVolatile(this, j2);
        while (true) {
            long andIncrement = n.getAndIncrement(this);
            long j3 = andIncrement / ((long) td0.b);
            if (u() <= andIncrement) {
                if (sn0Var.n < j3 && sn0Var.c() != null) {
                    C(j3, sn0Var);
                }
                v(1L);
                return;
            }
            if (sn0Var.n != j3) {
                sd0 sd0Var = sd0.r;
                while (true) {
                    objK = qp2.K(sn0Var, j3, sd0Var);
                    if (hq2.B(objK)) {
                        j = j2;
                        break;
                    }
                    yj5 yj5VarX = hq2.x(objK);
                    while (true) {
                        yj5 yj5Var = (yj5) mx.a.getObjectVolatile(this, j2);
                        j = j2;
                        if (yj5Var.n >= yj5VarX.n) {
                            break;
                        }
                        if (!yj5VarX.j()) {
                            break;
                        }
                        if (l8.r(this, yj5Var, yj5VarX)) {
                            if (!yj5Var.f()) {
                                break;
                            }
                            yj5Var.e();
                            break;
                        } else {
                            if (yj5VarX.f()) {
                                yj5VarX.e();
                            }
                            j2 = j;
                        }
                    }
                    j2 = j;
                }
                sn0 sn0Var2 = null;
                if (hq2.B(objK)) {
                    z();
                    C(j3, sn0Var);
                    v(1L);
                } else {
                    sn0 sn0Var3 = (sn0) hq2.x(objK);
                    long j4 = sn0Var3.n;
                    if (j4 > j3) {
                        long j5 = ((long) td0.b) * j4;
                        if (mx.a.compareAndSwapLong(this, u, 1 + andIncrement, j5)) {
                            v(j5 - andIncrement);
                        } else {
                            v(1L);
                        }
                    } else {
                        sn0Var2 = sn0Var3;
                    }
                }
                if (sn0Var2 == null) {
                    continue;
                } else {
                    sn0Var = sn0Var2;
                }
                j2 = j;
            } else {
                j = j2;
            }
            int i = (int) (andIncrement % ((long) td0.b));
            Object objL = sn0Var.l(i);
            boolean z2 = objL instanceof ut6;
            long j6 = z;
            if (!z2 || andIncrement < mx.a.getLongVolatile(this, j6) || !sn0Var.k(i, objL, td0.g)) {
                while (true) {
                    Object objL2 = sn0Var.l(i);
                    if (objL2 instanceof ut6) {
                        if (andIncrement < mx.a.getLongVolatile(this, j6)) {
                            if (sn0Var.k(i, objL2, new vt6((ut6) objL2))) {
                                v(1L);
                                return;
                            }
                        } else if (sn0Var.k(i, objL2, td0.g)) {
                            if (!J(objL2, sn0Var, i)) {
                                sn0Var.o(i, td0.j);
                                sn0Var.i();
                                break;
                            } else {
                                sn0Var.o(i, td0.d);
                                v(1L);
                                return;
                            }
                        }
                    } else {
                        if (objL2 == td0.j) {
                            break;
                        }
                        if (objL2 == null) {
                            if (sn0Var.k(i, objL2, td0.e)) {
                                v(1L);
                                return;
                            }
                        } else if (objL2 == td0.d || objL2 == td0.h || objL2 == td0.i || objL2 == td0.k || objL2 == td0.l) {
                            v(1L);
                            return;
                        } else if (objL2 != td0.f) {
                            lw.i("Unexpected cell state: ", objL2);
                            return;
                        }
                    }
                }
                v(1L);
            } else if (J(objL, sn0Var, i)) {
                sn0Var.o(i, td0.d);
                v(1L);
                return;
            } else {
                sn0Var.o(i, td0.j);
                sn0Var.i();
                v(1L);
            }
            j2 = j;
        }
    }

    public final sn0 n(long j, sn0 sn0Var) {
        Object objK;
        sn0 sn0Var2;
        Unsafe unsafe;
        long j2;
        long longVolatile;
        Unsafe unsafe2;
        sn0 sn0Var3 = td0.a;
        sd0 sd0Var = sd0.r;
        loop0: while (true) {
            objK = qp2.K(sn0Var, j, sd0Var);
            if (!hq2.B(objK)) {
                yj5 yj5VarX = hq2.x(objK);
                while (true) {
                    Unsafe unsafe3 = mx.a;
                    long j3 = y;
                    yj5 yj5Var = (yj5) unsafe3.getObjectVolatile(this, j3);
                    if (yj5Var.n >= yj5VarX.n) {
                        break loop0;
                    }
                    if (!yj5VarX.j()) {
                        break;
                    }
                    do {
                        unsafe2 = mx.a;
                        if (unsafe2.compareAndSwapObject(this, y, yj5Var, yj5VarX)) {
                            if (!yj5Var.f()) {
                                break loop0;
                            }
                            yj5Var.e();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j3) == yj5Var);
                    if (yj5VarX.f()) {
                        yj5VarX.e();
                    }
                }
            } else {
                break;
            }
        }
        if (hq2.B(objK)) {
            z();
            if (sn0Var.n * ((long) td0.b) < u()) {
                sn0Var.a();
                return null;
            }
        } else {
            sn0 sn0Var4 = (sn0) hq2.x(objK);
            long j4 = sn0Var4.n;
            if (B() || j > p() / ((long) td0.b)) {
                sn0Var2 = sn0Var4;
                break;
            }
            loop3: while (true) {
                Unsafe unsafe4 = mx.a;
                long j5 = v;
                yj5 yj5Var2 = (yj5) unsafe4.getObjectVolatile(this, j5);
                if (yj5Var2.n >= j4 || !sn0Var4.j()) {
                    sn0Var2 = sn0Var4;
                    break;
                }
                while (true) {
                    Unsafe unsafe5 = mx.a;
                    sn0Var2 = sn0Var4;
                    if (unsafe5.compareAndSwapObject(this, v, yj5Var2, sn0Var4)) {
                        if (!yj5Var2.f()) {
                            break loop3;
                        }
                        yj5Var2.e();
                        break loop3;
                    }
                    if (unsafe5.getObjectVolatile(this, j5) != yj5Var2) {
                        break;
                    }
                    sn0Var4 = sn0Var2;
                }
                if (sn0Var2.f()) {
                    sn0Var2.e();
                }
                sn0Var4 = sn0Var2;
            }
            if (j4 <= j) {
                return sn0Var2;
            }
            long j6 = j4 * ((long) td0.b);
            do {
                unsafe = mx.a;
                j2 = z;
                longVolatile = unsafe.getLongVolatile(this, j2);
                if (longVolatile >= j6) {
                    break;
                }
            } while (!unsafe.compareAndSwapLong(this, j2, longVolatile, j6));
            if (j4 * ((long) td0.b) < u()) {
                sn0Var2.a();
            }
        }
        return null;
    }

    public final sn0 o(long j, sn0 sn0Var) {
        Object objK;
        sn0 sn0Var2;
        long j2;
        Unsafe unsafe;
        rd0 rd0Var = this;
        sn0 sn0Var3 = td0.a;
        sd0 sd0Var = sd0.r;
        loop0: while (true) {
            objK = qp2.K(sn0Var, j, sd0Var);
            if (!hq2.B(objK)) {
                yj5 yj5VarX = hq2.x(objK);
                while (true) {
                    Unsafe unsafe2 = mx.a;
                    long j3 = A;
                    yj5 yj5Var = (yj5) unsafe2.getObjectVolatile(rd0Var, j3);
                    if (yj5Var.n >= yj5VarX.n) {
                        break loop0;
                    }
                    if (!yj5VarX.j()) {
                        break;
                    }
                    do {
                        unsafe = mx.a;
                        if (unsafe.compareAndSwapObject(rd0Var, A, yj5Var, yj5VarX)) {
                            if (!yj5Var.f()) {
                                break loop0;
                            }
                            yj5Var.e();
                            break loop0;
                        }
                    } while (unsafe.getObjectVolatile(rd0Var, j3) == yj5Var);
                    if (yj5VarX.f()) {
                        yj5VarX.e();
                    }
                }
            } else {
                break;
            }
        }
        sn0 sn0Var4 = null;
        if (hq2.B(objK)) {
            rd0Var.z();
            if (sn0Var.n * ((long) td0.b) >= rd0Var.s()) {
                return null;
            }
            sn0Var.a();
            return null;
        }
        sn0 sn0Var5 = (sn0) hq2.x(objK);
        long j4 = sn0Var5.n;
        if (j4 <= j) {
            return sn0Var5;
        }
        long j5 = j4 * ((long) td0.b);
        while (true) {
            Unsafe unsafe3 = mx.a;
            long j6 = B;
            long longVolatile = unsafe3.getLongVolatile(rd0Var, j6);
            long j7 = 1152921504606846975L & longVolatile;
            if (j7 >= j5) {
                sn0Var2 = sn0Var4;
                j2 = j4;
                break;
            }
            sn0Var2 = sn0Var4;
            j2 = j4;
            if (unsafe3.compareAndSwapLong(rd0Var, j6, longVolatile, j7 + (((long) ((int) (longVolatile >> 60))) << 60))) {
                break;
            }
            rd0Var = this;
            sn0Var4 = sn0Var2;
            j4 = j2;
        }
        if (j2 * ((long) td0.b) >= s()) {
            return sn0Var2;
        }
        sn0Var5.a();
        return sn0Var2;
    }

    public final long p() {
        return mx.a.getLongVolatile(this, u);
    }

    public final Throwable q() {
        return (Throwable) mx.a.getObjectVolatile(this, t);
    }

    public final Throwable r() {
        Throwable thQ = q();
        return thQ == null ? new pr0() : thQ;
    }

    public final long s() {
        return mx.a.getLongVolatile(this, z);
    }

    public final Throwable t() {
        Throwable thQ = q();
        return thQ == null ? new qr0("Channel was closed") : thQ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = mx.a;
        int longVolatile = (int) (unsafe.getLongVolatile(this, B) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.k + ',');
        sb.append("data=[");
        int i = 0;
        List listW = qp2.W(unsafe.getObjectVolatile(this, y), unsafe.getObjectVolatile(this, A), unsafe.getObjectVolatile(this, v));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listW) {
            if (((sn0) obj) != td0.a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            zu3.r();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((sn0) next).n;
            do {
                Object next2 = it.next();
                long j2 = ((sn0) next2).n;
                if (j > j2) {
                    next = next2;
                    j = j2;
                }
            } while (it.hasNext());
        }
        sn0 sn0Var = (sn0) next;
        long jS = s();
        long jU = u();
        loop2: while (true) {
            int i2 = td0.b;
            for (int i3 = i; i3 < i2; i3++) {
                long j3 = (sn0Var.n * ((long) td0.b)) + ((long) i3);
                if (j3 >= jU && j3 >= jS) {
                    break loop2;
                }
                Object objL = sn0Var.l(i3);
                Object obj2 = sn0Var.r.get(i3 * 2);
                if (objL instanceof il0) {
                    string = (jU > j3 || j3 >= jS) ? (jS > j3 || j3 >= jU) ? "cont" : "send" : "receive";
                } else if (objL instanceof fk5) {
                    string = (jU > j3 || j3 >= jS) ? (jS > j3 || j3 >= jU) ? "select" : "onSend" : "onReceive";
                } else if (objL instanceof m05) {
                    string = "receiveCatching";
                } else if (objL instanceof vt6) {
                    string = "EB(" + objL + ')';
                } else if (qp2.o(objL, td0.f) || qp2.o(objL, td0.g)) {
                    string = "resuming_sender";
                } else {
                    if (objL != null && !objL.equals(td0.e) && !objL.equals(td0.i) && !objL.equals(td0.h) && !objL.equals(td0.k) && !objL.equals(td0.j) && !objL.equals(td0.l)) {
                        string = objL.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            sn0Var = (sn0) sn0Var.c();
            if (sn0Var == null) {
                break;
            }
            i = 0;
        }
        if (j06.p0(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }

    public final long u() {
        return mx.a.getLongVolatile(this, B) & 1152921504606846975L;
    }

    public final void v(long j) {
        if ((o.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((mx.a.getLongVolatile(this, x) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean x(long j, boolean z2) throws ni1 {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i == 2) {
                j(j & 1152921504606846975L);
                if (z2) {
                    while (true) {
                        Unsafe unsafe = mx.a;
                        long j2 = y;
                        sn0 sn0VarN = (sn0) unsafe.getObjectVolatile(this, j2);
                        long jS = s();
                        if (u() <= jS) {
                            break;
                        }
                        long j3 = td0.b;
                        long j4 = jS / j3;
                        if (sn0VarN.n != j4 && (sn0VarN = n(j4, sn0VarN)) == null) {
                            if (((sn0) unsafe.getObjectVolatile(this, j2)).n < j4) {
                                break;
                            }
                        } else {
                            sn0VarN.a();
                            int i2 = (int) (jS % j3);
                            while (true) {
                                Object objL = sn0VarN.l(i2);
                                if (objL != null && objL != td0.e) {
                                    if (objL != td0.d && (objL == td0.j || objL == td0.l || objL == td0.i || objL == td0.h || (objL != td0.g && (objL == td0.f || jS != s())))) {
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                        break;
                                    }
                                } else if (sn0VarN.k(i2, objL, td0.h)) {
                                    m();
                                    break;
                                }
                            }
                            mx.a.compareAndSwapLong(this, z, jS, jS + 1);
                        }
                    }
                }
            } else {
                if (i != 3) {
                    zu3.e(ps4.h(i, "unexpected close status: "));
                    return false;
                }
                sn0 sn0VarJ = j(j & 1152921504606846975L);
                Object objD0 = null;
                loop0: do {
                    for (int i3 = td0.b - 1; -1 < i3; i3--) {
                        long j5 = (sn0VarJ.n * ((long) td0.b)) + ((long) i3);
                        while (true) {
                            Object objL2 = sn0VarJ.l(i3);
                            if (objL2 == td0.i) {
                                break loop0;
                            }
                            if (objL2 != td0.d) {
                                if (objL2 != td0.e && objL2 != null) {
                                    if (!(objL2 instanceof ut6) && !(objL2 instanceof vt6)) {
                                        nv5 nv5Var = td0.g;
                                        if (objL2 == nv5Var || objL2 == td0.f) {
                                            break loop0;
                                        }
                                        if (objL2 != nv5Var) {
                                            break;
                                        }
                                    } else {
                                        if (j5 < s()) {
                                            break loop0;
                                        }
                                        ut6 ut6Var = objL2 instanceof vt6 ? ((vt6) objL2).a : (ut6) objL2;
                                        if (sn0VarJ.k(i3, objL2, td0.l)) {
                                            objD0 = ds3.d0(objD0, ut6Var);
                                            sn0VarJ.n(i3, null);
                                            sn0VarJ.i();
                                            break;
                                        }
                                    }
                                } else {
                                    if (sn0VarJ.k(i3, objL2, td0.l)) {
                                        sn0VarJ.i();
                                        break;
                                    }
                                }
                            } else {
                                if (j5 < s()) {
                                    break loop0;
                                }
                                if (sn0VarJ.k(i3, objL2, td0.l)) {
                                    sn0VarJ.n(i3, null);
                                    sn0VarJ.i();
                                    break;
                                }
                            }
                        }
                    }
                    sn0VarJ = (sn0) ((jy0) mx.a.getObjectVolatile(sn0VarJ, jy0.m));
                } while (sn0VarJ != null);
                if (objD0 != null) {
                    if (objD0 instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objD0;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            H((ut6) arrayList.get(size), false);
                        }
                    } else {
                        H((ut6) objD0, false);
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean y() {
        return x(mx.a.getLongVolatile(this, B), true);
    }

    public final boolean z() {
        return x(mx.a.getLongVolatile(this, B), false);
    }
}
