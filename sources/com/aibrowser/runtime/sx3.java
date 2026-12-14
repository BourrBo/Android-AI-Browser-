package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sx3 extends iu3 {
    public final iu3 o;
    public boolean p;

    public sx3(long j, pv5 pv5Var, k82 k82Var, k82 k82Var2, iu3 iu3Var) {
        super(j, pv5Var, k82Var, k82Var2);
        this.o = iu3Var;
        iu3Var.k();
    }

    @Override // com.aibrowser.runtime.iu3, com.aibrowser.runtime.jv5
    public final void c() {
        if (this.c) {
            return;
        }
        super.c();
        if (this.p) {
            return;
        }
        this.p = true;
        this.o.l();
    }

    @Override // com.aibrowser.runtime.iu3
    public final hw2 w() {
        sx3 sx3Var;
        iu3 iu3Var = this.o;
        if (iu3Var.m || iu3Var.c) {
            return new kv5(this);
        }
        eu3 eu3Var = this.h;
        long j = this.b;
        HashMap mapM = eu3Var != null ? sv5.m(iu3Var.g(), this, this.o.d()) : null;
        Object obj = sv5.c;
        synchronized (obj) {
            try {
                sv5.v(this);
                if (eu3Var == null || eu3Var.d == 0) {
                    sx3Var = this;
                    sx3Var.a();
                } else {
                    sx3Var = this;
                    hw2 hw2VarZ = sx3Var.z(this.o.g(), eu3Var, mapM, this.o.d());
                    if (!hw2VarZ.equals(lv5.c)) {
                        return hw2VarZ;
                    }
                    eu3 eu3VarX = sx3Var.o.x();
                    if (eu3VarX != null) {
                        eu3VarX.j(eu3Var);
                    } else {
                        sx3Var.o.B(eu3Var);
                        sx3Var.h = null;
                    }
                }
                if (qp2.B(sx3Var.o.g(), j) < 0) {
                    sx3Var.o.v();
                }
                iu3 iu3Var2 = sx3Var.o;
                iu3Var2.r(iu3Var2.d().b(j).a(sx3Var.j));
                sx3Var.o.A(j);
                iu3 iu3Var3 = sx3Var.o;
                int i = sx3Var.d;
                sx3Var.d = -1;
                if (i >= 0) {
                    int[] iArr = iu3Var3.k;
                    iArr.getClass();
                    int length = iArr.length;
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    iArrCopyOf[length] = i;
                    iu3Var3.k = iArrCopyOf;
                } else {
                    iu3Var3.getClass();
                }
                iu3 iu3Var4 = sx3Var.o;
                pv5 pv5Var = sx3Var.j;
                iu3Var4.getClass();
                synchronized (obj) {
                    iu3Var4.j = iu3Var4.j.e(pv5Var);
                    iu3 iu3Var5 = sx3Var.o;
                    int[] iArr2 = sx3Var.k;
                    iu3Var5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = iu3Var5.k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] iArrCopyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, iArrCopyOf2, length2, length3);
                            iArr2 = iArrCopyOf2;
                        }
                        iu3Var5.k = iArr2;
                    }
                }
                sx3Var.m = true;
                if (!sx3Var.p) {
                    sx3Var.p = true;
                    sx3Var.o.l();
                }
                return lv5.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
