package com.aibrowser.runtime;

import android.content.ClipData;
import android.content.ContentResolver;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Parcel;
import android.system.Os;
import android.util.Log;
import android.view.ContentInfo;
import android.widget.TextView;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sj3 implements co3, og0, e12, m01, a20, sp0, c24, t41 {
    public static final Object m = new Object();
    public static sj3 n;
    public final /* synthetic */ byte k;
    public Object l;

    public sj3(o62 o62Var, Executor executor, k40 k40Var) {
        this.k = (byte) 5;
        if (o62Var == null) {
            lw.n("FragmentActivity must not be null.");
            throw null;
        }
        if (executor == null) {
            lw.n("Executor must not be null.");
            throw null;
        }
        a72 a72Var = ((n62) o62Var.F.l).b0;
        ms6 ms6VarF = o62Var.f();
        ks6 ks6VarZ = hq2.z(o62Var);
        o31 o31VarY = hq2.y(o62Var);
        ks6VarZ.getClass();
        o31VarY.getClass();
        u51 u51Var = new u51(ms6VarF, ks6VarZ, o31VarY);
        gy2 gy2VarB = f35.a.b(q40.class);
        String strQ = gy2VarB.q();
        if (strQ == null) {
            lw.n("Local and anonymous classes can not be ViewModels");
            throw null;
        }
        q40 q40Var = (q40) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
        this.l = a72Var;
        q40Var.b = executor;
        q40Var.c = k40Var;
    }

    public static pt8 D(Callable callable) {
        l56 l56Var = new l56();
        ak7.a(1, new j4((byte) 12, callable, l56Var, false));
        return l56Var.a;
    }

    public static void F(StringTokenizer stringTokenizer) throws IOException {
        if (!stringTokenizer.hasMoreTokens()) {
            lw.u("CharMetrics is missing a semicolon after a command");
            return;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (";".equals(strNextToken)) {
            return;
        }
        lw.u(ps4.l("Error: Expected semicolon in stream actual='", strNextToken, "'"));
    }

    public static sj3 s() {
        sj3 sj3Var;
        synchronized (m) {
            try {
                sj3Var = n;
                if (sj3Var == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    sj3 sj3Var2 = new sj3(handlerThread.getLooper());
                    n = sj3Var2;
                    sj3Var = sj3Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sj3Var;
    }

    public static boolean u(int i) {
        return i == 32 || i == 9 || i == 13 || i == 10;
    }

    public String A() throws IOException {
        StringBuilder sb = new StringBuilder(24);
        BufferedInputStream bufferedInputStream = (BufferedInputStream) this.l;
        int i = bufferedInputStream.read();
        while (u(i)) {
            i = bufferedInputStream.read();
        }
        sb.append((char) i);
        for (int i2 = bufferedInputStream.read(); i2 != -1 && !u(i2); i2 = bufferedInputStream.read()) {
            sb.append((char) i2);
        }
        return sb.toString();
    }

    public void C() {
        fo0 fo0Var = (fo0) this.l;
        lf0 lf0Var = lf0.c;
        byte[] bArrArray = fo0Var.c.array();
        bArrArray.getClass();
        lf0Var.getClass();
        synchronized (lf0Var) {
            int i = lf0Var.b;
            if (bArrArray.length + i < fx.a) {
                lf0Var.b = i + (bArrArray.length / 2);
                lf0Var.a.addLast(bArrArray);
            }
        }
    }

    public void E(Runnable runnable, String str) {
        boolean zIsTerminated;
        boolean zIsTerminated2;
        Object obj = gq1.k;
        TimeUnit timeUnit = TimeUnit.DAYS;
        ul4 ul4Var = ul4.c;
        vm0 vm0Var = ul4Var.a;
        if (Boolean.FALSE.booleanValue()) {
            zt4 zt4Var = ul4Var.b;
            Thread threadCurrentThread = Thread.currentThread();
            long id = threadCurrentThread.getId();
            fd6 fd6VarB = zt4Var.o;
            fd6 fd6Var = zt4Var.p;
            if (fd6VarB == null || fd6VarB.n != id) {
                if (fd6Var == null || fd6Var.n != id) {
                    fd6VarB = zt4Var.b(id, Os.gettid(), threadCurrentThread.getName());
                    zt4Var.p = zt4Var.o;
                    zt4Var.o = fd6VarB;
                } else {
                    fd6VarB = fd6Var;
                }
            }
            fd6VarB.m.getClass();
            fd6VarB.m.getClass();
            l62 l62Var = (l62) this.l;
            l62Var.o.getClass();
            l62Var.i();
            int i = l62Var.H;
            if (i != 0) {
                Integer.toHexString(i);
            }
        }
        boolean z = false;
        try {
            runnable.run();
            if (obj instanceof AutoCloseable) {
                return;
            }
            if (!(obj instanceof ExecutorService)) {
                zu3.m();
                return;
            }
            ExecutorService executorService = (ExecutorService) obj;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated2 = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            while (!zIsTerminated2) {
                try {
                    zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        } catch (Throwable th) {
            try {
                str.concat(".exception");
                x78.b(ul4Var, th);
                throw null;
            } catch (Throwable th2) {
                if (obj instanceof AutoCloseable) {
                    throw th2;
                }
                if (!(obj instanceof ExecutorService)) {
                    zu3.m();
                    return;
                }
                ExecutorService executorService2 = (ExecutorService) obj;
                if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated = executorService2.isTerminated())) {
                    throw th2;
                }
                executorService2.shutdown();
                while (!zIsTerminated) {
                    try {
                        zIsTerminated = executorService2.awaitTermination(1L, timeUnit);
                    } catch (InterruptedException unused2) {
                        if (!z) {
                            executorService2.shutdownNow();
                            z = true;
                        }
                    }
                }
                if (!z) {
                    throw th2;
                }
                Thread.currentThread().interrupt();
                throw th2;
            }
        }
    }

    @Override // com.aibrowser.runtime.co3
    public boolean M(gn3 gn3Var) {
        l4 l4Var = (l4) this.l;
        if (gn3Var == l4Var.m) {
            return false;
        }
        mn3 mn3Var = ((z06) gn3Var).A;
        co3 co3Var = l4Var.o;
        if (co3Var != null) {
            return co3Var.M(gn3Var);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.c24
    public void O(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kz1 kz1Var = (kz1) this.l;
        Handler handler = kz1Var.y0;
        mc mcVar = kz1Var.z0;
        handler.removeCallbacks(mcVar);
        TextView textView = kz1Var.E0;
        if (textView != null) {
            textView.setText(charSequence);
        }
        handler.postDelayed(mcVar, 2000L);
    }

    @Override // com.aibrowser.runtime.co3
    public void a(gn3 gn3Var, boolean z) {
        if (gn3Var instanceof z06) {
            ((z06) gn3Var).z.k().c(false);
        }
        co3 co3Var = ((l4) this.l).o;
        if (co3Var != null) {
            co3Var.a(gn3Var, z);
        }
    }

    @Override // com.aibrowser.runtime.m01
    public ClipData b() {
        return ((ContentInfo) this.l).getClip();
    }

    @Override // com.aibrowser.runtime.a20
    public Object b0(kd1 kd1Var) {
        kd1Var.getClass();
        ArrayList arrayList = new ArrayList();
        while (kd1Var.c() != null) {
            arrayList.add(((hd1) this.l).e(kd1Var));
        }
        return arrayList;
    }

    @Override // com.aibrowser.runtime.sp0
    public rp0 c(aq0 aq0Var) {
        rp0 rp0VarC;
        aq0Var.getClass();
        le4 le4Var = (le4) this.l;
        c62 c62Var = aq0Var.a;
        c62Var.getClass();
        ArrayList<ie4> arrayList = new ArrayList();
        le4Var.b(c62Var, arrayList);
        for (ie4 ie4Var : arrayList) {
            if ((ie4Var instanceof oe0) && (rp0VarC = ((oe0) ie4Var).s.c(aq0Var)) != null) {
                return rp0VarC;
            }
        }
        return null;
    }

    @Override // com.aibrowser.runtime.m01
    public int d() {
        return ((ContentInfo) this.l).getSource();
    }

    @Override // com.aibrowser.runtime.m01
    public int f() {
        return ((ContentInfo) this.l).getFlags();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00bb -> B:50:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.aibrowser.runtime.e12
    public java.lang.Object f0(com.aibrowser.runtime.f12 r13, com.aibrowser.runtime.g11 r14) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.sj3.f0(com.aibrowser.runtime.f12, com.aibrowser.runtime.g11):java.lang.Object");
    }

    @Override // com.aibrowser.runtime.m01
    public ContentInfo g() {
        return (ContentInfo) this.l;
    }

    public sm0 h(oz5 oz5Var) throws IOException {
        tm0 tm0Var = (tm0) this.l;
        URL url = (URL) oz5Var.l;
        dq8.a("CctTransportBackend", "Making request to: %s", url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(40000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/2.3.3 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) oz5Var.n;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    fr2 fr2Var = tm0Var.a;
                    tz tzVar = (tz) oz5Var.m;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    zt2 zt2Var = (zt2) fr2Var.l;
                    ov2 ov2Var = new ov2(bufferedWriter, zt2Var.a, zt2Var.b, zt2Var.c, zt2Var.d);
                    ov2Var.e(tzVar);
                    ov2Var.g();
                    ov2Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("TransportRuntime.CctTransportBackend", "Status Code: " + responseCode);
                    Log.i("TransportRuntime.CctTransportBackend", "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    Log.i("TransportRuntime.CctTransportBackend", "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new sm0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new sm0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            sm0 sm0Var = new sm0(responseCode, null, c00.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return sm0Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream != null) {
                                try {
                                    gZIPInputStream.close();
                                } catch (Throwable unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        throw th2;
                    }
                } catch (Throwable th3) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable unused3) {
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th4;
            }
        } catch (er1 | IOException e) {
            Log.e("TransportRuntime.CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new sm0(400, null, 0L);
        } catch (ConnectException | UnknownHostException e2) {
            Log.e("TransportRuntime.CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new sm0(500, null, 0L);
        }
    }

    public void i(m40 m40Var) {
        a72 a72Var = (a72) this.l;
        if (a72Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        if (a72Var.N()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
            return;
        }
        a72 a72Var2 = (a72) this.l;
        h40 h40Var = (h40) a72Var2.D("com.aibrowser.runtime.h40");
        if (h40Var == null) {
            h40Var = new h40();
            e10 e10Var = new e10(a72Var2);
            e10Var.i(0, h40Var, "com.aibrowser.runtime.h40");
            e10Var.g(true, true);
            a72Var2.A(true);
            Iterator it = a72Var2.f().iterator();
            while (it.hasNext()) {
                ((lb1) it.next()).e();
            }
        }
        if (h40Var.i() == null) {
            Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
            return;
        }
        q40 q40Var = h40Var.j0;
        q40Var.d = m40Var;
        int i = m40Var.a;
        if (i == 0) {
            i = 255;
        }
        if (Build.VERSION.SDK_INT >= 30 || i != 15) {
            q40Var.e = null;
        } else {
            q40Var.e = ee8.a();
        }
        q40 q40Var2 = h40Var.j0;
        q40Var2.getClass();
        if (q40Var2.l) {
            h40Var.i0.postDelayed(new g40(h40Var), 600L);
        } else {
            h40Var.i0();
        }
    }

    public void j() {
        a72 a72Var = (a72) this.l;
        if (a72Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        h40 h40Var = (h40) a72Var.D("com.aibrowser.runtime.h40");
        if (h40Var == null) {
            Log.e("BiometricPromptCompat", "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            h40Var.d0(3);
        }
    }

    @Override // com.aibrowser.runtime.a20
    public void k(ld1 ld1Var, Object obj) {
        List list = (List) obj;
        ld1Var.getClass();
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((hd1) this.l).c(ld1Var, it.next());
        }
    }

    @Override // com.aibrowser.runtime.t41
    public Iterable l(Object obj) {
        cw2 cw2Var = (cw2) this.l;
        Collection collectionD = ((uq3) obj).m().d();
        collectionD.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            pq0 pq0VarA = ((s43) it.next()).o0().A();
            uq3 uq3VarA = null;
            pq0 pq0VarS0 = pq0VarA != null ? pq0VarA.s0() : null;
            uq3 uq3Var = pq0VarS0 instanceof uq3 ? (uq3) pq0VarS0 : null;
            if (uq3Var != null && (uq3VarA = cw2Var.a(uq3Var)) == null) {
                uq3VarA = uq3Var;
            }
            if (uq3VarA != null) {
                arrayList.add(uq3VarA);
            }
        }
        return arrayList;
    }

    public void m(byte b) {
        ((Parcel) this.l).writeByte(b);
    }

    public void n(float f) {
        ((Parcel) this.l).writeFloat(f);
    }

    public void o(long j) {
        long jB = qc6.b(j);
        byte b = 0;
        if (!rc6.a(jB, 0L)) {
            if (rc6.a(jB, 4294967296L)) {
                b = 1;
            } else if (rc6.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        m(b);
        if (rc6.a(qc6.b(j), 0L)) {
            return;
        }
        n(qc6.c(j));
    }

    public void p(int i, int i2, int i3) throws IOException {
        zf0 zf0Var = (zf0) this.l;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = i - 1;
            boolean z = ((i2 >> (i5 - i4)) & 1) == 1;
            zf0 zf0Var2 = z ? zf0Var.b : zf0Var.a;
            if (zf0Var2 == null) {
                zf0Var2 = new zf0();
                if (i4 == i5) {
                    zf0Var2.c = i3;
                    zf0Var2.e = true;
                }
                if (i2 == 0) {
                    zf0Var2.d = true;
                }
                if (z) {
                    zf0Var.b = zf0Var2;
                } else {
                    zf0Var.a = zf0Var2;
                }
            } else if (zf0Var2.e) {
                lw.u("node is leaf, no other following");
                return;
            }
            zf0Var = zf0Var2;
        }
    }

    public void q(int i, zf0 zf0Var) throws IOException {
        zf0 zf0Var2 = (zf0) this.l;
        int i2 = 0;
        while (i2 < 12) {
            boolean z = ((i >> (11 - i2)) & 1) == 1;
            zf0 zf0Var3 = z ? zf0Var2.b : zf0Var2.a;
            if (zf0Var3 == null) {
                zf0Var3 = i2 == 11 ? zf0Var : new zf0();
                if (i == 0) {
                    zf0Var3.d = true;
                }
                if (z) {
                    zf0Var2.b = zf0Var3;
                } else {
                    zf0Var2.a = zf0Var3;
                }
            } else if (zf0Var3.e) {
                lw.u("node is leaf, no other following");
                return;
            }
            zf0Var2 = zf0Var3;
            i2++;
        }
    }

    public void r(ng3 ng3Var, ft6 ft6Var) {
        ng3Var.getClass();
        ft6Var.getClass();
        if (ng3Var != ng3.l && ng3Var != ng3.m) {
            zu3.o("invalid load type for reset: ", ng3Var);
            return;
        }
        o oVar = (o) this.l;
        synchronized (((ce5) oVar.o)) {
            try {
                te2 te2Var = (te2) oVar.l;
                te2 te2Var2 = (te2) oVar.m;
                if (ng3Var == ng3.l) {
                    te2Var.a(ft6Var);
                } else {
                    te2Var2.a(ft6Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Typeface t() {
        return (Typeface) this.l;
    }

    public String toString() {
        switch (this.k) {
            case lo8.c /* 12 */:
                return "ContentInfoCompat{" + ((ContentInfo) this.l) + "}";
            case 24:
                return String.format("FeatureTable[lookupListIndiciesCount=%d]", Integer.valueOf(((int[]) this.l).length));
            default:
                return super.toString();
        }
    }

    public r42 v() throws IOException {
        r42 r42Var = new r42();
        String strA = A();
        if (!"StartFontMetrics".equals(strA)) {
            lw.u(ps4.l("Error: The AFM file should start with StartFontMetrics and not '", strA, "'"));
            return null;
        }
        w();
        boolean z = false;
        while (true) {
            String strA2 = A();
            if ("EndFontMetrics".equals(strA2)) {
                break;
            }
            if ("FontName".equals(strA2)) {
                r42Var.a = z();
            } else if ("FullName".equals(strA2)) {
                z();
            } else if ("FamilyName".equals(strA2)) {
                r42Var.b = z();
            } else if ("Weight".equals(strA2)) {
                z();
            } else if ("FontBBox".equals(strA2)) {
                y60 y60Var = new y60();
                y60Var.a = w();
                y60Var.b = w();
                y60Var.c = w();
                y60Var.d = w();
                r42Var.c = y60Var;
            } else if ("Version".equals(strA2)) {
                z();
            } else if ("Notice".equals(strA2)) {
                z();
            } else if ("EncodingScheme".equals(strA2)) {
                r42Var.d = z();
            } else if ("MappingScheme".equals(strA2)) {
                y();
            } else if ("EscChar".equals(strA2)) {
                y();
            } else if ("CharacterSet".equals(strA2)) {
                r42Var.e = z();
            } else if ("Characters".equals(strA2)) {
                y();
            } else if ("IsBaseFont".equals(strA2)) {
                Boolean.parseBoolean(A());
            } else if ("VVector".equals(strA2)) {
                w();
                w();
            } else if ("IsFixedV".equals(strA2)) {
                Boolean.parseBoolean(A());
            } else if ("CapHeight".equals(strA2)) {
                r42Var.f = w();
            } else if ("XHeight".equals(strA2)) {
                r42Var.g = w();
            } else if ("Ascender".equals(strA2)) {
                r42Var.h = w();
            } else if ("Descender".equals(strA2)) {
                r42Var.i = w();
            } else if ("StdHW".equals(strA2)) {
                w();
            } else if ("StdVW".equals(strA2)) {
                w();
            } else if ("Comment".equals(strA2)) {
                r42Var.j.add(z());
            } else if ("UnderlinePosition".equals(strA2)) {
                w();
            } else if ("UnderlineThickness".equals(strA2)) {
                w();
            } else if ("ItalicAngle".equals(strA2)) {
                r42Var.k = w();
            } else if ("CharWidth".equals(strA2)) {
                w();
                w();
            } else if (!"IsFixedPitch".equals(strA2)) {
                if (!"StartCharMetrics".equals(strA2)) {
                    if (z) {
                        break;
                    }
                    lw.u(ps4.l("Unknown AFM key '", strA2, "'"));
                    return null;
                }
                int iY = y();
                ArrayList<zn0> arrayList = new ArrayList(iY);
                for (int i = 0; i < iY; i++) {
                    zn0 zn0Var = new zn0();
                    zn0Var.d = new ArrayList();
                    StringTokenizer stringTokenizer = new StringTokenizer(z());
                    while (stringTokenizer.hasMoreTokens()) {
                        try {
                            String strNextToken = stringTokenizer.nextToken();
                            if (strNextToken.equals("C")) {
                                zn0Var.a = Integer.parseInt(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("CH")) {
                                zn0Var.a = Integer.parseInt(stringTokenizer.nextToken(), 16);
                                F(stringTokenizer);
                            } else if (strNextToken.equals("WX")) {
                                zn0Var.b = Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W0X")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W1X")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("WY")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W0Y")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W1Y")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W0")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("W1")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("VV")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else if (strNextToken.equals("N")) {
                                zn0Var.c = stringTokenizer.nextToken();
                                F(stringTokenizer);
                            } else if (strNextToken.equals("B")) {
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                Float.parseFloat(stringTokenizer.nextToken());
                                F(stringTokenizer);
                            } else {
                                if (!strNextToken.equals(hy5.u)) {
                                    throw new IOException("Unknown CharMetrics command '" + strNextToken + "'");
                                }
                                zs8 zs8Var = new zs8((byte) 25);
                                stringTokenizer.nextToken();
                                stringTokenizer.nextToken();
                                zn0Var.d.add(zs8Var);
                                F(stringTokenizer);
                            }
                        } catch (NumberFormatException e) {
                            zu3.w("Error: Corrupt AFM document:", e);
                            return null;
                        }
                    }
                    arrayList.add(zn0Var);
                }
                String strA3 = A();
                if (!strA3.equals("EndCharMetrics")) {
                    lw.u(ps4.l("Error: Expected 'EndCharMetrics' actual '", strA3, "'"));
                    return null;
                }
                r42Var.l = arrayList;
                r42Var.m = new HashMap(r42Var.l.size());
                for (zn0 zn0Var2 : arrayList) {
                    r42Var.m.put(zn0Var2.c, zn0Var2);
                }
                z = true;
            } else {
                Boolean.parseBoolean(A());
            }
        }
        return r42Var;
    }

    public float w() {
        return Float.parseFloat(A());
    }

    public int y() throws IOException {
        try {
            return Integer.parseInt(A());
        } catch (NumberFormatException e) {
            zu3.w("Error parsing AFM document:", e);
            return 0;
        }
    }

    public String z() throws IOException {
        StringBuilder sb = new StringBuilder(60);
        BufferedInputStream bufferedInputStream = (BufferedInputStream) this.l;
        int i = bufferedInputStream.read();
        while (u(i)) {
            i = bufferedInputStream.read();
        }
        sb.append((char) i);
        for (int i2 = bufferedInputStream.read(); i2 != -1 && i2 != 13 && i2 != 10; i2 = bufferedInputStream.read()) {
            sb.append((char) i2);
        }
        return sb.toString();
    }

    public /* synthetic */ sj3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public sj3(Looper looper) {
        this.k = (byte) 0;
        z07 z07Var = new z07(looper);
        Looper.getMainLooper();
        this.l = z07Var;
    }

    public sj3(r9 r9Var, q9 q9Var, dd2 dd2Var) {
        this.k = (byte) 15;
        r9Var.getClass();
        this.l = r9Var;
    }

    public sj3(ContentResolver contentResolver) {
        this.k = (byte) 3;
        contentResolver.getClass();
        this.l = contentResolver;
    }

    public sj3(ByteArrayInputStream byteArrayInputStream) {
        this.k = (byte) 27;
        this.l = new fo0(byteArrayInputStream, ho0.a);
    }

    public sj3(ContentInfo contentInfo) {
        this.k = (byte) 12;
        contentInfo.getClass();
        this.l = de.h(contentInfo);
    }

    public sj3(byte b) {
        this.k = b;
        switch (b) {
            case 11:
                TimeUnit.MINUTES.getClass();
                p56 p56Var = p56.l;
                p56Var.getClass();
                this.l = new yo1(p56Var);
                break;
            case 13:
                this.l = new HashSet();
                break;
            case 22:
                this.l = new ConcurrentHashMap();
                break;
            case 25:
                this.l = new o(this);
                break;
            default:
                this.l = new zf0();
                break;
        }
    }

    public /* synthetic */ sj3(byte b, boolean z) {
        this.k = b;
    }
}
