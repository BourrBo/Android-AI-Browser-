package com.aibrowser.runtime;

import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a93 implements k82 {
    public final /* synthetic */ byte k;
    public final c93 l;

    public /* synthetic */ a93(c93 c93Var, byte b) {
        this.k = b;
        this.l = c93Var;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0160  */
    /* JADX WARN: Code duplicated, block: B:56:0x0183  */
    /* JADX WARN: Code duplicated, block: B:91:0x0241  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) throws Throwable {
        n25 u15Var;
        n25 l25Var;
        byte b = this.k;
        c93 c93Var = this.l;
        cv3 cv3Var = (cv3) obj;
        switch (b) {
            case 0:
                cv3Var.getClass();
                c93 c93Var2 = c93Var.c;
                if (c93Var2 != null) {
                    return (Collection) c93Var2.f.A(cv3Var);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((m91) c93Var.e.a()).d(cv3Var).iterator();
                while (it.hasNext()) {
                    es2 es2VarT = c93Var.t((j25) it.next());
                    if (c93Var.r(es2VarT)) {
                        Object obj2 = c93Var.b.l;
                        arrayList.add(es2VarT);
                    }
                }
                c93Var.j(cv3Var, arrayList);
                return arrayList;
            case 1:
                cv3Var.getClass();
                c93 c93Var3 = c93Var.c;
                if (c93Var3 != null) {
                    return (su4) c93Var3.g.A(cv3Var);
                }
                g25 g25VarF = ((m91) c93Var.e.a()).f(cv3Var);
                if (g25VarF != null) {
                    Field field = g25VarF.a;
                    if (!field.isEnumConstant()) {
                        m15 m15Var = new m15();
                        boolean z = !Modifier.isFinal(((Field) g25VarF.b()).getModifiers());
                        o oVar = c93Var.b;
                        hs2 hs2VarB0 = hs2.B0(c93Var.q(), kp8.a(oVar, g25VarF), qa8.b(g25VarF.e()), z, g25VarF.c(), qe0.v(g25VarF), Modifier.isFinal(((Field) g25VarF.b()).getModifiers()) && Modifier.isStatic(((Field) g25VarF.b()).getModifiers()));
                        m15Var.k = hs2VarB0;
                        hs2VarB0.x0(null, null, null, null);
                        oz5 oz5Var = (oz5) oVar.o;
                        Type genericType = field.getGenericType();
                        genericType.getClass();
                        boolean z2 = genericType instanceof Class;
                        if (z2) {
                            Class cls = (Class) genericType;
                            if (cls.isPrimitive()) {
                                l25Var = new l25(cls);
                            } else {
                                if (!(genericType instanceof GenericArrayType) || (z2 && ((Class) genericType).isArray())) {
                                    u15Var = new u15(genericType);
                                } else {
                                    u15Var = genericType instanceof WildcardType ? new q25((WildcardType) genericType) : new c25(genericType);
                                }
                                l25Var = u15Var;
                            }
                        } else {
                            if (genericType instanceof GenericArrayType) {
                                u15Var = new u15(genericType);
                            } else {
                                u15Var = new u15(genericType);
                            }
                            l25Var = u15Var;
                        }
                        s43 s43VarO = oz5Var.O(l25Var, nm8.a(ik6.l, false, null, 7));
                        if ((y23.G(s43VarO) || y23.H(s43VarO)) && Modifier.isFinal(((Field) g25VarF.b()).getModifiers())) {
                            Modifier.isStatic(((Field) g25VarF.b()).getModifiers());
                        }
                        uu4 uu4Var = (uu4) m15Var.k;
                        e73 e73VarP = c93Var.p();
                        lq1 lq1Var = lq1.k;
                        uu4Var.A0(s43VarO, lq1Var, e73VarP, null, lq1Var);
                        f91 f91VarQ = c93Var.q();
                        if ((f91VarQ instanceof uq3 ? (uq3) f91VarQ : null) != null) {
                            uu4 uu4Var2 = (uu4) m15Var.k;
                            uu4Var2.getClass();
                            m15Var.k = uu4Var2;
                        }
                        Object obj3 = m15Var.k;
                        wp6 wp6Var = (wp6) obj3;
                        s43 type = ((uu4) obj3).getType();
                        if (wp6Var == null) {
                            rf1.a(65);
                            throw null;
                        }
                        if (type == null) {
                            rf1.a(66);
                            throw null;
                        }
                        int i = rf1.a;
                        byte b2 = 3;
                        if (!wp6Var.T() && !zo8.a(type)) {
                            if (lk6.b(type)) {
                                ((uu4) m15Var.k).y0(null, new r8(c93Var, g25VarF, m15Var, b2));
                            } else {
                                y23 y23VarE = tf1.e(wp6Var);
                                if (y23.G(type)) {
                                    ((uu4) m15Var.k).y0(null, new r8(c93Var, g25VarF, m15Var, b2));
                                } else {
                                    bz3 bz3Var = u43.a;
                                    if (bz3Var.a(y23VarE.v(), type) || bz3Var.a(y23VarE.k("Number").Z(), type) || bz3Var.a(y23VarE.e(), type) || ln6.a(type)) {
                                        ((uu4) m15Var.k).y0(null, new r8(c93Var, g25VarF, m15Var, b2));
                                    }
                                }
                            }
                        }
                        Object obj4 = m15Var.k;
                        if (((su4) obj4) != null) {
                            return (su4) obj4;
                        }
                        Object[] objArr = new Object[3];
                        switch (6) {
                            case 1:
                                objArr[0] = "member";
                                break;
                            case 2:
                            case 4:
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                objArr[0] = "descriptor";
                                break;
                            case 3:
                                objArr[0] = "element";
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                                objArr[0] = "field";
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                                objArr[0] = "javaClass";
                                break;
                            default:
                                objArr[0] = "fqName";
                                break;
                        }
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                        switch (6) {
                            case 1:
                            case 2:
                                objArr[2] = "recordMethod";
                                break;
                            case 3:
                            case 4:
                                objArr[2] = "recordConstructor";
                                break;
                            case qs4.STRING_FIELD_NUMBER /* 5 */:
                            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                                objArr[2] = "recordField";
                                break;
                            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                                objArr[2] = "recordClass";
                                break;
                            default:
                                objArr[2] = "getClassResolvedFromSource";
                                break;
                        }
                        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
                    }
                }
                return null;
            case 2:
                cv3Var.getClass();
                LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) c93Var.f.A(cv3Var));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj5 : linkedHashSet) {
                    String strA = tq8.a((ur5) obj5, 2);
                    Object arrayList2 = linkedHashMap.get(strA);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(strA, arrayList2);
                    }
                    ((List) arrayList2).add(obj5);
                }
                for (List list : linkedHashMap.values()) {
                    if (list.size() != 1) {
                        Collection collectionD = fn2.d(list, lf1.L);
                        linkedHashSet.removeAll(list);
                        linkedHashSet.addAll(collectionD);
                    }
                }
                c93Var.m(linkedHashSet, cv3Var);
                o oVar2 = c93Var.b;
                return is0.j1(((is2) oVar2.l).k.f(oVar2, linkedHashSet));
            default:
                cv3Var.getClass();
                ArrayList arrayList3 = new ArrayList();
                Object objA = c93Var.g.A(cv3Var);
                if (objA != null) {
                    arrayList3.add(objA);
                }
                c93Var.n(cv3Var, arrayList3);
                f91 f91VarQ2 = c93Var.q();
                int i2 = rf1.a;
                if (rf1.l(f91VarQ2, cq0.o)) {
                    return is0.j1(arrayList3);
                }
                o oVar3 = c93Var.b;
                return is0.j1(((is2) oVar3.l).k.f(oVar3, arrayList3));
        }
    }
}
