package com.aibrowser.runtime;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m84 extends PrintDocumentAdapter {
    public boolean a;
    public final /* synthetic */ PrintDocumentAdapter b;
    public final /* synthetic */ k82 c;

    public m84(PrintDocumentAdapter printDocumentAdapter, k82 k82Var) {
        this.b = printDocumentAdapter;
        this.c = k82Var;
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onFinish() {
        PrintDocumentAdapter printDocumentAdapter = this.b;
        if (this.a) {
            return;
        }
        this.a = true;
        try {
            this.c.A(new si2((byte) 26));
        } finally {
            printDocumentAdapter.onFinish();
        }
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        this.b.onLayout(printAttributes, printAttributes2, cancellationSignal, layoutResultCallback, bundle);
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onStart() {
        this.b.onStart();
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) {
        this.b.onWrite(pageRangeArr, parcelFileDescriptor, cancellationSignal, writeResultCallback);
    }
}
