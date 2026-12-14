package com.aibrowser.runtime;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xj0 {
    public final sj0 a;

    public /* synthetic */ xj0(sj0 sj0Var) {
        this.a = sj0Var;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object a(sj0 sj0Var, ty3 ty3Var, o82 o82Var, h11 h11Var) {
        wj0 wj0Var;
        o82 o82Var2;
        Closeable closeable;
        Throwable th;
        Closeable closeable2;
        if (h11Var instanceof wj0) {
            wj0Var = (wj0) h11Var;
            int i = wj0Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                wj0Var.n = i - Integer.MIN_VALUE;
            } else {
                wj0Var = new wj0(h11Var);
            }
        } else {
            wj0Var = new wj0(h11Var);
        }
        Object objC = wj0Var.m;
        int i2 = wj0Var.n;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(objC);
            wj0Var.k = o82Var;
            wj0Var.l = sj0Var;
            wj0Var.n = 1;
            objC = eb8.c(ty3Var, wj0Var);
            if (objC != e31Var) {
            }
            return e31Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeable2 = (Closeable) wj0Var.l;
                try {
                    et2.M(objC);
                    t60.r(closeable2, null);
                    return objC;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        t60.r(closeable2, th);
                        throw th3;
                    }
                }
            }
            o82Var2 = wj0Var.k;
            et2.M(objC);
            closeable = (Closeable) objC;
            try {
                uy3 uy3VarB = eb8.b((t55) closeable);
                wj0Var.k = null;
                wj0Var.l = closeable;
                wj0Var.n = 3;
                objC = o82Var2.invoke(uy3VarB, wj0Var);
                if (objC != e31Var) {
                    closeable2 = closeable;
                    t60.r(closeable2, null);
                    return objC;
                }
                return e31Var;
            } catch (Throwable th4) {
                th = th4;
                closeable2 = closeable;
                throw th;
            }
        }
        sj0Var = (sj0) wj0Var.l;
        o82Var = wj0Var.k;
        et2.M(objC);
        sz4 sz4VarA = sj0Var.a((t45) objC);
        wj0Var.k = o82Var;
        wj0Var.l = null;
        wj0Var.n = 2;
        jl0 jl0Var = new jl0(1, vp2.n(wj0Var));
        jl0Var.t();
        jl0Var.v(new m(sz4VarA, (byte) 10));
        sz4VarA.d(new al0(jl0Var));
        objC = jl0Var.p();
        if (objC != e31Var) {
            o82Var2 = o82Var;
            closeable = (Closeable) objC;
            uy3 uy3VarB2 = eb8.b((t55) closeable);
            wj0Var.k = null;
            wj0Var.l = closeable;
            wj0Var.n = 3;
            objC = o82Var2.invoke(uy3VarB2, wj0Var);
            if (objC != e31Var) {
                closeable2 = closeable;
                t60.r(closeable2, null);
                return objC;
            }
        }
        return e31Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xj0) {
            return qp2.o(this.a, ((xj0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.a + ")";
    }
}
