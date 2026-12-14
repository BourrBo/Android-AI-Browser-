package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mt implements k82 {
    public final /* synthetic */ byte k = 1;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    public /* synthetic */ mt(mw3 mw3Var, boolean z) {
        this.m = mw3Var;
        this.l = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        boolean z = this.l;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                ct ctVar = (ct) obj2;
                an anVar = (an) obj;
                anVar.getClass();
                if (z) {
                    yt0 yt0Var = ctVar.a;
                    k76 k76VarJ = yt0Var.j();
                    try {
                        k76VarJ.c(0, anVar.l, k76VarJ.l.length());
                        yt0Var.a(k76VarJ);
                    } finally {
                        yt0Var.c();
                    }
                }
                return Boolean.valueOf(z);
            default:
                mw3 mw3Var = (mw3) obj2;
                mw3Var.f(z);
                return new a10((wd3) obj, mw3Var, (byte) 1);
        }
    }

    public /* synthetic */ mt(boolean z, ct ctVar) {
        this.l = z;
        this.m = ctVar;
    }
}
