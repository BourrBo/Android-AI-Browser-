package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ro8 {
    public static so8 a(Metadata metadata) {
        String string;
        if (metadata.mv().length == 0) {
            lw.n("Provided Metadata instance does not have metadataVersion in it and therefore is malformed and cannot be read.");
            return null;
        }
        uo3 uo3Var = new uo3(metadata.mv(), (metadata.xi() & 8) != 0);
        boolean zA = uo3Var.a(1, 1, 0);
        if (!zA) {
            if (zA) {
                StringBuilder sb = new StringBuilder("while maximum supported version is ");
                sb.append(uo3Var.f ? uo3.g : uo3.h);
                sb.append(". To support newer versions, update the kotlin-metadata-jvm library.");
                string = sb.toString();
            } else {
                string = "while minimum supported version is 1.1.0 (Kotlin 1.0).";
            }
            b35.e("Provided Metadata instance has version ", uo3Var, ", ", string);
            return null;
        }
        try {
            int iK = metadata.k();
            if (iK == 1) {
                return new b33(metadata);
            }
            if (iK == 2) {
                return new c33(metadata);
            }
            if (iK == 3) {
                return new f33(metadata);
            }
            if (iK != 4) {
                if (iK == 5) {
                    return new e33(metadata);
                }
                f33 f33Var = new f33();
                new ww2(metadata.mv());
                metadata.xi();
                return f33Var;
            }
            String[] strArrD1 = metadata.d1();
            strArrD1.getClass();
            List listAsList = Arrays.asList(strArrD1);
            listAsList.getClass();
            new ww2(metadata.mv());
            metadata.xi();
            d33 d33Var = new d33();
            d33Var.a = listAsList;
            return d33Var;
        } catch (Throwable th) {
            if ((th instanceof IllegalArgumentException) || (th instanceof VirtualMachineError) || (th instanceof ThreadDeath)) {
                throw th;
            }
            throw new h81("Exception occurred when reading Kotlin metadata", th);
        }
    }
}
