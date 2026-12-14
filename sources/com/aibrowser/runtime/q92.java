package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class q92 {
    public static final q92 b = new q92(qp2.W(k92.d, n92.d, l92.d, m92.d));
    public final LinkedHashMap a;

    public q92(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            c62 c62Var = ((o92) obj).a;
            Object arrayList = linkedHashMap.get(c62Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c62Var, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.a = linkedHashMap;
    }

    public final p92 a(c62 c62Var, String str) {
        Integer numValueOf;
        c62Var.getClass();
        str.getClass();
        List<o92> list = (List) this.a.get(c62Var);
        if (list == null) {
            return null;
        }
        for (o92 o92Var : list) {
            int i = 0;
            if (q06.c0(str, o92Var.b, false)) {
                String strSubstring = str.substring(o92Var.b.length());
                if (strSubstring.length() == 0) {
                    numValueOf = null;
                    break;
                }
                int length = strSubstring.length();
                int i2 = 0;
                while (true) {
                    if (i >= length) {
                        numValueOf = Integer.valueOf(i2);
                        break;
                    }
                    int iCharAt = strSubstring.charAt(i) - '0';
                    if (iCharAt < 0 || iCharAt >= 10) {
                        numValueOf = null;
                        break;
                    }
                    i2 = (i2 * 10) + iCharAt;
                    i++;
                }
                if (numValueOf != null) {
                    return new p92(o92Var, numValueOf.intValue());
                }
            }
        }
        return null;
    }
}
