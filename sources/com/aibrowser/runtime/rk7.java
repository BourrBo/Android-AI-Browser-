package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;
import java.io.ByteArrayInputStream;
import java.security.SecureRandom;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rk7 {
    public static final void a(final s80 s80Var, final boolean z, final z01 z01Var, z92 z92Var, int i) {
        int i2;
        s80Var.getClass();
        z92Var.X(-606928623);
        if ((i & 6) == 0) {
            i2 = (z92Var.h(s80Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= z92Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= z92Var.f(z01Var) ? 256 : 128;
        }
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            ea8.c(z01Var.a, ds3.e0(-731760130, new p82() { // from class: com.aibrowser.runtime.k80
                @Override // com.aibrowser.runtime.p82
                public final Object f(Object obj, Object obj2, Object obj3) {
                    z92 z92Var2 = (z92) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ht0) obj).getClass();
                    if (z92Var2.N(iIntValue & 1, (iIntValue & 17) != 16)) {
                        lq3 lq3VarZ = ds3.Z(qt5.a, 0.0f, 0.0f, 0.0f, 24.0f, 7);
                        gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
                        int iHashCode = Long.hashCode(z92Var2.T);
                        zl4 zl4VarL = z92Var2.l();
                        lq3 lq3VarD0 = he.d0(z92Var2, lq3VarZ);
                        xw0.c.getClass();
                        z92Var2.Z();
                        if (z92Var2.S) {
                            z92Var2.k(i63.c0);
                        } else {
                            z92Var2.j0();
                        }
                        qu2.M(wz7.p, z92Var2, gt0VarA);
                        qu2.M(wz7.o, z92Var2, zl4VarL);
                        qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
                        qu2.F(z92Var2);
                        qu2.M(wz7.n, z92Var2, lq3VarD0);
                        s80 s80Var2 = s80Var;
                        rk7.c(s80Var2, z92Var2, 0);
                        boolean z2 = z;
                        z01 z01Var2 = z01Var;
                        rk7.e(s80Var2, z2, z01Var2, z92Var2, 0);
                        if (s80Var2.b == null || s80Var2.c == null) {
                            z92Var2.W(1549116526);
                        } else {
                            z92Var2.W(-781313081);
                            hm7.a(null, 0.0f, 0L, z92Var2, 0, 7);
                        }
                        z92Var2.p(false);
                        rk7.d(s80Var2, z01Var2, z92Var2, 0);
                        z92Var2.p(true);
                    } else {
                        z92Var2.Q();
                    }
                    return nm6.a;
                }
            }, z92Var), z92Var, 48);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kt(s80Var, z, z01Var, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void b(String str, hj2 hj2Var, boolean z, z72 z72Var, z92 z92Var, int i, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        s05 s05VarR;
        int i4;
        z92Var.X(-188530116);
        if ((i & 6) == 0) {
            i3 = (z92Var.f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= z92Var.f(hj2Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                z2 = z;
                i3 |= z92Var.g(z2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (z92Var.h(z72Var)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i3 & 1, z3)) {
                if (i5 != 0) {
                    z2 = true;
                }
                vp8.a(ds3.e0(-1575944678, new o80(str, (byte) 0), z92Var), qp2.x(qt5.a, z2, null, z72Var, 14), null, ds3.e0(-1887905762, new p80(hj2Var, (byte) 0), z92Var), null, null, z92Var, 24582, 492);
            } else {
                z92Var.Q();
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new hk3(str, hj2Var, z2, z72Var, i, i2, (byte) 2);
            }
        }
        i3 |= 384;
        z2 = z;
        if ((i & 3072) == 0) {
            if (z92Var.h(z72Var)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z92Var.N(i3 & 1, z3)) {
            if (i5 != 0) {
                z2 = true;
            }
            vp8.a(ds3.e0(-1575944678, new o80(str, (byte) 0), z92Var), qp2.x(qt5.a, z2, null, z72Var, 14), null, ds3.e0(-1887905762, new p80(hj2Var, (byte) 0), z92Var), null, null, z92Var, 24582, 492);
        } else {
            z92Var.Q();
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new hk3(str, hj2Var, z2, z72Var, i, i2, (byte) 2);
        }
    }

    public static final void c(s80 s80Var, z92 z92Var, int i) {
        z92 z92Var2 = z92Var;
        z92Var2.X(-960477591);
        int i2 = i | (z92Var2.h(s80Var) ? 4 : 2);
        if (z92Var2.N(i2 & 1, (i2 & 3) != 2)) {
            String str = s80Var.d;
            if (str == null && (str = s80Var.b) == null && (str = s80Var.c) == null) {
                str = "";
            }
            String str2 = str;
            iq3 iq3Var = iq3.k;
            lq3 lq3VarX = ds3.X(iq3Var, 24.0f, 8.0f);
            gt0 gt0VarA = et0.a(ds3.c, lr0.x, z92Var2, 0);
            int iHashCode = Long.hashCode(z92Var2.T);
            zl4 zl4VarL = z92Var2.l();
            lq3 lq3VarD0 = he.d0(z92Var2, lq3VarX);
            xw0.c.getClass();
            z92Var2.Z();
            if (z92Var2.S) {
                z92Var2.k(i63.c0);
            } else {
                z92Var2.j0();
            }
            qu2.M(wz7.p, z92Var2, gt0VarA);
            qu2.M(wz7.o, z92Var2, zl4VarL);
            qu2.M(wz7.q, z92Var2, Integer.valueOf(iHashCode));
            qu2.F(z92Var2);
            qu2.M(wz7.n, z92Var2, lq3VarD0);
            String strB = ao2.B(R.string.browser_context_title, z92Var2);
            zn1 zn1Var = bl6.a;
            mb6.b(strB, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, ((zk6) z92Var2.j(zn1Var)).g, z92Var, 0, 0, 131070);
            mb6.b(str2, ds3.Z(iq3Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), ((us0) z92Var.j(ws0.a)).s, 0L, null, 0L, null, 0L, 2, false, 2, 0, ((zk6) z92Var.j(zn1Var)).l, z92Var, 48, 24960, 110584);
            z92Var2 = z92Var;
            z92Var2.p(true);
        } else {
            z92Var2.Q();
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new ik3(s80Var, i, (byte) 13);
        }
    }

    public static final void d(s80 s80Var, z01 z01Var, z92 z92Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        z92Var.X(-1711810194);
        int i2 = (z92Var.h(s80Var) ? 4 : 2) | i | (z92Var.f(z01Var) ? 32 : 16);
        if (z92Var.N(i2 & 1, (i2 & 19) != 18)) {
            String str = s80Var.c;
            if (str == null) {
                z92Var.W(1904314443);
                z92Var.p(false);
            } else {
                z92Var.W(1904314444);
                String strB = ao2.B(R.string.browser_context_open_image, z92Var);
                hj2 hj2VarB = al8.a;
                if (hj2VarB == null) {
                    gj2 gj2Var = new gj2("Outlined.Image", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = dq6.a;
                    lw5 lw5Var = new lw5(ps0.b);
                    zv zvVar = new zv((byte) 2);
                    zvVar.i(19.0f, 5.0f);
                    zvVar.m(14.0f);
                    zvVar.g(5.0f, 19.0f);
                    zvVar.g(5.0f, 5.0f);
                    zvVar.f(14.0f);
                    fk4 fk4Var = new fk4(0.0f, -2.0f);
                    ArrayList arrayList = zvVar.a;
                    arrayList.add(fk4Var);
                    zvVar.g(5.0f, 3.0f);
                    zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                    zvVar.m(14.0f);
                    zvVar.d(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                    zvVar.f(14.0f);
                    zvVar.d(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                    zvVar.g(21.0f, 5.0f);
                    zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                    zvVar.b();
                    zvVar.i(14.14f, 11.86f);
                    zvVar.h(-3.0f, 3.87f);
                    zvVar.g(9.0f, 13.14f);
                    zvVar.g(6.0f, 17.0f);
                    zvVar.f(12.0f);
                    zvVar.h(-3.86f, -5.14f);
                    zvVar.b();
                    gj2.a(gj2Var, arrayList, lw5Var);
                    hj2VarB = gj2Var.b();
                    al8.a = hj2VarB;
                }
                hj2 hj2Var = hj2VarB;
                int i4 = i2 & 112;
                boolean zF = (i4 == 32) | z92Var.f(str);
                Object objK = z92Var.K();
                Object obj = dx0.a;
                if (zF || objK == obj) {
                    objK = new l80(z01Var, str, (byte) 0);
                    z92Var.g0(objK);
                }
                b(strB, hj2Var, false, (z72) objK, z92Var, 0, 4);
                y80 y80Var = s80Var.f;
                if (y80Var == null) {
                    z92Var.W(383042192);
                    z92Var.p(false);
                } else {
                    z92Var.W(383042193);
                    String strB2 = ao2.B(R.string.browser_context_download_image, z92Var);
                    hj2 hj2VarA = fg8.a();
                    boolean zH = (i4 == 32) | z92Var.h(y80Var);
                    Object objK2 = z92Var.K();
                    if (zH || objK2 == obj) {
                        z = false;
                        objK2 = new m80(z01Var, y80Var, (byte) 0);
                        z92Var.g0(objK2);
                    } else {
                        z = false;
                    }
                    b(strB2, hj2VarA, false, (z72) objK2, z92Var, 0, 4);
                    z92Var.p(z);
                }
                String strB3 = ao2.B(R.string.browser_context_copy_image, z92Var);
                hj2 hj2VarA2 = md8.a();
                boolean zF2 = (i4 == 32) | z92Var.f(str);
                Object objK3 = z92Var.K();
                if (zF2 || objK3 == obj) {
                    z2 = true;
                    objK3 = new l80(z01Var, str, (byte) 1);
                    z92Var.g0(objK3);
                } else {
                    z2 = true;
                }
                b(strB3, hj2VarA2, false, (z72) objK3, z92Var, 0, 4);
                String strB4 = ao2.B(R.string.browser_context_share_image, z92Var);
                hj2 hj2VarA3 = su7.a();
                boolean zF3 = z92Var.f(str) | (i4 == 32 ? z2 : false) | z92Var.h(s80Var);
                Object objK4 = z92Var.K();
                if (zF3 || objK4 == obj) {
                    z3 = false;
                    objK4 = new n80(z01Var, str, s80Var, (byte) 0);
                    z92Var.g0(objK4);
                } else {
                    z3 = false;
                }
                b(strB4, hj2VarA3, false, (z72) objK4, z92Var, 0, 4);
                z92Var.p(z3);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new wa0((byte) 11, i, s80Var, z01Var);
        }
    }

    public static final void e(s80 s80Var, boolean z, z01 z01Var, z92 z92Var, int i) {
        Object obj;
        z92Var.X(87247279);
        int i2 = i | (z92Var.h(s80Var) ? 4 : 2) | (z92Var.g(z) ? 32 : 16) | (z92Var.f(z01Var) ? 256 : 128);
        if (z92Var.N(i2 & 1, (i2 & 147) != 146)) {
            String str = s80Var.b;
            y80 y80Var = s80Var.e;
            if (str == null) {
                z92Var.W(728670313);
                z92Var.p(false);
            } else {
                z92Var.W(728670314);
                Object obj2 = dx0.a;
                if (y80Var != null) {
                    z92Var.W(1112377521);
                    String strB = ao2.B(R.string.browser_context_open_new_tab, z92Var);
                    hj2 hj2VarB = x60.b();
                    int i3 = i2 & 896;
                    boolean zF = (i3 == 256) | z92Var.f(str);
                    Object objK = z92Var.K();
                    if (zF || objK == obj2) {
                        objK = new l80(z01Var, str, (byte) 2);
                        z92Var.g0(objK);
                    }
                    obj = obj2;
                    b(strB, hj2VarB, false, (z72) objK, z92Var, 0, 4);
                    String strB2 = ao2.B(R.string.browser_context_open_private_tab, z92Var);
                    hj2 hj2VarJ = lb8.j();
                    boolean zF2 = (i3 == 256) | z92Var.f(str);
                    Object objK2 = z92Var.K();
                    if (zF2 || objK2 == obj) {
                        objK2 = new l80(z01Var, str, (byte) 3);
                        z92Var.g0(objK2);
                    }
                    b(strB2, hj2VarJ, z, (z72) objK2, z92Var, (i2 << 3) & 896, 0);
                    z92Var.W(1112867321);
                    String strB3 = ao2.B(R.string.browser_context_download_link, z92Var);
                    hj2 hj2VarA = fg8.a();
                    boolean zH = (i3 == 256) | z92Var.h(y80Var);
                    Object objK3 = z92Var.K();
                    if (zH || objK3 == obj) {
                        objK3 = new m80(z01Var, y80Var, (byte) 1);
                        z92Var.g0(objK3);
                    }
                    b(strB3, hj2VarA, false, (z72) objK3, z92Var, 0, 4);
                    z92Var.p(false);
                    z92Var.p(false);
                } else {
                    obj = obj2;
                    z92Var.W(1113128279);
                    String strB4 = ao2.B(R.string.browser_open_external, z92Var);
                    hj2 hj2VarB2 = x60.b();
                    boolean zF3 = ((i2 & 896) == 256) | z92Var.f(str);
                    Object objK4 = z92Var.K();
                    if (zF3 || objK4 == obj) {
                        objK4 = new l80(z01Var, str, (byte) 4);
                        z92Var.g0(objK4);
                    }
                    b(strB4, hj2VarB2, false, (z72) objK4, z92Var, 0, 4);
                    z92Var.p(false);
                }
                String strB5 = ao2.B(R.string.browser_context_copy_link, z92Var);
                hj2 hj2VarA2 = md8.a();
                int i4 = i2 & 896;
                boolean zF4 = z92Var.f(str) | (i4 == 256);
                Object objK5 = z92Var.K();
                if (zF4 || objK5 == obj) {
                    objK5 = new l80(z01Var, str, (byte) 5);
                    z92Var.g0(objK5);
                }
                b(strB5, hj2VarA2, false, (z72) objK5, z92Var, 0, 4);
                String strB6 = ao2.B(R.string.browser_context_share_link, z92Var);
                hj2 hj2VarA3 = su7.a();
                boolean zF5 = z92Var.f(str) | (i4 == 256) | z92Var.h(s80Var);
                Object objK6 = z92Var.K();
                if (zF5 || objK6 == obj) {
                    objK6 = new n80(z01Var, str, s80Var, (byte) 1);
                    z92Var.g0(objK6);
                }
                b(strB6, hj2VarA3, false, (z72) objK6, z92Var, 0, 4);
                z92Var.p(false);
            }
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new q80(s80Var, z, z01Var, i, (byte) 0);
        }
    }

    public static r34 f(r34 r34Var, zh2 zh2Var, Set set, boolean z, String str) {
        Object a65Var;
        r34Var.getClass();
        zh2Var.getClass();
        LinkedHashSet<String> linkedHashSetN = bt7.N(bt7.M(set));
        if (linkedHashSetN == null) {
            lw.n("Required value was null.");
            return null;
        }
        if (linkedHashSetN.isEmpty()) {
            linkedHashSetN = null;
        }
        if (linkedHashSetN == null) {
            lw.r("A paired certificate pin is required.");
            return null;
        }
        q34 q34Var = new q34(r34Var);
        if (z) {
            try {
                Object objGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Base64.getUrlDecoder().decode(str)));
                objGenerateCertificate.getClass();
                a65Var = (X509Certificate) objGenerateCertificate;
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            X509Certificate x509Certificate = (X509Certificate) a65Var;
            if (x509Certificate != null) {
                x509Certificate.checkValidity();
            } else {
                x509Certificate = null;
            }
            if (x509Certificate == null) {
                lw.n("A valid paired server certificate is required.");
                return null;
            }
            ym0 ym0Var = ym0.c;
            if (!linkedHashSetN.contains(hc8.a(x509Certificate))) {
                lw.n("The paired server certificate does not match its pin.");
                return null;
            }
            o oVar = new o((byte) 11);
            ((ArrayList) oVar.m).add(x509Certificate);
            ba1 ba1VarO = oVar.o();
            dc dcVar = jn4.a;
            SSLContext sSLContextC = jn4.a.c();
            sSLContextC.init(new KeyManager[]{(X509KeyManager) ba1VarO.l}, new TrustManager[]{(X509TrustManager) ba1VarO.m}, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContextC.getSocketFactory();
            socketFactory.getClass();
            X509TrustManager x509TrustManager = (X509TrustManager) ba1VarO.m;
            if (!socketFactory.equals(q34Var.r) || !x509TrustManager.equals(q34Var.s)) {
                q34Var.F = null;
            }
            q34Var.r = socketFactory;
            q34Var.x = jn4.a.a(x509TrustManager);
            q34Var.s = x509TrustManager;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : linkedHashSetN) {
            String str3 = zh2Var.d;
            str3.getClass();
            arrayList.add(new xm0(str3, new String[]{str2}[0]));
        }
        ym0 ym0Var2 = new ym0(is0.n1(arrayList), null);
        if (!ym0Var2.equals(q34Var.w)) {
            q34Var.F = null;
        }
        q34Var.w = ym0Var2;
        return new r34(q34Var);
    }
}
