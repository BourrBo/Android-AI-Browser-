package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ af5 m;
    public /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v1(af5 af5Var, long j, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = af5Var;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                v1 v1Var = new v1(this.m, g11Var);
                v1Var.n = ((c34) obj).a;
                return v1Var;
            case 1:
                return new v1(this.m, this.n, g11Var, (byte) 1);
            case 2:
                return new v1(this.m, this.n, g11Var, (byte) 2);
            default:
                return new v1(this.m, this.n, g11Var, (byte) 3);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                long j = ((c34) obj).a;
                v1 v1Var = new v1(this.m, (g11) obj2);
                v1Var.n = j;
                return v1Var.invokeSuspend(nm6Var);
            case 1:
                return ((v1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            case 2:
                return ((v1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((v1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        af5 af5Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                long j = this.n;
                this.l = true;
                Object objB = ue5.b(af5Var.b0, j, this);
                return objB == e31Var ? e31Var : objB;
            case 1:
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
                hf5 hf5Var = af5Var.b0;
                ze5 ze5Var = new ze5(this.n, null);
                this.l = true;
                return hf5Var.g(qu3.l, ze5Var, this) == e31Var ? e31Var : nm6Var;
            case 2:
                boolean z3 = this.l;
                if (z3) {
                    if (z3) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                hf5 hf5Var2 = af5Var.b0;
                long j2 = this.n;
                this.l = true;
                return hf5Var2.c(j2, true, this) == e31Var ? e31Var : nm6Var;
            default:
                boolean z4 = this.l;
                if (z4) {
                    if (z4) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                hf5 hf5Var3 = af5Var.b0;
                long j3 = this.n;
                this.l = true;
                return hf5Var3.c(j3, false, this) == e31Var ? e31Var : nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(af5 af5Var, g11 g11Var) {
        super(2, g11Var);
        this.k = (byte) 0;
        this.m = af5Var;
    }
}
