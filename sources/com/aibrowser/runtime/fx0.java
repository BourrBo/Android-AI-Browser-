package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fx0 {
    public final z92 a;
    public an0 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final ho2 d = new ho2();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public fx0(z92 z92Var, an0 an0Var) {
        this.a = z92Var;
        this.b = an0Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            n64 n64Var = this.b.s;
            n64Var.V(j64.c);
            n64Var.d[n64Var.e - n64Var.b[n64Var.c - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        an0 an0Var = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        an0Var.getClass();
        if (size != 0) {
            n64 n64Var2 = an0Var.s;
            n64Var2.V(m54.c);
            hq2.J(n64Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                n64 n64Var = this.b.s;
                n64Var.V(b64.c);
                int i3 = n64Var.e - n64Var.b[n64Var.c - 1].a;
                int[] iArr = n64Var.d;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                n64 n64Var2 = this.b.s;
                n64Var2.V(x54.c);
                int i6 = n64Var2.e - n64Var2.b[n64Var2.c - 1].a;
                int[] iArr2 = n64Var2.d;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        au5 au5Var = this.a.G;
        int i = z ? au5Var.i : au5Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            ix0.a("Tried to seek backward");
        }
        if (i2 > 0) {
            n64 n64Var = this.b.s;
            n64Var.V(f54.c);
            n64Var.d[n64Var.e - n64Var.b[n64Var.c - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ix0.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
