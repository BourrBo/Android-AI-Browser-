package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vf1 {
    public static final uf1 a;
    public static final uf1 b;
    public static final uf1 c;
    public static final uf1 d;
    public static final uf1 e;
    public static final uf1 f;
    public static final uf1 g;
    public static final uf1 h;
    public static final uf1 i;
    public static final uf1 j;
    public static final pc2 k;
    public static final vj8 l;
    public static final pm8 m;
    public static final br3 n;
    public static final HashMap o;

    static {
        kt6 kt6Var = kt6.n;
        uf1 uf1Var = new uf1(kt6Var, (byte) 0);
        a = uf1Var;
        lt6 lt6Var = lt6.n;
        uf1 uf1Var2 = new uf1(lt6Var, (byte) 1);
        b = uf1Var2;
        mt6 mt6Var = mt6.n;
        uf1 uf1Var3 = new uf1(mt6Var, (byte) 2);
        c = uf1Var3;
        ht6 ht6Var = ht6.n;
        uf1 uf1Var4 = new uf1(ht6Var, (byte) 3);
        d = uf1Var4;
        nt6 nt6Var = nt6.n;
        uf1 uf1Var5 = new uf1(nt6Var, (byte) 4);
        e = uf1Var5;
        jt6 jt6Var = jt6.n;
        uf1 uf1Var6 = new uf1(jt6Var, (byte) 5);
        f = uf1Var6;
        gt6 gt6Var = gt6.n;
        uf1 uf1Var7 = new uf1(gt6Var, (byte) 6);
        g = uf1Var7;
        it6 it6Var = it6.n;
        uf1 uf1Var8 = new uf1(it6Var, (byte) 7);
        h = uf1Var8;
        ot6 ot6Var = ot6.n;
        uf1 uf1Var9 = new uf1(ot6Var, (byte) 8);
        i = uf1Var9;
        Collections.unmodifiableSet(ix.f1(new uf1[]{uf1Var, uf1Var2, uf1Var4, uf1Var6}));
        HashMap map = new HashMap(6);
        map.put(uf1Var2, 0);
        map.put(uf1Var, 0);
        map.put(uf1Var4, 1);
        map.put(uf1Var3, 1);
        map.put(uf1Var5, 2);
        Collections.unmodifiableMap(map);
        j = uf1Var5;
        byte b2 = 21;
        k = new pc2(b2);
        l = new vj8(b2);
        m = new pm8(b2);
        try {
            Iterator it = Arrays.asList(new br3[0]).iterator();
            n = it.hasNext() ? (br3) it.next() : br3.a;
            HashMap map2 = new HashMap();
            o = map2;
            map2.put(kt6Var, uf1Var);
            map2.put(lt6Var, uf1Var2);
            map2.put(mt6Var, uf1Var3);
            map2.put(ht6Var, uf1Var4);
            map2.put(nt6Var, uf1Var5);
            map2.put(jt6Var, uf1Var6);
            map2.put(gt6Var, uf1Var7);
            map2.put(it6Var, uf1Var8);
            map2.put(ot6Var, uf1Var9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i2) {
        String str = i2 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 16 ? 3 : 2];
        if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7) {
            switch (i2) {
                case lo8.a /* 9 */:
                    objArr[0] = "from";
                    break;
                case lo8.b /* 10 */:
                case lo8.c /* 12 */:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case xb8.e /* 15 */:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i2 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i2) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                objArr[2] = "inSameFile";
                break;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
            case lo8.a /* 9 */:
                objArr[2] = "findInvisibleMember";
                break;
            case lo8.b /* 10 */:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case lo8.c /* 12 */:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case xb8.e /* 15 */:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(uf1 uf1Var, uf1 uf1Var2) {
        if (uf1Var == null) {
            a(12);
            throw null;
        }
        p4 p4Var = uf1Var.a;
        if (uf1Var2 == null) {
            a(13);
            throw null;
        }
        p4 p4Var2 = uf1Var2.a;
        Integer numA = p4Var.a(p4Var2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = p4Var2.a(p4Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static k91 c(n05 n05Var, ck0 ck0Var, f91 f91Var) {
        k91 k91VarC;
        if (ck0Var == null) {
            a(8);
            throw null;
        }
        for (k91 k91Var = (k91) ck0Var.s0(); k91Var != null && k91Var.e() != f; k91Var = (k91) rf1.h(k91Var, k91.class, true)) {
            if (!k91Var.e().a(n05Var, k91Var, f91Var)) {
                return k91Var;
            }
        }
        if (!(ck0Var instanceof qi6) || (k91VarC = c(n05Var, ((qi6) ck0Var).P, f91Var)) == null) {
            return null;
        }
        return k91VarC;
    }

    public static boolean d(f91 f91Var, f91 f91Var2) {
        qe0 qe0VarE = rf1.e(f91Var2);
        return qe0VarE != qe0.t && qe0VarE == rf1.e(f91Var);
    }

    public static boolean e(uf1 uf1Var) {
        if (uf1Var != null) {
            return uf1Var == a || uf1Var == b;
        }
        a(14);
        throw null;
    }

    public static boolean f(ck0 ck0Var, f91 f91Var) {
        return c(l, ck0Var, f91Var) == null;
    }

    public static uf1 g(p4 p4Var) {
        if (p4Var == null) {
            a(15);
            throw null;
        }
        uf1 uf1Var = (uf1) o.get(p4Var);
        if (uf1Var != null) {
            return uf1Var;
        }
        zu3.v("Inapplicable visibility: ", p4Var);
        return null;
    }
}
