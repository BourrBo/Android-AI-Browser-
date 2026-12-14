package com.aibrowser.runtime;

import java.time.Clock;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class h95 extends x26 implements k82 {
    public String k;
    public g46 l;
    public String m;
    public String n;
    public long o;
    public byte p;
    public final /* synthetic */ String q;
    public final /* synthetic */ lc r;
    public final /* synthetic */ String s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h95(String str, lc lcVar, String str2, g11 g11Var) {
        super(1, g11Var);
        this.q = str;
        this.r = lcVar;
        this.s = str2;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((h95) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new h95(this.q, this.r, this.s, g11Var);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9 A[RETURN] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objC;
        String string;
        String string2;
        Object objC2;
        String str;
        long j;
        Integer num;
        int iIntValue;
        Object objC3;
        String str2;
        lc lcVar = this.r;
        g46 g46Var = (g46) lcVar.m;
        byte b = this.p;
        String str3 = this.s;
        String str4 = this.q;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            if (j06.o0(str4)) {
                lw.n("A tab group requires a name.");
                return null;
            }
            e46 e46Var = (e46) lcVar.l;
            this.p = (byte) 1;
            objC = e46Var.c(str3, this);
            if (objC != e31Var) {
            }
            return e31Var;
        }
        if (b == 1) {
            et2.M(obj);
            objC = obj;
        } else {
            if (b == 2) {
                long j2 = this.o;
                string2 = this.n;
                String str5 = this.m;
                g46 g46Var2 = this.l;
                String str6 = this.k;
                et2.M(obj);
                j = j2;
                str = str5;
                g46Var = g46Var2;
                string = str6;
                objC2 = obj;
                String str7 = string2;
                num = (Integer) objC2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = -1;
                }
                h46 h46Var = new h46(iIntValue + 1, j, ((Clock) lcVar.o).millis(), str, str7);
                this.k = string;
                this.l = null;
                this.m = null;
                this.n = null;
                this.p = (byte) 3;
                objC3 = le8.c(this, new ai5(g46Var, h46Var, (byte) 10), g46Var.a, false, true);
                if (objC3 != e31Var) {
                    objC3 = nm6.a;
                }
                if (objC3 != e31Var) {
                    str2 = string;
                }
                return e31Var;
            }
            if (b != 3) {
                if (b != 4) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str8 = this.k;
                et2.M(obj);
                return str8;
            }
            str2 = this.k;
            et2.M(obj);
        }
        this.k = str2;
        this.p = (byte) 4;
        if (lcVar.d(str3, str2, this) != e31Var) {
            return e31Var;
        }
        return str2;
        if (objC == null) {
            lw.n("Unknown tab identifier.");
            return null;
        }
        string = UUID.randomUUID().toString();
        string.getClass();
        string2 = j06.K0(str4).toString();
        this.k = string;
        this.l = g46Var;
        this.m = string;
        this.n = string2;
        this.o = 4278218103L;
        this.p = (byte) 2;
        objC2 = le8.c(this, new xn5((byte) 14), g46Var.a, true, false);
        if (objC2 != e31Var) {
            str = string;
            j = 4278218103L;
            String str9 = string2;
            num = (Integer) objC2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            h46 h46Var2 = new h46(iIntValue + 1, j, ((Clock) lcVar.o).millis(), str, str9);
            this.k = string;
            this.l = null;
            this.m = null;
            this.n = null;
            this.p = (byte) 3;
            objC3 = le8.c(this, new ai5(g46Var, h46Var2, (byte) 10), g46Var.a, false, true);
            if (objC3 != e31Var) {
                objC3 = nm6.a;
            }
            if (objC3 != e31Var) {
                str2 = string;
                this.k = str2;
                this.p = (byte) 4;
                if (lcVar.d(str3, str2, this) != e31Var) {
                    return str2;
                }
            }
        }
        return e31Var;
    }
}
