package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sm2 extends kq3 implements dh6 {
    public jv6 y;
    public jv6 z;

    public sm2() {
        oz1 oz1Var = rl3.P;
        this.y = oz1Var;
        this.z = oz1Var;
    }

    @Override // com.aibrowser.runtime.kq3
    public void W0() {
        fo2.E(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new rm2(this, (byte) 1));
        f1();
    }

    @Override // com.aibrowser.runtime.kq3
    public void X0() {
        this.z = this.y;
        fo2.G(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new rm2(this, (byte) 0));
    }

    @Override // com.aibrowser.runtime.kq3
    public final void Y0() {
        this.y = rl3.P;
    }

    public abstract jv6 e1(jv6 jv6Var);

    public void f1() {
        this.z = e1(this.y);
        fo2.G(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new rm2(this, (byte) 0));
    }

    @Override // com.aibrowser.runtime.dh6
    public final Object q() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
