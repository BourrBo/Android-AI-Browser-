package com.aibrowser.runtime;

import android.database.sqlite.SQLiteDatabase;
import android.view.MenuItem;
import android.webkit.WebView;
import android.widget.Magnifier;
import androidx.appcompat.widget.Toolbar;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fr2 implements qw5, v44, sx, m11, ue2, k33, nv1, en3, n36, vu6 {
    public final /* synthetic */ byte k;
    public Object l;

    public fr2(byte b) {
        this.k = b;
        switch (b) {
            case 28:
                this.l = new pt();
                break;
            default:
                this.l = new LinkedHashSet();
                break;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static java.util.ArrayList A(com.aibrowser.runtime.fr2 r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 924
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fr2.A(com.aibrowser.runtime.fr2, java.lang.String):java.util.ArrayList");
    }

    public static jk1 E(gk1 gk1Var) {
        Object a65Var;
        long j = gk1Var.a;
        String str = gk1Var.b;
        String str2 = gk1Var.c;
        String str3 = gk1Var.d;
        try {
            a65Var = lk1.valueOf(gk1Var.e);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = lk1.o;
        }
        return new jk1(j, str, str2, str3, (lk1) a65Var, gk1Var.f, gk1Var.g, gk1Var.h, gk1Var.i, gk1Var.j, gk1Var.k);
    }

    public static void q(p56 p56Var) {
        p56Var.getClass();
        p56Var.notify();
    }

    public static void r(p56 p56Var, long j) throws InterruptedException {
        TimeZone timeZone = mz6.a;
        if (j > 0) {
            long j2 = j / 1000000;
            long j3 = j - (1000000 * j2);
            if (j2 > 0 || j > 0) {
                p56Var.wait(j2, (int) j3);
            }
        }
    }

    public static long z() {
        return System.nanoTime();
    }

    public void B() {
        pt ptVar = (pt) this.l;
        uq6 uq6Var = (uq6) ptVar.b;
        i51[] i51VarArr = uq6Var.d;
        ix.E0(0, i51VarArr.length, null, i51VarArr);
        uq6Var.e = 0;
        uq6 uq6Var2 = (uq6) ptVar.c;
        i51[] i51VarArr2 = uq6Var2.d;
        ix.E0(0, i51VarArr2.length, null, i51VarArr2);
        uq6Var2.e = 0;
        ptVar.a = 0L;
    }

    public uq3 C(a25 a25Var) {
        s83 s83Var;
        c62 c62VarC = a25Var.c();
        Class<?> declaringClass = a25Var.a.getDeclaringClass();
        a25 a25Var2 = declaringClass != null ? new a25(declaringClass) : null;
        if (a25Var2 != null) {
            uq3 uq3VarC = C(a25Var2);
            um3 um3VarQ0 = uq3VarC != null ? uq3VarC.q0() : null;
            pq0 pq0VarB = um3VarQ0 != null ? um3VarQ0.b(a25Var.e(), ez3.r) : null;
            if (pq0VarB instanceof uq3) {
                return (uq3) pq0VarB;
            }
        } else if (c62VarC != null && (s83Var = (s83) is0.F0(qp2.V(((t83) this.l).c(c62VarC.b())))) != null) {
            y83 y83Var = s83Var.t.d;
            y83Var.getClass();
            return y83Var.v(a25Var.e(), a25Var);
        }
        return null;
    }

    public ArrayList D(int i) {
        ArrayList arrayList = new ArrayList();
        d83 d83Var = (d83) this.l;
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            u73 u73Var = d83Var.b ? d83Var.c : (u73) d83Var.e.getValue();
            if (u73Var != null) {
                k15 k15Var = new k15();
                k15Var.k = 1;
                List list = (List) u73Var.k.A(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    gh4 gh4Var = (gh4) list.get(i2);
                    ka3 ka3Var = d83Var.o;
                    int iIntValue = ((Number) gh4Var.k).intValue();
                    long j = ((tz0) gh4Var.l).a;
                    gm2 gm2Var = d83.w;
                    k15Var = k15Var;
                    arrayList.add(ka3Var.a(iIntValue, j, false, new wb0((ArrayList) null, k15Var, list, i, u73Var)));
                }
            }
            return arrayList;
        } finally {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        }
    }

    @Override // com.aibrowser.runtime.en3
    public boolean F(gn3 gn3Var, MenuItem menuItem) {
        return false;
    }

    public Object G(jk1 jk1Var, df dfVar) {
        fk1 fk1Var = (fk1) this.l;
        Object objC = le8.c(dfVar, new v(fk1Var, new gk1(jk1Var.a, jk1Var.b, jk1Var.c, jk1Var.d, jk1Var.e.name(), jk1Var.f, jk1Var.g, jk1Var.h, jk1Var.i, jk1Var.j, jk1Var.k), (byte) 29), fk1Var.a, false, true);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objC != e31Var) {
            objC = nm6Var;
        }
        return objC == e31Var ? objC : nm6Var;
    }

    @Override // com.aibrowser.runtime.nv1
    public tz4 a() throws Throwable {
        IOException iOException = null;
        while (!((g05) this.l).l.A) {
            try {
                ha5 ha5VarB = ((g05) this.l).b();
                if (!ha5VarB.c()) {
                    ga5 ga5VarE = ha5VarB.e();
                    if (ga5VarE.b == null && ga5VarE.c == null) {
                        ga5VarE = ha5VarB.g();
                    }
                    ha5 ha5Var = ga5VarE.b;
                    Throwable th = ga5VarE.c;
                    if (th != null) {
                        throw th;
                    }
                    if (ha5Var != null) {
                        ((g05) this.l).q.addFirst(ha5Var);
                    }
                }
                return ha5VarB.b();
            } catch (IOException e) {
                if (iOException == null) {
                    iOException = e;
                } else {
                    oh8.a(iOException, e);
                }
                if (e instanceof jo1) {
                    throw iOException;
                }
                if (!((g05) this.l).a(null)) {
                    throw iOException;
                }
            }
        }
        lw.u("Canceled");
        return null;
    }

    @Override // com.aibrowser.runtime.nv1
    public g05 c() {
        return (g05) this.l;
    }

    @Override // com.aibrowser.runtime.n36
    public Object c0() {
        za5 za5Var = (za5) this.l;
        long jA = za5Var.l.a() - za5Var.n.d;
        SQLiteDatabase sQLiteDatabaseA = za5Var.a();
        sQLiteDatabaseA.beginTransaction();
        try {
            int iDelete = sQLiteDatabaseA.delete("events", "timestamp_ms < ?", new String[]{String.valueOf(jA)});
            sQLiteDatabaseA.setTransactionSuccessful();
            return Integer.valueOf(iDelete);
        } finally {
            sQLiteDatabaseA.endTransaction();
        }
    }

    @Override // com.aibrowser.runtime.vu6
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) x60.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.l).createWebView(webView));
    }

    @Override // com.aibrowser.runtime.ue2
    public void d(ft6 ft6Var) {
        sj3 sj3Var = ((bg4) this.l).f;
        sj3Var.getClass();
        o oVar = (o) sj3Var.l;
        dt6 dt6Var = ft6Var instanceof dt6 ? (dt6) ft6Var : null;
        ik3 ik3Var = new ik3(ft6Var, (byte) 21);
        synchronized (((ce5) oVar.o)) {
            if (dt6Var != null) {
                try {
                    oVar.n = dt6Var;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ik3Var.invoke((te2) oVar.l, (te2) oVar.m);
        }
    }

    @Override // com.aibrowser.runtime.m11
    public Object e(Object obj) {
        return Optional.ofNullable(((m11) this.l).e((v55) obj));
    }

    @Override // com.aibrowser.runtime.k33
    public k33 f(aq0 aq0Var, cv3 cv3Var) {
        return null;
    }

    @Override // com.aibrowser.runtime.v44
    public /* synthetic */ void g(Object obj) {
        ((kp3) this.l).A(obj);
    }

    @Override // com.aibrowser.runtime.vu6
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) x60.a(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.l).getProfileStore());
    }

    @Override // com.aibrowser.runtime.vu6
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) x60.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.l).getStatics());
    }

    @Override // com.aibrowser.runtime.vu6
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) x60.a(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.l).getWebkitToCompatConverter());
    }

    @Override // com.aibrowser.runtime.k33
    public void h(cv3 cv3Var, Object obj) {
        dz4 dz4Var = (dz4) this.l;
        String strB = cv3Var.b();
        if ("k".equals(strB)) {
            if (obj instanceof Integer) {
                z23.l.getClass();
                z23 z23Var = (z23) z23.m.get((Integer) obj);
                if (z23Var == null) {
                    z23Var = z23.UNKNOWN;
                }
                dz4Var.q = z23Var;
                return;
            }
            return;
        }
        if ("mv".equals(strB)) {
            if (obj instanceof int[]) {
                dz4Var.k = (int[]) obj;
            }
        } else {
            if ("xs".equals(strB)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    dz4Var.l = str;
                    return;
                }
                return;
            }
            if (!"xi".equals(strB)) {
                "pn".equals(strB);
            } else if (obj instanceof Integer) {
                dz4Var.m = ((Integer) obj).intValue();
            }
        }
    }

    @Override // com.aibrowser.runtime.en3
    public void i(gn3 gn3Var) {
        Toolbar toolbar = (Toolbar) this.l;
        l4 l4Var = toolbar.k.D;
        if (l4Var == null || !l4Var.j()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.Q.n).iterator();
            while (it.hasNext()) {
                ((t62) it.next()).a.u();
            }
        }
    }

    @Override // com.aibrowser.runtime.vu6
    public String[] j() {
        return ((WebViewProviderFactoryBoundaryInterface) this.l).getSupportedFeatures();
    }

    @Override // com.aibrowser.runtime.k33
    public l33 l(cv3 cv3Var) {
        String strB = cv3Var.b();
        if ("d1".equals(strB)) {
            return new bz4(this, (byte) 0);
        }
        if ("d2".equals(strB)) {
            return new bz4(this, (byte) 1);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.sx
    public Object o(Object obj, Object obj2) {
        String str = (String) obj2;
        str.getClass();
        jv3 jv3Var = (jv3) this.l;
        hn6 hn6Var = jv3Var.a;
        pu4 pu4Var = hn6Var.a;
        List list = jv3Var.b;
        Integer num = (Integer) pu4Var.o(obj, Integer.valueOf(list.indexOf(str) + (hn6Var.b ? 1 : 0)));
        if (num != null) {
            return (String) list.get(num.intValue() - (hn6Var.b ? 1 : 0));
        }
        return null;
    }

    public long p(long j) {
        pt ptVar = (pt) this.l;
        if (sq6.d(j) <= 0.0f || sq6.e(j) <= 0.0f) {
            rl2.b("maximumVelocity should be a positive value. You specified=".concat(sq6.i(j)));
        }
        return za8.a(((uq6) ptVar.b).c(sq6.d(j)), ((uq6) ptVar.c).c(sq6.e(j)));
    }

    public void s(p56 p56Var, mc mcVar) {
        ((ThreadPoolExecutor) this.l).execute(mcVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object t(long j, h11 h11Var) {
        z75 z75Var;
        if (h11Var instanceof z75) {
            z75Var = (z75) h11Var;
            int i = z75Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                z75Var.m = i - Integer.MIN_VALUE;
            } else {
                z75Var = new z75(this, h11Var);
            }
        } else {
            z75Var = new z75(this, h11Var);
        }
        Object objC = z75Var.k;
        int i2 = z75Var.m;
        if (i2 == 0) {
            et2.M(objC);
            fk1 fk1Var = (fk1) this.l;
            z75Var.m = 1;
            objC = le8.c(z75Var, new te(j, (byte) 4), fk1Var.a, true, false);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objC);
        }
        gk1 gk1Var = (gk1) objC;
        if (gk1Var != null) {
            return E(gk1Var);
        }
        return null;
    }

    public String toString() {
        switch (this.k) {
            case 4:
                StringBuilder sb = new StringBuilder();
                s83 s83Var = (s83) this.l;
                sb.append(s83Var);
                sb.append(": ");
                sb.append(((Map) c48.a(s83Var.s, s83.w[0])).keySet());
                return sb.toString();
            case 11:
                StringBuilder sb2 = new StringBuilder("{ FamilyKind = ");
                byte[] bArr = (byte[]) this.l;
                sb2.append((int) bArr[0]);
                sb2.append(", SerifStyle = ");
                sb2.append((int) bArr[1]);
                sb2.append(", Weight = ");
                sb2.append((int) bArr[2]);
                sb2.append(", Proportion = ");
                sb2.append((int) bArr[3]);
                sb2.append(", Contrast = ");
                sb2.append((int) bArr[4]);
                sb2.append(", StrokeVariation = ");
                sb2.append((int) bArr[5]);
                sb2.append(", ArmStyle = ");
                sb2.append((int) bArr[6]);
                sb2.append(", Letterform = ");
                sb2.append((int) bArr[7]);
                sb2.append(", Midline = ");
                sb2.append((int) bArr[8]);
                sb2.append(", XHeight = ");
                return gt2.k(sb2, bArr[9], "}");
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Serializable u(String str, h11 h11Var) {
        o85 o85Var;
        if (h11Var instanceof o85) {
            o85Var = (o85) h11Var;
            int i = o85Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                o85Var.m = i - Integer.MIN_VALUE;
            } else {
                o85Var = new o85(this, h11Var);
            }
        } else {
            o85Var = new o85(this, h11Var);
        }
        Object objC = o85Var.k;
        int i2 = o85Var.m;
        if (i2 == 0) {
            et2.M(objC);
            cj4 cj4Var = (cj4) this.l;
            o85Var.m = 1;
            objC = le8.c(o85Var, new h30(str, (byte) 13), cj4Var.a, true, false);
            e31 e31Var = e31.k;
            if (objC == e31Var) {
                return e31Var;
            }
        } else {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(objC);
        }
        Iterable<dj4> iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(js0.p0(iterable, 10));
        for (dj4 dj4Var : iterable) {
            long j = dj4Var.a;
            String str2 = dj4Var.b;
            String str3 = dj4Var.c;
            byte[] bArr = dj4Var.d;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            byte[] bArr2 = dj4Var.e;
            arrayList.add(new sr1(j, str2, str3, bArrCopyOf, Arrays.copyOf(bArr2, bArr2.length), dj4Var.f, dj4Var.g));
        }
        return arrayList;
    }

    public fr2 v(String str) {
        Class<?> cls;
        x25 x25VarA;
        ClassLoader classLoader = (ClassLoader) this.l;
        str.getClass();
        try {
            cls = Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null || (x25VarA = dn7.a(cls)) == null) {
            return null;
        }
        return new fr2(x25VarA, (byte) 3);
    }

    public long w() {
        Magnifier magnifier = (Magnifier) this.l;
        return (((long) magnifier.getWidth()) << 32) | (((long) magnifier.getHeight()) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0193, code lost:
    
        if (com.aibrowser.runtime.m03.a(com.aibrowser.runtime.no8.a(r14.getKeyCode()), com.aibrowser.runtime.m03.o) != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x029f, code lost:
    
        if (com.aibrowser.runtime.m03.a(r13, com.aibrowser.runtime.m03.N) == false) goto L268;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.aibrowser.runtime.n03 x(android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.fr2.x(android.view.KeyEvent):com.aibrowser.runtime.n03");
    }

    public bm3 y(xp2 xp2Var, pa1 pa1Var, long j) {
        return ((z53) this.l).e(xp2Var, pa1Var, j);
    }

    public /* synthetic */ fr2(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public /* synthetic */ fr2(byte b, boolean z) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k33
    public void b() {
    }

    public fr2(g42 g42Var, cm3 cm3Var, p53 p53Var) {
        this.k = (byte) 24;
        this.l = new os5((byte) 2);
    }

    public fr2(lz6 lz6Var) {
        this.k = (byte) 23;
        this.l = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), lz6Var);
    }

    @Override // com.aibrowser.runtime.k33
    public void k(cv3 cv3Var, dq0 dq0Var) {
    }

    @Override // com.aibrowser.runtime.k33
    public void n(cv3 cv3Var, aq0 aq0Var, cv3 cv3Var2) {
    }
}
