package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea6 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ k82 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea6(byte b, g11 g11Var, k82 k82Var) {
        super(2, g11Var);
        this.k = b;
        this.m = k82Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        k82 k82Var = this.m;
        switch (b) {
            case 0:
                return new ea6((byte) 0, g11Var, k82Var);
            default:
                return new ea6((byte) 1, g11Var, k82Var);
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
        return ((ea6) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    return k82Var.A(this) == e31Var ? e31Var : nm6Var;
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
                    this.l = true;
                    return k82Var.A(this) == e31Var ? e31Var : nm6Var;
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
