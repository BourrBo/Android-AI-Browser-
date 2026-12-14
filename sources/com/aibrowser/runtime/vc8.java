package com.aibrowser.runtime;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vc8 {
    public static xi6 a(boolean z, zs8 zs8Var, k2 k2Var, int i) {
        if ((i & 4) != 0) {
            zs8Var = zs8.v;
        }
        zs8 zs8Var2 = zs8Var;
        if ((i & 8) != 0) {
            k2Var = k2.c;
        }
        return new xi6(z, true, true, zs8Var2, k2Var, x43.a);
    }

    public static String b(AbstractList abstractList) {
        Iterator it = abstractList.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                Objects.requireNonNull(next);
                sb.append(next instanceof CharSequence ? (CharSequence) next : next.toString());
                while (it.hasNext()) {
                    sb.append((CharSequence) "\n");
                    Object next2 = it.next();
                    Objects.requireNonNull(next2);
                    sb.append(next2 instanceof CharSequence ? (CharSequence) next2 : next2.toString());
                }
            }
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
