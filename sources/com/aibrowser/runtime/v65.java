package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class v65<T> {
    private List<T> a;
    private List<Integer> b;

    private List<T> c() {
        List<T> list = this.a;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        return arrayList;
    }

    private List<Integer> e() {
        List<Integer> list = this.b;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        return arrayList;
    }

    public void a(T t, int i) {
        c().add(t);
        e().add(Integer.valueOf(i));
    }

    public T b(int i) {
        return c().get(i);
    }

    public int d(int i) {
        return e().get(i).intValue();
    }

    public void f(T t, int i) {
        int iIndexOf = c().indexOf(t);
        if (iIndexOf > -1) {
            e().set(iIndexOf, Integer.valueOf(i));
        }
    }

    public int g() {
        return c().size();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < c().size(); i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append("object=");
            sb.append(c().get(i));
            sb.append(", revisionNumber=");
            sb.append(d(i));
        }
        return sb.toString();
    }
}
