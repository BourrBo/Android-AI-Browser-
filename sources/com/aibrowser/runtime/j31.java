package com.aibrowser.runtime;

import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j31 implements Comparator {
    public static final j31 b = new j31(0);
    public static final j31 c = new j31(1);
    public static final j31 d = new j31(2);
    public static final j31 e = new j31(3);
    public static final j31 f = new j31(4);
    public static final j31 g = new j31(5);
    public static final /* synthetic */ j31 h = new j31(6);
    public final /* synthetic */ byte a;

    public /* synthetic */ j31(byte b2) {
        this.a = b2;
    }

    public static int a(f91 f91Var) {
        if (f91Var == null) {
            rf1.a(36);
            throw null;
        }
        if (rf1.l(f91Var, cq0.n)) {
            return 8;
        }
        if (f91Var instanceof xz0) {
            return 7;
        }
        if (f91Var instanceof su4) {
            return ((su4) f91Var).U() == null ? 6 : 5;
        }
        if (f91Var instanceof e92) {
            return ((e92) f91Var).U() == null ? 4 : 3;
        }
        if (f91Var instanceof uq3) {
            return 2;
        }
        return f91Var instanceof vg1 ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:174:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Object[] objArr;
        Object[] objArr2;
        Integer numValueOf = null;
        switch (this.a) {
            case 0:
                r25 r25Var = (r25) obj;
                r25 r25Var2 = (r25) obj2;
                r25Var.getClass();
                r25Var2.getClass();
                h03 h03VarG = jx1.g(r25Var.getTypeParameters(), r25Var2.getTypeParameters());
                if (h03VarG != null) {
                    a03 a03VarK = r25Var.k();
                    h03 h03Var = h03.c;
                    a03 a03Var = h03VarG.b(a03VarK, j03.k).b;
                    if (a03Var == null) {
                        jx1.f(r25Var.getName());
                        throw null;
                    }
                    a03 a03VarK2 = r25Var2.k();
                    boolean zA = fo8.a(a03Var, a03VarK2);
                    boolean zA2 = fo8.a(a03VarK2, a03Var);
                    if (!zA || zA2) {
                        if (zA2 && !zA) {
                            return 1;
                        }
                        v0 v0Var = a03Var instanceof v0 ? (v0) a03Var : null;
                        if (v0Var == null) {
                            objArr = false;
                        } else {
                            if (v0Var.O() == null) {
                                v0Var = null;
                            }
                            if (v0Var != null) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                        }
                        v0 v0Var2 = a03VarK2 instanceof v0 ? (v0) a03VarK2 : null;
                        if (v0Var2 == null) {
                            objArr2 = false;
                        } else if ((v0Var2.O() != null ? v0Var2 : null) != null) {
                            objArr2 = true;
                        } else {
                            objArr2 = false;
                        }
                        if (objArr2 == false || objArr != false) {
                            if (objArr != false && objArr2 == false) {
                                return 1;
                            }
                        }
                    }
                    return -1;
                }
                lw.k("Intersection overrides can't have different type parameters sizes. It must have been reported by the compiler. The following members appear to be violating intersection overrides: '", r25Var, "' '", r25Var2);
                return 0;
            case 1:
                w32 w32Var = (w32) obj;
                w32 w32Var2 = (w32) obj2;
                if (oj8.f(w32Var) && oj8.f(w32Var2)) {
                    i63 i63VarQ = t60.Q(w32Var);
                    i63 i63VarQ2 = t60.Q(w32Var2);
                    if (!qp2.o(i63VarQ, i63VarQ2)) {
                        Object[] objArr3 = new i63[16];
                        int i = 0;
                        while (i63VarQ != null) {
                            int i2 = i + 1;
                            if (objArr3.length < i2) {
                                int length = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i2, length * 2)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length);
                                objArr3 = objArr4;
                            }
                            if (i != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i + 0);
                            }
                            objArr3[0] = i63VarQ;
                            i++;
                            i63VarQ = i63VarQ.u();
                        }
                        Object[] objArr5 = new i63[16];
                        int i3 = 0;
                        while (i63VarQ2 != null) {
                            int i4 = i3 + 1;
                            if (objArr5.length < i4) {
                                int length2 = objArr5.length;
                                Object[] objArr6 = new Object[Math.max(i4, length2 * 2)];
                                System.arraycopy(objArr5, 0, objArr6, 0, length2);
                                objArr5 = objArr6;
                            }
                            if (i3 != 0) {
                                System.arraycopy(objArr5, 0, objArr5, 0 + 1, i3 + 0);
                            }
                            objArr5[0] = i63VarQ2;
                            i3++;
                            i63VarQ2 = i63VarQ2.u();
                        }
                        int iMin = Math.min(i - 1, i3 - 1);
                        if (iMin >= 0) {
                            int i5 = 0;
                            while (qp2.o(objArr3[i5], objArr5[i5])) {
                                if (i5 != iMin) {
                                    i5++;
                                }
                            }
                            return qp2.A(((i63) objArr3[i5]).v(), ((i63) objArr5[i5]).v());
                        }
                        lw.r("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (oj8.f(w32Var)) {
                        return -1;
                    }
                    if (oj8.f(w32Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 2:
                c15 c15VarH = ((nm5) obj).h();
                c15 c15VarH2 = ((nm5) obj2).h();
                int iCompare = Float.compare(c15VarH.a, c15VarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(c15VarH.b, c15VarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(c15VarH.d, c15VarH2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(c15VarH.c, c15VarH2.c);
            case 3:
                f91 f91Var = (f91) obj;
                f91 f91Var2 = (f91) obj2;
                int iA = a(f91Var2) - a(f91Var);
                if (iA != 0) {
                    numValueOf = Integer.valueOf(iA);
                } else {
                    cq0 cq0Var = cq0.n;
                    if (rf1.l(f91Var, cq0Var) && rf1.l(f91Var2, cq0Var)) {
                        numValueOf = 0;
                    } else {
                        int iCompareTo = f91Var.getName().k.compareTo(f91Var2.getName().k);
                        if (iCompareTo != 0) {
                            numValueOf = Integer.valueOf(iCompareTo);
                        }
                    }
                }
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                return 0;
            case 4:
                c15 c15VarH3 = ((nm5) obj).h();
                c15 c15VarH4 = ((nm5) obj2).h();
                int iCompare4 = Float.compare(c15VarH4.c, c15VarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(c15VarH3.b, c15VarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(c15VarH3.d, c15VarH4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(c15VarH4.a, c15VarH3.a);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                gh4 gh4Var = (gh4) obj;
                gh4 gh4Var2 = (gh4) obj2;
                int iCompare7 = Float.compare(((c15) gh4Var.k).b, ((c15) gh4Var2.k).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((c15) gh4Var.k).d, ((c15) gh4Var2.k).d);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                tx1 tx1Var = (tx1) obj;
                tx1 tx1Var2 = (tx1) obj2;
                return !tx1Var.k.equals(tx1Var2.k) ? tx1Var.k.compareTo(tx1Var2.k) : (tx1Var.a() > tx1Var2.a() ? 1 : (tx1Var.a() == tx1Var2.a() ? 0 : -1));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return Integer.valueOf(((zm) obj).b).compareTo(Integer.valueOf(((zm) obj2).b));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return Integer.valueOf(((zm) obj).b).compareTo(Integer.valueOf(((zm) obj2).b));
            case lo8.a /* 9 */:
                return ((s90) obj).a.compareTo(((s90) obj2).a);
            case lo8.b /* 10 */:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin2 = Math.min(str.length(), str2.length());
                for (int i6 = 4; i6 < iMin2; i6++) {
                    char cCharAt = str.charAt(i6);
                    char cCharAt2 = str2.charAt(i6);
                    if (cCharAt != cCharAt2) {
                        if (qp2.A(cCharAt, cCharAt2) >= 0) {
                            return 1;
                        }
                        return -1;
                    }
                }
                int length3 = str.length();
                int length4 = str2.length();
                if (length3 == length4) {
                    return 0;
                }
                if (length3 >= length4) {
                    return 1;
                }
                return -1;
            case 11:
                return b91.q(tf1.g((uq3) obj).a.a, tf1.g((uq3) obj2).a.a);
            case lo8.c /* 12 */:
                return b91.q(((rz2) obj).getName(), ((rz2) obj2).getName());
            case 13:
                return b91.q(((Method) obj).getName(), ((Method) obj2).getName());
            case 14:
                return b91.q(((Method) obj).getName(), ((Method) obj2).getName());
            case xb8.e /* 15 */:
                m35 m35Var = yy2.k;
                Integer numB = vf1.b((uf1) obj, (uf1) obj2);
                if (numB != null) {
                    return numB.intValue();
                }
                return 0;
            case 16:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            case 17:
                int i7 = ((int[]) obj)[0];
                int i8 = ((int[]) obj2)[0];
                if (i7 < i8) {
                    return -1;
                }
                return i7 == i8 ? 0 : 1;
            case 18:
                return Integer.valueOf(((li4) obj2).a).compareTo(Integer.valueOf(((li4) obj).a));
            case 19:
                ((s34) obj2).getClass();
                Integer num = 2;
                ((s34) obj).getClass();
                return num.compareTo(num);
            case 20:
                throw l8.g(obj2);
            case 21:
                return b91.q((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 22:
                return b91.q((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 23:
                return b91.q((Comparable) ((gh4) obj2).l, (Comparable) ((gh4) obj).l);
            case 24:
                return b91.q((String) ((gh4) obj).k, (String) ((gh4) obj2).k);
            case 25:
                return b91.q(((i46) obj).a, ((i46) obj2).a);
            case 26:
                return b91.q(((k46) obj).a, ((k46) obj2).a);
            case 27:
                return b91.q(((dz6) obj).a, ((dz6) obj2).a);
            default:
                return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
        }
    }
}
