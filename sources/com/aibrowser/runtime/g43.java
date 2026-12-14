package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class g43 implements z72 {
    public final /* synthetic */ byte k;
    public final i43 l;

    public /* synthetic */ g43(i43 i43Var, byte b) {
        this.k = b;
        this.l = i43Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        i43 i43Var = this.l;
        switch (b) {
            case 0:
                return new h43(i43Var);
            default:
                return cn7.b(i43Var, i43Var.U());
        }
    }
}
