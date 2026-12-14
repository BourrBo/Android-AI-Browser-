package com.aibrowser.runtime;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vr2 extends ds2 implements gz2 {
    public final b73 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr2(yy2 yy2Var, Field field, Object obj, fy2 fy2Var) {
        super(yy2Var, field, obj, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        this.t = hw2.t(fc3.k, new d2(this, (byte) 23));
    }

    @Override // com.aibrowser.runtime.ds2, com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new vr2(yy2Var, V(), this.o, fy2Var);
    }

    @Override // com.aibrowser.runtime.jz2
    public final ez2 c() {
        return (ur2) this.t.getValue();
    }

    @Override // com.aibrowser.runtime.gz2, com.aibrowser.runtime.jz2
    public final fz2 c() {
        return (ur2) this.t.getValue();
    }
}
