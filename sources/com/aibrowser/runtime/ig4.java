package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ig4 {
    public static final ig4 e;
    public final ArrayList a;
    public int b;
    public int c;
    public int d;

    static {
        List listV = qp2.V(new xf6(0, lq1.k));
        lg3 lg3Var = lg3.c;
        lg3 lg3Var2 = lg3.b;
        e = new ig4(new af4(ng3.k, listV, 0, 0, new mg3(lg3Var, lg3Var2, lg3Var2), null));
    }

    public ig4(int i, int i2, List list) {
        list.getClass();
        this.a = new ArrayList(list);
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((xf6) it.next()).b.size();
        }
        this.b = size;
        this.c = i;
        this.d = i2;
    }

    public final dt6 a(int i) {
        ArrayList arrayList;
        int i2 = 0;
        int size = i - this.c;
        while (true) {
            arrayList = this.a;
            if (size < ((xf6) arrayList.get(i2)).b.size() || i2 >= qp2.Q(arrayList)) {
                break;
            }
            size -= ((xf6) arrayList.get(i2)).b.size();
            i2++;
        }
        return new dt6(((xf6) arrayList.get(i2)).c, size, i - this.c, ((e() - i) - this.d) - 1, c(), d());
    }

    public final Object b(int i) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            int size2 = ((xf6) arrayList.get(i2)).b.size();
            if (size2 > i) {
                break;
            }
            i -= size2;
            i2++;
        }
        return ((xf6) arrayList.get(i2)).b.get(i);
    }

    public final int c() {
        Integer numValueOf;
        int[] iArr = ((xf6) is0.D0(this.a)).a;
        iArr.getClass();
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i > i3) {
                        i = i3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    public final int d() {
        Integer numValueOf;
        int[] iArr = ((xf6) is0.N0(this.a)).a;
        iArr.getClass();
        if (iArr.length == 0) {
            numValueOf = null;
        } else {
            int i = iArr[0];
            int i2 = 1;
            int length = iArr.length - 1;
            if (1 <= length) {
                while (true) {
                    int i3 = iArr[i2];
                    if (i < i3) {
                        i = i3;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            numValueOf = Integer.valueOf(i);
        }
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    public final int e() {
        return this.c + this.b + this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ig4)) {
            return false;
        }
        ig4 ig4Var = (ig4) obj;
        return c() == ig4Var.c() && d() == ig4Var.d() && this.c == ig4Var.c && this.d == ig4Var.d && qp2.o(this.a, ig4Var.a);
    }

    public final yk6 f(ef4 ef4Var) {
        ef4Var.getClass();
        boolean z = ef4Var instanceof af4;
        ArrayList arrayList = this.a;
        if (!z) {
            if (!(ef4Var instanceof ye4)) {
                lw.r("Paging received an event to process StaticList or LoadStateUpdate while\nprocessing Inserts and Drops. If you see this exception, it is most\nlikely a bug in the library. Please file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
                return null;
            }
            yn2 yn2Var = new yn2(0, 0, 1);
            Iterator it = arrayList.iterator();
            int size = 0;
            while (it.hasNext()) {
                xf6 xf6Var = (xf6) it.next();
                for (int i : xf6Var.a) {
                    if (yn2Var.a(i)) {
                        size += xf6Var.b.size();
                        it.remove();
                        break;
                    }
                }
            }
            int i2 = this.b - size;
            this.b = i2;
            int i3 = this.d;
            this.d = 0;
            return new ng4(this.c + i2, size, 0, i3);
        }
        af4 af4Var = (af4) ef4Var;
        List list = af4Var.b;
        Iterator it2 = list.iterator();
        int size2 = 0;
        while (it2.hasNext()) {
            size2 += ((xf6) it2.next()).b.size();
        }
        int iOrdinal = af4Var.a.ordinal();
        if (iOrdinal == 0) {
            lw.r("Paging received a refresh event in the middle of an actively loading generation\nof PagingData. If you see this exception, it is most likely a bug in the library.\nPlease file a bug so we can fix it at:\nhttps://issuetracker.google.com/issues/new?component=413106");
            return null;
        }
        if (iOrdinal == 1) {
            int i4 = this.c;
            arrayList.addAll(0, list);
            this.b += size2;
            this.c = af4Var.c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                ns0.s0(arrayList2, ((xf6) it3.next()).b);
            }
            return new pg4(arrayList2, this.c, i4);
        }
        if (iOrdinal != 2) {
            bv1.p();
            return null;
        }
        int i5 = this.d;
        int i6 = this.b;
        arrayList.addAll(arrayList.size(), list);
        this.b += size2;
        this.d = af4Var.d;
        int i7 = this.c + i6;
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            ns0.s0(arrayList3, ((xf6) it4.next()).b);
        }
        return new mg4(i7, arrayList3, this.d, i5);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + (this.d * 31) + (this.c * 31) + (d() * 31) + (c() * 31);
    }

    public final String toString() throws IOException {
        int i = this.b;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(b(i2));
        }
        String strL0 = is0.L0(arrayList, null, null, null, null, 63);
        StringBuilder sb = new StringBuilder("[(");
        sb.append(this.c);
        sb.append(" placeholders), ");
        sb.append(strL0);
        sb.append(", (");
        return gt2.k(sb, this.d, " placeholders)]");
    }

    public ig4(af4 af4Var) {
        this(af4Var.c, af4Var.d, af4Var.b);
    }
}
