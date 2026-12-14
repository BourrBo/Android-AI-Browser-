package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z76 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ d86 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z76(d86 d86Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = d86Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        d86 d86Var = this.m;
        switch (b) {
            case 0:
                return new z76(d86Var, g11Var, (byte) 0);
            case 1:
                return new z76(d86Var, g11Var, (byte) 1);
            case 2:
                return new z76(d86Var, g11Var, (byte) 2);
            case 3:
                return new z76(d86Var, g11Var, (byte) 3);
            case 4:
                return new z76(d86Var, g11Var, (byte) 4);
            default:
                return new z76(d86Var, g11Var, (byte) 5);
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                return ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 1:
                return ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 2:
                return ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 3:
                return ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            case 4:
                return ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
            default:
                ((z76) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                return e31.k;
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d86 d86Var = this.m;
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
                ra6 ra6Var = d86Var.C;
                this.l = true;
                ra6Var.c(true, this);
                return nm6Var == e31Var ? e31Var : nm6Var;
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
                ra6 ra6Var2 = d86Var.C;
                this.l = true;
                ra6Var2.d(this);
                return nm6Var == e31Var ? e31Var : nm6Var;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    ra6 ra6Var3 = d86Var.C;
                    this.l = true;
                    return ra6Var3.u(false, this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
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
                this.l = true;
                Object objF0 = new sj3(t60.v(fo2.B(new w76(d86Var, (byte) 7)), 1), (byte) 21).f0(new lg(d86Var, (byte) 14), this);
                if (objF0 != e31Var) {
                    objF0 = nm6Var;
                }
                return objF0 == e31Var ? e31Var : nm6Var;
            case 4:
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    ra6 ra6Var4 = d86Var.C;
                    this.l = true;
                    return ra6Var4.A(this) == e31Var ? e31Var : nm6Var;
                }
                if (z5) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z6 = this.l;
                if (z6) {
                    if (!z6) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        et2.M(obj);
                        bv1.t();
                    }
                    return null;
                }
                et2.M(obj);
                r12 r12Var = new r12((byte) 25, null, d86Var);
                this.l = true;
                no4.a(d86Var, r12Var, this);
                return e31Var;
        }
    }
}
