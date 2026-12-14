package com.aibrowser.runtime;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xr2 extends tr2 {
    public final b73 s;
    public final b73 t;
    public final b73 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xr2(yy2 yy2Var, Method method, Object obj, fy2 fy2Var) {
        super(yy2Var, method, obj, fy2Var);
        yy2Var.getClass();
        fy2Var.getClass();
        wr2 wr2Var = new wr2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.s = hw2.t(fc3Var, wr2Var);
        this.t = hw2.t(fc3Var, new wr2(this, (byte) 1));
        this.u = hw2.t(fc3Var, new wr2(this, (byte) 2));
    }

    @Override // com.aibrowser.runtime.tr2
    public final boolean E() {
        return X().isVarArgs();
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new xr2(yy2Var, X(), dk0.k, fy2Var);
    }

    @Override // com.aibrowser.runtime.tr2
    public final Type[] U() {
        Type[] genericParameterTypes = X().getGenericParameterTypes();
        genericParameterTypes.getClass();
        return genericParameterTypes;
    }

    @Override // com.aibrowser.runtime.tr2
    public final TypeVariable[] V() {
        Object value = this.s.getValue();
        value.getClass();
        return (TypeVariable[]) value;
    }

    @Override // com.aibrowser.runtime.tr2
    public final Class[] W() {
        Class<?>[] parameterTypes = X().getParameterTypes();
        parameterTypes.getClass();
        return parameterTypes;
    }

    public final Method X() {
        Member member = this.n;
        member.getClass();
        return (Method) member;
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        String name = this.n.getName();
        name.getClass();
        return name;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.t.getValue();
    }

    @Override // com.aibrowser.runtime.u25
    public final String m() {
        return fr7.c(X());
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
