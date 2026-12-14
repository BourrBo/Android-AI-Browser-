package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wr8 {
    public static final Object a(dx3 dx3Var, Bundle bundle, String str, String str2) {
        str.getClass();
        Object objC = dx3Var.c(str2);
        dx3Var.e(bundle, str, objC);
        return objC;
    }

    public static final Object b(dx3 dx3Var, Bundle bundle, String str, String str2, Object obj) {
        if (!bundle.containsKey(str)) {
            lw.n("There is no previous value in this savedState.");
            return null;
        }
        Object objD = dx3Var.d(str2, obj);
        dx3Var.e(bundle, str, objD);
        return objD;
    }
}
