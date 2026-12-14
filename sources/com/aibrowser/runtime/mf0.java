package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mf0 extends ft4 {
    public static final mf0 c = new mf0(qf0.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        jf0 jf0Var = (jf0) obj;
        jf0Var.getClass();
        byte bA = kx0Var.A(this.b, i);
        jf0Var.b(jf0Var.d() + 1);
        byte[] bArr = jf0Var.a;
        int i2 = jf0Var.b;
        jf0Var.b = i2 + 1;
        bArr[i2] = bA;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        jf0 jf0Var = new jf0();
        jf0Var.a = bArr;
        jf0Var.b = bArr.length;
        jf0Var.b(10);
        return jf0Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new byte[0];
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        heVar.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            byte b = bArr[i2];
            heVar.E(this.b, i2);
            heVar.B(b);
        }
    }
}
