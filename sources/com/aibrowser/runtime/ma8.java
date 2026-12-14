package com.aibrowser.runtime;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ma8 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(vw5 vw5Var, h11 h11Var) {
        yo6 yo6Var;
        vw5 vw5Var2;
        Throwable th;
        id0 id0Var;
        if (h11Var instanceof yo6) {
            yo6Var = (yo6) h11Var;
            int i = yo6Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                yo6Var.n = i - Integer.MIN_VALUE;
            } else {
                yo6Var = new yo6(h11Var);
            }
        } else {
            yo6Var = new yo6(h11Var);
        }
        Object obj = yo6Var.m;
        int i2 = yo6Var.n;
        if (i2 != 0) {
            if (i2 != 1) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            id0Var = yo6Var.l;
            vw5Var2 = yo6Var.k;
            try {
                et2.M(obj);
                a98.a(vw5Var2, null);
                return id0Var;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    a98.a(vw5Var2, th);
                    throw th3;
                }
            }
        }
        et2.M(obj);
        try {
            id0 id0Var2 = new id0();
            yo6Var.k = vw5Var;
            yo6Var.l = id0Var2;
            yo6Var.n = 1;
            vw5Var.k.z(id0Var2);
            nm6 nm6Var = nm6.a;
            e31 e31Var = e31.k;
            if (nm6Var == e31Var) {
                return e31Var;
            }
            vw5Var2 = vw5Var;
            id0Var = id0Var2;
            a98.a(vw5Var2, null);
            return id0Var;
        } catch (Throwable th4) {
            vw5Var2 = vw5Var;
            th = th4;
            throw th;
        }
    }

    public static je0 b(InputStream inputStream) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        yn2 yn2Var = new yn2(1, dataInputStream.readInt(), 1);
        ArrayList arrayList = new ArrayList(js0.p0(yn2Var, 10));
        Iterator it = yn2Var.iterator();
        while (((xn2) it).m) {
            ((rn2) it).nextInt();
            arrayList.add(Integer.valueOf(dataInputStream.readInt()));
        }
        int[] iArrI1 = is0.i1(arrayList);
        int[] iArrCopyOf = Arrays.copyOf(iArrI1, iArrI1.length);
        return new je0(Arrays.copyOf(iArrCopyOf, iArrCopyOf.length));
    }
}
