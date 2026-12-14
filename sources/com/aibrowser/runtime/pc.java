package com.aibrowser.runtime;

import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pc implements i00 {
    public final sd a;
    public final m00 b;
    public final AutofillId c;

    public pc(sd sdVar, m00 m00Var) {
        this.a = sdVar;
        this.b = m00Var;
        sdVar.setImportantForAutofill(1);
        AutofillId autofillId = sdVar.getAutofillId();
        if (autofillId != null) {
            this.c = autofillId;
        } else {
            rl2.c("Required value was null.");
            lw.m();
            throw null;
        }
    }
}
