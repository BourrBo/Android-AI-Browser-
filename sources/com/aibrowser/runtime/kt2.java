package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class kt2 implements bt2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater k = AtomicReferenceFieldUpdater.newUpdater(kt2.class, Object.class, "_state$volatile");
    public static final /* synthetic */ long l;
    public static final /* synthetic */ long m;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    static {
        Unsafe unsafe = mx.a;
        m = unsafe.objectFieldOffset(kt2.class.getDeclaredField("_state$volatile"));
        l = unsafe.objectFieldOffset(kt2.class.getDeclaredField("_parentHandle$volatile"));
    }

    public kt2(boolean z) {
        this._state$volatile = z ? t60.E : t60.D;
    }

    public static vo0 Z(di3 di3Var) {
        while (di3Var.k()) {
            di3Var = di3Var.j();
        }
        while (true) {
            di3Var = di3Var.i();
            if (!di3Var.k()) {
                if (di3Var instanceof vo0) {
                    return (vo0) di3Var;
                }
                if (di3Var instanceof sz3) {
                    return null;
                }
            }
        }
    }

    public static String g0(Object obj) {
        if (!(obj instanceof jt2)) {
            if (obj instanceof yj2) {
                return ((yj2) obj).b() ? "Active" : "New";
            }
            return obj instanceof ku0 ? "Cancelled" : "Completed";
        }
        jt2 jt2Var = (jt2) obj;
        if (jt2Var.e()) {
            return "Cancelling";
        }
        return jt2Var.f() ? "Completing" : "Active";
    }

    public final void A(yj2 yj2Var, Object obj) {
        Unsafe unsafe = mx.a;
        long j = l;
        uo0 uo0Var = (uo0) unsafe.getObjectVolatile(this, j);
        if (uo0Var != null) {
            uo0Var.a();
            unsafe.putObjectVolatile(this, j, yz3.k);
        }
        lu0 lu0Var = null;
        ku0 ku0Var = obj instanceof ku0 ? (ku0) obj : null;
        Throwable th = ku0Var != null ? ku0Var.a : null;
        if (yj2Var instanceof ft2) {
            try {
                ((ft2) yj2Var).n(th);
                return;
            } catch (Throwable th2) {
                N(new lu0("Exception in completion handler " + yj2Var + " for " + this, th2));
                return;
            }
        }
        sz3 sz3VarD = yj2Var.d();
        if (sz3VarD != null) {
            sz3VarD.e(new ef3(1), 1);
            Object objH = sz3VarD.h();
            objH.getClass();
            for (di3 di3VarI = (di3) objH; !di3VarI.equals(sz3VarD); di3VarI = di3VarI.i()) {
                if (di3VarI instanceof ft2) {
                    try {
                        ((ft2) di3VarI).n(th);
                    } catch (Throwable th3) {
                        if (lu0Var != null) {
                            oh8.a(lu0Var, th3);
                        } else {
                            lu0Var = new lu0("Exception in completion handler " + di3VarI + " for " + this, th3);
                        }
                    }
                }
            }
            if (lu0Var != null) {
                N(lu0Var);
            }
        }
    }

    public final Throwable B(Object obj) {
        Throwable thC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        kt2 kt2Var = (kt2) obj;
        Object objK = kt2Var.K();
        if (objK instanceof jt2) {
            thC = ((jt2) objK).c();
        } else if (objK instanceof ku0) {
            thC = ((ku0) objK).a;
        } else {
            if (objK instanceof yj2) {
                lw.i("Cannot be cancelling child in this state: ", objK);
                return null;
            }
            thC = null;
        }
        CancellationException cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        return cancellationException == null ? new ct2("Parent job is ".concat(g0(objK)), thC, kt2Var) : cancellationException;
    }

    public final Object C(jt2 jt2Var, Object obj) throws Throwable {
        Throwable th;
        kt2 kt2Var;
        jt2 jt2Var2;
        ku0 ku0Var = obj instanceof ku0 ? (ku0) obj : null;
        Throwable th2 = ku0Var != null ? ku0Var.a : null;
        synchronized (jt2Var) {
            try {
                jt2Var.e();
                ArrayList<Throwable> arrayListG = jt2Var.g(th2);
                Throwable thE = E(jt2Var, arrayListG);
                if (thE != null) {
                    try {
                        if (arrayListG.size() > 1) {
                            Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                            for (Throwable th3 : arrayListG) {
                                if (th3 != thE && th3 != thE && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                                    oh8.a(thE, th3);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        throw th;
                    }
                }
                if (thE != null && thE != th2) {
                    obj = new ku0(thE, false);
                }
                if (thE != null && (v(thE) || M(thE))) {
                    obj.getClass();
                    mx.a.compareAndSwapInt((ku0) obj, ku0.b, 0, 1);
                }
                c0(obj);
                Object bk2Var = obj instanceof yj2 ? new bk2((yj2) obj) : obj;
                while (true) {
                    Unsafe unsafe = mx.a;
                    long j = m;
                    kt2Var = this;
                    jt2Var2 = jt2Var;
                    if (unsafe.compareAndSwapObject(kt2Var, j, jt2Var2, bk2Var) || unsafe.getObjectVolatile(kt2Var, j) != jt2Var2) {
                        break;
                    }
                    this = kt2Var;
                    jt2Var = jt2Var2;
                }
                kt2Var.A(jt2Var2, obj);
                return obj;
            } catch (Throwable th5) {
                th = th5;
            }
        }
    }

    public final Throwable E(jt2 jt2Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (jt2Var.e()) {
                return new ct2(y(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof ce6) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof ce6)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean F() {
        return true;
    }

    public Object G(x26 x26Var) {
        return p(x26Var);
    }

    public boolean H() {
        return this instanceof du0;
    }

    public final sz3 I(yj2 yj2Var) {
        sz3 sz3VarD = yj2Var.d();
        if (sz3VarD != null) {
            return sz3VarD;
        }
        if (yj2Var instanceof bq1) {
            return new sz3();
        }
        if (yj2Var instanceof ft2) {
            e0((ft2) yj2Var);
            return null;
        }
        lw.i("State should have list: ", yj2Var);
        return null;
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 J(t21 t21Var) {
        return t60.H(this, t21Var);
    }

    public final Object K() {
        return mx.a.getObjectVolatile(this, m);
    }

    @Override // com.aibrowser.runtime.bt2
    public final gj1 L(boolean z, boolean z2, m8 m8Var) {
        return Q(z2, z ? new jq2(m8Var) : new kq2(m8Var));
    }

    public boolean M(Throwable th) {
        return false;
    }

    public final void O(bt2 bt2Var) {
        long j = l;
        yz3 yz3Var = yz3.k;
        if (bt2Var == null) {
            mx.a.putObjectVolatile(this, j, yz3Var);
            return;
        }
        bt2Var.start();
        uo0 uo0VarX = bt2Var.X(this);
        Unsafe unsafe = mx.a;
        unsafe.putObjectVolatile(this, j, uo0VarX);
        if (R()) {
            uo0VarX.a();
            unsafe.putObjectVolatile(this, j, yz3Var);
        }
    }

    public final gj1 Q(boolean z, ft2 ft2Var) {
        ft2 ft2Var2;
        kt2 kt2Var;
        boolean zE;
        yj2 vj2Var;
        ft2Var.n = this;
        loop0: while (true) {
            Object objK = this.K();
            if (!(objK instanceof bq1)) {
                ft2Var2 = ft2Var;
                kt2Var = this;
                boolean z2 = objK instanceof yj2;
                yz3 yz3Var = yz3.k;
                if (z2) {
                    yj2 yj2Var = (yj2) objK;
                    sz3 sz3VarD = yj2Var.d();
                    if (sz3VarD == null) {
                        kt2Var.e0((ft2) objK);
                    } else {
                        if (ft2Var2.m()) {
                            jt2 jt2Var = yj2Var instanceof jt2 ? (jt2) yj2Var : null;
                            Throwable thC = jt2Var != null ? jt2Var.c() : null;
                            if (thC == null) {
                                zE = sz3VarD.e(ft2Var2, 5);
                            } else if (z) {
                                ft2Var2.n(thC);
                                return yz3Var;
                            }
                        } else {
                            zE = sz3VarD.e(ft2Var2, 1);
                        }
                        if (zE) {
                            break;
                        }
                    }
                    this = kt2Var;
                    ft2Var = ft2Var2;
                } else if (z) {
                    Object objK2 = kt2Var.K();
                    ku0 ku0Var = objK2 instanceof ku0 ? (ku0) objK2 : null;
                    ft2Var2.n(ku0Var != null ? ku0Var.a : null);
                }
                return yz3Var;
            }
            bq1 bq1Var = (bq1) objK;
            boolean z3 = bq1Var.k;
            if (z3) {
                while (true) {
                    Unsafe unsafe = mx.a;
                    long j = m;
                    kt2 kt2Var2 = this;
                    ft2Var2 = ft2Var;
                    kt2Var = kt2Var2;
                    if (unsafe.compareAndSwapObject(kt2Var2, j, objK, ft2Var2)) {
                        break loop0;
                    }
                    if (unsafe.getObjectVolatile(kt2Var, j) != objK) {
                        break;
                    }
                    this = kt2Var;
                    ft2Var = ft2Var2;
                }
            } else {
                ft2Var2 = ft2Var;
                kt2Var = this;
                sz3 sz3Var = new sz3();
                if (!z3) {
                    vj2Var = sz3Var;
                    vj2Var = new vj2(sz3Var);
                }
                vj2Var = sz3Var;
                gt2.o(kt2Var, bq1Var, vj2Var);
            }
            this = kt2Var;
            ft2Var = ft2Var2;
        }
        return ft2Var2;
    }

    public final boolean R() {
        return !(K() instanceof yj2);
    }

    @Override // com.aibrowser.runtime.u21
    public final Object S(o82 o82Var, Object obj) {
        return o82Var.invoke(obj, this);
    }

    @Override // com.aibrowser.runtime.u21
    public final u21 T(u21 u21Var) {
        return t60.L(this, u21Var);
    }

    public boolean U() {
        return this instanceof l50;
    }

    public final boolean V(Object obj) {
        Object objH0;
        do {
            objH0 = h0(K(), obj);
            if (objH0 == t60.y) {
                return false;
            }
            if (objH0 == t60.z) {
                return true;
            }
        } while (objH0 == t60.A);
        n(objH0);
        return true;
    }

    public final Object W(Object obj) {
        Object objH0;
        do {
            objH0 = h0(K(), obj);
            if (objH0 == t60.y) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                ku0 ku0Var = obj instanceof ku0 ? (ku0) obj : null;
                throw new IllegalStateException(str, ku0Var != null ? ku0Var.a : null);
            }
        } while (objH0 == t60.A);
        return objH0;
    }

    @Override // com.aibrowser.runtime.bt2
    public final uo0 X(kt2 kt2Var) {
        kt2 kt2Var2;
        yj2 vj2Var;
        vo0 vo0Var = new vo0(kt2Var);
        vo0Var.n = this;
        loop0: while (true) {
            Object objK = this.K();
            if (objK instanceof bq1) {
                bq1 bq1Var = (bq1) objK;
                boolean z = bq1Var.k;
                if (z) {
                    while (true) {
                        Unsafe unsafe = mx.a;
                        long j = m;
                        kt2Var2 = this;
                        if (unsafe.compareAndSwapObject(kt2Var2, j, objK, vo0Var)) {
                            break loop0;
                        }
                        if (unsafe.getObjectVolatile(kt2Var2, j) != objK) {
                            break;
                        }
                        this = kt2Var2;
                    }
                } else {
                    kt2Var2 = this;
                    sz3 sz3Var = new sz3();
                    if (!z) {
                        vj2Var = sz3Var;
                        vj2Var = new vj2(sz3Var);
                    }
                    vj2Var = sz3Var;
                    gt2.o(kt2Var2, bq1Var, vj2Var);
                }
                this = kt2Var2;
            } else {
                kt2Var2 = this;
                boolean z2 = objK instanceof yj2;
                yz3 yz3Var = yz3.k;
                Throwable thC = null;
                if (!z2) {
                    Object objK2 = kt2Var2.K();
                    ku0 ku0Var = objK2 instanceof ku0 ? (ku0) objK2 : null;
                    vo0Var.n(ku0Var != null ? ku0Var.a : null);
                    return yz3Var;
                }
                sz3 sz3VarD = ((yj2) objK).d();
                if (sz3VarD != null) {
                    if (sz3VarD.e(vo0Var, 7)) {
                        break;
                    }
                    boolean zE = sz3VarD.e(vo0Var, 3);
                    Object objK3 = kt2Var2.K();
                    if (objK3 instanceof jt2) {
                        thC = ((jt2) objK3).c();
                    } else {
                        ku0 ku0Var2 = objK3 instanceof ku0 ? (ku0) objK3 : null;
                        if (ku0Var2 != null) {
                            thC = ku0Var2.a;
                        }
                    }
                    vo0Var.n(thC);
                    if (zE) {
                        break;
                    }
                    return yz3Var;
                }
                kt2Var2.e0((ft2) objK);
                this = kt2Var2;
            }
        }
        return vo0Var;
    }

    public String Y() {
        return getClass().getSimpleName();
    }

    @Override // com.aibrowser.runtime.bt2, com.aibrowser.runtime.en0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new ct2(y(), null, this);
        }
        u(cancellationException);
    }

    public final void a0(sz3 sz3Var, Throwable th) {
        sz3Var.e(new ef3(4), 4);
        Object objH = sz3Var.h();
        objH.getClass();
        lu0 lu0Var = null;
        for (di3 di3VarI = (di3) objH; !di3VarI.equals(sz3Var); di3VarI = di3VarI.i()) {
            if ((di3VarI instanceof ft2) && ((ft2) di3VarI).m()) {
                try {
                    ((ft2) di3VarI).n(th);
                } catch (Throwable th2) {
                    if (lu0Var != null) {
                        oh8.a(lu0Var, th2);
                    } else {
                        lu0Var = new lu0("Exception in completion handler " + di3VarI + " for " + this, th2);
                    }
                }
            }
        }
        if (lu0Var != null) {
            N(lu0Var);
        }
        v(th);
    }

    @Override // com.aibrowser.runtime.bt2
    public boolean b() {
        Object objK = K();
        return (objK instanceof yj2) && ((yj2) objK).b();
    }

    @Override // com.aibrowser.runtime.u21
    public final s21 b0(t21 t21Var) {
        return t60.z(this, t21Var);
    }

    public final void e0(ft2 ft2Var) {
        ft2 ft2Var2;
        kt2 kt2Var;
        sz3 sz3Var = new sz3();
        Unsafe unsafe = mx.a;
        unsafe.putObjectVolatile(sz3Var, di3.l, ft2Var);
        long j = di3.k;
        unsafe.putObjectVolatile(sz3Var, j, ft2Var);
        loop0: while (true) {
            if (ft2Var.h() != ft2Var) {
                ft2Var2 = ft2Var;
                break;
            }
            while (true) {
                Unsafe unsafe2 = mx.a;
                ft2Var2 = ft2Var;
                if (unsafe2.compareAndSwapObject(ft2Var2, di3.k, ft2Var, sz3Var)) {
                    sz3Var.g(ft2Var2);
                    break loop0;
                }
                kt2Var = this;
                ft2Var = ft2Var2;
                if (unsafe2.getObjectVolatile(ft2Var2, j) != ft2Var2) {
                    break;
                } else {
                    this = kt2Var;
                }
            }
            this = kt2Var;
        }
        di3 di3VarI = ft2Var2.i();
        while (true) {
            Unsafe unsafe3 = mx.a;
            long j2 = m;
            kt2 kt2Var2 = this;
            if (unsafe3.compareAndSwapObject(kt2Var2, j2, ft2Var2, di3VarI) || unsafe3.getObjectVolatile(kt2Var2, j2) != ft2Var2) {
                return;
            } else {
                this = kt2Var2;
            }
        }
    }

    public final int f0(Object obj) {
        Unsafe unsafe;
        Unsafe unsafe2;
        boolean z = obj instanceof bq1;
        long j = m;
        if (z) {
            if (((bq1) obj).k) {
                return 0;
            }
            bq1 bq1Var = t60.E;
            do {
                unsafe2 = mx.a;
                if (unsafe2.compareAndSwapObject(this, m, obj, bq1Var)) {
                    d0();
                    return 1;
                }
            } while (unsafe2.getObjectVolatile(this, j) == obj);
            return -1;
        }
        if (!(obj instanceof vj2)) {
            return 0;
        }
        sz3 sz3Var = ((vj2) obj).k;
        do {
            unsafe = mx.a;
            if (unsafe.compareAndSwapObject(this, m, obj, sz3Var)) {
                d0();
                return 1;
            }
        } while (unsafe.getObjectVolatile(this, j) == obj);
        return -1;
    }

    @Override // com.aibrowser.runtime.s21
    public final t21 getKey() {
        return lr0.G;
    }

    public final Object h0(Object obj, Object obj2) {
        if (!(obj instanceof yj2)) {
            return t60.y;
        }
        if ((!(obj instanceof bq1) && !(obj instanceof ft2)) || (obj instanceof vo0) || (obj2 instanceof ku0)) {
            kt2 kt2Var = this;
            yj2 yj2Var = (yj2) obj;
            sz3 sz3VarI = kt2Var.I(yj2Var);
            if (sz3VarI == null) {
                return t60.A;
            }
            jt2 jt2Var = yj2Var instanceof jt2 ? (jt2) yj2Var : null;
            if (jt2Var == null) {
                jt2Var = new jt2(sz3VarI, null);
            }
            jt2 jt2Var2 = jt2Var;
            synchronized (jt2Var2) {
                if (jt2Var2.f()) {
                    return t60.y;
                }
                mx.a.putIntVolatile(jt2Var2, jt2.m, 1);
                if (jt2Var2 != yj2Var) {
                    while (true) {
                        Unsafe unsafe = mx.a;
                        long j = m;
                        kt2 kt2Var2 = kt2Var;
                        kt2Var = kt2Var2;
                        if (unsafe.compareAndSwapObject(kt2Var2, j, yj2Var, jt2Var2)) {
                            break;
                        }
                        if (unsafe.getObjectVolatile(kt2Var, j) != yj2Var) {
                            return t60.A;
                        }
                    }
                }
                boolean zE = jt2Var2.e();
                ku0 ku0Var = obj2 instanceof ku0 ? (ku0) obj2 : null;
                if (ku0Var != null) {
                    jt2Var2.a(ku0Var.a);
                }
                Throwable thC = zE ? null : jt2Var2.c();
                if (thC != null) {
                    kt2Var.a0(sz3VarI, thC);
                }
                vo0 vo0VarZ = Z(sz3VarI);
                if (vo0VarZ != null && kt2Var.i0(jt2Var2, vo0VarZ, obj2)) {
                    return t60.z;
                }
                sz3VarI.e(new ef3(2), 2);
                vo0 vo0VarZ2 = Z(sz3VarI);
                return (vo0VarZ2 == null || !kt2Var.i0(jt2Var2, vo0VarZ2, obj2)) ? kt2Var.C(jt2Var2, obj2) : t60.z;
            }
        }
        yj2 yj2Var2 = (yj2) obj;
        Object bk2Var = obj2 instanceof yj2 ? new bk2((yj2) obj2) : obj2;
        while (true) {
            Unsafe unsafe2 = mx.a;
            long j2 = m;
            kt2 kt2Var3 = this;
            if (unsafe2.compareAndSwapObject(kt2Var3, j2, yj2Var2, bk2Var)) {
                kt2Var3.c0(obj2);
                kt2Var3.A(yj2Var2, obj2);
                return obj2;
            }
            if (unsafe2.getObjectVolatile(kt2Var3, j2) != yj2Var2) {
                return t60.A;
            }
            this = kt2Var3;
        }
    }

    public final boolean i0(jt2 jt2Var, vo0 vo0Var, Object obj) {
        while (vo0Var.o.Q(false, new it2(this, jt2Var, vo0Var, obj)) == yz3.k) {
            vo0Var = Z(vo0Var);
            if (vo0Var == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.bt2
    public final boolean isCancelled() {
        Object objK = K();
        if (objK instanceof ku0) {
            return true;
        }
        return (objK instanceof jt2) && ((jt2) objK).e();
    }

    @Override // com.aibrowser.runtime.bt2
    public final gj1 j(k82 k82Var) {
        return Q(true, new kq2(k82Var));
    }

    @Override // com.aibrowser.runtime.bt2
    public final Object m(h11 h11Var) {
        Object objK;
        nm6 nm6Var;
        do {
            objK = K();
            boolean z = objK instanceof yj2;
            nm6Var = nm6.a;
            if (!z) {
                et2.s(h11Var.getContext());
                return nm6Var;
            }
        } while (f0(objK) < 0);
        jl0 jl0Var = new jl0(1, vp2.n(h11Var));
        jl0Var.t();
        jl0Var.w(new el0(et2.D(this, new d65(jl0Var)), (byte) 1));
        Object objP = jl0Var.p();
        e31 e31Var = e31.k;
        if (objP != e31Var) {
            objP = nm6Var;
        }
        return objP == e31Var ? objP : nm6Var;
    }

    public void o(Object obj) {
        n(obj);
    }

    public final Object p(h11 h11Var) throws Throwable {
        Object objK;
        do {
            objK = K();
            if (!(objK instanceof yj2)) {
                if (objK instanceof ku0) {
                    throw ((ku0) objK).a;
                }
                return t60.V(objK);
            }
        } while (f0(objK) < 0);
        ht2 ht2Var = new ht2(vp2.n(h11Var), this);
        ht2Var.t();
        ht2Var.w(new el0(et2.D(this, new c65(ht2Var)), (byte) 1));
        return ht2Var.p();
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v10 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062 A[Catch: all -> 0x005f, TRY_ENTER, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x006b A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:24:0x0049, B:26:0x0058, B:31:0x0062, B:33:0x006b, B:34:0x006f), top: B:82:0x0049 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c7 A[LOOP:2: B:53:0x00ae->B:60:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:82:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0048 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x003e, please report this as an issue */
    public final boolean s(Object obj) {
        kt2 kt2Var;
        Throwable thB;
        Object objK;
        Throwable thC;
        nv5 nv5Var;
        Object objH0;
        yj2 yj2Var;
        sz3 sz3VarI;
        jt2 jt2Var;
        Unsafe unsafe;
        long j;
        Object objH1 = t60.y;
        if (H()) {
            do {
                Object objK2 = K();
                if (!(objK2 instanceof yj2) || ((objK2 instanceof jt2) && ((jt2) objK2).f())) {
                    objH1 = t60.y;
                    break;
                }
                objH1 = h0(objK2, new ku0(B(obj), false));
            } while (objH1 == t60.A);
            if (objH1 != t60.z) {
                if (objH1 == t60.y) {
                    thB = null;
                    loop1: while (true) {
                        objK = this.K();
                        if (objK instanceof jt2) {
                            if (objK instanceof yj2) {
                                if (thB == null) {
                                    thB = this.B(obj);
                                }
                                yj2Var = (yj2) objK;
                                if (yj2Var.b()) {
                                    sz3VarI = this.I(yj2Var);
                                    if (sz3VarI == null) {
                                        kt2Var = this;
                                    } else {
                                        jt2Var = new jt2(sz3VarI, thB);
                                        while (true) {
                                            unsafe = mx.a;
                                            j = m;
                                            kt2Var = this;
                                            if (unsafe.compareAndSwapObject(kt2Var, j, yj2Var, jt2Var)) {
                                                kt2Var.a0(sz3VarI, thB);
                                                objH0 = t60.y;
                                            } else if (unsafe.getObjectVolatile(kt2Var, j) != yj2Var) {
                                                this = kt2Var;
                                            }
                                        }
                                    }
                                    this = kt2Var;
                                } else {
                                    kt2Var = this;
                                    objH0 = kt2Var.h0(objK, new ku0(thB, false));
                                    if (objH0 != t60.y) {
                                        lw.i("Cannot happen in ", objK);
                                        return false;
                                    }
                                    if (objH0 != t60.A) {
                                        this = kt2Var;
                                    }
                                }
                            } else {
                                kt2Var = this;
                                objH0 = t60.B;
                            }
                            objH1 = objH0;
                            break;
                        }
                        synchronized (objK) {
                            if (mx.a.getObjectVolatile((jt2) objK, jt2.l) == t60.C) {
                                nv5Var = t60.B;
                            } else {
                                boolean zE = ((jt2) objK).e();
                                if (thB == null) {
                                    thB = this.B(obj);
                                }
                                ((jt2) objK).a(thB);
                                thC = zE ? null : ((jt2) objK).c();
                                if (thC != null) {
                                    this.a0(((jt2) objK).k, thC);
                                }
                                nv5Var = t60.y;
                            }
                        }
                        kt2Var = this;
                        objH1 = nv5Var;
                        break;
                    }
                }
                kt2Var = this;
                if (objH1 != t60.y && objH1 != t60.z) {
                    if (objH1 == t60.B) {
                        return false;
                    }
                    kt2Var.n(objH1);
                    return true;
                }
            }
        } else {
            if (objH1 == t60.y) {
                thB = null;
                loop1: while (true) {
                    objK = this.K();
                    if (objK instanceof jt2) {
                        if (objK instanceof yj2) {
                            if (thB == null) {
                                thB = this.B(obj);
                            }
                            yj2Var = (yj2) objK;
                            if (yj2Var.b()) {
                                sz3VarI = this.I(yj2Var);
                                if (sz3VarI == null) {
                                    kt2Var = this;
                                } else {
                                    jt2Var = new jt2(sz3VarI, thB);
                                    while (true) {
                                        unsafe = mx.a;
                                        j = m;
                                        kt2Var = this;
                                        if (unsafe.compareAndSwapObject(kt2Var, j, yj2Var, jt2Var)) {
                                            kt2Var.a0(sz3VarI, thB);
                                            objH0 = t60.y;
                                        } else if (unsafe.getObjectVolatile(kt2Var, j) != yj2Var) {
                                            this = kt2Var;
                                        }
                                    }
                                }
                                this = kt2Var;
                            } else {
                                kt2Var = this;
                                objH0 = kt2Var.h0(objK, new ku0(thB, false));
                                if (objH0 != t60.y) {
                                    lw.i("Cannot happen in ", objK);
                                    return false;
                                }
                                if (objH0 != t60.A) {
                                    this = kt2Var;
                                }
                            }
                        } else {
                            kt2Var = this;
                            objH0 = t60.B;
                        }
                        objH1 = objH0;
                        break;
                    }
                    synchronized (objK) {
                        if (mx.a.getObjectVolatile((jt2) objK, jt2.l) == t60.C) {
                            nv5Var = t60.B;
                        } else {
                            boolean zE2 = ((jt2) objK).e();
                            if (thB == null) {
                                thB = this.B(obj);
                            }
                            ((jt2) objK).a(thB);
                            if (zE2) {
                            }
                            if (thC != null) {
                                this.a0(((jt2) objK).k, thC);
                            }
                            nv5Var = t60.y;
                        }
                        kt2Var = this;
                        objH1 = nv5Var;
                        break;
                    }
                }
            }
            kt2Var = this;
            if (objH1 != t60.y) {
                if (objH1 == t60.B) {
                    return false;
                }
                kt2Var.n(objH1);
                return true;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.bt2
    public final boolean start() {
        int iF0;
        do {
            iF0 = f0(K());
            if (iF0 == 0) {
                return false;
            }
        } while (iF0 != 1);
        return true;
    }

    @Override // com.aibrowser.runtime.bt2
    public final CancellationException t() {
        CancellationException cancellationException;
        Object objK = K();
        if (objK instanceof jt2) {
            Throwable thC = ((jt2) objK).c();
            if (thC == null) {
                lw.i("Job is still new or active: ", this);
                return null;
            }
            String strConcat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
            return cancellationException == null ? new ct2(strConcat, thC, this) : cancellationException;
        }
        if (objK instanceof yj2) {
            lw.i("Job is still new or active: ", this);
            return null;
        }
        if (!(objK instanceof ku0)) {
            return new ct2(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((ku0) objK).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new ct2(y(), th, this) : cancellationException;
    }

    public final String toString() {
        return (Y() + '{' + g0(K()) + '}') + '@' + b91.z(this);
    }

    public void u(CancellationException cancellationException) {
        s(cancellationException);
    }

    public final boolean v(Throwable th) {
        if (U()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        uo0 uo0Var = (uo0) mx.a.getObjectVolatile(this, l);
        if (uo0Var == null || uo0Var == yz3.k) {
            return z;
        }
        return uo0Var.c(th) || z;
    }

    public String y() {
        return "Job was cancelled";
    }

    public boolean z(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && F();
    }

    public void d0() {
    }

    public void N(lu0 lu0Var) {
        throw lu0Var;
    }

    public void c0(Object obj) {
    }

    public void n(Object obj) {
    }
}
