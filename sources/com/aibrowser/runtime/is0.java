package com.aibrowser.runtime;

import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class is0 extends ns0 {
    public static List A0(int i, List list) {
        list.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return j1(list);
        }
        int size = list.size() - i;
        if (size <= 0) {
            return lq1.k;
        }
        if (size == 1) {
            return qp2.V(M0(list));
        }
        ArrayList arrayList = new ArrayList(size);
        if (list instanceof RandomAccess) {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(list.get(i));
                i++;
            }
        } else {
            ListIterator listIterator = list.listIterator(i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static List B0(int i, List list) {
        list.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        int size = list.size() - i;
        if (size < 0) {
            size = 0;
        }
        return e1(list, size);
    }

    public static Object C0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return D0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        zu3.n("Collection is empty.");
        return null;
    }

    public static Object D0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(0);
        }
        zu3.n("List is empty.");
        return null;
    }

    public static Object E0(Iterable iterable) {
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static Object F0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static Object G0(int i, List list) {
        list.getClass();
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    public static int H0(Iterable iterable, Object obj) {
        iterable.getClass();
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                qp2.l0();
                throw null;
            }
            if (qp2.o(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static LinkedHashSet I0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        iterable2.getClass();
        Collection collectionJ1 = iterable2 instanceof Collection ? (Collection) iterable2 : j1(iterable2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : iterable) {
            if (collectionJ1.contains(obj)) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public static final void J0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, k82 k82Var) throws IOException {
        iterable.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        charSequence3.getClass();
        appendable.append(charSequence2);
        int i = 0;
        for (Object obj : iterable) {
            i++;
            if (i > 1) {
                appendable.append(charSequence);
            }
            fo2.e(appendable, obj, k82Var);
        }
        appendable.append(charSequence3);
    }

    public static /* synthetic */ void K0(Iterable iterable, Appendable appendable, String str, String str2, String str3, k82 k82Var, int i) throws IOException {
        if ((i & 2) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i & 4) != 0 ? "" : str2;
        String str6 = (i & 8) != 0 ? "" : str3;
        if ((i & 64) != 0) {
            k82Var = null;
        }
        J0(iterable, appendable, str4, str5, str6, "...", k82Var);
    }

    public static String L0(Iterable iterable, CharSequence charSequence, String str, String str2, k82 k82Var, int i) throws IOException {
        if ((i & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence2 = charSequence;
        String str3 = (i & 2) != 0 ? "" : str;
        String str4 = (i & 4) != 0 ? "" : str2;
        if ((i & 32) != 0) {
            k82Var = null;
        }
        iterable.getClass();
        charSequence2.getClass();
        str3.getClass();
        StringBuilder sb = new StringBuilder();
        J0(iterable, sb, charSequence2, str3, str4, "...", k82Var);
        return sb.toString();
    }

    public static Object M0(Iterable iterable) {
        if (iterable instanceof List) {
            return N0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            zu3.n("Collection is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static Object N0(List list) {
        list.getClass();
        if (!list.isEmpty()) {
            return list.get(list.size() - 1);
        }
        zu3.n("List is empty.");
        return null;
    }

    public static Object O0(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static Comparable P0(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static ArrayList Q0(List list, Object obj) {
        list.getClass();
        ArrayList arrayList = new ArrayList(js0.p0(list, 10));
        boolean z = false;
        for (Object obj2 : list) {
            boolean z2 = true;
            if (!z && qp2.o(obj2, obj)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    public static ArrayList R0(Iterable iterable, Iterable iterable2) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return T0((Collection) iterable, iterable2);
        }
        ArrayList arrayList = new ArrayList();
        ns0.s0(arrayList, iterable);
        ns0.s0(arrayList, iterable2);
        return arrayList;
    }

    public static ArrayList S0(Iterable iterable, Object obj) {
        if (iterable instanceof Collection) {
            return U0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        ns0.s0(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList T0(Collection collection, Iterable iterable) {
        collection.getClass();
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            ns0.s0(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection2.size() + collection.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static ArrayList U0(Collection collection, Object obj) {
        collection.getClass();
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static final int V0(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbP = ps4.p("Element index ", i, " must be in range [");
        sbP.append(new yn2(0, list.size() - 1, 1));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public static final int W0(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbP = ps4.p("Position index ", i, " must be in range [");
        sbP.append(new yn2(0, list.size(), 1));
        sbP.append("].");
        throw new IndexOutOfBoundsException(sbP.toString());
    }

    public static List X0(Iterable iterable) {
        iterable.getClass();
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return j1(iterable);
        }
        List listL1 = l1(iterable);
        Collections.reverse(listL1);
        return listL1;
    }

    public static Object Y0(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            return Z0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            zu3.n("Collection is empty.");
            return null;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        lw.n("Collection has more than one element.");
        return null;
    }

    public static Object Z0(List list) {
        list.getClass();
        int size = list.size();
        if (size == 0) {
            zu3.n("List is empty.");
            return null;
        }
        if (size == 1) {
            return list.get(0);
        }
        lw.n("List has more than one element.");
        return null;
    }

    public static Object a1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static Object b1(List list) {
        list.getClass();
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    public static List c1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listL1 = l1(iterable);
            ms0.q0(listL1);
            return listL1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return j1(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        comparableArr.getClass();
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static List d1(Iterable iterable, Comparator comparator) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            List listL1 = l1(iterable);
            ms0.r0(listL1, comparator);
            return listL1;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return j1(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        array.getClass();
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        return listAsList;
    }

    public static List e1(Iterable iterable, int i) {
        iterable.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return lq1.k;
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return j1(iterable);
            }
            if (i == 1) {
                return qp2.V(C0(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return qp2.e0(arrayList);
    }

    public static List f1(int i, List list) {
        list.getClass();
        if (i < 0) {
            lw.e(ps4.i("Requested element count ", i, " is less than zero."));
            return null;
        }
        if (i == 0) {
            return lq1.k;
        }
        int size = list.size();
        if (i >= size) {
            return j1(list);
        }
        if (i == 1) {
            return qp2.V(N0(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static boolean[] g1(List list) {
        boolean[] zArr = new boolean[list.size()];
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    public static final void h1(Iterable iterable, AbstractCollection abstractCollection) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            abstractCollection.add(it.next());
        }
    }

    public static int[] i1(Collection collection) {
        collection.getClass();
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static List j1(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return qp2.e0(l1(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return lq1.k;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        return qp2.V(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    public static ArrayList k1(Collection collection) {
        collection.getClass();
        return new ArrayList(collection);
    }

    public static final List l1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new ArrayList((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        h1(iterable, arrayList);
        return arrayList;
    }

    public static Set m1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        h1(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static Set n1(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size != 0) {
                if (size == 1) {
                    return hw2.w(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(il3.T(collection.size()));
                h1(iterable, linkedHashSet);
                return linkedHashSet;
            }
        } else {
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            h1(iterable, linkedHashSet2);
            int size2 = linkedHashSet2.size();
            if (size2 != 0) {
                return size2 != 1 ? linkedHashSet2 : hw2.w(linkedHashSet2.iterator().next());
            }
        }
        return sq1.k;
    }

    public static kk2 o1(Iterable iterable) {
        iterable.getClass();
        return new kk2(new s6(iterable, (byte) 13));
    }

    public static ArrayList p1(List list, Iterable iterable) {
        list.getClass();
        iterable.getClass();
        Iterator it = list.iterator();
        Iterator it2 = iterable.iterator();
        ArrayList arrayList = new ArrayList(Math.min(js0.p0(list, 10), js0.p0(iterable, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(new gh4(it.next(), it2.next()));
        }
        return arrayList;
    }

    public static os0 x0(Iterable iterable) {
        iterable.getClass();
        return new os0(iterable, (byte) 0);
    }

    public static boolean y0(Iterable iterable, Object obj) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return H0(iterable, obj) >= 0;
    }

    public static List z0(Iterable iterable) {
        iterable.getClass();
        return j1(m1(iterable));
    }
}
