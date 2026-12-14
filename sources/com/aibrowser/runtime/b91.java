package com.aibrowser.runtime;

import android.R;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Trace;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b91 {
    public static final /* synthetic */ int l = 0;
    public static final nv5 a = new nv5("RESUME_TOKEN", (byte) 6);
    public static final Object b = new Object();
    public static final zc1 c = new zc1(1.0f, 1.0f);
    public static final es3 d = new es3((byte) 12, false);
    public static final nv5 e = new nv5("NULL", (byte) 6);
    public static final nv5 f = new nv5("UNINITIALIZED", (byte) 6);
    public static final nv5 g = new nv5("DONE", (byte) 6);
    public static final lr0 h = new lr0((byte) 17);
    public static final c15 i = new c15(0.0f, 0.0f, 10.0f, 10.0f);
    public static final bd6 j = new bd6(0, new long[0], new Object[0]);
    public static final hq3 k = new hq3((byte) 20);

    public static boolean A() {
        try {
            if (sd.S0 == null) {
                sd.S0 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = sd.T0;
            if (declaredMethod == null) {
                Class cls = sd.S0;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                sd.T0 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return qp2.o(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final int B(nn5 nn5Var, nt2 nt2Var, String str) {
        nn5Var.getClass();
        str.getClass();
        I(nt2Var, nn5Var);
        int iD = nn5Var.d(str);
        if (iD != -3 || !nt2Var.a.f) {
            return iD;
        }
        d45 d45VarA = um8.a(nt2Var);
        f8 f8Var = new f8(nn5Var, nt2Var, (byte) 29);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) d45VarA.l;
        Map map = (Map) concurrentHashMap.get(nn5Var);
        es3 es3Var = d;
        Object obj = map != null ? map.get(es3Var) : null;
        Object objA = obj != null ? obj : null;
        if (objA == null) {
            objA = f8Var.a();
            Object concurrentHashMap2 = concurrentHashMap.get(nn5Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(nn5Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(es3Var, objA);
        }
        Integer num = (Integer) ((Map) objA).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int C(nn5 nn5Var, nt2 nt2Var, String str, String str2) {
        nn5Var.getClass();
        str.getClass();
        int iB = B(nn5Var, nt2Var, str);
        if (iB != -3) {
            return iB;
        }
        throw new un5(nn5Var.a() + " does not contain element with name '" + str + '\'' + str2);
    }

    public static final nr0 D(gs6 gs6Var) {
        nr0 nr0Var;
        gs6Var.getClass();
        synchronized (k) {
            nr0Var = (nr0) gs6Var.c("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (nr0Var == null) {
                u21 u21Var = iq1.k;
                try {
                    za1 za1Var = ui1.a;
                    u21Var = mk3.a.p;
                } catch (n04 | IllegalStateException unused) {
                }
                nr0 nr0Var2 = new nr0(u21Var.T(vp2.b()));
                gs6Var.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", nr0Var2);
                nr0Var = nr0Var2;
            }
        }
        return nr0Var;
    }

    public static final boolean E(nt2 nt2Var, nn5 nn5Var) {
        nn5Var.getClass();
        if (nt2Var.a.b) {
            return true;
        }
        List annotations = nn5Var.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof ou2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean F(nm5 nm5Var) {
        qz3 qz3VarD = nm5Var.d();
        du3 du3Var = nm5Var.d.k;
        return (qz3VarD != null ? qz3VarD.h1() : false) || du3Var.c(rm5.q) || du3Var.c(rm5.p);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0059 A[LOOP:0: B:11:0x001d->B:24:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x005c A[SYNTHETIC] */
    public static final boolean G(nm5 nm5Var) {
        if (!F(nm5Var)) {
            hm5 hm5Var = nm5Var.d;
            if (hm5Var.m) {
                return true;
            }
            du3 du3Var = hm5Var.k;
            Object[] objArr = du3Var.b;
            Object[] objArr2 = du3Var.c;
            long[] jArr = du3Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j2 = jArr[i2];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                        for (int i4 = 0; i4 < i3; i4++) {
                            if ((255 & j2) < 128) {
                                int i5 = (i2 << 3) + i4;
                                Object obj = objArr[i5];
                                Object obj2 = objArr2[i5];
                                if (((tm5) obj).c) {
                                    return true;
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i3 == 8) {
                            if (i2 != length) {
                                i2++;
                            }
                        }
                    } else if (i2 != length) {
                        i2++;
                    }
                }
            }
        }
        return false;
    }

    public static final lq3 H(lq3 lq3Var, vz2 vz2Var, oa3 oa3Var, c74 c74Var, boolean z) {
        return lq3Var.y0(new ra3(vz2Var, oa3Var, c74Var, z));
    }

    public static final void I(nt2 nt2Var, nn5 nn5Var) {
        nn5Var.getClass();
        qp2.o(nn5Var.h(), s06.b);
    }

    public static final u21 J(d31 d31Var, u21 u21Var) {
        u21 u21VarU = u(d31Var.w(), u21Var, true);
        za1 za1Var = ui1.a;
        return (u21VarU == za1Var || u21VarU.b0(hq3.m) != null) ? u21VarU : u21VarU.T(za1Var);
    }

    public static void K(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static final lq3 L(lq3 lq3Var, k82 k82Var) {
        return lq3Var.y0(new v22(k82Var));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object M(File file, k82 k82Var, h11 h11Var) throws IOException {
        sy1 sy1Var;
        if (h11Var instanceof sy1) {
            sy1Var = (sy1) h11Var;
            int i2 = sy1Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sy1Var.m = i2 - Integer.MIN_VALUE;
            } else {
                sy1Var = new sy1(h11Var);
            }
        } else {
            sy1Var = new sy1(h11Var);
        }
        Object obj = sy1Var.l;
        int i3 = sy1Var.m;
        try {
            if (i3 != 0) {
                if (i3 != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                File file2 = sy1Var.k;
                et2.M(obj);
                return obj;
            }
            et2.M(obj);
            sy1Var.k = file;
            sy1Var.m = 1;
            Object objA = k82Var.A(sy1Var);
            Object obj2 = e31.k;
            return objA == obj2 ? obj2 : objA;
        } catch (IOException e2) {
            if (e2 instanceof i31) {
                throw e2;
            }
            throw ri8.a(file, e2);
        }
    }

    public static final void N(l3 l3Var, nm5 nm5Var) {
        Object objG = nm5Var.k().k.g(rm5.g);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            zu3.c();
            return;
        }
        nm5 nm5VarL = nm5Var.l();
        if (nm5VarL == null) {
            return;
        }
        Object objG2 = nm5VarL.k().k.g(rm5.e);
        if (objG2 == null) {
            objG2 = null;
        }
        if (objG2 != null) {
            Object objG3 = nm5VarL.k().k.g(rm5.f);
            fs0 fs0Var = (fs0) (objG3 != null ? objG3 : null);
            if (fs0Var == null || (fs0Var.a >= 0 && fs0Var.b >= 0)) {
                if (nm5Var.k().k.c(rm5.K)) {
                    ArrayList arrayList = new ArrayList();
                    List listI = nm5VarL.i((4 & 1) != 0 ? !nm5VarL.b : false, (4 & 2) == 0);
                    int size = listI.size();
                    int i2 = 0;
                    for (int i3 = 0; i3 < size; i3++) {
                        nm5 nm5Var2 = (nm5) listI.get(i3);
                        if (nm5Var2.k().k.c(rm5.K)) {
                            arrayList.add(nm5Var2);
                            if (nm5Var2.c.v() < nm5Var.c.v()) {
                                i2++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zN = n(arrayList);
                    int i4 = zN ? 0 : i2;
                    int i5 = zN ? i2 : 0;
                    Object objG4 = nm5Var.k().k.g(rm5.K);
                    if (objG4 == null) {
                        objG4 = Boolean.FALSE;
                    }
                    l3Var.a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) j3.a(i4, i5, ((Boolean) objG4).booleanValue()).k);
                }
            }
        }
    }

    public static final long O(float f2, long j2) {
        double d2 = f2;
        if ((d2 < 1.0E-4d) || (d2 > 99.9999d)) {
            return rl3.c(vk7.a(d2));
        }
        bl0 bl0VarA = fb8.a(rl3.X(j2));
        return rl3.c(fb8.c(bl0VarA.d(), bl0VarA.c(), f2));
    }

    public static final lq3 P(o82 o82Var) {
        return new p66(o82Var);
    }

    public static iv5 Q() {
        return new iv5(0);
    }

    public static qx5 R(float f2, float f3, Object obj, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 1500.0f;
        }
        if ((i2 & 4) != 0) {
            obj = null;
        }
        return new qx5(f2, f3, obj);
    }

    public static final String S(g11 g11Var) {
        Object a65Var;
        if (g11Var instanceof oi1) {
            return ((oi1) g11Var).toString();
        }
        try {
            a65Var = g11Var + '@' + z(g11Var);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (b65.a(a65Var) != null) {
            a65Var = g11Var.getClass().getName() + '@' + z(g11Var);
        }
        return (String) a65Var;
    }

    public static fi6 T(int i2, int i3, go1 go1Var) {
        int i4 = (i3 & 2) != 0 ? 0 : 90;
        if ((i3 & 4) != 0) {
            go1Var = ho1.a;
        }
        return new fi6(i2, i4, go1Var);
    }

    public static final hm6 U(g11 g11Var, u21 u21Var, Object obj) {
        hm6 hm6Var = null;
        if ((g11Var instanceof f31) && u21Var.b0(ol0.m) != null) {
            f31 callerFrame = (f31) g11Var;
            while (!(callerFrame instanceof pi1) && (callerFrame = callerFrame.getCallerFrame()) != null) {
                if (callerFrame instanceof hm6) {
                    hm6Var = (hm6) callerFrame;
                    break;
                }
            }
            if (hm6Var != null) {
                hm6Var.p0(u21Var, obj);
            }
        }
        return hm6Var;
    }

    public static void V(Context context, Executor executor, eu4 eu4Var, boolean z) {
        boolean zF;
        boolean z2;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z3 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            z2 = j2 == packageInfo.lastUpdateTime;
                            if (z2) {
                                eu4Var.f(2, null);
                            }
                        } catch (Throwable th) {
                            try {
                                dataInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (IOException unused) {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    iu4.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            yg1 yg1Var = new yg1(assets, executor, eu4Var, name, new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof"));
            if (yg1Var.a()) {
                yg1 yg1VarC = yg1Var.c();
                yg1VarC.e();
                zF = yg1VarC.f();
                if (zF) {
                    K(packageInfo, filesDir);
                }
            } else {
                zF = false;
            }
            if (zF && z) {
                z3 = true;
            }
            iu4.c(context, z3);
        } catch (PackageManager.NameNotFoundException e2) {
            eu4Var.f(7, e2);
            iu4.c(context, false);
        }
    }

    public static final void a(pg6 pg6Var, lq3 lq3Var, k82 k82Var, bb bbVar, k82 k82Var2, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        z92Var.X(511725103);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(pg6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.h(k82Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= z92Var.f(bbVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= z92Var.h(k82Var2) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i3 |= z92Var.h(mv0Var) ? 131072 : 65536;
        }
        if (z92Var.N(i3 & 1, (74899 & i3) != 74898)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                objK = fl.m;
                z92Var.g0(objK);
            }
            b(pg6Var, lq3Var, k82Var, bbVar, k82Var2, (k82) objK, mv0Var, z92Var, 196608 | (i3 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (57344 & i3) | ((i3 << 3) & 3670016));
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new gl(pg6Var, lq3Var, k82Var, bbVar, k82Var2, mv0Var, i2);
        }
    }

    public static final void b(pg6 pg6Var, lq3 lq3Var, k82 k82Var, bb bbVar, k82 k82Var2, k82 k82Var3, mv0 mv0Var, z92 z92Var, int i2) {
        z92 z92Var2;
        hi4 hi4Var;
        ig6 ig6Var;
        Object obj;
        du3 du3Var;
        ig6 ig6Var2;
        cw5 cw5Var;
        cw5 cw5Var2;
        ig6 ig6VarV;
        z92 z92Var3;
        boolean z;
        int i3;
        int i4;
        z92Var.X(1935038908);
        int i5 = (i2 & 6) == 0 ? (z92Var.f(pg6Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= z92Var.h(k82Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= z92Var.f(bbVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= z92Var.h(k82Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= z92Var.h(k82Var3) ? 131072 : 65536;
        }
        mv0 mv0Var2 = mv0Var;
        if ((1572864 & i2) == 0) {
            i5 |= z92Var.h(mv0Var2) ? 1048576 : 524288;
        }
        if (z92Var.N(i5 & 1, (599187 & i5) != 599186)) {
            int i6 = i5 & 14;
            boolean z2 = i6 == 4;
            Object objK = z92Var.K();
            wz7 wz7Var = dx0.a;
            if (z2 || objK == wz7Var) {
                objK = new xl(pg6Var, bbVar);
                z92Var.g0(objK);
            }
            xl xlVar = (xl) objK;
            boolean z3 = i6 == 4;
            Object objK2 = z92Var.K();
            Object obj2 = objK2;
            if (z3 || objK2 == wz7Var) {
                Object[] objArr = {pg6Var.a.g()};
                cw5 cw5Var3 = new cw5();
                cw5Var3.addAll(ix.d1(objArr));
                z92Var.g0(cw5Var3);
                obj2 = cw5Var3;
            }
            cw5 cw5Var4 = (cw5) obj2;
            hi4 hi4Var2 = pg6Var.e;
            hi4 hi4Var3 = pg6Var.d;
            int i7 = i5;
            g83 g83Var = pg6Var.a;
            boolean zF = z92Var.f(hi4Var2.getValue()) | (i6 == 4);
            Object objK3 = z92Var.K();
            if (zF || objK3 == wz7Var) {
                long[] jArr = gd5.a;
                objK3 = new du3();
                z92Var.g0(objK3);
            }
            du3 du3Var2 = (du3) objK3;
            if (!cw5Var4.contains(g83Var.g())) {
                cw5Var4.clear();
                cw5Var4.add(g83Var.g());
            }
            if (qp2.o(g83Var.g(), hi4Var3.getValue()) && hi4Var2.getValue() == null) {
                if (cw5Var4.size() != 1 || !qp2.o(cw5Var4.get(0), g83Var.g())) {
                    cw5Var4.clear();
                    cw5Var4.add(g83Var.g());
                }
                if (du3Var2.e != 1 || du3Var2.c(g83Var.g())) {
                    du3Var2.a();
                }
                xlVar.b = bbVar;
            }
            Object value = hi4Var2.getValue();
            if (value == null || value.equals(g83Var.g())) {
                hi4Var = hi4Var3;
            } else {
                ListIterator listIterator = cw5Var4.listIterator();
                int i8 = 0;
                while (true) {
                    zy5 zy5Var = (zy5) listIterator;
                    if (!zy5Var.hasNext()) {
                        hi4Var = hi4Var3;
                        i4 = -1;
                        break;
                    }
                    hi4Var = hi4Var3;
                    if (qp2.o(k82Var2.A(zy5Var.next()), k82Var2.A(value))) {
                        i4 = i8;
                        break;
                    } else {
                        i8++;
                        hi4Var3 = hi4Var;
                    }
                }
                if (i4 == -1) {
                    cw5Var4.add(value);
                } else if (!qp2.o(cw5Var4.get(i4), value)) {
                    cw5Var4.set(i4, value);
                }
            }
            if (!qp2.o(g83Var.g(), hi4Var.getValue())) {
                ListIterator listIterator2 = cw5Var4.listIterator();
                int i9 = 0;
                while (true) {
                    zy5 zy5Var2 = (zy5) listIterator2;
                    if (!zy5Var2.hasNext()) {
                        i3 = -1;
                        break;
                    } else {
                        if (qp2.o(k82Var2.A(zy5Var2.next()), k82Var2.A(hi4Var.getValue()))) {
                            i3 = i9;
                            break;
                        }
                        i9++;
                    }
                }
                if (i3 == -1) {
                    cw5Var4.add(hi4Var.getValue());
                } else if (!qp2.o(cw5Var4.get(i3), hi4Var.getValue()) || i3 != cw5Var4.size() - 1) {
                    qp2.o(hi4Var.getValue(), cw5Var4.get(i3));
                    cw5Var4.remove(i3);
                    cw5Var4.add(hi4Var.getValue());
                }
            }
            Object value2 = hi4Var2.getValue();
            boolean zF2 = z92Var.f(value2);
            Object objK4 = z92Var.K();
            if (zF2 || objK4 == wz7Var) {
                objK4 = value2 != null ? new rl4(xlVar, hi4Var.getValue(), value2) : null;
                z92Var.g0(objK4);
            }
            rl4 rl4Var = (rl4) objK4;
            boolean zF3 = z92Var.f(rl4Var) | ((i7 & 458752) == 131072);
            Object objK5 = z92Var.K();
            if (zF3 || objK5 == wz7Var) {
                if (rl4Var != null) {
                    ps4.w(k82Var3.A(rl4Var));
                }
                ig6Var = null;
                z92Var.g0(null);
                obj = null;
            } else {
                obj = objK5;
                ig6Var = null;
            }
            ps4.w(obj);
            if (du3Var2.b(hi4Var.getValue()) && du3Var2.b(g83Var.g()) && (value2 == null || du3Var2.b(value2))) {
                z92Var.W(-297322234);
                z92Var.p(false);
                du3Var = du3Var2;
                ig6Var2 = ig6Var;
                cw5Var = cw5Var4;
            } else {
                z92Var.W(-302069574);
                du3Var2.a();
                int size = cw5Var4.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = size;
                    Object obj3 = cw5Var4.get(i10);
                    du3 du3Var3 = du3Var2;
                    du3Var3.n(obj3, ds3.e0(427839334, new ml(obj3, pg6Var, rl4Var, k82Var, xlVar, cw5Var4, mv0Var2), z92Var));
                    i10++;
                    cw5Var4 = cw5Var4;
                    du3Var2 = du3Var3;
                    size = i11;
                    ig6Var = ig6Var;
                    mv0Var2 = mv0Var;
                }
                du3Var = du3Var2;
                ig6Var2 = ig6Var;
                cw5Var = cw5Var4;
                z92Var.p(false);
            }
            boolean zF4 = z92Var.f(pg6Var.f()) | z92Var.f(xlVar) | z92Var.f(hi4Var2.getValue());
            Object objK6 = z92Var.K();
            if (zF4 || objK6 == wz7Var) {
                objK6 = (t01) k82Var.A(xlVar);
                z92Var.g0(objK6);
            }
            t01 t01Var = (t01) objK6;
            pg6 pg6Var2 = xlVar.a;
            boolean zF5 = z92Var.f(xlVar);
            Object objK7 = z92Var.K();
            if (zF5 || objK7 == wz7Var) {
                objK7 = ip2.A(Boolean.FALSE);
                z92Var.g0(objK7);
            }
            ku3 ku3Var = (ku3) objK7;
            ku3 ku3VarE = ip2.E(t01Var.d, z92Var);
            if (qp2.o(pg6Var2.a.g(), pg6Var2.d.getValue())) {
                ku3Var.setValue(Boolean.FALSE);
            } else if (ku3VarE.getValue() != null) {
                ku3Var.setValue(Boolean.TRUE);
            }
            boolean zBooleanValue = ((Boolean) ku3Var.getValue()).booleanValue();
            lq3 lq3Var2 = iq3.k;
            if (zBooleanValue) {
                z92Var.W(1353077497);
                cw5Var2 = cw5Var;
                z92 z92Var4 = z92Var;
                ig6VarV = he.v(xlVar.a, t60.T, null, z92Var4, 0, 2);
                boolean zF6 = z92Var4.f(ig6VarV);
                Object objK8 = z92Var4.K();
                if (zF6 || objK8 == wz7Var) {
                    objK8 = he.p(lq3Var2);
                    z92Var4.g0(objK8);
                }
                lq3Var2 = (lq3) objK8;
                z92Var4.p(false);
                z92Var3 = z92Var4;
            } else {
                z92 z92Var5 = z92Var;
                cw5Var2 = cw5Var;
                z92Var5.W(1353343539);
                z92Var5.p(false);
                ig6VarV = ig6Var2;
                z92Var3 = z92Var5;
            }
            lq3 lq3VarY0 = lq3Var.y0(lq3Var2.y0(new tl(ig6VarV, ku3VarE, xlVar)));
            Object objK9 = z92Var3.K();
            if (objK9 == wz7Var) {
                objK9 = new pl(xlVar);
                z92Var3.g0(objK9);
            }
            pl plVar = (pl) objK9;
            int iHashCode = Long.hashCode(z92Var3.T);
            zl4 zl4VarL = z92Var3.l();
            lq3 lq3VarD0 = he.d0(z92Var3, lq3VarY0);
            xw0.c.getClass();
            z92Var3.Z();
            if (z92Var3.S) {
                z92Var3.k(i63.c0);
            } else {
                z92Var3.j0();
            }
            qu2.M(wz7.p, z92Var3, plVar);
            qu2.M(wz7.o, z92Var3, zl4VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            tv0 tv0Var = wz7.q;
            if (z92Var3.S) {
                z92Var3.b(tv0Var, numValueOf);
            }
            qu2.F(z92Var3);
            qu2.M(wz7.n, z92Var3, lq3VarD0);
            z92Var3.W(758586195);
            int size2 = cw5Var2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                Object obj4 = cw5Var2.get(i12);
                z92Var3.U(1420119555, k82Var2.A(obj4));
                o82 o82Var = (o82) du3Var.g(obj4);
                if (o82Var == null) {
                    z92Var3.W(1074069702);
                    z = false;
                } else {
                    z = false;
                    z92Var3.W(1420120731);
                    o82Var.invoke(z92Var3, 0);
                }
                z92Var3.p(z);
                z92Var3.p(z);
            }
            z92Var3.p(false);
            z92Var3.p(true);
            z92Var2 = z92Var3;
        } else {
            k82Var = k82Var;
            z92 z92Var6 = z92Var;
            z92Var6.Q();
            z92Var2 = z92Var6;
        }
        s05 s05VarR = z92Var2.r();
        if (s05VarR != null) {
            s05VarR.d = new hl(pg6Var, lq3Var, k82Var, bbVar, k82Var2, k82Var3, mv0Var, i2);
        }
    }

    public static final void c(lq3 lq3Var, bb bbVar, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        Object obj;
        z92Var.X(380139498);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 432;
        if ((i2 & 3072) == 0) {
            i4 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i4 & 1, (i4 & 1171) != 1170)) {
            x30 x30Var = lr0.l;
            am3 am3VarC = g70.c(x30Var, false);
            boolean zF = z92Var.f(am3VarC) | ((i4 & 7168) == 2048);
            Object objK = z92Var.K();
            if (zF || objK == dx0.a) {
                objK = new k70(am3VarC, mv0Var, (byte) 0);
                z92Var.g0(objK);
            }
            y75.j(lq3Var, (o82) objK, z92Var, i4 & 14, 0);
            obj = x30Var;
        } else {
            z92Var.Q();
            obj = bbVar;
        }
        Object obj2 = obj;
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new l70(lq3Var, obj2, mv0Var, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0114  */
    /* JADX WARN: Code duplicated, block: B:105:0x011a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0123  */
    /* JADX WARN: Code duplicated, block: B:109:0x0128  */
    /* JADX WARN: Code duplicated, block: B:110:0x012e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:117:0x0153  */
    /* JADX WARN: Code duplicated, block: B:118:0x0156  */
    /* JADX WARN: Code duplicated, block: B:120:0x015a  */
    /* JADX WARN: Code duplicated, block: B:121:0x015d  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:126:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ee  */
    public static final void d(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, gm0 gm0Var, km0 km0Var, n60 n60Var, mv0 mv0Var, z92 z92Var, int i2, int i3) {
        int i4;
        boolean z2;
        bq5 bq5Var2;
        km0 km0Var2;
        n60 n60Var2;
        int i5;
        boolean z3;
        boolean z4;
        bq5 bq5Var3;
        km0 km0Var3;
        s05 s05VarR;
        bq5 bq5VarA;
        km0 km0VarP;
        bq5 bq5Var4;
        int i6;
        km0 km0Var4;
        boolean z5;
        Object objK;
        long j2;
        long j3;
        int i7;
        int i8;
        int i9;
        z92Var.X(2136075085);
        if ((i2 & 6) == 0) {
            i4 = (z92Var.h(z72Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= z92Var.g(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    bq5Var2 = bq5Var;
                    int i11 = z92Var.f(bq5Var2) ? 2048 : 1024;
                    i4 |= i11;
                } else {
                    bq5Var2 = bq5Var;
                }
                i4 |= i11;
            } else {
                bq5Var2 = bq5Var;
            }
            if ((i2 & 24576) == 0) {
                if (z92Var.f(gm0Var)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i4 |= i9;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    km0Var2 = km0Var;
                    int i12 = z92Var.f(km0Var2) ? 131072 : 65536;
                    i4 |= i12;
                } else {
                    km0Var2 = km0Var;
                }
                i4 |= i12;
            } else {
                km0Var2 = km0Var;
            }
            if ((1572864 & i2) == 0) {
                n60Var2 = n60Var;
                if (z92Var.f(n60Var2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            } else {
                n60Var2 = n60Var;
            }
            if ((i3 & 128) != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (z92Var.f(null)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i4 |= i5;
            }
            if ((100663296 & i2) == 0) {
                if (z92Var.h(mv0Var)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i4 |= i7;
            }
            if ((38347923 & i4) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z92Var.N(i4 & 1, z3)) {
                z92Var.S();
                if ((i2 & 1) != 0 || z92Var.x()) {
                    if (i10 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        bq5VarA = hq5.a(pj6.v, z92Var);
                        i4 &= -7169;
                    } else {
                        bq5VarA = bq5Var2;
                    }
                    if ((i3 & 32) != 0) {
                        km0VarP = t60.p();
                        i4 &= -458753;
                    } else {
                        km0VarP = km0Var2;
                    }
                    bq5Var4 = bq5VarA;
                    i6 = i4;
                    km0Var4 = km0VarP;
                } else {
                    z92Var.Q();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                    i6 = i4;
                    km0Var4 = km0Var2;
                    bq5Var4 = bq5Var2;
                }
                z5 = z2;
                z92Var.q();
                z92Var.W(1577885006);
                objK = z92Var.K();
                if (objK == dx0.a) {
                    objK = new gt3();
                    z92Var.g0(objK);
                }
                gt3 gt3Var = (gt3) objK;
                z92Var.p(false);
                if (z5) {
                    j2 = gm0Var.a;
                } else {
                    j2 = gm0Var.c;
                }
                if (z5) {
                    j3 = gm0Var.b;
                } else {
                    j3 = gm0Var.d;
                }
                q26.b(z72Var, lq3Var, z5, bq5Var4, j2, j3, ((vk1) km0Var4.a(z5, gt3Var, z92Var, ((i6 >> 9) & 896) | ((i6 >> 6) & 14)).getValue()).k, n60Var2, gt3Var, ds3.e0(-1347531112, new v8(mv0Var, (byte) 2), z92Var), z92Var, (i6 & 8190) | (234881024 & (i6 << 6)), 64);
                km0Var3 = km0Var4;
                z4 = z5;
                bq5Var3 = bq5Var4;
            } else {
                z92Var.Q();
                z4 = z2;
                bq5Var3 = bq5Var2;
                km0Var3 = km0Var2;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new ef0(z72Var, lq3Var, z4, bq5Var3, gm0Var, km0Var3, n60Var, mv0Var, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                bq5Var2 = bq5Var;
                if (z92Var.f(bq5Var2)) {
                }
                i4 |= i11;
            } else {
                bq5Var2 = bq5Var;
            }
            i4 |= i11;
        } else {
            bq5Var2 = bq5Var;
        }
        if ((i2 & 24576) == 0) {
            if (z92Var.f(gm0Var)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i4 |= i9;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                km0Var2 = km0Var;
                if (z92Var.f(km0Var2)) {
                }
                i4 |= i12;
            } else {
                km0Var2 = km0Var;
            }
            i4 |= i12;
        } else {
            km0Var2 = km0Var;
        }
        if ((1572864 & i2) == 0) {
            n60Var2 = n60Var;
            if (z92Var.f(n60Var2)) {
                i8 = 1048576;
            } else {
                i8 = 524288;
            }
            i4 |= i8;
        } else {
            n60Var2 = n60Var;
        }
        if ((i3 & 128) != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (z92Var.f(null)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i4 |= i5;
        }
        if ((100663296 & i2) == 0) {
            if (z92Var.h(mv0Var)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i4 |= i7;
        }
        if ((38347923 & i4) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z92Var.N(i4 & 1, z3)) {
            z92Var.S();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    bq5VarA = hq5.a(pj6.v, z92Var);
                    i4 &= -7169;
                } else {
                    bq5VarA = bq5Var2;
                }
                if ((i3 & 32) != 0) {
                    km0VarP = t60.p();
                    i4 &= -458753;
                } else {
                    km0VarP = km0Var2;
                }
                bq5Var4 = bq5VarA;
                i6 = i4;
                km0Var4 = km0VarP;
            } else {
                if (i10 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    bq5VarA = hq5.a(pj6.v, z92Var);
                    i4 &= -7169;
                } else {
                    bq5VarA = bq5Var2;
                }
                if ((i3 & 32) != 0) {
                    km0VarP = t60.p();
                    i4 &= -458753;
                } else {
                    km0VarP = km0Var2;
                }
                bq5Var4 = bq5VarA;
                i6 = i4;
                km0Var4 = km0VarP;
            }
            z5 = z2;
            z92Var.q();
            z92Var.W(1577885006);
            objK = z92Var.K();
            if (objK == dx0.a) {
                objK = new gt3();
                z92Var.g0(objK);
            }
            gt3 gt3Var2 = (gt3) objK;
            z92Var.p(false);
            if (z5) {
                j2 = gm0Var.a;
            } else {
                j2 = gm0Var.c;
            }
            if (z5) {
                j3 = gm0Var.b;
            } else {
                j3 = gm0Var.d;
            }
            q26.b(z72Var, lq3Var, z5, bq5Var4, j2, j3, ((vk1) km0Var4.a(z5, gt3Var2, z92Var, ((i6 >> 9) & 896) | ((i6 >> 6) & 14)).getValue()).k, n60Var2, gt3Var2, ds3.e0(-1347531112, new v8(mv0Var, (byte) 2), z92Var), z92Var, (i6 & 8190) | (234881024 & (i6 << 6)), 64);
            km0Var3 = km0Var4;
            z4 = z5;
            bq5Var3 = bq5Var4;
        } else {
            z92Var.Q();
            z4 = z2;
            bq5Var3 = bq5Var2;
            km0Var3 = km0Var2;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new ef0(z72Var, lq3Var, z4, bq5Var3, gm0Var, km0Var3, n60Var, mv0Var, i2, i3);
        }
    }

    public static final void e(final lq3 lq3Var, bq5 bq5Var, gm0 gm0Var, km0 km0Var, final mv0 mv0Var, z92 z92Var, final int i2, final int i3) {
        lq3 lq3Var2;
        int i4;
        bq5 bq5VarA;
        gm0 gm0VarA;
        km0 km0VarP;
        final bq5 bq5Var2;
        final gm0 gm0Var2;
        final km0 km0Var2;
        z92Var.X(1359693790);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            lq3Var2 = lq3Var;
            i4 = (z92Var.f(lq3Var2) ? 4 : 2) | i2;
        } else {
            lq3Var2 = lq3Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                bq5VarA = bq5Var;
                int i5 = z92Var.f(bq5VarA) ? 32 : 16;
                i4 |= i5;
            } else {
                bq5VarA = bq5Var;
            }
            i4 |= i5;
        } else {
            bq5VarA = bq5Var;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                gm0VarA = gm0Var;
                int i6 = z92Var.f(gm0VarA) ? 256 : 128;
                i4 |= i6;
            } else {
                gm0VarA = gm0Var;
            }
            i4 |= i6;
        } else {
            gm0VarA = gm0Var;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                km0VarP = km0Var;
                int i7 = z92Var.f(km0VarP) ? 2048 : 1024;
                i4 |= i7;
            } else {
                km0VarP = km0Var;
            }
            i4 |= i7;
        } else {
            km0VarP = km0Var;
        }
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i4 |= z92Var.f(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= z92Var.h(mv0Var) ? 131072 : 65536;
        }
        if (z92Var.N(i4 & 1, (74899 & i4) != 74898)) {
            z92Var.S();
            if ((i2 & 1) == 0 || z92Var.x()) {
                if ((i3 & 2) != 0) {
                    bq5VarA = hq5.a(pj6.v, z92Var);
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    gm0VarA = t60.A((us0) z92Var.j(ws0.a));
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    km0VarP = t60.p();
                    i4 &= -7169;
                }
            } else {
                z92Var.Q();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            }
            gm0 gm0Var3 = gm0VarA;
            int i8 = i4;
            gm0Var2 = gm0Var3;
            km0 km0Var3 = km0VarP;
            bq5 bq5Var3 = bq5VarA;
            km0Var2 = km0Var3;
            z92Var.q();
            q26.a(lq3Var2, bq5Var3, gm0Var2.a, gm0Var2.b, 0.0f, ((vk1) km0Var2.a(true, null, z92Var, ((i8 >> 3) & 896) | 54).getValue()).k, ds3.e0(-97109725, new ad5(mv0Var, b2), z92Var), z92Var, (i8 & 14) | 12582912 | (i8 & 112) | ((i8 << 6) & 3670016), 16);
            bq5Var2 = bq5Var3;
        } else {
            z92Var.Q();
            bq5Var2 = bq5VarA;
            gm0Var2 = gm0VarA;
            km0Var2 = km0VarP;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82() { // from class: com.aibrowser.runtime.lm0
                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    b91.e(lq3Var, bq5Var2, gm0Var2, km0Var2, mv0Var, (z92) obj, hw2.z(i2 | 1), i3);
                    return nm6.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void f(rx4 rx4Var, o82 o82Var, z92 z92Var, int i2) {
        pp6 pp6Var;
        boolean z;
        s05 s05VarR;
        z92Var.X(-149765515);
        ho2 ho2Var = z92Var.x;
        zl4 zl4VarL = z92Var.l();
        z92Var.T(201, ix0.b);
        Object objK = z92Var.K();
        if (qp2.o(objK, dx0.a)) {
            pp6Var = null;
        } else {
            objK.getClass();
            pp6Var = (pp6) objK;
        }
        ox4 ox4Var = rx4Var.a;
        pp6 pp6VarD = ox4Var.d(rx4Var, pp6Var);
        boolean zEquals = pp6VarD.equals(pp6Var);
        if (!zEquals) {
            z92Var.g0(pp6VarD);
        }
        if (!z92Var.S) {
            au5 au5Var = z92Var.G;
            Object objB = au5Var.b(au5Var.b, au5Var.g);
            objB.getClass();
            zl4 zl4Var = (zl4) objB;
            if (!(z92Var.z() && zEquals) && (rx4Var.g || !zl4VarL.containsKey(ox4Var))) {
                zl4VarL = zl4VarL.b(ox4Var, pp6VarD);
            } else if ((zEquals && !z92Var.w) || !z92Var.w) {
                zl4VarL = zl4Var;
            }
            if (z92Var.y || zl4Var != zl4VarL) {
                z = true;
            }
            if (z && !z92Var.S) {
                z92Var.I(zl4VarL);
            }
            ho2Var.h(z92Var.w ? 1 : 0);
            z92Var.w = z;
            z92Var.K = zl4VarL;
            z92Var.R(202, 0, ix0.c, zl4VarL);
            o82Var.invoke(z92Var, Integer.valueOf((i2 >> 3) & 14));
            z92Var.p(false);
            z92Var.p(false);
            z92Var.w = ho2Var.g() != 0;
            z92Var.K = null;
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new kv0((byte) 2, i2, rx4Var, o82Var);
            }
        }
        if (rx4Var.g || !zl4VarL.containsKey(ox4Var)) {
            zl4VarL = zl4VarL.b(ox4Var, pp6VarD);
        }
        z92Var.J = true;
        z = false;
        if (z) {
            z92Var.I(zl4VarL);
        }
        ho2Var.h(z92Var.w ? 1 : 0);
        z92Var.w = z;
        z92Var.K = zl4VarL;
        z92Var.R(202, 0, ix0.c, zl4VarL);
        o82Var.invoke(z92Var, Integer.valueOf((i2 >> 3) & 14));
        z92Var.p(false);
        z92Var.p(false);
        z92Var.w = ho2Var.g() != 0;
        z92Var.K = null;
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0((byte) 2, i2, rx4Var, o82Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(rx4[] rx4VarArr, o82 o82Var, z92 z92Var, int i2) {
        zl4 zl4VarF0;
        boolean z;
        s05 s05VarR;
        z92Var.X(415205898);
        ho2 ho2Var = z92Var.x;
        zl4 zl4VarL = z92Var.l();
        z92Var.T(201, ix0.b);
        if (z92Var.S) {
            zl4VarF0 = z92Var.f0(zl4VarL, qp2.n0(rx4VarArr, zl4VarL, zl4.n));
            z92Var.J = true;
        } else {
            au5 au5Var = z92Var.G;
            Object objH = au5Var.h(au5Var.g, 0);
            objH.getClass();
            zl4 zl4Var = (zl4) objH;
            au5 au5Var2 = z92Var.G;
            Object objH2 = au5Var2.h(au5Var2.g, 1);
            objH2.getClass();
            zl4 zl4Var2 = (zl4) objH2;
            zl4 zl4VarN0 = qp2.n0(rx4VarArr, zl4VarL, zl4Var2);
            if (!z92Var.z() || z92Var.y || !zl4Var2.equals(zl4VarN0)) {
                zl4VarF0 = z92Var.f0(zl4VarL, zl4VarN0);
                if (z92Var.y || !qp2.o(zl4VarF0, zl4Var)) {
                    z = true;
                }
                if (z && !z92Var.S) {
                    z92Var.I(zl4VarF0);
                }
                ho2Var.h(z92Var.w ? 1 : 0);
                z92Var.w = z;
                z92Var.K = zl4VarF0;
                z92Var.R(202, 0, ix0.c, zl4VarF0);
                o82Var.invoke(z92Var, Integer.valueOf((i2 >> 3) & 14));
                z92Var.p(false);
                z92Var.p(false);
                z92Var.w = ho2Var.g() != 0;
                z92Var.K = null;
                s05VarR = z92Var.r();
                if (s05VarR != null) {
                    s05VarR.d = new kv0((byte) 1, i2, rx4VarArr, o82Var);
                }
            }
            z92Var.l = z92Var.G.s() + z92Var.l;
            zl4VarF0 = zl4Var;
        }
        z = false;
        if (z) {
            z92Var.I(zl4VarF0);
        }
        ho2Var.h(z92Var.w ? 1 : 0);
        z92Var.w = z;
        z92Var.K = zl4VarF0;
        z92Var.R(202, 0, ix0.c, zl4VarF0);
        o82Var.invoke(z92Var, Integer.valueOf((i2 >> 3) & 14));
        z92Var.p(false);
        z92Var.p(false);
        z92Var.w = ho2Var.g() != 0;
        z92Var.K = null;
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new kv0((byte) 1, i2, rx4VarArr, o82Var);
        }
    }

    public static zc1 h() {
        return new zc1(1.0f, 1.0f);
    }

    public static final void i(z72 z72Var, lq3 lq3Var, boolean z, bq5 bq5Var, gm0 gm0Var, km0 km0Var, mv0 mv0Var, z92 z92Var, int i2) {
        boolean z2;
        bq5 bq5Var2;
        gm0 gm0Var2;
        km0 km0Var2;
        int i3;
        bq5 bq5VarA;
        boolean z3;
        gm0 gm0VarW;
        km0 km0VarX;
        z92Var.X(-129138571);
        int i4 = i2 | (z92Var.h(z72Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i4 |= z92Var.f(lq3Var) ? 32 : 16;
        }
        int i5 = i4 | 1648000;
        if (z92Var.N(i5 & 1, (4793491 & i5) != 4793490)) {
            z92Var.S();
            if ((i2 & 1) == 0 || z92Var.x()) {
                i3 = i5 & (-523265);
                bq5VarA = hq5.a(lm7.d(), z92Var);
                z3 = true;
                gm0VarW = t60.w(z92Var);
                km0VarX = t60.x();
            } else {
                z92Var.Q();
                i3 = i5 & (-523265);
                z3 = z;
                bq5VarA = bq5Var;
                gm0VarW = gm0Var;
                km0VarX = km0Var;
            }
            z92Var.q();
            d(z72Var, lq3Var, z3, bq5VarA, gm0VarW, km0VarX, null, mv0Var, z92Var, (i3 & 112) | (i3 & 14) | 1572864 | 113246592, 0);
            gm0Var2 = gm0VarW;
            km0Var2 = km0VarX;
            z2 = z3;
            bq5Var2 = bq5VarA;
        } else {
            z92Var.Q();
            z2 = z;
            bq5Var2 = bq5Var;
            gm0Var2 = gm0Var;
            km0Var2 = km0Var;
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new nm0(z72Var, lq3Var, z2, bq5Var2, gm0Var2, km0Var2, mv0Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    public static final void j(final lq3 lq3Var, bq5 bq5Var, gm0 gm0Var, km0 km0Var, final mv0 mv0Var, z92 z92Var, final int i2, final int i3) {
        bq5 bq5VarA;
        int i4;
        boolean z;
        final gm0 gm0Var2;
        final km0 km0Var2;
        final bq5 bq5Var2;
        s05 s05VarR;
        gm0 gm0VarW;
        km0 km0VarX;
        bq5 bq5Var3;
        int i5;
        z92Var.X(-1464672362);
        if ((i3 & 2) == 0) {
            bq5VarA = bq5Var;
            int i6 = z92Var.f(bq5VarA) ? 32 : 16;
            i4 = i2 | i6 | 1152;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (z92Var.N(i4 & 1, z)) {
                z92Var.S();
                if ((i2 & 1) != 0 || z92Var.x()) {
                    if ((i3 & 2) != 0) {
                        bq5VarA = hq5.a(lm7.d(), z92Var);
                        i4 &= -113;
                    }
                    gm0VarW = t60.w(z92Var);
                    km0VarX = t60.x();
                    int i7 = i4 & (-8065);
                    bq5Var3 = bq5VarA;
                    i5 = i7;
                } else {
                    z92Var.Q();
                    if ((i3 & 2) != 0) {
                        i4 &= -113;
                    }
                    int i8 = i4 & (-8065);
                    bq5Var3 = bq5VarA;
                    i5 = i8;
                    gm0VarW = gm0Var;
                    km0VarX = km0Var;
                }
                z92Var.q();
                e(lq3Var, bq5Var3, gm0VarW, km0VarX, mv0Var, z92Var, (i5 & 112) | 221190, 0);
                bq5Var2 = bq5Var3;
                gm0Var2 = gm0VarW;
                km0Var2 = km0VarX;
            } else {
                z92Var.Q();
                gm0Var2 = gm0Var;
                km0Var2 = km0Var;
                bq5Var2 = bq5VarA;
            }
            s05VarR = z92Var.r();
            if (s05VarR != null) {
                s05VarR.d = new o82(bq5Var2, gm0Var2, km0Var2, mv0Var, i2, i3) { // from class: com.aibrowser.runtime.mm0
                    public final /* synthetic */ bq5 l;
                    public final /* synthetic */ gm0 m;
                    public final /* synthetic */ km0 n;
                    public final /* synthetic */ mv0 o;
                    public final /* synthetic */ byte p;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.p = i3;
                    }

                    @Override // com.aibrowser.runtime.o82
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iZ = hw2.z(24583);
                        b91.j(this.k, this.l, this.m, this.n, this.o, (z92) obj, iZ, this.p);
                        return nm6.a;
                    }
                };
            }
        }
        bq5VarA = bq5Var;
        i4 = i2 | i6 | 1152;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (z92Var.N(i4 & 1, z)) {
            z92Var.S();
            if ((i2 & 1) != 0) {
                if ((i3 & 2) != 0) {
                    bq5VarA = hq5.a(lm7.d(), z92Var);
                    i4 &= -113;
                }
                gm0VarW = t60.w(z92Var);
                km0VarX = t60.x();
                int i9 = i4 & (-8065);
                bq5Var3 = bq5VarA;
                i5 = i9;
            } else {
                if ((i3 & 2) != 0) {
                    bq5VarA = hq5.a(lm7.d(), z92Var);
                    i4 &= -113;
                }
                gm0VarW = t60.w(z92Var);
                km0VarX = t60.x();
                int i10 = i4 & (-8065);
                bq5Var3 = bq5VarA;
                i5 = i10;
            }
            z92Var.q();
            e(lq3Var, bq5Var3, gm0VarW, km0VarX, mv0Var, z92Var, (i5 & 112) | 221190, 0);
            bq5Var2 = bq5Var3;
            gm0Var2 = gm0VarW;
            km0Var2 = km0VarX;
        } else {
            z92Var.Q();
            gm0Var2 = gm0Var;
            km0Var2 = km0Var;
            bq5Var2 = bq5VarA;
        }
        s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new o82(bq5Var2, gm0Var2, km0Var2, mv0Var, i2, i3) { // from class: com.aibrowser.runtime.mm0
                public final /* synthetic */ bq5 l;
                public final /* synthetic */ gm0 m;
                public final /* synthetic */ km0 n;
                public final /* synthetic */ mv0 o;
                public final /* synthetic */ byte p;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.p = i3;
                }

                @Override // com.aibrowser.runtime.o82
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iZ = hw2.z(24583);
                    b91.j(this.k, this.l, this.m, this.n, this.o, (z92) obj, iZ, this.p);
                    return nm6.a;
                }
            };
        }
    }

    public static final void k(lq3 lq3Var, ox4 ox4Var, mv0 mv0Var, z92 z92Var, int i2) {
        int i3;
        mv0 mv0Var2 = ds3.g;
        z92Var.X(-714464401);
        if ((i2 & 6) == 0) {
            i3 = (z92Var.f(lq3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= z92Var.f(ox4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= z92Var.h(mv0Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= z92Var.h(mv0Var) ? 2048 : 1024;
        }
        if (z92Var.N(i3 & 1, (i3 & 1171) != 1170)) {
            Object objK = z92Var.K();
            if (objK == dx0.a) {
                Object hi4Var = new hi4(null, lr0.H);
                z92Var.g0(hi4Var);
                objK = hi4Var;
            }
            l20 l20VarM = m(mv0Var2, z92Var, (i3 >> 6) & 14);
            f(ox4Var.a(l20VarM), ds3.e0(274270255, new rk1(lq3Var, (ku3) objK, mv0Var, l20VarM, (byte) 2), z92Var), z92Var, 56);
        } else {
            z92Var.Q();
        }
        s05 s05VarR = z92Var.r();
        if (s05VarR != null) {
            s05VarR.d = new sa((byte) 3, i2, lq3Var, ox4Var, mv0Var);
        }
    }

    public static final t92 l(t92 t92Var) {
        if (t92Var == null) {
            t92Var = null;
        }
        if (t92Var != null) {
            return t92Var;
        }
        ix0.b("Inconsistent composition");
        lw.m();
        return null;
    }

    public static final l20 m(mv0 mv0Var, z92 z92Var, int i2) {
        boolean z = (((i2 & 14) ^ 6) > 4 && z92Var.f(mv0Var)) || (i2 & 6) == 4;
        Object objK = z92Var.K();
        Object obj = dx0.a;
        if (z || objK == obj) {
            objK = new l20(mv0Var);
            z92Var.g0(objK);
        }
        l20 l20Var = (l20) objK;
        boolean zF = z92Var.f(l20Var);
        Object objK2 = z92Var.K();
        if (zF || objK2 == obj) {
            objK2 = new b6(l20Var, (byte) 3);
            z92Var.g0(objK2);
        }
        rl3.f(l20Var, (k82) objK2, z92Var);
        return l20Var;
    }

    public static final boolean n(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = lq1.k;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    nm5 nm5Var = (nm5) obj2;
                    nm5 nm5Var2 = (nm5) obj;
                    arrayList2.add(new c34((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (nm5Var2.g().d() >> 32)) - Float.intBitsToFloat((int) (nm5Var.g().d() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (nm5Var2.g().d() & 4294967295L)) - Float.intBitsToFloat((int) (nm5Var.g().d() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((c34) is0.D0(list)).a;
            } else {
                if (list.isEmpty()) {
                    bg3.c("Empty collection can't be reduced.");
                }
                Object objD0 = is0.D0(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objD0 = new c34(c34.f(((c34) objD0).a, ((c34) list.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((c34) objD0).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static void o(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            bv1.g(i4, ps4.q("startIndex: ", i2, ", endIndex: ", i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            lw.n(ps4.g(i2, i3, "startIndex: ", " > endIndex: "));
        }
    }

    public static void p(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            bv1.g(i4, ps4.q("fromIndex: ", i2, ", toIndex: ", i3, ", size: "));
        } else {
            if (i2 <= i3) {
                return;
            }
            lw.n(ps4.g(i2, i3, "fromIndex: ", " > toIndex: "));
        }
    }

    public static int q(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final me6 r(Context context) {
        y75.A(context, R.color.system_neutral1_0);
        y75.A(context, R.color.system_neutral1_10);
        O(98.0f, y75.A(context, R.color.system_neutral1_600));
        O(96.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_50);
        O(94.0f, y75.A(context, R.color.system_neutral1_600));
        O(92.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_100);
        O(87.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_200);
        y75.A(context, R.color.system_neutral1_300);
        y75.A(context, R.color.system_neutral1_400);
        y75.A(context, R.color.system_neutral1_500);
        y75.A(context, R.color.system_neutral1_600);
        y75.A(context, R.color.system_neutral1_700);
        O(24.0f, y75.A(context, R.color.system_neutral1_600));
        O(22.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_800);
        O(17.0f, y75.A(context, R.color.system_neutral1_600));
        O(12.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_900);
        O(6.0f, y75.A(context, R.color.system_neutral1_600));
        O(4.0f, y75.A(context, R.color.system_neutral1_600));
        y75.A(context, R.color.system_neutral1_1000);
        long jA = y75.A(context, R.color.system_neutral2_0);
        y75.A(context, R.color.system_neutral2_10);
        long jO = O(98.0f, y75.A(context, R.color.system_neutral2_600));
        long jO2 = O(96.0f, y75.A(context, R.color.system_neutral2_600));
        long jA2 = y75.A(context, R.color.system_neutral2_50);
        long jO3 = O(94.0f, y75.A(context, R.color.system_neutral2_600));
        long jO4 = O(92.0f, y75.A(context, R.color.system_neutral2_600));
        long jA3 = y75.A(context, R.color.system_neutral2_100);
        long jO5 = O(87.0f, y75.A(context, R.color.system_neutral2_600));
        long jA4 = y75.A(context, R.color.system_neutral2_200);
        y75.A(context, R.color.system_neutral2_300);
        long jA5 = y75.A(context, R.color.system_neutral2_400);
        long jA6 = y75.A(context, R.color.system_neutral2_500);
        y75.A(context, R.color.system_neutral2_600);
        long jA7 = y75.A(context, R.color.system_neutral2_700);
        long jO6 = O(24.0f, y75.A(context, R.color.system_neutral2_600));
        long jO7 = O(22.0f, y75.A(context, R.color.system_neutral2_600));
        long jA8 = y75.A(context, R.color.system_neutral2_800);
        long jO8 = O(17.0f, y75.A(context, R.color.system_neutral2_600));
        long jO9 = O(12.0f, y75.A(context, R.color.system_neutral2_600));
        long jA9 = y75.A(context, R.color.system_neutral2_900);
        long jO10 = O(6.0f, y75.A(context, R.color.system_neutral2_600));
        long jO11 = O(4.0f, y75.A(context, R.color.system_neutral2_600));
        long jA10 = y75.A(context, R.color.system_neutral2_1000);
        long jA11 = y75.A(context, R.color.system_accent1_0);
        y75.A(context, R.color.system_accent1_10);
        y75.A(context, R.color.system_accent1_50);
        long jA12 = y75.A(context, R.color.system_accent1_100);
        long jA13 = y75.A(context, R.color.system_accent1_200);
        y75.A(context, R.color.system_accent1_300);
        y75.A(context, R.color.system_accent1_400);
        y75.A(context, R.color.system_accent1_500);
        long jA14 = y75.A(context, R.color.system_accent1_600);
        long jA15 = y75.A(context, R.color.system_accent1_700);
        long jA16 = y75.A(context, R.color.system_accent1_800);
        long jA17 = y75.A(context, R.color.system_accent1_900);
        y75.A(context, R.color.system_accent1_1000);
        long jA18 = y75.A(context, R.color.system_accent2_0);
        y75.A(context, R.color.system_accent2_10);
        y75.A(context, R.color.system_accent2_50);
        long jA19 = y75.A(context, R.color.system_accent2_100);
        long jA20 = y75.A(context, R.color.system_accent2_200);
        y75.A(context, R.color.system_accent2_300);
        y75.A(context, R.color.system_accent2_400);
        y75.A(context, R.color.system_accent2_500);
        long jA21 = y75.A(context, R.color.system_accent2_600);
        long jA22 = y75.A(context, R.color.system_accent2_700);
        long jA23 = y75.A(context, R.color.system_accent2_800);
        long jA24 = y75.A(context, R.color.system_accent2_900);
        y75.A(context, R.color.system_accent2_1000);
        long jA25 = y75.A(context, R.color.system_accent3_0);
        y75.A(context, R.color.system_accent3_10);
        y75.A(context, R.color.system_accent3_50);
        long jA26 = y75.A(context, R.color.system_accent3_100);
        long jA27 = y75.A(context, R.color.system_accent3_200);
        y75.A(context, R.color.system_accent3_300);
        y75.A(context, R.color.system_accent3_400);
        y75.A(context, R.color.system_accent3_500);
        long jA28 = y75.A(context, R.color.system_accent3_600);
        long jA29 = y75.A(context, R.color.system_accent3_700);
        long jA30 = y75.A(context, R.color.system_accent3_800);
        long jA31 = y75.A(context, R.color.system_accent3_900);
        y75.A(context, R.color.system_accent3_1000);
        return new me6(jA, jO, jO2, jA2, jO3, jO4, jA3, jO5, jA4, jA5, jA6, jA7, jO6, jO7, jA8, jO8, jO9, jA9, jO10, jO11, jA10, jA11, jA12, jA13, jA14, jA15, jA16, jA17, jA18, jA19, jA20, jA21, jA22, jA23, jA24, jA25, jA26, jA27, jA28, jA29, jA30, jA31);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object s(e12 e12Var, h11 h11Var) {
        m22 m22Var;
        m15 m15Var;
        h e2;
        mv mvVar;
        if (h11Var instanceof m22) {
            m22Var = (m22) h11Var;
            int i2 = m22Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m22Var.n = i2 - Integer.MIN_VALUE;
            } else {
                m22Var = new m22(h11Var);
            }
        } else {
            m22Var = new m22(h11Var);
        }
        Object obj = m22Var.m;
        int i3 = m22Var.n;
        nv5 nv5Var = e;
        if (i3 == 0) {
            et2.M(obj);
            m15Var = new m15();
            m15Var.k = nv5Var;
            mv mvVar2 = new mv(m15Var, (byte) 2);
            try {
                m22Var.k = m15Var;
                m22Var.l = mvVar2;
                m22Var.n = 1;
                Object objF0 = e12Var.f0(mvVar2, m22Var);
                Object obj2 = e31.k;
                if (objF0 == obj2) {
                    return obj2;
                }
            } catch (h e3) {
                e2 = e3;
                mvVar = mvVar2;
                if (e2.k == mvVar) {
                    throw e2;
                }
                et2.s(m22Var.getContext());
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mvVar = m22Var.l;
            m15Var = m22Var.k;
            try {
                et2.M(obj);
            } catch (h e4) {
                e2 = e4;
                if (e2.k == mvVar) {
                    throw e2;
                }
                et2.s(m22Var.getContext());
            }
        }
        Object obj3 = m15Var.k;
        if (obj3 != nv5Var) {
            return obj3;
        }
        zu3.n("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object t(e12 e12Var, o82 o82Var, h11 h11Var) {
        n22 n22Var;
        m15 m15Var;
        h e2;
        bs1 bs1Var;
        if (h11Var instanceof n22) {
            n22Var = (n22) h11Var;
            int i2 = n22Var.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n22Var.n = i2 - Integer.MIN_VALUE;
            } else {
                n22Var = new n22(h11Var);
            }
        } else {
            n22Var = new n22(h11Var);
        }
        Object obj = n22Var.m;
        int i3 = n22Var.n;
        nv5 nv5Var = e;
        if (i3 == 0) {
            et2.M(obj);
            m15 m15Var2 = new m15();
            m15Var2.k = nv5Var;
            bs1 bs1Var2 = new bs1(o82Var, m15Var2, (byte) 3);
            try {
                n22Var.k = m15Var2;
                n22Var.l = bs1Var2;
                n22Var.n = 1;
                Object objF0 = e12Var.f0(bs1Var2, n22Var);
                Object obj2 = e31.k;
                if (objF0 == obj2) {
                    return obj2;
                }
                m15Var = m15Var2;
            } catch (h e3) {
                m15Var = m15Var2;
                e2 = e3;
                bs1Var = bs1Var2;
                if (e2.k == bs1Var) {
                    throw e2;
                }
                et2.s(n22Var.getContext());
            }
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bs1Var = n22Var.l;
            m15Var = n22Var.k;
            try {
                et2.M(obj);
            } catch (h e4) {
                e2 = e4;
                if (e2.k == bs1Var) {
                    throw e2;
                }
                et2.s(n22Var.getContext());
            }
        }
        Object obj3 = m15Var.k;
        if (obj3 != nv5Var) {
            return obj3;
        }
        zu3.n("Expected at least one element matching the predicate");
        return null;
    }

    public static final u21 u(u21 u21Var, u21 u21Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) u21Var.S(new tv0((byte) 21), bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) u21Var2.S(new tv0((byte) 21), bool)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return u21Var.T(u21Var2);
        }
        tv0 tv0Var = new tv0((byte) 19);
        iq1 iq1Var = iq1.k;
        u21 u21Var3 = (u21) u21Var.S(tv0Var, iq1Var);
        Object objS = u21Var2;
        if (zBooleanValue2) {
            objS = u21Var2.S(new tv0((byte) 20), iq1Var);
        }
        return u21Var3.T((u21) objS);
    }

    public static final et3 v(qm5 qm5Var, k82 k82Var) {
        Trace.beginSection("getAllUncoveredSemanticsNodesToIntObjectMap");
        try {
            nm5 nm5VarA = qm5Var.a();
            i63 i63Var = nm5VarA.c;
            if (i63Var.J() && i63Var.I()) {
                c15 c15VarG = nm5VarA.g();
                et3 et3Var = new et3(48);
                d45 d45Var = new d45((byte) 28);
                d45Var.u(ao2.A(c15VarG));
                y(k82Var, et3Var, new d45((byte) 28), d45Var, nm5VarA, nm5VarA);
                return et3Var;
            }
            et3 et3Var2 = un2.a;
            et3Var2.getClass();
            return et3Var2;
        } finally {
            Trace.endSection();
        }
    }

    public static final void w(k82 k82Var, et3 et3Var, d45 d45Var, d45 d45Var2, nm5 nm5Var, nm5 nm5Var2) {
        d45 d45Var3 = d45Var;
        Region region = (Region) d45Var3.l;
        d45 d45Var4 = d45Var2;
        Region region2 = (Region) d45Var4.l;
        i63 i63Var = nm5Var2.c;
        i63 i63Var2 = nm5Var2.c;
        if (!i63Var.J() || !i63Var2.I() || region2.isEmpty()) {
            if (nm5Var2.n()) {
                x(et3Var, nm5Var, nm5Var2);
                return;
            }
            return;
        }
        c15 c15VarM = nm5Var2.m();
        if (c15VarM.h()) {
            Object objF = nm5Var2.f();
            if (objF == null) {
                am2 am2Var = i63Var2.P.c;
                c15VarM = fo2.n(am2Var).g(am2Var, false);
            } else {
                kq3 kq3Var = ((kq3) objF).k;
                Object objG = nm5Var2.d.k.g(gm5.b);
                if (objG == null) {
                    objG = null;
                }
                c15VarM = hw2.h(kq3Var, objG != null, false);
            }
        }
        zn2 zn2VarA = ao2.A(c15VarM);
        d45Var3.u(zn2VarA);
        if (region.op(region2, Region.Op.INTERSECT)) {
            int i2 = nm5Var2.f;
            if (i2 == nm5Var.f) {
                i2 = -1;
            }
            Rect bounds = region.getBounds();
            et3Var.h(i2, new pm5(nm5Var2, new zn2(bounds.left, bounds.top, bounds.right, bounds.bottom)));
            List listI = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
            int size = listI.size() - 1;
            while (-1 < size) {
                if (!((Boolean) k82Var.A(listI.get(size))).booleanValue()) {
                    w(k82Var, et3Var, d45Var3, d45Var4, nm5Var, (nm5) listI.get(size));
                }
                size--;
                d45Var3 = d45Var;
                d45Var4 = d45Var2;
            }
            if (G(nm5Var2)) {
                region2.op(zn2VarA.a, zn2VarA.b, zn2VarA.c, zn2VarA.d, Region.Op.DIFFERENCE);
            }
        }
    }

    public static final void x(et3 et3Var, nm5 nm5Var, nm5 nm5Var2) {
        i63 i63Var;
        nm5 nm5VarL = nm5Var2.l();
        c15 c15VarG = (nm5VarL == null || (i63Var = nm5VarL.c) == null || !i63Var.J()) ? i : nm5VarL.g();
        int i2 = nm5Var2.f;
        if (i2 == nm5Var.f) {
            i2 = -1;
        }
        et3Var.h(i2, new pm5(nm5Var2, ao2.A(c15VarG)));
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x0163  */
    /* JADX WARN: Code duplicated, block: B:82:0x0173  */
    /* JADX WARN: Code duplicated, block: B:83:0x0178  */
    public static final void y(k82 k82Var, et3 et3Var, d45 d45Var, d45 d45Var2, nm5 nm5Var, nm5 nm5Var2) {
        int size;
        boolean z;
        c15 c15VarH;
        k82 k82Var2 = k82Var;
        et3 et3Var2 = et3Var;
        int i2 = nm5Var.f;
        Region region = (Region) d45Var.l;
        d45 d45Var3 = d45Var2;
        Region region2 = (Region) d45Var3.l;
        i63 i63Var = nm5Var2.c;
        hm5 hm5Var = nm5Var2.d;
        i63 i63Var2 = nm5Var2.c;
        int i3 = nm5Var2.f;
        boolean z2 = (i63Var.J() && i63Var2.I()) ? false : true;
        if (!region2.isEmpty() || i3 == i2) {
            if (!z2 || nm5Var2.n()) {
                zn2 zn2VarA = ao2.A(nm5Var2.m());
                d45Var.u(zn2VarA);
                if (i3 == i2) {
                    i3 = -1;
                }
                if (!region.op(region2, Region.Op.INTERSECT)) {
                    if (nm5Var2.n()) {
                        x(et3Var2, nm5Var, nm5Var2);
                        return;
                    } else {
                        if (i3 == -1) {
                            Rect bounds = region.getBounds();
                            et3Var2.h(i3, new pm5(nm5Var2, new zn2(bounds.left, bounds.top, bounds.right, bounds.bottom)));
                            return;
                        }
                        return;
                    }
                }
                Rect bounds2 = region.getBounds();
                et3Var2.h(i3, new pm5(nm5Var2, new zn2(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom)));
                List listI = nm5Var2.i((4 & 1) != 0 ? !nm5Var2.b : false, (4 & 2) == 0);
                if (hm5Var.m) {
                    nm5 nm5VarL = nm5Var2.l();
                    while (true) {
                        if (nm5VarL == null) {
                            nm5VarL = null;
                            break;
                        }
                        du3 du3Var = nm5VarL.d.k;
                        if (du3Var.c(rm5.w) || du3Var.c(rm5.v)) {
                            break;
                        } else {
                            nm5VarL = nm5VarL.l();
                        }
                    }
                    if (nm5VarL == null) {
                        z = false;
                    } else {
                        qz3 qz3VarD = nm5Var2.d();
                        if (qz3VarD == null) {
                            qz3VarD = null;
                        } else {
                            if (!qz3VarD.Y0().x) {
                                qz3VarD = null;
                            }
                            if (qz3VarD == null) {
                                qz3VarD = null;
                            }
                        }
                        qz3 qz3VarD2 = nm5VarL.d();
                        if (qz3VarD2 == null) {
                            qz3VarD2 = null;
                        } else {
                            if (!qz3VarD2.Y0().x) {
                                qz3VarD2 = null;
                            }
                            if (qz3VarD2 == null) {
                                qz3VarD2 = null;
                            }
                        }
                        if (qz3VarD == null || qz3VarD2 == null) {
                            z = false;
                        } else {
                            c15 c15VarG = qz3VarD2.g(qz3VarD, false);
                            z = !c15VarG.equals(c15VarG.g(fo2.c(0L, fo2.D(qz3VarD2.m))));
                        }
                    }
                    if (z) {
                        d45 d45Var4 = new d45((byte) 28);
                        Object objF = nm5Var2.f();
                        if (objF == null) {
                            am2 am2Var = i63Var2.P.c;
                            c15VarH = fo2.n(am2Var).g(am2Var, false);
                        } else {
                            kq3 kq3Var = ((kq3) objF).k;
                            Object objG = hm5Var.k.g(gm5.b);
                            c15VarH = hw2.h(kq3Var, (objG == null ? null : objG) != null, false);
                        }
                        d45Var4.u(ao2.A(c15VarH));
                        int size2 = listI.size() - 1;
                        while (-1 < size2) {
                            if (!((Boolean) k82Var2.A(listI.get(size2))).booleanValue()) {
                                w(k82Var2, et3Var2, new d45((byte) 28), d45Var4, nm5Var, (nm5) listI.get(size2));
                            }
                            size2--;
                            et3Var2 = et3Var;
                        }
                    } else {
                        size = listI.size() - 1;
                        while (-1 < size) {
                            if (((Boolean) k82Var2.A(listI.get(size))).booleanValue()) {
                                y(k82Var2, et3Var, d45Var, d45Var3, nm5Var, (nm5) listI.get(size));
                            }
                            size--;
                            k82Var2 = k82Var;
                            d45Var3 = d45Var2;
                        }
                    }
                } else {
                    size = listI.size() - 1;
                    while (-1 < size) {
                        if (((Boolean) k82Var2.A(listI.get(size))).booleanValue()) {
                            y(k82Var2, et3Var, d45Var, d45Var3, nm5Var, (nm5) listI.get(size));
                        }
                        size--;
                        k82Var2 = k82Var;
                        d45Var3 = d45Var2;
                    }
                }
                if (G(nm5Var2)) {
                    region2.op(zn2VarA.a, zn2VarA.b, zn2VarA.c, zn2VarA.d, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final String z(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }
}
