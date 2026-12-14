package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a9 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ e9 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a9(e9 e9Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = e9Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        e9 e9Var = this.m;
        switch (b) {
            case 0:
                return new a9(e9Var, g11Var, (byte) 0);
            default:
                return new a9(e9Var, g11Var, (byte) 1);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                ((a9) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((a9) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return e31Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        e9 e9Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                mz4 mz4Var = ((m44) e9Var.c).h;
                z8 z8Var = new z8(e9Var, (byte) 0);
                this.l = true;
                if (mz4Var.k.f0(z8Var, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
            default:
                boolean z2 = this.l;
                if (z2) {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                    }
                    return null;
                }
                et2.M(obj);
                mz4 mz4Var2 = e9Var.d.b;
                z8 z8Var2 = new z8(e9Var, (byte) 1);
                this.l = true;
                if (mz4Var2.k.f0(z8Var2, this) == e31Var) {
                    return e31Var;
                }
                bv1.t();
                return null;
        }
    }
}
