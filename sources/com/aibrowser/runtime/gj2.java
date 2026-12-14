package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gj2 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final fj2 j;
    public boolean k;

    public gj2(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? ps0.g : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        fj2 fj2Var = new fj2(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = fj2Var;
        arrayList.add(fj2Var);
    }

    public static void a(gj2 gj2Var, ArrayList arrayList, lw5 lw5Var) {
        if (gj2Var.k) {
            rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((fj2) ps4.e(1, gj2Var.i)).j.add(new gq6("", arrayList, 0, lw5Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final hj2 b() {
        if (this.k) {
            rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                fj2 fj2Var = this.j;
                hj2 hj2Var = new hj2(this.a, this.b, this.c, this.d, this.e, new cq6(fj2Var.a, fj2Var.b, fj2Var.c, fj2Var.d, fj2Var.e, fj2Var.f, fj2Var.g, fj2Var.h, fj2Var.i, fj2Var.j), this.f, this.g, this.h);
                this.k = true;
                return hj2Var;
            }
            if (this.k) {
                rl2.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            fj2 fj2Var2 = (fj2) arrayList.remove(arrayList.size() - 1);
            ((fj2) ps4.e(1, arrayList)).j.add(new cq6(fj2Var2.a, fj2Var2.b, fj2Var2.c, fj2Var2.d, fj2Var2.e, fj2Var2.f, fj2Var2.g, fj2Var2.h, fj2Var2.i, fj2Var2.j));
        }
    }
}
