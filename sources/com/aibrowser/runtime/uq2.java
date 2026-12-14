package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uq2 extends v25 {
    public final tq2 l;
    public final Method m;
    public final int n;
    public final b73 o = hw2.t(fc3.k, new d2(this, (byte) 22));

    public uq2(tq2 tq2Var, Method method, int i) {
        this.l = tq2Var;
        this.m = method;
        this.n = i;
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean E() {
        return getName().equals("value") && this.m.getReturnType().isArray();
    }

    @Override // com.aibrowser.runtime.rz2
    public final boolean R() {
        return this.m.getDefaultValue() != null;
    }

    @Override // com.aibrowser.runtime.v25
    public final r25 a() {
        return this.l;
    }

    @Override // com.aibrowser.runtime.v25
    public final boolean f() {
        return R();
    }

    @Override // com.aibrowser.runtime.v25, com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.rz2
    public final int getIndex() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.rz2
    public final String getName() {
        String name = this.m.getName();
        name.getClass();
        return name;
    }

    @Override // com.aibrowser.runtime.rz2
    public final a03 getType() {
        return (a03) this.o.getValue();
    }

    @Override // com.aibrowser.runtime.rz2
    public final qz2 h() {
        return qz2.n;
    }
}
