package com.aibrowser.runtime;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ym0 {
    public static final ym0 c = new ym0(is0.n1(new ArrayList()), null);
    public final Set a;
    public final gc8 b;

    public ym0(Set set, gc8 gc8Var) {
        this.a = set;
        this.b = gc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050 A[PHI: r4
  0x0050: PHI (r4v3 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:18:0x007b, B:9:0x0046, B:11:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(z72 z72Var, String str) {
        String str2;
        str.getClass();
        List<xm0> arrayList = lq1.k;
        for (Object obj : this.a) {
            xm0 xm0Var = (xm0) obj;
            xm0Var.getClass();
            String str3 = xm0Var.a;
            boolean zEquals = false;
            if (q06.c0(str3, "**.", false)) {
                int length = str3.length() - 3;
                int length2 = str.length() - length;
                str2 = str;
                if (q06.X(str2, str.length() - length, str3, 3, length, false) && (length2 == 0 || str2.charAt(length2 - 1) == '.')) {
                    zEquals = true;
                }
            } else {
                str2 = str;
                if (q06.c0(str3, "*.", false)) {
                    int length3 = str3.length() - 1;
                    int length4 = str2.length() - length3;
                    if (q06.X(str2, str2.length() - length3, str3, 1, length3, false) && j06.q0(str2, '.', length4 - 1, 4) == -1) {
                        zEquals = true;
                    }
                } else {
                    zEquals = str2.equals(str3);
                }
            }
            if (zEquals) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                if ((arrayList instanceof az2) && !(arrayList instanceof cz2)) {
                    pj6.t0("kotlin.collections.MutableList", arrayList);
                    throw null;
                }
                arrayList.add(obj);
            }
            str = str2;
        }
        String str4 = str;
        if (arrayList.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) z72Var.a();
        for (X509Certificate x509Certificate : list) {
            xf0 xf0VarC = null;
            xf0 xf0VarC2 = null;
            for (xm0 xm0Var2 : arrayList) {
                String str5 = xm0Var2.b;
                xf0 xf0Var = xm0Var2.c;
                if (qp2.o(str5, "sha256")) {
                    if (xf0VarC == null) {
                        x509Certificate.getClass();
                        xf0 xf0Var2 = xf0.n;
                        byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                        encoded.getClass();
                        xf0VarC = pc2.m(encoded).c("SHA-256");
                    }
                    if (qp2.o(xf0Var, xf0VarC)) {
                        return;
                    }
                } else {
                    if (!qp2.o(str5, "sha1")) {
                        bv1.k("unsupported hashAlgorithm: ", xm0Var2.b);
                        return;
                    }
                    if (xf0VarC2 == null) {
                        x509Certificate.getClass();
                        xf0 xf0Var3 = xf0.n;
                        byte[] encoded2 = x509Certificate.getPublicKey().getEncoded();
                        encoded2.getClass();
                        xf0VarC2 = pc2.m(encoded2).c("SHA-1");
                    }
                    if (qp2.o(xf0Var, xf0VarC2)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(hc8.a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str4);
        sb.append(":");
        for (xm0 xm0Var3 : arrayList) {
            sb.append("\n    ");
            sb.append(xm0Var3);
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final ym0 b(gc8 gc8Var) {
        return qp2.o(this.b, gc8Var) ? this : new ym0(this.a, gc8Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ym0)) {
            return false;
        }
        ym0 ym0Var = (ym0) obj;
        return ym0Var.a.equals(this.a) && qp2.o(ym0Var.b, this.b);
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() + 1517) * 41;
        gc8 gc8Var = this.b;
        return iHashCode + (gc8Var != null ? gc8Var.hashCode() : 0);
    }
}
