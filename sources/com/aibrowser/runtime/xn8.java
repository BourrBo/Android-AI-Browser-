package com.aibrowser.runtime;

import java.io.ByteArrayInputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xn8 {
    public static final Object a(pu2 pu2Var, zz2 zz2Var, ByteArrayInputStream byteArrayInputStream) {
        zz2Var.getClass();
        sj3 sj3Var = new sj3(byteArrayInputStream);
        try {
            hz4 hz4Var = new hz4(sj3Var, wn0.m.F(16384), pu2Var.a);
            try {
                Object objN = new vz5(pu2Var, my6.OBJ, hz4Var, zz2Var.d(), null).n(zz2Var);
                hz4Var.n();
                hz4Var.C();
                sj3Var.C();
                return objN;
            } catch (Throwable th) {
                hz4Var.C();
                throw th;
            }
        } catch (Throwable th2) {
            sj3Var.C();
            throw th2;
        }
    }
}
