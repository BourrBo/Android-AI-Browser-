package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ek5 implements fl0, fk5, ut6 {
    public static final /* synthetic */ long p = mx.a.objectFieldOffset(ek5.class.getDeclaredField("state$volatile"));
    public final u21 k;
    public Object m;
    private volatile /* synthetic */ Object state$volatile = et7.a;
    public ArrayList l = new ArrayList(2);
    public int n = -1;
    public Object o = et7.d;

    public ek5(u21 u21Var) {
        this.k = u21Var;
    }

    @Override // com.aibrowser.runtime.ut6
    public final void a(yj5 yj5Var, int i) {
        this.m = yj5Var;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.fl0
    public final void b(Throwable th) {
        ek5 ek5Var;
        while (true) {
            Unsafe unsafe = mx.a;
            long j = p;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == et7.b) {
                return;
            }
            while (true) {
                Unsafe unsafe2 = mx.a;
                ek5Var = this;
                if (unsafe2.compareAndSwapObject(ek5Var, p, objectVolatile, et7.c)) {
                    ArrayList arrayList = ek5Var.l;
                    if (arrayList == null) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ck5) it.next()).a();
                    }
                    ek5Var.o = et7.d;
                    ek5Var.l = null;
                    return;
                }
                if (unsafe2.getObjectVolatile(ek5Var, j) != objectVolatile) {
                    break;
                } else {
                    this = ek5Var;
                }
            }
            this = ek5Var;
        }
    }

    public final Object c(h11 h11Var) {
        Unsafe unsafe = mx.a;
        long j = p;
        Object objectVolatile = unsafe.getObjectVolatile(this, j);
        objectVolatile.getClass();
        ck5 ck5Var = (ck5) objectVolatile;
        Object obj = ck5Var.d;
        Object obj2 = this.o;
        ArrayList<ck5> arrayList = this.l;
        if (arrayList != null) {
            for (ck5 ck5Var2 : arrayList) {
                if (ck5Var2 != ck5Var) {
                    ck5Var2.a();
                }
            }
            mx.a.putObjectVolatile(this, j, et7.b);
            this.o = et7.d;
            this.l = null;
        }
        Object objF = ck5Var.c.f(ck5Var.a, obj, obj2);
        g11 g11Var = ck5Var.e;
        return obj == et7.e ? ((k82) g11Var).A(h11Var) : ((o82) g11Var).invoke(objF, h11Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object d(h11 h11Var) {
        dk5 dk5Var;
        Object obj;
        jl0 jl0Var;
        Unsafe unsafe;
        if (h11Var instanceof dk5) {
            dk5Var = (dk5) h11Var;
            int i = dk5Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                dk5Var.m = i - Integer.MIN_VALUE;
            } else {
                dk5Var = new dk5(this, h11Var);
            }
        } else {
            dk5Var = new dk5(this, h11Var);
        }
        dk5 dk5Var2 = dk5Var;
        Object obj2 = dk5Var2.k;
        int i2 = dk5Var2.m;
        Object obj3 = e31.k;
        if (i2 == 0) {
            et2.M(obj2);
            dk5Var2.m = 1;
            jl0 jl0Var2 = new jl0(1, vp2.n(dk5Var2));
            jl0Var2.t();
            loop0: while (true) {
                Unsafe unsafe2 = mx.a;
                long j = p;
                Object objectVolatile = unsafe2.getObjectVolatile(this, j);
                obj = nm6.a;
                jl0 jl0Var3 = jl0Var2;
                nv5 nv5Var = et7.a;
                if (objectVolatile == nv5Var) {
                    jl0 jl0Var4 = jl0Var3;
                    while (true) {
                        Unsafe unsafe3 = mx.a;
                        jl0Var = jl0Var4;
                        if (unsafe3.compareAndSwapObject(this, p, objectVolatile, jl0Var4)) {
                            jl0Var.w(this);
                            break loop0;
                        }
                        if (unsafe3.getObjectVolatile(this, j) != objectVolatile) {
                            break;
                        }
                        jl0Var4 = jl0Var;
                    }
                    jl0Var2 = jl0Var;
                } else {
                    jl0Var = jl0Var3;
                    if (!(objectVolatile instanceof List)) {
                        if (!(objectVolatile instanceof ck5)) {
                            lw.i("unexpected state: ", objectVolatile);
                            return null;
                        }
                        ck5 ck5Var = (ck5) objectVolatile;
                        Object obj4 = this.o;
                        p82 p82Var = ck5Var.f;
                        jl0Var.g(obj, p82Var != null ? (p82) p82Var.f(this, ck5Var.d, obj4) : null);
                        break;
                    }
                    do {
                        unsafe = mx.a;
                        if (unsafe.compareAndSwapObject(this, p, objectVolatile, nv5Var)) {
                            Iterator it = ((Iterable) objectVolatile).iterator();
                            while (it.hasNext()) {
                                ck5 ck5VarE = e(it.next());
                                ck5VarE.getClass();
                                ck5VarE.g = null;
                                ck5VarE.h = -1;
                                f(ck5VarE, true);
                            }
                            break;
                        }
                    } while (unsafe.getObjectVolatile(this, j) == objectVolatile);
                    jl0Var2 = jl0Var;
                }
            }
            Object objP = jl0Var.p();
            if (objP == obj3) {
                obj = objP;
            }
            if (obj != obj3) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                et2.M(obj2);
                return obj2;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj2);
        dk5Var2.m = 2;
        Object objC = c(dk5Var2);
        return objC == obj3 ? obj3 : objC;
    }

    public final ck5 e(Object obj) {
        ArrayList arrayList = this.l;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        for (Object obj3 : arrayList) {
            if (((ck5) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        ck5 ck5Var = (ck5) obj2;
        if (ck5Var != null) {
            return ck5Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(ck5 ck5Var, boolean z) {
        Object obj = ck5Var.a;
        Unsafe unsafe = mx.a;
        long j = p;
        if (unsafe.getObjectVolatile(this, j) instanceof ck5) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.l;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((ck5) it.next()).a == obj) {
                        zu3.g("Cannot use select clauses on the same object: ", obj);
                        return;
                    }
                }
            }
        }
        ck5Var.b.f(obj, this, ck5Var.d);
        if (this.o != et7.d) {
            mx.a.putObjectVolatile(this, j, ck5Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.l;
            arrayList2.getClass();
            arrayList2.add(ck5Var);
        }
        ck5Var.g = this.m;
        ck5Var.h = this.n;
        this.m = null;
        this.n = -1;
    }

    public final boolean g(Object obj, Object obj2) {
        return i(obj, obj2) == 0;
    }

    public final ei6 h(rd0 rd0Var) {
        int i = i(rd0Var, nm6.a);
        if (i == 0) {
            return ei6.k;
        }
        if (i == 1) {
            return ei6.l;
        }
        if (i == 2) {
            return ei6.m;
        }
        if (i == 3) {
            return ei6.n;
        }
        zu3.d(i, "Unexpected internal result: ");
        return null;
    }

    public final int i(Object obj, Object obj2) {
        ek5 ek5Var;
        Unsafe unsafe;
        Unsafe unsafe2;
        while (true) {
            Unsafe unsafe3 = mx.a;
            long j = p;
            Object objectVolatile = unsafe3.getObjectVolatile(this, j);
            if (objectVolatile instanceof il0) {
                ck5 ck5VarE = this.e(obj);
                if (ck5VarE != null) {
                    p82 p82Var = ck5VarE.f;
                    p82 p82Var2 = p82Var != null ? (p82) p82Var.f(this, ck5VarE.d, obj2) : null;
                    while (true) {
                        Unsafe unsafe4 = mx.a;
                        ek5Var = this;
                        if (unsafe4.compareAndSwapObject(ek5Var, p, objectVolatile, ck5VarE)) {
                            il0 il0Var = (il0) objectVolatile;
                            ek5Var.o = obj2;
                            nv5 nv5VarK = il0Var.k(nm6.a, p82Var2);
                            if (nv5VarK == null) {
                                ek5Var.o = et7.d;
                                return 2;
                            }
                            il0Var.r(nv5VarK);
                            return 0;
                        }
                        if (unsafe4.getObjectVolatile(ek5Var, j) != objectVolatile) {
                            break;
                        }
                        this = ek5Var;
                    }
                } else {
                    continue;
                }
            } else {
                ek5Var = this;
                if (qp2.o(objectVolatile, et7.b) || (objectVolatile instanceof ck5)) {
                    return 3;
                }
                if (qp2.o(objectVolatile, et7.c)) {
                    return 2;
                }
                if (qp2.o(objectVolatile, et7.a)) {
                    List listV = qp2.V(obj);
                    do {
                        unsafe2 = mx.a;
                        if (unsafe2.compareAndSwapObject(ek5Var, p, objectVolatile, listV)) {
                            return 1;
                        }
                    } while (unsafe2.getObjectVolatile(ek5Var, j) == objectVolatile);
                } else {
                    if (!(objectVolatile instanceof List)) {
                        lw.i("Unexpected state: ", objectVolatile);
                        return 0;
                    }
                    ArrayList arrayListU0 = is0.U0((Collection) objectVolatile, obj);
                    do {
                        unsafe = mx.a;
                        if (unsafe.compareAndSwapObject(ek5Var, p, objectVolatile, arrayListU0)) {
                            return 1;
                        }
                    } while (unsafe.getObjectVolatile(ek5Var, j) == objectVolatile);
                }
            }
            this = ek5Var;
        }
    }
}
