package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tp8 {
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(rd3 rd3Var, h11 h11Var) throws Throwable {
        yd3 yd3Var;
        rd3 rd3Var2;
        m15 m15Var;
        Throwable th;
        nd3 nd3Var;
        nd3 nd3Var2;
        if (h11Var instanceof yd3) {
            yd3Var = (yd3) h11Var;
            int i = yd3Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yd3Var.n = i - Integer.MIN_VALUE;
            } else {
                yd3Var = new yd3(h11Var);
            }
        } else {
            yd3Var = new yd3(h11Var);
        }
        Object obj = yd3Var.m;
        int i2 = yd3Var.n;
        nm6 nm6Var = nm6.a;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m15Var = yd3Var.l;
            rd3Var2 = yd3Var.k;
            try {
                et2.M(obj);
                nd3Var2 = (nd3) m15Var.k;
                if (nd3Var2 != null) {
                    rd3Var2.f(nd3Var2);
                }
                return nm6Var;
            } catch (Throwable th2) {
                th = th2;
                nd3Var = (nd3) m15Var.k;
                if (nd3Var != null) {
                    rd3Var2.f(nd3Var);
                }
                throw th;
            }
        }
        et2.M(obj);
        if (rd3Var.i.compareTo(cd3.n) >= 0) {
            return nm6Var;
        }
        m15 m15Var2 = new m15();
        try {
            yd3Var.k = rd3Var;
            yd3Var.l = m15Var2;
            yd3Var.n = 1;
            jl0 jl0Var = new jl0(1, vp2.n(yd3Var));
            jl0Var.t();
            zd3 zd3Var = new zd3(jl0Var);
            m15Var2.k = zd3Var;
            rd3Var.a(zd3Var);
            Object objP = jl0Var.p();
            e31 e31Var = e31.k;
            if (objP == e31Var) {
                return e31Var;
            }
            rd3Var2 = rd3Var;
            m15Var = m15Var2;
            nd3Var2 = (nd3) m15Var.k;
            if (nd3Var2 != null) {
                rd3Var2.f(nd3Var2);
            }
            return nm6Var;
        } catch (Throwable th3) {
            rd3Var2 = rd3Var;
            m15Var = m15Var2;
            th = th3;
            nd3Var = (nd3) m15Var.k;
            if (nd3Var != null) {
                rd3Var2.f(nd3Var);
            }
            throw th;
        }
    }
}
