package com.aibrowser.runtime;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lr2 extends s25 implements vz2, w25 {
    public static final Method r;
    public final oy2 m;
    public final ut1 n;
    public final b73 o;
    public final kr2 p;
    public final b73 q;

    static {
        c62 c62Var = uo6.a;
        Method[] declaredMethods = p15.d(nm6.class).loadClass("com.aibrowser.runtime.he").getDeclaredMethods();
        declaredMethods.getClass();
        Method method = null;
        boolean z = false;
        for (Method method2 : declaredMethods) {
            if (qp2.o(method2.getName(), "enumEntries")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                parameterTypes.getClass();
                Class<?> cls = parameterTypes.length == 1 ? parameterTypes[0] : null;
                if (cls != null && cls.isArray() && qp2.o(cls.getComponentType(), Enum.class)) {
                    if (z) {
                        lw.n("Array contains more than one matching element.");
                        return;
                    } else {
                        method = method2;
                        z = true;
                    }
                }
            }
        }
        if (!z) {
            zu3.n("Array contains no element matching the predicate.");
        } else {
            method.getClass();
            r = method;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lr2(oy2 oy2Var) throws IllegalAccessException, InvocationTargetException {
        super(fy2.j);
        oy2Var.getClass();
        this.m = oy2Var;
        Object objInvoke = r.invoke(null, hw2.m(oy2Var).getEnumConstants());
        objInvoke.getClass();
        this.n = (ut1) objInvoke;
        ir2 ir2Var = new ir2(this, (byte) 0);
        fc3 fc3Var = fc3.k;
        this.o = hw2.t(fc3Var, ir2Var);
        this.p = new kr2(this);
        this.q = hw2.t(fc3Var, new ir2(this, (byte) 1));
    }

    @Override // com.aibrowser.runtime.r25
    public final yy2 D() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.r25
    public final Object H() {
        return null;
    }

    @Override // com.aibrowser.runtime.r25
    public final r25 M(yy2 yy2Var, fy2 fy2Var) {
        yy2Var.getClass();
        fy2Var.getClass();
        return new lr2(this.m);
    }

    @Override // com.aibrowser.runtime.r25
    public final boolean Q() {
        return false;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.yz2
    public final uz2 b() {
        return (uz2) this.q.getValue();
    }

    @Override // com.aibrowser.runtime.ey2
    public final k03 e() {
        return k03.k;
    }

    public final boolean equals(Object obj) {
        w25 w25VarC = uo6.c(obj);
        return w25VarC != null && qp2.o(this.m, w25VarC.D()) && "entries".equals(w25VarC.getName()) && "getEntries()Lkotlin/enums/EnumEntries;".equals(w25VarC.m()) && qp2.o(null, w25VarC.H());
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "entries";
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.d03
    public final List getTypeParameters() {
        return lq1.k;
    }

    public final int hashCode() {
        return (((this.m.hashCode() * 31) - 1591573360) * 31) - 2087422618;
    }

    @Override // com.aibrowser.runtime.ey2, com.aibrowser.runtime.zy2
    public final boolean i() {
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return (a03) this.o.getValue();
    }

    @Override // com.aibrowser.runtime.w25
    public final String m() {
        return "getEntries()Lkotlin/enums/EnumEntries;";
    }

    @Override // com.aibrowser.runtime.r25
    public final eq3 n() {
        return eq3.FINAL;
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return this.p;
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        sr8.d(sb, this);
        sb.append(this instanceof jz2 ? "var " : "val ");
        sr8.g(sb, this);
        sr8.f(sb, "entries");
        sb.append(": ");
        sb.append(sr8.u(k(), false));
        return sb.toString();
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(this.m, "getEntries()Lkotlin/enums/EnumEntries;");
    }

    @Override // com.aibrowser.runtime.w25
    public final Field x() {
        return null;
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 y() {
        return null;
    }
}
