package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cm0 extends ek6 {
    public final /* synthetic */ byte b;
    public final ek6 c;

    public /* synthetic */ cm0(ek6 ek6Var, byte b) {
        this.b = b;
        this.c = ek6Var;
    }

    @Override // com.aibrowser.runtime.ek6
    public boolean a() {
        switch (this.b) {
            case 0:
                return this.c.a();
            default:
                return super.a();
        }
    }

    @Override // com.aibrowser.runtime.ek6
    public boolean b() {
        switch (this.b) {
            case 0:
                return true;
            default:
                return super.b();
        }
    }

    @Override // com.aibrowser.runtime.ek6
    public final wn c(wn wnVar) {
        byte b = this.b;
        ek6 ek6Var = this.c;
        wnVar.getClass();
        switch (b) {
            case 0:
                break;
        }
        return ek6Var.c(wnVar);
    }

    @Override // com.aibrowser.runtime.ek6
    public final zj6 d(s43 s43Var) {
        byte b = this.b;
        ek6 ek6Var = this.c;
        switch (b) {
            case 0:
                zj6 zj6VarD = ek6Var.d(s43Var);
                if (zj6VarD == null) {
                    return null;
                }
                pq0 pq0VarA = s43Var.o0().A();
                return ac8.a(zj6VarD, pq0VarA instanceof tj6 ? (tj6) pq0VarA : null);
            default:
                return ek6Var.d(s43Var);
        }
    }

    @Override // com.aibrowser.runtime.ek6
    public final boolean e() {
        byte b = this.b;
        ek6 ek6Var = this.c;
        switch (b) {
            case 0:
                break;
        }
        return ek6Var.e();
    }

    @Override // com.aibrowser.runtime.ek6
    public final s43 f(s43 s43Var, yp6 yp6Var) {
        byte b = this.b;
        ek6 ek6Var = this.c;
        s43Var.getClass();
        yp6Var.getClass();
        switch (b) {
            case 0:
                break;
        }
        return ek6Var.f(s43Var, yp6Var);
    }
}
