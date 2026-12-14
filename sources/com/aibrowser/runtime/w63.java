package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w63 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x63 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w63(x63 x63Var, Object obj, byte b) {
        this.a = b;
        this.b = x63Var;
        this.c = obj;
    }

    public o63 b() {
        x63 x63Var = this.b;
        i63 i63Var = (i63) x63Var.t.g(this.c);
        if (i63Var != null) {
            return (o63) x63Var.p.g(i63Var);
        }
        return null;
    }

    public final boolean c() {
        nk4 nk4Var;
        switch (this.a) {
            case 0:
                return true;
            default:
                o63 o63VarB = b();
                if (o63VarB == null || (nk4Var = o63VarB.f) == null) {
                    return true;
                }
                return nk4Var.f();
        }
    }

    private final void a() {
    }
}
