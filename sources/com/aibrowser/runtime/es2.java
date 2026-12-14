package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class es2 extends ur5 implements zq2 {
    public static final kg1 P = new kg1();
    public static final kg1 Q = new kg1();
    public int N;
    public final boolean O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es2(f91 f91Var, ur5 ur5Var, wn wnVar, cv3 cv3Var, int i, qw5 qw5Var, boolean z) {
        super(f91Var, ur5Var, wnVar, cv3Var, i, qw5Var);
        if (f91Var == null) {
            B(0);
            throw null;
        }
        if (wnVar == null) {
            B(1);
            throw null;
        }
        if (cv3Var == null) {
            B(2);
            throw null;
        }
        if (i == 0) {
            B(3);
            throw null;
        }
        this.N = 0;
        this.O = z;
    }

    public static /* synthetic */ void B(int i) {
        String str = (i == 13 || i == 18 || i == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 13 || i == 18 || i == 21) ? 2 : 3];
        switch (i) {
            case 1:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[0] = "name";
                break;
            case 3:
            case xb8.e /* 15 */:
                objArr[0] = "kind";
                break;
            case 4:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case 17:
                objArr[0] = "source";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case lo8.a /* 9 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case lo8.b /* 10 */:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case lo8.c /* 12 */:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i == 13) {
            objArr[1] = "initialize";
        } else if (i == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i) {
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                objArr[2] = "createJavaMethod";
                break;
            case lo8.a /* 9 */:
            case lo8.b /* 10 */:
            case 11:
            case lo8.c /* 12 */:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case xb8.e /* 15 */:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i != 13 && i != 18 && i != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static es2 H0(f91 f91Var, k83 k83Var, cv3 cv3Var, ta5 ta5Var, boolean z) {
        if (f91Var == null) {
            B(5);
            throw null;
        }
        if (cv3Var != null) {
            return new es2(f91Var, null, k83Var, cv3Var, 1, ta5Var, z);
        }
        B(7);
        throw null;
    }

    @Override // com.aibrowser.runtime.g92, com.aibrowser.runtime.ak0
    public final boolean A() {
        return l8.a(this.N);
    }

    @Override // com.aibrowser.runtime.ur5
    public final ur5 G0(e73 e73Var, e73 e73Var2, List list, List list2, List list3, s43 s43Var, fq3 fq3Var, uf1 uf1Var, Map map) {
        lo0 lo0Var;
        if (list == null) {
            B(9);
            throw null;
        }
        if (list2 == null) {
            B(10);
            throw null;
        }
        if (list3 == null) {
            B(11);
            throw null;
        }
        if (uf1Var == null) {
            B(12);
            throw null;
        }
        super.G0(e73Var, e73Var2, list, list2, list3, s43Var, fq3Var, uf1Var, map);
        for (ro0 ro0Var : q64.a) {
            m35 m35Var = ro0Var.b;
            cv3 cv3Var = ro0Var.a;
            if (cv3Var == null || qp2.o(getName(), cv3Var)) {
                if (m35Var != null) {
                    String strB = getName().b();
                    strB.getClass();
                    if (!m35Var.d(strB)) {
                        continue;
                    }
                }
                Collection collection = ro0Var.c;
                if (collection == null || collection.contains(getName())) {
                    for (jo0 jo0Var : ro0Var.e) {
                        if (jo0Var.b(this) != null) {
                            lo0Var = new lo0(false);
                            this.w = lo0Var.a;
                            return this;
                        }
                    }
                    lo0Var = ((String) ro0Var.d.A(this)) != null ? new lo0(false) : lo0.c;
                    this.w = lo0Var.a;
                    return this;
                }
            }
        }
        lo0Var = lo0.b;
        this.w = lo0Var.a;
        return this;
    }

    public final void I0(boolean z, boolean z2) {
        int i;
        if (z) {
            i = z2 ? 4 : 2;
        } else {
            i = z2 ? 3 : 1;
        }
        this.N = i;
    }

    @Override // com.aibrowser.runtime.ur5, com.aibrowser.runtime.g92
    public final g92 u0(int i, wn wnVar, f91 f91Var, e92 e92Var, cv3 cv3Var, qw5 qw5Var) {
        if (f91Var == null) {
            B(14);
            throw null;
        }
        if (i == 0) {
            B(15);
            throw null;
        }
        if (wnVar == null) {
            B(16);
            throw null;
        }
        ur5 ur5Var = (ur5) e92Var;
        if (cv3Var == null) {
            cv3Var = getName();
        }
        es2 es2Var = new es2(f91Var, ur5Var, wnVar, cv3Var, i, qw5Var, this.O);
        int i2 = this.N;
        boolean z = false;
        if (i2 != 1) {
            if (i2 == 2) {
                z = true;
            } else if (i2 != 3) {
                if (i2 != 4) {
                    throw null;
                }
                z = true;
            }
        }
        es2Var.I0(z, l8.a(i2));
        return es2Var;
    }

    @Override // com.aibrowser.runtime.zq2
    public final zq2 v(s43 s43Var, ArrayList arrayList, s43 s43Var2, gh4 gh4Var) {
        ArrayList arrayListA = ja8.a(arrayList, K(), this);
        e73 e73VarH = s43Var == null ? null : lf8.h(this, s43Var, pm8.m);
        f92 f92VarY0 = y0(gk6.b);
        f92VarY0.q = arrayListA;
        f92VarY0.u = s43Var2;
        f92VarY0.s = e73VarH;
        f92VarY0.z = true;
        f92VarY0.y = true;
        es2 es2Var = (es2) f92VarY0.H.v0(f92VarY0);
        if (gh4Var != null) {
            kg1 kg1Var = (kg1) gh4Var.k;
            Object obj = gh4Var.l;
            Map linkedHashMap = es2Var.M;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                es2Var.M = linkedHashMap;
            }
            linkedHashMap.put(kg1Var, obj);
        }
        if (es2Var != null) {
            return es2Var;
        }
        B(21);
        throw null;
    }
}
