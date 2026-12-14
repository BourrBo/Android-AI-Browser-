package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dj6 implements k82 {
    public static final dj6 l = new dj6((byte) 0);
    public static final dj6 m = new dj6((byte) 1);
    public static final dj6 n = new dj6((byte) 2);
    public static final dj6 o = new dj6((byte) 3);
    public static final dj6 p = new dj6((byte) 4);
    public static final dj6 q = new dj6((byte) 5);
    public static final dj6 r = new dj6((byte) 6);
    public static final dj6 s = new dj6((byte) 7);
    public static final dj6 t = new dj6((byte) 8);
    public static final dj6 u = new dj6((byte) 9);
    public static final dj6 v = new dj6((byte) 10);
    public final /* synthetic */ byte k;

    public /* synthetic */ dj6(byte b) {
        this.k = b;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        boolean z = false;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                rw4 rw4Var = (rw4) obj;
                rw4Var.getClass();
                return Integer.valueOf(rw4Var.n.size());
            case 1:
                ur5 ur5Var = (ur5) obj;
                ur5Var.getClass();
                return ur5Var;
            case 2:
                su4 su4Var = (su4) obj;
                su4Var.getClass();
                return su4Var;
            case 3:
                ak0 ak0Var = (ak0) obj;
                ak0Var.getClass();
                return ak0Var;
            case 4:
                f91 f91Var = (f91) obj;
                f91Var.getClass();
                return Boolean.valueOf(f91Var instanceof ak0);
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                f91 f91Var2 = (f91) obj;
                f91Var2.getClass();
                return Boolean.valueOf(!(f91Var2 instanceof xz0));
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                f91 f91Var3 = (f91) obj;
                f91Var3.getClass();
                List typeParameters = ((ak0) f91Var3).getTypeParameters();
                typeParameters.getClass();
                return new os0(typeParameters, (byte) 0);
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                pn6 pn6Var = (pn6) obj;
                pn6Var.getClass();
                pq0 pq0VarA = pn6Var.o0().A();
                if (pq0VarA != null && (pq0VarA instanceof tj6) && (((tj6) pq0VarA).q() instanceof vg1)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                pn6 pn6Var2 = (pn6) obj;
                pn6Var2.getClass();
                pq0 pq0VarA2 = pn6Var2.o0().A();
                if (pq0VarA2 != null && ((pq0VarA2 instanceof vg1) || (pq0VarA2 instanceof tj6))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case lo8.a /* 9 */:
                a03 a03Var = (a03) obj;
                c62 c62Var = uo6.a;
                a03Var.getClass();
                return uo6.s(a03Var);
            case lo8.b /* 10 */:
                return null;
            case 11:
                ((x43) obj).getClass();
                return null;
            case lo8.c /* 12 */:
                ((aq0) obj).getClass();
                return qw5.h;
            case 13:
                ck0 ck0Var = (ck0) obj;
                if (ck0Var.h() == 1) {
                    f91 f91VarQ = ck0Var.q();
                    f91VarQ.getClass();
                    String str = os2.a;
                    if (os2.j.containsKey(rf1.f((uq3) f91VarQ))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 14:
                return ((yh3) obj).b.a();
            case xb8.e /* 15 */:
                return (ck0) obj;
            case 16:
                return (ck0) obj;
            case 17:
                or5 or5Var = (or5) obj;
                or5Var.getClass();
                us2 us2Var = zr4.b;
                or5Var.a("java/util/function/Consumer", us2Var, us2Var);
                return nm6Var;
            case 18:
                or5 or5Var2 = (or5) obj;
                or5Var2.getClass();
                or5Var2.a("java/lang/Object", zr4.b);
                return nm6Var;
            case 19:
                or5 or5Var3 = (or5) obj;
                or5Var3.getClass();
                or5Var3.a("java/lang/Object", zr4.b);
                return nm6Var;
            case 20:
                or5 or5Var4 = (or5) obj;
                or5Var4.getClass();
                or5Var4.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 21:
                or5 or5Var5 = (or5) obj;
                or5Var5.getClass();
                or5Var5.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 22:
                or5 or5Var6 = (or5) obj;
                or5Var6.getClass();
                or5Var6.a("java/lang/Object", zr4.b);
                return nm6Var;
            case 23:
                or5 or5Var7 = (or5) obj;
                or5Var7.getClass();
                or5Var7.a("java/lang/Object", zr4.b);
                return nm6Var;
            case 24:
                or5 or5Var8 = (or5) obj;
                or5Var8.getClass();
                or5Var8.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 25:
                or5 or5Var9 = (or5) obj;
                or5Var9.getClass();
                or5Var9.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 26:
                or5 or5Var10 = (or5) obj;
                or5Var10.getClass();
                or5Var10.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 27:
                or5 or5Var11 = (or5) obj;
                or5Var11.getClass();
                or5Var11.c("java/lang/Object", zr4.b);
                return nm6Var;
            case 28:
                or5 or5Var12 = (or5) obj;
                or5Var12.getClass();
                us2 us2Var2 = zr4.b;
                or5Var12.c("java/util/Spliterator", us2Var2, us2Var2);
                return nm6Var;
            default:
                or5 or5Var13 = (or5) obj;
                or5Var13.getClass();
                us2 us2Var3 = zr4.b;
                or5Var13.a("java/util/function/BiConsumer", us2Var3, us2Var3, us2Var3);
                return nm6Var;
        }
    }

    public /* synthetic */ dj6(Object obj, byte b) {
        this.k = b;
    }
}
