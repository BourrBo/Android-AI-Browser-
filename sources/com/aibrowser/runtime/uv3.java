package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uv3 implements ld3 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ uv3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.ld3
    public final void b(od3 od3Var, bd3 bd3Var) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                wv3 wv3Var = (wv3) obj;
                wv3Var.q = bd3Var.a();
                if (wv3Var.c != null) {
                    for (pv3 pv3Var : is0.k1(wv3Var.f)) {
                        pv3Var.getClass();
                        pv3Var.n = bd3Var.a();
                        pv3Var.c();
                    }
                }
                break;
            default:
                ic5 ic5Var = (ic5) obj;
                if (bd3Var == bd3.ON_START) {
                    ic5Var.h = true;
                } else if (bd3Var == bd3.ON_STOP) {
                    ic5Var.h = false;
                }
                break;
        }
    }
}
