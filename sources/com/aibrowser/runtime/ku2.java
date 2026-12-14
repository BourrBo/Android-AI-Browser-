package com.aibrowser.runtime;

import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class ku2 {
    public static final ku2 a = new ku2();

    private ku2() {
    }

    public static fu2 a(iv2 iv2Var) throws IOException {
        String strW;
        int iPeek = iv2Var.peek();
        fu2 fu2VarC = c(iv2Var, iPeek);
        if (fu2VarC == null) {
            return b(iv2Var, iPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            int iB = iv2Var.q;
            if (iB == 0) {
                iB = iv2Var.b();
            }
            String str = null;
            if (iB == 2 || iB == 4 || iB == 17) {
                boolean z = fu2VarC instanceof qt2;
                int iB2 = iv2Var.q;
                if (z) {
                    if (iB2 == 0) {
                        iB2 = iv2Var.b();
                    }
                    if (iB2 != 4) {
                        throw iv2Var.L("END_ARRAY");
                    }
                    int i = iv2Var.u;
                    iv2Var.u = i - 1;
                    int[] iArr = iv2Var.w;
                    int i2 = i - 2;
                    iArr[i2] = iArr[i2] + 1;
                    iv2Var.q = 0;
                } else {
                    if (iB2 == 0) {
                        iB2 = iv2Var.b();
                    }
                    if (iB2 != 2) {
                        throw iv2Var.L("END_OBJECT");
                    }
                    int i3 = iv2Var.u;
                    int i4 = i3 - 1;
                    iv2Var.u = i4;
                    iv2Var.v[i4] = null;
                    int[] iArr2 = iv2Var.w;
                    int i5 = i3 - 2;
                    iArr2[i5] = iArr2[i5] + 1;
                    iv2Var.q = 0;
                }
                if (arrayDeque.isEmpty()) {
                    return fu2VarC;
                }
                fu2VarC = (fu2) arrayDeque.removeLast();
            } else {
                if (fu2VarC instanceof zu2) {
                    int iB3 = iv2Var.q;
                    if (iB3 == 0) {
                        iB3 = iv2Var.b();
                    }
                    if (iB3 == 14) {
                        strW = iv2Var.D();
                    } else if (iB3 == 12) {
                        strW = iv2Var.w('\'');
                    } else {
                        if (iB3 != 13) {
                            throw iv2Var.L("a name");
                        }
                        strW = iv2Var.w('\"');
                    }
                    str = strW;
                    iv2Var.q = 0;
                    iv2Var.v[iv2Var.u - 1] = str;
                }
                int iPeek2 = iv2Var.peek();
                fu2 fu2VarC2 = c(iv2Var, iPeek2);
                boolean z2 = fu2VarC2 != null;
                if (fu2VarC2 == null) {
                    fu2VarC2 = b(iv2Var, iPeek2);
                }
                if (fu2VarC instanceof qt2) {
                    ((qt2) fu2VarC).c(fu2VarC2);
                } else {
                    ((zu2) fu2VarC).c(str, fu2VarC2);
                }
                if (z2) {
                    arrayDeque.addLast(fu2VarC);
                    fu2VarC = fu2VarC2;
                }
            }
        }
    }

    public static fu2 b(iv2 iv2Var, int i) throws IOException {
        int iX = ps4.x(i);
        if (iX == 5) {
            return new fv2(iv2Var.x());
        }
        if (iX == 6) {
            return new fv2(new a73(iv2Var.x()));
        }
        boolean z = false;
        if (iX != 7) {
            if (iX != 8) {
                lw.r("Unexpected token: ".concat(gt2.B(i)));
                return null;
            }
            int iB = iv2Var.q;
            if (iB == 0) {
                iB = iv2Var.b();
            }
            if (iB != 7) {
                throw iv2Var.L("null");
            }
            iv2Var.q = 0;
            int[] iArr = iv2Var.w;
            int i2 = iv2Var.u - 1;
            iArr[i2] = iArr[i2] + 1;
            return vu2.k;
        }
        int iB2 = iv2Var.q;
        if (iB2 == 0) {
            iB2 = iv2Var.b();
        }
        if (iB2 == 5) {
            iv2Var.q = 0;
            int[] iArr2 = iv2Var.w;
            int i3 = iv2Var.u - 1;
            iArr2[i3] = iArr2[i3] + 1;
            z = true;
        } else {
            if (iB2 != 6) {
                throw iv2Var.L("a boolean");
            }
            iv2Var.q = 0;
            int[] iArr3 = iv2Var.w;
            int i4 = iv2Var.u - 1;
            iArr3[i4] = iArr3[i4] + 1;
        }
        return new fv2(Boolean.valueOf(z));
    }

    public static fu2 c(iv2 iv2Var, int i) throws IOException {
        int iX = ps4.x(i);
        if (iX == 0) {
            int iB = iv2Var.q;
            if (iB == 0) {
                iB = iv2Var.b();
            }
            if (iB != 3) {
                throw iv2Var.L("BEGIN_ARRAY");
            }
            iv2Var.G(1);
            iv2Var.w[iv2Var.u - 1] = 0;
            iv2Var.q = 0;
            return new qt2();
        }
        if (iX != 2) {
            return null;
        }
        int iB2 = iv2Var.q;
        if (iB2 == 0) {
            iB2 = iv2Var.b();
        }
        if (iB2 != 1) {
            throw iv2Var.L("BEGIN_OBJECT");
        }
        iv2Var.G(3);
        iv2Var.q = 0;
        return new zu2();
    }

    public static void d(pv2 pv2Var, fu2 fu2Var) {
        Writer writer = pv2Var.k;
        if (fu2Var == null || (fu2Var instanceof vu2)) {
            pv2Var.j();
            return;
        }
        if (fu2Var instanceof fv2) {
            fv2 fv2Var = (fv2) fu2Var;
            Serializable serializable = fv2Var.k;
            if (!(serializable instanceof Number)) {
                if (serializable instanceof Boolean) {
                    boolean zE = fv2Var.e();
                    pv2Var.t();
                    pv2Var.a();
                    writer.write(zE ? "true" : "false");
                    return;
                }
                String strB = fv2Var.b();
                if (strB == null) {
                    pv2Var.j();
                    return;
                }
                pv2Var.t();
                pv2Var.a();
                pv2Var.m(strB);
                return;
            }
            Number numberG = fv2Var.g();
            pv2Var.t();
            String string = numberG.toString();
            Class<?> cls = numberG.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
                if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                    if (pv2Var.r != 1) {
                        lw.n("Numeric values must be finite, but was ".concat(string));
                        return;
                    }
                } else if (cls != Float.class && cls != Double.class && !pv2.u.matcher(string).matches()) {
                    b35.e("String created by ", cls, " is not a valid JSON number: ", string);
                    return;
                }
            }
            pv2Var.a();
            writer.append((CharSequence) string);
            return;
        }
        if (fu2Var instanceof qt2) {
            pv2Var.t();
            pv2Var.a();
            int i = pv2Var.m;
            int[] iArrCopyOf = pv2Var.l;
            if (i == iArrCopyOf.length) {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i * 2);
                pv2Var.l = iArrCopyOf;
            }
            int i2 = pv2Var.m;
            pv2Var.m = i2 + 1;
            iArrCopyOf[i2] = 1;
            writer.write(91);
            Iterator it = ((qt2) fu2Var).k.iterator();
            while (it.hasNext()) {
                d(pv2Var, (fu2) it.next());
            }
            pv2Var.b(1, 2, ']');
            return;
        }
        if (!(fu2Var instanceof zu2)) {
            throw new IllegalArgumentException("Couldn't write " + fu2Var.getClass());
        }
        pv2Var.t();
        pv2Var.a();
        int i3 = pv2Var.m;
        int[] iArrCopyOf2 = pv2Var.l;
        if (i3 == iArrCopyOf2.length) {
            iArrCopyOf2 = Arrays.copyOf(iArrCopyOf2, i3 * 2);
            pv2Var.l = iArrCopyOf2;
        }
        int i4 = pv2Var.m;
        pv2Var.m = i4 + 1;
        iArrCopyOf2[i4] = 3;
        writer.write(123);
        Iterator it2 = ((ye3) fu2Var.a().k.entrySet()).iterator();
        while (((xe3) it2).hasNext()) {
            ze3 ze3VarA = ((xe3) it2).a();
            String str = (String) ze3VarA.getKey();
            Objects.requireNonNull(str, "name == null");
            if (pv2Var.s != null) {
                lw.r("Already wrote a name, expecting a value.");
                return;
            }
            int iPeek = pv2Var.peek();
            if (iPeek != 3 && iPeek != 5) {
                lw.r("Please begin an object before writing a name.");
                return;
            } else {
                pv2Var.s = str;
                d(pv2Var, (fu2) ze3VarA.getValue());
            }
        }
        pv2Var.b(3, 5, '}');
    }
}
