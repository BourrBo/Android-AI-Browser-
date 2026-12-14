package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oi1 extends qi1 implements f31, g11 {
    public static final /* synthetic */ long r = mx.a.objectFieldOffset(oi1.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final w21 n;
    public final h11 o;
    public Object p;
    public final Object q;

    public oi1(w21 w21Var, h11 h11Var) {
        super(-1);
        this.n = w21Var;
        this.o = h11Var;
        this.p = he.c;
        this.q = y75.P(h11Var.getContext());
    }

    @Override // com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        return this.o;
    }

    @Override // com.aibrowser.runtime.g11
    public final u21 getContext() {
        return this.o.getContext();
    }

    @Override // com.aibrowser.runtime.qi1
    public final Object h() {
        Object obj = this.p;
        this.p = he.c;
        return obj;
    }

    @Override // com.aibrowser.runtime.g11
    public final void resumeWith(Object obj) throws ni1 {
        Throwable thA = b65.a(obj);
        Object ku0Var = thA == null ? obj : new ku0(thA, false);
        h11 h11Var = this.o;
        u21 context = h11Var.getContext();
        w21 w21Var = this.n;
        if (he.i0(w21Var, context)) {
            this.p = ku0Var;
            this.m = 0;
            he.h0(w21Var, h11Var.getContext(), this);
            return;
        }
        dv1 dv1VarA = zc6.a();
        if (dv1VarA.m >= 4294967296L) {
            this.p = ku0Var;
            this.m = 0;
            dv1VarA.j0(this);
            return;
        }
        dv1VarA.k0(true);
        try {
            u21 context2 = h11Var.getContext();
            Object objQ = y75.Q(context2, this.q);
            try {
                h11Var.resumeWith(obj);
                y75.K(context2, objQ);
                while (dv1VarA.m0()) {
                }
            } catch (Throwable th) {
                y75.K(context2, objQ);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                f(th2);
            } finally {
                dv1VarA.i0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.n + ", " + b91.S(this.o) + ']';
    }

    @Override // com.aibrowser.runtime.qi1
    public final g11 c() {
        return this;
    }
}
