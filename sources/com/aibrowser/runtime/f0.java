package com.aibrowser.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f0 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ f0(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return obj == ((g0) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                am4 am4Var = (am4) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb = new StringBuilder(key == am4Var ? "(this Map)" : String.valueOf(key));
                sb.append('=');
                Object value = entry.getValue();
                sb.append(value != am4Var ? String.valueOf(value) : "(this Map)");
                return sb.toString();
            case 2:
                String str = (String) obj;
                str.getClass();
                eu2 eu2Var = (eu2) ((yu2) obj2).get(str);
                Object objF = eu2Var != null ? gu2.f(eu2Var) : null;
                if (objF == null) {
                    objF = lq1.k;
                }
                return new os0(objF, (byte) 0);
            case 3:
                ya3 ya3Var = (ya3) obj;
                ya3Var.getClass();
                List list = ((y8) obj2).a;
                ya3Var.N(list.size(), null, new p8(list, (byte) 0, false), new mv0(802480018, true, new q8(list)));
                return nm6Var;
            case 4:
                gb gbVar = (gb) obj2;
                hb hbVar = (hb) obj;
                if (hbVar.r() != Integer.MAX_VALUE) {
                    if (hbVar.c().b) {
                        hbVar.N();
                    }
                    for (Map.Entry entry2 : hbVar.c().i.entrySet()) {
                        gbVar.a((cb) entry2.getKey(), ((Number) entry2.getValue()).intValue(), hbVar.i());
                    }
                    qz3 qz3Var = hbVar.i().G;
                    qz3Var.getClass();
                    while (!qz3Var.equals(gbVar.a.i())) {
                        for (cb cbVar : gbVar.c(qz3Var).keySet()) {
                            gbVar.a(cbVar, gbVar.d(qz3Var, cbVar), qz3Var);
                        }
                        qz3Var = qz3Var.G;
                        qz3Var.getClass();
                    }
                }
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                sd sdVar = (sd) obj2;
                return new lh(sdVar, sdVar.getTextInputService(), (d31) obj);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return Boolean.valueOf(((w32) obj).l1(((x22) obj2).a));
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                return Boolean.valueOf(((tn2) obj2).a(((nm5) obj).f));
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return Boolean.valueOf(rl3.N((nm5) obj, (Resources) obj2));
            case lo8.a /* 9 */:
                ((um5) obj).a(ll5.a, new kl5(kd2.k, ((l34) obj2).a(), jl5.l, true));
                return nm6Var;
            case lo8.b /* 10 */:
                ArrayList arrayList = (ArrayList) obj2;
                tm4 tm4Var = (tm4) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tm4.i(tm4Var, (um4) arrayList.get(i), 0, 0);
                }
                return nm6Var;
            case 11:
                ((i63) obj2).a0((wc1) obj);
                return nm6Var;
            case lo8.c /* 12 */:
                ew0 ew0Var = (ew0) obj2;
                ew0Var.a.f(true);
                ew0Var.b.f(true);
                return new a10((wd3) obj, ew0Var, (byte) 0);
            case 13:
                return new ze((ff6) obj2, (byte) 5);
            case 14:
                p70 p70Var = (p70) obj2;
                c15 c15Var = (c15) obj;
                if (p70Var.x) {
                    qp2.U(p70Var.S0(), null, null, new w(p70Var, c15Var, null, (byte) 17), 3);
                }
                return nm6Var;
            case xb8.e /* 15 */:
                j80 j80Var = (j80) obj2;
                ((ej1) obj).getClass();
                if (!j80Var.o && !j80Var.p) {
                    j80Var.o = true;
                    j80Var.k.m().a(j80Var);
                    h80 h80Var = j80Var.l;
                    m8 m8Var = new m8(1, j80Var, j80.class, "updateVisibility", "updateVisibility(Z)V", 0, (byte) 6);
                    h80Var.getClass();
                    ga0 ga0Var = h80Var.k;
                    ga0Var.d.add(m8Var);
                    m8Var.A(Boolean.valueOf(ga0Var.a()));
                    j80Var.q = new iv(ga0Var, m8Var, (byte) 2);
                    j80Var.d();
                }
                return new ze(j80Var, (byte) 6);
            case 16:
                ya3 ya3Var2 = (ya3) obj;
                ya3Var2.getClass();
                ya3.M(ya3Var2, fl7.s);
                ya3.M(ya3Var2, new mv0(-1251437697, true, new z50((w80) obj2, (byte) 1)));
                return nm6Var;
            case 17:
                ((Context) obj).getClass();
                WebView webView = ((uk) obj2).B;
                ViewParent parent = webView.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                return webView;
            case 18:
                ((u03) obj).getClass();
                ((fx3) obj2).b.a();
                return nm6Var;
            case 19:
                pa0 pa0Var = (pa0) obj2;
                String str2 = (String) obj;
                str2.getClass();
                String host = Uri.parse(pa0Var.c.a).getHost();
                kg5 kg5Var = (qp2.o(host, "duckduckgo.com") || qp2.o(host, "www.duckduckgo.com")) ? kg5.q : kg5.p;
                uk ukVar = pa0Var.d;
                if (ukVar != null) {
                    ukVar.j(kg5Var.a(str2, null));
                }
                return nm6Var;
            case 20:
                Activity activity = (Activity) obj2;
                View view = (View) obj;
                view.getClass();
                if (activity != null) {
                    activity.setPictureInPictureParams(uc0.S(view));
                }
                return nm6Var;
            case 21:
                ((j15) obj2).k = 0.0f;
                return nm6Var;
            case 22:
                ((lq5) ((rr) obj2).m).B(null);
                return nm6Var;
            case 23:
                ((yr5) obj2).l.g(null, false);
                return nm6Var;
            case 24:
                CancellationSignal cancellationSignal = (CancellationSignal) obj2;
                if (((Throwable) obj) != null) {
                    cancellationSignal.cancel();
                }
                return nm6Var;
            case 25:
                ((y96) obj2).s();
                return nm6Var;
            case 26:
                ((IOException) obj).getClass();
                TimeZone timeZone = mz6.a;
                ((li1) obj2).u = true;
                return nm6Var;
            case 27:
                ((mi1) obj2).v = true;
                return nm6Var;
            case 28:
                al1 al1Var = (al1) obj2;
                fl1 fl1Var = (fl1) obj;
                if (!fl1Var.k.x) {
                    return ch6.l;
                }
                hl1 hl1Var = fl1Var.A;
                if (hl1Var != null) {
                    hl1Var.E0(al1Var);
                }
                fl1Var.A = null;
                fl1Var.z = null;
                return ch6.k;
            default:
                ap4 ap4Var = (ap4) obj;
                ((sc0) obj2).invoke(ap4Var, Float.valueOf(Float.intBitsToFloat((int) (qu2.C(ap4Var, false) >> 32))));
                ap4Var.a();
                return nm6Var;
        }
    }
}
