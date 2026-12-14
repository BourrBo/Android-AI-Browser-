package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ps6 extends gs6 {
    public final du3 b;

    public ps6() {
        long[] jArr = gd5.a;
        this.b = new du3();
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        du3 du3Var;
        du3 du3Var2 = this.b;
        if (du3Var2.i()) {
            du3Var = gd5.b;
            du3Var.getClass();
        } else {
            du3Var = new du3(du3Var2.e);
            du3Var.k(du3Var2);
        }
        Object[] objArr = du3Var.c;
        long[] jArr = du3Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        os6 os6Var = (os6) objArr[(i << 3) + i3];
                        os6Var.c = true;
                        os6 os6Var2 = (os6) du3Var2.l(os6Var.a);
                        if (os6Var2 != null) {
                            os6Var2.b.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }
}
