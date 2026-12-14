package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class he2 implements Iterable, az2 {
    public static final he2 l = new he2(new String[0]);
    public final String[] k;

    public he2(String[] strArr) {
        strArr.getClass();
        this.k = strArr;
    }

    public final String a(String str) {
        String[] strArr = this.k;
        strArr.getClass();
        int length = strArr.length - 2;
        int iJ = vp2.j(length, 0, -2);
        if (iJ > length) {
            return null;
        }
        while (!str.equalsIgnoreCase(strArr[length])) {
            if (length == iJ) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final List b(String str) {
        str.getClass();
        int size = size();
        List listUnmodifiableList = null;
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(ki6.c(this, i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(ki6.e(this, i));
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        }
        return listUnmodifiableList == null ? lq1.k : listUnmodifiableList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof he2) {
            return Arrays.equals(this.k, ((he2) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.k);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        gh4[] gh4VarArr = new gh4[size];
        for (int i = 0; i < size; i++) {
            gh4VarArr[i] = new gh4(ki6.c(this, i), ki6.e(this, i));
        }
        return new x0(gh4VarArr);
    }

    public final int size() {
        return this.k.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strC = ki6.c(this, i);
            String strE = ki6.e(this, i);
            sb.append(strC);
            sb.append(": ");
            if (kz6.m(strC)) {
                strE = "██";
            }
            sb.append(strE);
            sb.append("\n");
        }
        return sb.toString();
    }
}
