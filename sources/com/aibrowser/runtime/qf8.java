package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qf8 {
    public static /* synthetic */ void a(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 4 ? 3 : 2];
        switch (i) {
            case 1:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static gk6 b(List list, ek6 ek6Var, f91 f91Var, ArrayList arrayList) {
        if (ek6Var == null) {
            a(1);
            throw null;
        }
        if (f91Var == null) {
            a(2);
            throw null;
        }
        if (arrayList == null) {
            a(3);
            throw null;
        }
        gk6 gk6VarC = c(list, ek6Var, f91Var, arrayList, null);
        if (gk6VarC != null) {
            return gk6VarC;
        }
        throw new AssertionError("Substitution failed");
    }

    public static gk6 c(List list, ek6 ek6Var, f91 f91Var, List list2, boolean[] zArr) {
        if (ek6Var == null) {
            a(6);
            throw null;
        }
        if (f91Var == null) {
            a(7);
            throw null;
        }
        if (list2 == null) {
            a(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            tj6 tj6Var = (tj6) it.next();
            int i2 = i + 1;
            uj6 uj6VarV0 = uj6.v0(i, tj6Var.getAnnotations(), f91Var, tj6Var.S(), tj6Var.getName(), tj6Var.D(), tj6Var.z());
            map.put(tj6Var.m(), new jy5(uj6VarV0.Z()));
            map2.put(tj6Var, uj6VarV0);
            list2.add(uj6VarV0);
            i = i2;
        }
        ky5 ky5Var = new ky5(map, (byte) 1);
        gk6 gk6VarE = gk6.e(ek6Var, ky5Var);
        gk6 gk6VarE2 = gk6.e(new cm0(ek6Var, (byte) 1), ky5Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            tj6 tj6Var2 = (tj6) it2.next();
            uj6 uj6Var = (uj6) map2.get(tj6Var2);
            for (s43 s43Var : tj6Var2.getUpperBounds()) {
                pq0 pq0VarA = s43Var.o0().A();
                s43 s43VarH = (((pq0VarA instanceof tj6) && u98.g((tj6) pq0VarA, null, null)) ? gk6VarE : gk6VarE2).h(s43Var, yp6.o);
                if (s43VarH == null) {
                    return null;
                }
                if (s43VarH != s43Var && zArr != null) {
                    zArr[0] = true;
                }
                if (uj6Var.v) {
                    lw.r("Type parameter descriptor is already initialized: ".concat(uj6Var.x0()));
                    return null;
                }
                if (!zo8.a(s43VarH)) {
                    uj6Var.u.add(s43VarH);
                }
            }
            if (uj6Var.v) {
                lw.r("Type parameter descriptor is already initialized: ".concat(uj6Var.x0()));
                return null;
            }
            uj6Var.v = true;
        }
        return gk6VarE;
    }
}
