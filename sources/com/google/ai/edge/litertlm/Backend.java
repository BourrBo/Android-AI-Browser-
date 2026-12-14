package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.dd1;
import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/google/ai/edge/litertlm/Backend;", "", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "CPU", "GPU", "NPU", "GOOGLE_TENSOR", "Lcom/google/ai/edge/litertlm/Backend$CPU;", "Lcom/google/ai/edge/litertlm/Backend$GOOGLE_TENSOR;", "Lcom/google/ai/edge/litertlm/Backend$GPU;", "Lcom/google/ai/edge/litertlm/Backend$NPU;", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class Backend {
    private final String name;

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/ai/edge/litertlm/Backend$GOOGLE_TENSOR;", "Lcom/google/ai/edge/litertlm/Backend;", "<init>", "()V", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class GOOGLE_TENSOR extends Backend {
        public GOOGLE_TENSOR() {
            super("GOOGLE_TENSOR_ARTISAN", null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/ai/edge/litertlm/Backend$GPU;", "Lcom/google/ai/edge/litertlm/Backend;", "<init>", "()V", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class GPU extends Backend {
        public GPU() {
            super("GPU", null);
        }
    }

    private Backend(String str) {
        this.name = str;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ Backend(String str, ea1 ea1Var) {
        this(str);
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/ai/edge/litertlm/Backend$NPU;", "Lcom/google/ai/edge/litertlm/Backend;", "nativeLibraryDir", "", "<init>", "(Ljava/lang/String;)V", "getNativeLibraryDir", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class NPU extends Backend {
        private final String nativeLibraryDir;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NPU(String str) {
            super("NPU", null);
            str.getClass();
            this.nativeLibraryDir = str;
        }

        public static /* synthetic */ NPU copy$default(NPU npu, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = npu.nativeLibraryDir;
            }
            return npu.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getNativeLibraryDir() {
            return this.nativeLibraryDir;
        }

        public final NPU copy(String nativeLibraryDir) {
            nativeLibraryDir.getClass();
            return new NPU(nativeLibraryDir);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NPU) && qp2.o(this.nativeLibraryDir, ((NPU) other).nativeLibraryDir);
        }

        public final String getNativeLibraryDir() {
            return this.nativeLibraryDir;
        }

        public int hashCode() {
            return this.nativeLibraryDir.hashCode();
        }

        public String toString() {
            return ps4.l("NPU(nativeLibraryDir=", this.nativeLibraryDir, ")");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public NPU() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ NPU(String str, int i, ea1 ea1Var) {
            this((i & 1) != 0 ? "" : str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bRL\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004r*\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u001c\b\u0010\u0012\u0018\b\u000bB\u0014\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0002\u0012\u0006\b\u0013\u0012\u0002\b\f¢\u0006\u0010\n\u0002\u0010\t\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\b¨\u0006\u001f"}, d2 = {"Lcom/google/ai/edge/litertlm/Backend$CPU;", "Lcom/google/ai/edge/litertlm/Backend;", "threadCount", "", "numOfThreads", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getThreadCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumOfThreads$annotations", "()V", "getNumOfThreads", "Lkotlin/Deprecated;", "message", "Use threadCount instead", "replaceWith", "Lkotlin/ReplaceWith;", "expression", "imports", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/google/ai/edge/litertlm/Backend$CPU;", "equals", "", "other", "", "hashCode", "toString", "", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class CPU extends Backend {
        private final Integer numOfThreads;
        private final Integer threadCount;

        public /* synthetic */ CPU(Integer num, Integer num2, int i, ea1 ea1Var) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        public static /* synthetic */ CPU copy$default(CPU cpu, Integer num, Integer num2, int i, Object obj) {
            if ((i & 1) != 0) {
                num = cpu.threadCount;
            }
            if ((i & 2) != 0) {
                num2 = cpu.numOfThreads;
            }
            return cpu.copy(num, num2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getThreadCount() {
            return this.threadCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getNumOfThreads() {
            return this.numOfThreads;
        }

        public final CPU copy(Integer threadCount, Integer numOfThreads) {
            return new CPU(threadCount, numOfThreads);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CPU)) {
                return false;
            }
            CPU cpu = (CPU) other;
            return qp2.o(this.threadCount, cpu.threadCount) && qp2.o(this.numOfThreads, cpu.numOfThreads);
        }

        public final Integer getNumOfThreads() {
            return this.numOfThreads;
        }

        public final Integer getThreadCount() {
            return this.threadCount;
        }

        public int hashCode() {
            Integer num = this.threadCount;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.numOfThreads;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            return "CPU(threadCount=" + this.threadCount + ", numOfThreads=" + this.numOfThreads + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CPU() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public CPU(Integer num, Integer num2) {
            super("CPU", null);
            this.threadCount = num;
            this.numOfThreads = num2;
        }

        @dd1
        public static /* synthetic */ void getNumOfThreads$annotations() {
        }
    }
}
