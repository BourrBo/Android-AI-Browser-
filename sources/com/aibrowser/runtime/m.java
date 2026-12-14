package com.aibrowser.runtime;

import android.view.KeyEvent;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements k82 {
    public final /* synthetic */ byte k;
    public Object l;

    public /* synthetic */ m() {
        this.k = (byte) 27;
    }

    /* JADX WARN: Code duplicated, block: B:166:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:205:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:207:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:251:0x0594  */
    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:396:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [int] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.aibrowser.runtime.m33, com.aibrowser.runtime.o] */
    /* JADX WARN: Type inference failed for: r13v10, types: [int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        aj6 aj6VarS0;
        boolean zIsEmpty;
        c62 c62VarC;
        Object next;
        ie4 ie4Var;
        xf1 xf1Var;
        ie4 ie4Var2;
        Object next2;
        boolean zEquals;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        gp2 gp2Var = null;
        boolean z = true;
        boolean z2 = false;
        switch (b) {
            case 0:
                lc lcVar = (lc) this.l;
                x25 x25Var = (x25) obj;
                x25Var.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                eh0 eh0Var = new eh0(lcVar, map, map2);
                Class cls = x25Var.a;
                Method[] declaredMethods = cls.getDeclaredMethods();
                declaredMethods.getClass();
                int length = declaredMethods.length;
                int i = 0;
                while (i < length) {
                    Method method = declaredMethods[i];
                    cv3 cv3VarE = cv3.e(method.getName());
                    StringBuilder sb = new StringBuilder("(");
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    parameterTypes.getClass();
                    int length2 = parameterTypes.length;
                    for (?? r14 = z2; r14 < length2; r14++) {
                        Class<?> cls2 = parameterTypes[r14];
                        cls2.getClass();
                        sb.append(p15.b(cls2));
                    }
                    sb.append(")");
                    Class<?> returnType = method.getReturnType();
                    returnType.getClass();
                    sb.append(p15.b(returnType));
                    String string = sb.toString();
                    String strB = cv3VarE.b();
                    strB.getClass();
                    ?? oVar = new o(eh0Var, new wm3(strB.concat(string)));
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    declaredAnnotations.getClass();
                    int length3 = declaredAnnotations.length;
                    for (?? r13 = z2; r13 < length3; r13++) {
                        Annotation annotation = declaredAnnotations[r13];
                        annotation.getClass();
                        ym7.d(oVar, annotation);
                    }
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    parameterAnnotations.getClass();
                    Annotation[][] annotationArr = parameterAnnotations;
                    int length4 = annotationArr.length;
                    for (?? r11 = z2; r11 < length4; r11++) {
                        Annotation[] annotationArr2 = annotationArr[r11];
                        annotationArr2.getClass();
                        int length5 = annotationArr2.length;
                        for (?? r15 = z2; r15 < length5; r15++) {
                            Annotation annotation2 = annotationArr2[r15];
                            Class cls3 = cls;
                            Class clsM = hw2.m(hw2.j(annotation2));
                            Method[] methodArr = declaredMethods;
                            int i2 = length;
                            zz zzVarN = oVar.N(r11, p15.a(clsM), new o15(annotation2));
                            if (zzVarN != null) {
                                ym7.e(zzVarN, annotation2, clsM);
                            }
                            cls = cls3;
                            declaredMethods = methodArr;
                            length = i2;
                        }
                        z2 = false;
                    }
                    oVar.b();
                    i++;
                    z2 = false;
                }
                Class cls4 = cls;
                Constructor<?>[] declaredConstructors = cls4.getDeclaredConstructors();
                declaredConstructors.getClass();
                int length6 = declaredConstructors.length;
                int i3 = 0;
                while (i3 < length6) {
                    Constructor<?> constructor = declaredConstructors[i3];
                    cv3 cv3Var = kx5.e;
                    constructor.getClass();
                    StringBuilder sb2 = new StringBuilder("(");
                    Class<?>[] parameterTypes2 = constructor.getParameterTypes();
                    parameterTypes2.getClass();
                    for (Class<?> cls5 : parameterTypes2) {
                        cls5.getClass();
                        sb2.append(p15.b(cls5));
                    }
                    sb2.append(")V");
                    String string2 = sb2.toString();
                    cv3Var.getClass();
                    String strB2 = cv3Var.b();
                    strB2.getClass();
                    o oVar2 = new o(eh0Var, new wm3(strB2.concat(string2)));
                    Annotation[] declaredAnnotations2 = constructor.getDeclaredAnnotations();
                    declaredAnnotations2.getClass();
                    for (Annotation annotation3 : declaredAnnotations2) {
                        annotation3.getClass();
                        ym7.d(oVar2, annotation3);
                    }
                    Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
                    parameterAnnotations2.getClass();
                    if (parameterAnnotations2.length != 0) {
                        int length7 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                        int length8 = parameterAnnotations2.length;
                        for (int i4 = 0; i4 < length8; i4++) {
                            Annotation[] annotationArr3 = parameterAnnotations2[i4];
                            annotationArr3.getClass();
                            int length9 = annotationArr3.length;
                            int i5 = 0;
                            while (i5 < length9) {
                                Constructor<?>[] constructorArr = declaredConstructors;
                                Annotation annotation4 = annotationArr3[i5];
                                int i6 = length6;
                                Class clsM2 = hw2.m(hw2.j(annotation4));
                                int i7 = i3;
                                int i8 = length7;
                                Annotation[][] annotationArr4 = parameterAnnotations2;
                                zz zzVarN2 = oVar2.N(i4 + length7, p15.a(clsM2), new o15(annotation4));
                                if (zzVarN2 != null) {
                                    ym7.e(zzVarN2, annotation4, clsM2);
                                }
                                i5++;
                                declaredConstructors = constructorArr;
                                i3 = i7;
                                length6 = i6;
                                length7 = i8;
                                parameterAnnotations2 = annotationArr4;
                            }
                        }
                    }
                    Constructor<?>[] constructorArr2 = declaredConstructors;
                    int i9 = length6;
                    int i10 = i3;
                    oVar2.b();
                    i3 = i10 + 1;
                    declaredConstructors = constructorArr2;
                    length6 = i9;
                }
                Field[] declaredFields = cls4.getDeclaredFields();
                declaredFields.getClass();
                int length10 = declaredFields.length;
                int i11 = 0;
                while (i11 < length10) {
                    Field field = declaredFields[i11];
                    cv3 cv3VarE2 = cv3.e(field.getName());
                    Class<?> type = field.getType();
                    type.getClass();
                    String strB3 = p15.b(type);
                    String strB4 = cv3VarE2.b();
                    strB4.getClass();
                    wm3 wm3Var = new wm3(strB4 + '#' + strB3);
                    ArrayList arrayList = new ArrayList();
                    Annotation[] declaredAnnotations3 = field.getDeclaredAnnotations();
                    declaredAnnotations3.getClass();
                    int length11 = declaredAnnotations3.length;
                    int i12 = 0;
                    while (i12 < length11) {
                        Annotation annotation5 = declaredAnnotations3[i12];
                        annotation5.getClass();
                        Class clsM3 = hw2.m(hw2.j(annotation5));
                        Field[] fieldArr = declaredFields;
                        zz zzVarB = ((lc) eh0Var.l).B(p15.a(clsM3), new o15(annotation5), arrayList);
                        if (zzVarB != null) {
                            ym7.e(zzVarB, annotation5, clsM3);
                        }
                        i12++;
                        declaredFields = fieldArr;
                    }
                    Field[] fieldArr2 = declaredFields;
                    if (!arrayList.isEmpty()) {
                        ((HashMap) eh0Var.m).put(wm3Var, arrayList);
                    }
                    i11++;
                    declaredFields = fieldArr2;
                }
                return new xn(map, map2, map3);
            case 1:
                r rVar = (r) this.l;
                ((x43) obj).getClass();
                return (zr5) rVar.l.l.a();
            case 2:
                ew2 ew2Var = (ew2) this.l;
                c62 c62Var = (c62) obj;
                c62Var.getClass();
                oe0 oe0VarC = ew2Var.c(c62Var);
                if (oe0VarC == null) {
                    return null;
                }
                wf1 wf1Var = ew2Var.c;
                if (wf1Var != null) {
                    oe0VarC.u0(wf1Var);
                    return oe0VarC;
                }
                qp2.m0("components");
                throw null;
            case 3:
                qr5 qr5Var = (qr5) this.l;
                zs8 zs8Var = zs8.v;
                c2 c2Var = (c2) obj;
                c2Var.getClass();
                w43 w43Var = c2Var.a;
                if (qr5Var.b && w43Var != null) {
                    w43Var.getClass();
                    if (w43Var instanceof s43) {
                        z2 = w43Var instanceof yy4;
                    } else {
                        StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb3.append(w43Var);
                        sb3.append(", ");
                        lw.e(gt2.i(f35.a, w43Var.getClass(), sb3));
                    }
                    if (z2) {
                        return null;
                    }
                }
                if (w43Var == null || (aj6VarS0 = zs8Var.s0(w43Var)) == null) {
                    return null;
                }
                List listO = xc8.o(aj6VarS0);
                List listM = xc8.m(w43Var);
                Iterator it = listO.iterator();
                Iterator it2 = listM.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(js0.p0(listO, 10), js0.p0(listM, 10)));
                while (it.hasNext() && it2.hasNext()) {
                    vj6 vj6Var = (vj6) it.next();
                    pn6 pn6VarQ = xc8.q(zs8Var, (ti6) it2.next());
                    vs2 vs2Var = c2Var.b;
                    arrayList2.add(pn6VarQ == null ? new c2(null, vs2Var, vj6Var) : new c2(pn6VarQ, qn.b(((is2) ((o) qr5Var.d).l).j, vs2Var, pn6VarQ.getAnnotations()), vj6Var));
                }
                return arrayList2;
            case 4:
                vg1 vg1Var = (vg1) this.l;
                pn6 pn6Var = (pn6) obj;
                pn6Var.getClass();
                if (!zo8.a(pn6Var)) {
                    pq0 pq0VarA = pn6Var.o0().A();
                    z = (pq0VarA instanceof tj6) && !qp2.o(((tj6) pq0VarA).q(), vg1Var);
                }
                return Boolean.valueOf(z);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                g2 g2Var = (g2) this.l;
                f2 f2Var = (f2) obj;
                f2Var.getClass();
                pc2 pc2VarC = g2Var.c();
                Collection collection = f2Var.a;
                pc2VarC.getClass();
                collection.getClass();
                if (collection.isEmpty()) {
                    s43 s43VarB = g2Var.b();
                    List listV = s43VarB != null ? qp2.V(s43VarB) : null;
                    if (listV == null) {
                        listV = lq1.k;
                    }
                    collection = listV;
                }
                List listJ1 = collection instanceof List ? (List) collection : null;
                if (listJ1 == null) {
                    listJ1 = is0.j1(collection);
                }
                List listI = g2Var.i(listJ1);
                listI.getClass();
                f2Var.b = listI;
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                mc mcVar = new mc((lc) this.l, (byte) 0);
                za1 za1Var = ui1.a;
                od2 od2Var = mk3.a;
                od2 od2Var2 = od2Var.p;
                iq1 iq1Var = iq1.k;
                if (od2Var2.g0(iq1Var)) {
                    od2Var.p.c0(iq1Var, mcVar);
                } else {
                    mcVar.run();
                }
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                tm4.i((tm4) obj, (um4) this.l, 0, 0);
                return nm6Var;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                tm4 tm4Var = (tm4) obj;
                ArrayList arrayList3 = (ArrayList) this.l;
                int size = arrayList3.size() - 1;
                if (size >= 0) {
                    int i13 = 0;
                    while (true) {
                        tm4.i(tm4Var, (um4) arrayList3.get(i13), 0, 0);
                        if (i13 != size) {
                            i13++;
                        }
                    }
                }
                return nm6Var;
            case lo8.a /* 9 */:
                ur5 ur5Var = (ur5) this.l;
                ((ck0) obj).getClass();
                return Boolean.valueOf(ix5.i.containsKey(tq8.b(ur5Var)));
            case lo8.b /* 10 */:
                ((sz4) this.l).cancel();
                return nm6Var;
            case 11:
                tp0 tp0Var = (tp0) this.l;
                j25 j25Var = (j25) obj;
                j25Var.getClass();
                if (((Boolean) tp0Var.b.A(j25Var)).booleanValue()) {
                    Class<?> declaringClass = ((Method) j25Var.b()).getDeclaringClass();
                    declaringClass.getClass();
                    if (declaringClass.isInterface()) {
                        String strB5 = j25Var.c().b();
                        int iHashCode = strB5.hashCode();
                        if (iHashCode != -1776922004) {
                            if (iHashCode != -1295482945) {
                                if (iHashCode == 147696667 && strB5.equals("hashCode")) {
                                    zIsEmpty = ((ArrayList) j25Var.g()).isEmpty();
                                }
                            } else if (strB5.equals("equals")) {
                                p25 p25Var = (p25) is0.b1(j25Var.g());
                                n25 n25Var = p25Var != null ? p25Var.a : null;
                                c25 c25Var = n25Var instanceof c25 ? (c25) n25Var : null;
                                if (c25Var != null) {
                                    br2 br2Var = c25Var.b;
                                    if ((br2Var instanceof a25) && (c62VarC = ((a25) br2Var).c()) != null && qp2.o(c62VarC.a.a, "java.lang.Object")) {
                                        zIsEmpty = true;
                                    }
                                }
                            }
                            zIsEmpty = false;
                        } else if (strB5.equals("toString")) {
                            zIsEmpty = ((ArrayList) j25Var.g()).isEmpty();
                        } else {
                            zIsEmpty = false;
                        }
                        if (zIsEmpty) {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case lo8.c /* 12 */:
                yp0 yp0Var = (yp0) this.l;
                xp0 xp0Var = (xp0) obj;
                xp0Var.getClass();
                aq0 aq0Var = xp0Var.a;
                wf1 wf1Var2 = yp0Var.a;
                Iterator it3 = wf1Var2.k.iterator();
                while (it3.hasNext()) {
                    uq3 uq3VarC = ((vp0) it3.next()).c(aq0Var);
                    if (uq3VarC != null) {
                        return uq3VarC;
                    }
                }
                if (yp0.c.contains(aq0Var)) {
                    return null;
                }
                rp0 rp0VarC = xp0Var.b;
                if (rp0VarC == null && (rp0VarC = wf1Var2.d.c(aq0Var)) == null) {
                    return null;
                }
                ev3 ev3Var = rp0VarC.a;
                jv4 jv4Var = rp0VarC.b;
                y30 y30Var = rp0VarC.c;
                qw5 qw5Var = rp0VarC.d;
                aq0 aq0VarE = aq0Var.e();
                if (aq0VarE != null) {
                    uq3 uq3VarA = yp0Var.a(aq0VarE, null);
                    hg1 hg1Var = uq3VarA instanceof hg1 ? (hg1) uq3VarA : null;
                    if (hg1Var == null) {
                        return null;
                    }
                    if (!hg1Var.B0().m().contains(aq0Var.f())) {
                        return null;
                    }
                    xf1Var = hg1Var.v;
                } else {
                    le4 le4Var = wf1Var2.f;
                    c62 c62Var2 = aq0Var.a;
                    le4Var.getClass();
                    c62Var2.getClass();
                    ArrayList arrayList4 = new ArrayList();
                    le4Var.b(c62Var2, arrayList4);
                    Iterator it4 = arrayList4.iterator();
                    do {
                        if (it4.hasNext()) {
                            next = it4.next();
                            ie4Var2 = (ie4) next;
                            if (ie4Var2 instanceof oe0) {
                            }
                        } else {
                            next = null;
                        }
                        ie4Var = (ie4) next;
                        if (ie4Var == null) {
                            return null;
                        }
                        xw4 xw4Var = jv4Var.K;
                        xw4Var.getClass();
                        ri1 ri1Var = new ri1(xw4Var);
                        cr6 cr6Var = cr6.b;
                        ex4 ex4Var = jv4Var.M;
                        ex4Var.getClass();
                        cr6 cr6VarB = cb8.b(ex4Var);
                        ev3Var.getClass();
                        xf1Var = new xf1(wf1Var2, ev3Var, ie4Var, ri1Var, cr6VarB, y30Var, null, null, lq1.k);
                    } while (!((rg1) ((oe0) ie4Var2).J()).m().contains(aq0Var.f()));
                    ie4Var = (ie4) next;
                    if (ie4Var == null) {
                        return null;
                    }
                    xw4 xw4Var2 = jv4Var.K;
                    xw4Var2.getClass();
                    ri1 ri1Var2 = new ri1(xw4Var2);
                    cr6 cr6Var2 = cr6.b;
                    ex4 ex4Var2 = jv4Var.M;
                    ex4Var2.getClass();
                    cr6 cr6VarB2 = cb8.b(ex4Var2);
                    ev3Var.getClass();
                    xf1Var = new xf1(wf1Var2, ev3Var, ie4Var, ri1Var2, cr6VarB2, y30Var, null, null, lq1.k);
                }
                return new hg1(xf1Var, jv4Var, ev3Var, y30Var, qw5Var);
            case 13:
                mt4 mt4Var = (mt4) this.l;
                xq3 xq3Var = (xq3) obj;
                xq3Var.getClass();
                return xq3Var.f().r(mt4Var);
            case 14:
                ck0 ck0Var = (ck0) obj;
                if (ck0Var != null) {
                    ((qf1) this.l).a.B(ck0Var);
                    return nm6Var;
                }
                lw.n("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
                return null;
            case xb8.e /* 15 */:
                gp2 gp2Var2 = (gp2) this.l;
                x43 x43Var = (x43) obj;
                x43Var.getClass();
                LinkedHashSet linkedHashSet = gp2Var2.l;
                ArrayList arrayList5 = new ArrayList(js0.p0(linkedHashSet, 10));
                Iterator it5 = linkedHashSet.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((s43) it5.next()).q0(x43Var));
                    z2 = true;
                }
                if (z2) {
                    s43 s43Var = gp2Var2.k;
                    s43 s43VarQ0 = s43Var != null ? s43Var.q0(x43Var) : null;
                    arrayList5.isEmpty();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList5);
                    linkedHashSet2.hashCode();
                    gp2 gp2Var3 = new gp2(linkedHashSet2);
                    gp2Var3.k = s43VarQ0;
                    gp2Var = gp2Var3;
                }
                if (gp2Var != null) {
                    gp2Var2 = gp2Var;
                }
                return gp2Var2.a();
            case 16:
                y43 y43Var = (y43) this.l;
                c62 c62Var3 = (c62) obj;
                c62Var3.getClass();
                c62 c62Var4 = fs2.a;
                c14.f.getClass();
                d14 d14Var = b14.b;
                d14Var.getClass();
                s45 s45Var = (s45) ((el1) d14Var.m).A(c62Var3);
                if (s45Var != null) {
                    return s45Var;
                }
                d14 d14Var2 = fs2.c;
                d14Var2.getClass();
                gs2 gs2Var = (gs2) ((el1) d14Var2.m).A(c62Var3);
                if (gs2Var == null) {
                    return s45.IGNORE;
                }
                y43 y43Var2 = gs2Var.b;
                return (y43Var2 == null || y43Var2.n - y43Var.n > 0) ? gs2Var.a : gs2Var.c;
            case 17:
                cw2 cw2Var = (cw2) this.l;
                gh4 gh4Var = (gh4) obj;
                gh4Var.getClass();
                String str = (String) gh4Var.k;
                String str2 = (String) gh4Var.l;
                List listV2 = qp2.V(tn.a(cw2Var.k.n, ps4.m("'", str, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str2, "()' stdlib extension instead"), str2 + "()", "HIDDEN"));
                return listV2.isEmpty() ? pm8.m : new yn(listV2, (byte) 0);
            case 18:
                return Boolean.valueOf(qp2.o((gy2) obj, (gy2) this.l));
            case 19:
                k83 k83Var = (k83) this.l;
                q15 q15Var = (q15) obj;
                q15Var.getClass();
                cv3 cv3Var2 = wq2.a;
                return wq2.b(k83Var.k, q15Var, k83Var.m);
            case 20:
                m83 m83Var = (m83) this.l;
                ((x43) obj).getClass();
                return new q83(m83Var.t, m83Var, m83Var.r, m83Var.s != null, m83Var.A);
            case 21:
                cv3 cv3Var3 = (cv3) this.l;
                um3 um3Var = (um3) obj;
                um3Var.getClass();
                return um3Var.e(cv3Var3, ez3.o);
            case 22:
                h93 h93Var = (h93) this.l;
                o25 o25Var = (o25) obj;
                o25Var.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) h93Var.n;
                f91 f91Var = (f91) h93Var.m;
                Integer num = (Integer) linkedHashMap.get(o25Var);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                o oVar3 = (o) h93Var.l;
                oVar3.getClass();
                return new g93(sd8.b(new o((is2) oVar3.l, h93Var, (b73) oVar3.n), f91Var.getAnnotations()), o25Var, h93Var.k + iIntValue, f91Var);
            case 23:
                yq3 yq3Var = (yq3) this.l;
                c62 c62Var5 = (c62) obj;
                c62Var5.getClass();
                oe4 oe4Var = yq3Var.p;
                ci3 ci3Var = yq3Var.m;
                ((ne4) oe4Var).getClass();
                ci3Var.getClass();
                return new rb3(yq3Var, c62Var5, ci3Var);
            case 24:
                d14 d14Var3 = (d14) this.l;
                c62 c62Var6 = (c62) obj;
                c62Var6.getClass();
                Map map4 = (Map) d14Var3.l;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : map4.entrySet()) {
                    c62 c62Var7 = (c62) entry.getKey();
                    if (!c62Var6.equals(c62Var7)) {
                        c62Var7.getClass();
                        if (qp2.o(c62Var6.a.c() ? null : c62Var6.b(), c62Var7)) {
                        }
                    }
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                if (linkedHashMap2.isEmpty()) {
                    linkedHashMap2 = null;
                }
                if (linkedHashMap2 == null) {
                    return null;
                }
                Iterator it6 = linkedHashMap2.entrySet().iterator();
                if (it6.hasNext()) {
                    next2 = it6.next();
                    if (it6.hasNext()) {
                        int length12 = uj8.a((c62) ((Map.Entry) next2).getKey(), c62Var6).a.a.length();
                        do {
                            Object next3 = it6.next();
                            int length13 = uj8.a((c62) ((Map.Entry) next3).getKey(), c62Var6).a.a.length();
                            if (length12 > length13) {
                                next2 = next3;
                                length12 = length13;
                            }
                        } while (it6.hasNext());
                    }
                } else {
                    next2 = null;
                }
                Map.Entry entry2 = (Map.Entry) next2;
                if (entry2 != null) {
                    return entry2.getValue();
                }
                return null;
            case 25:
                ru5 ru5Var = (ru5) this.l;
                obj.getClass();
                ru5Var.add(obj);
                return nm6Var;
            case 26:
                a25 a25Var = (a25) this.l;
                Method method2 = (Method) obj;
                if (method2.isSynthetic()) {
                    z = false;
                } else if (a25Var.a.isEnum()) {
                    String name = method2.getName();
                    if (qp2.o(name, "values")) {
                        Class<?>[] parameterTypes3 = method2.getParameterTypes();
                        parameterTypes3.getClass();
                        if (parameterTypes3.length == 0) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (qp2.o(name, "valueOf")) {
                        zEquals = Arrays.equals(method2.getParameterTypes(), new Class[]{String.class});
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 27:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                hp4 hp4Var = (hp4) this.l;
                if (hp4Var != null) {
                    hp4Var.m = zBooleanValue;
                }
                return nm6Var;
            case 28:
                KeyEvent keyEvent = ((o03) obj).a;
                rl5 rl5Var = (rl5) this.l;
                if (rl3.f.m(keyEvent) == n03.COPY) {
                    rl5Var.b();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                up6 up6Var = (up6) this.l;
                ck0 ck0Var2 = (ck0) obj;
                ck0Var2.getClass();
                s43 type2 = ((up6) ck0Var2.K().get(up6Var.p)).getType();
                type2.getClass();
                return type2;
        }
    }

    public /* synthetic */ m(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }
}
