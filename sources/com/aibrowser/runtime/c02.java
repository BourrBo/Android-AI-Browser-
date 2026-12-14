package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c02 {
    public final int a;
    public final int b;

    public c02(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static b02 a(c02 c02Var, ro2[] ro2VarArr) {
        return new b02(c02Var.a + c02Var.b, ro2VarArr);
    }

    public static a02 b(c02 c02Var) {
        return new a02(c02Var.a + c02Var.b, 1);
    }

    public static a02 c() {
        return new a02(0, 1);
    }

    public abstract Object d(int i);
}
