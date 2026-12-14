package com.aibrowser.runtime;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rp8 {
    public static final void a(gs6 gs6Var, gm2 gm2Var, rd3 rd3Var) {
        gm2Var.getClass();
        rd3Var.getClass();
        bc5 bc5Var = (bc5) gs6Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (bc5Var == null || bc5Var.m) {
            return;
        }
        bc5Var.a(gm2Var, rd3Var);
        c(gm2Var, rd3Var);
    }

    public static final bc5 b(gm2 gm2Var, rd3 rd3Var, String str, Bundle bundle) {
        ac5 ac5Var;
        gm2Var.getClass();
        rd3Var.getClass();
        Bundle bundleJ = gm2Var.j(str);
        if (bundleJ != null) {
            bundle = bundleJ;
        }
        if (bundle == null) {
            ac5Var = new ac5();
        } else {
            ClassLoader classLoader = ac5.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            vk3 vk3Var = new vk3(bundle.size());
            for (String str2 : bundle.keySet()) {
                str2.getClass();
                vk3Var.put(str2, bundle.get(str2));
            }
            ac5Var = new ac5(vk3Var.b());
        }
        bc5 bc5Var = new bc5(str, ac5Var);
        bc5Var.a(gm2Var, rd3Var);
        c(gm2Var, rd3Var);
        return bc5Var;
    }

    public static void c(gm2 gm2Var, rd3 rd3Var) {
        cd3 cd3Var = rd3Var.i;
        if (cd3Var == cd3.l || cd3Var.compareTo(cd3.n) >= 0) {
            gm2Var.L();
        } else {
            rd3Var.a(new sc3(gm2Var, rd3Var));
        }
    }
}
