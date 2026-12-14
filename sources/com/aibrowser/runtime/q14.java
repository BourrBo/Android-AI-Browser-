package com.aibrowser.runtime;

import java.io.File;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q14 extends a46 {
    @Override // com.aibrowser.runtime.a46
    public final ci6 a(y36 y36Var) {
        return new d54(y36Var);
    }

    @Override // com.aibrowser.runtime.a46
    public final ci6 b(y36 y36Var) {
        return (d54) super.b(y36Var);
    }

    @Override // com.aibrowser.runtime.a46
    public final ci6 c(File file) {
        throw null;
    }

    @Override // com.aibrowser.runtime.a46
    public final ci6 d(InputStream inputStream) {
        throw null;
    }

    @Override // com.aibrowser.runtime.a46
    public final b46 e(ci6 ci6Var, String str) {
        if (str.equals("BASE") || str.equals("GDEF") || str.equals("GPOS") || str.equals("GSUB") || str.equals("JSTF")) {
            return new th1(ci6Var);
        }
        return str.equals("CFF ") ? new gh0(ci6Var) : new b46(ci6Var);
    }

    public final d54 f(ai0 ai0Var) {
        return (d54) super.d(ai0Var);
    }

    public final d54 g(File file) {
        return (d54) super.c(file);
    }
}
