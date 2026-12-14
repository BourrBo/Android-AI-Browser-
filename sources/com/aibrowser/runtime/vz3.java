package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class vz3 {
    public final nu3 a = new nu3(0, new gz3[16]);
    public final tt3 b = new tt3(10);

    public boolean a(aj3 aj3Var, o53 o53Var, bp2 bp2Var, boolean z) {
        nu3 nu3Var = this.a;
        Object[] objArr = nu3Var.k;
        int i = nu3Var.m;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((gz3) objArr[i2]).a(aj3Var, o53Var, bp2Var, z) || z2;
        }
        return z2;
    }

    public void b(bp2 bp2Var) {
        nu3 nu3Var = this.a;
        int i = nu3Var.m;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((gz3) nu3Var.k[i]).d.b == 0) {
                nu3Var.k(i);
            }
        }
    }
}
