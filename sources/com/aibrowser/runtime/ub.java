package com.aibrowser.runtime;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ub extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ub(Object obj, Object obj2, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                break;
        }
        return ((ub) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.n;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new ub((ac) obj2, (p82) obj, g11Var, (byte) 0);
            case 1:
                return new ub((bj) obj2, (n66) obj, g11Var, (byte) 1);
            case 2:
                return new ub((o82) obj2, (ArrayList) obj, g11Var, (byte) 2);
            case 3:
                return new ub((l20) obj2, (k20) obj, g11Var, (byte) 3);
            case 4:
                return new ub((f12) obj2, (m15) obj, g11Var, (byte) 4);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                return new ub((sb3) obj2, (lg4) obj, g11Var, (byte) 5);
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return new ub((lc) obj2, (String) obj, g11Var, (byte) 6);
            default:
                return new ub((up5) obj2, (char[]) obj, g11Var, (byte) 7);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        xi xiVar;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.n;
        Object obj3 = this.m;
        e31 e31Var = e31.k;
        byte b2 = 1;
        g11 g11Var = null;
        switch (b) {
            case 0:
                boolean z = this.l;
                if (z) {
                    if (z) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                ac acVar = (ac) obj3;
                sb sbVar = new sb(acVar, (byte) 2);
                y yVar = new y((p82) obj2, acVar, null, (byte) 4);
                this.l = true;
                return xl0.c(sbVar, yVar, this) == e31Var ? e31Var : nm6Var;
            case 1:
                bj bjVar = (bj) obj3;
                ew5 ew5Var = bjVar.e;
                View view = bjVar.a;
                boolean z2 = this.l;
                try {
                    if (!z2) {
                        et2.M(obj);
                        yi yiVar = new yi();
                        n66 n66Var = (n66) obj2;
                        xi xiVar2 = new xi(yiVar, new vi(bjVar, n66Var, (byte) 0), new vi(bjVar, n66Var, (byte) 1), view);
                        k82 k82Var = bjVar.b;
                        if (k82Var != null && (xiVar = (xi) k82Var.A(xiVar2)) != null) {
                            xiVar2 = xiVar;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper != (handler != null ? handler.getLooper() : null)) {
                            zi ziVar = bjVar.i;
                            if (ziVar == null) {
                                ziVar = new zi(bjVar, xiVar2, yiVar, (byte) 0);
                                bjVar.i = ziVar;
                            }
                            view.post(ziVar);
                        } else {
                            ActionMode actionModeStartActionMode = view.startActionMode(new c12(xiVar2), 1);
                            if (actionModeStartActionMode == null) {
                                return nm6Var;
                            }
                            bjVar.h = actionModeStartActionMode;
                        }
                        this.l = true;
                        Object objC = yiVar.a.c(this);
                        if (objC != e31Var) {
                            objC = nm6Var;
                        }
                        if (objC == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    ew5Var.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable ajVar = bjVar.j;
                        if (ajVar == null) {
                            ajVar = new aj(bjVar, (byte) 0);
                            bjVar.j = ajVar;
                        }
                        view.post(ajVar);
                    } else {
                        ActionMode actionMode = bjVar.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    zi ziVar2 = bjVar.i;
                    if (ziVar2 != null) {
                        view.removeCallbacks(ziVar2);
                    }
                    bjVar.h = null;
                    return nm6Var;
                } catch (Throwable th) {
                    ew5Var.a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable ajVar2 = bjVar.j;
                        if (ajVar2 == null) {
                            ajVar2 = new aj(bjVar, (byte) 0);
                            bjVar.j = ajVar2;
                        }
                        view.post(ajVar2);
                    } else {
                        ActionMode actionMode2 = bjVar.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    zi ziVar3 = bjVar.i;
                    if (ziVar3 != null) {
                        view.removeCallbacks(ziVar3);
                    }
                    bjVar.h = null;
                    throw th;
                }
            case 2:
                boolean z3 = this.l;
                if (!z3) {
                    et2.M(obj);
                    this.l = true;
                    Object objInvoke = ((o82) obj3).invoke((ArrayList) obj2, this);
                    return objInvoke == e31Var ? e31Var : objInvoke;
                }
                if (z3) {
                    et2.M(obj);
                    return obj;
                }
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                k20 k20Var = (k20) obj2;
                hi4 hi4Var = ((l20) obj3).c;
                boolean z4 = this.l;
                try {
                    if (!z4) {
                        et2.M(obj);
                        hi4Var.setValue(k20Var);
                        this.l = true;
                        Object objC2 = k20Var.b.c(this);
                        if (objC2 != e31Var) {
                            objC2 = nm6Var;
                        }
                        if (objC2 == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (!z4) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    hi4Var.setValue(null);
                    return nm6Var;
                } catch (Throwable th2) {
                    hi4Var.setValue(null);
                    throw th2;
                }
            case 4:
                m15 m15Var = (m15) obj2;
                boolean z5 = this.l;
                if (!z5) {
                    et2.M(obj);
                    f12 f12Var = (f12) obj3;
                    nv5 nv5Var = b91.e;
                    Object obj4 = m15Var.k;
                    if (obj4 == nv5Var) {
                        obj4 = null;
                    }
                    this.l = true;
                    if (f12Var.d(obj4, this) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (!z5) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                }
                m15Var.k = null;
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                lg4 lg4Var = (lg4) obj2;
                sb3 sb3Var = (sb3) obj3;
                boolean z6 = this.l;
                if (z6) {
                    if (z6) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                bm6 bm6Var = lg4Var.b;
                bm6 bm6Var2 = sb3Var.c;
                sb3Var.c = bm6Var;
                if (bm6Var2 instanceof qg4) {
                    qg4 qg4Var = (qg4) bm6Var2;
                    if (qg4Var.k) {
                        bm6Var.a();
                    }
                    if (qg4Var.l) {
                        bm6Var.M();
                    }
                }
                e12 e12Var = lg4Var.a;
                c9 c9Var = new c9(sb3Var, lg4Var, (byte) 7);
                this.l = true;
                return e12Var.f0(c9Var, this) == e31Var ? e31Var : nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                boolean z7 = this.l;
                if (z7) {
                    if (z7) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                String strP0 = zs8.P0((String) obj2, kg5.r, null);
                this.l = true;
                Object objY = ((lc) obj3).y(strP0, "New tab", this);
                return objY == e31Var ? e31Var : objY;
            default:
                boolean z8 = this.l;
                if (z8) {
                    if (z8) {
                        et2.M(obj);
                        return obj;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                o oVar = ((up5) obj3).h;
                this.l = true;
                qs qsVar = (qs) oVar.l;
                qsVar.getClass();
                Enum enumA = qsVar.a(new char[][]{(char[]) obj2}, new zr(qsVar, g11Var, b2), this);
                return enumA == e31Var ? e31Var : enumA;
        }
    }
}
