package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xe5 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ af5 l;

    public /* synthetic */ xe5(af5 af5Var, byte b) {
        this.k = b;
        this.l = af5Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        af5 af5Var = this.l;
        switch (b) {
            case 0:
                return Boolean.valueOf(af5Var.x);
            default:
                w32 w32Var = af5Var.d0;
                if (!w32Var.k.x) {
                    return null;
                }
                s32 s32VarJ1 = w32Var.j1();
                if (!s32VarJ1.a()) {
                    return null;
                }
                if (s32VarJ1.b()) {
                    return w32Var.h1(null);
                }
                w32 w32VarF = ((k32) ((sd) t60.R(w32Var)).getFocusOwner()).f();
                if (w32VarF != null) {
                    return w32VarF.h1(t60.P(w32Var));
                }
                return null;
        }
    }
}
