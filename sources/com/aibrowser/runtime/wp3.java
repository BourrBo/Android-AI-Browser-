package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wp3 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ xq5 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wp3(xq5 xq5Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.m = xq5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        xq5 xq5Var = this.m;
        switch (b) {
            case 0:
                return new wp3(xq5Var, g11Var, (byte) 0);
            case 1:
                return new wp3(xq5Var, g11Var, (byte) 1);
            case 2:
                return new wp3(xq5Var, g11Var, (byte) 2);
            case 3:
                return new wp3(xq5Var, g11Var, (byte) 3);
            case 4:
                return new wp3(xq5Var, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new wp3(xq5Var, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new wp3(xq5Var, g11Var, (byte) 6);
            default:
                return new wp3(xq5Var, g11Var, (byte) 7);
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
        }
        return ((wp3) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        xq5 xq5Var = this.m;
        e31 e31Var = e31.k;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (!z) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.e(this) == e31Var ? e31Var : nm6Var;
                }
                if (z) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.l;
                if (!z2) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.c(this) == e31Var ? e31Var : nm6Var;
                }
                if (z2) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.f(this) == e31Var ? e31Var : nm6Var;
                }
                if (z3) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.l;
                if (!z4) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.c(this) == e31Var ? e31Var : nm6Var;
                }
                if (z4) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.b(this) == e31Var ? e31Var : nm6Var;
                }
                if (z5) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                boolean z6 = this.l;
                if (!z6) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.f(this) == e31Var ? e31Var : nm6Var;
                }
                if (z6) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.l;
                if (!z7) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.b(this) == e31Var ? e31Var : nm6Var;
                }
                if (z7) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z8 = this.l;
                if (!z8) {
                    et2.M(obj);
                    this.l = true;
                    return xq5Var.e(this) == e31Var ? e31Var : nm6Var;
                }
                if (z8) {
                    et2.M(obj);
                    return nm6Var;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
