package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class rd1 implements z72 {
    public final /* synthetic */ byte k;
    public final ud1 l;

    public /* synthetic */ rd1(ud1 ud1Var, byte b) {
        this.k = b;
        this.l = ud1Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        ud1 ud1Var = this.l;
        switch (b) {
            case 0:
                return uo6.d(ud1Var.W());
            case 1:
                return ud1Var.U(true);
            default:
                return t25.e(ud1Var) ? ud1Var.U(false) : ud1Var.r();
        }
    }
}
