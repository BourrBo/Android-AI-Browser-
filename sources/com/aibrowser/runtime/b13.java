package com.aibrowser.runtime;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b13 implements vn1 {
    public final a13 a;

    public b13(a13 a13Var) {
        this.a = a13Var;
    }

    @Override // com.aibrowser.runtime.vn1, com.aibrowser.runtime.nm
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final nq6 a(ji6 ji6Var) {
        int[] iArr;
        Object[] objArr;
        a13 a13Var = this.a;
        et3 et3Var = a13Var.b;
        dt3 dt3Var = new dt3(et3Var.e + 2);
        et3 et3Var2 = new et3(et3Var.e);
        int[] iArr2 = et3Var.b;
        Object[] objArr2 = et3Var.c;
        long[] jArr = et3Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            z03 z03Var = (z03) objArr2[i5];
                            dt3Var.a(i6);
                            et3Var2.h(i6, new mq6((tm) ji6Var.a.A(z03Var.a), z03Var.b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!et3Var.a(0)) {
            int i7 = dt3Var.b;
            if (i7 < 0) {
                yn7.g("Index must be between 0 and size");
                throw null;
            }
            dt3Var.b(i7 + 1);
            int[] iArr3 = dt3Var.a;
            int i8 = dt3Var.b;
            if (i8 != 0) {
                ix.v0(1, 0, i8, iArr3, iArr3);
            }
            iArr3[0] = 0;
            dt3Var.b++;
        }
        if (!et3Var.a(a13Var.a)) {
            dt3Var.a(a13Var.a);
        }
        int i9 = dt3Var.b;
        if (i9 != 0) {
            int[] iArr4 = dt3Var.a;
            iArr4.getClass();
            Arrays.sort(iArr4, 0, i9);
        }
        return new nq6(dt3Var, et3Var2, a13Var.a, ho1.c);
    }
}
