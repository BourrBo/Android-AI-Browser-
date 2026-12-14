package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.Clock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class k61 extends x26 implements k82 {
    public final /* synthetic */ byte k = 1;
    public byte l;
    public Object m;
    public Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Serializable p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(lc lcVar, String str, String str2, String str3, g11 g11Var) {
        super(1, g11Var);
        this.m = lcVar;
        this.n = str;
        this.o = str2;
        this.p = str3;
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
        }
        return ((k61) create(g11Var)).invokeSuspend(nm6Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Serializable serializable = this.p;
        Object obj = this.o;
        switch (b) {
            case 0:
                return new k61((m15) this.n, (o61) obj, (k15) serializable, g11Var);
            case 1:
                return new k61((lc) obj, (String) serializable, g11Var);
            default:
                return new k61((lc) this.m, (String) this.n, (String) obj, (String) serializable, g11Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0116  */
    /* JADX WARN: Code duplicated, block: B:52:0x0119  */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:71:0x017b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d3  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objI;
        Object objA;
        m15 m15Var;
        Object objA2;
        k15 k15Var;
        Object objC;
        f46 f46Var;
        String str;
        String str2;
        Object objB;
        Object objC2;
        f46 f46Var2;
        h46 h46Var;
        String str3;
        Object objC3;
        Object objC4;
        String str4;
        Object objB2;
        List list;
        List list2;
        String str5;
        long jMillis;
        Object objC5;
        byte b = this.k;
        Serializable serializable = this.p;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                k15 k15Var2 = (k15) serializable;
                m15 m15Var2 = (m15) this.n;
                o61 o61Var = (o61) obj2;
                byte b2 = this.l;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            m15 m15Var3 = (m15) ((Serializable) this.m);
                            et2.M(obj);
                            m15Var = m15Var3;
                            objA = obj;
                        } else {
                            if (b2 != 2) {
                                if (b2 != 3) {
                                    lw.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                k15Var2 = (k15) ((Serializable) this.m);
                                et2.M(obj);
                                objI = obj;
                                k15Var2.k = ((Number) objI).intValue();
                                return nm6Var;
                            }
                            k15 k15Var3 = (k15) ((Serializable) this.m);
                            et2.M(obj);
                            k15Var = k15Var3;
                            objA2 = obj;
                        }
                        k15Var.k = ((Number) objA2).intValue();
                        return nm6Var;
                    }
                    et2.M(obj);
                    this.m = m15Var2;
                    this.l = (byte) 1;
                    objA = ((ry1) o61Var.s.getValue()).a(new x51(3, null, (byte) 2), this);
                    if (objA == e31Var) {
                        return e31Var;
                    }
                    m15Var = m15Var2;
                    m15Var.k = objA;
                    js5 js5VarC = o61Var.c();
                    this.m = k15Var2;
                    this.l = (byte) 2;
                    objA2 = js5VarC.a();
                    if (objA2 == e31Var) {
                        return e31Var;
                    }
                    k15Var = k15Var2;
                    k15Var.k = ((Number) objA2).intValue();
                    return nm6Var;
                } catch (i31 unused) {
                    Object obj3 = m15Var2.k;
                    this.m = k15Var2;
                    this.l = (byte) 3;
                    objI = o61Var.i(obj3, true, this);
                    if (objI == e31Var) {
                        return e31Var;
                    }
                }
            case 1:
                String str6 = (String) serializable;
                lc lcVar = (lc) obj2;
                Clock clock = (Clock) lcVar.o;
                p05 p05Var = (p05) lcVar.n;
                e46 e46Var = (e46) lcVar.l;
                switch (this.l) {
                    case 0:
                        et2.M(obj);
                        this.l = (byte) 1;
                        objC = e46Var.c(str6, this);
                        if (objC == e31Var) {
                            return e31Var;
                        }
                        f46Var = (f46) objC;
                        if (f46Var != null) {
                            str = f46Var.e;
                            if (str != null) {
                                g46 g46Var = (g46) lcVar.m;
                                this.m = f46Var;
                                this.l = (byte) 2;
                                objB = ke8.b(this, new h30(str, (byte) 21), g46Var.a, true, false);
                                if (objB == e31Var) {
                                    return e31Var;
                                }
                                h46Var = (h46) objB;
                                if (h46Var != null) {
                                    str3 = h46Var.b;
                                } else {
                                    str3 = null;
                                }
                                str2 = str3;
                            } else {
                                str2 = null;
                            }
                            q05 q05Var = new q05(0L, f46Var.b, f46Var.c, str2, clock.millis());
                            this.m = f46Var;
                            this.l = (byte) 3;
                            objC2 = le8.c(this, new gl1(p05Var, q05Var, (byte) 22), p05Var.a, false, true);
                            if (objC2 != e31Var) {
                                objC2 = nm6Var;
                            }
                            if (objC2 == e31Var) {
                                return e31Var;
                            }
                            f46Var2 = f46Var;
                            this.m = f46Var2;
                            this.l = (byte) 4;
                            objC3 = le8.c(this, new ov3((byte) 21), p05Var.a, false, true);
                            if (objC3 != e31Var) {
                                objC3 = nm6Var;
                            }
                            if (objC3 == e31Var) {
                                return e31Var;
                            }
                            this.m = f46Var2;
                            this.l = (byte) 5;
                            objC4 = le8.c(this, new h30(str6, (byte) 20), e46Var.a, false, true);
                            if (objC4 != e31Var) {
                                objC4 = nm6Var;
                            }
                            if (objC4 == e31Var) {
                                return e31Var;
                            }
                            str4 = f46Var2.e;
                            this.m = f46Var2;
                            this.l = (byte) 6;
                            if (lcVar.G(str4, this) == e31Var) {
                                return e31Var;
                            }
                            this.m = f46Var2;
                            this.l = (byte) 7;
                            objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                            if (objB2 == e31Var) {
                                return e31Var;
                            }
                            list = (List) objB2;
                            if (list.isEmpty()) {
                                this.m = null;
                                this.n = null;
                                this.l = (byte) 8;
                                if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                    return e31Var;
                                }
                            } else if (f46Var2.g) {
                                this.m = null;
                                this.n = list;
                                this.l = (byte) 9;
                                if (e46Var.b(this) == e31Var) {
                                    return e31Var;
                                }
                                list2 = list;
                                str5 = ((f46) is0.D0(list2)).a;
                                jMillis = clock.millis();
                                this.m = null;
                                this.n = null;
                                this.l = (byte) 10;
                                if (e46Var.a(str5, jMillis, this) == e31Var) {
                                    return e31Var;
                                }
                            }
                        }
                        return nm6Var;
                    case 1:
                        et2.M(obj);
                        objC = obj;
                        f46Var = (f46) objC;
                        if (f46Var != null) {
                            str = f46Var.e;
                            if (str != null) {
                                g46 g46Var2 = (g46) lcVar.m;
                                this.m = f46Var;
                                this.l = (byte) 2;
                                objB = ke8.b(this, new h30(str, (byte) 21), g46Var2.a, true, false);
                                if (objB == e31Var) {
                                    return e31Var;
                                }
                                h46Var = (h46) objB;
                                if (h46Var != null) {
                                    str3 = h46Var.b;
                                } else {
                                    str3 = null;
                                }
                                str2 = str3;
                            } else {
                                str2 = null;
                            }
                            q05 q05Var2 = new q05(0L, f46Var.b, f46Var.c, str2, clock.millis());
                            this.m = f46Var;
                            this.l = (byte) 3;
                            objC2 = le8.c(this, new gl1(p05Var, q05Var2, (byte) 22), p05Var.a, false, true);
                            if (objC2 != e31Var) {
                                objC2 = nm6Var;
                            }
                            if (objC2 == e31Var) {
                                return e31Var;
                            }
                            f46Var2 = f46Var;
                            this.m = f46Var2;
                            this.l = (byte) 4;
                            objC3 = le8.c(this, new ov3((byte) 21), p05Var.a, false, true);
                            if (objC3 != e31Var) {
                                objC3 = nm6Var;
                            }
                            if (objC3 == e31Var) {
                                return e31Var;
                            }
                            this.m = f46Var2;
                            this.l = (byte) 5;
                            objC4 = le8.c(this, new h30(str6, (byte) 20), e46Var.a, false, true);
                            if (objC4 != e31Var) {
                                objC4 = nm6Var;
                            }
                            if (objC4 == e31Var) {
                                return e31Var;
                            }
                            str4 = f46Var2.e;
                            this.m = f46Var2;
                            this.l = (byte) 6;
                            if (lcVar.G(str4, this) == e31Var) {
                                return e31Var;
                            }
                            this.m = f46Var2;
                            this.l = (byte) 7;
                            objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                            if (objB2 == e31Var) {
                                return e31Var;
                            }
                            list = (List) objB2;
                            if (list.isEmpty()) {
                                this.m = null;
                                this.n = null;
                                this.l = (byte) 8;
                                if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                    return e31Var;
                                }
                            } else if (f46Var2.g) {
                                this.m = null;
                                this.n = list;
                                this.l = (byte) 9;
                                if (e46Var.b(this) == e31Var) {
                                    return e31Var;
                                }
                                list2 = list;
                                str5 = ((f46) is0.D0(list2)).a;
                                jMillis = clock.millis();
                                this.m = null;
                                this.n = null;
                                this.l = (byte) 10;
                                if (e46Var.a(str5, jMillis, this) == e31Var) {
                                    return e31Var;
                                }
                            }
                        }
                        return nm6Var;
                    case 2:
                        f46Var = (f46) this.m;
                        et2.M(obj);
                        objB = obj;
                        h46Var = (h46) objB;
                        if (h46Var != null) {
                            str3 = h46Var.b;
                        } else {
                            str3 = null;
                        }
                        str2 = str3;
                        q05 q05Var3 = new q05(0L, f46Var.b, f46Var.c, str2, clock.millis());
                        this.m = f46Var;
                        this.l = (byte) 3;
                        objC2 = le8.c(this, new gl1(p05Var, q05Var3, (byte) 22), p05Var.a, false, true);
                        if (objC2 != e31Var) {
                            objC2 = nm6Var;
                        }
                        if (objC2 == e31Var) {
                            return e31Var;
                        }
                        f46Var2 = f46Var;
                        this.m = f46Var2;
                        this.l = (byte) 4;
                        objC3 = le8.c(this, new ov3((byte) 21), p05Var.a, false, true);
                        if (objC3 != e31Var) {
                            objC3 = nm6Var;
                        }
                        if (objC3 == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 5;
                        objC4 = le8.c(this, new h30(str6, (byte) 20), e46Var.a, false, true);
                        if (objC4 != e31Var) {
                            objC4 = nm6Var;
                        }
                        if (objC4 == e31Var) {
                            return e31Var;
                        }
                        str4 = f46Var2.e;
                        this.m = f46Var2;
                        this.l = (byte) 6;
                        if (lcVar.G(str4, this) == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 7;
                        objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case 3:
                        f46Var2 = (f46) this.m;
                        et2.M(obj);
                        this.m = f46Var2;
                        this.l = (byte) 4;
                        objC3 = le8.c(this, new ov3((byte) 21), p05Var.a, false, true);
                        if (objC3 != e31Var) {
                            objC3 = nm6Var;
                        }
                        if (objC3 == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 5;
                        objC4 = le8.c(this, new h30(str6, (byte) 20), e46Var.a, false, true);
                        if (objC4 != e31Var) {
                            objC4 = nm6Var;
                        }
                        if (objC4 == e31Var) {
                            return e31Var;
                        }
                        str4 = f46Var2.e;
                        this.m = f46Var2;
                        this.l = (byte) 6;
                        if (lcVar.G(str4, this) == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 7;
                        objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case 4:
                        f46Var2 = (f46) this.m;
                        et2.M(obj);
                        this.m = f46Var2;
                        this.l = (byte) 5;
                        objC4 = le8.c(this, new h30(str6, (byte) 20), e46Var.a, false, true);
                        if (objC4 != e31Var) {
                            objC4 = nm6Var;
                        }
                        if (objC4 == e31Var) {
                            return e31Var;
                        }
                        str4 = f46Var2.e;
                        this.m = f46Var2;
                        this.l = (byte) 6;
                        if (lcVar.G(str4, this) == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 7;
                        objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case qs4.STRING_FIELD_NUMBER /* 5 */:
                        f46Var2 = (f46) this.m;
                        et2.M(obj);
                        str4 = f46Var2.e;
                        this.m = f46Var2;
                        this.l = (byte) 6;
                        if (lcVar.G(str4, this) == e31Var) {
                            return e31Var;
                        }
                        this.m = f46Var2;
                        this.l = (byte) 7;
                        objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        f46Var2 = (f46) this.m;
                        et2.M(obj);
                        this.m = f46Var2;
                        this.l = (byte) 7;
                        objB2 = ke8.b(this, new xn5((byte) 11), e46Var.a, true, false);
                        if (objB2 == e31Var) {
                            return e31Var;
                        }
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        f46Var2 = (f46) this.m;
                        et2.M(obj);
                        objB2 = obj;
                        list = (List) objB2;
                        if (list.isEmpty()) {
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 8;
                            if (lcVar.y("about:blank", "New tab", this) == e31Var) {
                                return e31Var;
                            }
                        } else if (f46Var2.g) {
                            this.m = null;
                            this.n = list;
                            this.l = (byte) 9;
                            if (e46Var.b(this) == e31Var) {
                                return e31Var;
                            }
                            list2 = list;
                            str5 = ((f46) is0.D0(list2)).a;
                            jMillis = clock.millis();
                            this.m = null;
                            this.n = null;
                            this.l = (byte) 10;
                            if (e46Var.a(str5, jMillis, this) == e31Var) {
                                return e31Var;
                            }
                        }
                        return nm6Var;
                    case qs4.BYTES_FIELD_NUMBER /* 8 */:
                    case lo8.b /* 10 */:
                        et2.M(obj);
                        return nm6Var;
                    case lo8.a /* 9 */:
                        list2 = (List) this.n;
                        et2.M(obj);
                        str5 = ((f46) is0.D0(list2)).a;
                        jMillis = clock.millis();
                        this.m = null;
                        this.n = null;
                        this.l = (byte) 10;
                        if (e46Var.a(str5, jMillis, this) == e31Var) {
                            return e31Var;
                        }
                        return nm6Var;
                    default:
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            default:
                String str7 = (String) obj2;
                lc lcVar2 = (lc) this.m;
                e46 e46Var2 = (e46) lcVar2.l;
                byte b3 = this.l;
                if (b3 != 0) {
                    if (b3 == 1) {
                        et2.M(obj);
                        objC5 = obj;
                    } else {
                        if (b3 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj);
                    }
                    return nm6Var;
                }
                et2.M(obj);
                String str8 = (String) this.n;
                this.l = (byte) 1;
                objC5 = e46Var2.c(str8, this);
                if (objC5 == e31Var) {
                    return e31Var;
                }
                f46 f46Var3 = (f46) objC5;
                if (f46Var3 != null) {
                    String string = j06.K0((String) serializable).toString();
                    f46 f46VarA = f46.a(f46Var3, str7, j06.o0(string) ? str7 : string, null, false, ((Clock) lcVar2.o).millis(), 249);
                    this.l = (byte) 2;
                    if (e46Var2.d(f46VarA, this) == e31Var) {
                        return e31Var;
                    }
                }
                return nm6Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(lc lcVar, String str, g11 g11Var) {
        super(1, g11Var);
        this.o = lcVar;
        this.p = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(m15 m15Var, o61 o61Var, k15 k15Var, g11 g11Var) {
        super(1, g11Var);
        this.n = m15Var;
        this.o = o61Var;
        this.p = k15Var;
    }
}
