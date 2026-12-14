package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class j43 implements z72 {
    public final /* synthetic */ byte k;
    public final l43 l;

    public /* synthetic */ j43(l43 l43Var, byte b) {
        this.k = b;
        this.l = l43Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        l43 l43Var = this.l;
        switch (b) {
            case 0:
                return new k43(l43Var);
            default:
                return l43Var.U();
        }
    }
}
