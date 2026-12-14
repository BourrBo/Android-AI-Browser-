package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class s75 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public byte l;
    public Serializable m;
    public final /* synthetic */ Object n;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s75(Object obj, Serializable serializable, Object obj2, g11 g11Var, byte b) {
        super(1, g11Var);
        this.k = b;
        this.o = obj;
        this.m = serializable;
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
        }
        return ((s75) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.n;
        switch (b) {
            case 0:
                return new s75((oz5) this.o, (String) this.m, (String) obj, g11Var, (byte) 0);
            case 1:
                return new s75((oz5) this.o, (String) this.m, (String) obj, g11Var, (byte) 1);
            case 2:
                return new s75((lc) obj, g11Var);
            default:
                return new s75((ff6) this.o, (ns) this.m, (qu3) obj, g11Var, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objC;
        Object objC2;
        Object objC3;
        q05 q05Var;
        Object objY;
        String str;
        String str2;
        h46 h46Var;
        Object objC4;
        String str3;
        byte b = this.k;
        boolean z = false;
        z = false;
        Object obj2 = nm6.a;
        e31 e31Var = e31.k;
        Object obj3 = this.n;
        final byte b2 = 1;
        switch (b) {
            case 0:
                String str4 = (String) this.m;
                oz5 oz5Var = (oz5) this.o;
                r50 r50Var = (r50) oz5Var.m;
                byte b3 = this.l;
                if (b3 != 0) {
                    if (b3 == 1) {
                        et2.M(obj);
                        objC = obj;
                    } else if (b3 == 2) {
                        et2.M(obj);
                        z = true;
                    } else {
                        if (b3 != 3) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    return Boolean.valueOf(z);
                }
                et2.M(obj);
                this.l = (byte) 1;
                objC = le8.c(this, new h30(str4, (byte) 2), r50Var.a, true, false);
                if (objC == e31Var) {
                    return e31Var;
                }
                if (((s50) objC) == null) {
                    long jMillis = ((Clock) oz5Var.n).millis();
                    String str5 = (String) this.m;
                    String string = j06.K0((String) obj3).toString();
                    s50 s50Var = new s50(str5, j06.o0(string) ? str4 : string, jMillis, jMillis);
                    this.l = (byte) 2;
                    Object objC5 = le8.c(this, new v(r50Var, s50Var, (byte) 15), r50Var.a, false, true);
                    if (objC5 == e31Var) {
                        obj2 = objC5;
                    }
                    if (obj2 == e31Var) {
                        return e31Var;
                    }
                    z = true;
                } else {
                    this.l = (byte) 3;
                    Object objC6 = le8.c(this, new h30(str4, (byte) 1), r50Var.a, false, true);
                    if (objC6 == e31Var) {
                        obj2 = objC6;
                    }
                    if (obj2 == e31Var) {
                        return e31Var;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                String str6 = (String) obj3;
                String str7 = (String) this.m;
                oz5 oz5Var2 = (oz5) this.o;
                final xe2 xe2Var = (xe2) oz5Var2.m;
                byte b4 = this.l;
                if (b4 == 0) {
                    et2.M(obj);
                    this.l = (byte) 1;
                    objC2 = le8.c(this, new h30(str7, (byte) 6), xe2Var.a, true, false);
                    if (objC2 != e31Var) {
                    }
                    return e31Var;
                }
                if (b4 != 1) {
                    if (b4 == 2 || b4 == 3) {
                        et2.M(obj);
                        return obj2;
                    }
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
                objC2 = obj;
                ze2 ze2Var = (ze2) objC2;
                long jMillis2 = ((Clock) oz5Var2.n).millis();
                if (ze2Var == null) {
                    String string2 = j06.K0(str6).toString();
                    final ze2 ze2Var2 = new ze2(1, 0L, jMillis2, str7, j06.o0(string2) ? str7 : string2);
                    this.l = (byte) 2;
                    x75 x75Var = xe2Var.a;
                    final byte b5 = z ? (byte) 1 : (byte) 0;
                    Object objC7 = le8.c(this, new k82() { // from class: com.aibrowser.runtime.we2
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj4) {
                            byte b6 = b5;
                            nm6 nm6Var = nm6.a;
                            ze2 ze2Var3 = ze2Var2;
                            xe2 xe2Var2 = xe2Var;
                            va5 va5Var = (va5) obj4;
                            switch (b6) {
                                case 0:
                                    va5Var.getClass();
                                    xe2Var2.b.H(va5Var, ze2Var3);
                                    break;
                                default:
                                    va5Var.getClass();
                                    xe2Var2.c.Q(va5Var, ze2Var3);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, x75Var, false, true);
                    if (objC7 != e31Var) {
                        objC7 = obj2;
                    }
                    if (objC7 != e31Var) {
                        return obj2;
                    }
                } else {
                    String string3 = j06.K0(str6).toString();
                    String str8 = j06.o0(string3) ? str7 : string3;
                    int i = ze2Var.e + 1;
                    long j = ze2Var.a;
                    String str9 = ze2Var.b;
                    str9.getClass();
                    final ze2 ze2Var3 = new ze2(i, j, jMillis2, str9, str8);
                    this.l = (byte) 3;
                    Object objC8 = le8.c(this, new k82() { // from class: com.aibrowser.runtime.we2
                        @Override // com.aibrowser.runtime.k82
                        public final Object A(Object obj4) {
                            byte b6 = b2;
                            nm6 nm6Var = nm6.a;
                            ze2 ze2Var4 = ze2Var3;
                            xe2 xe2Var2 = xe2Var;
                            va5 va5Var = (va5) obj4;
                            switch (b6) {
                                case 0:
                                    va5Var.getClass();
                                    xe2Var2.b.H(va5Var, ze2Var4);
                                    break;
                                default:
                                    va5Var.getClass();
                                    xe2Var2.c.Q(va5Var, ze2Var4);
                                    break;
                            }
                            return nm6Var;
                        }
                    }, xe2Var.a, false, true);
                    if (objC8 != e31Var) {
                        objC8 = obj2;
                    }
                    if (objC8 != e31Var) {
                        return obj2;
                    }
                }
                return e31Var;
            case 2:
                lc lcVar = (lc) obj3;
                p05 p05Var = (p05) lcVar.n;
                byte b6 = this.l;
                if (b6 == 0) {
                    et2.M(obj);
                    this.l = (byte) 1;
                    objC3 = le8.c(this, new ov3((byte) 20), p05Var.a, true, false);
                    if (objC3 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            q05Var = (q05) this.o;
                            et2.M(obj);
                            String str10 = q05Var.b;
                            String str11 = q05Var.c;
                            this.o = q05Var;
                            this.l = (byte) 3;
                            objY = lcVar.y(str10, str11, this);
                            if (objY == e31Var) {
                                return e31Var;
                            }
                            str = (String) objY;
                            str2 = q05Var.d;
                            if (str2 != null) {
                                g46 g46Var = (g46) lcVar.m;
                                this.o = null;
                                this.m = str;
                                this.l = (byte) 4;
                                objC4 = le8.c(this, new h30(str2, (byte) 22), g46Var.a, true, false);
                                if (objC4 == e31Var) {
                                    return e31Var;
                                }
                            } else {
                                h46Var = null;
                            }
                            if (h46Var != null) {
                                str3 = h46Var.a;
                                this.o = null;
                                this.m = str;
                                this.l = (byte) 5;
                                if (lcVar.d(str, str3, this) == e31Var) {
                                    return e31Var;
                                }
                            }
                            return str;
                        }
                        if (b6 == 3) {
                            q05Var = (q05) this.o;
                            et2.M(obj);
                            objY = obj;
                            str = (String) objY;
                            str2 = q05Var.d;
                            if (str2 != null) {
                                g46 g46Var2 = (g46) lcVar.m;
                                this.o = null;
                                this.m = str;
                                this.l = (byte) 4;
                                objC4 = le8.c(this, new h30(str2, (byte) 22), g46Var2.a, true, false);
                                if (objC4 == e31Var) {
                                    return e31Var;
                                }
                            } else {
                                h46Var = null;
                            }
                            if (h46Var != null) {
                                str3 = h46Var.a;
                                this.o = null;
                                this.m = str;
                                this.l = (byte) 5;
                                if (lcVar.d(str, str3, this) == e31Var) {
                                    return e31Var;
                                }
                            }
                            return str;
                        }
                        if (b6 != 4) {
                            if (b6 != 5) {
                                lw.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            String str12 = (String) this.m;
                            et2.M(obj);
                            return str12;
                        }
                        String str13 = (String) this.m;
                        et2.M(obj);
                        str = str13;
                        objC4 = obj;
                        h46Var = (h46) objC4;
                        if (h46Var != null) {
                            str3 = h46Var.a;
                            this.o = null;
                            this.m = str;
                            this.l = (byte) 5;
                            if (lcVar.d(str, str3, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return str;
                    }
                    et2.M(obj);
                    objC3 = obj;
                }
                q05 q05Var2 = (q05) objC3;
                if (q05Var2 != null) {
                    long j2 = q05Var2.a;
                    this.o = q05Var2;
                    this.l = (byte) 2;
                    Object objC9 = le8.c(this, new te(j2, (byte) 8), p05Var.a, false, true);
                    if (objC9 == e31Var) {
                        obj2 = objC9;
                    }
                    if (obj2 == e31Var) {
                        return e31Var;
                    }
                    q05Var = q05Var2;
                    String str14 = q05Var.b;
                    String str15 = q05Var.c;
                    this.o = q05Var;
                    this.l = (byte) 3;
                    objY = lcVar.y(str14, str15, this);
                    if (objY == e31Var) {
                        return e31Var;
                    }
                    str = (String) objY;
                    str2 = q05Var.d;
                    if (str2 != null) {
                        g46 g46Var3 = (g46) lcVar.m;
                        this.o = null;
                        this.m = str;
                        this.l = (byte) 4;
                        objC4 = le8.c(this, new h30(str2, (byte) 22), g46Var3.a, true, false);
                        if (objC4 == e31Var) {
                            return e31Var;
                        }
                        h46Var = (h46) objC4;
                    } else {
                        h46Var = null;
                    }
                    if (h46Var != null) {
                        str3 = h46Var.a;
                        this.o = null;
                        this.m = str;
                        this.l = (byte) 5;
                        if (lcVar.d(str, str3, this) == e31Var) {
                            return e31Var;
                        }
                    }
                    return str;
                }
                return null;
            default:
                qu3 qu3Var = (qu3) obj3;
                ns nsVar = (ns) this.m;
                ff6 ff6Var = (ff6) this.o;
                byte b7 = this.l;
                qu3 qu3Var2 = qu3.m;
                try {
                    if (b7 == 0) {
                        et2.M(obj);
                        sc scVar = new sc((byte) 20, null, nsVar);
                        this.l = (byte) 2;
                        if (a88.b(new de6(1500L, this), scVar) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (b7 != 1 && b7 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    if (qu3Var == qu3Var2) {
                        return obj2;
                    }
                    ff6Var.a();
                    return obj2;
                } catch (Throwable th) {
                    if (qu3Var != qu3Var2) {
                        ff6Var.a();
                    }
                    throw th;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s75(lc lcVar, g11 g11Var) {
        super(1, g11Var);
        this.k = (byte) 2;
        this.n = lcVar;
    }
}
