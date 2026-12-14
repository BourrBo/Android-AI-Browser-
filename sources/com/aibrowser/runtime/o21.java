package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o21 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ q21 l;

    public /* synthetic */ o21(q21 q21Var, byte b) {
        this.k = b;
        this.l = q21Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        q21 q21Var = this.l;
        switch (b) {
            case 0:
                q21Var.G.e(true);
                return Boolean.TRUE;
            case 1:
                q21Var.G.a(true);
                return Boolean.TRUE;
            case 2:
                q21Var.G.c();
                return Boolean.TRUE;
            case 3:
                t60.N(q21Var);
                return nm6.a;
            case 4:
                q21Var.G.o();
                return Boolean.TRUE;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                x11 x11Var = q21Var.C.w;
                x11Var.l.r.b(q21Var.H.e);
                return Boolean.TRUE;
            default:
                uc3 uc3Var = q21Var.C;
                o32 o32Var = q21Var.I;
                if (uc3Var.b()) {
                    iw5 iw5Var = uc3Var.c;
                    if (iw5Var != null) {
                        ((mc1) iw5Var).b();
                    }
                } else {
                    o32.a(o32Var);
                }
                return Boolean.TRUE;
        }
    }
}
