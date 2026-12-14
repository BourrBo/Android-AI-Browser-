package com.aibrowser.runtime;

import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class mz6 {
    public static final TimeZone a;
    public static final String b;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        timeZone.getClass();
        a = timeZone;
        b = j06.x0(j06.w0("okhttp3.", r34.class.getName()), "Client");
    }

    public static final boolean a(zh2 zh2Var, zh2 zh2Var2) {
        zh2Var.getClass();
        return qp2.o(zh2Var.d, zh2Var2.d) && zh2Var.e == zh2Var2.e && qp2.o(zh2Var.a, zh2Var2.a);
    }

    public static final int b(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        if (j < 0) {
            zu3.e("timeout < 0");
            return 0;
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            lw.e("timeout too large");
            return 0;
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        lw.e("timeout too small");
        return 0;
    }

    public static final void c(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!qp2.o(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final String d(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
    }

    public static final long e(t55 t55Var) {
        String strA = t55Var.p.a("Content-Length");
        if (strA == null) {
            return -1L;
        }
        byte[] bArr = kz6.a;
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static final List f(Object... objArr) {
        return m(objArr);
    }

    public static final Charset g(wd0 wd0Var, Charset charset) {
        wd0Var.getClass();
        charset.getClass();
        int iR = wd0Var.R(kz6.b);
        if (iR == -1) {
            return charset;
        }
        if (iR == 0) {
            return ho0.a;
        }
        if (iR == 1) {
            return ho0.b;
        }
        if (iR == 2) {
            Charset charset2 = ho0.a;
            Charset charset3 = ho0.e;
            if (charset3 != null) {
                return charset3;
            }
            Charset charsetForName = Charset.forName("UTF-32LE");
            charsetForName.getClass();
            ho0.e = charsetForName;
            return charsetForName;
        }
        if (iR == 3) {
            return ho0.c;
        }
        if (iR != 4) {
            throw new AssertionError();
        }
        Charset charset4 = ho0.a;
        Charset charset5 = ho0.f;
        if (charset5 != null) {
            return charset5;
        }
        Charset charsetForName2 = Charset.forName("UTF-32BE");
        charsetForName2.getClass();
        ho0.f = charsetForName2;
        return charsetForName2;
    }

    public static final boolean h(ow5 ow5Var, int i) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long jNanoTime = System.nanoTime();
        long jC = ow5Var.e().e() ? ow5Var.e().c() - jNanoTime : Long.MAX_VALUE;
        ow5Var.e().d(Math.min(jC, timeUnit.toNanos(i)) + jNanoTime);
        try {
            id0 id0Var = new id0();
            while (ow5Var.l(id0Var, 8192L) != -1) {
                id0Var.a();
            }
            if (jC == Long.MAX_VALUE) {
                ow5Var.e().a();
                return true;
            }
            ow5Var.e().d(jNanoTime + jC);
            return true;
        } catch (InterruptedIOException unused) {
            if (jC == Long.MAX_VALUE) {
                ow5Var.e().a();
                return false;
            }
            ow5Var.e().d(jNanoTime + jC);
            return false;
        } catch (Throwable th) {
            if (jC == Long.MAX_VALUE) {
                ow5Var.e().a();
            } else {
                ow5Var.e().d(jNanoTime + jC);
            }
            throw th;
        }
    }

    public static final lz6 i(String str) {
        return new lz6(str, true);
    }

    public static final he2 j(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ce2 ce2Var = (ce2) it.next();
            xf0 xf0Var = ce2Var.a;
            xf0 xf0Var2 = ce2Var.b;
            String strS = xf0Var.s();
            String strS2 = xf0Var2.s();
            arrayList.add(strS);
            arrayList.add(j06.K0(strS2).toString());
        }
        return new he2((String[]) arrayList.toArray(new String[0]));
    }

    public static final String k(zh2 zh2Var, boolean z) {
        int i;
        zh2Var.getClass();
        int i2 = zh2Var.e;
        String strF = zh2Var.d;
        if (j06.f0(strF, ":", false)) {
            strF = ps4.f(']', "[", strF);
        }
        if (!z) {
            String str = zh2Var.a;
            str.getClass();
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
            if (i2 == i) {
                return strF;
            }
        }
        return strF + ':' + i2;
    }

    public static final List l(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return lq1.k;
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] array = list.toArray();
        array.getClass();
        List listAsList = Arrays.asList(array);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public static final List m(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return lq1.k;
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            listSingletonList.getClass();
            return listSingletonList;
        }
        Object[] objArr2 = (Object[]) objArr.clone();
        objArr2.getClass();
        List listAsList = Arrays.asList(objArr2);
        listAsList.getClass();
        List listUnmodifiableList = Collections.unmodifiableList(listAsList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
