package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jx1 {
    public static final cu0 a = new cu0(new k82[]{lf1.q, lf1.r}, 0);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (com.aibrowser.runtime.zo8.a(r0) == true) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.aibrowser.runtime.a03 a(com.aibrowser.runtime.a03 r7, java.lang.String r8) {
        /*
            boolean r0 = r7 instanceof com.aibrowser.runtime.v0
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r7
            com.aibrowser.runtime.v0 r0 = (com.aibrowser.runtime.v0) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L2a
            com.aibrowser.runtime.vy2 r2 = r0.J()
            boolean r2 = r2 instanceof com.aibrowser.runtime.wu1
            if (r2 != 0) goto L29
            boolean r2 = r0 instanceof com.aibrowser.runtime.cf1
            if (r2 == 0) goto L1b
            com.aibrowser.runtime.cf1 r0 = (com.aibrowser.runtime.cf1) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L2a
            com.aibrowser.runtime.s43 r0 = r0.l
            if (r0 == 0) goto L2a
            boolean r0 = com.aibrowser.runtime.zo8.a(r0)
            r2 = 1
            if (r0 != r2) goto L2a
        L29:
            return r7
        L2a:
            com.aibrowser.runtime.vy2 r0 = r7.J()
            if (r0 == 0) goto L6e
            java.util.List r2 = r7.I()
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = com.aibrowser.runtime.js0.p0(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L43:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L64
            java.lang.Object r4 = r2.next()
            com.aibrowser.runtime.f03 r4 = (com.aibrowser.runtime.f03) r4
            com.aibrowser.runtime.a03 r5 = r4.b
            if (r5 == 0) goto L58
            com.aibrowser.runtime.a03 r5 = a(r5, r8)
            goto L59
        L58:
            r5 = r1
        L59:
            com.aibrowser.runtime.j03 r4 = r4.a
            com.aibrowser.runtime.f03 r6 = new com.aibrowser.runtime.f03
            r6.<init>(r5, r4)
            r3.add(r6)
            goto L43
        L64:
            java.util.List r7 = r7.getAnnotations()
            r8 = 0
            com.aibrowser.runtime.v0 r7 = com.aibrowser.runtime.ao8.b(r0, r3, r8, r7)
            return r7
        L6e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Non-denotable parameter types are not possible. Some parameter types appear non-denotable for type '"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.Class r7 = r7.getClass()
            com.aibrowser.runtime.g35 r2 = com.aibrowser.runtime.f35.a
            com.aibrowser.runtime.gy2 r7 = r2.b(r7)
            java.lang.String r2 = "' ("
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = ") which belongs to member '"
            r1.append(r7)
            r1.append(r8)
            r7 = 39
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.jx1.a(com.aibrowser.runtime.a03, java.lang.String):com.aibrowser.runtime.a03");
    }

    public static final Collection b(gy2 gy2Var) {
        a35 a35Var = ((ky2) ((oy2) gy2Var).m.getValue()).s;
        yz2 yz2Var = ky2.w[16];
        Object objA = a35Var.a();
        objA.getClass();
        return (Collection) objA;
    }

    public static final hx1 c(gy2 gy2Var) {
        if (gy2Var instanceof oy2) {
            a35 a35Var = ((ky2) ((oy2) gy2Var).m.getValue()).u;
            yz2 yz2Var = ky2.w[18];
            Object objA = a35Var.a();
            objA.getClass();
            return (hx1) objA;
        }
        if (gy2Var instanceof zs3) {
            return c(((zs3) gy2Var).k);
        }
        zu3.s("Unknown type ", f35.a.b(gy2Var.getClass()));
        return null;
    }

    public static final boolean d(oy2 oy2Var, r25 r25Var) {
        Field fieldB;
        Class<?> declaringClass;
        if (r25Var.e() == k03.n) {
            return true;
        }
        if (e(r25Var) && oy2Var.h0() == bq0.INTERFACE) {
            return !(r25Var instanceof yz2) || (fieldB = an7.b((yz2) r25Var)) == null || (declaringClass = fieldB.getDeclaringClass()) == null || declaringClass.getAnnotation(Metadata.class) != null;
        }
        return false;
    }

    public static final boolean e(r25 r25Var) {
        r25Var.getClass();
        Boolean bool = ((s25) r25Var).k.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        rz2 rz2Var = (rz2) is0.F0(r25Var.r());
        return (rz2Var != null ? rz2Var.h() : null) != qz2.k;
    }

    public static final void f(String str) {
        str.getClass();
        throw new IllegalStateException(("Star projection in top level type is not possible. Star projection appeared in the following container: '" + str + '\'').toString());
    }

    public static final h03 g(List list, List list2) {
        list.getClass();
        list2.getClass();
        if (list.size() != list2.size()) {
            return null;
        }
        if (list.isEmpty()) {
            return h03.c;
        }
        ArrayList<gh4> arrayListP1 = is0.p1(list, list2);
        int iT = il3.T(js0.p0(arrayListP1, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT);
        for (gh4 gh4Var : arrayListP1) {
            c03 c03Var = (c03) gh4Var.k;
            c03 c03Var2 = (c03) gh4Var.l;
            f03 f03Var = f03.c;
            linkedHashMap.put(c03Var, co8.a(ao8.c(c03Var2, null, false, 7)));
        }
        return new h03(linkedHashMap, false);
    }

    public static final fu1 h(r25 r25Var, eh8 eh8Var) {
        pr5 pr5Var;
        Field fieldB;
        Class<?> declaringClass;
        List listG = r25Var.g();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((rz2) obj).h() != qz2.k) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(js0.p0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((rz2) it.next()).getType());
        }
        boolean z = r25Var instanceof yz2;
        if (z && (fieldB = an7.b((yz2) r25Var)) != null && (declaringClass = fieldB.getDeclaringClass()) != null && declaringClass.getAnnotation(Metadata.class) == null) {
            pr5Var = pr5.m;
        } else if (z) {
            pr5Var = pr5.l;
        } else {
            if (!(r25Var instanceof zy2)) {
                zu3.s("Unknown kind for ", f35.a.b(r25Var.getClass()));
                return null;
            }
            pr5Var = pr5.k;
        }
        pr5 pr5Var2 = pr5Var;
        zy2 zy2Var = r25Var instanceof zy2 ? (zy2) r25Var : null;
        Method methodC = zy2Var != null ? an7.c(zy2Var) : null;
        Type[] genericParameterTypes = methodC != null ? methodC.getGenericParameterTypes() : null;
        if (genericParameterTypes == null) {
            genericParameterTypes = new Type[0];
        }
        List listD1 = ix.d1(genericParameterTypes);
        Class<?>[] parameterTypes = methodC != null ? methodC.getParameterTypes() : null;
        if (parameterTypes == null) {
            parameterTypes = new Class[0];
        }
        return new fu1(pr5Var2, r25Var.getName(), methodC != null ? methodC.getName() : null, r25Var.getTypeParameters(), arrayList2, ix.d1(parameterTypes), listD1, e(r25Var), eh8Var);
    }
}
