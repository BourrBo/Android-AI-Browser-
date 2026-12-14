package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ju7 {
    public static final Object a = new Object();

    public static final qo5 a(k82 k82Var, k82 k82Var2, z92 z92Var) {
        k82Var.getClass();
        k82Var2.getClass();
        Object objK = z92Var.K();
        wz7 wz7Var = dx0.a;
        if (objK == wz7Var) {
            objK = new xn5((byte) 1);
            z92Var.g0(objK);
        }
        k82 k82Var3 = (k82) objK;
        Object objK2 = z92Var.K();
        if (objK2 == wz7Var) {
            objK2 = new xn5((byte) 2);
            z92Var.g0(objK2);
        }
        return new qo5(h84.b(new a5((byte) 0), null, k82Var, z92Var, 384, 2), h84.b(new a5((byte) 1), null, k82Var2, z92Var, 384, 2), h84.b(new a5((byte) 4), null, k82Var3, z92Var, 0, 2), h84.b(new g5((byte) 1), null, (k82) objK2, z92Var, 0, 2));
    }
}
