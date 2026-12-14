package com.aibrowser.runtime;

import android.content.Context;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.speech.tts.TextToSpeech;
import com.aibrowser.feature.settings.AppLockPromptActivity;
import com.google.ai.edge.litertlm.R;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n8 extends j92 implements z72 {
    public final /* synthetic */ byte r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(tv tvVar, byte b) {
        super(0, tvVar, tv.class, "refreshLock", "refreshLock()V", 0);
        this.r = b;
        switch (b) {
            case 26:
                super(0, tvVar, tv.class, "requestReset", "requestReset()V", 0);
                break;
            case 27:
                super(0, tvVar, tv.class, "cancelReset", "cancelReset()V", 0);
                break;
            case 28:
                super(0, tvVar, tv.class, "executeConfirmedReset", "executeConfirmedReset()V", 0);
                break;
            default:
                break;
        }
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        Object value;
        Object value2;
        Object value3;
        int i;
        Object a65Var;
        byte b = 0;
        g11 g11Var = null;
        switch (this.r) {
            case 0:
                ((e9) this.l).g();
                return nm6.a;
            case 1:
                e9 e9Var = (e9) this.l;
                vx5 vx5Var = e9Var.g;
                if (vx5Var != null) {
                    vx5Var.a(null);
                }
                e9Var.g = null;
                xy5 xy5Var = e9Var.f;
                do {
                    value = xy5Var.getValue();
                } while (!xy5Var.h(value, y8.a((y8) value, null, null, null, null, null, false, null, 191)));
                return nm6.a;
            case 2:
                xg xgVar = (xg) this.l;
                xgVar.e = null;
                TextToSpeech textToSpeech = xgVar.b;
                if (textToSpeech != null) {
                    textToSpeech.stop();
                }
                return nm6.a;
            case 3:
                ha haVar = (ha) this.l;
                vx5 vx5Var2 = haVar.d;
                if (vx5Var2 != null) {
                    vx5Var2.a(null);
                }
                haVar.d = null;
                xy5 xy5Var2 = haVar.c;
                do {
                    value2 = xy5Var2.getValue();
                } while (!xy5Var2.h(value2, fa.a((fa) value2, null, null, false, null, 11)));
                return nm6.a;
            case 4:
                ha haVar2 = (ha) this.l;
                xy5 xy5Var3 = haVar2.c;
                o9 o9Var = ((fa) xy5Var3.getValue()).a;
                if (o9Var != null && !((fa) xy5Var3.getValue()).c) {
                    do {
                        value3 = xy5Var3.getValue();
                    } while (!xy5Var3.h(value3, fa.a((fa) value3, null, "", true, null, 1)));
                    haVar2.d = qp2.U(b91.D(haVar2), null, null, new y(haVar2, o9Var, null, (byte) 1), 3);
                }
                return nm6.a;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                wj2 wj2Var = (wj2) this.l;
                synchronized (wj2Var) {
                    if (ru6.b("MULTI_PROFILE") && (i = wj2Var.b) != 0) {
                        int i2 = i - 1;
                        wj2Var.b = i2;
                        if (i2 == 0) {
                            try {
                                qu6 qu6Var = ru6.e;
                                if (!qu6Var.a()) {
                                    throw ru6.a();
                                }
                                ln3 ln3Var = ln3.m;
                                if (ln3Var == null) {
                                    ln3Var = new ln3(tu6.a.getProfileStore());
                                    ln3.m = ln3Var;
                                }
                                String str = wj2Var.a;
                                if (!qu6Var.a()) {
                                    throw ru6.a();
                                }
                                ((ProfileStoreBoundaryInterface) ln3Var.l).deleteProfile(str);
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return nm6.a;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                AppLockPromptActivity appLockPromptActivity = (AppLockPromptActivity) this.l;
                int i3 = AppLockPromptActivity.R;
                appLockPromptActivity.l();
                return nm6.a;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                wt wtVar = (wt) this.l;
                hi4 hi4Var = wtVar.b;
                hi4 hi4Var2 = wtVar.a;
                if (!((Boolean) hi4Var.getValue()).booleanValue() && !((Boolean) wtVar.c.getValue()).booleanValue() && qp2.o((String) hi4Var2.getValue(), "RESET BROWSER")) {
                    hi4Var2.setValue("");
                    wtVar.b.setValue(Boolean.TRUE);
                }
                return nm6.a;
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                up5 up5Var = (up5) this.l;
                up5Var.getClass();
                qp2.U(b91.D(up5Var), null, g31.n, new qp5(up5Var, g11Var, b), 1);
                return nm6.a;
            case lo8.a /* 9 */:
                ((tb3) this.l).d();
                return nm6.a;
            case lo8.b /* 10 */:
                ((ba0) this.l).a();
                return nm6.a;
            case 11:
                pa0 pa0Var = (pa0) this.l;
                q90 q90Var = pa0Var.c;
                if (!uc0.W(pa0Var.a, q90Var.a, q90Var.b, pa0Var.j)) {
                    r46.k(pa0Var.e, pa0Var.f, null, 6);
                }
                return nm6.a;
            case lo8.c /* 12 */:
                pa0 pa0Var2 = (pa0) this.l;
                if (!uc0.U(pa0Var2.a, pa0Var2.c.a, pa0Var2.j)) {
                    r46.k(pa0Var2.e, pa0Var2.f, null, 6);
                }
                return nm6.a;
            case 13:
                Object obj = nm6.a;
                pa0 pa0Var3 = (pa0) this.l;
                Context context = pa0Var3.a;
                uk ukVar = pa0Var3.d;
                String string = pa0Var3.c.b;
                j84 j84Var = pa0Var3.k;
                try {
                    if (ukVar == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    if (j06.o0(string)) {
                        string = context.getString(R.string.browser_print_document);
                        string.getClass();
                    }
                    Object systemService = context.getSystemService((Class<Object>) PrintManager.class);
                    systemService.getClass();
                    ukVar.b();
                    PrintDocumentAdapter printDocumentAdapterCreatePrintDocumentAdapter = ukVar.B.createPrintDocumentAdapter(j06.J0(80, string));
                    printDocumentAdapterCreatePrintDocumentAdapter.getClass();
                    j84Var.getClass();
                    j84Var.b(new p6((PrintManager) systemService, string, printDocumentAdapterCreatePrintDocumentAdapter, (byte) 23));
                    a65Var = obj;
                    if (a65Var instanceof a65) {
                        r46.k(pa0Var3.e, pa0Var3.f, null, 6);
                    }
                    return obj;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                break;
            case 14:
                pa0 pa0Var4 = (pa0) this.l;
                uk ukVar2 = pa0Var4.d;
                if (ukVar2 != null) {
                    r46 r46Var = pa0Var4.e;
                    k24 k24Var = pa0Var4.i;
                    String str2 = k24Var.a;
                    String str3 = k24Var.b;
                    str2.getClass();
                    str3.getClass();
                    wc0 wc0Var = ((m46) r46Var.o.k.getValue()).b;
                    if (wc0Var != null) {
                        if (wc0Var.g || qp2.o(wc0Var.b, "about:blank")) {
                            r46.k(r46Var, str3, null, 6);
                        } else {
                            qp2.U(b91.D(r46Var), null, null, new a7(r46Var, ukVar2, wc0Var, str2, str3, (g11) null), 3);
                        }
                    }
                }
                return nm6.a;
            case xb8.e /* 15 */:
                r46 r46Var2 = (r46) this.l;
                wc0 wc0Var2 = ((m46) r46Var2.o.k.getValue()).b;
                if (wc0Var2 != null && !wc0Var2.g && !qp2.o(wc0Var2.b, "about:blank")) {
                    qp2.U(b91.D(r46Var2), null, null, new oa5(r46Var2, wc0Var2, (g11) null, (byte) 7), 3);
                }
                return nm6.a;
            case 16:
                xg xgVar2 = (xg) this.l;
                xgVar2.e = null;
                TextToSpeech textToSpeech2 = xgVar2.b;
                if (textToSpeech2 != null) {
                    textToSpeech2.stop();
                }
                return nm6.a;
            case 17:
                r46 r46Var3 = (r46) this.l;
                r46Var3.k.i(null);
                qp2.U(b91.D(r46Var3), null, null, new n46(r46Var3, null, (byte) 1), 3);
                return nm6.a;
            case 18:
                ((hr0) this.l).getClass();
                return gn2.a.I();
            case 19:
                return ((n66) this.l).T();
            case 20:
                ((tb3) this.l).d();
                return nm6.a;
            case 21:
                cf2 cf2Var = (cf2) this.l;
                cf2Var.getClass();
                qp2.U(b91.D(cf2Var), null, null, new sc((byte) 6, null, cf2Var), 3);
                return nm6.a;
            case 22:
                ((tb3) this.l).d();
                return nm6.a;
            case 23:
                ((cg2) this.l).b.c("privacy_notice_visible", Boolean.FALSE);
                return nm6.a;
            case 24:
                return ((kv) this.l).a();
            case 25:
                tv tvVar = (tv) this.l;
                tvVar.getClass();
                qp2.U(b91.D(tvVar), null, g31.n, new pv(tvVar, null, (byte) 5), 1);
                return nm6.a;
            case 26:
                tv tvVar2 = (tv) this.l;
                jr jrVar = tvVar2.q;
                if (jrVar != jr.l && jrVar != jr.m) {
                    tvVar2.o = true;
                    tvVar2.g();
                    qp2.U(b91.D(tvVar2), null, g31.n, new pv(tvVar2, null, (byte) 6), 1);
                }
                return nm6.a;
            case 27:
                tv tvVar3 = (tv) this.l;
                jr jrVar2 = tvVar3.q;
                if (jrVar2 != jr.l && jrVar2 != jr.m) {
                    qp2.U(b91.D(tvVar3), null, g31.n, new pv(tvVar3, null, (byte) 3), 1);
                }
                return nm6.a;
            case 28:
                tv tvVar4 = (tv) this.l;
                if (qp2.o(((mz4) tvVar4.c.m).k.getValue(), ev.a) && tvVar4.q == jr.k) {
                    tvVar4.q = jr.l;
                    tvVar4.g();
                    qp2.U(b91.D(tvVar4), null, g31.n, new w((byte) 14, (g11) null, tvVar4), 1);
                }
                return nm6.a;
            default:
                ((mf4) this.l).c.l0(new gf4(false, hf4.e));
                return nm6.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n8(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.r = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(cg2 cg2Var) {
        super(0, cg2Var, cg2.class, "dismissPrivacyNotice", "dismissPrivacyNotice()V", 0);
        this.r = (byte) 23;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(Object obj) {
        super(0, obj, kv.class, "acquire", "acquire()Ljava/lang/AutoCloseable;", 0);
        this.r = (byte) 24;
    }
}
