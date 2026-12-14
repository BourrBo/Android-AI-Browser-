package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bs1 implements f12 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public bs1(o82 o82Var, f12 f12Var) {
        this.k = (byte) 2;
        this.m = o82Var;
        this.l = f12Var;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x019f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:89:0x0161  */
    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        as1 as1Var;
        a22 a22Var;
        i22 i22Var;
        l22 l22Var;
        byte b = this.k;
        int i = 0;
        e31 e31Var = e31.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                if (g11Var instanceof as1) {
                    as1Var = (as1) g11Var;
                    int i2 = as1Var.l;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        as1Var.l = i2 - Integer.MIN_VALUE;
                    } else {
                        as1Var = new as1(this, g11Var);
                    }
                } else {
                    as1Var = new as1(this, g11Var);
                }
                Object obj4 = as1Var.k;
                int i3 = as1Var.l;
                if (i3 == 0) {
                    et2.M(obj4);
                    r91 r91VarA = ((hs1) obj2).a((String) obj);
                    as1Var.l = 1;
                    if (((f12) obj3).d(r91VarA, as1Var) == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i3 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    et2.M(obj4);
                }
                return nm6Var;
            case 1:
                if (g11Var instanceof a22) {
                    a22Var = (a22) g11Var;
                    int i4 = a22Var.m;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        a22Var.m = i4 - Integer.MIN_VALUE;
                    } else {
                        a22Var = new a22(this, g11Var);
                    }
                } else {
                    a22Var = new a22(this, g11Var);
                }
                Object obj5 = a22Var.k;
                int i5 = a22Var.m;
                try {
                    if (i5 == 0) {
                        et2.M(obj5);
                        a22Var.m = 1;
                        if (((f12) obj3).d(obj, a22Var) == e31Var) {
                            return e31Var;
                        }
                    } else {
                        if (i5 != 1) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(obj5);
                    }
                    return nm6Var;
                } catch (Throwable th) {
                    ((m15) obj2).k = th;
                    throw th;
                }
            case 2:
                if (g11Var instanceof i22) {
                    i22Var = (i22) g11Var;
                    int i6 = i22Var.l;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        i22Var.l = i6 - Integer.MIN_VALUE;
                    } else {
                        i22Var = new i22(this, g11Var);
                    }
                } else {
                    i22Var = new i22(this, g11Var);
                }
                Object objInvoke = i22Var.k;
                int i7 = i22Var.l;
                if (i7 != 0) {
                    if (i7 == 1) {
                        i = i22Var.o;
                        obj = i22Var.n;
                        et2.M(objInvoke);
                    } else {
                        if (i7 != 2) {
                            lw.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        et2.M(objInvoke);
                    }
                    return nm6Var;
                }
                et2.M(objInvoke);
                i22Var.n = obj;
                i22Var.o = 0;
                i22Var.l = 1;
                objInvoke = ((o82) obj2).invoke(obj, i22Var);
                if (objInvoke == e31Var) {
                    return e31Var;
                }
                if (!((Boolean) objInvoke).booleanValue()) {
                    throw new h(this);
                }
                i22Var.n = null;
                i22Var.o = i;
                i22Var.l = 2;
                if (((f12) obj3).d(obj, i22Var) == e31Var) {
                    return e31Var;
                }
                return nm6Var;
            case 3:
                if (g11Var instanceof l22) {
                    l22Var = (l22) g11Var;
                    int i8 = l22Var.l;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        l22Var.l = i8 - Integer.MIN_VALUE;
                    } else {
                        l22Var = new l22(this, g11Var);
                    }
                } else {
                    l22Var = new l22(this, g11Var);
                }
                Object objInvoke2 = l22Var.k;
                int i9 = l22Var.l;
                if (i9 == 0) {
                    et2.M(objInvoke2);
                    l22Var.n = obj;
                    l22Var.l = 1;
                    objInvoke2 = ((o82) obj3).invoke(obj, l22Var);
                    if (objInvoke2 == e31Var) {
                        return e31Var;
                    }
                } else {
                    if (i9 != 1) {
                        lw.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = l22Var.n;
                    et2.M(objInvoke2);
                }
                if (!((Boolean) objInvoke2).booleanValue()) {
                    return nm6Var;
                }
                ((m15) obj2).k = obj;
                throw new h(this);
            case 4:
                mo2 mo2Var = (mo2) obj;
                ArrayList arrayList = (ArrayList) obj3;
                if (mo2Var instanceof c32) {
                    arrayList.add(mo2Var);
                } else if (mo2Var instanceof d32) {
                    arrayList.remove(((d32) mo2Var).a());
                }
                ((ku3) obj2).setValue(Boolean.valueOf(!arrayList.isEmpty()));
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                mo2 mo2Var2 = (mo2) obj;
                bi biVar = (bi) obj3;
                if (!(mo2Var2 instanceof ct4)) {
                    d31 d31Var = (d31) obj2;
                    ti tiVar = biVar.D;
                    if (tiVar == null) {
                        tiVar = new ti(biVar.z, biVar.C);
                        t60.D(biVar);
                        biVar.D = tiVar;
                    }
                    tiVar.f(mo2Var2, d31Var);
                } else if (biVar.G) {
                    biVar.e1((ct4) mo2Var2);
                } else {
                    biVar.H.a(mo2Var2);
                }
                return nm6Var;
            default:
                mo2 mo2Var3 = (mo2) obj;
                k15 k15Var = (k15) obj3;
                if (mo2Var3 instanceof at4) {
                    k15Var.k++;
                } else if ((mo2Var3 instanceof bt4) || (mo2Var3 instanceof zs4)) {
                    k15Var.k--;
                }
                boolean z = k15Var.k > 0;
                pd6 pd6Var = (pd6) obj2;
                if (pd6Var.B != z) {
                    pd6Var.B = z;
                    ip2.y(pd6Var);
                }
                return nm6Var;
        }
    }

    public /* synthetic */ bs1(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
