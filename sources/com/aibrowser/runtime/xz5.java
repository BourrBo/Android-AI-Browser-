package com.aibrowser.runtime;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xz5 {
    public static final Set a = ix.f1(new nn5[]{ol6.b, tl6.b, il6.b, zl6.b});

    public static final boolean a(nn5 nn5Var) {
        nn5Var.getClass();
        return nn5Var.j() && nn5Var.equals(gu2.a);
    }

    public static final boolean b(nn5 nn5Var) {
        nn5Var.getClass();
        return nn5Var.j() && a.contains(nn5Var);
    }
}
