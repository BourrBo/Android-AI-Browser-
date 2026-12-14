package com.aibrowser.runtime;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oi0 {
    public static final String k;
    public static final String l;
    public final zh2 a;
    public final he2 b;
    public final String c;
    public final nx4 d;
    public final int e;
    public final String f;
    public final he2 g;
    public final sd2 h;
    public final long i;
    public final long j;

    static {
        dc dcVar = jn4.a;
        jn4.a.getClass();
        k = "OkHttp-Sent-Millis";
        jn4.a.getClass();
        l = "OkHttp-Received-Millis";
    }

    public oi0(ow5 ow5Var) throws IOException {
        zh2 zh2VarB;
        ge6 ge6VarB;
        ow5Var.getClass();
        try {
            oz4 oz4Var = new oz4(ow5Var);
            String strH = oz4Var.H(Long.MAX_VALUE);
            try {
                yh2 yh2Var = new yh2();
                yh2Var.d(null, strH);
                zh2VarB = yh2Var.b();
            } catch (IllegalArgumentException unused) {
                zh2VarB = null;
            }
            if (zh2VarB == null) {
                IOException iOException = new IOException("Cache corruption for ".concat(strH));
                dc dcVar = jn4.a;
                jn4.a.b("cache corruption", 5, iOException);
                throw iOException;
            }
            this.a = zh2VarB;
            this.c = oz4Var.H(Long.MAX_VALUE);
            fe2 fe2Var = new fe2();
            int iC = ta8.c(oz4Var);
            for (int i = 0; i < iC; i++) {
                fe2Var.c(oz4Var.H(Long.MAX_VALUE));
            }
            this.b = ki6.b(fe2Var);
            yf yfVarD = w38.d(oz4Var.H(Long.MAX_VALUE));
            this.d = (nx4) yfVarD.m;
            this.e = yfVarD.l;
            this.f = (String) yfVarD.n;
            fe2 fe2Var2 = new fe2();
            int iC2 = ta8.c(oz4Var);
            for (int i2 = 0; i2 < iC2; i2++) {
                fe2Var2.c(oz4Var.H(Long.MAX_VALUE));
            }
            String str = k;
            String strE = fe2Var2.e(str);
            String str2 = l;
            String strE2 = fe2Var2.e(str2);
            fe2Var2.f(str);
            fe2Var2.f(str2);
            this.i = strE != null ? Long.parseLong(strE) : 0L;
            this.j = strE2 != null ? Long.parseLong(strE2) : 0L;
            this.g = ki6.b(fe2Var2);
            if (this.a.f()) {
                String strH2 = oz4Var.H(Long.MAX_VALUE);
                if (strH2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + strH2 + '\"');
                }
                op0 op0VarN = op0.b.n(oz4Var.H(Long.MAX_VALUE));
                List listA = a(oz4Var);
                List listA2 = a(oz4Var);
                if (oz4Var.a()) {
                    ge6VarB = ge6.SSL_3_0;
                } else {
                    nb5 nb5Var = ge6.l;
                    String strH3 = oz4Var.H(Long.MAX_VALUE);
                    nb5Var.getClass();
                    ge6VarB = nb5.b(strH3);
                }
                this.h = new sd2(ge6VarB, op0VarN, mz6.l(listA2), new rd2(mz6.l(listA), (byte) 0));
            } else {
                this.h = null;
            }
            ow5Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(ow5Var, th);
                throw th2;
            }
        }
    }

    public static List a(oz4 oz4Var) throws IOException {
        int iC = ta8.c(oz4Var);
        if (iC == -1) {
            return lq1.k;
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(iC);
            for (int i = 0; i < iC; i++) {
                String strH = oz4Var.H(Long.MAX_VALUE);
                id0 id0Var = new id0();
                xf0 xf0Var = xf0.n;
                xf0 xf0VarD = pc2.d(strH);
                if (xf0VarD == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                id0Var.k0(xf0VarD);
                arrayList.add(certificateFactory.generateCertificate(new hd0(id0Var, (byte) 0)));
            }
            return arrayList;
        } catch (CertificateException e) {
            lw.u(e.getMessage());
            return null;
        }
    }

    public static void b(nz4 nz4Var, List list) throws IOException {
        try {
            nz4Var.Z(list.size());
            nz4Var.writeByte(10);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = ((Certificate) it.next()).getEncoded();
                xf0 xf0Var = xf0.n;
                encoded.getClass();
                nz4Var.A(pc2.m(encoded).a());
                nz4Var.writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            lw.u(e.getMessage());
        }
    }

    public final void c(ld1 ld1Var) {
        sd2 sd2Var;
        zh2 zh2Var = this.a;
        he2 he2Var = this.g;
        he2 he2Var2 = this.b;
        nz4 nz4Var = new nz4(ld1Var.j(0));
        try {
            nz4Var.A(zh2Var.i);
            nz4Var.writeByte(10);
            nz4Var.A(this.c);
            nz4Var.writeByte(10);
            nz4Var.Z(he2Var2.size());
            nz4Var.writeByte(10);
            int size = he2Var2.size();
            for (int i = 0; i < size; i++) {
                nz4Var.A(ki6.c(he2Var2, i));
                nz4Var.A(": ");
                nz4Var.A(ki6.e(he2Var2, i));
                nz4Var.writeByte(10);
            }
            nx4 nx4Var = this.d;
            int i2 = this.e;
            String str = this.f;
            nx4Var.getClass();
            str.getClass();
            StringBuilder sb = new StringBuilder();
            if (nx4Var == nx4.HTTP_1_0) {
                sb.append("HTTP/1.0");
            } else {
                sb.append("HTTP/1.1");
            }
            sb.append(' ');
            sb.append(i2);
            sb.append(' ');
            sb.append(str);
            nz4Var.A(sb.toString());
            nz4Var.writeByte(10);
            nz4Var.Z(he2Var.size() + 2);
            nz4Var.writeByte(10);
            int size2 = he2Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                nz4Var.A(ki6.c(he2Var, i3));
                nz4Var.A(": ");
                nz4Var.A(ki6.e(he2Var, i3));
                nz4Var.writeByte(10);
            }
            nz4Var.A(k);
            nz4Var.A(": ");
            nz4Var.Z(this.i);
            nz4Var.writeByte(10);
            nz4Var.A(l);
            nz4Var.A(": ");
            nz4Var.Z(this.j);
            nz4Var.writeByte(10);
            if (zh2Var.f() && (sd2Var = this.h) != null) {
                nz4Var.writeByte(10);
                nz4Var.A(sd2Var.b.a);
                nz4Var.writeByte(10);
                b(nz4Var, sd2Var.a());
                b(nz4Var, sd2Var.c);
                nz4Var.A(sd2Var.a.k);
                nz4Var.writeByte(10);
            }
            nz4Var.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                t60.r(nz4Var, th);
                throw th2;
            }
        }
    }

    public oi0(t55 t55Var) {
        he2 he2VarB;
        t45 t45Var = t55Var.k;
        this.a = t45Var.a;
        t55 t55Var2 = t55Var.s;
        t55Var2.getClass();
        he2 he2Var = t55Var2.k.c;
        he2 he2Var2 = t55Var.p;
        Set setD = ta8.d(he2Var2);
        if (setD.isEmpty()) {
            he2VarB = he2.l;
        } else {
            fe2 fe2Var = new fe2();
            int size = he2Var.size();
            for (int i = 0; i < size; i++) {
                String strC = ki6.c(he2Var, i);
                if (setD.contains(strC)) {
                    fe2Var.b(strC, ki6.e(he2Var, i));
                }
            }
            he2VarB = ki6.b(fe2Var);
        }
        this.b = he2VarB;
        this.c = t45Var.b;
        this.d = t55Var.l;
        this.e = t55Var.n;
        this.f = t55Var.m;
        this.g = he2Var2;
        this.h = t55Var.o;
        this.i = t55Var.v;
        this.j = t55Var.w;
    }
}
