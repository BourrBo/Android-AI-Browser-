package com.aibrowser.runtime;

import android.graphics.Typeface;
import android.util.LongSparseArray;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ke implements Runnable {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ke(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.k;
        Object obj = this.m;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                le.b((ne) obj2, (LongSparseArray) obj);
                return;
            case 1:
                uk ukVar = (uk) obj2;
                String str = (String) obj;
                boolean z = ukVar.g;
                WebView webView = ukVar.B;
                if (z) {
                    return;
                }
                String userAgentString = webView.getSettings().getUserAgentString();
                if (userAgentString == null) {
                    userAgentString = "";
                }
                ukVar.h(str, userAgentString, webView.getUrl());
                return;
            case 2:
                WebView webView2 = (WebView) obj;
                if (((uk) obj2).u.remove(webView2)) {
                    webView2.destroy();
                    return;
                }
                return;
            case 3:
                kp kpVar = (kp) obj2;
                try {
                    ((Runnable) obj).run();
                    return;
                } finally {
                    kpVar.a();
                }
            case 4:
                ((ek5) ((fk5) obj2)).g((x44) obj, nm6.a);
                return;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                ((ao4) obj2).a.getContentResolver().unregisterContentObserver((zn4) obj);
                return;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                ((uq) obj2).v((Typeface) obj);
                return;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                sf6 sf6Var = (sf6) obj;
                try {
                    ((Runnable) obj2).run();
                    return;
                } finally {
                    sf6Var.a();
                }
            default:
                fy6 fy6Var = (fy6) obj2;
                rd3 rd3Var = (rd3) obj;
                if (fy6Var.m) {
                    return;
                }
                fy6Var.n = rd3Var;
                rd3Var.a(fy6Var);
                return;
        }
    }
}
