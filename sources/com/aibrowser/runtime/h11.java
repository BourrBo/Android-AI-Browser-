package com.aibrowser.runtime;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h11 extends s10 {
    private final u21 _context;
    private transient g11<Object> intercepted;

    public h11(g11 g11Var) {
        this(g11Var, g11Var != null ? g11Var.getContext() : null);
    }

    @Override // com.aibrowser.runtime.g11
    public u21 getContext() {
        u21 u21Var = this._context;
        u21Var.getClass();
        return u21Var;
    }

    public final g11<Object> intercepted() {
        g11<Object> g11Var = this.intercepted;
        if (g11Var != null) {
            return g11Var;
        }
        w21 w21Var = (w21) getContext().b0(hq3.m);
        g11<Object> oi1Var = w21Var != null ? new oi1(w21Var, this) : this;
        this.intercepted = oi1Var;
        return oi1Var;
    }

    @Override // com.aibrowser.runtime.s10
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        g11<Object> g11Var = this.intercepted;
        if (g11Var != null && g11Var != this) {
            s21 s21VarB0 = getContext().b0(hq3.m);
            s21VarB0.getClass();
            oi1 oi1Var = (oi1) g11Var;
            do {
                unsafe = mx.a;
                j = oi1.r;
            } while (unsafe.getObjectVolatile(oi1Var, j) == he.d);
            Object objectVolatile = unsafe.getObjectVolatile(oi1Var, j);
            jl0 jl0Var = objectVolatile instanceof jl0 ? (jl0) objectVolatile : null;
            if (jl0Var != null) {
                jl0Var.m();
            }
        }
        this.intercepted = ju0.l;
    }

    public h11(g11 g11Var, u21 u21Var) {
        super(g11Var);
        this._context = u21Var;
    }
}
