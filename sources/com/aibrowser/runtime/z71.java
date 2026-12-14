package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class z71 extends o0 {
    public final /* synthetic */ byte a;
    public final fj0 b;

    public /* synthetic */ z71(fj0 fj0Var, byte b) {
        this.a = b;
        this.b = fj0Var;
    }

    @Override // com.aibrowser.runtime.o0
    public final fj0 a() {
        byte b = this.a;
        return this.b;
    }

    @Override // com.aibrowser.runtime.o0
    public final s11 b() {
        switch (this.a) {
            case 0:
                return b81.a;
            case 1:
                return xg3.c;
            default:
                return wy6.a;
        }
    }

    @Override // com.aibrowser.runtime.o0
    public final Object d(s11 s11Var) {
        switch (this.a) {
            case 0:
                x71 x71Var = (x71) s11Var;
                x71Var.getClass();
                return new w71(x71Var);
            case 1:
                zj2 zj2Var = (zj2) s11Var;
                zj2Var.getClass();
                return zj2Var.c();
            default:
                dk2 dk2Var = (dk2) s11Var;
                dk2Var.getClass();
                Integer num = dk2Var.a;
                wy6.a("year", num);
                int iIntValue = num.intValue();
                Integer num2 = dk2Var.b;
                wy6.a("monthNumber", num2);
                return new qy6(iIntValue, num2.intValue());
        }
    }
}
