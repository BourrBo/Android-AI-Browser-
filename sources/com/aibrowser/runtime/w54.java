package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class w54 extends l64 {
    public static final w54 c = new w54(1, 0, 2);

    @Override // com.aibrowser.runtime.l64
    public final void a(zr0 zr0Var, dw dwVar, eu5 eu5Var, v35 v35Var, m64 m64Var) {
        int[] iArr;
        t92 t92Var;
        int iC;
        int iB = zr0Var.b(0);
        if (eu5Var.n != 0) {
            ix0.a("Cannot move a group while inserting");
        }
        if (iB < 0) {
            ix0.a("Parameter offset is out of bounds");
        }
        if (iB == 0) {
            return;
        }
        int i = eu5Var.t;
        int i2 = eu5Var.v;
        int i3 = eu5Var.u;
        int i4 = i;
        while (true) {
            iArr = eu5Var.b;
            if (iB <= 0) {
                break;
            }
            i4 += iArr[(eu5Var.q(i4) * 5) + 3];
            if (i4 > i3) {
                ix0.a("Parameter offset is out of bounds");
            }
            iB--;
        }
        int i5 = iArr[(eu5Var.q(i4) * 5) + 3];
        int iF = eu5Var.f(eu5Var.b, eu5Var.q(eu5Var.t));
        int iF2 = eu5Var.f(eu5Var.b, eu5Var.q(i4));
        int i6 = i4 + i5;
        int iF3 = eu5Var.f(eu5Var.b, eu5Var.q(i6));
        int i7 = iF3 - iF2;
        eu5Var.w(i7, Math.max(eu5Var.t - 1, 0));
        eu5Var.v(i5);
        int[] iArr2 = eu5Var.b;
        int iQ = eu5Var.q(i6) * 5;
        ix.v0(eu5Var.q(i) * 5, iQ, (i5 * 5) + iQ, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = eu5Var.c;
            int iG = eu5Var.g(iF2 + i7);
            System.arraycopy(objArr, iG, objArr, iF, eu5Var.g(iF3 + i7) - iG);
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = eu5Var.k;
        int i11 = eu5Var.l;
        int length = eu5Var.c.length;
        int i12 = eu5Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iQ2 = eu5Var.q(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iQ2 * 5) + 4] = eu5.h(eu5.h(eu5Var.f(iArr2, iQ2) - i15, i12 < iQ2 ? 0 : i10, i11, length), eu5Var.k, eu5Var.l, eu5Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iO = eu5Var.o();
        int iB2 = du5.b(eu5Var.d, i6, iO);
        ArrayList arrayList = new ArrayList();
        if (iB2 >= 0) {
            while (iB2 < eu5Var.d.size() && (iC = eu5Var.c((t92Var = (t92) eu5Var.d.get(iB2)))) >= i6 && iC < i16) {
                arrayList.add(t92Var);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            t92 t92Var2 = (t92) arrayList.get(i18);
            int iC2 = eu5Var.c(t92Var2) + i17;
            if (iC2 >= eu5Var.g) {
                t92Var2.a = -(iO - iC2);
            } else {
                t92Var2.a = iC2;
            }
            eu5Var.d.add(du5.b(eu5Var.d, iC2, iO), t92Var2);
        }
        if (eu5Var.H(i6, i5)) {
            ix0.a("Unexpectedly removed anchors");
        }
        eu5Var.l(i2, eu5Var.u, i);
        if (i7 > 0) {
            eu5Var.I(i8, i7, i6 - 1);
        }
    }
}
