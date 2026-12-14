package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n14 implements pi4 {
    public final List a;
    public final int b;
    public final boolean c;

    public n14(List list) {
        boolean z;
        this.a = list;
        Iterator it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            int iIntValue = 1;
            if (!it.hasNext()) {
                break;
            }
            Integer numB = ((j14) it.next()).b();
            if (numB != null) {
                iIntValue = numB.intValue();
            }
            i2 += iIntValue;
        }
        this.b = i2;
        List list2 = this.a;
        if (list2.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((j14) it2.next()).b() == null) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        this.c = z;
        List list3 = this.a;
        if (!list3.isEmpty()) {
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                Integer numB2 = ((j14) it3.next()).b();
                if ((numB2 != null ? numB2.intValue() : Integer.MAX_VALUE) <= 0) {
                    lw.n("Failed requirement.");
                    throw null;
                }
            }
        }
        List list4 = this.a;
        if (!list4.isEmpty()) {
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                if (((j14) it4.next()).b() == null && (i = i + 1) < 0) {
                    qp2.k0();
                    throw null;
                }
            }
        }
        if (i <= 1) {
            return;
        }
        List list5 = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list5) {
            if (((j14) obj).b() == null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((j14) it5.next()).b);
        }
        zu3.h("At most one variable-length numeric field in a row is allowed, but got several: ", arrayList2, ". Parsing is undefined: for example, with variable-length month number and variable-length day of month, '111' can be parsed as Jan 11th or Nov 1st.");
        throw null;
    }

    @Override // com.aibrowser.runtime.pi4
    public final Object a(s11 s11Var, CharSequence charSequence, int i) {
        charSequence.getClass();
        int i2 = this.b;
        if (i + i2 > charSequence.length()) {
            return new li4(i, new p73(this, (byte) 8));
        }
        k15 k15Var = new k15();
        while (k15Var.k + i < charSequence.length() && ka8.a(charSequence.charAt(k15Var.k + i))) {
            k15Var.k++;
        }
        if (k15Var.k < i2) {
            return new li4(i, new m73(k15Var, this, (byte) 4));
        }
        List list = this.a;
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            Integer numB = ((j14) list.get(i3)).b();
            int iIntValue = (numB != null ? numB.intValue() : (k15Var.k - i2) + 1) + i;
            k14 k14VarA = ((j14) list.get(i3)).a(s11Var, charSequence, i, iIntValue);
            if (k14VarA != null) {
                return new li4(i, new m14((byte) 0, i3, charSequence.subSequence(i, iIntValue).toString(), this, k14VarA));
            }
            i3++;
            i = iIntValue;
        }
        return Integer.valueOf(i);
    }

    public final String b() {
        List<j14> list = this.a;
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        for (j14 j14Var : list) {
            Integer numB = j14Var.b();
            arrayList.add((numB == null ? "at least one digit" : numB + " digits") + " for " + j14Var.b);
        }
        boolean z = this.c;
        int i = this.b;
        if (z) {
            return "a number with at least " + i + " digits: " + arrayList;
        }
        return "a number with exactly " + i + " digits: " + arrayList;
    }

    public final String toString() {
        return b();
    }
}
