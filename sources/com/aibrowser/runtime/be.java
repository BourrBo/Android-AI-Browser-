package com.aibrowser.runtime;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class be implements ViewTranslationCallback {
    public static final be a = new be();

    public final boolean onClearTranslation(View view) {
        z72 z72Var;
        view.getClass();
        ne contentCaptureManager$ui = ((sd) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.o = je.k;
        tn2 tn2VarD = contentCaptureManager$ui.d();
        Object[] objArr = tn2VarD.c;
        long[] jArr = tn2VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        du3 du3Var = ((pm5) objArr[(i << 3) + i3]).a.d.k;
                        Object objG = du3Var.g(rm5.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = du3Var.g(gm5.n);
                            q2 q2Var = (q2) (objG2 != null ? objG2 : null);
                            if (q2Var != null && (z72Var = (z72) q2Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        k82 k82Var;
        view.getClass();
        ne contentCaptureManager$ui = ((sd) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.o = je.k;
        tn2 tn2VarD = contentCaptureManager$ui.d();
        Object[] objArr = tn2VarD.c;
        long[] jArr = tn2VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        du3 du3Var = ((pm5) objArr[(i << 3) + i3]).a.d.k;
                        Object objG = du3Var.g(rm5.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (qp2.o(objG, Boolean.TRUE)) {
                            Object objG2 = du3Var.g(gm5.m);
                            q2 q2Var = (q2) (objG2 != null ? objG2 : null);
                            if (q2Var != null && (k82Var = (k82) q2Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        k82 k82Var;
        view.getClass();
        ne contentCaptureManager$ui = ((sd) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.o = je.l;
        tn2 tn2VarD = contentCaptureManager$ui.d();
        Object[] objArr = tn2VarD.c;
        long[] jArr = tn2VarD.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        du3 du3Var = ((pm5) objArr[(i << 3) + i3]).a.d.k;
                        Object objG = du3Var.g(rm5.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (qp2.o(objG, Boolean.FALSE)) {
                            Object objG2 = du3Var.g(gm5.m);
                            q2 q2Var = (q2) (objG2 != null ? objG2 : null);
                            if (q2Var != null && (k82Var = (k82) q2Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
