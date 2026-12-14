package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pn5 implements nn5, gj0 {
    public final String a;
    public final et2 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final nn5[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final nn5[] k;
    public final o36 l;

    public pn5(String str, et2 et2Var, int i, List list, hq0 hq0Var) {
        this.a = str;
        this.b = et2Var;
        this.c = i;
        this.d = hq0Var.b;
        ArrayList arrayList = hq0Var.c;
        HashSet hashSet = new HashSet(il3.T(js0.p0(arrayList, 12)));
        is0.h1(arrayList, hashSet);
        this.e = hashSet;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f = strArr;
        this.g = he.r(hq0Var.e);
        this.h = (List[]) hq0Var.f.toArray(new List[0]);
        this.i = is0.g1(hq0Var.g);
        strArr.getClass();
        kk2 kk2Var = new kk2(new ai(strArr, (byte) 2));
        ArrayList arrayList2 = new ArrayList(js0.p0(kk2Var, 10));
        Iterator it = kk2Var.iterator();
        while (true) {
            x0 x0Var = (x0) it;
            if (!((Iterator) x0Var.m).hasNext()) {
                this.j = il3.X(arrayList2);
                this.k = he.r(list);
                this.l = new o36(new ne5(this, (byte) 3));
                return;
            }
            jk2 jk2Var = (jk2) x0Var.next();
            arrayList2.add(new gh4(jk2Var.b, Integer.valueOf(jk2Var.a)));
        }
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.a;
    }

    @Override // com.aibrowser.runtime.gj0
    public final Set b() {
        return this.e;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof pn5) {
            nn5 nn5Var = (nn5) obj;
            if (this.a.equals(nn5Var.a()) && Arrays.equals(this.k, ((pn5) obj).k)) {
                int iE = nn5Var.e();
                int i = this.c;
                if (i == iE) {
                    for (int i2 = 0; i2 < i; i2++) {
                        nn5[] nn5VarArr = this.g;
                        if (qp2.o(nn5VarArr[i2].a(), nn5Var.i(i2).a()) && qp2.o(nn5VarArr[i2].h(), nn5Var.i(i2).h())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return this.f[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        return this.h[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final List getAnnotations() {
        return this.d;
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return this.b;
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        return this.g[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        return this.i[i];
    }

    public final String toString() {
        return nl7.b(this);
    }
}
