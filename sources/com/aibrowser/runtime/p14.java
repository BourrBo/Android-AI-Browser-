package com.aibrowser.runtime;

import android.util.Log;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class p14 extends b46 {
    public int f;
    public int g;
    public short h;
    public int i;
    public byte[] j;
    public int k;
    public int l;
    public int m;
    public long n;
    public long o;
    public int p;
    public int q;

    @Override // com.aibrowser.runtime.b46
    public final void a(ci6 ci6Var, y36 y36Var) throws EOFException {
        this.f = y36Var.J();
        y36Var.x();
        this.g = y36Var.J();
        y36Var.J();
        this.h = y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        y36Var.x();
        this.i = y36Var.x();
        this.j = y36Var.j(10);
        y36Var.H();
        y36Var.H();
        y36Var.H();
        y36Var.H();
        y36Var.D(4, io0.a);
        this.k = y36Var.J();
        y36Var.J();
        y36Var.J();
        try {
            this.l = y36Var.x();
            this.m = y36Var.x();
            y36Var.x();
            y36Var.J();
            y36Var.J();
            if (this.f >= 1) {
                try {
                    this.n = y36Var.H();
                    this.o = y36Var.H();
                } catch (EOFException e) {
                    this.f = 0;
                    Log.w("PdfBox-Android", "Could not read all expected parts of version >= 1, setting version to 0", e);
                    this.d = true;
                    return;
                }
            }
            if (this.f >= 2) {
                try {
                    this.p = y36Var.x();
                    this.q = y36Var.x();
                    y36Var.J();
                    y36Var.J();
                    y36Var.J();
                } catch (EOFException e2) {
                    this.f = 1;
                    Log.w("PdfBox-Android", "Could not read all expected parts of version >= 2, setting version to 1", e2);
                    this.d = true;
                    return;
                }
            }
            this.d = true;
        } catch (EOFException unused) {
            Log.d("PdfBox-Android", "EOF, probably some legacy TrueType font");
            this.d = true;
        }
    }
}
