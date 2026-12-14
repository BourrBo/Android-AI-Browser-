package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hp5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ k82 l;
    public final /* synthetic */ nj5 m;

    public /* synthetic */ hp5(k82 k82Var, nj5 nj5Var, byte b) {
        this.k = b;
        this.l = k82Var;
        this.m = nj5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        k82 k82Var = this.l;
        switch (b) {
            case 0:
                k82Var.A(nj5.a(this.m, null, ((Boolean) obj).booleanValue(), false, null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 1048573));
                break;
            case 1:
                k82Var.A(nj5.a(this.m, null, false, ((Boolean) obj).booleanValue(), null, false, false, false, null, null, false, false, null, false, false, false, false, false, null, null, 1048571));
                break;
            case 2:
                k82Var.A(nj5.a(this.m, null, false, false, null, ((Boolean) obj).booleanValue(), false, false, null, null, false, false, null, false, false, false, false, false, null, null, 1048559));
                break;
            case 3:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, ((Boolean) obj).booleanValue(), false, null, null, false, false, null, false, false, false, false, false, null, null, 1048543));
                break;
            case 4:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, ((Boolean) obj).booleanValue(), null, null, false, false, null, false, false, false, false, false, null, null, 1048511));
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, ((Boolean) obj).booleanValue(), false, null, false, false, false, false, false, null, null, 1048063));
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, ((Boolean) obj).booleanValue(), null, false, false, false, false, false, null, null, 1047551));
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, false, null, ((Boolean) obj).booleanValue(), false, false, false, false, null, null, 1044479));
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, false, null, false, ((Boolean) obj).booleanValue(), false, false, false, null, null, 1040383));
                break;
            case lo8.a /* 9 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, false, ((Boolean) obj).booleanValue(), null, null, 917503));
                break;
            case lo8.b /* 10 */:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, false, null, false, false, ((Boolean) obj).booleanValue(), false, false, null, null, 1032191));
                break;
            default:
                k82Var.A(nj5.a(this.m, null, false, false, null, false, false, false, null, null, false, false, null, false, false, false, ((Boolean) obj).booleanValue(), false, null, null, 1015807));
                break;
        }
        return nm6Var;
    }
}
