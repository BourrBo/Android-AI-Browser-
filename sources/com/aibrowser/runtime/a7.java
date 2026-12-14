package com.aibrowser.runtime;

import android.service.autofill.SaveCallback;
import com.aibrowser.feature.password.AiBrowserAutofillService;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a7 extends x26 implements o82 {
    public final /* synthetic */ byte k = 0;
    public boolean l;
    public /* synthetic */ Object m;
    public final /* synthetic */ String n;
    public Object o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(AiBrowserAutofillService aiBrowserAutofillService, w6 w6Var, String str, String str2, SaveCallback saveCallback, g11 g11Var) {
        super(2, g11Var);
        this.o = aiBrowserAutofillService;
        this.p = w6Var;
        this.n = str;
        this.q = str2;
        this.r = saveCallback;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        byte b = this.k;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case 0:
                a7 a7Var = new a7((AiBrowserAutofillService) this.o, (w6) obj4, this.n, (String) obj3, (SaveCallback) obj2, g11Var);
                a7Var.m = obj;
                return a7Var;
            case 1:
                a7 a7Var2 = new a7(this.n, (o82) obj4, (up5) obj3, (po5) obj2, g11Var);
                a7Var2.m = obj;
                return a7Var2;
            case 2:
                a7 a7Var3 = new a7((r46) this.o, (uk) obj4, (wc0) obj2, this.n, (String) obj3, g11Var);
                a7Var3.m = obj;
                return a7Var3;
            default:
                a7 a7Var4 = new a7((r46) this.o, (h55) obj4, (it5) obj3, (uk) obj2, this.n, g11Var);
                a7Var4.m = obj;
                return a7Var4;
        }
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        d31 d31Var = (d31) obj;
        g11 g11Var = (g11) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((a7) create(d31Var, g11Var)).invokeSuspend(nm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object a65Var;
        Object a65Var2;
        char[] cArr;
        Object a65Var3;
        Object objF;
        Object a65Var4;
        byte b = this.k;
        String str = this.n;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                SaveCallback saveCallback = (SaveCallback) obj2;
                boolean z = this.l;
                try {
                    if (!z) {
                        et2.M(obj);
                        AiBrowserAutofillService aiBrowserAutofillService = (AiBrowserAutofillService) this.o;
                        String str2 = (String) obj3;
                        String str3 = ((w6) obj4).a;
                        this.m = null;
                        this.l = true;
                        Set set = AiBrowserAutofillService.q;
                        if (aiBrowserAutofillService.d(str3, str, str2, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    a65Var = nm6Var;
                    break;
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                if (!(a65Var instanceof a65)) {
                    saveCallback.onSuccess();
                }
                if (b65.a(a65Var) != null) {
                    saveCallback.onFailure("The credential could not be encrypted.");
                }
                return nm6Var;
            case 1:
                xy5 xy5Var = ((up5) obj3).m;
                boolean z2 = this.l;
                try {
                    if (z2 == 0) {
                        et2.M(obj);
                        char[] charArray = str.toCharArray();
                        charArray.getClass();
                        o82 o82Var = (o82) obj4;
                        this.m = null;
                        this.o = charArray;
                        this.l = true;
                        Object objInvoke = o82Var.invoke(charArray, this);
                        z2 = charArray;
                        if (objInvoke == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (z2 != 1) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        char[] cArr2 = (char[]) this.o;
                        et2.M(obj);
                        z2 = cArr2;
                    }
                    a65Var2 = nm6Var;
                    cArr = z2;
                    break;
                } catch (Throwable th2) {
                    a65Var2 = new a65(th2);
                    cArr = z2;
                }
                po5 po5Var = (po5) obj2;
                if (!(a65Var2 instanceof a65)) {
                    lp5 lp5VarA = lp5.a((lp5) xy5Var.getValue(), null, false, false, po5Var, 3);
                    xy5Var.getClass();
                    xy5Var.j(null, lp5VarA);
                }
                if (b65.a(a65Var2) != null) {
                    lp5 lp5VarA2 = lp5.a((lp5) xy5Var.getValue(), null, false, false, po5.o, 3);
                    xy5Var.getClass();
                    xy5Var.j(null, lp5VarA2);
                }
                ix.G0(cArr);
                return nm6Var;
            case 2:
                r46 r46Var = (r46) this.o;
                boolean z3 = this.l;
                try {
                    if (!z3) {
                        et2.M(obj);
                        uk ukVar = (uk) obj4;
                        wc0 wc0Var = (wc0) obj2;
                        oz5 oz5Var = (oz5) r46Var.b.p;
                        String str4 = wc0Var.b;
                        String str5 = wc0Var.c;
                        this.m = null;
                        this.l = true;
                        objF = oz5Var.F(ukVar, str4, str5, this);
                        if (objF == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                        objF = obj;
                    }
                    a65Var3 = (l24) objF;
                    break;
                } catch (Throwable th3) {
                    a65Var3 = new a65(th3);
                }
                if (!(a65Var3 instanceof a65)) {
                    r46.k(r46Var, str, null, 6);
                }
                String str6 = (String) obj3;
                Throwable thA = b65.a(a65Var3);
                if (thA != null) {
                    String message = thA.getMessage();
                    if (message != null) {
                        str6 = message;
                    }
                    r46.k(r46Var, str6, null, 6);
                }
                return nm6Var;
            default:
                r46 r46Var2 = (r46) this.o;
                boolean z4 = this.l;
                try {
                    if (!z4) {
                        et2.M(obj);
                        h55 h55Var = (h55) obj4;
                        it5 it5Var = (it5) obj3;
                        hs1 hs1Var = r46Var2.g;
                        String str7 = h55Var.a;
                        this.m = null;
                        this.l = true;
                        if (hs1Var.e(str7, it5Var, this) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z4) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    a65Var4 = nm6Var;
                    break;
                } catch (Throwable th4) {
                    a65Var4 = new a65(th4);
                }
                uk ukVar2 = (uk) obj2;
                if (!(a65Var4 instanceof a65)) {
                    if (ukVar2 != null) {
                        ukVar2.b();
                        ukVar2.B.reload();
                    }
                }
                if (b65.a(a65Var4) != null) {
                    r46.k(r46Var2, str, null, 6);
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(r46 r46Var, uk ukVar, wc0 wc0Var, String str, String str2, g11 g11Var) {
        super(2, g11Var);
        this.o = r46Var;
        this.p = ukVar;
        this.r = wc0Var;
        this.n = str;
        this.q = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(r46 r46Var, h55 h55Var, it5 it5Var, uk ukVar, String str, g11 g11Var) {
        super(2, g11Var);
        this.o = r46Var;
        this.p = h55Var;
        this.q = it5Var;
        this.r = ukVar;
        this.n = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(String str, o82 o82Var, up5 up5Var, po5 po5Var, g11 g11Var) {
        super(2, g11Var);
        this.n = str;
        this.p = o82Var;
        this.q = up5Var;
        this.r = po5Var;
    }
}
