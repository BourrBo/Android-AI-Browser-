package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h33 implements fk0 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ jl0 l;

    public /* synthetic */ h33(jl0 jl0Var, byte b) {
        this.k = b;
        this.l = jl0Var;
    }

    @Override // com.aibrowser.runtime.fk0
    public final void g(tj0 tj0Var, Throwable th) throws ni1 {
        byte b = this.k;
        jl0 jl0Var = this.l;
        switch (b) {
            case 0:
                jl0Var.resumeWith(new a65(th));
                break;
            default:
                jl0Var.resumeWith(new a65(th));
                break;
        }
    }

    @Override // com.aibrowser.runtime.fk0
    public final void l(tj0 tj0Var, s55 s55Var) throws ni1 {
        byte b = this.k;
        jl0 jl0Var = this.l;
        switch (b) {
            case 0:
                if (!s55Var.a.A) {
                    jl0Var.resumeWith(new a65(new lu0(s55Var)));
                } else {
                    Object obj = s55Var.b;
                    if (obj != null) {
                        jl0Var.resumeWith(obj);
                    } else {
                        t45 t45VarM = tj0Var.m();
                        t45VarM.getClass();
                        gy2 gy2VarB = f35.a.b(iq2.class);
                        Object objCast = hw2.m(gy2VarB).cast(t45VarM.e.a(gy2VarB));
                        objCast.getClass();
                        jl0Var.resumeWith(new a65(new p43("Response from " + u16.class.getName() + '.' + ((iq2) objCast).b.getName() + " was null but response body type was declared as non-null")));
                    }
                }
                break;
            default:
                jl0Var.resumeWith(s55Var);
                break;
        }
    }
}
