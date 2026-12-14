package com.aibrowser.runtime;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fu1 {
    public final pr5 a;
    public final String b;
    public final String c;
    public final List d;
    public final ArrayList e;
    public final List f;
    public final List g;
    public final boolean h;
    public final eh8 i;

    public fu1(pr5 pr5Var, String str, String str2, List list, ArrayList arrayList, List list2, List list3, boolean z, eh8 eh8Var) {
        str.getClass();
        list.getClass();
        this.a = pr5Var;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = arrayList;
        this.f = list2;
        this.g = list3;
        this.h = z;
        this.i = eh8Var;
        if (pr5Var != pr5.m || (arrayList.isEmpty() && list.isEmpty() && list2.isEmpty())) {
            if (list2.size() == list3.size()) {
                return;
            }
            StringBuilder sb = new StringBuilder("javaParameterTypesIfFunction.size (");
            sb.append(list2.size());
            sb.append(") and javaGenericParameterTypesIfFunction.size (");
            sb.append(list3.size());
            sb.append(") must be equal. For member: '");
            zu3.e(l8.j(sb, str, '\''));
            throw null;
        }
        StringBuilder sb2 = new StringBuilder("Inconsistent combination of EquatableCallableSignature values. kind: ");
        sb2.append(pr5Var);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zIsEmpty2 = list.isEmpty();
        boolean zIsEmpty3 = list2.isEmpty();
        sb2.append(", kotlinParameterTypes.isEmpty(): ");
        sb2.append(zIsEmpty);
        sb2.append(",typeParameters.isEmpty(): ");
        sb2.append(zIsEmpty2);
        sb2.append(", javaParameterTypesIfFunction.isEmpty(): ");
        sb2.append(zIsEmpty3);
        sb2.append(".For member: '");
        sb2.append(str);
        sb2.append('\'');
        throw new IllegalStateException(sb2.toString().toString());
    }

    public final boolean equals(Object obj) {
        List list;
        h03 h03VarG;
        if (this == obj) {
            return true;
        }
        if (obj instanceof fu1) {
            fu1 fu1Var = (fu1) obj;
            List list2 = fu1Var.d;
            List list3 = fu1Var.f;
            String str = fu1Var.b;
            ArrayList arrayList = fu1Var.e;
            eh8 eh8Var = fu1Var.i;
            eh8 eh8Var2 = this.i;
            boolean zEquals = eh8Var2.equals(eh8Var);
            String str2 = this.b;
            if (!zEquals) {
                zu3.e(ps4.l("Equality modes must be the same for member '", str2, "'. Please recreate signatures on inheritance"));
                return false;
            }
            pr5 pr5Var = fu1Var.a;
            pr5 pr5Var2 = this.a;
            if (pr5Var2 == pr5Var && this.h == fu1Var.h) {
                ArrayList arrayList2 = this.e;
                if (arrayList2.size() == arrayList.size()) {
                    if (eh8Var2.equals(du1.a) && pr5Var2 == pr5.k) {
                        if (qp2.o(this.c, fu1Var.c)) {
                            List list4 = this.f;
                            if (list4.size() == list3.size()) {
                                if (list4.size() != arrayList2.size()) {
                                    StringBuilder sb = new StringBuilder("javaParameterTypesIfFunction.size (");
                                    sb.append(list4.size());
                                    sb.append(") and kotlinParameterTypes.size (");
                                    sb.append(arrayList2.size());
                                    sb.append(") must be equal for member '");
                                    zu3.e(l8.j(sb, str2, '\''));
                                    return false;
                                }
                                int size = list4.size();
                                for (int i = 0; i < size; i++) {
                                    Type type = (Type) this.g.get(i);
                                    Class cls = (Class) list4.get(i);
                                    Type type2 = (Type) fu1Var.g.get(i);
                                    Class cls2 = (Class) list3.get(i);
                                    TypeVariable typeVariable = type instanceof TypeVariable ? (TypeVariable) type : null;
                                    boolean z = (typeVariable != null ? typeVariable.getGenericDeclaration() : null) instanceof Class;
                                    TypeVariable typeVariable2 = type2 instanceof TypeVariable ? (TypeVariable) type2 : null;
                                    boolean z2 = (typeVariable2 != null ? typeVariable2.getGenericDeclaration() : null) instanceof Class;
                                    if (z || z2) {
                                        if (cls.isPrimitive() == cls2.isPrimitive()) {
                                            a03 a03VarA = jx1.a((a03) arrayList2.get(i), str2);
                                            a03 a03VarA2 = jx1.a((a03) arrayList.get(i), str);
                                            if (!fo8.a(a03VarA, a03VarA2) || !fo8.a(a03VarA2, a03VarA)) {
                                                return false;
                                            }
                                        }
                                    } else if (qp2.o(cls, cls2)) {
                                    }
                                }
                                return true;
                            }
                        }
                    } else if (qp2.o(str2, str) && (h03VarG = jx1.g((list = this.d), list2)) != null) {
                        int size2 = list.size();
                        int i2 = 0;
                        while (true) {
                            j03 j03Var = j03.k;
                            if (i2 >= size2) {
                                int size3 = arrayList2.size();
                                for (int i3 = 0; i3 < size3; i3++) {
                                    a03 a03Var = (a03) arrayList2.get(i3);
                                    h03 h03Var = h03.c;
                                    a03 a03Var2 = h03VarG.b(a03Var, j03Var).b;
                                    if (a03Var2 == null) {
                                        jx1.f(str2);
                                        throw null;
                                    }
                                    a03 a03Var3 = (a03) arrayList.get(i3);
                                    if (!fo8.a(a03Var2, a03Var3) || !fo8.a(a03Var3, a03Var2)) {
                                        return false;
                                    }
                                }
                                return true;
                            }
                            c03 c03Var = (c03) list.get(i2);
                            c03 c03Var2 = (c03) list2.get(i2);
                            if (c03Var.getUpperBounds().size() == c03Var2.getUpperBounds().size()) {
                                List<a03> upperBounds = c03Var.getUpperBounds();
                                ArrayList arrayList3 = new ArrayList(js0.p0(upperBounds, 10));
                                for (a03 a03Var4 : upperBounds) {
                                    h03 h03Var2 = h03.c;
                                    a03 a03Var5 = h03VarG.b(a03Var4, j03Var).b;
                                    if (a03Var5 == null) {
                                        jx1.f(str2);
                                        throw null;
                                    }
                                    arrayList3.add(a03Var5);
                                }
                                ArrayList<gh4> arrayListP1 = is0.p1(is0.d1(arrayList3, new ix1(str2, (byte) 0)), is0.d1(c03Var2.getUpperBounds(), new ix1(str, (byte) 0)));
                                if (!arrayListP1.isEmpty()) {
                                    for (gh4 gh4Var : arrayListP1) {
                                        a03 a03Var6 = (a03) gh4Var.k;
                                        a03 a03Var7 = (a03) gh4Var.l;
                                        if (!fo8.a(a03Var6, a03Var7) || !fo8.a(a03Var7, a03Var6)) {
                                            return false;
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean zEquals = this.i.equals(du1.a);
        pr5 pr5Var = this.a;
        boolean z = zEquals && pr5Var == pr5.k;
        boolean z2 = this.h;
        ArrayList arrayList = this.e;
        if (!z) {
            if (!z) {
                return Arrays.hashCode(new Object[]{pr5Var, Integer.valueOf(arrayList.size()), Boolean.valueOf(z2), this.b});
            }
            bv1.p();
            return 0;
        }
        Integer numValueOf = Integer.valueOf(arrayList.size());
        Boolean boolValueOf = Boolean.valueOf(z2);
        String str = this.c;
        if (str == null) {
            str = "";
        }
        return Arrays.hashCode(new Object[]{pr5Var, numValueOf, boolValueOf, str});
    }

    public final String toString() {
        return "EquatableCallableSignature(kind=" + this.a + ", name=" + this.b + ", jvmNameIfFunction=" + this.c + ", typeParameters=" + this.d + ", kotlinParameterTypes=" + this.e + ", javaParameterTypesIfFunction=" + this.f + ", javaGenericParameterTypesIfFunction=" + this.g + ", isStatic=" + this.h + ", equalityMode=" + this.i + ')';
    }
}
