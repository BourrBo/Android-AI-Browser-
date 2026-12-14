package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pa6 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public final /* synthetic */ ra6 m;
    public final /* synthetic */ fp4 n;
    public final /* synthetic */ boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa6(fp4 fp4Var, ra6 ra6Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.n = fp4Var;
        this.m = ra6Var;
        this.o = z;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        boolean z = this.o;
        fp4 fp4Var = this.n;
        ra6 ra6Var = this.m;
        switch (b) {
            case 0:
                return new pa6(fp4Var, ra6Var, z, g11Var);
            default:
                return new pa6(ra6Var, fp4Var, z, g11Var);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((pa6) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        boolean z = this.o;
        fp4 fp4Var = this.n;
        ra6 ra6Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                qh0 qh0Var = new qh0(ra6Var, z, (byte) 5);
                m20 m20Var = new m20(ra6Var, (byte) 6);
                this.l = true;
                Object objJ = he.j(fp4Var, new vs4(qh0Var, m20Var, null), this);
                if (objJ != e31Var) {
                    objJ = nm6Var;
                }
                return objJ == e31Var ? e31Var : nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    return ra6Var.g(fp4Var, z, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa6(ra6 ra6Var, fp4 fp4Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.m = ra6Var;
        this.n = fp4Var;
        this.o = z;
    }
}
