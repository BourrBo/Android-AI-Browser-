package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class nz2 implements z72 {
    public final /* synthetic */ byte k;
    public final Object l;

    public /* synthetic */ nz2(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0140  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Iterable] */
    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        ?? V;
        List listAsList;
        oa oaVar;
        String property;
        int i;
        Executable executable;
        byte b = this.k;
        List listD1 = lq1.k;
        int length = 0;
        Object obj = this.l;
        switch (b) {
            case 0:
                oz2 oz2Var = (oz2) obj;
                a35 a35Var = oz2Var.d;
                yz2 yz2Var = oz2.g[0];
                x25 x25Var = (x25) a35Var.a();
                if (x25Var == null) {
                    return tm3.b;
                }
                a35 a35Var2 = oz2Var.a;
                yz2 yz2Var2 = xy2.b[0];
                Object objA = a35Var2.a();
                objA.getClass();
                oz5 oz5Var = ((ra5) objA).b;
                lg1 lg1Var = (lg1) oz5Var.l;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oz5Var.n;
                Class cls = x25Var.a;
                aq0 aq0VarA = p15.a(cls);
                Object obj2 = concurrentHashMap.get(aq0VarA);
                if (obj2 == null) {
                    c62 c62Var = p15.a(cls).a;
                    a33 a33Var = x25Var.b;
                    z23 z23Var = a33Var.a;
                    z23 z23Var2 = z23.MULTIFILE_CLASS;
                    if (z23Var == z23Var2) {
                        String[] strArr = a33Var.c;
                        if (z23Var != z23Var2) {
                            strArr = null;
                        }
                        if (strArr != null) {
                            listAsList = Arrays.asList(strArr);
                            listAsList.getClass();
                        } else {
                            listAsList = null;
                        }
                        if (listAsList != null) {
                            listD1 = listAsList;
                        }
                        V = new ArrayList();
                        Iterator it = listD1.iterator();
                        while (it.hasNext()) {
                            c62 c62Var2 = new c62(iw2.b((String) it.next()).a.replace('/', '.'));
                            c62 c62VarB = c62Var2.b();
                            cv3 cv3VarG = c62Var2.a.g();
                            c62 c62Var3 = c62.c;
                            d62 d62Var = tj8.a(cv3VarG).a;
                            d62Var.c();
                            fr2 fr2Var = (fr2) oz5Var.m;
                            lg1Var.c().c.getClass();
                            uo3.g.getClass();
                            String strZ = q06.Z(d62Var.a, '.', '$');
                            if (!c62VarB.a.c()) {
                                strZ = c62VarB + '.' + strZ;
                            }
                            fr2 fr2VarV = fr2Var.v(strZ);
                            x25 x25Var2 = fr2VarV != null ? (x25) fr2VarV.l : null;
                            if (x25Var2 != null) {
                                V.add(x25Var2);
                            }
                        }
                    } else {
                        V = qp2.V(x25Var);
                    }
                    oq1 oq1Var = new oq1(lg1Var.c().b, c62Var, (byte) 0);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = V.iterator();
                    while (it2.hasNext()) {
                        sg1 sg1VarA = lg1Var.a(oq1Var, (x25) it2.next());
                        if (sg1VarA != null) {
                            arrayList.add(sg1VarA);
                        }
                    }
                    um3 um3VarA = kc8.a("package " + c62Var + " (" + x25Var + ')', is0.j1(arrayList));
                    Object objPutIfAbsent = concurrentHashMap.putIfAbsent(aq0VarA, um3VarA);
                    obj2 = objPutIfAbsent == null ? um3VarA : objPutIfAbsent;
                }
                obj2.getClass();
                return (um3) obj2;
            case 1:
                return new s33((t33) obj);
            case 2:
                return new u33((v33) obj);
            case 3:
                return new w33((x33) obj);
            case 4:
                z33 z33Var = (z33) obj;
                Type typeA = bn7.a(z33Var);
                return typeA == null ? z33Var.s().k() : typeA;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                a43 a43Var = (a43) obj;
                o33 o33Var = a43Var.l;
                if ((o33Var.D() instanceof pz2) || t25.f(o33Var)) {
                    return (Type) o33Var.s().a().get(a43Var.n);
                }
                StringBuilder sb = new StringBuilder("Only constructors and top-level callables are supported for now: ");
                sb.append(o33Var.D());
                bv1.o(sb, o33Var.getName(), a43Var.p);
                return null;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return xo8.a((d43) obj, true);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return new n43((o43) obj);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                ((y83) obj).o.o.getClass();
                return null;
            case lo8.a /* 9 */:
                w43 w43Var = (w43) ((ic3) obj).m.a();
                w43Var.getClass();
                return (s43) w43Var;
            case lo8.b /* 10 */:
                z72 z72Var = ((wy3) obj).l;
                if (z72Var != null) {
                    return (List) z72Var.a();
                }
                return null;
            case 11:
                ku3 ku3Var = (ku3) obj;
                ku3Var.setValue(Boolean.valueOf(!((Boolean) ku3Var.getValue()).booleanValue()));
                return nm6.a;
            case lo8.c /* 12 */:
                v25 v25Var = (v25) obj;
                if (t25.d(v25Var.a())) {
                    if (!(v25Var instanceof a43)) {
                        return listD1;
                    }
                    a43 a43Var2 = (a43) v25Var;
                    ArrayList arrayList2 = a43Var2.m.e;
                    ArrayList arrayList3 = new ArrayList(js0.p0(arrayList2, 10));
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(wd8.c((e13) it3.next(), p15.d(a43Var2.l.D().a())));
                    }
                    return arrayList3;
                }
                Member memberB = v25Var.a().s().b();
                if (memberB instanceof Method) {
                    if (!Modifier.isStatic(((Method) memberB).getModifiers())) {
                        zu3.o("Only static methods are supported for now: ", memberB);
                        return null;
                    }
                    oaVar = new oa((Executable) memberB, v25Var.getIndex(), (byte) 5);
                    i = oaVar.l;
                    executable = (Executable) oaVar.m;
                    if (executable instanceof Method) {
                        Annotation[] annotationArr = ((Method) executable).getParameterAnnotations()[i];
                        annotationArr.getClass();
                        listD1 = ix.d1(annotationArr);
                    } else if (executable instanceof Constructor) {
                        Annotation[] annotationArr2 = ((Constructor) executable).getParameterAnnotations()[i];
                        annotationArr2.getClass();
                        listD1 = ix.d1(annotationArr2);
                    }
                    return uo6.t(listD1);
                }
                if (!(memberB instanceof Constructor)) {
                    bv1.y("Unsupported parameter owner: ", memberB);
                    return null;
                }
                Constructor constructor = (Constructor) memberB;
                Class declaringClass = constructor.getDeclaringClass();
                declaringClass.getClass();
                if (f35.a.b(declaringClass).o() && (property = System.getProperty("java.version")) != null && q06.c0(property, "1.", false)) {
                    length = -1;
                } else if (constructor.getDeclaringClass().isEnum()) {
                    length = (constructor.getParameterAnnotations().length - constructor.getParameterTypes().length) + 2;
                }
                oaVar = new oa((Executable) memberB, v25Var.getIndex() + length, (byte) 5);
                i = oaVar.l;
                executable = (Executable) oaVar.m;
                if (executable instanceof Method) {
                    Annotation[] annotationArr3 = ((Method) executable).getParameterAnnotations()[i];
                    annotationArr3.getClass();
                    listD1 = ix.d1(annotationArr3);
                } else if (executable instanceof Constructor) {
                    Annotation[] annotationArr4 = ((Constructor) executable).getParameterAnnotations()[i];
                    annotationArr4.getClass();
                    listD1 = ix.d1(annotationArr4);
                }
                return uo6.t(listD1);
            case 13:
                return (um3) ((rd5) obj).b.A(x43.a);
            case 14:
                return t38.a((tj6) ((jy5) obj).b);
            case xb8.e /* 15 */:
                return new gk6(((gk6) obj).a);
            case 16:
                r16 r16Var = (r16) obj;
                return r16Var.i(ln7.a(r16Var.b, null, 3));
            case 17:
                return xu1.c(vu1.I, ((d14) obj).toString());
            default:
                return (List) ((tp6) obj).v.getValue();
        }
    }

    public /* synthetic */ nz2(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj2;
    }
}
