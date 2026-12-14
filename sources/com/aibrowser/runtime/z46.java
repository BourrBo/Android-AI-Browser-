package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z46 extends x26 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ys4 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z46(ys4 ys4Var, g11 g11Var, byte b) {
        super(2, g11Var);
        this.k = b;
        this.l = ys4Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        ys4 ys4Var = this.l;
        switch (b) {
            case 0:
                return new z46(ys4Var, g11Var, (byte) 0);
            case 1:
                return new z46(ys4Var, g11Var, (byte) 1);
            case 2:
                return new z46(ys4Var, g11Var, (byte) 2);
            case 3:
                return new z46(ys4Var, g11Var, (byte) 3);
            case 4:
                return new z46(ys4Var, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new z46(ys4Var, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new z46(ys4Var, g11Var, (byte) 6);
            default:
                return new z46(ys4Var, g11Var, (byte) 7);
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
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case 1:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case 2:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case 3:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case 4:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
            default:
                ((z46) create(d31Var, g11Var)).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ys4 ys4Var = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                ys4Var.b();
                break;
            case 1:
                et2.M(obj);
                ys4Var.c();
                break;
            case 2:
                et2.M(obj);
                ys4Var.c();
                break;
            case 3:
                et2.M(obj);
                ys4Var.b();
                break;
            case 4:
                et2.M(obj);
                ys4Var.c();
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                et2.M(obj);
                ys4Var.c();
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                et2.M(obj);
                ys4Var.b();
                break;
            default:
                et2.M(obj);
                ys4Var.c();
                break;
        }
        return nm6Var;
    }
}
