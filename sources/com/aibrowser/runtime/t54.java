package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class t54 extends l64 {
    public static final t54 d;
    public static final t54 e;
    public static final t54 f;
    public static final t54 g;
    public final /* synthetic */ byte c;

    static {
        int i = 1;
        d = new t54(i, 2, (byte) 0);
        int i2 = 1;
        e = new t54(i2, i2, (byte) 1);
        f = new t54(i, 2, (byte) 2);
        int i3 = 1;
        g = new t54(i3, i3, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t54(int i, int i2, byte b) {
        super(i, i2);
        this.c = b;
    }

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        switch (this.c) {
            case 0:
                Object objA = ((z72) zr0Var.c(0)).a();
                t92 t92Var = (t92) zr0Var.c(1);
                int iB = zr0Var.b(0);
                t92Var.getClass();
                eu5Var.T(eu5Var.c(t92Var), objA);
                dwVar.r(iB, objA);
                dwVar.l(objA);
                break;
            case 1:
                t92 t92Var2 = (t92) zr0Var.c(0);
                int iB2 = zr0Var.b(0);
                dwVar.q();
                t92Var2.getClass();
                dwVar.j(iB2, eu5Var.C(eu5Var.c(t92Var2)));
                break;
            case 2:
                Object objC = zr0Var.c(0);
                t92 t92Var3 = (t92) zr0Var.c(1);
                int iB3 = zr0Var.b(0);
                if (objC instanceof ea2) {
                    ea2 ea2Var = (ea2) objC;
                    v35Var.e.b(ea2Var);
                    v35Var.d.a(ea2Var);
                }
                Object objJ = eu5Var.J(eu5Var.c(t92Var3), iB3, objC);
                if (objJ instanceof ea2) {
                    v35Var.e((ea2) objJ);
                } else if (objJ instanceof s05) {
                    ((s05) objJ).c();
                }
                break;
            default:
                Object objC2 = zr0Var.c(0);
                int iB4 = zr0Var.b(0);
                if (objC2 instanceof ea2) {
                    ea2 ea2Var2 = (ea2) objC2;
                    v35Var.e.b(ea2Var2);
                    v35Var.d.a(ea2Var2);
                }
                Object objJ2 = eu5Var.J(eu5Var.t, iB4, objC2);
                if (objJ2 instanceof ea2) {
                    v35Var.e((ea2) objJ2);
                } else if (objJ2 instanceof s05) {
                    ((s05) objJ2).c();
                }
                break;
        }
    }

    @Override // com.aibrowser.runtime.l64
    public t92 b(zr0 zr0Var) {
        switch (this.c) {
            case 0:
                return (t92) zr0Var.c(1);
            case 1:
                return (t92) zr0Var.c(0);
            default:
                return super.b(zr0Var);
        }
    }
}
