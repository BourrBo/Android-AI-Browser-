package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k21 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ fp4 m;
    public final /* synthetic */ i76 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k21(fp4 fp4Var, i76 i76Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = fp4Var;
        this.n = i76Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        switch (this.k) {
            case 0:
                return new k21(this.m, this.n, g11Var, (byte) 0);
            case 1:
                return new k21(this.m, this.n, g11Var, (byte) 1);
            default:
                return new k21(this.m, this.n, g11Var, (byte) 2);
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
            case 1:
                break;
        }
        return ((k21) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        fp4 fp4Var = this.m;
        final i76 i76Var = this.n;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        final byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    if (eq8.a(fp4Var, i76Var, this) == e31Var) {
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
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    Object objJ = he.j(fp4Var, new xi3(i76Var, null), this);
                    if (objJ != e31Var) {
                        objJ = nm6Var;
                    }
                    if (objJ == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z2) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
            default:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    final byte b3 = 0;
                    Object objF = cm1.f(this.m, new vi3(i76Var, (byte) 0), new z72() { // from class: com.aibrowser.runtime.wi3
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b3;
                            nm6 nm6Var2 = nm6.a;
                            i76 i76Var2 = i76Var;
                            switch (b4) {
                                case 0:
                                    i76Var2.b();
                                    break;
                                default:
                                    i76Var2.onCancel();
                                    break;
                            }
                            return nm6Var2;
                        }
                    }, new z72() { // from class: com.aibrowser.runtime.wi3
                        @Override // com.aibrowser.runtime.z72
                        public final Object a() {
                            byte b4 = b2;
                            nm6 nm6Var2 = nm6.a;
                            i76 i76Var2 = i76Var;
                            switch (b4) {
                                case 0:
                                    i76Var2.b();
                                    break;
                                default:
                                    i76Var2.onCancel();
                                    break;
                            }
                            return nm6Var2;
                        }
                    }, new ik3(i76Var, (byte) 23), this);
                    if (objF != e31Var) {
                        objF = nm6Var;
                    }
                    if (objF == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z3) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                return nm6Var;
        }
    }
}
