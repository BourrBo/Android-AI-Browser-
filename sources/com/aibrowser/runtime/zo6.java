package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zo6 {
    public static final long a = uz0.b(0, 0, 0, 0, 5);
    public static final /* synthetic */ int b = 0;

    public static final st5 a(s01 s01Var, z92 z92Var) {
        Object obj;
        Object obj2;
        boolean zO = qp2.o(s01Var, r01.e);
        boolean zG = z92Var.g(zO);
        Object objK = z92Var.K();
        if (zG || objK == dx0.a) {
            if (zO) {
                obj = st5.g;
            } else {
                wz0 wz0Var = new wz0();
                wz0Var.k = a;
                wz0Var.l = new ArrayList();
                obj = wz0Var;
            }
            Object obj3 = obj;
            z92Var.g0(obj3);
            obj2 = obj3;
        }
        obj2 = objK;
        return (st5) obj2;
    }

    public static final long b(long j) {
        int iU = rl3.U(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) rl3.U(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iU) << 32);
    }

    public static void c(String str) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + ps4.l("If you wish to display this ", str, ", use androidx.compose.foundation.Image."));
    }
}
