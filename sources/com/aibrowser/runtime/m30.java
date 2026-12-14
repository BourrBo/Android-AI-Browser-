package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m30 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ fp4 n;
    public final /* synthetic */ ff6 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m30(fp4 fp4Var, ff6 ff6Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.n = fp4Var;
        this.o = ff6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                m30 m30Var = new m30(this.n, this.o, g11Var, (byte) 0);
                m30Var.m = obj;
                return m30Var;
            default:
                m30 m30Var2 = new m30(this.n, this.o, g11Var, (byte) 1);
                m30Var2.m = obj;
                return m30Var2;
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
        return ((m30) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ff6 ff6Var = this.o;
        fp4 fp4Var = this.n;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    l30 l30Var = new l30((d31) this.m, ff6Var, null);
                    this.l = true;
                    return he.j(fp4Var, l30Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    o30 o30Var = new o30((d31) this.m, ff6Var, null);
                    this.l = true;
                    return ((f36) fp4Var).e1(o30Var, this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
