package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s96 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ y96 l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s96(y96 y96Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.l = y96Var;
        this.m = z;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new s96(this.l, this.m, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((s96) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        fr0 fr0Var;
        boolean z = this.k;
        an anVarB = null;
        nm6 nm6Var = nm6.a;
        if (z) {
            if (z) {
                et2.M(obj);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        y96 y96Var = this.l;
        if (!zb6.d(y96Var.l().b) && !(y96Var.f instanceof nj4)) {
            anVarB = z68.b(y96Var.l());
            if (this.m) {
                int iF = zb6.f(y96Var.l().b);
                y96Var.c.A(y96.b(y96Var.l().a, fo2.d(iF, iF)));
                y96Var.r(md2.k);
            }
        }
        if (anVarB != null && (fr0Var = y96Var.h) != null) {
            dr0 dr0VarB = bd8.b(anVarB);
            this.k = true;
            ((zc) fr0Var).a(dr0VarB);
            e31 e31Var = e31.k;
            if (nm6Var == e31Var) {
                return e31Var;
            }
        }
        return nm6Var;
    }
}
