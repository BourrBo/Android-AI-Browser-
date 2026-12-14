package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gr2 {
    public static final uf1 a;
    public static final uf1 b;
    public static final uf1 c;
    public static final HashMap d;

    static {
        ys2 ys2Var = ys2.n;
        uf1 uf1Var = new uf1(ys2Var, (byte) 9);
        a = uf1Var;
        at2 at2Var = at2.n;
        uf1 uf1Var2 = new uf1(at2Var, (byte) 10);
        b = uf1Var2;
        zs2 zs2Var = zs2.n;
        uf1 uf1Var3 = new uf1(zs2Var, (byte) 11);
        c = uf1Var3;
        HashMap map = new HashMap();
        d = map;
        map.put(ys2Var, uf1Var);
        map.put(at2Var, uf1Var2);
        map.put(zs2Var, uf1Var3);
    }

    public static boolean a(k91 k91Var, f91 f91Var) {
        if (k91Var != null) {
            ie4 ie4Var = (ie4) rf1.h(k91Var, ie4.class, false);
            ie4 ie4Var2 = (ie4) rf1.h(f91Var, ie4.class, false);
            return (ie4Var2 == null || ie4Var == null || !((je4) ie4Var).o.equals(((je4) ie4Var2).o)) ? false : true;
        }
        Object[] objArr = new Object[3];
        switch (2) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        objArr[2] = "areInSamePackage";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(n05 n05Var, k91 k91Var, f91 f91Var) {
        k91 k91VarR;
        if (k91Var instanceof ck0) {
            k91VarR = rf1.r((ck0) k91Var);
        } else {
            int i = rf1.a;
            k91VarR = k91Var;
        }
        if (a(k91VarR, f91Var)) {
            return true;
        }
        return vf1.c.a(n05Var, k91Var, f91Var);
    }
}
