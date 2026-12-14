package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class np8 {
    /* JADX WARN: Code duplicated, block: B:103:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0 A[Catch: mq2 -> 0x019a, TRY_ENTER, TRY_LEAVE, TryCatch #7 {mq2 -> 0x019a, blocks: (B:36:0x00c0, B:40:0x00d0, B:53:0x00f4, B:55:0x0108, B:57:0x0116, B:61:0x0123, B:65:0x012b), top: B:114:0x00c0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    /* JADX WARN: Code duplicated, block: B:63:0x0126  */
    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:74:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0174 -> B:18:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(com.aibrowser.runtime.ib3 r27, int r28, int r29, com.aibrowser.runtime.wc1 r30, com.aibrowser.runtime.h11 r31) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aibrowser.runtime.np8.a(com.aibrowser.runtime.ib3, int, int, com.aibrowser.runtime.wc1, com.aibrowser.runtime.h11):java.lang.Object");
    }

    public static final boolean b(boolean z, ib3 ib3Var, int i) {
        nb3 nb3Var = (nb3) ib3Var.c;
        if (z) {
            if (nb3Var.h() > i) {
                return true;
            }
            return nb3Var.h() == i && nb3Var.i() > 0;
        }
        if (nb3Var.h() < i) {
            return true;
        }
        return nb3Var.h() == i && nb3Var.i() < 0;
    }

    public static final boolean c(ib3 ib3Var, int i) {
        return i <= ib3Var.c() && ((nb3) ib3Var.c).h() <= i;
    }
}
