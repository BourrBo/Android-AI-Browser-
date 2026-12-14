package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ua4 extends u10 {
    public final os5 e;
    public final int[] f;
    public ta4 g;

    public ua4(ki0 ki0Var, xh0 xh0Var, os5 os5Var) throws IOException {
        super(new nm2(ki0Var.F0(o91.b)));
        this.f = new int[3];
        this.g = null;
        this.c = xh0Var;
        this.e = os5Var;
        try {
            w(ki0Var);
        } catch (IOException e) {
            this.b.close();
            this.c = null;
            throw e;
        }
    }

    public static long x(byte[] bArr, int i, int i2) {
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += (((long) bArr[i3 + i]) & 255) << (((i2 - i3) - 1) * 8);
        }
        return j;
    }

    public final void w(ki0 ki0Var) throws IOException {
        rh0 rh0VarH0 = ki0Var.h0(ci0.k5);
        if (rh0VarH0 == null) {
            lw.u("/W array is missing in Xref stream");
            return;
        }
        int size = rh0VarH0.k.size();
        int[] iArr = this.f;
        if (size != 3) {
            bv1.u("Wrong number of values for /W array in XRef: ", Arrays.toString(iArr));
            return;
        }
        for (int i = 0; i < 3; i++) {
            iArr[i] = rh0VarH0.h0(i, 0);
        }
        if (iArr[0] < 0 || iArr[1] < 0 || iArr[2] < 0) {
            bv1.u("Incorrect /W array in XRef: ", Arrays.toString(iArr));
            return;
        }
        rh0 rh0VarH1 = ki0Var.h0(ci0.u2);
        if (rh0VarH1 == null) {
            rh0VarH1 = new rh0();
            rh0VarH1.f0(bi0.n);
            rh0VarH1.f0(bi0.j0(ki0Var.r0(ci0.B4, null, 0)));
        }
        ArrayList arrayList = rh0VarH1.k;
        if (arrayList.size() == 0 || arrayList.size() % 2 == 1) {
            bv1.u("Wrong number of values for /Index array in XRef: ", Arrays.toString(iArr));
        } else {
            this.g = new ta4(rh0VarH1);
        }
    }
}
