package com.aibrowser.runtime;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zj0 implements qo2 {
    public static final zj0 b = new zj0((byte) 0);
    public static final zj0 c = new zj0((byte) 1);
    public final /* synthetic */ byte a;

    public /* synthetic */ zj0(byte b2) {
        this.a = b2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x015b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00de  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:93:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0125  */
    public static t45 b(t55 t55Var, ld1 ld1Var, c05 c05Var) throws ProtocolException {
        String strA;
        t45 t45Var;
        zh2 zh2VarI;
        rr rrVarA;
        int i;
        w45 w45Var;
        t55 t55Var2;
        ca5 ca5Var = ld1Var != null ? ld1Var.i().c : null;
        int i2 = t55Var.n;
        t45 t45Var2 = t55Var.k;
        String str = t45Var2.b;
        boolean z = false;
        if (i2 == 307 || i2 == 308) {
            if (c05Var.a.k.h) {
                strA = t55Var.p.a("Location");
                if (strA == null) {
                    strA = null;
                }
                t45Var = t55Var.k;
                if (strA != null && (zh2VarI = t45Var.a.i(strA)) != null && (qp2.o(zh2VarI.a, t45Var.a.a) || c05Var.a.k.i)) {
                    rrVarA = t45Var.a();
                    if (uk8.b(str)) {
                        i = t55Var.n;
                        if (i == 303) {
                            z = !str.equals("PROPFIND");
                        } else if (i != 307 && i != 308 && !str.equals("PROPFIND") && !str.equals("QUERY")) {
                            z = true;
                        }
                        if (z) {
                            rrVarA.i("GET", null);
                            ((fe2) rrVarA.n).f("Transfer-Encoding");
                            ((fe2) rrVarA.n).f("Content-Length");
                            ((fe2) rrVarA.n).f("Content-Type");
                        } else {
                            rrVarA.i(str, t45Var.d);
                        }
                    }
                    if (!mz6.a(t45Var.a, zh2VarI)) {
                        ((fe2) rrVarA.n).f("Authorization");
                    }
                    rrVarA.l = zh2VarI;
                    return new t45(rrVarA);
                }
            }
        } else {
            if (i2 == 401) {
                c05Var.i.getClass();
                return null;
            }
            if (i2 == 421) {
                w45 w45Var2 = t45Var2.d;
                if ((w45Var2 == null || !w45Var2.c()) && ld1Var != null && !qp2.o(((nv1) ld1Var.d).c().j.i.d, ((mv1) ld1Var.e).j().h().a.i.d)) {
                    tz4 tz4VarI = ld1Var.i();
                    synchronized (tz4VarI) {
                        tz4VarI.l = true;
                    }
                    return t55Var.k;
                }
            } else if (i2 == 503) {
                t55 t55Var3 = t55Var.u;
                if ((t55Var3 == null || t55Var3.n != 503) && e(t55Var, Integer.MAX_VALUE) == 0) {
                    return t55Var.k;
                }
            } else {
                if (i2 == 407) {
                    ca5Var.getClass();
                    if (ca5Var.b.type() != Proxy.Type.HTTP) {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    c05Var.q.getClass();
                    return null;
                }
                if (i2 != 408) {
                    switch (i2) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                            if (c05Var.a.k.h) {
                                strA = t55Var.p.a("Location");
                                if (strA == null) {
                                    strA = null;
                                }
                                t45Var = t55Var.k;
                                if (strA != null) {
                                    rrVarA = t45Var.a();
                                    if (uk8.b(str)) {
                                        i = t55Var.n;
                                        if (i == 303) {
                                            z = !str.equals("PROPFIND");
                                        } else if (i != 307) {
                                            z = true;
                                        }
                                        if (z) {
                                            rrVarA.i("GET", null);
                                            ((fe2) rrVarA.n).f("Transfer-Encoding");
                                            ((fe2) rrVarA.n).f("Content-Length");
                                            ((fe2) rrVarA.n).f("Content-Type");
                                        } else {
                                            rrVarA.i(str, t45Var.d);
                                        }
                                    }
                                    if (!mz6.a(t45Var.a, zh2VarI)) {
                                        ((fe2) rrVarA.n).f("Authorization");
                                    }
                                    rrVarA.l = zh2VarI;
                                    return new t45(rrVarA);
                                }
                            }
                        default:
                            return null;
                    }
                } else if (c05Var.s && (((w45Var = t45Var2.d) == null || !w45Var.c()) && (((t55Var2 = t55Var.u) == null || t55Var2.n != 408) && e(t55Var, 0) <= 0))) {
                    return t55Var.k;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x029c  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:116:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:127:0x02da  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:138:0x0315  */
    /* JADX WARN: Code duplicated, block: B:139:0x0319 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x031b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0320 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0322  */
    /* JADX WARN: Code duplicated, block: B:145:0x034a  */
    /* JADX WARN: Code duplicated, block: B:155:0x037c  */
    /* JADX WARN: Code duplicated, block: B:240:0x057b  */
    /* JADX WARN: Code duplicated, block: B:259:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:261:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:262:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:265:0x060f  */
    /* JADX WARN: Code duplicated, block: B:34:0x010c  */
    /* JADX WARN: Multi-variable type inference failed */
    private final t55 c(c05 c05Var) {
        t55 t55Var;
        int i;
        long j;
        long time;
        Date dateA;
        Date dateA2;
        Date dateA3;
        String str;
        String str2;
        String str3;
        eh0 eh0Var;
        long j2;
        long time2;
        String string;
        int i2;
        int i3;
        long millis;
        long millis2;
        String str4;
        String str5;
        long j3;
        r55 r55VarB;
        int i4;
        t55 t55Var2;
        ti tiVar;
        String strA;
        String str6;
        ld1 ld1VarD;
        ld1 ld1VarD2;
        qi0 qi0Var = c05Var.j;
        if (qi0Var != null) {
            t45 t45Var = c05Var.e;
            t45Var.getClass();
            zh2 zh2Var = t45Var.a;
            try {
                gi1 gi1VarJ = qi0Var.k.j(ta8.a(zh2Var));
                if (gi1VarJ == null) {
                    t55Var = null;
                } else {
                    try {
                        oi0 oi0Var = new oi0((ow5) gi1VarJ.m.get(0));
                        String str7 = oi0Var.c;
                        he2 he2Var = oi0Var.b;
                        zh2 zh2Var2 = oi0Var.a;
                        he2 he2Var2 = oi0Var.g;
                        String strA2 = he2Var2.a("Content-Type");
                        String strA3 = he2Var2.a("Content-Length");
                        zh2Var2.getClass();
                        he2Var.getClass();
                        str7.getClass();
                        rr rrVar = new rr((byte) 6);
                        rrVar.l = zh2Var2;
                        rrVar.n = ki6.d(he2Var);
                        rrVar.i(!str7.equals(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR) ? str7 : "GET", null);
                        t45 t45Var2 = new t45(rrVar);
                        u55 u55Var = v55.k;
                        qd5 qd5Var = qf6.j;
                        new fe2();
                        nx4 nx4Var = oi0Var.d;
                        nx4Var.getClass();
                        int i5 = oi0Var.e;
                        String str8 = oi0Var.f;
                        str8.getClass();
                        fe2 fe2VarD = ki6.d(he2Var2);
                        ni0 ni0Var = new ni0(gi1VarJ, strA2, strA3);
                        sd2 sd2Var = oi0Var.h;
                        long j4 = oi0Var.i;
                        long j5 = oi0Var.j;
                        if (i5 < 0) {
                            zu3.e(ps4.h(i5, "code < 0: "));
                            return null;
                        }
                        t55Var = new t55(t45Var2, nx4Var, str8, i5, sd2Var, ki6.b(fe2VarD), ni0Var, null, null, null, null, j4, j5, null, qd5Var);
                        if (zh2Var2.equals(zh2Var) && str7.equals(t45Var.b)) {
                            Set setD = ta8.d(t55Var.p);
                            if (!(setD instanceof Collection) || !setD.isEmpty()) {
                                Iterator it = setD.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        String str9 = (String) it.next();
                                        if (!he2Var.b(str9).equals(t45Var.c.b(str9))) {
                                        }
                                    }
                                }
                            }
                        }
                        kz6.c(t55Var.q);
                        t55Var = null;
                    } catch (IOException unused) {
                        kz6.c(gi1VarJ);
                    }
                }
            } catch (IOException unused2) {
            }
        } else {
            t55Var = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        t45 t45Var3 = c05Var.e;
        t45Var3.getClass();
        if (t55Var != null) {
            j = t55Var.v;
            time = t55Var.w;
            he2 he2Var3 = t55Var.p;
            int size = he2Var3.size();
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
            int iP = -1;
            for (int i6 = 0; i6 < size; i6++) {
                String strC = ki6.c(he2Var3, i6);
                String strE = ki6.e(he2Var3, i6);
                if (strC.equalsIgnoreCase("Date")) {
                    dateA3 = u71.a(strE);
                    str3 = strE;
                } else if (strC.equalsIgnoreCase("Expires")) {
                    dateA = u71.a(strE);
                } else if (strC.equalsIgnoreCase("Last-Modified")) {
                    dateA2 = u71.a(strE);
                    str2 = strE;
                } else if (strC.equalsIgnoreCase("ETag")) {
                    str = strE;
                } else if (strC.equalsIgnoreCase("Age")) {
                    iP = kz6.p(-1, strE);
                }
            }
            i = iP;
        } else {
            i = -1;
            j = 0;
            time = 0;
            dateA = null;
            dateA2 = null;
            dateA3 = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (t55Var == null) {
            eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
        } else {
            zh2 zh2Var3 = t45Var3.a;
            he2 he2Var4 = t45Var3.c;
            if (!(zh2Var3.f() && t55Var.o == null) && bb8.c(t55Var, t45Var3)) {
                si0 si0VarB = t45Var3.f;
                if (si0VarB == null) {
                    int i7 = si0.n;
                    si0VarB = va8.b(t45Var3.c);
                    t45Var3.f = si0VarB;
                }
                if (!si0VarB.a && he2Var4.a("If-Modified-Since") == null && he2Var4.a("If-None-Match") == null) {
                    si0 si0VarA = t55Var.a();
                    long jMax = dateA3 != null ? Math.max(0L, time - dateA3.getTime()) : 0L;
                    if (i != -1) {
                        jMax = Math.max(jMax, timeUnit.toMillis(i));
                    }
                    long jMax2 = jMax + Math.max(0L, time - j) + Math.max(0L, jCurrentTimeMillis - time);
                    int i8 = t55Var.a().c;
                    if (i8 != -1) {
                        time2 = timeUnit.toMillis(i8);
                    } else {
                        if (dateA != null) {
                            if (dateA3 != null) {
                                time = dateA3.getTime();
                            }
                            time2 = dateA.getTime() - time;
                            if (time2 <= 0) {
                                time2 = 0;
                            }
                        } else if (dateA2 == null) {
                            j2 = 0;
                            time2 = j2;
                        } else {
                            List list = t55Var.k.a.g;
                            if (list == null) {
                                string = null;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                vk8.a(sb, list);
                                string = sb.toString();
                            }
                            if (string == null) {
                                long time3 = (dateA3 != null ? dateA3.getTime() : j) - dateA2.getTime();
                                j2 = 0;
                                if (time3 > 0) {
                                    time2 = time3 / 10;
                                }
                            } else {
                                j2 = 0;
                            }
                            time2 = j2;
                        }
                        i2 = si0VarB.c;
                        if (i2 != -1) {
                            time2 = Math.min(time2, timeUnit.toMillis(i2));
                        }
                        i3 = si0VarB.i;
                        if (i3 != -1) {
                            millis = timeUnit.toMillis(i3);
                        } else {
                            millis = j2;
                        }
                        if (!si0VarA.g || (i4 = si0VarB.h) == -1) {
                            millis2 = j2;
                        } else {
                            millis2 = timeUnit.toMillis(i4);
                        }
                        if (si0VarA.a) {
                            if (str != null) {
                                str5 = "If-None-Match";
                                str4 = str;
                            } else {
                                if (dateA2 != null) {
                                    str4 = str2;
                                } else if (dateA3 != null) {
                                    str4 = str3;
                                } else {
                                    eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
                                }
                                str5 = "If-Modified-Since";
                            }
                            fe2 fe2VarD2 = ki6.d(he2Var4);
                            str4.getClass();
                            ki6.a(fe2VarD2, str5, str4);
                            rr rrVarA = t45Var3.a();
                            rrVarA.n = ki6.d(ki6.b(fe2VarD2));
                            eh0Var = new eh0(new t45(rrVarA), t55Var, (byte) 19);
                        } else {
                            j3 = jMax2 + millis;
                            if (j3 < millis2 + time2) {
                                r55VarB = t55Var.b();
                                if (j3 >= time2) {
                                    r55VarB.f.b("Warning", "110 HttpURLConnection \"Response is stale\"");
                                }
                                if (jMax2 > 86400000 && t55Var.a().c == -1 && dateA == null) {
                                    r55VarB.f.b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                                }
                                eh0Var = new eh0((Object) null, r55VarB.a(), (byte) 19);
                            } else {
                                if (str != null) {
                                    str5 = "If-None-Match";
                                    str4 = str;
                                } else {
                                    if (dateA2 != null) {
                                        str4 = str2;
                                    } else if (dateA3 != null) {
                                        str4 = str3;
                                    } else {
                                        eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
                                    }
                                    str5 = "If-Modified-Since";
                                }
                                fe2 fe2VarD3 = ki6.d(he2Var4);
                                str4.getClass();
                                ki6.a(fe2VarD3, str5, str4);
                                rr rrVarA2 = t45Var3.a();
                                rrVarA2.n = ki6.d(ki6.b(fe2VarD3));
                                eh0Var = new eh0(new t45(rrVarA2), t55Var, (byte) 19);
                            }
                        }
                    }
                    j2 = 0;
                    i2 = si0VarB.c;
                    if (i2 != -1) {
                        time2 = Math.min(time2, timeUnit.toMillis(i2));
                    }
                    i3 = si0VarB.i;
                    if (i3 != -1) {
                        millis = timeUnit.toMillis(i3);
                    } else {
                        millis = j2;
                    }
                    if (si0VarA.g) {
                        millis2 = j2;
                    } else {
                        millis2 = j2;
                    }
                    if (si0VarA.a) {
                        j3 = jMax2 + millis;
                        if (j3 < millis2 + time2) {
                            r55VarB = t55Var.b();
                            if (j3 >= time2) {
                                r55VarB.f.b("Warning", "110 HttpURLConnection \"Response is stale\"");
                            }
                            if (jMax2 > 86400000) {
                                r55VarB.f.b("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                            }
                            eh0Var = new eh0((Object) null, r55VarB.a(), (byte) 19);
                        } else {
                            if (str != null) {
                                str5 = "If-None-Match";
                                str4 = str;
                            } else {
                                if (dateA2 != null) {
                                    str4 = str2;
                                } else if (dateA3 != null) {
                                    str4 = str3;
                                } else {
                                    eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
                                }
                                str5 = "If-Modified-Since";
                            }
                            fe2 fe2VarD4 = ki6.d(he2Var4);
                            str4.getClass();
                            ki6.a(fe2VarD4, str5, str4);
                            rr rrVarA3 = t45Var3.a();
                            rrVarA3.n = ki6.d(ki6.b(fe2VarD4));
                            eh0Var = new eh0(new t45(rrVarA3), t55Var, (byte) 19);
                        }
                    } else {
                        if (str != null) {
                            str5 = "If-None-Match";
                            str4 = str;
                        } else {
                            if (dateA2 != null) {
                                str4 = str2;
                            } else if (dateA3 != null) {
                                str4 = str3;
                            } else {
                                eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
                            }
                            str5 = "If-Modified-Since";
                        }
                        fe2 fe2VarD5 = ki6.d(he2Var4);
                        str4.getClass();
                        ki6.a(fe2VarD5, str5, str4);
                        rr rrVarA4 = t45Var3.a();
                        rrVarA4.n = ki6.d(ki6.b(fe2VarD5));
                        eh0Var = new eh0(new t45(rrVarA4), t55Var, (byte) 19);
                    }
                } else {
                    eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
                }
            } else {
                eh0Var = new eh0(t45Var3, (Object) null, (byte) 19);
            }
        }
        if (((t45) eh0Var.l) == null) {
            t55Var2 = null;
        } else {
            si0 si0VarB2 = t45Var3.f;
            if (si0VarB2 == null) {
                int i9 = si0.n;
                si0VarB2 = va8.b(t45Var3.c);
                t45Var3.f = si0VarB2;
            }
            if (si0VarB2.j) {
                t55Var2 = null;
                eh0Var = new eh0((Object) null, (Object) null, (byte) 19);
            } else {
                t55Var2 = null;
            }
        }
        t45 t45Var4 = (t45) eh0Var.l;
        t55 t55Var3 = (t55) eh0Var.m;
        if (qi0Var != null) {
            synchronized (qi0Var) {
            }
        }
        if (t55Var != null && t55Var3 == null) {
            kz6.c(t55Var.q);
        }
        if (t45Var4 == null && t55Var3 == null) {
            u55 u55Var2 = v55.k;
            qd5 qd5Var2 = qf6.j;
            ArrayList arrayList = new ArrayList(20);
            t45 t45Var5 = c05Var.e;
            t45Var5.getClass();
            t55 t55Var4 = new t55(t45Var5, nx4.HTTP_1_1, "Unsatisfiable Request (only-if-cached)", 504, null, new he2((String[]) arrayList.toArray(new String[0])), u55Var2, null, null, null, null, -1L, System.currentTimeMillis(), null, qd5Var2);
            c05Var.a.n.getClass();
            return t55Var4;
        }
        if (t45Var4 == null) {
            t55Var3.getClass();
            r55 r55VarB2 = t55Var3.b();
            t55 t55VarA = da8.a(t55Var3);
            r55.b("cacheResponse", t55VarA);
            r55VarB2.j = t55VarA;
            t55 t55VarA2 = r55VarB2.a();
            c05Var.a.n.getClass();
            return t55VarA2;
        }
        if (t55Var3 != null || qi0Var != null) {
            c05Var.a.n.getClass();
        }
        try {
            t55 t55VarB = c05Var.b(t45Var4);
            if (t55Var3 != null) {
                if (t55VarB.n == 304) {
                    r55 r55VarB3 = t55Var3.b();
                    he2 he2Var5 = t55Var3.p;
                    he2 he2Var6 = t55VarB.p;
                    ArrayList arrayList2 = new ArrayList(20);
                    int size2 = he2Var5.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        String strC2 = ki6.c(he2Var5, i10);
                        String strE2 = ki6.e(he2Var5, i10);
                        if ((!"Warning".equalsIgnoreCase(strC2) || !q06.c0(strE2, "1", false)) && ("Content-Length".equalsIgnoreCase(strC2) || "Content-Encoding".equalsIgnoreCase(strC2) || "Content-Type".equalsIgnoreCase(strC2) || !ya8.b(strC2) || he2Var6.a(strC2) == null)) {
                            arrayList2.add(strC2);
                            arrayList2.add(j06.K0(strE2).toString());
                        }
                    }
                    int size3 = he2Var6.size();
                    for (int i11 = 0; i11 < size3; i11++) {
                        String strC3 = ki6.c(he2Var6, i11);
                        if (!"Content-Length".equalsIgnoreCase(strC3) && !"Content-Encoding".equalsIgnoreCase(strC3) && !"Content-Type".equalsIgnoreCase(strC3) && ya8.b(strC3)) {
                            String strE3 = ki6.e(he2Var6, i11);
                            arrayList2.add(strC3);
                            arrayList2.add(j06.K0(strE3).toString());
                        }
                    }
                    r55VarB3.f = ki6.d(new he2((String[]) arrayList2.toArray(new String[0])));
                    r55VarB3.l = t55VarB.v;
                    r55VarB3.m = t55VarB.w;
                    t55 t55VarA3 = da8.a(t55Var3);
                    r55.b("cacheResponse", t55VarA3);
                    r55VarB3.j = t55VarA3;
                    t55 t55VarA4 = da8.a(t55VarB);
                    r55.b("networkResponse", t55VarA4);
                    r55VarB3.i = t55VarA4;
                    t55 t55VarA5 = r55VarB3.a();
                    t55VarB.q.close();
                    qi0Var.getClass();
                    synchronized (qi0Var) {
                    }
                    oi0 oi0Var2 = new oi0(t55VarA5);
                    v55 v55Var = t55Var3.q;
                    v55Var.getClass();
                    gi1 gi1Var = ((ni0) v55Var).l;
                    try {
                        ld1VarD2 = gi1Var.n.d(gi1Var.k, gi1Var.l);
                        if (ld1VarD2 != 0) {
                            try {
                                oi0Var2.c(ld1VarD2);
                                ld1VarD2.e();
                            } catch (IOException unused3) {
                                if (ld1VarD2 != 0) {
                                    try {
                                        ld1VarD2.c();
                                    } catch (IOException unused4) {
                                    }
                                }
                            }
                        }
                    } catch (IOException unused5) {
                        ld1VarD2 = t55Var2;
                    }
                    c05Var.a.n.getClass();
                    return t55VarA5;
                }
                kz6.c(t55Var3.q);
            }
            r55 r55VarB4 = t55VarB.b();
            t55 t55VarA6 = t55Var3 != null ? da8.a(t55Var3) : t55Var2;
            r55.b("cacheResponse", t55VarA6);
            r55VarB4.j = t55VarA6;
            t55 t55VarA7 = da8.a(t55VarB);
            r55.b("networkResponse", t55VarA7);
            r55VarB4.i = t55VarA7;
            t55 t55VarA8 = r55VarB4.a();
            if (qi0Var != null) {
                if (uh2.a(t55VarA8) && bb8.c(t55VarA8, t45Var4)) {
                    r55 r55VarB5 = t55VarA8.b();
                    r55VarB5.a = t45Var4;
                    t55 t55VarA9 = r55VarB5.a();
                    t45 t45Var6 = t55VarA9.k;
                    String str10 = t45Var6.b;
                    try {
                        if (!uk8.a(str10)) {
                            if (str10.equals("GET") && !ta8.d(t55VarA9.p).contains("*")) {
                                oi0 oi0Var3 = new oi0(t55VarA9);
                                try {
                                    li1 li1Var = qi0Var.k;
                                    String strA4 = ta8.a(t45Var6.a);
                                    m35 m35Var = li1.D;
                                    ld1VarD = li1Var.d(strA4, -1L);
                                    if (ld1VarD == 0) {
                                        tiVar = t55Var2;
                                    } else {
                                        try {
                                            oi0Var3.c(ld1VarD);
                                            ti tiVar2 = new ti();
                                            tiVar2.e = qi0Var;
                                            tiVar2.b = ld1VarD;
                                            xs5 xs5VarJ = ld1VarD.j(1);
                                            tiVar2.c = xs5VarJ;
                                            tiVar2.d = new pi0(qi0Var, tiVar2, xs5VarJ);
                                            tiVar = tiVar2;
                                        } catch (IOException unused6) {
                                            if (ld1VarD != 0) {
                                                ld1VarD.c();
                                            }
                                            tiVar = t55Var2;
                                        }
                                    }
                                } catch (IOException unused7) {
                                    ld1VarD = t55Var2;
                                }
                            } else {
                                tiVar = t55Var2;
                            }
                            if (tiVar != 0) {
                                zi0 zi0Var = new zi0(t55VarA8.q.W(), tiVar, ms8.a((pi0) tiVar.d));
                                strA = t55VarA8.p.a("Content-Type");
                                if (strA == null) {
                                    str6 = t55Var2;
                                } else {
                                    str6 = strA;
                                }
                                long jA = t55VarA8.q.a();
                                r55 r55VarB6 = t55VarA8.b();
                                r55VarB6.g = new f05(str6, jA, new oz4(zi0Var));
                                t55VarA8 = r55VarB6.a();
                            }
                            if (t55Var3 != null) {
                                c05Var.a.n.getClass();
                            }
                            return t55VarA8;
                        }
                        qi0Var.a(t45Var6);
                    } catch (IOException unused8) {
                    }
                    tiVar = t55Var2;
                    if (tiVar != 0) {
                        zi0 zi0Var2 = new zi0(t55VarA8.q.W(), tiVar, ms8.a((pi0) tiVar.d));
                        strA = t55VarA8.p.a("Content-Type");
                        if (strA == null) {
                            str6 = t55Var2;
                        } else {
                            str6 = strA;
                        }
                        long jA2 = t55VarA8.q.a();
                        r55 r55VarB7 = t55VarA8.b();
                        r55VarB7.g = new f05(str6, jA2, new oz4(zi0Var2));
                        t55VarA8 = r55VarB7.a();
                    }
                    if (t55Var3 != null) {
                        c05Var.a.n.getClass();
                    }
                    return t55VarA8;
                }
                if (uk8.a(t45Var4.b)) {
                    try {
                        qi0Var.a(t45Var4);
                    } catch (IOException unused9) {
                    }
                }
            }
            return t55VarA8;
        } catch (Throwable th) {
            if (t55Var != null) {
                kz6.c(t55Var.q);
            }
            throw th;
        }
    }

    public static boolean d(IOException iOException, sz4 sz4Var, c05 c05Var, t45 t45Var) {
        w45 w45Var;
        boolean z = iOException instanceof vy0;
        if (!c05Var.s) {
            return false;
        }
        if ((!z && (((w45Var = t45Var.d) != null && w45Var.c()) || (iOException instanceof FileNotFoundException))) || (iOException instanceof ProtocolException)) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || !z) {
                return false;
            }
        } else if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        ld1 ld1Var = sz4Var.B;
        if (ld1Var == null || !ld1Var.b) {
            return false;
        }
        nv1 nv1Var = sz4Var.r;
        nv1Var.getClass();
        g05 g05VarC = nv1Var.c();
        ld1 ld1Var2 = sz4Var.B;
        return g05VarC.a(ld1Var2 != null ? ld1Var2.i() : null);
    }

    public static int e(t55 t55Var, int i) {
        String strA = t55Var.p.a("Retry-After");
        if (strA == null) {
            strA = null;
        }
        if (strA == null) {
            return i;
        }
        Pattern patternCompile = Pattern.compile("\\d+");
        patternCompile.getClass();
        if (!patternCompile.matcher(strA).matches()) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strA);
        numValueOf.getClass();
        return numValueOf.intValue();
    }

    /* JADX WARN: Code duplicated, block: B:225:0x0482  */
    /* JADX WARN: Code duplicated, block: B:229:0x048d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0497 A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:246:0x04d6 A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:250:0x0506  */
    /* JADX WARN: Code duplicated, block: B:251:0x0509  */
    /* JADX WARN: Code duplicated, block: B:253:0x050c A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0514  */
    /* JADX WARN: Code duplicated, block: B:256:0x0517  */
    /* JADX WARN: Code duplicated, block: B:258:0x051a  */
    /* JADX WARN: Code duplicated, block: B:259:0x051b A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:262:0x0525 A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:264:0x052d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0534  */
    /* JADX WARN: Code duplicated, block: B:268:0x0535  */
    /* JADX WARN: Code duplicated, block: B:272:0x055d A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:275:0x0585 A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:277:0x058d  */
    /* JADX WARN: Code duplicated, block: B:278:0x058f  */
    /* JADX WARN: Code duplicated, block: B:281:0x0596 A[Catch: IOException -> 0x04a3, TryCatch #14 {IOException -> 0x04a3, blocks: (B:230:0x048e, B:232:0x0497, B:235:0x04a6, B:244:0x04cd, B:246:0x04d6, B:247:0x04df, B:248:0x04f8, B:253:0x050c, B:259:0x051b, B:260:0x0522, B:262:0x0525, B:265:0x052e, B:271:0x053b, B:273:0x0574, B:275:0x0585, B:279:0x0590, B:286:0x05a9, B:289:0x05b6, B:290:0x05da, B:281:0x0596, B:272:0x055d), top: B:319:0x048e }] */
    /* JADX WARN: Code duplicated, block: B:296:0x05e3 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:341:0x04df A[SYNTHETIC] */
    @Override // com.aibrowser.runtime.qo2
    public final t55 a(c05 c05Var) throws Throwable {
        r55 r55VarL;
        boolean z;
        boolean z2;
        IOException iOException;
        r55 r55VarL2;
        t55 t55VarA;
        int i;
        boolean z3;
        t55 t55VarA2;
        t45 t45Var;
        String strA;
        String str;
        String strA2;
        boolean z4;
        boolean z5;
        r55 r55Var;
        mv1 bh2Var;
        boolean z6;
        List list;
        boolean z7;
        boolean z8;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        ym0 ym0Var;
        switch (this.a) {
            case 0:
                ld1 ld1Var = c05Var.d;
                ld1Var.getClass();
                t45 t45Var2 = c05Var.e;
                w45 w45Var = t45Var2.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z9 = uk8.b(t45Var2.b) && w45Var != null;
                boolean zEqualsIgnoreCase = "upgrade".equalsIgnoreCase(t45Var2.c.a("Connection"));
                try {
                    try {
                        ((sz4) ld1Var.c).n.getClass();
                        ((mv1) ld1Var.e).d(t45Var2);
                        ((sz4) ld1Var.c).n.getClass();
                        if (z9) {
                            try {
                                try {
                                    if ("100-continue".equalsIgnoreCase(t45Var2.c.a("Expect"))) {
                                        try {
                                            ((mv1) ld1Var.e).h();
                                            z5 = true;
                                            r55VarL = ld1Var.l(true);
                                            try {
                                                ((sz4) ld1Var.c).n.getClass();
                                                r55Var = r55VarL;
                                                z = false;
                                            } catch (IOException e) {
                                                e = e;
                                                z = true;
                                                z2 = true;
                                                if (e instanceof vy0) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e2) {
                                            ((sz4) ld1Var.c).n.getClass();
                                            ld1Var.o(e2);
                                            throw e2;
                                        }
                                    } else {
                                        z5 = true;
                                        r55Var = null;
                                        z = true;
                                    }
                                    if (r55Var != null) {
                                        try {
                                            z2 = z5;
                                            try {
                                                ((sz4) ld1Var.c).h(ld1Var, true, false, false, false, null);
                                                if (!(ld1Var.i().j != null ? z2 : false)) {
                                                    ((mv1) ld1Var.e).j().f();
                                                }
                                            } catch (IOException e3) {
                                                e = e3;
                                                r55VarL = r55Var;
                                                if (e instanceof vy0) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e4) {
                                            e = e4;
                                            z2 = z5;
                                            r55VarL = r55Var;
                                            if (e instanceof vy0) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                        break;
                                    } else {
                                        try {
                                            w45Var.getClass();
                                            w45 w45Var2 = t45Var2.d;
                                            w45Var2.getClass();
                                            long jA = w45Var2.a();
                                            ((sz4) ld1Var.c).n.getClass();
                                            nz4 nz4Var = new nz4(new jv1(ld1Var, ((mv1) ld1Var.e).c(t45Var2, jA), jA, false));
                                            w45Var.d(nz4Var);
                                            nz4Var.close();
                                            z2 = z5;
                                        } catch (IOException e5) {
                                            e = e5;
                                            z2 = z5;
                                            r55VarL = r55Var;
                                            if (e instanceof vy0) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    }
                                    r55VarL = r55Var;
                                } catch (IOException e6) {
                                    e = e6;
                                    r55VarL = null;
                                }
                            } catch (IOException e7) {
                                e = e7;
                                z2 = true;
                                r55VarL = null;
                                z = true;
                                if ((e instanceof vy0) || !ld1Var.b) {
                                    throw e;
                                }
                                r55 r55Var2 = r55VarL;
                                iOException = e;
                                r55VarL2 = r55Var2;
                                if (r55VarL2 == null) {
                                    try {
                                        r55VarL2 = ld1Var.l(false);
                                        r55VarL2.getClass();
                                        if (z) {
                                            ((sz4) ld1Var.c).n.getClass();
                                            z = false;
                                        }
                                    } catch (IOException e8) {
                                        if (iOException == null) {
                                            throw e8;
                                        }
                                        oh8.a(iOException, e8);
                                        throw iOException;
                                    }
                                }
                                r55VarL2.a = t45Var2;
                                r55VarL2.e = ld1Var.i().f;
                                r55VarL2.l = jCurrentTimeMillis;
                                r55VarL2.m = System.currentTimeMillis();
                                t55VarA = r55VarL2.a();
                                i = t55VarA.n;
                                while (true) {
                                    if (i != 100) {
                                        ((sz4) ld1Var.c).n.getClass();
                                        if (i == 101) {
                                            z3 = z2;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            if (ld1Var.i().j != null) {
                                                z4 = z2;
                                            } else {
                                                z4 = false;
                                            }
                                            if (!z4) {
                                                throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                                            }
                                        }
                                        if (z3) {
                                            strA2 = t55VarA.p.a("Connection");
                                            if (strA2 == null) {
                                                strA2 = null;
                                            }
                                            if ("upgrade".equalsIgnoreCase(strA2)) {
                                                z2 = false;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                        if (zEqualsIgnoreCase) {
                                            f05 f05VarK = ld1Var.k(t55VarA);
                                            r55 r55VarB = t55VarA.b();
                                            r55VarB.g = f05VarK;
                                            r55VarB.o = new vj8((byte) 18);
                                            t55VarA2 = r55VarB.a();
                                        } else {
                                            f05 f05VarK2 = ld1Var.k(t55VarA);
                                            r55 r55VarB2 = t55VarA.b();
                                            r55VarB2.g = f05VarK2;
                                            r55VarB2.o = new vj8((byte) 18);
                                            t55VarA2 = r55VarB2.a();
                                        }
                                        t45Var = t55VarA2.k;
                                        t45Var.getClass();
                                        if ("close".equalsIgnoreCase(t45Var.c.a("Connection"))) {
                                            ((mv1) ld1Var.e).j().f();
                                        } else {
                                            strA = t55VarA2.p.a("Connection");
                                            if (strA == null) {
                                                str = null;
                                            } else {
                                                str = strA;
                                            }
                                            if ("close".equalsIgnoreCase(str)) {
                                                ((mv1) ld1Var.e).j().f();
                                            }
                                        }
                                        if (i == 204) {
                                            throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + t55VarA2.q.a());
                                        }
                                        throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + t55VarA2.q.a());
                                        return t55VarA2;
                                    }
                                    r55 r55VarL3 = ld1Var.l(false);
                                    r55VarL3.getClass();
                                    if (z) {
                                        ((sz4) ld1Var.c).n.getClass();
                                    }
                                    r55VarL3.a = t45Var2;
                                    r55VarL3.e = ld1Var.i().f;
                                    r55VarL3.l = jCurrentTimeMillis;
                                    r55VarL3.m = System.currentTimeMillis();
                                    t55VarA = r55VarL3.a();
                                    i = t55VarA.n;
                                }
                            }
                        } else {
                            z2 = true;
                            ((sz4) ld1Var.c).h(ld1Var, true, false, false, false, null);
                            r55VarL = null;
                            z = true;
                        }
                        try {
                            ((mv1) ld1Var.e).a();
                            r55VarL2 = r55VarL;
                            iOException = null;
                            if (r55VarL2 == null) {
                                r55VarL2 = ld1Var.l(false);
                                r55VarL2.getClass();
                                if (z) {
                                    ((sz4) ld1Var.c).n.getClass();
                                    z = false;
                                }
                            }
                            r55VarL2.a = t45Var2;
                            r55VarL2.e = ld1Var.i().f;
                            r55VarL2.l = jCurrentTimeMillis;
                            r55VarL2.m = System.currentTimeMillis();
                            t55VarA = r55VarL2.a();
                            i = t55VarA.n;
                            while (true) {
                                if (i != 100 && (102 > i || i >= 200)) {
                                }
                                r55 r55VarL4 = ld1Var.l(false);
                                r55VarL4.getClass();
                                if (z) {
                                    ((sz4) ld1Var.c).n.getClass();
                                }
                                r55VarL4.a = t45Var2;
                                r55VarL4.e = ld1Var.i().f;
                                r55VarL4.l = jCurrentTimeMillis;
                                r55VarL4.m = System.currentTimeMillis();
                                t55VarA = r55VarL4.a();
                                i = t55VarA.n;
                            }
                            ((sz4) ld1Var.c).n.getClass();
                            if (i == 101) {
                                z3 = z2;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                if (ld1Var.i().j != null) {
                                    z4 = z2;
                                } else {
                                    z4 = false;
                                }
                                if (!z4) {
                                    throw new ProtocolException("Unexpected 101 code on HTTP/2 connection");
                                }
                            }
                            if (z3) {
                                z2 = false;
                            } else {
                                strA2 = t55VarA.p.a("Connection");
                                if (strA2 == null) {
                                    strA2 = null;
                                }
                                if ("upgrade".equalsIgnoreCase(strA2)) {
                                    z2 = false;
                                }
                            }
                            if (zEqualsIgnoreCase || !z2) {
                                f05 f05VarK3 = ld1Var.k(t55VarA);
                                r55 r55VarB3 = t55VarA.b();
                                r55VarB3.g = f05VarK3;
                                r55VarB3.o = new vj8((byte) 18);
                                t55VarA2 = r55VarB3.a();
                            } else {
                                r55 r55VarB4 = t55VarA.b();
                                r55VarB4.g = new an6(t55VarA.q.b(), t55VarA.q.a());
                                r55VarB4.h = ld1Var.p();
                                t55VarA2 = r55VarB4.a();
                            }
                            t45Var = t55VarA2.k;
                            t45Var.getClass();
                            if ("close".equalsIgnoreCase(t45Var.c.a("Connection"))) {
                                ((mv1) ld1Var.e).j().f();
                            } else {
                                strA = t55VarA2.p.a("Connection");
                                if (strA == null) {
                                    str = null;
                                } else {
                                    str = strA;
                                }
                                if ("close".equalsIgnoreCase(str)) {
                                    ((mv1) ld1Var.e).j().f();
                                }
                            }
                            if ((i == 204 && i != 205) || t55VarA2.q.a() <= 0) {
                                return t55VarA2;
                            }
                            throw new ProtocolException("HTTP " + i + " had non-zero Content-Length: " + t55VarA2.q.a());
                        } catch (IOException e9) {
                            try {
                                ((sz4) ld1Var.c).n.getClass();
                                ld1Var.o(e9);
                                throw e9;
                            } catch (IOException e10) {
                                e = e10;
                                if (e instanceof vy0) {
                                    throw e;
                                }
                                throw e;
                            }
                        }
                    } catch (IOException e11) {
                        ((sz4) ld1Var.c).n.getClass();
                        ld1Var.o(e11);
                        throw e11;
                    }
                } catch (IOException e12) {
                    e = e12;
                }
                break;
            case 1:
                sz4 sz4Var = c05Var.a;
                synchronized (sz4Var) {
                    if (!sz4Var.z) {
                        throw new IllegalStateException("released");
                    }
                    if (sz4Var.w || sz4Var.v || sz4Var.y || sz4Var.x) {
                        throw new IllegalStateException("Check failed.");
                    }
                }
                nv1 nv1Var = sz4Var.r;
                nv1Var.getClass();
                tz4 tz4VarA = nv1Var.a();
                r34 r34Var = sz4Var.k;
                tz4VarA.getClass();
                r34Var.getClass();
                int i2 = c05Var.g;
                oz5 oz5Var = tz4VarA.h;
                lh2 lh2Var = tz4VarA.j;
                if (lh2Var != null) {
                    bh2Var = new mh2(r34Var, tz4VarA, c05Var, lh2Var);
                } else {
                    tz4VarA.e.setSoTimeout(i2);
                    ((oz4) oz5Var.m).k.e().g(i2);
                    ((nz4) oz5Var.n).k.e().g(c05Var.h);
                    bh2Var = new bh2(r34Var, tz4VarA, oz5Var);
                }
                ld1 ld1Var2 = new ld1(sz4Var, nv1Var, bh2Var);
                sz4Var.u = ld1Var2;
                sz4Var.B = ld1Var2;
                synchronized (sz4Var) {
                    sz4Var.v = true;
                    sz4Var.w = true;
                }
                if (!sz4Var.A) {
                    return c05.a(c05Var, 0, ld1Var2, null, 2097149).b(c05Var.e);
                }
                lw.u("Canceled");
                return null;
            case 2:
                sr8 sr8Var = c05Var.m;
                t45 t45Var3 = c05Var.e;
                rr rrVarA = t45Var3.a();
                zh2 zh2Var = t45Var3.a;
                he2 he2Var = t45Var3.c;
                w45 w45Var3 = t45Var3.d;
                if (w45Var3 != null) {
                    im3 im3VarB = w45Var3.b();
                    if (im3VarB != null) {
                        rrVarA.g("Content-Type", im3VarB.a);
                    }
                    long jA2 = w45Var3.a();
                    if (jA2 != -1) {
                        rrVarA.g("Content-Length", String.valueOf(jA2));
                        ((fe2) rrVarA.n).f("Transfer-Encoding");
                    } else {
                        rrVarA.g("Transfer-Encoding", "chunked");
                        ((fe2) rrVarA.n).f("Content-Length");
                    }
                }
                if (he2Var.a("Host") == null) {
                    rrVarA.g("Host", mz6.k(zh2Var, false));
                }
                if (he2Var.a("Connection") == null) {
                    rrVarA.g("Connection", "Keep-Alive");
                }
                if (he2Var.a("Accept-Encoding") == null && he2Var.a("Range") == null) {
                    rrVarA.g("Accept-Encoding", "gzip");
                    z6 = true;
                } else {
                    z6 = false;
                }
                sr8Var.getClass();
                zh2Var.getClass();
                if (he2Var.a("User-Agent") == null) {
                    rrVarA.g("User-Agent", "okhttp/5.5.0");
                }
                t45 t45Var4 = new t45(rrVarA);
                t55 t55VarB = c05Var.b(t45Var4);
                he2 he2Var2 = t55VarB.p;
                uh2.b(sr8Var, t45Var4.a, he2Var2);
                r55 r55VarB5 = t55VarB.b();
                r55VarB5.a = t45Var4;
                if (z6) {
                    String strA3 = he2Var2.a("Content-Encoding");
                    if (strA3 == null) {
                        strA3 = null;
                    }
                    if ("gzip".equalsIgnoreCase(strA3) && uh2.a(t55VarB)) {
                        hd2 hd2Var = new hd2(t55VarB.q.W());
                        fe2 fe2VarD = ki6.d(he2Var2);
                        fe2VarD.f("Content-Encoding");
                        fe2VarD.f("Content-Length");
                        r55VarB5.f = ki6.d(ki6.b(fe2VarD));
                        String strA4 = he2Var2.a("Content-Type");
                        if (strA4 == null) {
                            strA4 = null;
                        }
                        r55VarB5.g = new f05(strA4, -1L, new oz4(hd2Var));
                    }
                }
                return r55VarB5.a();
            case 3:
                return c(c05Var);
            default:
                t45 t45Var5 = c05Var.e;
                sz4 sz4Var2 = c05Var.a;
                List listU0 = lq1.k;
                t55 t55Var = null;
                int i3 = 0;
                t45 t45VarB = t45Var5;
                while (true) {
                    boolean z10 = true;
                    while (true) {
                        t45VarB.getClass();
                        if (sz4Var2.u != null) {
                            lw.r("Check failed.");
                            return null;
                        }
                        synchronized (sz4Var2) {
                            if (sz4Var2.w) {
                                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                            }
                            if (sz4Var2.v || sz4Var2.y || sz4Var2.x) {
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                        if (z10) {
                            r34 r34Var2 = sz4Var2.k;
                            List list2 = listU0;
                            p56 p56Var = r34Var2.F;
                            yo1 yo1Var = (yo1) c05Var.l.l;
                            int i4 = c05Var.g;
                            int i5 = c05Var.h;
                            int i6 = c05Var.f;
                            int i7 = r34Var2.B;
                            boolean z11 = c05Var.s;
                            boolean z12 = r34Var2.f;
                            zh2 zh2Var2 = t45VarB.a;
                            zh2Var2.getClass();
                            if (zh2Var2.f()) {
                                SSLSocketFactory sSLSocketFactory2 = c05Var.u;
                                HostnameVerifier hostnameVerifier2 = c05Var.o;
                                ym0Var = c05Var.k;
                                sSLSocketFactory = sSLSocketFactory2;
                                hostnameVerifier = hostnameVerifier2;
                            } else {
                                sSLSocketFactory = null;
                                hostnameVerifier = null;
                                ym0Var = null;
                            }
                            String str2 = zh2Var2.d;
                            int i8 = zh2Var2.e;
                            uj1 uj1Var = c05Var.n;
                            SocketFactory socketFactory = c05Var.t;
                            sr8 sr8Var2 = c05Var.q;
                            Proxy proxy = c05Var.p;
                            r34 r34Var3 = c05Var.a.k;
                            list = list2;
                            t45 t45Var6 = t45VarB;
                            g05 g05Var = new g05(p56Var, yo1Var, i4, i5, i6, i4, i7, z11, z12, new f6(str2, i8, uj1Var, socketFactory, sSLSocketFactory, hostnameVerifier, ym0Var, sr8Var2, proxy, r34Var3.t, r34Var3.s, c05Var.r), sz4Var2.k.E, sz4Var2, t45Var6);
                            t45VarB = t45Var6;
                            r34 r34Var4 = sz4Var2.k;
                            sz4Var2.r = r34Var4.f ? new ox1(g05Var, r34Var4.F) : new fr2(g05Var, (byte) 21);
                        } else {
                            list = listU0;
                        }
                        try {
                            if (sz4Var2.A) {
                                throw new IOException("Canceled");
                            }
                            try {
                            } catch (IOException e13) {
                                boolean zD = d(e13, sz4Var2, c05Var, t45VarB);
                                sz4Var2.n.getClass();
                                if (!zD) {
                                    byte[] bArr = kz6.a;
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        oh8.a(e13, (Exception) it.next());
                                    }
                                    throw e13;
                                }
                                listU0 = is0.U0(list, e13);
                                sz4Var2.f(true);
                                z10 = false;
                            }
                            break;
                        } catch (Throwable th) {
                            th = th;
                            z7 = true;
                        }
                        sz4Var2.f(z7);
                        throw th;
                    }
                    r55 r55VarB6 = c05Var.b(t45VarB).b();
                    r55VarB6.a = t45VarB;
                    r55VarB6.k = t55Var != null ? da8.a(t55Var) : null;
                    t55 t55VarA3 = r55VarB6.a();
                    t45VarB = b(t55VarA3, sz4Var2.u, c05Var);
                    try {
                        if (t45VarB == null) {
                            sz4Var2.n.getClass();
                            z8 = false;
                        } else {
                            w45 w45Var4 = t45VarB.d;
                            if (w45Var4 == null || !w45Var4.c()) {
                                kz6.c(t55VarA3.q);
                                int i9 = i3 + 1;
                                cv1 cv1Var = sz4Var2.n;
                                if (i9 > 20) {
                                    cv1Var.getClass();
                                    throw new ProtocolException("Too many follow-up requests: " + i9);
                                }
                                cv1Var.getClass();
                                sz4Var2.f(true);
                                t55Var = t55VarA3;
                                listU0 = list;
                                i3 = i9;
                            } else {
                                sz4Var2.n.getClass();
                                z8 = false;
                            }
                        }
                        sz4Var2.f(z8);
                        return t55VarA3;
                    } catch (Throwable th2) {
                        th = th2;
                        z7 = false;
                    }
                }
                break;
        }
    }
}
