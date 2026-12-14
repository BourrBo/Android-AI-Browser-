package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zv {
    public final ArrayList a;

    public zv(String str) {
        String[] strArrSplit = str.replace('\t', ' ').split("\\r\\n|\\n|\\r|\\u2028|\\u2029");
        this.a = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (str2.length() == 0) {
                str2 = " ";
            }
            this.a.add(new cn4(str2));
        }
    }

    public void a(u52 u52Var) {
        boolean z = u52Var instanceof xz3;
        ArrayList arrayList = this.a;
        if (z) {
            arrayList.add(u52Var);
        } else {
            if (!(u52Var instanceof dy0)) {
                bv1.p();
                return;
            }
            Iterator it = ((dy0) u52Var).a.iterator();
            while (it.hasNext()) {
                arrayList.add((xz3) it.next());
            }
        }
    }

    public void b() {
        this.a.add(tj4.c);
    }

    public void c(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new uj4(f, f2, f3, f4, f5, f6));
    }

    public void d(float f, float f2, float f3, float f4, float f5, float f6) {
        this.a.add(new ck4(f, f2, f3, f4, f5, f6));
    }

    public void e(float f) {
        this.a.add(new vj4(f));
    }

    public void f(float f) {
        this.a.add(new dk4(f));
    }

    public void g(float f, float f2) {
        this.a.add(new wj4(f, f2));
    }

    public void h(float f, float f2) {
        this.a.add(new ek4(f, f2));
    }

    public void i(float f, float f2) {
        this.a.add(new xj4(f, f2));
    }

    public void j(float f, float f2, float f3, float f4) {
        this.a.add(new zj4(f, f2, f3, f4));
    }

    public void k(float f, float f2, float f3, float f4) {
        this.a.add(new hk4(f, f2, f3, f4));
    }

    public void l(float f) {
        this.a.add(new kk4(f));
    }

    public void m(float f) {
        this.a.add(new jk4(f));
    }

    public zv(f23 f23Var) {
        this.a = new ArrayList(1);
    }

    public zv(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList(32);
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }
}
