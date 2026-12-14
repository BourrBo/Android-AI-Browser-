package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ph implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ ph(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
        this.l = obj4;
        this.p = obj5;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Object a65Var;
        Object a65Var2;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj = this.p;
        Object obj2 = this.o;
        Object obj3 = this.l;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                ((cq4) obj5).o((z72) obj4, (fq4) obj2, (String) obj3, (p53) obj);
                break;
            case 1:
                uk ukVar = (uk) obj5;
                k82 k82Var = (k82) obj4;
                String str = (String) obj3;
                d31 d31Var = (d31) obj2;
                xg xgVar = (xg) obj;
                if (ukVar != null) {
                    qp2.U(d31Var, null, null, new z6(ukVar, xgVar, k82Var, str, null, (byte) 4), 3);
                } else {
                    k82Var.A(str);
                }
                break;
            case 2:
                uk ukVar2 = (uk) obj2;
                zs5 zs5Var = (zs5) obj3;
                r46 r46Var = (r46) obj;
                try {
                    ((g84) obj5).a((String[]) obj4);
                    a65Var = nm6Var;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                if (b65.a(a65Var) != null) {
                    if (ukVar2 != null) {
                        ukVar2.m(zs5Var.a, false);
                    }
                    r46.k(r46Var, null, null, 5);
                }
                break;
            default:
                ku3 ku3Var = (ku3) obj4;
                String str2 = (String) obj3;
                g84 g84Var = (g84) obj;
                Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
                intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
                intent.putExtra("android.speech.extra.LANGUAGE", Locale.getDefault().toLanguageTag());
                intent.putExtra("android.speech.extra.PROMPT", (String) obj2);
                intent.putExtra("android.speech.extra.MAX_RESULTS", 1);
                intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
                if (intent.resolveActivity(((Context) obj5).getPackageManager()) != null) {
                    try {
                        g84Var.a(intent);
                        a65Var2 = nm6Var;
                    } catch (Throwable th2) {
                        a65Var2 = new a65(th2);
                    }
                    if (b65.a(a65Var2) != null) {
                        ((k82) ku3Var.getValue()).A(str2);
                    }
                } else {
                    ((k82) ku3Var.getValue()).A(str2);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ ph(Object obj, Object obj2, String str, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = str;
        this.o = obj3;
        this.p = obj4;
    }
}
