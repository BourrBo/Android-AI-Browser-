package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xz4 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ zz4 m;
    public final /* synthetic */ yi2 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xz4(zz4 zz4Var, yi2 yi2Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = zz4Var;
        this.n = yi2Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        yi2 yi2Var = this.n;
        zz4 zz4Var = this.m;
        switch (b) {
            case 0:
                return new xz4(zz4Var, yi2Var, g11Var, (byte) 0);
            default:
                return new xz4(zz4Var, yi2Var, g11Var, (byte) 1);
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
        return ((xz4) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        yi2 yi2Var = this.n;
        zz4 zz4Var = this.m;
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
                this.l = true;
                int i = zz4.f;
                Object objA = zz4Var.a(yi2Var, 0, this);
                return objA == e31Var ? e31Var : objA;
            default:
                boolean z2 = this.l;
                if (z2) {
                    if (z2) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                this.l = true;
                int i2 = zz4.f;
                Object objA2 = zz4Var.a(yi2Var, 1, this);
                return objA2 == e31Var ? e31Var : objA2;
        }
    }
}
