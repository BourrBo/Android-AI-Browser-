package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ag4 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public cg4 l;
    public bv3 m;
    public bg4 n;
    public byte o;
    public final /* synthetic */ bg4 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ag4(bg4 bg4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.p = bg4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        bg4 bg4Var = this.p;
        switch (b) {
            case 0:
                return new ag4(bg4Var, g11Var, (byte) 0);
            default:
                return new ag4(bg4Var, g11Var, (byte) 1);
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
        return ((ag4) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        cg4 cg4Var;
        bv3 bv3Var;
        cg4 cg4Var2;
        bv3 bv3Var2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        bg4 bg4Var = this.p;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                byte b2 = this.o;
                try {
                    if (b2 == 0) {
                        et2.M(obj);
                        cg4Var = bg4Var.i;
                        bv3Var = cg4Var.a;
                        this.l = cg4Var;
                        this.m = bv3Var;
                        this.n = bg4Var;
                        this.o = (byte) 1;
                        if (bv3Var.a(this) != e31Var) {
                        }
                        return e31Var;
                    }
                    if (b2 != 1) {
                        if (b2 == 2) {
                            et2.M(obj);
                            return nm6Var;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bg4Var = this.n;
                    bv3Var = this.m;
                    cg4Var = this.l;
                    et2.M(obj);
                    eg4 eg4Var = cg4Var.b;
                    x12 x12Var = new x12(new dg4(eg4Var, null, (byte) 1), rl3.y(eg4Var.h));
                    bv3Var.b(null);
                    this.l = null;
                    this.m = null;
                    this.n = null;
                    this.o = (byte) 2;
                    if (bg4Var.a(x12Var, ng3.l, this) != e31Var) {
                        return nm6Var;
                    }
                    return e31Var;
                } catch (Throwable th) {
                    bv3Var.b(null);
                    throw th;
                }
            default:
                byte b3 = this.o;
                try {
                    if (b3 == 0) {
                        et2.M(obj);
                        cg4Var2 = bg4Var.i;
                        bv3Var2 = cg4Var2.a;
                        this.l = cg4Var2;
                        this.m = bv3Var2;
                        this.n = bg4Var;
                        this.o = (byte) 1;
                        if (bv3Var2.a(this) != e31Var) {
                        }
                        return e31Var;
                    }
                    if (b3 != 1) {
                        if (b3 == 2) {
                            et2.M(obj);
                            return nm6Var;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    bg4Var = this.n;
                    bv3Var2 = this.m;
                    cg4Var2 = this.l;
                    et2.M(obj);
                    eg4 eg4Var2 = cg4Var2.b;
                    x12 x12Var2 = new x12(new dg4(eg4Var2, null, (byte) 0), rl3.y(eg4Var2.i));
                    bv3Var2.b(null);
                    this.l = null;
                    this.m = null;
                    this.n = null;
                    this.o = (byte) 2;
                    if (bg4Var.a(x12Var2, ng3.m, this) != e31Var) {
                        return nm6Var;
                    }
                    return e31Var;
                } catch (Throwable th2) {
                    bv3Var2.b(null);
                    throw th2;
                }
        }
    }
}
