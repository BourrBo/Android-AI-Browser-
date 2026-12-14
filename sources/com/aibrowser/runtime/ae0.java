package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ae0 implements jn {
    public final y23 a;
    public final c62 b;
    public final Map c;
    public final b73 d;

    public ae0(y23 y23Var, c62 c62Var, Map map) {
        y23Var.getClass();
        c62Var.getClass();
        this.a = y23Var;
        this.b = c62Var;
        this.c = map;
        this.d = hw2.t(fc3.k, new d2(this, (byte) 4));
    }

    @Override // com.aibrowser.runtime.jn
    public final qw5 d() {
        return qw5.h;
    }

    @Override // com.aibrowser.runtime.jn
    public final c62 e() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.jn
    public final Map f() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.jn
    public final s43 getType() {
        Object value = this.d.getValue();
        value.getClass();
        return (s43) value;
    }
}
