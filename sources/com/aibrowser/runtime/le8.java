package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class le8 {
    public static final u21 a(x75 x75Var, boolean z, h11 h11Var) {
        rf6 rf6Var = (rf6) h11Var.getContext().b0(rf6.l);
        u21 u21Var = rf6Var != null ? rf6Var.k : null;
        if (!x75Var.j()) {
            e11 e11Var = x75Var.a;
            if (e11Var == null) {
                qp2.m0("coroutineScope");
                throw null;
            }
            u21 u21Var2 = e11Var.k;
            if (u21Var == null) {
                u21Var = iq1.k;
            }
            return u21Var2.T(u21Var);
        }
        if (u21Var != null) {
            e11 e11Var2 = x75Var.a;
            if (e11Var2 != null) {
                return e11Var2.k.T(u21Var);
            }
            qp2.m0("coroutineScope");
            throw null;
        }
        if (z) {
            u21 u21Var3 = x75Var.b;
            if (u21Var3 != null) {
                return u21Var3;
            }
            qp2.m0("transactionContext");
            throw null;
        }
        e11 e11Var3 = x75Var.a;
        if (e11Var3 != null) {
            return e11Var3.k;
        }
        qp2.m0("coroutineScope");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(x75 x75Var, ng5 ng5Var, h11 h11Var) throws Throwable {
        k41 k41Var;
        if (h11Var instanceof k41) {
            k41Var = (k41) h11Var;
            int i = k41Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                k41Var.n = i - Integer.MIN_VALUE;
            } else {
                k41Var = new k41(h11Var);
            }
        } else {
            k41Var = new k41(h11Var);
        }
        Object objA = k41Var.m;
        int i2 = k41Var.n;
        byte b = 1;
        g11 g11Var = null;
        Object obj = e31.k;
        if (i2 == 0) {
            et2.M(objA);
            byte b2 = 0;
            if (x75Var.j()) {
                n41 n41Var = new n41(b2, g11Var, ng5Var, x75Var);
                k41Var.n = 1;
                Object objS = y75.S(k41Var, n41Var, x75Var);
                if (objS != obj) {
                    return objS;
                }
            } else if (x75Var.j() && x75Var.l() && x75Var.k()) {
                m41 m41Var = new m41(b, g11Var, ng5Var, x75Var);
                k41Var.n = 2;
                Object objM = x75Var.m(false, m41Var, k41Var);
                if (objM != obj) {
                    return objM;
                }
            } else {
                k41Var.k = x75Var;
                k41Var.l = ng5Var;
                k41Var.n = 3;
                objA = a(x75Var, true, k41Var);
                if (objA != obj) {
                }
            }
        }
        if (i2 == 1) {
            et2.M(objA);
            return objA;
        }
        if (i2 == 2) {
            et2.M(objA);
            return objA;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                et2.M(objA);
                return objA;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ng5Var = k41Var.l;
        x75Var = k41Var.k;
        et2.M(objA);
        w wVar = new w((g11) null, ng5Var, x75Var);
        k41Var.k = null;
        k41Var.l = null;
        k41Var.n = 4;
        Object objO0 = qp2.o0((u21) objA, wVar, k41Var);
        return objO0 == obj ? obj : objO0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object c(g11 g11Var, k82 k82Var, x75 x75Var, boolean z, boolean z2) {
        p41 p41Var;
        boolean z3;
        k82 k82Var2;
        x75 x75Var2;
        boolean z4;
        if (g11Var instanceof p41) {
            p41Var = (p41) g11Var;
            int i = p41Var.p;
            if ((i & Integer.MIN_VALUE) != 0) {
                p41Var.p = i - Integer.MIN_VALUE;
            } else {
                p41Var = new p41(g11Var);
            }
        } else {
            p41Var = new p41(g11Var);
        }
        p41 p41Var2 = p41Var;
        Object obj = p41Var2.o;
        int i2 = p41Var2.p;
        e31 e31Var = e31.k;
        if (i2 == 0) {
            et2.M(obj);
            if (x75Var.j() && x75Var.l() && x75Var.k()) {
                q41 q41Var = new q41(null, k82Var, x75Var, z2, z);
                p41Var2.p = 1;
                Object objM = x75Var.m(z, q41Var, p41Var2);
                if (objM != e31Var) {
                    return objM;
                }
            } else {
                z3 = z2;
                p41Var2.k = x75Var;
                p41Var2.l = k82Var;
                p41Var2.m = z;
                p41Var2.n = z3;
                p41Var2.p = 2;
                u21 u21VarA = a(x75Var, z3, p41Var2);
                if (u21VarA != e31Var) {
                    k82Var2 = k82Var;
                    x75Var2 = x75Var;
                    obj = u21VarA;
                    z4 = z;
                }
            }
        }
        if (i2 == 1) {
            et2.M(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                et2.M(obj);
                return obj;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z3 = p41Var2.n;
        boolean z5 = p41Var2.m;
        k82 k82Var3 = p41Var2.l;
        x75 x75Var3 = p41Var2.k;
        et2.M(obj);
        z4 = z5;
        k82Var2 = k82Var3;
        x75Var2 = x75Var3;
        o41 o41Var = new o41(null, k82Var2, x75Var2, z4, z3);
        p41Var2.k = null;
        p41Var2.l = null;
        p41Var2.p = 3;
        Object objO0 = qp2.o0((u21) obj, o41Var, p41Var2);
        return objO0 == e31Var ? e31Var : objO0;
    }
}
