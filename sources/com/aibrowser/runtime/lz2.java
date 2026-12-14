package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class lz2 implements z72 {
    public final /* synthetic */ byte k;
    public final pz2 l;

    public /* synthetic */ lz2(pz2 pz2Var, byte b) {
        this.k = b;
        this.l = pz2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        pz2 pz2Var = this.l;
        switch (b) {
            case 0:
                return new oz2(pz2Var);
            default:
                return dn7.a(pz2Var.l);
        }
    }
}
