package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub3 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public byte l;
    public final /* synthetic */ tb3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub3(tb3 tb3Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = tb3Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new ub3(this.m, g11Var, (byte) 0);
            default:
                return new ub3(this.m, g11Var, (byte) 1);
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
        return ((ub3) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        tb3 tb3Var = this.m;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                byte b2 = this.l;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this.l = (byte) 1;
                Object objG = ds3.G(tb3Var.a, new r12((byte) 1, null, tb3Var), this);
                if (objG != e31Var) {
                    objG = nm6Var;
                }
                return objG == e31Var ? e31Var : nm6Var;
            default:
                byte b3 = this.l;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this.l = (byte) 1;
                Object objF0 = tb3Var.b.k.k.f0(new mj0(new lg(tb3Var, (byte) 10), (byte) 4), this);
                if (objF0 != e31Var) {
                    objF0 = nm6Var;
                }
                if (objF0 != e31Var) {
                    objF0 = nm6Var;
                }
                return objF0 == e31Var ? e31Var : nm6Var;
        }
    }
}
