package com.aibrowser.runtime;

import android.graphics.Outline;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f41 {
    public static final ek a = new ek();

    public static final void a(bs6 bs6Var, i63 i63Var) {
        long jR = i63Var.P.c.R(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jR >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jR & 4294967295L)));
        bs6Var.layout(iRound, iRound2, bs6Var.getMeasuredWidth() + iRound, bs6Var.getMeasuredHeight() + iRound2);
    }

    public static void b(Outline outline, gh ghVar) {
        if (ghVar instanceof gh) {
            outline.setPath(ghVar.a);
        } else {
            lw.w("Unable to obtain android.graphics.Path");
        }
    }
}
