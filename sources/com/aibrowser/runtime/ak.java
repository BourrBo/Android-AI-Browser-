package com.aibrowser.runtime;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak extends vn0 {
    public final /* synthetic */ byte m;
    public final /* synthetic */ ViewGroup n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ak(ViewGroup viewGroup, byte b) {
        super(1);
        this.m = b;
        this.n = viewGroup;
    }

    @Override // com.aibrowser.runtime.vn0
    public final mw6 g(mw6 mw6Var, List list) {
        byte b = this.m;
        ViewGroup viewGroup = this.n;
        switch (b) {
            case 0:
                return ((bs6) viewGroup).k(mw6Var);
            default:
                kh1 kh1Var = (kh1) viewGroup;
                if (kh1Var.w) {
                    return mw6Var;
                }
                View childAt = kh1Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, kh1Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, kh1Var.getHeight() - childAt.getBottom());
                return (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) ? mw6Var : mw6Var.a.r(iMax, iMax2, iMax3, iMax4);
        }
    }

    @Override // com.aibrowser.runtime.vn0
    public final d14 h(sv6 sv6Var, d14 d14Var) {
        byte b = this.m;
        ViewGroup viewGroup = this.n;
        switch (b) {
            case 0:
                am2 am2Var = ((bs6) viewGroup).J.P.c;
                if (!am2Var.l0.x) {
                    return d14Var;
                }
                long jQ0 = pj6.q0(am2Var.R(0L));
                int i = (int) (jQ0 >> 32);
                if (i < 0) {
                    i = 0;
                }
                int i2 = (int) (jQ0 & 4294967295L);
                if (i2 < 0) {
                    i2 = 0;
                }
                long jP = fo2.n(am2Var).p();
                int i3 = (int) (jP >> 32);
                int i4 = (int) (jP & 4294967295L);
                long j = am2Var.m;
                long jQ1 = pj6.q0(am2Var.R((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                int i5 = i3 - ((int) (jQ1 >> 32));
                if (i5 < 0) {
                    i5 = 0;
                }
                int i6 = i4 - ((int) (jQ1 & 4294967295L));
                if (i6 < 0) {
                    i6 = 0;
                }
                return (i == 0 && i2 == 0 && i5 == 0 && i6 == 0) ? d14Var : new d14((byte) 29, dk.j((qm2) d14Var.l, i, i2, i5, i6), dk.j((qm2) d14Var.m, i, i2, i5, i6), false);
            default:
                kh1 kh1Var = (kh1) viewGroup;
                if (kh1Var.w) {
                    return d14Var;
                }
                View childAt = kh1Var.getChildAt(0);
                int iMax = Math.max(0, childAt.getLeft());
                int iMax2 = Math.max(0, childAt.getTop());
                int iMax3 = Math.max(0, kh1Var.getWidth() - childAt.getRight());
                int iMax4 = Math.max(0, kh1Var.getHeight() - childAt.getBottom());
                if (iMax == 0 && iMax2 == 0 && iMax3 == 0 && iMax4 == 0) {
                    return d14Var;
                }
                qm2 qm2VarB = qm2.b(iMax, iMax2, iMax3, iMax4);
                int i7 = qm2VarB.a;
                qm2 qm2Var = (qm2) d14Var.l;
                int i8 = qm2VarB.b;
                int i9 = qm2VarB.c;
                int i10 = qm2VarB.d;
                return new d14((byte) 29, mw6.a(qm2Var, i7, i8, i9, i10), mw6.a((qm2) d14Var.m, i7, i8, i9, i10), false);
        }
    }
}
