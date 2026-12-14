package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jr5 extends com.google.android.gms.common.internal.a {
    public final Bundle A;
    public final Integer B;
    public final boolean y;
    public final lc z;

    public jr5(Context context, Looper looper, lc lcVar, Bundle bundle, lc2 lc2Var, mc2 mc2Var) {
        super(context, looper, 44, lcVar, lc2Var, mc2Var);
        this.y = true;
        this.z = lcVar;
        this.A = bundle;
        this.B = (Integer) lcVar.p;
    }

    @Override // com.aibrowser.runtime.fo
    public final int g() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.a, com.aibrowser.runtime.fo
    public final boolean j() {
        return this.y;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle p() {
        lc lcVar = this.z;
        boolean zEquals = this.c.getPackageName().equals((String) lcVar.m);
        Bundle bundle = this.A;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) lcVar.m);
        }
        return bundle;
    }
}
