package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class lt4 implements z72 {
    public final /* synthetic */ byte k;
    public final mt4 l;

    public /* synthetic */ lt4(mt4 mt4Var, byte b) {
        this.k = b;
        this.l = mt4Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        mt4 mt4Var = this.l;
        switch (b) {
            case 0:
                return ey5.k.a(mt4Var.k);
            default:
                return ey5.k.a(mt4Var.l);
        }
    }
}
