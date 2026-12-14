package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class qn {
    public static final LinkedHashMap c;
    public final xk a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (on onVar : on.values()) {
            String str = onVar.k;
            if (linkedHashMap.get(str) == null) {
                linkedHashMap.put(str, onVar);
            }
        }
        c = linkedHashMap;
    }

    public qn(xk xkVar) {
        this.a = xkVar;
    }

    public static ArrayList a(Object obj, boolean z) {
        jn jnVar = (jn) obj;
        jnVar.getClass();
        Map mapF = jnVar.f();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : mapF.entrySet()) {
            ns0.s0(arrayList, (!z || qp2.o((cv3) entry.getKey(), sv2.b)) ? j((rz0) entry.getValue()) : lq1.k);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:70:0x0133  */
    public static vs2 b(qn qnVar, vs2 vs2Var, wn wnVar) {
        boolean z;
        cr2 cr2Var;
        s45 s45VarH;
        cr2 cr2Var2;
        Object objC;
        Object next;
        gh4 gh4Var;
        vx6 vx6VarG;
        qnVar.getClass();
        xk xkVar = qnVar.a;
        boolean z2 = xkVar.l;
        if (!z2) {
            ArrayList<cr2> arrayList = new ArrayList();
            Iterator it = wnVar.iterator();
            while (true) {
                z = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                s45 s45Var = s45.IGNORE;
                cr2 cr2Var3 = null;
                if (z2 || (cr2Var = (cr2) dr2.b.get(d(next2))) == null) {
                    cr2Var2 = null;
                } else {
                    c62 c62VarD = d(next2);
                    if (c62VarD == null || !dr2.a.containsKey(c62VarD)) {
                        s45VarH = qnVar.h(next2);
                        if (s45VarH == null) {
                            s45VarH = ((qv2) xkVar.m).a;
                        }
                    } else {
                        s45VarH = (s45) ((m) xkVar.n).A(c62VarD);
                    }
                    if (s45VarH == s45Var) {
                        s45VarH = null;
                    }
                    if (s45VarH == null) {
                        cr2Var2 = null;
                    } else {
                        vx6 vx6VarA = vx6.a(cr2Var.a, null, s45VarH.a(), 1);
                        Collection collection = cr2Var.b;
                        boolean z3 = cr2Var.c;
                        boolean z4 = cr2Var.d;
                        boolean z5 = cr2Var.e;
                        collection.getClass();
                        cr2Var2 = new cr2(vx6VarA, collection, z3, z4, z5);
                    }
                }
                if (cr2Var2 != null) {
                    cr2Var3 = cr2Var2;
                } else {
                    if (((qv2) xkVar.m).d || (objC = c(next2, tv2.f)) == null) {
                        gh4Var = null;
                    } else {
                        Iterator it2 = e(next2).iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (qnVar.i(next) == null);
                        if (next == null) {
                            gh4Var = null;
                        } else {
                            ArrayList arrayListA = a(objC, true);
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            Iterator it3 = arrayListA.iterator();
                            while (it3.hasNext()) {
                                on onVar = (on) c.get((String) it3.next());
                                if (onVar != null) {
                                    linkedHashSet.add(onVar);
                                }
                            }
                            if (linkedHashSet.contains(on.TYPE_USE)) {
                                linkedHashSet = ko5.C(ko5.B(ix.f1(on.values()), on.TYPE_PARAMETER_BOUNDS), linkedHashSet);
                            }
                            gh4Var = new gh4(next, linkedHashSet);
                        }
                    }
                    if (gh4Var != null) {
                        Object obj = gh4Var.k;
                        Set set = (Set) gh4Var.l;
                        s45 s45VarH2 = qnVar.h(next2);
                        if (s45VarH2 == null && (s45VarH2 = qnVar.h(obj)) == null) {
                            s45VarH2 = ((qv2) xkVar.m).a;
                        }
                        if (s45VarH2 != s45Var) {
                            obj.getClass();
                            vx6 vx6VarG2 = qnVar.g(obj, false);
                            if (vx6VarG2 == null) {
                                Object objI = qnVar.i(obj);
                                if (objI != null) {
                                    s45 s45VarH3 = qnVar.h(obj);
                                    if (s45VarH3 == null) {
                                        s45VarH3 = ((qv2) xkVar.m).a;
                                    }
                                    if (s45VarH3 == s45Var || (vx6VarG = qnVar.g(objI, false)) == null) {
                                        vx6VarG2 = null;
                                    } else {
                                        vx6VarG2 = vx6.a(vx6VarG, null, s45VarH3.a(), 1);
                                    }
                                } else {
                                    vx6VarG2 = null;
                                }
                            }
                            if (vx6VarG2 != null) {
                                cr2Var3 = new cr2(vx6.a(vx6VarG2, null, s45VarH2.a(), 1), set, 28);
                            }
                        }
                    }
                }
                if (cr2Var3 != null) {
                    arrayList.add(cr2Var3);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(on.class);
                for (cr2 cr2Var4 : arrayList) {
                    for (on onVar2 : cr2Var4.b) {
                        enumMap.containsKey(onVar2);
                        enumMap.put(onVar2, cr2Var4);
                    }
                }
                EnumMap enumMap2 = vs2Var != null ? new EnumMap(vs2Var.a) : new EnumMap(on.class);
                for (Map.Entry entry : enumMap.entrySet()) {
                    on onVar3 = (on) entry.getKey();
                    cr2 cr2Var5 = (cr2) entry.getValue();
                    if (cr2Var5 != null) {
                        enumMap2.put(onVar3, cr2Var5);
                        z = true;
                    }
                }
                if (z) {
                    return new vs2(enumMap2);
                }
            }
        }
        return vs2Var;
    }

    public static Object c(Object obj, c62 c62Var) {
        for (Object obj2 : e(obj)) {
            if (qp2.o(d(obj2), c62Var)) {
                return obj2;
            }
        }
        return null;
    }

    public static c62 d(Object obj) {
        jn jnVar = (jn) obj;
        jnVar.getClass();
        return jnVar.e();
    }

    public static Iterable e(Object obj) {
        wn annotations;
        jn jnVar = (jn) obj;
        jnVar.getClass();
        uq3 uq3VarD = tf1.d(jnVar);
        return (uq3VarD == null || (annotations = uq3VarD.getAnnotations()) == null) ? lq1.k : annotations;
    }

    public static boolean f(Object obj, c62 c62Var) {
        Iterable iterableE = e(obj);
        if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
            return false;
        }
        Iterator it = iterableE.iterator();
        while (it.hasNext()) {
            if (qp2.o(d(it.next()), c62Var)) {
                return true;
            }
        }
        return false;
    }

    public static List j(rz0 rz0Var) {
        if (!(rz0Var instanceof hx)) {
            return rz0Var instanceof bu1 ? qp2.V(((bu1) rz0Var).c.c()) : lq1.k;
        }
        Iterable iterable = (Iterable) ((hx) rz0Var).a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ns0.s0(arrayList, j((rz0) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        if (r8.equals("ALWAYS") != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r8.equals("UNKNOWN") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r8.equals("NEVER") == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        if (r8.equals("MAYBE") == false) goto L42;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.aibrowser.runtime.vx6 g(java.lang.Object r8, boolean r9) {
        /*
            r7 = this;
            com.aibrowser.runtime.c62 r0 = d(r8)
            r1 = 0
            if (r0 != 0) goto L9
            goto L90
        L9:
            com.aibrowser.runtime.xk r7 = r7.a
            java.lang.Object r7 = r7.n
            com.aibrowser.runtime.m r7 = (com.aibrowser.runtime.m) r7
            java.lang.Object r7 = r7.A(r0)
            com.aibrowser.runtime.s45 r7 = (com.aibrowser.runtime.s45) r7
            r7.getClass()
            com.aibrowser.runtime.s45 r2 = com.aibrowser.runtime.s45.IGNORE
            if (r7 != r2) goto L1d
            return r1
        L1d:
            java.util.Set r2 = com.aibrowser.runtime.tv2.k
            boolean r2 = r2.contains(r0)
            com.aibrowser.runtime.e14 r3 = com.aibrowser.runtime.e14.m
            r4 = 0
            if (r2 == 0) goto L29
            goto L81
        L29:
            java.util.Set r2 = com.aibrowser.runtime.tv2.l
            boolean r2 = r2.contains(r0)
            com.aibrowser.runtime.e14 r5 = com.aibrowser.runtime.e14.l
            if (r2 == 0) goto L35
        L33:
            r3 = r5
            goto L81
        L35:
            java.util.Set r2 = com.aibrowser.runtime.tv2.m
            boolean r2 = r2.contains(r0)
            com.aibrowser.runtime.e14 r6 = com.aibrowser.runtime.e14.k
            if (r2 == 0) goto L41
        L3f:
            r3 = r6
            goto L81
        L41:
            com.aibrowser.runtime.c62 r2 = com.aibrowser.runtime.tv2.g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L90
            java.util.ArrayList r8 = a(r8, r4)
            java.lang.Object r8 = com.aibrowser.runtime.is0.E0(r8)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L81
            int r0 = r8.hashCode()
            switch(r0) {
                case 73135176: goto L78;
                case 74175084: goto L6f;
                case 433141802: goto L66;
                case 1933739535: goto L5d;
                default: goto L5c;
            }
        L5c:
            goto L90
        L5d:
            java.lang.String r0 = "ALWAYS"
            boolean r8 = r8.equals(r0)
            if (r8 == 0) goto L90
            goto L81
        L66:
            java.lang.String r0 = "UNKNOWN"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L3f
            goto L90
        L6f:
            java.lang.String r0 = "NEVER"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L90
        L78:
            java.lang.String r0 = "MAYBE"
            boolean r8 = r8.equals(r0)
            if (r8 != 0) goto L33
            goto L90
        L81:
            com.aibrowser.runtime.vx6 r8 = new com.aibrowser.runtime.vx6
            boolean r7 = r7.a()
            if (r7 != 0) goto L8b
            if (r9 == 0) goto L8c
        L8b:
            r4 = 1
        L8c:
            r8.<init>(r3, r4)
            return r8
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.qn.g(java.lang.Object, boolean):com.aibrowser.runtime.vx6");
    }

    public final s45 h(Object obj) {
        String str;
        qv2 qv2Var = (qv2) this.a.m;
        s45 s45Var = (s45) qv2Var.c.get(d(obj));
        if (s45Var != null) {
            return s45Var;
        }
        Object objC = c(obj, tv2.p);
        if (objC == null || (str = (String) is0.E0(a(objC, false))) == null) {
            return null;
        }
        s45 s45Var2 = qv2Var.b;
        if (s45Var2 != null) {
            return s45Var2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2137067054) {
            if (str.equals("IGNORE")) {
                return s45.IGNORE;
            }
            return null;
        }
        if (iHashCode == -1838656823) {
            if (str.equals("STRICT")) {
                return s45.STRICT;
            }
            return null;
        }
        if (iHashCode == 2656902 && str.equals("WARN")) {
            return s45.WARN;
        }
        return null;
    }

    public final Object i(Object obj) {
        Object objI;
        obj.getClass();
        if (!((qv2) this.a.m).d) {
            if (is0.y0(tv2.j, d(obj)) || f(obj, tv2.d)) {
                return obj;
            }
            if (f(obj, tv2.e)) {
                uq3 uq3VarD = tf1.d((jn) obj);
                uq3VarD.getClass();
                ConcurrentHashMap concurrentHashMap = this.b;
                Object obj2 = concurrentHashMap.get(uq3VarD);
                if (obj2 != null) {
                    return obj2;
                }
                Iterator it = e(obj).iterator();
                do {
                    if (!it.hasNext()) {
                        objI = null;
                        break;
                    }
                    objI = i(it.next());
                } while (objI == null);
                if (objI != null) {
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(uq3VarD, objI);
                    return objPutIfAbsent == null ? objI : objPutIfAbsent;
                }
            }
        }
        return null;
    }
}
