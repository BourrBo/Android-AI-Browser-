package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class lw3 {
    public final Context a;
    public final wv3 b;
    public final cw c;
    public final Activity d;
    public boolean e;
    public final v00 f;
    public final boolean g;

    public lw3(Context context) {
        context.getClass();
        this.a = context;
        this.b = new wv3(this, new o6(this, (byte) 1));
        this.c = new cw(context, (char) 0);
        for (Object obj : hn5.L(context, new tc3((byte) 4))) {
            if (((Context) obj) instanceof Activity) {
                this.d = (Activity) obj;
                byte b = 2;
                this.f = new v00(this, b);
                this.g = true;
                qx3 qx3Var = this.b.s;
                qx3Var.a(new kw3(qx3Var));
                this.b.s.a(new v4(this.a));
                new o36(new o6(this, b));
            }
        }
        obj = null;
        this.d = (Activity) obj;
        byte b2 = 2;
        this.f = new v00(this, b2);
        this.g = true;
        qx3 qx3Var2 = this.b.s;
        qx3Var2.a(new kw3(qx3Var2));
        this.b.s.a(new v4(this.a));
        new o36(new o6(this, b2));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0089  */
    /* JADX WARN: Code duplicated, block: B:18:0x0093  */
    /* JADX WARN: Code duplicated, block: B:20:0x009d  */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e2  */
    public static void a(lw3 lw3Var, Object obj) {
        String strQ;
        aw3 aw3VarF;
        Bundle bundleA;
        String str;
        String strConcat;
        lw3Var.getClass();
        obj.getClass();
        wv3 wv3Var = lw3Var.b;
        wv3Var.getClass();
        obj.getClass();
        Class<?> cls = obj.getClass();
        g35 g35Var = f35.a;
        int iP = fo2.p(qu2.H(g35Var.b(cls)));
        fw3 fw3Var = wv3Var.c;
        if (fw3Var != null) {
            bw3 bw3VarD = wv3.d(iP, fw3Var, null, true);
            if (bw3VarD != null) {
                Map mapB = bw3VarD.b();
                LinkedHashMap linkedHashMap = new LinkedHashMap(il3.T(mapB.size()));
                for (Map.Entry entry : mapB.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((nv3) entry.getValue()).a);
                }
                strQ = fo2.q(obj, linkedHashMap);
            } else {
                zu3.t("Destination with route ", g35Var.b(obj.getClass()).C(), " cannot be found in navigation graph ", wv3Var.c);
            }
            if (wv3Var.c != null) {
                zu3.q("Cannot navigate to ", strQ, ". Navigation graph has not been set for NavController ", wv3Var, ".");
                return;
            }
            fw3 fw3VarH = wv3Var.h();
            aw3VarF = fw3VarH.f(strQ, true, fw3VarH);
            if (aw3VarF != null) {
                zu3.i("Navigation destination that matches route ", strQ, " cannot be found in the navigation graph ", wv3Var.c);
                return;
            }
            bw3 bw3Var = aw3VarF.k;
            bundleA = bw3Var.a(aw3VarF.l);
            if (bundleA == null) {
                bundleA = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
            }
            int i = bw3.o;
            str = (String) bw3Var.l.e;
            if (str != null) {
                strConcat = "android-app://androidx.navigation/".concat(str);
            } else {
                strConcat = "";
            }
            Uri uri = Uri.parse(strConcat);
            uri.getClass();
            Intent intent = new Intent();
            intent.setDataAndType(uri, null);
            intent.setAction(null);
            bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
            wv3Var.j(bw3Var, bundleA, null);
        }
        lw.r("You must call setGraph() before calling getGraph()");
        strQ = null;
        if (wv3Var.c != null) {
            zu3.q("Cannot navigate to ", strQ, ". Navigation graph has not been set for NavController ", wv3Var, ".");
            return;
        }
        fw3 fw3VarH2 = wv3Var.h();
        aw3VarF = fw3VarH2.f(strQ, true, fw3VarH2);
        if (aw3VarF != null) {
            zu3.i("Navigation destination that matches route ", strQ, " cannot be found in the navigation graph ", wv3Var.c);
            return;
        }
        bw3 bw3Var2 = aw3VarF.k;
        bundleA = bw3Var2.a(aw3VarF.l);
        if (bundleA == null) {
            bundleA = ds3.B((gh4[]) Arrays.copyOf(new gh4[0], 0));
        }
        int i2 = bw3.o;
        str = (String) bw3Var2.l.e;
        if (str != null) {
            strConcat = "android-app://androidx.navigation/".concat(str);
        } else {
            strConcat = "";
        }
        Uri uri2 = Uri.parse(strConcat);
        uri2.getClass();
        Intent intent2 = new Intent();
        intent2.setDataAndType(uri2, null);
        intent2.setAction(null);
        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent2);
        wv3Var.j(bw3Var2, bundleA, null);
    }

    public final void b() {
        wv3 wv3Var = this.b;
        if (wv3Var.f.isEmpty()) {
            return;
        }
        bw3 bw3VarF = wv3Var.f();
        bw3VarF.getClass();
        if (wv3Var.k(bw3VarF.l.a, true, false)) {
            wv3Var.b();
        }
    }
}
