package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ix5 {
    public static final ArrayList a;
    public static final ArrayList b;
    public static final Map c;
    public static final LinkedHashMap d;
    public static final Set e;
    public static final Set f;
    public static final ex5 g;
    public static final Map h;
    public static final LinkedHashMap i;
    public static final HashSet j;
    public static final LinkedHashMap k;

    static {
        Set setF1 = ix.f1(new String[]{"containsAll", "removeAll", "retainAll"});
        ArrayList arrayList = new ArrayList(js0.p0(setF1, 10));
        Iterator it = setF1.iterator();
        while (it.hasNext()) {
            arrayList.add(nb5.e("java/util/Collection", (String) it.next(), "Ljava/util/Collection;", cx2.BOOLEAN.m));
        }
        a = arrayList;
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ex5) it2.next()).e);
        }
        b = arrayList2;
        ArrayList arrayList3 = a;
        ArrayList arrayList4 = new ArrayList(js0.p0(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((ex5) it3.next()).b.b());
        }
        cx2 cx2Var = cx2.BOOLEAN;
        String str = cx2Var.m;
        String str2 = cx2Var.m;
        ex5 ex5VarE = nb5.e("java/util/Collection", "contains", "Ljava/lang/Object;", str);
        hx5 hx5Var = hx5.n;
        gh4 gh4Var = new gh4(ex5VarE, hx5Var);
        gh4 gh4Var2 = new gh4(nb5.e("java/util/Collection", "remove", "Ljava/lang/Object;", str2), hx5Var);
        gh4 gh4Var3 = new gh4(nb5.e("java/util/Map", "containsKey", "Ljava/lang/Object;", str2), hx5Var);
        gh4 gh4Var4 = new gh4(nb5.e("java/util/Map", "containsValue", "Ljava/lang/Object;", str2), hx5Var);
        gh4 gh4Var5 = new gh4(nb5.e("java/util/Map", "remove", "Ljava/lang/Object;Ljava/lang/Object;", str2), hx5Var);
        gh4 gh4Var6 = new gh4(nb5.e("java/util/Map", "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), hx5.o);
        ex5 ex5VarE2 = nb5.e("java/util/Map", "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        hx5 hx5Var2 = hx5.l;
        gh4 gh4Var7 = new gh4(ex5VarE2, hx5Var2);
        gh4 gh4Var8 = new gh4(nb5.e("java/util/Map", "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), hx5Var2);
        cx2 cx2Var2 = cx2.INT;
        ex5 ex5VarE3 = nb5.e("java/util/List", "indexOf", "Ljava/lang/Object;", cx2Var2.m);
        hx5 hx5Var3 = hx5.m;
        Map mapU = il3.U(gh4Var, gh4Var2, gh4Var3, gh4Var4, gh4Var5, gh4Var6, gh4Var7, gh4Var8, new gh4(ex5VarE3, hx5Var3), new gh4(nb5.e("java/util/List", "lastIndexOf", "Ljava/lang/Object;", cx2Var2.m), hx5Var3));
        c = mapU;
        LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(mapU.size()));
        for (Map.Entry entry : mapU.entrySet()) {
            linkedHashMap.put(((ex5) entry.getKey()).e, entry.getValue());
        }
        d = linkedHashMap;
        LinkedHashSet linkedHashSetC = ko5.C(c.keySet(), a);
        ArrayList arrayList5 = new ArrayList(js0.p0(linkedHashSetC, 10));
        Iterator it4 = linkedHashSetC.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((ex5) it4.next()).b);
        }
        e = is0.n1(arrayList5);
        ArrayList arrayList6 = new ArrayList(js0.p0(linkedHashSetC, 10));
        Iterator it5 = linkedHashSetC.iterator();
        while (it5.hasNext()) {
            arrayList6.add(((ex5) it5.next()).e);
        }
        f = is0.n1(arrayList6);
        cx2 cx2Var3 = cx2.INT;
        String str3 = cx2Var3.m;
        String str4 = cx2Var3.m;
        ex5 ex5VarE4 = nb5.e("java/util/List", "removeAt", str3, "Ljava/lang/Object;");
        g = ex5VarE4;
        Map mapU2 = il3.U(new gh4(new ex5("java/lang/Number", r64.w, "", cx2.BYTE.m), cv3.e("byteValue")), new gh4(new ex5("java/lang/Number", r64.v, "", cx2.SHORT.m), cv3.e("shortValue")), new gh4(new ex5("java/lang/Number", r64.u, "", str4), cv3.e("intValue")), new gh4(new ex5("java/lang/Number", r64.t, "", cx2.LONG.m), cv3.e("longValue")), new gh4(new ex5("java/lang/Number", r64.s, "", cx2.FLOAT.m), cv3.e("floatValue")), new gh4(new ex5("java/lang/Number", r64.r, "", cx2.DOUBLE.m), cv3.e("doubleValue")), new gh4(ex5VarE4, cv3.e("remove")), new gh4(nb5.e("java/lang/CharSequence", "get", str4, cx2.CHAR.m), cv3.e("charAt")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicInteger", "load", "", "I"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicInteger", "store", "I", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicInteger", "exchange", "I", "I"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicInteger", "fetchAndAdd", "I", "I"), cv3.e("getAndAdd")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicInteger", "addAndFetch", "I", "I"), cv3.e("addAndGet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLong", "load", "", "J"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLong", "store", "J", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLong", "exchange", "J", "J"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLong", "fetchAndAdd", "J", "J"), cv3.e("getAndAdd")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLong", "addAndFetch", "J", "J"), cv3.e("addAndGet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicBoolean", "load", "", "Z"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicBoolean", "store", "Z", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicBoolean", "exchange", "Z", "Z"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReference", "load", "", "Ljava/lang/Object;"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReference", "store", "Ljava/lang/Object;", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReference", "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "loadAt", "I", "I"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "storeAt", "II", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "exchangeAt", "II", "I"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "compareAndSetAt", "III", "Z"), cv3.e("compareAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "fetchAndAddAt", "II", "I"), cv3.e("getAndAdd")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicIntegerArray", "addAndFetchAt", "II", "I"), cv3.e("addAndGet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "loadAt", "I", "J"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "storeAt", "IJ", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "exchangeAt", "IJ", "J"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "compareAndSetAt", "IJJ", "Z"), cv3.e("compareAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "fetchAndAddAt", "IJ", "J"), cv3.e("getAndAdd")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicLongArray", "addAndFetchAt", "IJ", "J"), cv3.e("addAndGet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReferenceArray", "loadAt", "I", "Ljava/lang/Object;"), cv3.e("get")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReferenceArray", "storeAt", "ILjava/lang/Object;", "V"), cv3.e("set")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReferenceArray", "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), cv3.e("getAndSet")), new gh4(nb5.e("java/util/concurrent/atomic/AtomicReferenceArray", "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), cv3.e("compareAndSet")));
        h = mapU2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(il3.T(mapU2.size()));
        for (Map.Entry entry2 : mapU2.entrySet()) {
            linkedHashMap2.put(((ex5) entry2.getKey()).e, entry2.getValue());
        }
        i = linkedHashMap2;
        Map map = h;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : map.entrySet()) {
            ex5 ex5Var = (ex5) entry3.getKey();
            cv3 cv3Var = (cv3) entry3.getValue();
            String str5 = ex5Var.a;
            String str6 = ex5Var.c;
            String str7 = ex5Var.d;
            cv3Var.getClass();
            linkedHashSet.add(str5 + '.' + (cv3Var + '(' + str6 + ')' + str7));
        }
        Set setKeySet = h.keySet();
        HashSet hashSet = new HashSet();
        Iterator it6 = setKeySet.iterator();
        while (it6.hasNext()) {
            hashSet.add(((ex5) it6.next()).b);
        }
        j = hashSet;
        Set<Map.Entry> setEntrySet = h.entrySet();
        ArrayList<gh4> arrayList7 = new ArrayList(js0.p0(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList7.add(new gh4(((ex5) entry4.getKey()).b, entry4.getValue()));
        }
        int iT = il3.T(js0.p0(arrayList7, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iT);
        for (gh4 gh4Var9 : arrayList7) {
            linkedHashMap3.put((cv3) gh4Var9.l, (cv3) gh4Var9.k);
        }
        k = linkedHashMap3;
    }
}
