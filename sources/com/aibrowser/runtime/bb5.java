package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bb5 extends h11 implements f12 {
    public final f12 k;
    public final u21 l;
    public final int m;
    public u21 n;
    public g11 o;

    public bb5(f12 f12Var, u21 u21Var) {
        super(ju0.m, iq1.k);
        this.k = f12Var;
        this.l = u21Var;
        this.m = ((Number) u21Var.S(new tv0((byte) 27), 0)).intValue();
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        try {
            Object objE = e(g11Var, obj);
            return objE == e31.k ? objE : nm6.a;
        } catch (Throwable th) {
            this.n = new uk1(g11Var.getContext(), th);
            throw th;
        }
    }

    public final Object e(g11 g11Var, Object obj) {
        u21 context = g11Var.getContext();
        et2.s(context);
        u21 u21Var = this.n;
        if (u21Var != context) {
            if (u21Var instanceof uk1) {
                throw new IllegalStateException(k06.N("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((uk1) u21Var).l + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.S(new i0(this, (byte) 10), 0)).intValue() != this.m) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.l + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.n = context;
        }
        this.o = g11Var;
        p82 p82Var = db5.a;
        f12 f12Var = this.k;
        f12Var.getClass();
        Object objF = p82Var.f(f12Var, obj, this);
        if (!qp2.o(objF, e31.k)) {
            this.o = null;
        }
        return objF;
    }

    @Override // com.aibrowser.runtime.s10, com.aibrowser.runtime.f31
    public final f31 getCallerFrame() {
        g11 g11Var = this.o;
        if (g11Var instanceof f31) {
            return (f31) g11Var;
        }
        return null;
    }

    @Override // com.aibrowser.runtime.h11, com.aibrowser.runtime.g11
    public final u21 getContext() {
        u21 u21Var = this.n;
        return u21Var == null ? iq1.k : u21Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Throwable thA = b65.a(obj);
        if (thA != null) {
            this.n = new uk1(getContext(), thA);
        }
        g11 g11Var = this.o;
        if (g11Var != null) {
            g11Var.resumeWith(obj);
        }
        return e31.k;
    }
}
