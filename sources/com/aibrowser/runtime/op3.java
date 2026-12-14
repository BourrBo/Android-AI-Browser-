package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class op3 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ pp3 m;
    public final /* synthetic */ t00 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ op3(pp3 pp3Var, t00 t00Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = pp3Var;
        this.n = t00Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        t00 t00Var = this.n;
        pp3 pp3Var = this.m;
        switch (b) {
            case 0:
                return new op3(pp3Var, t00Var, g11Var, (byte) 0);
            default:
                return new op3(pp3Var, t00Var, g11Var, (byte) 1);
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
        return ((op3) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        t00 t00Var = this.n;
        pp3 pp3Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                al alVar = pp3Var.e;
                Float f = new Float(c10.a.a(t00Var.c));
                this.l = true;
                return alVar.e(this, f) == e31Var ? e31Var : nm6Var;
            default:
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
                al alVar2 = pp3Var.e;
                Float f2 = new Float(c10.a.a(t00Var.c));
                this.l = true;
                return alVar2.e(this, f2) == e31Var ? e31Var : nm6Var;
        }
    }
}
