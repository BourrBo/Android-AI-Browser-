package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qp5 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ up5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qp5(up5 up5Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = up5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new qp5(this.m, g11Var, (byte) 0);
            default:
                return new qp5(this.m, g11Var, (byte) 1);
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
        return ((qp5) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        up5 up5Var = this.m;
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
                o oVar = up5Var.h;
                this.l = true;
                Object objG = ((qs) oVar.l).g(this);
                if (objG != e31Var) {
                    objG = nm6Var;
                }
                return objG == e31Var ? e31Var : nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    sr5 sr5Var = up5Var.f;
                    this.l = true;
                    sr5Var.getClass();
                    za1 za1Var = ui1.a;
                    obj = qp2.o0(qa1.m, new tu((byte) 16, null, sr5Var), this);
                    if (obj == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                xy5 xy5Var = up5Var.m;
                lp5 lp5VarA = lp5.a((lp5) xy5Var.getValue(), null, false, false, zBooleanValue ? po5.l : po5.o, 7);
                xy5Var.getClass();
                xy5Var.j(null, lp5VarA);
                return nm6Var;
        }
    }
}
