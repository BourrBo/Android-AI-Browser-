package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class vd3 extends gs6 {
    public final et3 b;

    public vd3() {
        et3 et3Var = un2.a;
        this.b = new et3();
    }

    @Override // com.aibrowser.runtime.gs6
    public final void d() {
        et3 et3Var = this.b;
        int[] iArr = et3Var.b;
        Object[] objArr = et3Var.c;
        long[] jArr = et3Var.a;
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
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        tt3 tt3Var = (tt3) objArr[i4];
                        Object[] objArr2 = tt3Var.a;
                        int i6 = tt3Var.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            ud3 ud3Var = (ud3) objArr2[i7];
                            kl0 kl0Var = ud3Var.d;
                            if (kl0Var != null) {
                                kl0Var.cancel();
                            }
                            ud3Var.d = null;
                            pk3 pk3Var = (pk3) ud3Var.a.l;
                            pk3Var.l = true;
                            pk3Var.k = false;
                            pk3Var.a();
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
