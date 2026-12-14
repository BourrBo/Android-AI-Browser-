package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xy0 {
    public static final xy0 e;
    public static final xy0 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        op0 op0Var = op0.r;
        op0 op0Var2 = op0.s;
        op0 op0Var3 = op0.t;
        op0 op0Var4 = op0.l;
        op0 op0Var5 = op0.n;
        op0 op0Var6 = op0.m;
        op0 op0Var7 = op0.o;
        op0 op0Var8 = op0.q;
        op0 op0Var9 = op0.p;
        List listW = qp2.W(op0Var, op0Var2, op0Var3, op0Var4, op0Var5, op0Var6, op0Var7, op0Var8, op0Var9);
        List listW2 = qp2.W(op0Var, op0Var2, op0Var3, op0Var4, op0Var5, op0Var6, op0Var7, op0Var8, op0Var9, op0.j, op0.k, op0.h, op0.i, op0.f, op0.g, op0.e);
        wy0 wy0Var = new wy0();
        op0[] op0VarArr = (op0[]) listW.toArray(new op0[0]);
        wy0Var.b((op0[]) Arrays.copyOf(op0VarArr, op0VarArr.length));
        ge6 ge6Var = ge6.TLS_1_3;
        ge6 ge6Var2 = ge6.TLS_1_2;
        wy0Var.c(ge6Var, ge6Var2);
        wy0Var.b = true;
        wy0Var.a();
        wy0 wy0Var2 = new wy0();
        op0[] op0VarArr2 = (op0[]) listW2.toArray(new op0[0]);
        wy0Var2.b((op0[]) Arrays.copyOf(op0VarArr2, op0VarArr2.length));
        wy0Var2.c(ge6Var, ge6Var2);
        wy0Var2.b = true;
        e = wy0Var2.a();
        wy0 wy0Var3 = new wy0();
        op0[] op0VarArr3 = (op0[]) listW2.toArray(new op0[0]);
        wy0Var3.b((op0[]) Arrays.copyOf(op0VarArr3, op0VarArr3.length));
        wy0Var3.c(ge6Var, ge6Var2, ge6.TLS_1_1, ge6.TLS_1_0);
        wy0Var3.b = true;
        wy0Var3.a();
        f = new xy0(false, false, null, null);
    }

    public xy0(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.c;
        if (strArr != null) {
            enabledCipherSuites = kz6.l(strArr, enabledCipherSuites, op0.c);
        }
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = kz6.l(enabledProtocols2, strArr2, mv3.b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        j31 j31Var = op0.c;
        byte[] bArr = kz6.a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (j31Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.a;
        if (!z2) {
            lw.n("no cipher suites for cleartext connections");
            return;
        }
        if (strArr3.length == 0) {
            lw.n("At least one cipher suite is required");
            return;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
        if (!z2) {
            lw.n("no TLS versions for cleartext connections");
            return;
        }
        if (strArr5.length == 0) {
            lw.n("At least one TLS version is required");
            return;
        }
        xy0 xy0Var = new xy0(z2, this.b, strArr4, (String[]) Arrays.copyOf(strArr5, strArr5.length));
        if (xy0Var.d() != null) {
            sSLSocket.setEnabledProtocols(xy0Var.d);
        }
        if (xy0Var.b() != null) {
            sSLSocket.setEnabledCipherSuites(xy0Var.c);
        }
    }

    public final ArrayList b() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(op0.b.n(str));
        }
        return arrayList;
    }

    public final boolean c() {
        return this.a;
    }

    public final ArrayList d() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            ge6.l.getClass();
            arrayList.add(nb5.b(str));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xy0)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        xy0 xy0Var = (xy0) obj;
        boolean z = xy0Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, xy0Var.c) && Arrays.equals(this.d, xy0Var.d) && this.b == xy0Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(b(), "[all enabled]") + ", tlsVersions=" + Objects.toString(d(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
