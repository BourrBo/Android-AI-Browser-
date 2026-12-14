package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class wr2 implements z72 {
    public final /* synthetic */ byte k;
    public final xr2 l;

    public /* synthetic */ wr2(xr2 xr2Var, byte b) {
        this.k = b;
        this.l = xr2Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        xr2 xr2Var = this.l;
        switch (b) {
            case 0:
                return xr2Var.X().getTypeParameters();
            case 1:
                Type genericReturnType = xr2Var.X().getGenericReturnType();
                genericReturnType.getClass();
                return vd8.g(genericReturnType, mq1.k, null, vd8.e(xr2Var.n), false, null, 26);
            default:
                if (Modifier.isStatic(xr2Var.X().getModifiers())) {
                    Method methodX = xr2Var.X();
                    return t25.e(xr2Var) ? new wk0(methodX, false, t25.c(xr2Var)) : new xk0((byte) 2, 6, methodX, false);
                }
                zu3.o("Only static Java methods are supported for now: ", xr2Var.n);
                return null;
        }
    }
}
