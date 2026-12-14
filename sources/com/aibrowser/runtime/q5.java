package com.aibrowser.runtime;

import android.app.DownloadManager;
import android.content.ContentResolver;
import android.content.Context;
import com.aibrowser.core.database.AiBrowserDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q5 implements sx4 {
    public static e65 a() {
        return new e65();
    }

    public static h9 b(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        h9 h9VarN = aiBrowserDatabase.n();
        hq2.m(h9VarN);
        return h9VarN;
    }

    public static za1 c() {
        za1 za1Var = ui1.a;
        hq2.m(za1Var);
        return za1Var;
    }

    public static nt d() {
        return new nt();
    }

    public static r50 e(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        r50 r50VarO = aiBrowserDatabase.o();
        hq2.m(r50VarO);
        return r50VarO;
    }

    public static qi0 f(Context context) {
        return new qi0(new File(context.getCacheDir(), "http"));
    }

    public static ContentResolver g(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        contentResolver.getClass();
        return contentResolver;
    }

    public static fk1 h(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        fk1 fk1VarP = aiBrowserDatabase.p();
        hq2.m(fk1VarP);
        return fk1VarP;
    }

    public static DownloadManager i(Context context) {
        Object systemService = context.getSystemService((Class<Object>) DownloadManager.class);
        systemService.getClass();
        return (DownloadManager) systemService;
    }

    public static xe2 j(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        xe2 xe2VarQ = aiBrowserDatabase.q();
        hq2.m(xe2VarQ);
        return xe2VarQ;
    }

    public static m24 k(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        m24 m24VarR = aiBrowserDatabase.r();
        hq2.m(m24VarR);
        return m24VarR;
    }

    public static r34 l(qi0 qi0Var, uq0 uq0Var) {
        qi0Var.getClass();
        q34 q34Var = new q34();
        q34Var.l = qi0Var;
        q34Var.c.add(uq0Var);
        TimeUnit.SECONDS.getClass();
        q34Var.z = mz6.b(10L);
        q34Var.A = mz6.b(10L);
        q34Var.y = mz6.b(15L);
        q34Var.f = true;
        return new r34(q34Var);
    }

    public static cj4 m(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        cj4 cj4VarS = aiBrowserDatabase.s();
        hq2.m(cj4VarS);
        return cj4VarS;
    }

    public static p05 n(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        p05 p05VarT = aiBrowserDatabase.t();
        hq2.m(p05VarT);
        return p05VarT;
    }

    public static h65 o(r34 r34Var) {
        r34Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        yh2 yh2Var = new yh2();
        yh2Var.d(null, "https://duckduckgo.com/");
        zh2 zh2VarB = yh2Var.b();
        ArrayList arrayList3 = zh2VarB.f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            zu3.v("baseUrl must end in /: ", zh2VarB);
            return null;
        }
        rg rgVar = in4.a;
        zs8 zs8Var = in4.c;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List listU = zs8Var.U(rgVar);
        arrayList4.addAll(listU);
        List listC0 = zs8Var.c0();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listC0.size());
        arrayList5.add(new ce0((byte) 0));
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listC0);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listU.size();
        return new h65(r34Var, zh2VarB, listUnmodifiableList, listUnmodifiableList2);
    }

    public static ag5 p(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        ag5 ag5VarU = aiBrowserDatabase.u();
        hq2.m(ag5VarU);
        return ag5VarU;
    }

    public static og5 q(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        og5 og5VarV = aiBrowserDatabase.v();
        hq2.m(og5VarV);
        return og5VarV;
    }

    public static cj5 r(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        cj5 cj5VarX = aiBrowserDatabase.x();
        hq2.m(cj5VarX);
        return cj5VarX;
    }

    public static e46 s(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        e46 e46VarY = aiBrowserDatabase.y();
        hq2.m(e46VarY);
        return e46VarY;
    }

    public static g46 t(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        g46 g46VarZ = aiBrowserDatabase.z();
        hq2.m(g46VarZ);
        return g46VarZ;
    }

    public static bu6 u(AiBrowserDatabase aiBrowserDatabase) {
        aiBrowserDatabase.getClass();
        bu6 bu6VarA = aiBrowserDatabase.A();
        hq2.m(bu6VarA);
        return bu6VarA;
    }
}
