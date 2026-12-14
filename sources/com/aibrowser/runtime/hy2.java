package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.annotation.Inherited;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: loaded from: classes2.dex */
public final class hy2 implements z72 {
    public final /* synthetic */ byte k;
    public final oy2 l;

    public /* synthetic */ hy2(oy2 oy2Var, byte b) {
        this.k = b;
        this.l = oy2Var;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:132:0x0315  */
    /* JADX WARN: Code duplicated, block: B:134:0x033c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0346  */
    /* JADX WARN: Code duplicated, block: B:137:0x0348  */
    /* JADX WARN: Code duplicated, block: B:148:0x0370  */
    /* JADX WARN: Code duplicated, block: B:155:0x0385  */
    /* JADX WARN: Code duplicated, block: B:162:0x039a  */
    /* JADX WARN: Code duplicated, block: B:169:0x03af  */
    /* JADX WARN: Code duplicated, block: B:173:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:177:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:180:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x0148  */
    /* JADX WARN: Code duplicated, block: B:51:0x014d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0153  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r43v1 */
    /* JADX WARN: Type inference failed for: r43v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r43v3 */
    /* JADX WARN: Type inference failed for: r44v1 */
    /* JADX WARN: Type inference failed for: r44v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r44v3 */
    /* JADX WARN: Type inference failed for: r45v1 */
    /* JADX WARN: Type inference failed for: r45v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r45v3 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        z23 z23Var;
        uq3 uq3VarA;
        int i;
        Iterator it;
        h03 h03Var;
        yy2 yy2VarD;
        r25 r25VarM;
        fu1 fu1VarH;
        Object obj;
        r25 r25Var;
        r25 r25VarM2;
        zy2 zy2Var;
        ?? r43;
        ?? r44;
        ?? r45;
        ?? r42;
        cu0 cu0Var;
        ?? arrayList;
        gy2 gy2VarJ;
        Class cls;
        byte b = this.k;
        ly2 ly2Var = ly2.l;
        boolean z = true;
        int i2 = 0;
        gy2 gy2Var = null;
        oy2 oy2Var = this.l;
        switch (b) {
            case 0:
                return new ky2(oy2Var);
            case 1:
                return oy2Var.k0(oy2Var.i0().Z().J(), ly2.k);
            case 2:
                return oy2Var.k0(oy2Var.i0().Z().J(), ly2Var);
            case 3:
                um3 um3VarO0 = oy2Var.i0().o0();
                um3VarO0.getClass();
                return oy2Var.k0(um3VarO0, ly2Var);
            case 4:
                aq0 aq0VarG0 = oy2Var.g0();
                Class cls2 = oy2Var.l;
                a35 a35Var = ((ky2) oy2Var.m.getValue()).a;
                yz2 yz2Var = xy2.b[0];
                Object objA = a35Var.a();
                objA.getClass();
                ra5 ra5Var = (ra5) objA;
                wf1 wf1Var = ra5Var.a;
                xq3 xq3Var = wf1Var.b;
                if (aq0VarG0.c && cls2.isAnnotationPresent(Metadata.class)) {
                    yp0 yp0Var = wf1Var.t;
                    Set set = yp0.c;
                    z23Var = null;
                    uq3VarA = yp0Var.a(aq0VarG0, null);
                } else {
                    z23Var = null;
                    uq3VarA = yi8.a(xq3Var, aq0VarG0);
                }
                if (uq3VarA != null) {
                    return uq3VarA;
                }
                if (cls2.isSynthetic()) {
                    return oy2.f0(aq0VarG0, ra5Var);
                }
                x25 x25VarA = dn7.a(cls2);
                z23 z23Var2 = x25VarA != null ? x25VarA.b.a : z23Var;
                switch (z23Var2 != null ? my2.a[z23Var2.ordinal()] : -1) {
                    case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        bv1.m("Unresolved class: ", cls2, " (kind = ", z23Var2);
                        break;
                    case 0:
                    default:
                        bv1.p();
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        return oy2.f0(aq0VarG0, ra5Var);
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        bv1.m("Unknown class: ", cls2, " (kind = ", z23Var2);
                        break;
                }
                return z23Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                cu0 cu0Var2 = jx1.a;
                HashMap map = new HashMap();
                boolean z2 = hw2.m(oy2Var).getAnnotation(Metadata.class) != null;
                HashMap map2 = new HashMap();
                eu1 eu1Var = eu1.a;
                if (z2) {
                    for (r25 r25Var2 : jx1.b(oy2Var)) {
                        if (!jx1.d(oy2Var, r25Var2)) {
                            map2.put(jx1.h(r25Var2, eu1Var), r25Var2);
                        }
                    }
                }
                Iterator it2 = oy2Var.d().iterator();
                ?? r9 = 0;
                ?? r10 = 0;
                while (true) {
                    boolean zHasNext = it2.hasNext();
                    du1 du1Var = du1.a;
                    if (!zHasNext) {
                        boolean z3 = z2;
                        int i3 = i2;
                        ?? r11 = r9;
                        ?? r12 = r10;
                        for (Map.Entry entry : map2.entrySet()) {
                            fu1 fu1Var = (fu1) entry.getKey();
                            r25 r25Var3 = (r25) entry.getValue();
                            int i4 = (r11 != 0 || jx1.e(r25Var3)) ? 1 : i3;
                            int i5 = (r12 != 0 || r25Var3.Q()) ? 1 : i3;
                            map.put(new fu1(fu1Var.a, fu1Var.b, fu1Var.c, fu1Var.d, fu1Var.e, fu1Var.f, fu1Var.g, fu1Var.h, du1Var), r25Var3);
                            r11 = i4;
                            r12 = i5;
                        }
                        if (!z3) {
                            for (r25 r25Var4 : jx1.b(oy2Var)) {
                                if (!jx1.d(oy2Var, r25Var4)) {
                                    r11 = (r11 != 0 || jx1.e(r25Var4)) ? 1 : i3;
                                    r12 = (r12 != 0 || r25Var4.Q()) ? 1 : i3;
                                    map.put(jx1.h(r25Var4, du1Var), r25Var4);
                                }
                            }
                        }
                        return new hx1(map, r11, r12);
                    }
                    a03 a03Var = (a03) it2.next();
                    vy2 vy2VarJ = a03Var.J();
                    gy2 gy2Var2 = vy2VarJ instanceof gy2 ? (gy2) vy2VarJ : gy2Var;
                    if (gy2Var2 == null) {
                        lw.k("Non-denotable supertypes are not possible. Supertype '", a03Var, "' appears non-denotable in class '", oy2Var);
                        return null;
                    }
                    h03 h03Var2 = h03.c;
                    h03 h03VarA = do8.a(a03Var);
                    hx1 hx1VarC = jx1.c(gy2Var2);
                    r9 = (r9 != 0 || hx1VarC.b) ? z : i2;
                    r10 = (r10 != 0 || hx1VarC.c) ? z : i2;
                    Iterator it3 = hx1VarC.a.entrySet().iterator();
                    while (it3.hasNext()) {
                        r25 r25Var5 = (r25) ((Map.Entry) it3.next()).getValue();
                        fy2 fy2Var = ((s25) r25Var5).k;
                        fy2Var.getClass();
                        h03VarA.getClass();
                        h03 h03Var3 = fy2Var.a;
                        if (h03Var3 != null) {
                            Map map3 = h03Var3.a;
                            boolean z4 = h03VarA.b;
                            i = i2;
                            if (h03Var3.b) {
                                z2 = z2;
                                it = it2;
                            } else {
                                if (map3.isEmpty()) {
                                    h03Var3 = h03.c.a(z4);
                                } else if (h03VarA.a.isEmpty()) {
                                    h03Var3 = h03Var3.a(z4);
                                } else {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(map3.size()));
                                    for (Map.Entry entry2 : map3.entrySet()) {
                                        Object key = entry2.getKey();
                                        f03 f03VarB = (f03) entry2.getValue();
                                        boolean z5 = z2;
                                        a03 a03Var2 = f03VarB.b;
                                        Iterator it4 = it2;
                                        j03 j03Var = f03VarB.a;
                                        if (a03Var2 != null && j03Var != null) {
                                            f03VarB = h03VarA.b(a03Var2, j03Var);
                                        }
                                        linkedHashMap.put(key, f03VarB);
                                        z2 = z5;
                                        it2 = it4;
                                    }
                                    z2 = z2;
                                    it = it2;
                                    h03Var3 = new h03(linkedHashMap, z4);
                                }
                                z2 = z2;
                                it = it2;
                            }
                            if (h03Var3 != null) {
                                h03Var = h03Var3;
                            }
                            fy2 fy2VarA = fy2.a(fy2Var, h03Var, null, null, null, null, false, false, false, false, 510);
                            yy2VarD = ((s25) r25Var5).k.d;
                            if (yy2VarD == null) {
                                yy2VarD = r25Var5.D();
                            }
                            r25VarM = r25Var5.M(oy2Var, fy2.a(fy2VarA, null, null, Boolean.valueOf(jx1.e(r25Var5)), yy2VarD, r25Var5.getTypeParameters(), false, false, false, false, 483));
                            fu1VarH = jx1.h(r25VarM, eu1Var);
                            if (!map2.containsKey(fu1VarH)) {
                                HashMap map4 = map2;
                                fu1 fu1Var2 = new fu1(fu1VarH.a, fu1VarH.b, fu1VarH.c, fu1VarH.d, fu1VarH.e, fu1VarH.f, fu1VarH.g, fu1VarH.h, du1Var);
                                obj = map.get(fu1Var2);
                                if (obj != null) {
                                    r25Var = (r25) obj;
                                    if (j31.b.compare(r25Var, r25VarM) <= 0) {
                                        r25VarM2 = r25Var;
                                    } else {
                                        r25VarM2 = r25VarM;
                                    }
                                    if ((r25Var instanceof zy2) && (r25VarM instanceof zy2)) {
                                        yy2 yy2VarD2 = r25VarM2.D();
                                        fy2 fy2Var2 = ((s25) r25VarM2).k;
                                        zy2Var = (zy2) r25Var;
                                        if (!zy2Var.p() || ((zy2) r25VarM).p()) {
                                            r43 = 1;
                                        } else {
                                            r43 = i;
                                        }
                                        if (!zy2Var.t() || ((zy2) r25VarM).t()) {
                                            r44 = 1;
                                        } else {
                                            r44 = i;
                                        }
                                        if (!zy2Var.j() || ((zy2) r25VarM).j()) {
                                            r45 = 1;
                                        } else {
                                            r45 = i;
                                        }
                                        if (!zy2Var.l() || ((zy2) r25VarM).l()) {
                                            r42 = 1;
                                        } else {
                                            r42 = i;
                                        }
                                        cu0Var = jx1.a;
                                        cu0Var.getClass();
                                        if (cu0Var.compare(r25Var, r25VarM) > 0) {
                                            r25Var = r25VarM;
                                        }
                                        r25VarM2 = r25VarM2.M(yy2VarD2, fy2.a(fy2Var2, null, r25Var.n(), null, null, null, r42, r43, r44, r45, 29));
                                    }
                                    if (r25VarM2 != null) {
                                        r25VarM = r25VarM2;
                                    }
                                }
                                map.put(fu1Var2, r25VarM);
                                map2 = map4;
                            }
                            i2 = i;
                            it2 = it;
                            z = true;
                            gy2Var = null;
                        } else {
                            z2 = z2;
                            i = i2;
                            it = it2;
                        }
                        h03Var = h03VarA;
                        fy2 fy2VarA2 = fy2.a(fy2Var, h03Var, null, null, null, null, false, false, false, false, 510);
                        yy2VarD = ((s25) r25Var5).k.d;
                        if (yy2VarD == null) {
                            yy2VarD = r25Var5.D();
                        }
                        r25VarM = r25Var5.M(oy2Var, fy2.a(fy2VarA2, null, null, Boolean.valueOf(jx1.e(r25Var5)), yy2VarD, r25Var5.getTypeParameters(), false, false, false, false, 483));
                        fu1VarH = jx1.h(r25VarM, eu1Var);
                        if (!map2.containsKey(fu1VarH)) {
                            HashMap map5 = map2;
                            fu1 fu1Var3 = new fu1(fu1VarH.a, fu1VarH.b, fu1VarH.c, fu1VarH.d, fu1VarH.e, fu1VarH.f, fu1VarH.g, fu1VarH.h, du1Var);
                            obj = map.get(fu1Var3);
                            if (obj != null) {
                                r25Var = (r25) obj;
                                if (j31.b.compare(r25Var, r25VarM) <= 0) {
                                    r25VarM2 = r25Var;
                                } else {
                                    r25VarM2 = r25VarM;
                                }
                                if (r25Var instanceof zy2) {
                                    yy2 yy2VarD3 = r25VarM2.D();
                                    fy2 fy2Var3 = ((s25) r25VarM2).k;
                                    zy2Var = (zy2) r25Var;
                                    if (zy2Var.p()) {
                                        r43 = 1;
                                    } else {
                                        r43 = 1;
                                    }
                                    if (zy2Var.t()) {
                                        r44 = 1;
                                    } else {
                                        r44 = 1;
                                    }
                                    if (zy2Var.j()) {
                                        r45 = 1;
                                    } else {
                                        r45 = 1;
                                    }
                                    if (zy2Var.l()) {
                                        r42 = 1;
                                    } else {
                                        r42 = 1;
                                    }
                                    cu0Var = jx1.a;
                                    cu0Var.getClass();
                                    if (cu0Var.compare(r25Var, r25VarM) > 0) {
                                        r25Var = r25VarM;
                                    }
                                    r25VarM2 = r25VarM2.M(yy2VarD3, fy2.a(fy2Var3, null, r25Var.n(), null, null, null, r42, r43, r44, r45, 29));
                                }
                                if (r25VarM2 != null) {
                                    r25VarM = r25VarM2;
                                }
                            }
                            map.put(fu1Var3, r25VarM);
                            map2 = map5;
                        }
                        i2 = i;
                        it2 = it;
                        z = true;
                        gy2Var = null;
                    }
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                Class cls3 = oy2Var.l;
                Annotation[] annotations = cls3.getAnnotations();
                if (annotations.length != cls3.getDeclaredAnnotations().length) {
                    ArrayList arrayList2 = new ArrayList();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Class superclass = cls3;
                    do {
                        Annotation[] declaredAnnotations = superclass.getDeclaredAnnotations();
                        for (int length = declaredAnnotations.length - 1; -1 < length; length--) {
                            Annotation annotation = declaredAnnotations[length];
                            if (!oy2.n.contains(hw2.m(hw2.j(annotation)).getName())) {
                                if (superclass != cls3) {
                                    c62 c62Var = uo6.a;
                                    if (hw2.m(hw2.j(annotation)).getAnnotation(Inherited.class) != null) {
                                        if (uo6.j(hw2.j(annotation))) {
                                            Class<?> componentType = hw2.m(hw2.j(annotation)).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                            componentType.getClass();
                                            if (hw2.m(f35.a.b(componentType)).getAnnotation(Inherited.class) != null) {
                                                c62 c62Var2 = uo6.a;
                                                gy2VarJ = hw2.j(annotation);
                                                if (uo6.j(gy2VarJ)) {
                                                    Class<?> componentType2 = hw2.m(gy2VarJ).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                                    componentType2.getClass();
                                                    gy2VarJ = f35.a.b(componentType2);
                                                }
                                                cls = (Class) linkedHashMap2.get(gy2VarJ);
                                                if (cls == null) {
                                                    linkedHashMap2.put(gy2VarJ, superclass);
                                                }
                                                if (cls != null || cls.equals(superclass)) {
                                                    arrayList2.add(annotation);
                                                }
                                            }
                                        } else {
                                            c62 c62Var3 = uo6.a;
                                            gy2VarJ = hw2.j(annotation);
                                            if (uo6.j(gy2VarJ)) {
                                                Class<?> componentType3 = hw2.m(gy2VarJ).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                                componentType3.getClass();
                                                gy2VarJ = f35.a.b(componentType3);
                                            }
                                            cls = (Class) linkedHashMap2.get(gy2VarJ);
                                            if (cls == null) {
                                                linkedHashMap2.put(gy2VarJ, superclass);
                                            }
                                            if (cls != null) {
                                                arrayList2.add(annotation);
                                            } else {
                                                arrayList2.add(annotation);
                                            }
                                        }
                                    }
                                } else {
                                    c62 c62Var4 = uo6.a;
                                    gy2VarJ = hw2.j(annotation);
                                    if (uo6.j(gy2VarJ)) {
                                        Class<?> componentType4 = hw2.m(gy2VarJ).getDeclaredMethod("value", null).getReturnType().getComponentType();
                                        componentType4.getClass();
                                        gy2VarJ = f35.a.b(componentType4);
                                    }
                                    cls = (Class) linkedHashMap2.get(gy2VarJ);
                                    if (cls == null) {
                                        linkedHashMap2.put(gy2VarJ, superclass);
                                    }
                                    if (cls != null) {
                                        arrayList2.add(annotation);
                                    } else {
                                        arrayList2.add(annotation);
                                    }
                                }
                            }
                        }
                        superclass = superclass.getSuperclass();
                    } while (superclass != null);
                    arrayList = is0.X0(arrayList2);
                } else {
                    arrayList = new ArrayList();
                    int length2 = annotations.length;
                    while (i2 < length2) {
                        Annotation annotation2 = annotations[i2];
                        if (!oy2.n.contains(hw2.m(hw2.j(annotation2)).getName())) {
                            arrayList.add(annotation2);
                        }
                        i2++;
                    }
                }
                return uo6.t(arrayList);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                Class cls4 = oy2Var.l;
                if (cls4.isAnonymousClass()) {
                    return null;
                }
                aq0 aq0VarG1 = oy2Var.g0();
                if (!aq0VarG1.c) {
                    String strB = aq0VarG1.f().b();
                    strB.getClass();
                    return strB;
                }
                String simpleName = cls4.getSimpleName();
                Method enclosingMethod = cls4.getEnclosingMethod();
                if (enclosingMethod != null) {
                    return j06.D0(simpleName, enclosingMethod.getName() + '$', simpleName);
                }
                Constructor<?> enclosingConstructor = cls4.getEnclosingConstructor();
                if (enclosingConstructor == null) {
                    int iL0 = j06.l0(simpleName, '$', 0, 6);
                    return iL0 == -1 ? simpleName : simpleName.substring(iL0 + 1, simpleName.length());
                }
                return j06.D0(simpleName, enclosingConstructor.getName() + '$', simpleName);
            default:
                if (oy2Var.l.isAnonymousClass()) {
                    return null;
                }
                aq0 aq0VarG2 = oy2Var.g0();
                if (aq0VarG2.c) {
                    return null;
                }
                return aq0VarG2.a().a.a;
        }
    }

    public /* synthetic */ hy2(oy2 oy2Var, ky2 ky2Var, byte b) {
        this.k = b;
        this.l = oy2Var;
    }
}
