package com.aibrowser.runtime;

import java.time.Clock;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class i95 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public byte l;
    public final /* synthetic */ lc m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i95(lc lcVar, String str, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.m = lcVar;
        this.n = str;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((i95) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        String str = this.n;
        lc lcVar = this.m;
        switch (b) {
            case 0:
                return new i95(lcVar, str, g11Var, (byte) 0);
            default:
                return new i95(lcVar, str, g11Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        long jMillis;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        lc lcVar = this.m;
        String str = this.n;
        switch (b) {
            case 0:
                e46 e46Var = (e46) lcVar.l;
                byte b2 = this.l;
                if (b2 == 0) {
                    et2.M(obj);
                    this.l = (byte) 1;
                    obj = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                    if (obj != e31Var) {
                    }
                    return e31Var;
                }
                if (b2 != 1) {
                    if (b2 == 2 || b2 == 3 || b2 == 4) {
                        et2.M(obj);
                        return nm6Var;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                List list = (List) obj;
                if (list.isEmpty()) {
                    String strP0 = zs8.P0(str, kg5.r, null);
                    this.l = (byte) 2;
                    if (lcVar.y(strP0, "New tab", this) != e31Var) {
                        return nm6Var;
                    }
                } else if (zs8.P0(str, kg5.r, null).equals("about:blank")) {
                    if (!list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((f46) it.next()).g) {
                                return nm6Var;
                            }
                        }
                    }
                    String str2 = ((f46) is0.D0(list)).a;
                    long jMillis2 = ((Clock) lcVar.o).millis();
                    this.l = (byte) 4;
                    if (e46Var.a(str2, jMillis2, this) != e31Var) {
                        return nm6Var;
                    }
                } else {
                    String strP1 = zs8.P0(str, kg5.r, null);
                    this.l = (byte) 3;
                    if (lcVar.y(strP1, "New tab", this) != e31Var) {
                        return nm6Var;
                    }
                }
                return e31Var;
            default:
                e46 e46Var2 = (e46) lcVar.l;
                byte b3 = this.l;
                if (b3 == 0) {
                    et2.M(obj);
                    this.l = (byte) 1;
                    obj = e46Var2.c(str, this);
                    if (obj != e31Var) {
                    }
                    return e31Var;
                }
                if (b3 != 1) {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            et2.M(obj);
                            return nm6Var;
                        }
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj);
                    jMillis = ((Clock) lcVar.o).millis();
                    this.l = (byte) 3;
                    if (e46Var2.a(str, jMillis, this) != e31Var) {
                        return nm6Var;
                    }
                    return e31Var;
                }
                et2.M(obj);
                if (obj == null) {
                    lw.n("Unknown tab identifier.");
                    return null;
                }
                this.l = (byte) 2;
                if (e46Var2.b(this) != e31Var) {
                    jMillis = ((Clock) lcVar.o).millis();
                    this.l = (byte) 3;
                    if (e46Var2.a(str, jMillis, this) != e31Var) {
                        return nm6Var;
                    }
                }
                return e31Var;
        }
    }
}
