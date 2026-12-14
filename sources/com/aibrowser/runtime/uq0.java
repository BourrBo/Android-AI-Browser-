package com.aibrowser.runtime;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uq0 implements qo2 {
    public static final Set a = ix.f1(new String[]{"localhost", "127.0.0.1", "::1", "10.0.2.2"});

    @Override // com.aibrowser.runtime.qo2
    public final t55 a(c05 c05Var) throws IOException {
        t45 t45Var = c05Var.e;
        if (!t45Var.a.f()) {
            if (!a.contains(t45Var.a.d)) {
                lw.u("Remote cleartext HTTP is blocked.");
                return null;
            }
        }
        return c05Var.b(t45Var);
    }
}
