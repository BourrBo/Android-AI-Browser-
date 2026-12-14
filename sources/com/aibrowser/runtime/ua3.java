package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ua3 extends x26 implements o82 {
    public final /* synthetic */ byte k = 1;
    public boolean l;
    public /* synthetic */ int m;
    public final /* synthetic */ kq3 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua3(va3 va3Var, int i, g11 g11Var) {
        super(2, g11Var);
        this.n = va3Var;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        kq3 kq3Var = this.n;
        switch (b) {
            case 0:
                return new ua3((va3) kq3Var, this.m, g11Var);
            default:
                ua3 ua3Var = new ua3((r76) kq3Var, g11Var);
                ua3Var.m = ((Number) obj).intValue();
                return ua3Var;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                return ((ua3) create((d31) obj, (g11) obj2)).invokeSuspend(nm6Var);
            default:
                return ((ua3) create(Integer.valueOf(((Number) obj).intValue()), (g11) obj2)).invokeSuspend(nm6Var);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        d41 d41Var;
        byte b = this.k;
        kq3 kq3Var = this.n;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    oa3 oa3Var = ((va3) kq3Var).z;
                    int i = this.m;
                    this.l = true;
                    if (oa3Var.f(i, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            default:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    if (Math.abs(this.m) == 1 && (d41Var = ((r76) kq3Var).L) != null) {
                        this.l = true;
                        Object objE = qp2.E(new tu((byte) 4, null, d41Var), this);
                        if (objE != e31Var) {
                            objE = nm6Var;
                        }
                        if (objE == e31Var) {
                            return e31Var;
                        }
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua3(r76 r76Var, g11 g11Var) {
        super(2, g11Var);
        this.n = r76Var;
    }
}
