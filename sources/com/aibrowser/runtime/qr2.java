package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class qr2 implements z72 {
    public final /* synthetic */ byte k;
    public final yy2 l;

    public /* synthetic */ qr2(yy2 yy2Var, byte b) {
        this.k = b;
        this.l = yy2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        yy2 yy2Var = this.l;
        switch (b) {
            case 0:
                yy2Var.getClass();
                return uy2.a((oy2) yy2Var);
            case 1:
                return vq3.a(yy2Var.a());
            default:
                yy2Var.getClass();
                return uy2.a((oy2) yy2Var);
        }
    }
}
