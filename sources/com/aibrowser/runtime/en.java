package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class en {
    public float[] a;
    public float b;

    public static en a(x84 x84Var, j94 j94Var) {
        en enVar = new en();
        enVar.a = null;
        enVar.b = 0.0f;
        if (j94Var == null) {
            rh0 rh0VarF = x84Var.f();
            ArrayList arrayList = rh0VarF.k;
            if (arrayList.size() >= 3 && (rh0VarF.j0(2) instanceof ei0)) {
                enVar.b = ((ei0) rh0VarF.j0(2)).f0();
            }
            if (arrayList.size() > 3) {
                th0 th0VarJ0 = rh0VarF.j0(3);
                if (th0VarJ0 instanceof rh0) {
                    enVar.a = ((rh0) th0VarJ0).n0();
                }
            }
        } else {
            vh0 vh0Var = j94Var.l;
            enVar.b = j94Var.k();
            ci0 ci0Var = ci0.t4;
            String strU0 = vh0Var.u0(ci0Var);
            String str = o94.l;
            if (strU0 == null) {
                strU0 = o94.l;
            }
            if (strU0.equals(o94.m)) {
                enVar.a = (float[]) j94Var.f().l.clone();
            }
            String strU1 = vh0Var.u0(ci0Var);
            if (strU1 != null) {
                str = strU1;
            }
            str.equals("U");
        }
        float[] fArr = enVar.a;
        if (fArr != null) {
            for (float f : fArr) {
                if (Float.compare(f, 0.0f) == 0) {
                }
            }
            enVar.a = null;
        }
        return enVar;
    }
}
