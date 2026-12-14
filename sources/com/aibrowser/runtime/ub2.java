package com.aibrowser.runtime;

import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub2 {
    public short a;
    public short b;
    public rb2 c = null;

    public final Path a() {
        rb2 rb2Var = this.c;
        int iD = rb2Var.d();
        wb2[] wb2VarArr = new wb2[iD];
        int i = 0;
        int i2 = 0;
        int iB = -1;
        while (true) {
            boolean z = true;
            if (i >= iD) {
                break;
            }
            if (iB == -1) {
                iB = rb2Var.b(i2);
            }
            boolean z2 = iB == i;
            if (z2) {
                i2++;
                iB = -1;
            }
            short sE = rb2Var.e(i);
            short sF = rb2Var.f(i);
            if ((rb2Var.c(i) & 1) == 0) {
                z = false;
            }
            wb2VarArr[i] = new wb2(sE, sF, z, z2);
            i++;
        }
        Path path = new Path();
        int i3 = 0;
        for (int i4 = 0; i4 < iD; i4++) {
            wb2 wb2Var = wb2VarArr[i4];
            if (wb2Var.d) {
                wb2 wb2Var2 = wb2VarArr[i3];
                ArrayList arrayList = new ArrayList();
                for (int i5 = i3; i5 <= i4; i5++) {
                    arrayList.add(wb2VarArr[i5]);
                }
                if (wb2VarArr[i3].c) {
                    arrayList.add(wb2Var2);
                } else if (wb2VarArr[i4].c) {
                    arrayList.add(0, wb2Var);
                } else {
                    int i6 = wb2Var2.a;
                    int i7 = ((wb2Var.a - i6) / 2) + i6;
                    int i8 = wb2Var2.b;
                    wb2 wb2Var3 = new wb2(i7, ((wb2Var.b - i8) / 2) + i8, true, false);
                    arrayList.add(0, wb2Var3);
                    arrayList.add(wb2Var3);
                }
                wb2 wb2Var4 = (wb2) arrayList.get(0);
                path.moveTo(wb2Var4.a, wb2Var4.b);
                int size = arrayList.size();
                int i9 = 1;
                while (i9 < size) {
                    wb2 wb2Var5 = (wb2) arrayList.get(i9);
                    boolean z3 = wb2Var5.c;
                    int i10 = wb2Var5.b;
                    int i11 = wb2Var5.a;
                    if (z3) {
                        path.lineTo(i11, i10);
                    } else {
                        int i12 = i9 + 1;
                        if (((wb2) arrayList.get(i12)).c) {
                            wb2 wb2Var6 = (wb2) arrayList.get(i12);
                            path.quadTo(i11, i10, wb2Var6.a, wb2Var6.b);
                            i9 = i12;
                        } else {
                            wb2 wb2Var7 = (wb2) arrayList.get(i12);
                            path.quadTo(i11, i10, ((wb2Var7.a - i11) / 2) + i11, ((wb2Var7.b - i10) / 2) + i10);
                        }
                    }
                    i9++;
                }
                path.close();
                i3 = i4 + 1;
            }
        }
        return path;
    }
}
