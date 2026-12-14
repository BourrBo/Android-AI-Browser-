package com.aibrowser.runtime;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class vx2 extends ty1 {
    @Override // com.aibrowser.runtime.ty1
    public final void j(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        if (pj4Var.toFile().mkdir()) {
            return;
        }
        ky1 ky1VarG = G(pj4Var);
        if (ky1VarG == null || !ky1VarG.b) {
            zu3.w("failed to create directory: ", pj4Var);
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
