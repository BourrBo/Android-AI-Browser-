package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jm8 {
    public static final yk0 a(as2 as2Var, boolean z) {
        Field fieldV = as2Var.U().V();
        if (Modifier.isStatic(fieldV.getModifiers())) {
            return z ? new ok0(fieldV, false, (byte) 2) : new sk0(fieldV, false, false, (byte) 2);
        }
        if (z) {
            return t25.e(as2Var) ? new mk0(fieldV, t25.c(as2Var.U())) : new ok0(fieldV, true, (byte) 0);
        }
        return t25.e(as2Var) ? new qk0(fieldV, false, t25.c(as2Var.U())) : new sk0(fieldV, false, true, (byte) 0);
    }

    public static final void b(ds2 ds2Var) {
        if (Modifier.isStatic(ds2Var.V().getModifiers())) {
            return;
        }
        zu3.o("Only static properties are supported for now: ", ds2Var.V());
    }
}
