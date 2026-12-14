package com.aibrowser.runtime;

import java.nio.ByteBuffer;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uc8 {
    public static boolean a(ck0 ck0Var) {
        if (!te0.d.contains(ck0Var.getName())) {
            return false;
        }
        if (is0.y0(te0.c, tf1.c(ck0Var)) && ck0Var.K().isEmpty()) {
            return true;
        }
        if (!y23.A(ck0Var)) {
            return false;
        }
        Collection collectionR = ck0Var.r();
        collectionR.getClass();
        Collection<ck0> collection = collectionR;
        if (collection.isEmpty()) {
            return false;
        }
        for (ck0 ck0Var2 : collection) {
            ck0Var2.getClass();
            if (a(ck0Var2)) {
                return true;
            }
        }
        return false;
    }

    public static w67 b(ByteBuffer byteBuffer, id7 id7Var) {
        int i;
        byte[] bArrArray = byteBuffer.array();
        int i2 = id7Var.n;
        int i3 = 1;
        if (i2 != 1) {
            if (i2 == 2) {
                i = 3;
            } else if (i2 == 3) {
                i = 2;
            }
            return new w67(bArrArray, 1000 * id7Var.o, new y77(id7Var.l, id7Var.m), i);
        }
        i3 = 4;
        i = i3;
        return new w67(bArrArray, 1000 * id7Var.o, new y77(id7Var.l, id7Var.m), i);
    }
}
