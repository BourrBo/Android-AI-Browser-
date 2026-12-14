package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class iz0 {
    public static final et3 a;

    static {
        a75 a75Var = at0.e;
        int i = a75Var.c;
        ez0 ez0Var = new ez0(a75Var, a75Var, 1);
        int i2 = a75Var.c;
        t34 t34Var = at0.x;
        int i3 = (t34Var.c << 6) | i2;
        gz0 gz0Var = new gz0(a75Var, t34Var, 0);
        int i4 = (i2 << 6) | t34Var.c;
        gz0 gz0Var2 = new gz0(t34Var, a75Var, 0);
        et3 et3Var = un2.a;
        et3 et3Var2 = new et3();
        et3Var2.h(i | (i << 6), ez0Var);
        et3Var2.h(i3, gz0Var);
        et3Var2.h(i4, gz0Var2);
        a = et3Var2;
    }
}
