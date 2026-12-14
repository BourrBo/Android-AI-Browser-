package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w64 {
    public static final tx1[] a = new tx1[0];
    public static final tx1 b;
    public static final tx1 c;
    public static final tx1 d;
    public static final sk7 e;

    static {
        tx1 tx1Var = new tx1("vision.barcode", 1L);
        b = tx1Var;
        tx1 tx1Var2 = new tx1("vision.custom.ica", 1L);
        tx1 tx1Var3 = new tx1("vision.face", 1L);
        tx1 tx1Var4 = new tx1("vision.ica", 1L);
        tx1 tx1Var5 = new tx1("vision.ocr", 1L);
        c = tx1Var5;
        tx1 tx1Var6 = new tx1("mlkit.langid", 1L);
        tx1 tx1Var7 = new tx1("mlkit.nlclassifier", 1L);
        tx1 tx1Var8 = new tx1("tflite_dynamite", 1L);
        tx1 tx1Var9 = new tx1("mlkit.barcode.ui", 1L);
        d = tx1Var9;
        tx1 tx1Var10 = new tx1("mlkit.smartreply", 1L);
        yf yfVar = new yf((byte) 9);
        yfVar.p("barcode", tx1Var);
        yfVar.p("custom_ica", tx1Var2);
        yfVar.p("face", tx1Var3);
        yfVar.p("ica", tx1Var4);
        yfVar.p("ocr", tx1Var5);
        yfVar.p("langid", tx1Var6);
        yfVar.p("nlclassifier", tx1Var7);
        yfVar.p("tflite_dynamite", tx1Var8);
        yfVar.p("barcode_ui", tx1Var9);
        yfVar.p("smart_reply", tx1Var10);
        tj7 tj7Var = (tj7) yfVar.n;
        if (tj7Var != null) {
            throw tj7Var.a();
        }
        sk7 sk7VarA = sk7.a(yfVar.l, (Object[]) yfVar.m, yfVar);
        tj7 tj7Var2 = (tj7) yfVar.n;
        if (tj7Var2 != null) {
            throw tj7Var2.a();
        }
        e = sk7VarA;
        yf yfVar2 = new yf((byte) 9);
        yfVar2.p("com.google.android.gms.vision.barcode", tx1Var);
        yfVar2.p("com.google.android.gms.vision.custom.ica", tx1Var2);
        yfVar2.p("com.google.android.gms.vision.face", tx1Var3);
        yfVar2.p("com.google.android.gms.vision.ica", tx1Var4);
        yfVar2.p("com.google.android.gms.vision.ocr", tx1Var5);
        yfVar2.p("com.google.android.gms.mlkit.langid", tx1Var6);
        yfVar2.p("com.google.android.gms.mlkit.nlclassifier", tx1Var7);
        yfVar2.p("com.google.android.gms.tflite_dynamite", tx1Var8);
        yfVar2.p("com.google.android.gms.mlkit_smartreply", tx1Var10);
        tj7 tj7Var3 = (tj7) yfVar2.n;
        if (tj7Var3 != null) {
            throw tj7Var3.a();
        }
        sk7.a(yfVar2.l, (Object[]) yfVar2.m, yfVar2);
        tj7 tj7Var4 = (tj7) yfVar2.n;
        if (tj7Var4 != null) {
            throw tj7Var4.a();
        }
    }

    public static void a(Context context, String str) {
        lj7 lj7Var = rj7.n;
        Object[] objArr = {str};
        ao2.F(1, objArr);
        gk7 gk7Var = new gk7(1, objArr);
        kc2.b.getClass();
        if (oc2.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", gk7Var));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        int i = gk7Var.p;
        tx1[] tx1VarArr = new tx1[i];
        for (int i2 = 0; i2 < i; i2++) {
            tx1 tx1Var = (tx1) e.get(gk7Var.get(i2));
            ip2.i(tx1Var);
            tx1VarArr[i2] = tx1Var;
        }
        b(context, tx1VarArr);
    }

    public static void b(Context context, final tx1[] tx1VarArr) {
        pt8 pt8VarC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new v64() { // from class: com.aibrowser.runtime.cm8
            @Override // com.aibrowser.runtime.v64
            public final tx1[] a() {
                tx1[] tx1VarArr2 = w64.a;
                return tx1VarArr;
            }
        });
        if (arrayList.isEmpty()) {
            lw.n("APIs must not be empty.");
            return;
        }
        u07 u07Var = new u07(context, u07.j, eo.a, ic2.b);
        so soVarA = so.a(arrayList, true);
        if (soVarA.k.isEmpty()) {
            ar3 ar3Var = new ar3(0, false);
            pt8VarC = new pt8();
            pt8VarC.g(ar3Var);
        } else {
            k56 k56Var = new k56();
            k56Var.a = new tx1[]{ev7.a};
            k56Var.b = true;
            k56Var.c = (short) 27304;
            k56Var.d = new ev6(u07Var, soVarA);
            pt8VarC = u07Var.c(0, k56Var.a());
        }
        nr5 nr5Var = new nr5();
        pt8VarC.getClass();
        pt8VarC.b.a(new y28(m56.a, nr5Var));
        pt8VarC.k();
    }
}
