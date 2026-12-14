package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class p61 {
    public final xy5 a;

    public p61() {
        this.a = rl3.m(cm6.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public void a(qh6 qh6Var, h11 h11Var) {
        b24 b24Var;
        if (h11Var instanceof b24) {
            b24Var = (b24) h11Var;
            int i = b24Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                b24Var.m = i - Integer.MIN_VALUE;
            } else {
                b24Var = new b24(this, h11Var);
            }
        } else {
            b24Var = new b24(this, h11Var);
        }
        Object obj = b24Var.k;
        int i2 = b24Var.m;
        if (i2 == 0) {
            et2.M(obj);
            b24Var.m = 1;
            this.a.f0(qh6Var, b24Var);
        } else if (i2 != 1) {
            lw.r("call to 'resume' before 'invoke' with coroutine");
        } else {
            et2.M(obj);
            lw.m();
        }
    }

    public sy5 b() {
        return (sy5) this.a.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    public void c(sy5 sy5Var) {
        xy5 xy5Var;
        Object value;
        sy5 sy5Var2;
        sy5Var.getClass();
        do {
            xy5Var = this.a;
            value = xy5Var.getValue();
            sy5Var2 = (sy5) value;
            if ((sy5Var2 instanceof az4) || qp2.o(sy5Var2, cm6.b)) {
                sy5Var2 = sy5Var;
            } else if (sy5Var2 instanceof e51) {
                if (sy5Var.a > ((e51) sy5Var2).a) {
                    sy5Var2 = sy5Var;
                }
            } else if (!(sy5Var2 instanceof gz1)) {
                if (sy5Var2 instanceof fz3) {
                    lw.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return;
                } else {
                    lw.q();
                    return;
                }
            }
        } while (!xy5Var.h(value, sy5Var2));
    }

    public p61(int i) {
        this.a = rl3.m(new int[i]);
    }
}
