package com.aibrowser.runtime;

import android.graphics.Rect;
import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qc extends l00 implements g32 {
    public final gm2 k;
    public final qm5 l;
    public final sd m;
    public final e15 n;
    public final String o;
    public final Rect p = new Rect();
    public final AutofillId q;
    public final ft3 r;
    public boolean s;

    public qc(gm2 gm2Var, qm5 qm5Var, sd sdVar, e15 e15Var, String str) {
        this.k = gm2Var;
        this.l = qm5Var;
        this.m = sdVar;
        this.n = e15Var;
        this.o = str;
        sdVar.setImportantForAutofill(1);
        AutofillId autofillId = sdVar.getAutofillId();
        if (autofillId != null) {
            this.q = autofillId;
            this.r = new ft3();
        } else {
            rl2.c("Required value was null.");
            lw.m();
            throw null;
        }
    }

    @Override // com.aibrowser.runtime.g32
    public final void a(w32 w32Var, w32 w32Var2) {
        i63 i63VarQ;
        hm5 hm5VarW;
        i63 i63VarQ2;
        hm5 hm5VarW2;
        sd sdVar = this.m;
        gm2 gm2Var = this.k;
        if (w32Var != null && (i63VarQ2 = t60.Q(w32Var)) != null && (hm5VarW2 = i63VarQ2.w()) != null && t60.F(hm5VarW2)) {
            gm2Var.D().notifyViewExited(sdVar, i63VarQ2.l);
        }
        if (w32Var2 == null || (i63VarQ = t60.Q(w32Var2)) == null || (hm5VarW = i63VarQ.w()) == null || !t60.F(hm5VarW)) {
            return;
        }
        int i = i63VarQ.l;
        e15 e15Var = this.n;
        i63 i63Var = (i63) e15Var.a.b(i);
        if (i63Var == null || i63Var.q == -4) {
            return;
        }
        ht3 ht3Var = e15Var.c;
        int iD = e15Var.d(i63Var);
        long[] jArr = (long[]) ht3Var.b;
        long j = jArr[iD];
        long j2 = jArr[iD + 1];
        gm2Var.D().notifyViewEntered(sdVar, i, new Rect((int) (j >> 32), (int) j, (int) (j2 >> 32), (int) j2));
    }
}
