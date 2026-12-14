package com.aibrowser.runtime;

import android.os.Looper;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vl7 {
    public static ClassLoader a;
    public static Thread b;
    public static final mv0 c = new mv0(-764907660, false, new nv0((byte) 21));
    public static final mv0 d = new mv0(-1798526175, false, new nv0((byte) 22));
    public static final mv0 e = new mv0(2016738715, false, new nv0((byte) 23));
    public static final mv0 f = new mv0(406262797, false, new nv0((byte) 24));
    public static final mv0 g = new mv0(1483072969, false, new gk((byte) 29));
    public static final mv0 h = new mv0(-765787726, false, new xv0((byte) 0));
    public static final mv0 i = new mv0(-1427377199, false, new xv0((byte) 1));
    public static final mv0 j = new mv0(1392262963, false, new nv0((byte) 25));
    public static final mv0 k = new mv0(897642056, false, new nv0((byte) 26));

    public static final zz2 a(k1 k1Var, he heVar, Object obj) {
        obj.getClass();
        zz2 zz2VarE = k1Var.e(heVar, obj);
        if (zz2VarE != null) {
            return zz2VarE;
        }
        gy2 gy2VarB = f35.a.b(obj.getClass());
        gy2 gy2VarG = k1Var.g();
        gy2VarG.getClass();
        String strC = gy2VarB.C();
        if (strC == null) {
            strC = String.valueOf(gy2VarB);
        }
        t38.b(gy2VarG, strC);
        throw null;
    }

    public static final zz2 b(k1 k1Var, kx0 kx0Var, String str) {
        zz2 zz2VarF = k1Var.f(kx0Var, str);
        if (zz2VarF != null) {
            return zz2VarF;
        }
        t38.b(k1Var.g(), str);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ac A[Catch: all -> 0x00a8, PHI: r1
  0x00ac: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v16 java.lang.Thread) binds: [B:7:0x000a, B:47:0x00a4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x00a2, B:62:0x00d3, B:12:0x001f, B:52:0x00ab, B:53:0x00ac, B:65:0x00d7, B:54:0x00ad, B:60:0x00d1, B:59:0x00b7, B:13:0x0020, B:15:0x002d, B:25:0x0047, B:26:0x004e, B:28:0x0059, B:34:0x006e, B:35:0x0075, B:43:0x0086, B:44:0x00a0, B:18:0x003c), top: B:77:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader c() {
        ClassLoader classLoader;
        SecurityException e2;
        Thread thread;
        ThreadGroup threadGroup;
        classLoader = a;
        if (classLoader == null) {
            Thread thread2 = b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = b.getContextClassLoader();
                    } catch (SecurityException e3) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e3.getMessage());
                    }
                }
                classLoader = contextClassLoader;
                a = classLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i2 = 0;
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i3];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i2 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i2];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i2++;
                                }
                                if (thread == null) {
                                    try {
                                        hy hyVar = new hy(threadGroup, "GmsDynamite");
                                        try {
                                            hyVar.setContextClassLoader(null);
                                            hyVar.start();
                                            thread = hyVar;
                                        } catch (SecurityException e4) {
                                            e2 = e4;
                                            thread = hyVar;
                                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e2.getMessage());
                                        }
                                    } catch (SecurityException e5) {
                                        e2 = e5;
                                    }
                                }
                            } catch (SecurityException e6) {
                                e2 = e6;
                                thread = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    thread2 = thread;
                }
                b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = b.getContextClassLoader();
                    }
                }
                classLoader = contextClassLoader;
                a = classLoader;
            }
        }
        return classLoader;
    }
}
