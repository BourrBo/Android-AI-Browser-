package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l0 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ um4 l;

    public /* synthetic */ l0(um4 um4Var, byte b) {
        this.k = b;
        this.l = um4Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        um4 um4Var = this.l;
        tm4 tm4Var = (tm4) obj;
        switch (b) {
            case 0:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case 1:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case 2:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case 3:
                tm4.f(tm4Var, um4Var, 0, 0);
                break;
            case 4:
                if (tm4Var.c() == p53.k || tm4Var.d() == 0) {
                    tm4Var.e(um4Var);
                    um4Var.h0(vn2.c(0L, um4Var.o), 0.0f, null);
                } else {
                    long jD = ((long) (tm4Var.d() - um4Var.k)) << 32;
                    tm4Var.e(um4Var);
                    um4Var.h0(vn2.c(jD, um4Var.o), 0.0f, null);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                tm4.f(tm4Var, um4Var, 0, 0);
                break;
            default:
                tm4.f(tm4Var, um4Var, 0, 0);
                break;
        }
        return nm6Var;
    }
}
