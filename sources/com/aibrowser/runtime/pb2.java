package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class pb2 {
    public int a;
    public int b;
    public final short c;
    public final int d;
    public final double e;
    public final double f;
    public final double g;
    public final double h;
    public final int i;
    public final int j;

    public pb2(y36 y36Var) {
        short sX;
        short sX2;
        this.e = 1.0d;
        this.f = 1.0d;
        this.g = 0.0d;
        this.h = 0.0d;
        this.i = 0;
        this.j = 0;
        short sX3 = y36Var.x();
        this.c = sX3;
        this.d = y36Var.J();
        if ((sX3 & 1) != 0) {
            sX = y36Var.x();
            sX2 = y36Var.x();
        } else {
            int i = y36Var.read();
            sX = (short) (i > 127 ? i - 256 : i);
            int i2 = y36Var.read();
            sX2 = (short) (i2 > 127 ? i2 - 256 : i2);
        }
        if ((sX3 & 2) != 0) {
            this.i = sX;
            this.j = sX2;
        }
        if ((sX3 & 8) != 0) {
            double dX = ((double) y36Var.x()) / 16384.0d;
            this.f = dX;
            this.e = dX;
        } else if ((sX3 & 64) != 0) {
            this.e = ((double) y36Var.x()) / 16384.0d;
            this.f = ((double) y36Var.x()) / 16384.0d;
        } else if ((sX3 & 128) != 0) {
            this.e = ((double) y36Var.x()) / 16384.0d;
            this.g = ((double) y36Var.x()) / 16384.0d;
            this.h = ((double) y36Var.x()) / 16384.0d;
            this.f = ((double) y36Var.x()) / 16384.0d;
        }
    }
}
