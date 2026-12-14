package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kd implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ um4 l;

    public /* synthetic */ kd(um4 um4Var, byte b) {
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
                tm4.f(tm4Var, um4Var, 0, 0);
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
                tm4.k(tm4Var, um4Var, 0, 0);
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                tm4.f(tm4Var, um4Var, 0, 0);
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                tm4.f(tm4Var, um4Var, 0, 0);
                break;
            default:
                tm4.i(tm4Var, um4Var, 0, 0);
                break;
        }
        return nm6Var;
    }
}
