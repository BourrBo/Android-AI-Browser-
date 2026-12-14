package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class e43 implements z72 {
    public final /* synthetic */ byte k;
    public final f43 l;

    public /* synthetic */ e43(f43 f43Var, byte b) {
        this.k = b;
        this.l = f43Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        switch (this.k) {
            case 0:
                f43 f43Var = this.l;
                r23 r23Var = f43Var.V().p.i;
                if (r23Var == null) {
                    return new eb1(f43Var.V());
                }
                return new a43(f43Var, r23Var, f43Var.V().r().size(), qz2.n, (xj6) f43Var.V().t.getValue());
            default:
                return xo8.a(this.l, false);
        }
    }
}
