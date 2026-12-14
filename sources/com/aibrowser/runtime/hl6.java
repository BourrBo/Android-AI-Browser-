package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl6 extends ft4 {
    public static final hl6 c = new hl6(il6.a);

    @Override // com.aibrowser.runtime.h0
    public final int h(Object obj) {
        return ((fl6) obj).k.length;
    }

    @Override // com.aibrowser.runtime.gs0, com.aibrowser.runtime.h0
    public final void j(kx0 kx0Var, int i, Object obj) {
        gl6 gl6Var = (gl6) obj;
        gl6Var.getClass();
        byte bZ = kx0Var.E(this.b, i).z();
        gl6Var.b(gl6Var.d() + 1);
        byte[] bArr = gl6Var.a;
        int i2 = gl6Var.b;
        gl6Var.b = i2 + 1;
        bArr[i2] = bZ;
    }

    @Override // com.aibrowser.runtime.h0
    public final Object k(Object obj) {
        byte[] bArr = ((fl6) obj).k;
        gl6 gl6Var = new gl6();
        gl6Var.a = bArr;
        gl6Var.b = bArr.length;
        gl6Var.b(10);
        return gl6Var;
    }

    @Override // com.aibrowser.runtime.ft4
    public final Object n() {
        return new fl6(new byte[0]);
    }

    @Override // com.aibrowser.runtime.ft4
    public final void o(he heVar, Object obj, int i) {
        byte[] bArr = ((fl6) obj).k;
        heVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            heVar.I(this.b, i2).B(bArr[i2]);
        }
    }
}
