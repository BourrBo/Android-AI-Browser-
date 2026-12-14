package com.aibrowser.runtime;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yx4 {
    public static final xf0 b = new xf0(Arrays.copyOf(new byte[]{42}, 1));
    public static final List c = qp2.V("*");
    public static final yx4 d = new yx4(new lc((byte) 2));
    public final lc a;

    public yx4(lc lcVar) {
        this.a = lcVar;
    }

    public static List b(String str) {
        List listA0 = j06.A0(str, new char[]{'.'}, 6);
        return qp2.o(is0.N0(listA0), "") ? is0.B0(1, listA0) : listA0;
    }

    public final String a(String str) {
        String strA;
        String strA2;
        String strA3;
        List listA0;
        int size;
        int size2;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List listB = b(unicode);
        lc lcVar = this.a;
        AtomicBoolean atomicBoolean = (AtomicBoolean) lcVar.k;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) lcVar.l).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z = false;
            while (true) {
                try {
                    try {
                        lcVar.F();
                        break;
                    } catch (InterruptedIOException unused2) {
                        Thread.interrupted();
                        z = true;
                    } catch (IOException e) {
                        lcVar.o = e;
                        if (z) {
                        }
                    }
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
        if (((xf0) lcVar.m) == null) {
            StringBuilder sb = new StringBuilder("Unable to load ");
            sb.append(lcVar.p);
            sb.append(" resource.");
            IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
            illegalStateException.initCause((IOException) lcVar.o);
            throw illegalStateException;
        }
        int size3 = listB.size();
        xf0[] xf0VarArr = new xf0[size3];
        for (int i = 0; i < size3; i++) {
            xf0 xf0Var = xf0.n;
            xf0VarArr[i] = pc2.h((String) listB.get(i));
        }
        int i2 = 0;
        while (true) {
            if (i2 >= size3) {
                strA = null;
                break;
            }
            xf0 xf0Var2 = (xf0) lcVar.m;
            if (xf0Var2 == null) {
                qp2.m0("bytes");
                throw null;
            }
            strA = im7.a(xf0Var2, xf0VarArr, i2);
            if (strA != null) {
                break;
            }
            i2++;
        }
        if (size3 <= 1) {
            strA2 = null;
            break;
        }
        xf0[] xf0VarArr2 = (xf0[]) xf0VarArr.clone();
        int length = xf0VarArr2.length - 1;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                strA2 = null;
                break;
            }
            xf0VarArr2[i3] = b;
            xf0 xf0Var3 = (xf0) lcVar.m;
            if (xf0Var3 == null) {
                qp2.m0("bytes");
                throw null;
            }
            strA2 = im7.a(xf0Var3, xf0VarArr2, i3);
            if (strA2 != null) {
                break;
            }
            i3++;
        }
        if (strA2 == null) {
            strA3 = null;
            break;
        }
        int i4 = size3 - 1;
        int i5 = 0;
        while (true) {
            if (i5 >= i4) {
                strA3 = null;
                break;
            }
            xf0 xf0Var4 = (xf0) lcVar.n;
            if (xf0Var4 == null) {
                qp2.m0("exceptionBytes");
                throw null;
            }
            strA3 = im7.a(xf0Var4, xf0VarArr, i5);
            if (strA3 != null) {
                break;
            }
            i5++;
        }
        if (strA3 != null) {
            listA0 = j06.A0("!".concat(strA3), new char[]{'.'}, 6);
        } else if (strA == null && strA2 == null) {
            listA0 = c;
        } else {
            List listA1 = lq1.k;
            List listA2 = strA != null ? j06.A0(strA, new char[]{'.'}, 6) : listA1;
            if (strA2 != null) {
                listA1 = j06.A0(strA2, new char[]{'.'}, 6);
            }
            listA0 = listA2.size() > listA1.size() ? listA2 : listA1;
        }
        if (listB.size() == listA0.size() && ((String) listA0.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listA0.get(0)).charAt(0) == '!') {
            size = listB.size();
            size2 = listA0.size();
        } else {
            size = listB.size();
            size2 = listA0.size() + 1;
        }
        return hn5.M(hn5.H(new os0(b(str), (byte) 0), size - size2), ".", 62);
    }
}
