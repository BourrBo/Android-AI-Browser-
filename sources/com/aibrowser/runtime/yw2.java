package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yw2 implements ev3 {
    public static final List d;
    public final String[] a;
    public final Set b;
    public final ArrayList c;

    static {
        String strL0 = is0.L0(qp2.W('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listW = qp2.W(strL0.concat("/Any"), strL0.concat("/Nothing"), strL0.concat("/Unit"), strL0.concat("/Throwable"), strL0.concat("/Number"), strL0.concat("/Byte"), strL0.concat("/Double"), strL0.concat("/Float"), strL0.concat("/Int"), strL0.concat("/Long"), strL0.concat("/Short"), strL0.concat("/Boolean"), strL0.concat("/Char"), strL0.concat("/CharSequence"), strL0.concat("/String"), strL0.concat("/Comparable"), strL0.concat("/Enum"), strL0.concat("/Array"), strL0.concat("/ByteArray"), strL0.concat("/DoubleArray"), strL0.concat("/FloatArray"), strL0.concat("/IntArray"), strL0.concat("/LongArray"), strL0.concat("/ShortArray"), strL0.concat("/BooleanArray"), strL0.concat("/CharArray"), strL0.concat("/Cloneable"), strL0.concat("/Annotation"), strL0.concat("/collections/Iterable"), strL0.concat("/collections/MutableIterable"), strL0.concat("/collections/Collection"), strL0.concat("/collections/MutableCollection"), strL0.concat("/collections/List"), strL0.concat("/collections/MutableList"), strL0.concat("/collections/Set"), strL0.concat("/collections/MutableSet"), strL0.concat("/collections/Map"), strL0.concat("/collections/MutableMap"), strL0.concat("/collections/Map.Entry"), strL0.concat("/collections/MutableMap.MutableEntry"), strL0.concat("/collections/Iterator"), strL0.concat("/collections/MutableIterator"), strL0.concat("/collections/ListIterator"), strL0.concat("/collections/MutableListIterator"));
        d = listW;
        kk2 kk2VarO1 = is0.o1(listW);
        int iT = il3.T(js0.p0(kk2VarO1, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        Iterator it = kk2VarO1.iterator();
        while (true) {
            x0 x0Var = (x0) it;
            if (!((Iterator) x0Var.m).hasNext()) {
                return;
            }
            jk2 jk2Var = (jk2) x0Var.next();
            linkedHashMap.put((String) jk2Var.b, Integer.valueOf(jk2Var.a));
        }
    }

    public yw2(sx2 sx2Var, String[] strArr) {
        strArr.getClass();
        List list = sx2Var.m;
        Set setN1 = list.isEmpty() ? sq1.k : is0.n1(list);
        List<rx2> list2 = sx2Var.l;
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (rx2 rx2Var : list2) {
            int i = rx2Var.m;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(rx2Var);
            }
        }
        arrayList.trimToSize();
        this.a = strArr;
        this.b = setN1;
        this.c = arrayList;
    }

    @Override // com.aibrowser.runtime.ev3
    public final String a(int i) {
        return getString(i);
    }

    @Override // com.aibrowser.runtime.ev3
    public final boolean b(int i) {
        return this.b.contains(Integer.valueOf(i));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    @Override // com.aibrowser.runtime.ev3
    public final String getString(int i) {
        String strReplace;
        rx2 rx2Var = (rx2) this.c.get(i);
        int i2 = rx2Var.l;
        if ((i2 & 4) == 4) {
            Object obj = rx2Var.o;
            if (obj instanceof String) {
                strReplace = (String) obj;
            } else {
                wf0 wf0Var = (wf0) obj;
                String strO = wf0Var.o();
                if (wf0Var.h()) {
                    rx2Var.o = strO;
                }
                strReplace = strO;
            }
        } else if ((i2 & 2) == 2) {
            List list = d;
            int size = list.size();
            int i3 = rx2Var.n;
            if (i3 < 0 || i3 >= size) {
                strReplace = this.a[i];
            } else {
                strReplace = (String) list.get(i3);
            }
        } else {
            strReplace = this.a[i];
        }
        if (rx2Var.q.size() >= 2) {
            List list2 = rx2Var.q;
            list2.getClass();
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strReplace.length()) {
                strReplace = strReplace.substring(num.intValue(), num2.intValue());
            }
        }
        if (rx2Var.s.size() >= 2) {
            List list3 = rx2Var.s;
            list3.getClass();
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            strReplace.getClass();
            strReplace = strReplace.replace((char) num3.intValue(), (char) num4.intValue());
            strReplace.getClass();
        }
        qx2 qx2Var = rx2Var.p;
        if (qx2Var == null) {
            qx2Var = qx2.NONE;
        }
        int iOrdinal = qx2Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                strReplace.getClass();
                strReplace = strReplace.replace('$', '.');
                strReplace.getClass();
            } else {
                if (iOrdinal != 2) {
                    bv1.p();
                    return null;
                }
                if (strReplace.length() >= 2) {
                    strReplace = strReplace.substring(1, strReplace.length() - 1);
                }
                strReplace = strReplace.replace('$', '.');
                strReplace.getClass();
            }
        }
        strReplace.getClass();
        return strReplace;
    }
}
