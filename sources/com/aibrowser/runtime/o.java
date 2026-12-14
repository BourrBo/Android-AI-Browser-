package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.security.identity.IdentityCredential;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements m33, k33, l33, fw5, sp0 {
    public final /* synthetic */ byte k;
    public Object l;
    public Object m;
    public Object n;
    public Object o;

    public o(hg1 hg1Var) {
        this.k = (byte) 8;
        this.o = hg1Var;
        List list = hg1Var.o.D;
        list.getClass();
        int iT = il3.T(js0.p0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT < 16 ? 16 : iT);
        for (Object obj : list) {
            linkedHashMap.put(or8.b(hg1Var.v.b, ((uv4) obj).n), obj);
        }
        this.l = linkedHashMap;
        hg1 hg1Var2 = (hg1) this.o;
        this.m = hg1Var2.v.a.a.c(new a2(this, hg1Var2, (byte) 5));
        ci3 ci3Var = ((hg1) this.o).v.a.a;
        d2 d2Var = new d2(this, (byte) 16);
        ci3Var.getClass();
        this.n = new ai3(ci3Var, d2Var);
    }

    public static void G(o oVar, pz4 pz4Var, sz4 sz4Var, pz4 pz4Var2, int i) {
        ri1 ri1Var;
        if ((i & 1) != 0) {
            pz4Var = null;
        }
        if ((i & 2) != 0) {
            sz4Var = null;
        }
        if ((i & 4) != 0) {
            pz4Var2 = null;
        }
        oVar.getClass();
        TimeZone timeZone = mz6.a;
        boolean zIsShutdown = oVar.s().isShutdown();
        synchronized (oVar) {
            if (sz4Var != null) {
                try {
                    if (!((ArrayDeque) oVar.o).remove(sz4Var)) {
                        throw new IllegalStateException("Call wasn't in-flight!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (pz4Var2 != null) {
                pz4Var2.l.decrementAndGet();
                if (!((ArrayDeque) oVar.n).remove(pz4Var2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (pz4Var != null) {
                ((ArrayDeque) oVar.m).add(pz4Var);
                pz4Var.m.getClass();
                pz4 pz4VarU = oVar.u(pz4Var.m.l.a.d);
                if (pz4VarU != null) {
                    pz4Var.l = pz4VarU.l;
                }
            }
            if ((sz4Var != null || pz4Var2 != null) && (zIsShutdown || ((ArrayDeque) oVar.n).isEmpty())) {
                ((ArrayDeque) oVar.o).isEmpty();
            }
            if (zIsShutdown) {
                List listJ1 = is0.j1((ArrayDeque) oVar.m);
                ((ArrayDeque) oVar.m).clear();
                ri1Var = new ri1(listJ1);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayDeque) oVar.m).iterator();
                it.getClass();
                while (it.hasNext()) {
                    pz4 pz4Var3 = (pz4) it.next();
                    if (((ArrayDeque) oVar.n).size() >= 64) {
                        break;
                    }
                    if (pz4Var3.l.get() < 5) {
                        it.remove();
                        pz4Var3.l.incrementAndGet();
                        arrayList.add(pz4Var3);
                        ((ArrayDeque) oVar.n).add(pz4Var3);
                    }
                }
                ri1Var = new ri1(arrayList);
            }
        }
        int size = ri1Var.a.size();
        boolean z = true;
        for (int i2 = 0; i2 < size; i2++) {
            pz4 pz4Var4 = (pz4) ri1Var.a.get(i2);
            if (pz4Var4 == pz4Var) {
                z = false;
            } else {
                cv1 cv1Var = pz4Var4.m.n;
                sz4 sz4Var2 = pz4Var4.m;
                cv1Var.getClass();
                sz4Var2.getClass();
            }
            if (zIsShutdown) {
                pz4Var4.getClass();
                InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                interruptedIOException.initCause(null);
                pz4Var4.m.i(interruptedIOException);
                pz4Var4.k.c(interruptedIOException);
            } else {
                ExecutorService executorServiceS = oVar.s();
                pz4Var4.getClass();
                sz4 sz4Var3 = pz4Var4.m;
                sz4Var3.k.a.getClass();
                try {
                    try {
                        executorServiceS.execute(pz4Var4);
                    } catch (RejectedExecutionException e) {
                        InterruptedIOException interruptedIOException2 = new InterruptedIOException("executor rejected");
                        interruptedIOException2.initCause(e);
                        pz4Var4.m.i(interruptedIOException2);
                        pz4Var4.k.c(interruptedIOException2);
                        o oVar2 = sz4Var3.k.a;
                        oVar2.getClass();
                        G(oVar2, null, null, pz4Var4, 3);
                    }
                } catch (Throwable th2) {
                    o oVar3 = sz4Var3.k.a;
                    oVar3.getClass();
                    G(oVar3, null, null, pz4Var4, 3);
                    throw th2;
                }
            }
        }
        if (!z || pz4Var == null) {
            return;
        }
        cv1 cv1Var2 = pz4Var.m.n;
        sz4 sz4Var4 = pz4Var.m;
        cv1Var2.getClass();
        sz4Var4.getClass();
    }

    public boolean A(vg1 vg1Var) {
        if (((vg1) this.m).equals(vg1Var)) {
            return true;
        }
        o oVar = (o) this.l;
        return oVar != null ? oVar.A(vg1Var) : false;
    }

    public void B(String str) {
        vx5 vx5Var = (vx5) this.o;
        if (vx5Var != null) {
            vx5Var.a(null);
        }
        if (str == null || str.equals("about:blank")) {
            ((xy5) this.n).j(null, Boolean.FALSE);
        } else {
            this.o = qp2.U((nr0) this.l, null, null, new w(this, str, null, (byte) 16), 3);
        }
    }

    public boolean C(p4 p4Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.l).onActionItemClicked(v(p4Var), new qn3((Context) this.n, (e26) menuItem));
    }

    public void D() {
        hp4 hp4Var = (hp4) this.o;
        if (((gp4) this.m) == gp4.l) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
            motionEventObtain.setSource(0);
            ((yj) hp4Var.a()).A(motionEventObtain);
            motionEventObtain.recycle();
            this.m = gp4.k;
            hp4Var.m = false;
            this.n = null;
        }
    }

    public boolean E(p4 p4Var, gn3 gn3Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.l;
        z16 z16VarV = v(p4Var);
        tr5 tr5Var = (tr5) this.o;
        Menu go3Var = (Menu) tr5Var.get(gn3Var);
        if (go3Var == null) {
            go3Var = new go3((Context) this.n, gn3Var);
            tr5Var.put(gn3Var, go3Var);
        }
        return callback.onCreateActionMode(z16VarV, go3Var);
    }

    public void F(to4 to4Var, uo4 uo4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        hp4 hp4Var = (hp4) this.o;
        List list = to4Var.a;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            }
            ap4 ap4Var = (ap4) list.get(i);
            if (qu2.l(ap4Var) || qu2.n(ap4Var)) {
                z = false;
                break;
            }
            i++;
        }
        if (!z) {
            z2 = false;
            break;
        }
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = true;
                break;
            } else {
                if (((ap4) list.get(i2)).c()) {
                    z2 = false;
                    break;
                }
                i2++;
            }
        }
        if (hp4Var.m) {
            z3 = true;
            break;
        }
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                if (!z2) {
                    z3 = false;
                    break;
                }
                break;
            } else {
                ap4 ap4Var2 = (ap4) list.get(i3);
                if (!qu2.l(ap4Var2) && !qu2.n(ap4Var2)) {
                    i3++;
                }
            }
            z3 = true;
            break;
        }
        gp4 gp4Var = (gp4) this.m;
        gp4 gp4Var2 = gp4.m;
        uo4 uo4Var2 = uo4.m;
        if (gp4Var != gp4Var2) {
            if (uo4Var == uo4.k && z3) {
                this.n = to4Var;
                r(to4Var, !z || hp4Var.m);
            }
            if (uo4Var == uo4.l && z && to4Var == ((to4) this.n) && hp4Var.m) {
                int size4 = list.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    ((ap4) list.get(i4)).a();
                }
            }
            if (uo4Var == uo4Var2 && !z3 && to4Var != ((to4) this.n)) {
                r(to4Var, true);
            }
        }
        if (uo4Var == uo4Var2) {
            int size5 = list.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size5) {
                    this.m = gp4.k;
                    hp4Var.m = false;
                    this.n = null;
                    break;
                } else if (!qu2.n((ap4) list.get(i5))) {
                    break;
                } else {
                    i5++;
                }
            }
            if (to4Var == ((to4) this.n) && z) {
                int size6 = list.size();
                for (int i6 = 0; i6 < size6; i6++) {
                    if (((ap4) list.get(i6)).c()) {
                        if (hp4Var.m) {
                            break;
                        }
                        M(to4Var);
                        return;
                    }
                }
                int size7 = list.size();
                for (int i7 = 0; i7 < size7; i7++) {
                    ((ap4) list.get(i7)).a();
                }
            }
        }
    }

    public void H() {
        ((nc) this.m).e();
    }

    public Bitmap I(int i, float f) throws IOException {
        Bitmap.Config config;
        float fD;
        float fD2;
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        float f2 = f / 72.0f;
        nc4 nc4Var = (nc4) this.o;
        vh0 vh0VarC = nc4Var.c(i + 1, nc4Var.k, 0);
        nc4.h(vh0VarC);
        kc4 kc4Var = new kc4(vh0VarC, nc4Var.l.p);
        vc4 vc4VarH = kc4Var.h();
        float fI = vc4VarH.i();
        float fD3 = vc4VarH.d();
        int iMax = (int) Math.max(Math.floor(fI * f2), 1.0d);
        int iMax2 = (int) Math.max(Math.floor(fD3 * f2), 1.0d);
        if (((long) iMax) * ((long) iMax2) > 2147483647L) {
            StringBuilder sbO = ps4.o("Maximum size of image exceeded (w * h * scale ^ 2) = ", fI, " * ", fD3, " * ");
            sbO.append(f2);
            sbO.append(" ^ 2 > 2147483647");
            throw new IOException(sbO.toString());
        }
        int iK = kc4Var.k();
        wc4 wc4VarF = kc4Var.f();
        if (wc4VarF != null) {
            Iterator it = wc4VarF.i(ci0.B1).iterator();
            while (true) {
                if (!it.hasNext()) {
                    config = Bitmap.Config.ARGB_8888;
                    break;
                }
                ja4 ja4VarF = wc4VarF.f((ci0) it.next());
                if (ja4VarF != null && ja4VarF.c() != b04.a) {
                    config = Bitmap.Config.ARGB_8888;
                    break;
                }
            }
        } else {
            config = Bitmap.Config.ARGB_8888;
            break;
        }
        Bitmap bitmapCreateBitmap = (iK == 90 || iK == 270) ? Bitmap.createBitmap(iMax2, iMax, config2) : Bitmap.createBitmap(iMax, iMax2, config2);
        this.n = bitmapCreateBitmap;
        Paint paint = new Paint();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        canvas.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        paint.reset();
        int iK2 = kc4Var.k();
        canvas.scale(f2, f2);
        if (iK2 != 0) {
            if (iK2 == 90) {
                fD = vc4VarH.d();
                fD2 = 0.0f;
            } else if (iK2 == 180) {
                fD = vc4VarH.i();
                fD2 = vc4VarH.d();
            } else if (iK2 != 270) {
                fD = 0.0f;
                fD2 = 0.0f;
            } else {
                fD2 = vc4VarH.i();
                fD = 0.0f;
            }
            canvas.translate(fD, fD2);
            canvas.rotate(iK2);
        }
        xe4 xe4Var = new xe4(new d14((byte) 5, this, kc4Var, false));
        xe4Var.x = (zs8) this.m;
        xe4Var.z(paint, canvas, vc4VarH);
        if (bitmapCreateBitmap.getConfig() == config) {
            return bitmapCreateBitmap;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), config);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        paint.setColor(-1);
        paint.setStyle(style);
        canvas2.drawRect(0.0f, 0.0f, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight(), paint);
        canvas2.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap2;
    }

    public void J(o53 o53Var) {
        this.l = o53Var;
    }

    public void K(int i) {
        ((ei4) this.o).h(i);
    }

    public void L(z13 z13Var, yz2 yz2Var, Enum r5) {
        yz2Var.getClass();
        iz2 iz2Var = (iz2) this.l;
        zz1 zz1Var = (zz1) ((ArrayList) this.m).get(r5.ordinal());
        int iIntValue = ((Number) iz2Var.get(z13Var)).intValue();
        int i = (1 << zz1Var.b) - 1;
        int i2 = zz1Var.a;
        iz2Var.G(z13Var, Integer.valueOf((iIntValue & (~(i << i2))) + (zz1Var.c << i2)));
    }

    public void M(to4 to4Var) {
        if (((gp4) this.m) == gp4.l) {
            o53 o53Var = (o53) this.l;
            if (o53Var == null) {
                lw.r("layoutCoordinates not set");
                return;
            }
            ol7.a(to4Var, o53Var.R(0L), new rm1((hp4) this.o, (byte) 23), true);
        }
        this.m = gp4.m;
    }

    public zz N(int i, aq0 aq0Var, o15 o15Var) {
        wm3 wm3Var = new wm3(((wm3) this.l).a + '@' + i);
        eh0 eh0Var = (eh0) this.o;
        HashMap map = (HashMap) eh0Var.m;
        List arrayList = (List) map.get(wm3Var);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(wm3Var, arrayList);
        }
        return ((lc) eh0Var.l).B(aq0Var, o15Var, arrayList);
    }

    @Override // com.aibrowser.runtime.m33
    public k33 a(aq0 aq0Var, o15 o15Var) {
        return ((lc) ((eh0) this.n).l).B(aq0Var, o15Var, (ArrayList) this.m);
    }

    @Override // com.aibrowser.runtime.k33
    public void b() {
        switch (this.k) {
            case 0:
                ArrayList arrayList = (ArrayList) this.m;
                if (!arrayList.isEmpty()) {
                    ((HashMap) ((eh0) this.n).m).put((wm3) this.l, arrayList);
                }
                break;
            case 1:
            default:
                zz zzVar = (zz) this.o;
                cv3 cv3Var = (cv3) this.n;
                ArrayList arrayList2 = (ArrayList) this.m;
                up6 up6VarB = of8.b(cv3Var, (uq3) zzVar.o);
                if (up6VarB != null) {
                    HashMap map = (HashMap) zzVar.m;
                    List listA = ed8.a(arrayList2);
                    s43 type = up6VarB.getType();
                    type.getClass();
                    map.put(cv3Var, new ok6(listA, type));
                    break;
                } else if (((lc) zzVar.n).z((aq0) zzVar.p) && qp2.o(cv3Var.b(), "value")) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (obj instanceof un) {
                            arrayList3.add(obj);
                        }
                    }
                    List list = (List) zzVar.q;
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        list.add((jn) ((un) it.next()).a);
                    }
                    break;
                }
                break;
            case 2:
                ((zz) this.n).b();
                ((ArrayList) ((o) this.o).m).add(new un((jn) is0.Z0((ArrayList) this.m)));
                break;
        }
    }

    @Override // com.aibrowser.runtime.sp0
    public rp0 c(aq0 aq0Var) {
        aq0Var.getClass();
        jv4 jv4Var = (jv4) ((LinkedHashMap) this.o).get(aq0Var);
        if (jv4Var == null) {
            return null;
        }
        return new rp0((fv3) this.l, jv4Var, (je0) this.m, (qw5) ((dj6) this.n).A(aq0Var));
    }

    @Override // com.aibrowser.runtime.fw5
    public ow5 d() {
        return (kb1) this.n;
    }

    @Override // com.aibrowser.runtime.l33
    public void e(Object obj) {
        ArrayList arrayList = (ArrayList) this.m;
        lc lcVar = (lc) this.l;
        cv3 cv3Var = (cv3) this.n;
        Object objG0 = pm8.G0((yq3) lcVar.m, obj);
        if (objG0 == null) {
            objG0 = new yu1("Unsupported annotation argument: " + cv3Var);
        }
        arrayList.add(objG0);
    }

    @Override // com.aibrowser.runtime.k33
    public k33 f(aq0 aq0Var, cv3 cv3Var) {
        return ((zz) this.l).f(aq0Var, cv3Var);
    }

    @Override // com.aibrowser.runtime.l33
    public void g(dq0 dq0Var) {
        ((ArrayList) this.m).add(new sy2(new qy2(dq0Var)));
    }

    @Override // com.aibrowser.runtime.k33
    public void h(cv3 cv3Var, Object obj) {
        ((zz) this.l).h(cv3Var, obj);
    }

    @Override // com.aibrowser.runtime.l33
    public k33 i(aq0 aq0Var) {
        ArrayList arrayList = new ArrayList();
        return new o(((lc) this.l).A(aq0Var, qw5.h, arrayList), this, arrayList);
    }

    @Override // com.aibrowser.runtime.l33
    public void j(aq0 aq0Var, cv3 cv3Var) {
        ((ArrayList) this.m).add(new bu1(aq0Var, cv3Var));
    }

    @Override // com.aibrowser.runtime.k33
    public void k(cv3 cv3Var, dq0 dq0Var) {
        ((zz) this.l).k(cv3Var, dq0Var);
    }

    @Override // com.aibrowser.runtime.k33
    public l33 l(cv3 cv3Var) {
        return ((zz) this.l).l(cv3Var);
    }

    @Override // com.aibrowser.runtime.k33
    public void n(cv3 cv3Var, aq0 aq0Var, cv3 cv3Var2) {
        ((zz) this.l).n(cv3Var, aq0Var, cv3Var2);
    }

    public ba1 o() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        List listL = mz6.l((ArrayList) this.o);
        le2 le2Var = (le2) this.l;
        if (le2Var != null && le2Var.a.getPrivate().getFormat() == null) {
            throw new KeyStoreException("unable to support unencodable private key");
        }
        X509Certificate[] x509CertificateArr = (X509Certificate[]) this.n;
        if (x509CertificateArr == null) {
            x509CertificateArr = new X509Certificate[0];
        }
        X509Certificate[] x509CertificateArr2 = (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length);
        char[] cArr = fe6.a;
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        keyStore.load(null, cArr);
        if (le2Var != null) {
            Certificate[] certificateArr = new Certificate[x509CertificateArr2.length + 1];
            certificateArr[0] = le2Var.b;
            ix.A0(x509CertificateArr2, certificateArr, 0, 0, 12);
            keyStore.setKeyEntry("private", le2Var.a.getPrivate(), cArr, certificateArr);
        }
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(qp2.o(keyStore.getProvider().getName(), "BC") ? "PKIX" : KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, cArr);
        KeyManager[] keyManagers = keyManagerFactory.getKeyManagers();
        keyManagers.getClass();
        if (keyManagers.length == 1) {
            KeyManager keyManager = keyManagers[0];
            if (keyManager instanceof X509KeyManager) {
                X509KeyManager x509KeyManager = (X509KeyManager) keyManager;
                ArrayList arrayList = (ArrayList) this.m;
                KeyStore keyStore2 = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore2.load(null, cArr);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    keyStore2.setCertificateEntry(ps4.h(i, "cert_"), (Certificate) arrayList.get(i));
                }
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore2);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                trustManagers.getClass();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager pm2Var = (X509TrustManager) trustManager;
                        if (!listL.isEmpty()) {
                            dc dcVar = jn4.a;
                            pm2Var = new pm2(pm2Var, listL);
                        }
                        return new ba1(x509KeyManager, pm2Var, (byte) 24);
                    }
                }
                String string = Arrays.toString(trustManagers);
                string.getClass();
                zu3.e("Unexpected trust managers: ".concat(string));
                return null;
            }
        }
        String string2 = Arrays.toString(keyManagers);
        string2.getClass();
        zu3.e("Unexpected key managers:".concat(string2));
        return null;
    }

    public zz4 p() {
        gv0 gv0Var;
        Context context = (Context) this.l;
        wi2 wi2Var = (wi2) this.m;
        wi2 wi2Var2 = new wi2(wi2Var.a, wi2Var.b, wi2Var.c, wi2Var.d, wi2Var.e, wi2Var.f, wi2Var.g, wi2Var.h, wi2Var.i, wi2Var.j, wi2Var.k, wi2Var.l, wi2Var.m, new cx1(gd8.b(((bx1) this.o).a)));
        o36 o36Var = new o36(new si2((byte) 0));
        o36 o36Var2 = new o36(new s6(this, (byte) 26));
        o36 o36Var3 = new o36(new si2((byte) 1));
        gv0 gv0Var2 = (gv0) this.n;
        if (gv0Var2 == null) {
            lq1 lq1Var = lq1.k;
            gv0Var = new gv0(lq1Var, lq1Var, lq1Var, lq1Var, lq1Var);
        } else {
            gv0Var = gv0Var2;
        }
        return new zz4(new wz4(context, wi2Var2, o36Var, o36Var2, o36Var3, gv0Var));
    }

    public void q(gv0 gv0Var) {
        this.n = gv0Var;
    }

    public void r(to4 to4Var, boolean z) {
        hp4 hp4Var = (hp4) this.o;
        List list = to4Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((ap4) list.get(i)).c()) {
                M(to4Var);
                return;
            }
        }
        o53 o53Var = (o53) this.l;
        if (o53Var == null) {
            lw.r("layoutCoordinates not set");
            return;
        }
        ol7.a(to4Var, o53Var.R(0L), new gl1(this, hp4Var, (byte) 21), false);
        if (((gp4) this.m) == gp4.l) {
            if (z) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((ap4) list.get(i2)).a();
                }
            }
            bp2 bp2Var = to4Var.b;
            if (bp2Var != null) {
                bp2Var.c = !hp4Var.m;
            }
        }
    }

    public synchronized ExecutorService s() {
        ThreadPoolExecutor threadPoolExecutor;
        threadPoolExecutor = (ThreadPoolExecutor) this.l;
        if (threadPoolExecutor == null) {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new lz6(mz6.b + " Dispatcher", false));
            this.l = threadPoolExecutor2;
            threadPoolExecutor = threadPoolExecutor2;
        }
        return threadPoolExecutor;
    }

    @Override // com.aibrowser.runtime.fw5
    public xs5 t() {
        return (jb1) this.o;
    }

    public String toString() {
        switch (this.k) {
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                String string = ((Socket) this.l).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public pz4 u(String str) {
        Iterator it = ((ArrayDeque) this.n).iterator();
        it.getClass();
        while (it.hasNext()) {
            pz4 pz4Var = (pz4) it.next();
            if (qp2.o(pz4Var.m.l.a.d, str)) {
                return pz4Var;
            }
        }
        Iterator it2 = ((ArrayDeque) this.m).iterator();
        it2.getClass();
        while (it2.hasNext()) {
            pz4 pz4Var2 = (pz4) it2.next();
            if (qp2.o(pz4Var2.m.l.a.d, str)) {
                return pz4Var2;
            }
        }
        return null;
    }

    public z16 v(p4 p4Var) {
        ArrayList arrayList = (ArrayList) this.m;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            z16 z16Var = (z16) arrayList.get(i);
            if (z16Var != null && z16Var.b == p4Var) {
                return z16Var;
            }
        }
        z16 z16Var2 = new z16((Context) this.n, p4Var);
        arrayList.add(z16Var2);
        return z16Var2;
    }

    public uq3 w(aq0 aq0Var, List list) {
        aq0Var.getClass();
        return (uq3) ((xh3) this.o).A(new l04(aq0Var, list));
    }

    public x03 x() {
        return null;
    }

    public Enum y(yz2 yz2Var, Object obj) {
        yz2Var.getClass();
        return (Enum) ((wt1) ((ut1) this.o)).get(((ro2) ((c02) this.n).d(((Number) ((iz2) this.l).get(obj)).intValue())).a());
    }

    public tm z(long j, tm tmVar, tm tmVar2) {
        tm tmVarC = (tm) this.n;
        if (tmVarC == null) {
            tmVarC = tmVar.c();
            this.n = tmVarC;
        }
        int iB = tmVarC.b();
        int i = 0;
        while (true) {
            tm tmVar3 = (tm) this.n;
            if (i >= iB) {
                if (tmVar3 != null) {
                    return tmVar3;
                }
                qp2.m0("velocityVector");
                throw null;
            }
            if (tmVar3 == null) {
                qp2.m0("velocityVector");
                throw null;
            }
            nv5 nv5Var = (nv5) this.l;
            tmVar.getClass();
            long j2 = j / 1000000;
            p02 p02VarA = ((q02) nv5Var.l).a(tmVar2.a(i));
            long j3 = p02VarA.c;
            tmVar3.e(i, (((Math.signum(p02VarA.a) * rf.b(j3 > 0 ? j2 / j3 : 1.0f).b) * p02VarA.b) / j3) * 1000.0f);
            i++;
        }
    }

    public void m(um5 um5Var) {
    }

    public o(iz2 iz2Var, c02 c02Var, ut1 ut1Var, ArrayList arrayList) {
        this.k = (byte) 10;
        ut1Var.getClass();
        this.l = iz2Var;
        this.n = c02Var;
        this.o = ut1Var;
        this.m = arrayList;
    }

    public o(ci3 ci3Var, xq3 xq3Var) {
        this.k = (byte) 16;
        xq3Var.getClass();
        this.l = ci3Var;
        this.m = xq3Var;
        this.n = ci3Var.b(new k04(this, (byte) 0));
        this.o = ci3Var.b(new k04(this, (byte) 1));
    }

    public o(ew4 ew4Var, fv3 fv3Var, je0 je0Var, dj6 dj6Var) {
        this.k = (byte) 20;
        this.l = fv3Var;
        this.m = je0Var;
        this.n = dj6Var;
        List list = ew4Var.q;
        list.getClass();
        int iT = il3.T(js0.p0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iT < 16 ? 16 : iT);
        for (Object obj : list) {
            linkedHashMap.put(or8.a((fv3) this.l, ((jv4) obj).o), obj);
        }
        this.o = linkedHashMap;
    }

    public o(Socket socket) {
        this.k = (byte) 7;
        this.l = socket;
        this.m = new AtomicInteger();
        this.n = new kb1(this);
        this.o = new jb1(this);
    }

    public o(hp4 hp4Var) {
        this.k = (byte) 19;
        this.o = hp4Var;
        this.m = gp4.k;
    }

    public o(byte b) {
        this.k = b;
        switch (b) {
            case 11:
                this.m = new ArrayList();
                this.o = new ArrayList();
                break;
            case 26:
                break;
            default:
                this.m = new ArrayDeque();
                this.n = new ArrayDeque();
                this.o = new ArrayDeque();
                break;
        }
    }

    public o(qs qsVar, nc ncVar) {
        this.k = (byte) 6;
        qsVar.getClass();
        ncVar.getClass();
        this.l = qsVar;
        this.m = ncVar;
        this.n = qsVar.k;
        this.o = ncVar.d;
    }

    public o(ga4 ga4Var) {
        this.k = (byte) 17;
        this.m = new zs8((byte) 26);
        this.l = ga4Var;
        this.o = ga4Var.a().d();
    }

    public o(sj3 sj3Var) {
        this.k = (byte) 12;
        this.l = new te2();
        this.m = new te2();
        this.o = new ce5();
    }

    public o(nr0 nr0Var, oz5 oz5Var) {
        this.k = (byte) 5;
        this.l = nr0Var;
        this.m = oz5Var;
        this.n = rl3.m(Boolean.FALSE);
    }

    public o(Context context) {
        this.k = (byte) 13;
        this.l = context.getApplicationContext();
        this.m = wi2.o;
        this.n = null;
        this.o = new bx1();
    }

    public o(eh0 eh0Var, wm3 wm3Var) {
        this.k = (byte) 0;
        this.o = eh0Var;
        this.k = (byte) 0;
        this.n = eh0Var;
        this.l = wm3Var;
        this.m = new ArrayList();
    }

    public o(is2 is2Var, wj6 wj6Var, b73 b73Var) {
        this.k = (byte) 15;
        wj6Var.getClass();
        this.l = is2Var;
        this.m = wj6Var;
        this.n = b73Var;
        this.o = new oz5(this, wj6Var);
    }

    public o(nv5 nv5Var) {
        this.k = (byte) 23;
        this.l = nv5Var;
    }

    public o(Context context, ActionMode.Callback callback) {
        this.k = (byte) 21;
        this.n = context;
        this.l = callback;
        this.m = new ArrayList();
        this.o = new tr5(0);
    }

    public o(lc lcVar, cv3 cv3Var, zz zzVar) {
        this.k = (byte) 3;
        this.l = lcVar;
        this.n = cv3Var;
        this.o = zzVar;
        this.m = new ArrayList();
    }

    public o(zz zzVar, o oVar, ArrayList arrayList) {
        this.k = (byte) 2;
        this.n = zzVar;
        this.o = oVar;
        this.m = arrayList;
        this.l = zzVar;
    }

    public o(Signature signature) {
        this.k = (byte) 4;
        this.l = signature;
        this.m = null;
        this.n = null;
        this.o = null;
    }

    public o(Cipher cipher) {
        this.k = (byte) 4;
        this.l = null;
        this.m = cipher;
        this.n = null;
        this.o = null;
    }

    public o(Mac mac) {
        this.k = (byte) 4;
        this.l = null;
        this.m = null;
        this.n = mac;
        this.o = null;
    }

    public o(IdentityCredential identityCredential) {
        this.k = (byte) 4;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = identityCredential;
    }

    public o(lf4 lf4Var, b8 b8Var, b8 b8Var2) {
        this.k = (byte) 18;
        this.l = lf4Var;
        this.m = b8Var;
        this.n = b8Var2;
        this.o = new ei4(-1);
    }

    public /* synthetic */ o(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    public o(z72 z72Var, z72 z72Var2, z72 z72Var3, z72 z72Var4) {
        this.k = (byte) 1;
        z72Var.getClass();
        z72Var2.getClass();
        z72Var3.getClass();
        z72Var4.getClass();
        this.l = z72Var;
        this.m = z72Var2;
        this.n = z72Var3;
        this.o = z72Var4;
    }
}
