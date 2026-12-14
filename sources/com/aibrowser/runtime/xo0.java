package com.aibrowser.runtime;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo0 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ um5 l;

    public /* synthetic */ xo0(um5 um5Var, byte b) {
        this.k = b;
        this.l = um5Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean z;
        byte b = this.k;
        um5 um5Var = this.l;
        switch (b) {
            case 0:
                dh6 dh6Var = (dh6) obj;
                dh6Var.getClass();
                ((ji4) dh6Var).e1(um5Var);
                return Boolean.FALSE;
            default:
                AutofillValue autofillValue = ((pf) obj).a;
                Boolean boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    sm5.q(um5Var, boolValueOf.booleanValue() ? ke6.k : ke6.l);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
