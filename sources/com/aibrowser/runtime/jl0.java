package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class jl0 extends qi1 implements il0, f31, ut6 {
    public static final /* synthetic */ long p;
    public static final /* synthetic */ long q;
    public static final /* synthetic */ long r;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final g11 n;
    public final u21 o;

    static {
        Unsafe unsafe = mx.a;
        p = unsafe.objectFieldOffset(jl0.class.getDeclaredField("_decisionAndIndex$volatile"));
        r = unsafe.objectFieldOffset(jl0.class.getDeclaredField("_state$volatile"));
        q = unsafe.objectFieldOffset(jl0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public jl0(int i, g11 g11Var) {
        super(i);
        this.n = g11Var;
        this.o = g11Var.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = q4.k;
    }

    public static Object D(j04 j04Var, Object obj, int i, p82 p82Var) {
        if (obj instanceof ku0) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (p82Var != null || (j04Var instanceof fl0)) {
            return new iu0(obj, j04Var instanceof fl0 ? (fl0) j04Var : null, p82Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(j04 j04Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + j04Var + ", already has " + obj).toString());
    }

    public final void A() {
        jl0 jl0Var;
        g11 g11Var = this.n;
        Throwable th = null;
        oi1 oi1Var = g11Var instanceof oi1 ? (oi1) g11Var : null;
        if (oi1Var != null) {
            long j = oi1.r;
            loop0: while (true) {
                Object objectVolatile = mx.a.getObjectVolatile(oi1Var, j);
                nv5 nv5Var = he.d;
                if (objectVolatile == nv5Var) {
                    while (true) {
                        Unsafe unsafe = mx.a;
                        jl0 jl0Var2 = this;
                        jl0Var = jl0Var2;
                        if (unsafe.compareAndSwapObject(oi1Var, oi1.r, nv5Var, jl0Var2)) {
                            break loop0;
                        } else if (unsafe.getObjectVolatile(oi1Var, j) != nv5Var) {
                            break;
                        } else {
                            this = jl0Var;
                        }
                    }
                    this = jl0Var;
                } else {
                    jl0Var = this;
                    if (!(objectVolatile instanceof Throwable)) {
                        lw.i("Inconsistent state ", objectVolatile);
                        return;
                    }
                    while (true) {
                        Unsafe unsafe2 = mx.a;
                        if (unsafe2.compareAndSwapObject(oi1Var, oi1.r, objectVolatile, (Object) null)) {
                            th = (Throwable) objectVolatile;
                            break;
                        } else if (unsafe2.getObjectVolatile(oi1Var, j) != objectVolatile) {
                            lw.n("Failed requirement.");
                            return;
                        }
                    }
                }
            }
            if (th == null) {
                return;
            }
            jl0Var.m();
            jl0Var.q(th);
        }
    }

    public final void B(Object obj, int i, p82 p82Var) throws ni1 {
        jl0 jl0Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = r;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof j04)) {
                jl0 jl0Var2 = this;
                if (objectVolatile instanceof nl0) {
                    nl0 nl0Var = (nl0) objectVolatile;
                    if (unsafe.compareAndSwapInt(nl0Var, nl0.c, 0, 1)) {
                        if (p82Var != null) {
                            jl0Var2.j(p82Var, nl0Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                lw.i("Already resumed, but proposed with update ", obj);
                return;
            }
            Object objD = D((j04) objectVolatile, obj, i, p82Var);
            while (true) {
                Unsafe unsafe2 = mx.a;
                jl0Var = this;
                if (unsafe2.compareAndSwapObject(jl0Var, r, objectVolatile, objD)) {
                    if (!jl0Var.x()) {
                        jl0Var.m();
                    }
                    jl0Var.n(i);
                    return;
                } else if (unsafe2.getObjectVolatile(jl0Var, j) != objectVolatile) {
                    break;
                } else {
                    this = jl0Var;
                }
            }
            this = jl0Var;
        }
    }

    public final void C(w21 w21Var) {
        g11 g11Var = this.n;
        oi1 oi1Var = g11Var instanceof oi1 ? (oi1) g11Var : null;
        B(nm6.a, (oi1Var != null ? oi1Var.n : null) == w21Var ? 4 : this.m, null);
    }

    @Override // com.aibrowser.runtime.ut6
    public final void a(yj5 yj5Var, int i) {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if ((intVolatile & 536870911) != 536870911) {
                lw.r("invokeOnCancellation should be called at most once");
                return;
            }
            jl0 jl0Var = this;
            if (unsafe.compareAndSwapInt(jl0Var, j, intVolatile, ((intVolatile >> 29) << 29) + i)) {
                jl0Var.w(yj5Var);
                return;
            }
            this = jl0Var;
        }
    }

    @Override // com.aibrowser.runtime.qi1
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        jl0 jl0Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = r;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile instanceof j04) {
                lw.r("Not completed");
                return;
            }
            if (objectVolatile instanceof ku0) {
                return;
            }
            if (objectVolatile instanceof iu0) {
                iu0 iu0Var = (iu0) objectVolatile;
                if (iu0Var.e != null) {
                    lw.r("Must be called at most once");
                    return;
                }
                iu0 iu0VarA = iu0.a(iu0Var, null, cancellationException, 15);
                while (true) {
                    Unsafe unsafe2 = mx.a;
                    jl0 jl0Var2 = this;
                    if (unsafe2.compareAndSwapObject(jl0Var2, r, objectVolatile, iu0VarA)) {
                        fl0 fl0Var = iu0Var.b;
                        if (fl0Var != null) {
                            jl0Var2.i(fl0Var, cancellationException);
                        }
                        p82 p82Var = iu0Var.c;
                        if (p82Var != null) {
                            jl0Var2.j(p82Var, cancellationException, iu0Var.a);
                            return;
                        }
                        return;
                    }
                    if (unsafe2.getObjectVolatile(jl0Var2, j) != objectVolatile) {
                        cancellationException2 = cancellationException;
                        jl0Var = jl0Var2;
                        break;
                    }
                    this = jl0Var2;
                }
            } else {
                jl0 jl0Var3 = this;
                CancellationException cancellationException3 = cancellationException;
                iu0 iu0Var2 = new iu0(objectVolatile, (fl0) null, (p82) null, cancellationException3, 14);
                cancellationException2 = cancellationException3;
                while (true) {
                    iu0 iu0Var3 = iu0Var2;
                    Unsafe unsafe3 = mx.a;
                    jl0Var = jl0Var3;
                    boolean zCompareAndSwapObject = unsafe3.compareAndSwapObject(jl0Var, r, objectVolatile, iu0Var3);
                    iu0Var2 = iu0Var3;
                    if (zCompareAndSwapObject) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(jl0Var, j) != objectVolatile) {
                        break;
                    } else {
                        jl0Var3 = jl0Var;
                    }
                }
            }
            cancellationException = cancellationException2;
            this = jl0Var;
        }
    }

    @Override // com.aibrowser.runtime.qi1
    public final g11 c() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.qi1
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.qi1
    public final Object e(Object obj) {
        return obj instanceof iu0 ? ((iu0) obj).a : obj;
    }

    @Override // com.aibrowser.runtime.il0
    public final void g(Object obj, p82 p82Var) {
        B(obj, this.m, p82Var);
    }

    @Override // com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        g11 g11Var = this.n;
        if (g11Var instanceof f31) {
            return (f31) g11Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.qi1
    public final Object h() {
        return s();
    }

    public final void i(fl0 fl0Var, Throwable th) {
        try {
            fl0Var.b(th);
        } catch (Throwable th2) {
            be8.a(this.o, new lu0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void j(p82 p82Var, Throwable th, Object obj) {
        u21 u21Var = this.o;
        try {
            p82Var.f(th, obj, u21Var);
        } catch (Throwable th2) {
            be8.a(u21Var, new lu0("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    @Override // com.aibrowser.runtime.il0
    public final nv5 k(Object obj, p82 p82Var) {
        jl0 jl0Var;
        nv5 nv5Var = b91.a;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = r;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof j04)) {
                return null;
            }
            Object objD = D((j04) objectVolatile, obj, this.m, p82Var);
            while (true) {
                Unsafe unsafe2 = mx.a;
                jl0Var = this;
                if (unsafe2.compareAndSwapObject(jl0Var, r, objectVolatile, objD)) {
                    if (!jl0Var.x()) {
                        jl0Var.m();
                    }
                    return nv5Var;
                }
                if (unsafe2.getObjectVolatile(jl0Var, j) != objectVolatile) {
                    break;
                }
                this = jl0Var;
            }
            this = jl0Var;
        }
    }

    public final void l(yj5 yj5Var, Throwable th) {
        u21 u21Var = this.o;
        int intVolatile = mx.a.getIntVolatile(this, p) & 536870911;
        if (intVolatile == 536870911) {
            lw.r("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            yj5Var.h(intVolatile, u21Var);
        } catch (Throwable th2) {
            be8.a(u21Var, new lu0("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m() {
        Unsafe unsafe = mx.a;
        long j = q;
        gj1 gj1Var = (gj1) unsafe.getObjectVolatile(this, j);
        if (gj1Var == null) {
            return;
        }
        gj1Var.a();
        unsafe.putObjectVolatile(this, j, yz3.k);
    }

    public final void n(int i) throws ni1 {
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i2 = intVolatile >> 29;
            if (i2 != 0) {
                if (i2 != 1) {
                    lw.r("Already resumed");
                    return;
                }
                boolean z = i == 4;
                g11 g11Var = this.n;
                if (!z && (g11Var instanceof oi1)) {
                    boolean z2 = i == 1 || i == 2;
                    int i3 = this.m;
                    if (z2 == (i3 == 1 || i3 == 2)) {
                        oi1 oi1Var = (oi1) g11Var;
                        w21 w21Var = oi1Var.n;
                        u21 context = oi1Var.o.getContext();
                        if (he.i0(w21Var, context)) {
                            he.h0(w21Var, context, this);
                            return;
                        }
                        dv1 dv1VarA = zc6.a();
                        if (dv1VarA.m >= 4294967296L) {
                            dv1VarA.j0(this);
                            return;
                        }
                        dv1VarA.k0(true);
                        try {
                            rl3.S(this, g11Var, true);
                            do {
                            } while (dv1VarA.m0());
                        } catch (Throwable th) {
                            try {
                                this.f(th);
                            } finally {
                                dv1VarA.i0(true);
                            }
                        }
                        return;
                    }
                }
                rl3.S(this, g11Var, z);
                return;
            }
            jl0 jl0Var = this;
            if (unsafe.compareAndSwapInt(jl0Var, j, intVolatile, 1073741824 + (536870911 & intVolatile))) {
                return;
            } else {
                this = jl0Var;
            }
        }
    }

    public Throwable o(kt2 kt2Var) {
        return kt2Var.t();
    }

    public final Object p() {
        bt2 bt2Var;
        boolean zX = x();
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            int intVolatile = unsafe.getIntVolatile(this, j);
            int i = intVolatile >> 29;
            if (i != 0) {
                if (i != 2) {
                    lw.r("Already suspended");
                    return null;
                }
                if (zX) {
                    this.A();
                }
                Object objS = this.s();
                if (objS instanceof ku0) {
                    throw ((ku0) objS).a;
                }
                int i2 = this.m;
                if ((i2 != 1 && i2 != 2) || (bt2Var = (bt2) this.o.b0(lr0.G)) == null || bt2Var.b()) {
                    return this.e(objS);
                }
                CancellationException cancellationExceptionT = bt2Var.t();
                this.b(cancellationExceptionT);
                throw cancellationExceptionT;
            }
            jl0 jl0Var = this;
            if (unsafe.compareAndSwapInt(jl0Var, j, intVolatile, 536870912 + (536870911 & intVolatile))) {
                if (((gj1) unsafe.getObjectVolatile(jl0Var, q)) == null) {
                    jl0Var.u();
                }
                if (zX) {
                    jl0Var.A();
                }
                return e31.k;
            }
            this = jl0Var;
        }
    }

    @Override // com.aibrowser.runtime.il0
    public final boolean q(Throwable th) {
        Throwable cancellationException;
        jl0 jl0Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = r;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof j04)) {
                return false;
            }
            boolean z = (objectVolatile instanceof fl0) || (objectVolatile instanceof yj5);
            if (th == null) {
                cancellationException = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                cancellationException = th;
            }
            nl0 nl0Var = new nl0(cancellationException, z);
            while (true) {
                Unsafe unsafe2 = mx.a;
                jl0Var = this;
                if (unsafe2.compareAndSwapObject(jl0Var, r, objectVolatile, nl0Var)) {
                    j04 j04Var = (j04) objectVolatile;
                    if (j04Var instanceof fl0) {
                        jl0Var.i((fl0) objectVolatile, th);
                    } else if (j04Var instanceof yj5) {
                        jl0Var.l((yj5) objectVolatile, th);
                    }
                    if (!jl0Var.x()) {
                        jl0Var.m();
                    }
                    jl0Var.n(jl0Var.m);
                    return true;
                }
                if (unsafe2.getObjectVolatile(jl0Var, j) != objectVolatile) {
                    break;
                }
                this = jl0Var;
            }
            this = jl0Var;
        }
    }

    @Override // com.aibrowser.runtime.il0
    public final void r(Object obj) throws ni1 {
        n(this.m);
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) throws ni1 {
        Throwable thA = b65.a(obj);
        if (thA != null) {
            obj = new ku0(thA, false);
        }
        B(obj, this.m, null);
    }

    public final Object s() {
        return mx.a.getObjectVolatile(this, r);
    }

    public final void t() {
        gj1 gj1VarU = u();
        if (gj1VarU == null || (s() instanceof j04)) {
            return;
        }
        gj1VarU.a();
        mx.a.putObjectVolatile(this, q, yz3.k);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder(z());
        sb.append('(');
        sb.append(b91.S(this.n));
        sb.append("){");
        Object objS = s();
        if (objS instanceof j04) {
            str = "Active";
        } else {
            str = objS instanceof nl0 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(b91.z(this));
        return sb.toString();
    }

    public final gj1 u() {
        bt2 bt2Var = (bt2) this.o.b0(lr0.G);
        if (bt2Var == null) {
            return null;
        }
        gj1 gj1VarD = et2.D(bt2Var, new to0(this));
        while (true) {
            Unsafe unsafe = mx.a;
            long j = q;
            jl0 jl0Var = this;
            if (unsafe.compareAndSwapObject(jl0Var, j, (Object) null, gj1VarD) || unsafe.getObjectVolatile(jl0Var, j) != null) {
                break;
            }
            this = jl0Var;
        }
        return gj1VarD;
    }

    public final void v(k82 k82Var) {
        w(new el0(k82Var, (byte) 0));
    }

    public final void w(j04 j04Var) {
        j04 j04Var2;
        jl0 jl0Var;
        jl0 jl0Var2;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = mx.a;
            long j = r;
            Object objectVolatile = unsafe2.getObjectVolatile(this, j);
            if (objectVolatile instanceof q4) {
                while (true) {
                    Unsafe unsafe3 = mx.a;
                    jl0 jl0Var3 = this;
                    j04 j04Var3 = j04Var;
                    jl0Var = jl0Var3;
                    j04Var2 = j04Var3;
                    if (unsafe3.compareAndSwapObject(jl0Var3, r, objectVolatile, j04Var3)) {
                        return;
                    }
                    if (unsafe3.getObjectVolatile(jl0Var, j) != objectVolatile) {
                        break;
                    }
                    this = jl0Var;
                    j04Var = j04Var2;
                }
            } else {
                j04Var2 = j04Var;
                jl0Var = this;
                if ((objectVolatile instanceof fl0) || (objectVolatile instanceof yj5)) {
                    y(j04Var2, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof ku0) {
                    ku0 ku0Var = (ku0) objectVolatile;
                    if (!unsafe2.compareAndSwapInt(ku0Var, ku0.b, 0, 1)) {
                        y(j04Var2, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof nl0) {
                        Throwable th = ku0Var.a;
                        if (j04Var2 instanceof fl0) {
                            jl0Var.i((fl0) j04Var2, th);
                            return;
                        } else {
                            jl0Var.l((yj5) j04Var2, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof iu0) {
                    iu0 iu0Var = (iu0) objectVolatile;
                    if (iu0Var.b != null) {
                        y(j04Var2, objectVolatile);
                        throw null;
                    }
                    if (j04Var2 instanceof yj5) {
                        return;
                    }
                    fl0 fl0Var = (fl0) j04Var2;
                    Throwable th2 = iu0Var.e;
                    if (th2 != null) {
                        jl0Var.i(fl0Var, th2);
                        return;
                    }
                    iu0 iu0VarA = iu0.a(iu0Var, fl0Var, null, 29);
                    do {
                        unsafe = mx.a;
                        if (unsafe.compareAndSwapObject(jl0Var, r, objectVolatile, iu0VarA)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(jl0Var, j) == objectVolatile);
                } else {
                    if (j04Var2 instanceof yj5) {
                        return;
                    }
                    iu0 iu0Var2 = new iu0(objectVolatile, (fl0) j04Var2, (p82) null, (Throwable) null, 28);
                    while (true) {
                        iu0 iu0Var3 = iu0Var2;
                        Unsafe unsafe4 = mx.a;
                        jl0Var2 = jl0Var;
                        boolean zCompareAndSwapObject = unsafe4.compareAndSwapObject(jl0Var2, r, objectVolatile, iu0Var3);
                        iu0Var2 = iu0Var3;
                        if (zCompareAndSwapObject) {
                            return;
                        }
                        if (unsafe4.getObjectVolatile(jl0Var2, j) != objectVolatile) {
                            break;
                        } else {
                            jl0Var = jl0Var2;
                        }
                    }
                }
                this = jl0Var2;
                j04Var = j04Var2;
            }
            jl0Var2 = jl0Var;
            this = jl0Var2;
            j04Var = j04Var2;
        }
    }

    public final boolean x() {
        if (this.m == 2) {
            return mx.a.getObjectVolatile((oi1) this.n, oi1.r) != null;
        }
        return false;
    }

    public String z() {
        return "CancellableContinuation";
    }
}
