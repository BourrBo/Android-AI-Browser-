package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nt4 {
    public static final vk3 a;

    static {
        vk3 vk3Var = new vk3();
        g35 g35Var = f35.a;
        vk3Var.put(g35Var.b(String.class), e06.a);
        vk3Var.put(g35Var.b(Character.TYPE), bo0.a);
        vk3Var.put(g35Var.b(char[].class), xn0.c);
        vk3Var.put(g35Var.b(Double.TYPE), ak1.a);
        vk3Var.put(g35Var.b(double[].class), wj1.c);
        vk3Var.put(g35Var.b(Float.TYPE), y02.a);
        vk3Var.put(g35Var.b(float[].class), w02.c);
        vk3Var.put(g35Var.b(Long.TYPE), yi3.a);
        vk3Var.put(g35Var.b(long[].class), ni3.c);
        vk3Var.put(g35Var.b(pl6.class), tl6.a);
        vk3Var.put(g35Var.b(Integer.TYPE), co2.a);
        vk3Var.put(g35Var.b(int[].class), on2.c);
        vk3Var.put(g35Var.b(kl6.class), ol6.a);
        vk3Var.put(g35Var.b(Short.TYPE), br5.a);
        vk3Var.put(g35Var.b(short[].class), ar5.c);
        vk3Var.put(g35Var.b(vl6.class), zl6.a);
        vk3Var.put(g35Var.b(Byte.TYPE), qf0.a);
        vk3Var.put(g35Var.b(byte[].class), mf0.c);
        vk3Var.put(g35Var.b(el6.class), il6.a);
        vk3Var.put(g35Var.b(Boolean.TYPE), f60.a);
        vk3Var.put(g35Var.b(boolean[].class), e60.c);
        vk3Var.put(g35Var.b(nm6.class), om6.b);
        vk3Var.put(g35Var.b(Void.class), t04.a);
        try {
            gy2 gy2VarB = g35Var.b(un1.class);
            zs8 zs8Var = un1.l;
            vk3Var.put(gy2VarB, xn1.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        try {
            vk3Var.put(f35.a.b(ql6.class), sl6.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
        }
        try {
            vk3Var.put(f35.a.b(ll6.class), nl6.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        try {
            vk3Var.put(f35.a.b(wl6.class), yl6.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused4) {
        }
        try {
            vk3Var.put(f35.a.b(fl6.class), hl6.c);
        } catch (ClassNotFoundException | NoClassDefFoundError unused5) {
        }
        try {
            vk3Var.put(f35.a.b(ep6.class), fp6.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused6) {
        }
        try {
            gy2 gy2VarB2 = f35.a.b(en2.class);
            en2 en2Var = en2.m;
            vk3Var.put(gy2VarB2, kn2.a);
        } catch (ClassNotFoundException | NoClassDefFoundError unused7) {
        }
        a = vk3Var.b();
    }

    public static final kt4 a(String str) {
        Object it = ((xk3) a.values()).iterator();
        while (((tk3) it).hasNext()) {
            zz2 zz2Var = (zz2) ((uk3) it).next();
            if (str.equals(zz2Var.d().a())) {
                lw.n(k06.N("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + f35.a.b(zz2Var.getClass()).C() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return null;
            }
        }
        return new kt4(str, ht4.b);
    }

    public static final zz2 b(gy2 gy2Var) {
        gy2Var.getClass();
        return (zz2) a.get(gy2Var);
    }
}
