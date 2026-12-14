package com.aibrowser.runtime;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dh8 {
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final os1 a(os1 os1Var, yi2 yi2Var, a74 a74Var, pc2 pc2Var, h11 h11Var) {
        vs1 vs1Var;
        List list;
        int i;
        boolean z;
        Bitmap bitmapA;
        int size;
        Bitmap bitmap;
        pc2 pc2Var2;
        os1 os1Var2 = os1Var;
        yi2 yi2Var2 = yi2Var;
        a74 a74Var2 = a74Var;
        if (h11Var instanceof vs1) {
            vs1Var = (vs1) h11Var;
            int i2 = vs1Var.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vs1Var.s = i2 - Integer.MIN_VALUE;
            } else {
                vs1Var = new vs1(h11Var);
            }
        } else {
            vs1Var = new vs1(h11Var);
        }
        Object obj = vs1Var.r;
        int i3 = vs1Var.s;
        if (i3 == 0) {
            et2.M(obj);
            list = (List) ji8.a(yi2Var2, aj2.a);
            if (list.isEmpty()) {
                return os1Var2;
            }
            ni2 ni2Var = os1Var2.a;
            boolean z2 = ni2Var instanceof z40;
            if (!z2 && !((Boolean) ji8.a(yi2Var2, aj2.d)).booleanValue()) {
                return os1Var2;
            }
            i = 0;
            if (z2) {
                Bitmap bitmap2 = ((z40) ni2Var).a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (ix.s0(config, dp6.a)) {
                    bitmapA = bitmap2;
                } else {
                    Drawable drawableA = gl8.a(ni2Var, a74Var2.a.getResources());
                    Bitmap.Config config2 = (Bitmap.Config) ji8.b(a74Var2, bj2.b);
                    jt5 jt5Var = a74Var2.b;
                    dd5 dd5Var = a74Var2.c;
                    jt5 jt5Var2 = (jt5) ji8.b(a74Var2, aj2.b);
                    if (a74Var2.d == rr4.l) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bitmapA = lg8.a(drawableA, config2, jt5Var, dd5Var, jt5Var2, z);
                }
            } else {
                Drawable drawableA2 = gl8.a(ni2Var, a74Var2.a.getResources());
                Bitmap.Config config3 = (Bitmap.Config) ji8.b(a74Var2, bj2.b);
                jt5 jt5Var3 = a74Var2.b;
                dd5 dd5Var2 = a74Var2.c;
                jt5 jt5Var4 = (jt5) ji8.b(a74Var2, aj2.b);
                if (a74Var2.d == rr4.l) {
                    z = true;
                } else {
                    z = false;
                }
                bitmapA = lg8.a(drawableA2, config3, jt5Var3, dd5Var2, jt5Var4, z);
            }
            pc2Var.getClass();
            size = list.size();
            bitmap = bitmapA;
            pc2Var2 = pc2Var;
        } else {
            if (i3 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = vs1Var.q;
            int i5 = vs1Var.p;
            List list2 = vs1Var.o;
            pc2Var2 = vs1Var.n;
            a74 a74Var3 = vs1Var.m;
            yi2 yi2Var3 = vs1Var.l;
            os1 os1Var3 = vs1Var.k;
            et2.M(obj);
            et2.s(vs1Var.getContext());
            size = i4;
            os1Var2 = os1Var3;
            bitmap = (Bitmap) obj;
            list = list2;
            a74Var2 = a74Var3;
            i = i5 + 1;
            yi2Var2 = yi2Var3;
        }
        if (i >= size) {
            pc2Var2.getClass();
            return new os1(new z40(bitmap), os1Var2.b, os1Var2.c, os1Var2.d);
        }
        if (list.get(i) != null) {
            zu3.c();
            return null;
        }
        jt5 jt5Var5 = a74Var2.b;
        vs1Var.k = os1Var2;
        vs1Var.l = yi2Var2;
        vs1Var.m = a74Var2;
        vs1Var.n = pc2Var2;
        vs1Var.o = list;
        vs1Var.p = i;
        vs1Var.q = size;
        vs1Var.s = 1;
        throw null;
    }
}
