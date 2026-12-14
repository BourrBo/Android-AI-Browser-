package com.aibrowser.runtime;

import android.util.Log;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bz1 {
    public static vh0 d(vh0 vh0Var, int i) {
        th0 th0VarM0 = vh0Var.m0(ci0.C1, ci0.F1);
        th0 th0VarM1 = vh0Var.m0(ci0.o1, ci0.Y0);
        if ((th0VarM0 instanceof ci0) && (th0VarM1 instanceof vh0)) {
            return (vh0) th0VarM1;
        }
        boolean z = th0VarM0 instanceof rh0;
        if (z && (th0VarM1 instanceof rh0)) {
            rh0 rh0Var = (rh0) th0VarM1;
            if (i < rh0Var.k.size()) {
                th0 th0VarJ0 = rh0Var.j0(i);
                if (th0VarJ0 instanceof vh0) {
                    return (vh0) th0VarJ0;
                }
            }
        } else if (th0VarM1 != null && !z && !(th0VarM1 instanceof rh0)) {
            Log.e("PdfBox-Android", "Expected DecodeParams to be an Array or Dictionary but found ".concat(th0VarM1.getClass().getName()));
        }
        return new vh0();
    }

    public abstract p91 a(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i);

    public p91 b(InputStream inputStream, OutputStream outputStream, vh0 vh0Var, int i, o91 o91Var) {
        return a(inputStream, outputStream, vh0Var, i);
    }

    public abstract void c(ry4 ry4Var, OutputStream outputStream, tm6 tm6Var);
}
