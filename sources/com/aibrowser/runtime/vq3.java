package com.aibrowser.runtime;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vq3 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final ra5 a(Class cls) {
        e6 e6VarK;
        rn4 rn4VarK;
        cls.getClass();
        ClassLoader classLoaderD = p15.d(cls);
        wt6 wt6Var = new wt6(classLoaderD);
        ConcurrentHashMap concurrentHashMap = a;
        WeakReference weakReference = (WeakReference) concurrentHashMap.get(wt6Var);
        if (weakReference != null) {
            ra5 ra5Var = (ra5) weakReference.get();
            if (ra5Var != null) {
                return ra5Var;
            }
            concurrentHashMap.remove(wt6Var, weakReference);
        }
        zs8 zs8Var = zs8.r;
        fr2 fr2Var = new fr2(classLoaderD, (byte) 17);
        ClassLoader classLoader = nm6.class.getClassLoader();
        classLoader.getClass();
        fr2 fr2Var2 = new fr2(classLoader, (byte) 17);
        ln3 ln3Var = new ln3(classLoaderD, (byte) 7);
        zs8 zs8Var2 = zs8.u;
        ci3 ci3Var = new ci3("DeserializationComponentsForJava.ModuleData");
        zv2 zv2Var = new zv2(ci3Var);
        yq3 yq3Var = new yq3(cv3.g("<" + ("runtime module for " + classLoaderD) + '>'), ci3Var, zv2Var, 56);
        xr5 xr5Var = ci3Var.a;
        xr5Var.lock();
        try {
            if (zv2Var.a != null) {
                throw new AssertionError("Built-ins module is already set: " + zv2Var.a + " (attempting to reset to " + yq3Var + ")");
            }
            zv2Var.a = yq3Var;
            xr5Var.unlock();
            zv2Var.f = new xv2(yq3Var, (byte) 0);
            lg1 lg1Var = new lg1();
            fr2 fr2Var3 = new fr2((byte) 22, false);
            o oVar = new o(ci3Var, yq3Var);
            vj8 vj8Var = vj8.u;
            y43 y43Var = new y43(1, 9, 0);
            gs2 gs2Var = fs2.d;
            y43 y43Var2 = gs2Var.b;
            s45 s45Var = (y43Var2 == null || y43Var2.n - y43Var.n > 0) ? gs2Var.a : gs2Var.c;
            s45Var.getClass();
            xk xkVar = new xk(new qv2(s45Var, s45Var == s45.WARN ? null : s45Var), new m(y43Var, (byte) 16));
            pb5 pb5Var = new pb5(ci3Var);
            l35 l35Var = new l35(yq3Var, oVar);
            qn qnVar = new qn(xkVar);
            new zs8((byte) 24);
            nr5 nr5Var = new nr5();
            az3.b.getClass();
            bz3 bz3Var = zy3.b;
            wt6 wt6Var2 = wt6Var;
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            t83 t83Var = new t83(new is2(ci3Var, ln3Var, fr2Var, lg1Var, pb5Var, fr2Var3, vj8Var, yq3Var, l35Var, qnVar, nr5Var, bz3Var, xkVar, new sr8((byte) 21)));
            uo3 uo3Var = uo3.g;
            uo3Var.getClass();
            ba1 ba1Var = new ba1(fr2Var, lg1Var, (byte) 25);
            lc lcVar = new lc();
            lcVar.k = fr2Var;
            lcVar.l = ci3Var.b(new m(lcVar, (byte) 0));
            lcVar.m = yq3Var;
            lcVar.n = oVar;
            lcVar.o = new eh0(yq3Var, oVar);
            lcVar.p = uo3.g;
            lcVar.p = uo3Var;
            List listV = qp2.V(sb1.a);
            y23 y23Var = yq3Var.n;
            zv2 zv2Var2 = y23Var instanceof zv2 ? (zv2) y23Var : null;
            qe0 qe0Var = qe0.q;
            if (zv2Var2 == null || (e6VarK = zv2Var2.K()) == null) {
                e6VarK = vj8.m;
            }
            if (zv2Var2 == null || (rn4VarK = zv2Var2.K()) == null) {
                rn4VarK = zs8.t;
            }
            wf1 wf1Var = new wf1(ci3Var, yq3Var, ba1Var, lcVar, t83Var, zs8Var2, qe0Var, lq1.k, oVar, e6VarK, rn4VarK, ux2.a, bz3Var, new pb5(ci3Var), listV, zs8Var);
            lg1Var.a = wf1Var;
            fr2Var3.l = new fr2(t83Var, (byte) 0);
            cw2 cw2VarK = zv2Var.K();
            cw2 cw2VarK2 = zv2Var.K();
            pb5 pb5Var2 = new pb5(ci3Var);
            cw2VarK.getClass();
            cw2VarK2.getClass();
            ew2 ew2Var = new ew2(ci3Var, fr2Var2, yq3Var);
            sj3 sj3Var = new sj3(ew2Var, (byte) 17);
            ie0 ie0Var = ie0.m;
            ew2Var.c = new wf1(ci3Var, yq3Var, sj3Var, new eh0(yq3Var, oVar, ie0Var), ew2Var, qp2.W(new ge0(ci3Var, yq3Var), new wv2(ci3Var, yq3Var)), oVar, cw2VarK, cw2VarK2, ie0Var.a, bz3Var, pb5Var2, 262144);
            yq3Var.q = new ri1(ix.d1(new yq3[]{yq3Var}));
            yq3Var.r = new mx0(qp2.W(t83Var, ew2Var), "CompositeProvider@RuntimeModuleData for " + yq3Var);
            ra5 ra5Var2 = new ra5(wf1Var, new oz5(lg1Var, fr2Var));
            while (true) {
                wt6 wt6Var3 = wt6Var2;
                ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                WeakReference weakReference2 = (WeakReference) concurrentHashMap3.putIfAbsent(wt6Var3, new WeakReference(ra5Var2));
                if (weakReference2 == null) {
                    return ra5Var2;
                }
                ra5 ra5Var3 = (ra5) weakReference2.get();
                if (ra5Var3 != null) {
                    return ra5Var3;
                }
                concurrentHashMap3.remove(wt6Var3, weakReference2);
                wt6Var2 = wt6Var3;
                concurrentHashMap2 = concurrentHashMap3;
            }
        } catch (Throwable th) {
            try {
                ci3Var.b.getClass();
                throw th;
            } catch (Throwable th2) {
                xr5Var.unlock();
                throw th2;
            }
        }
    }
}
