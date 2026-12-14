package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class an implements CharSequence {
    public static final gm2 o = sc5.a;
    public final List k;
    public final String l;
    public final ArrayList m;
    public final ArrayList n;

    public an(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.k = list;
        this.l = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                zm zmVar = (zm) list.get(i);
                Object obj = zmVar.a;
                if (obj instanceof ww5) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(zmVar);
                } else if (obj instanceof mh4) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(zmVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.m = arrayList;
        this.n = arrayList2;
        List listD1 = arrayList2 != null ? is0.d1(arrayList2, new j31((byte) 7)) : null;
        if (listD1 == null || listD1.isEmpty()) {
            return;
        }
        int i2 = ((zm) is0.D0(listD1)).c;
        dt3 dt3Var = sn2.a;
        dt3 dt3Var2 = new dt3(1);
        dt3Var2.a(i2);
        int size2 = listD1.size();
        for (int i3 = 1; i3 < size2; i3++) {
            zm zmVar2 = (zm) listD1.get(i3);
            while (true) {
                int i4 = dt3Var2.b;
                if (i4 == 0) {
                    break;
                }
                if (i4 == 0) {
                    yn7.h("IntList is empty.");
                    throw null;
                }
                int i5 = dt3Var2.a[i4 - 1];
                if (zmVar2.b < i5) {
                    int i6 = zmVar2.c;
                    if (i6 > i5) {
                        sl2.a("Paragraph overlap not allowed, end " + i6 + " should be less than or equal to " + i5);
                        break;
                    }
                    break;
                }
                dt3Var2.d(i4 - 1);
            }
            dt3Var2.a(zmVar2.c);
        }
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final an subSequence(int i, int i2) {
        if (i > i2) {
            sl2.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.l;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        String strSubstring = str.substring(i, i2);
        an anVar = bn.a;
        if (i > i2) {
            sl2.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        List list = this.k;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                zm zmVar = (zm) list.get(i3);
                int i4 = zmVar.b;
                int i5 = zmVar.c;
                if (bn.b(i, i2, i4, i5)) {
                    arrayList2.add(new zm(zmVar.a, Math.max(i, zmVar.b) - i, Math.min(i2, i5) - i, zmVar.d));
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return new an(arrayList, strSubstring);
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.l.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof an)) {
            return false;
        }
        an anVar = (an) obj;
        return qp2.o(this.l, anVar.l) && qp2.o(this.k, anVar.k);
    }

    public final int hashCode() {
        int iHashCode = this.l.hashCode() * 31;
        List list = this.k;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.l.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public an(String str, ArrayList arrayList) {
        this(arrayList.isEmpty() ? null : arrayList, str);
        an anVar = bn.a;
    }

    public /* synthetic */ an(String str) {
        this(str, lq1.k);
    }

    public an(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
