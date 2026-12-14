package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wu5 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public final /* synthetic */ boolean m;
    public Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu5(al alVar, boolean z, qx5 qx5Var, z72 z72Var, g11 g11Var) {
        super(2, g11Var);
        this.n = alVar;
        this.m = z;
        this.o = qx5Var;
        this.p = z72Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.p;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                return new wu5((al) this.n, this.m, (qx5) obj3, (z72) obj2, g11Var);
            default:
                return new wu5((ku3) obj3, this.m, (gt3) obj2, g11Var);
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
        return ((wu5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.p;
        boolean z = this.m;
        e31 e31Var = e31.k;
        Object obj3 = this.o;
        switch (b) {
            case 0:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    al alVar = (al) this.n;
                    float f = z ? 1.0f : 0.0f;
                    this.l = true;
                    if (al.a(alVar, new Float(f), (qx5) obj3, this, 12) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                ((z72) obj2).a();
                return nm6Var;
            default:
                ku3 ku3Var = (ku3) obj3;
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    at4 at4Var = (at4) ku3Var.getValue();
                    if (at4Var == null) {
                        return nm6Var;
                    }
                    gt3 gt3Var = (gt3) obj2;
                    mo2 bt4Var = z ? new bt4(at4Var) : new zs4(at4Var);
                    if (gt3Var != null) {
                        this.n = ku3Var;
                        this.l = true;
                        if (gt3Var.a(bt4Var, this) == e31Var) {
                            return e31Var;
                        }
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ku3Var = (ku3) this.n;
                    et2.M(obj);
                }
                ku3Var.setValue(null);
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wu5(ku3 ku3Var, boolean z, gt3 gt3Var, g11 g11Var) {
        super(2, g11Var);
        this.o = ku3Var;
        this.m = z;
        this.p = gt3Var;
    }
}
