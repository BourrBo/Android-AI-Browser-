package com.aibrowser.runtime;

import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rr2 extends tr2 {
    public final b73 s;
    public final b73 t;
    public final b73 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr2(yy2 yy2Var, Constructor constructor, Object obj) {
        super(yy2Var, constructor, obj, fy2.j);
        yy2Var.getClass();
        pr2 pr2Var = new pr2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.s = hw2.t(fc3Var, pr2Var);
        this.t = hw2.t(fc3Var, new qr2(yy2Var, (byte) 0));
        this.u = hw2.t(fc3Var, new pr2(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.tr2
    public final boolean E() {
        return X().isVarArgs();
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        if (fy2Var.equals(fy2.j)) {
            return new rr2(yy2Var, X(), dk0.k);
        }
        zu3.o("Constructors cannot have fake overrides: ", this);
        return null;
    }

    @Override // com.aibrowser.runtime.tr2
    public final Type[] U() {
        Type[] genericParameterTypes = X().getGenericParameterTypes();
        genericParameterTypes.getClass();
        return genericParameterTypes;
    }

    @Override // com.aibrowser.runtime.tr2
    public final TypeVariable[] V() {
        return (TypeVariable[]) this.s.getValue();
    }

    @Override // com.aibrowser.runtime.tr2
    public final Class[] W() {
        Class<?>[] parameterTypes = X().getParameterTypes();
        parameterTypes.getClass();
        return parameterTypes;
    }

    public final Constructor X() {
        Member member = this.n;
        member.getClass();
        return (Constructor) member;
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<init>";
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.t.getValue();
    }

    @Override // com.aibrowser.runtime.u25
    public final String m() {
        return fr7.a(X());
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.u.getValue();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
