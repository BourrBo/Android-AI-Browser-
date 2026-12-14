package com.google.ai.edge.litertlm;

import com.aibrowser.runtime.a91;
import com.aibrowser.runtime.af3;
import com.aibrowser.runtime.cu4;
import com.aibrowser.runtime.du4;
import com.aibrowser.runtime.e12;
import com.aibrowser.runtime.e31;
import com.aibrowser.runtime.ea1;
import com.aibrowser.runtime.et2;
import com.aibrowser.runtime.fo2;
import com.aibrowser.runtime.fu2;
import com.aibrowser.runtime.g11;
import com.aibrowser.runtime.ik0;
import com.aibrowser.runtime.iq1;
import com.aibrowser.runtime.is0;
import com.aibrowser.runtime.kd0;
import com.aibrowser.runtime.lw;
import com.aibrowser.runtime.mq1;
import com.aibrowser.runtime.nm6;
import com.aibrowser.runtime.o82;
import com.aibrowser.runtime.ps4;
import com.aibrowser.runtime.qp2;
import com.aibrowser.runtime.qt2;
import com.aibrowser.runtime.sm8;
import com.aibrowser.runtime.x26;
import com.aibrowser.runtime.xe3;
import com.aibrowser.runtime.ye3;
import com.aibrowser.runtime.ze3;
import com.aibrowser.runtime.zu2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 P2\u00060\u0001j\u0002`\u0002:\u0002QPB-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJu\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJu\u0010\u001e\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\"Ju\u0010\u001e\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010$J}\u0010(\u001a\u00020'2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010)J}\u0010(\u001a\u00020'2\u0006\u0010!\u001a\u00020 2\u0006\u0010&\u001a\u00020%2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010*J}\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020%2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010+J{\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0,2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010-J{\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0,2\u0006\u0010!\u001a\u00020 2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010.J{\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0,2\u0006\u0010#\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b(\u0010/J\r\u00100\u001a\u00020'¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u000202H\u0007¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J-\u00107\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u000fH\u0007¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020'H\u0016¢\u0006\u0004\b;\u00101J#\u0010>\u001a\u0004\u0018\u00010\u001c2\u0006\u0010=\u001a\u00020<2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020<2\u0006\u0010@\u001a\u00020<H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020'H\u0002¢\u0006\u0004\bC\u00101R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010DR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bF\u0010GR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010H\u001a\u0004\bK\u0010JR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0011\u0010O\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\bO\u0010J¨\u0006R"}, d2 = {"Lcom/google/ai/edge/litertlm/Conversation;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "handle", "Lcom/google/ai/edge/litertlm/ToolManager;", "toolManager", "", "automaticToolCalling", "enableResponseFormat", "<init>", "(JLcom/google/ai/edge/litertlm/ToolManager;ZZ)V", "Lcom/google/ai/edge/litertlm/Message;", "message", "", "", "", "extraContext", "Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "repetitionPenaltyConfig", "Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "noRepeatNgramConfig", "Lcom/google/ai/edge/litertlm/SuppressTokensConfig;", "suppressTokensConfig", "", "maxOutputToken", "Lcom/google/ai/edge/litertlm/ThinkingConfig;", "thinkingConfig", "Lcom/google/ai/edge/litertlm/ResponseFormat;", "responseFormat", "sendMessage", "(Lcom/google/ai/edge/litertlm/Message;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/google/ai/edge/litertlm/Message;", "Lcom/google/ai/edge/litertlm/Contents;", "contents", "(Lcom/google/ai/edge/litertlm/Contents;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/google/ai/edge/litertlm/Message;", "text", "(Ljava/lang/String;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/google/ai/edge/litertlm/Message;", "Lcom/google/ai/edge/litertlm/MessageCallback;", "callback", "Lcom/aibrowser/runtime/nm6;", "sendMessageAsync", "(Lcom/google/ai/edge/litertlm/Message;Lcom/google/ai/edge/litertlm/MessageCallback;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)V", "(Lcom/google/ai/edge/litertlm/Contents;Lcom/google/ai/edge/litertlm/MessageCallback;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)V", "(Ljava/lang/String;Lcom/google/ai/edge/litertlm/MessageCallback;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)V", "Lcom/aibrowser/runtime/e12;", "(Lcom/google/ai/edge/litertlm/Message;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/aibrowser/runtime/e12;", "(Lcom/google/ai/edge/litertlm/Contents;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/aibrowser/runtime/e12;", "(Ljava/lang/String;Ljava/util/Map;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ThinkingConfig;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/aibrowser/runtime/e12;", "cancelProcess", "()V", "Lcom/google/ai/edge/litertlm/BenchmarkInfo;", "getBenchmarkInfo", "()Lcom/google/ai/edge/litertlm/BenchmarkInfo;", "getTokenCount", "()I", "renderMessageIntoString", "(Lcom/google/ai/edge/litertlm/Message;Ljava/util/Map;)Ljava/lang/String;", "renderPrefaceIntoString", "()Ljava/lang/String;", "close", "Lcom/aibrowser/runtime/zu2;", "currentMessageJson", "resolveResponseFormat", "(Lcom/aibrowser/runtime/zu2;Lcom/google/ai/edge/litertlm/ResponseFormat;)Lcom/google/ai/edge/litertlm/ResponseFormat;", "toolCallsJsonObject", "handleToolCalls", "(Lcom/aibrowser/runtime/zu2;)Lcom/aibrowser/runtime/zu2;", "checkIsAlive", "J", "Lcom/google/ai/edge/litertlm/ToolManager;", "getToolManager", "()Lcom/google/ai/edge/litertlm/ToolManager;", "Z", "getAutomaticToolCalling", "()Z", "getEnableResponseFormat", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isAlive", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isAlive", "Companion", "JniMessageCallbackImpl", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class Conversation implements AutoCloseable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int RECURRING_TOOL_CALL_LIMIT = 25;
    private final AtomicBoolean _isAlive;
    private final boolean automaticToolCalling;
    private final boolean enableResponseFormat;
    private final long handle;
    private final ToolManager toolManager;

    /* JADX INFO: renamed from: com.google.ai.edge.litertlm.Conversation$sendMessageAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @a91(c = "com.google.ai.edge.litertlm.Conversation$sendMessageAsync$1", f = "Conversation.kt", l = {474}, m = "invokeSuspend", v = 2)
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/aibrowser/runtime/du4;", "Lcom/google/ai/edge/litertlm/Message;", "Lcom/aibrowser/runtime/nm6;", "<anonymous>", "(Lcom/aibrowser/runtime/du4;)V"}, k = 3, mv = {2, 4, 0})
    public static final class AnonymousClass1 extends x26 implements o82 {
        final /* synthetic */ Map<String, Object> $extraContext;
        final /* synthetic */ Integer $maxOutputToken;
        final /* synthetic */ Message $message;
        final /* synthetic */ NoRepeatNgramConfig $noRepeatNgramConfig;
        final /* synthetic */ RepetitionPenaltyConfig $repetitionPenaltyConfig;
        final /* synthetic */ ResponseFormat $responseFormat;
        final /* synthetic */ SuppressTokensConfig $suppressTokensConfig;
        final /* synthetic */ ThinkingConfig $thinkingConfig;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, g11<? super AnonymousClass1> g11Var) {
            super(2, g11Var);
            this.$message = message;
            this.$extraContext = map;
            this.$repetitionPenaltyConfig = repetitionPenaltyConfig;
            this.$noRepeatNgramConfig = noRepeatNgramConfig;
            this.$suppressTokensConfig = suppressTokensConfig;
            this.$maxOutputToken = num;
            this.$thinkingConfig = thinkingConfig;
            this.$responseFormat = responseFormat;
        }

        @Override // com.aibrowser.runtime.s10
        public final g11<nm6> create(Object obj, g11<?> g11Var) {
            AnonymousClass1 anonymousClass1 = Conversation.this.new AnonymousClass1(this.$message, this.$extraContext, this.$repetitionPenaltyConfig, this.$noRepeatNgramConfig, this.$suppressTokensConfig, this.$maxOutputToken, this.$thinkingConfig, this.$responseFormat, g11Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // com.aibrowser.runtime.o82
        public final Object invoke(du4 du4Var, g11<? super nm6> g11Var) {
            return ((AnonymousClass1) create(du4Var, g11Var)).invokeSuspend(nm6.a);
        }

        @Override // com.aibrowser.runtime.s10
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                et2.M(obj);
                final du4 du4Var = (du4) this.L$0;
                Conversation.this.sendMessageAsync(this.$message, new MessageCallback() { // from class: com.google.ai.edge.litertlm.Conversation.sendMessageAsync.1.1
                    @Override // com.google.ai.edge.litertlm.MessageCallback
                    public void onDone() {
                        ((cu4) du4Var).m0(null);
                    }

                    @Override // com.google.ai.edge.litertlm.MessageCallback
                    public void onError(Throwable throwable) {
                        throwable.getClass();
                        ((cu4) du4Var).m0(throwable);
                    }

                    @Override // com.google.ai.edge.litertlm.MessageCallback
                    public void onMessage(Message message) {
                        message.getClass();
                        ((cu4) du4Var).l(message);
                    }
                }, this.$extraContext, this.$repetitionPenaltyConfig, this.$noRepeatNgramConfig, this.$suppressTokensConfig, this.$maxOutputToken, this.$thinkingConfig, this.$responseFormat);
                a aVar = new a();
                this.label = 1;
                Object objF = fo2.f(du4Var, aVar, this);
                e31 e31Var = e31.k;
                if (objF == e31Var) {
                    return e31Var;
                }
            } else {
                if (i != 1) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            return nm6.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ Conversation(long j, ToolManager toolManager, boolean z, boolean z2, int i, ea1 ea1Var) {
        this(j, (i & 2) != 0 ? new ToolManager(null, 1, 0 == true ? 1 : 0) : toolManager, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    private final void checkIsAlive() {
        if (isAlive()) {
            return;
        }
        lw.r("Conversation is not alive.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zu2 handleToolCalls(zu2 toolCallsJsonObject) {
        qt2 qt2Var = (qt2) toolCallsJsonObject.k.get("tool_calls");
        qt2 qt2Var2 = new qt2();
        Iterator it = qt2Var.k.iterator();
        it.getClass();
        while (it.hasNext()) {
            af3 af3Var = ((fu2) it.next()).a().k;
            if (af3Var.containsKey("function")) {
                zu2 zu2Var = (zu2) af3Var.get("function");
                String strB = zu2Var.f("name").b();
                zu2 zu2Var2 = (zu2) zu2Var.k.get("arguments");
                ToolManager toolManager = this.toolManager;
                strB.getClass();
                zu2Var2.getClass();
                fu2 fu2VarExecute = toolManager.execute(strB, zu2Var2);
                zu2 zu2Var3 = new zu2();
                zu2Var3.e("type", "tool_response");
                zu2Var3.e("name", strB);
                zu2Var3.c("response", fu2VarExecute);
                qt2Var2.c(zu2Var3);
            }
        }
        zu2 zu2Var4 = new zu2();
        zu2Var4.e("role", "tool");
        zu2Var4.c("content", qt2Var2);
        return zu2Var4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String renderMessageIntoString$default(Conversation conversation, Message message, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = mq1.k;
        }
        return conversation.renderMessageIntoString(message, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResponseFormat resolveResponseFormat(zu2 currentMessageJson, ResponseFormat responseFormat) {
        if (responseFormat != null) {
            fu2 fu2VarF = currentMessageJson.f("role");
            boolean zO = qp2.o(fu2VarF != null ? fu2VarF.b() : null, "tool");
            if (!this.automaticToolCalling || this.toolManager.getToolsDescription().k.size() <= 0 || zO) {
                return responseFormat;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message sendMessage$default(Conversation conversation, Message message, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessage(message, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e12 sendMessageAsync$default(Conversation conversation, Message message, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessageAsync(message, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    public final void cancelProcess() {
        checkIsAlive();
        LiteRtLmJni.INSTANCE.nativeConversationCancelProcess(this.handle);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this._isAlive.compareAndSet(true, false)) {
            LiteRtLmJni.INSTANCE.nativeDeleteConversation(this.handle);
        } else {
            lw.r("Conversation is closed already.");
        }
    }

    public final boolean getAutomaticToolCalling() {
        return this.automaticToolCalling;
    }

    @ExperimentalApi
    public final BenchmarkInfo getBenchmarkInfo() {
        checkIsAlive();
        return LiteRtLmJni.INSTANCE.nativeConversationGetBenchmarkInfo(this.handle);
    }

    public final boolean getEnableResponseFormat() {
        return this.enableResponseFormat;
    }

    public final int getTokenCount() {
        checkIsAlive();
        return LiteRtLmJni.INSTANCE.nativeConversationGetTokenCount(this.handle);
    }

    public final ToolManager getToolManager() {
        return this.toolManager;
    }

    public final boolean isAlive() {
        return this._isAlive.get();
    }

    @ExperimentalApi
    public final String renderMessageIntoString(Message message, Map<String, ? extends Object> extraContext) {
        message.getClass();
        extraContext.getClass();
        checkIsAlive();
        return LiteRtLmJni.INSTANCE.nativeConversationRenderMessageIntoString(this.handle, message.toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android().toString(), JsonConvertersKt.toJsonObject(extraContext).toString());
    }

    @ExperimentalApi
    public final String renderPrefaceIntoString() {
        checkIsAlive();
        return LiteRtLmJni.INSTANCE.nativeConversationRenderPrefaceIntoString(this.handle);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        int i;
        String schemaOrPattern;
        ResponseFormat.Type type;
        Collection<Integer> suppressTokens;
        message.getClass();
        extraContext.getClass();
        if (responseFormat != null && !this.enableResponseFormat) {
            lw.n("response_format cannot be used unless enableResponseFormat=True was passed to ConversationConfig.");
            return null;
        }
        checkIsAlive();
        zu2 json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android = message.toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android();
        String string = JsonConvertersKt.toJsonObject(extraContext).toString();
        Integer visualTokenBudget = ExperimentalFlags.INSTANCE.getVisualTokenBudget();
        int i2 = 0;
        while (i2 < RECURRING_TOOL_CALL_LIMIT) {
            ResponseFormat responseFormatResolveResponseFormat = resolveResponseFormat(json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android, responseFormat);
            int i3 = i2;
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            long j = this.handle;
            String string2 = json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android.toString();
            int[] iArrI1 = (suppressTokensConfig == null || (suppressTokens = suppressTokensConfig.getSuppressTokens()) == null) ? null : is0.i1(suppressTokens);
            int iIntValue = maxOutputToken != null ? maxOutputToken.intValue() : -1;
            ThinkingConfig thinkingConfig2 = i3 == 0 ? thinkingConfig : null;
            int value = (responseFormatResolveResponseFormat == null || (type = responseFormatResolveResponseFormat.getType()) == null) ? 0 : type.getValue();
            if (responseFormatResolveResponseFormat != null) {
                i = i3;
                schemaOrPattern = responseFormatResolveResponseFormat.getSchemaOrPattern();
            } else {
                i = i3;
                schemaOrPattern = null;
            }
            String strNativeSendMessage = liteRtLmJni.nativeSendMessage(j, string2, string, visualTokenBudget, repetitionPenaltyConfig, noRepeatNgramConfig, iArrI1, iIntValue, thinkingConfig2, value, schemaOrPattern);
            zu2 zu2VarA = sm8.b(strNativeSendMessage).a();
            af3 af3Var = zu2VarA.k;
            if (!af3Var.containsKey("tool_calls")) {
                if (af3Var.containsKey("content")) {
                    return INSTANCE.jsonToMessage(zu2VarA);
                }
                lw.r(ps4.k("Invalid response from native layer: ", strNativeSendMessage));
                return null;
            }
            if (!this.automaticToolCalling) {
                return INSTANCE.jsonToMessage(zu2VarA);
            }
            i2 = i + 1;
            json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android = handleToolCalls(zu2VarA);
        }
        lw.r("Exceeded recurring tool call limit of 25");
        return null;
    }

    public final void sendMessageAsync(Message message, MessageCallback callback, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        ResponseFormat.Type type;
        Collection<Integer> suppressTokens;
        message.getClass();
        callback.getClass();
        extraContext.getClass();
        if (responseFormat != null && !this.enableResponseFormat) {
            lw.n("response_format cannot be used unless enableResponseFormat=True was passed to ConversationConfig.");
            return;
        }
        checkIsAlive();
        String string = JsonConvertersKt.toJsonObject(extraContext).toString();
        Integer visualTokenBudget = ExperimentalFlags.INSTANCE.getVisualTokenBudget();
        zu2 json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android = message.toJson$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android();
        ResponseFormat responseFormatResolveResponseFormat = resolveResponseFormat(json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android, responseFormat);
        LiteRtLmJni.INSTANCE.nativeSendMessageAsync(this.handle, json$third_party_odml_litert_lm_kotlin_java_com_google_ai_edge_litertlm_litertlm_android.toString(), string, new JniMessageCallbackImpl(this, callback, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, responseFormat), visualTokenBudget, repetitionPenaltyConfig, noRepeatNgramConfig, (suppressTokensConfig == null || (suppressTokens = suppressTokensConfig.getSuppressTokens()) == null) ? null : is0.i1(suppressTokens), maxOutputToken != null ? maxOutputToken.intValue() : -1, thinkingConfig, (responseFormatResolveResponseFormat == null || (type = responseFormatResolveResponseFormat.getType()) == null) ? 0 : type.getValue(), responseFormatResolveResponseFormat != null ? responseFormatResolveResponseFormat.getSchemaOrPattern() : null);
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/google/ai/edge/litertlm/Conversation$Companion;", "", "<init>", "()V", "Lcom/aibrowser/runtime/zu2;", "messageJsonObject", "Lcom/google/ai/edge/litertlm/Message;", "jsonToMessage", "(Lcom/aibrowser/runtime/zu2;)Lcom/google/ai/edge/litertlm/Message;", "", "RECURRING_TOOL_CALL_LIMIT", "I", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(ea1 ea1Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Message jsonToMessage(zu2 messageJsonObject) {
            ArrayList arrayList = new ArrayList();
            af3 af3Var = messageJsonObject.k;
            af3 af3Var2 = messageJsonObject.k;
            if (af3Var.containsKey("content")) {
                Iterator it = ((qt2) af3Var2.get("content")).k.iterator();
                it.getClass();
                while (it.hasNext()) {
                    zu2 zu2VarA = ((fu2) it.next()).a();
                    if (qp2.o(zu2VarA.f("type").b(), "text")) {
                        String strB = zu2VarA.f("text").b();
                        strB.getClass();
                        arrayList.add(new Content.Text(strB));
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (af3Var.containsKey("tool_calls")) {
                Iterator it2 = ((qt2) af3Var2.get("tool_calls")).k.iterator();
                it2.getClass();
                while (it2.hasNext()) {
                    af3 af3Var3 = ((fu2) it2.next()).a().k;
                    if (af3Var3.containsKey("function")) {
                        zu2 zu2Var = (zu2) af3Var3.get("function");
                        String strB2 = zu2Var.f("name").b();
                        zu2 zu2Var2 = (zu2) zu2Var.k.get("arguments");
                        strB2.getClass();
                        zu2Var2.getClass();
                        arrayList2.add(new ToolCall(strB2, JsonConvertersKt.toMap(zu2Var2)));
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (af3Var.containsKey("channels")) {
                Iterator it3 = ((ye3) ((zu2) af3Var2.get("channels")).k.entrySet()).iterator();
                while (((xe3) it3).hasNext()) {
                    ze3 ze3VarA = ((xe3) it3).a();
                    linkedHashMap.put(ze3VarA.getKey(), ((fu2) ze3VarA.getValue()).b());
                }
            }
            return Message.INSTANCE.model(Contents.INSTANCE.of(arrayList), arrayList2, linkedHashMap);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/google/ai/edge/litertlm/Conversation$JniMessageCallbackImpl;", "Lcom/google/ai/edge/litertlm/LiteRtLmJni$JniMessageCallback;", "Lcom/google/ai/edge/litertlm/MessageCallback;", "callback", "Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "repetitionPenaltyConfig", "Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "noRepeatNgramConfig", "Lcom/google/ai/edge/litertlm/SuppressTokensConfig;", "suppressTokensConfig", "", "maxOutputToken", "Lcom/google/ai/edge/litertlm/ResponseFormat;", "responseFormat", "<init>", "(Lcom/google/ai/edge/litertlm/Conversation;Lcom/google/ai/edge/litertlm/MessageCallback;Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;Lcom/google/ai/edge/litertlm/SuppressTokensConfig;Ljava/lang/Integer;Lcom/google/ai/edge/litertlm/ResponseFormat;)V", "", "messageJsonString", "Lcom/aibrowser/runtime/nm6;", "onMessage", "(Ljava/lang/String;)V", "onDone", "()V", "statusCode", "message", "onError", "(ILjava/lang/String;)V", "Lcom/google/ai/edge/litertlm/MessageCallback;", "Lcom/google/ai/edge/litertlm/RepetitionPenaltyConfig;", "Lcom/google/ai/edge/litertlm/NoRepeatNgramConfig;", "Lcom/google/ai/edge/litertlm/SuppressTokensConfig;", "Ljava/lang/Integer;", "Lcom/google/ai/edge/litertlm/ResponseFormat;", "Lcom/aibrowser/runtime/zu2;", "pendingToolResponseJSONMessage", "Lcom/aibrowser/runtime/zu2;", "toolCallCount", "I", "third_party.odml.litert_lm.kotlin.java.com.google.ai.edge.litertlm_litertlm-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public final class JniMessageCallbackImpl implements LiteRtLmJni.JniMessageCallback {
        private final MessageCallback callback;
        private final Integer maxOutputToken;
        private final NoRepeatNgramConfig noRepeatNgramConfig;
        private zu2 pendingToolResponseJSONMessage;
        private final RepetitionPenaltyConfig repetitionPenaltyConfig;
        private final ResponseFormat responseFormat;
        private final SuppressTokensConfig suppressTokensConfig;
        final /* synthetic */ Conversation this$0;
        private int toolCallCount;

        public /* synthetic */ JniMessageCallbackImpl(Conversation conversation, MessageCallback messageCallback, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ResponseFormat responseFormat, int i, ea1 ea1Var) {
            this(conversation, messageCallback, (i & 2) != 0 ? null : repetitionPenaltyConfig, (i & 4) != 0 ? null : noRepeatNgramConfig, (i & 8) != 0 ? null : suppressTokensConfig, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : responseFormat);
        }

        @Override // com.google.ai.edge.litertlm.LiteRtLmJni.JniMessageCallback
        public void onDone() {
            ResponseFormat.Type type;
            Collection<Integer> suppressTokens;
            zu2 zu2Var = this.pendingToolResponseJSONMessage;
            if (zu2Var == null) {
                this.callback.onDone();
                return;
            }
            ResponseFormat responseFormatResolveResponseFormat = this.this$0.resolveResponseFormat(zu2Var, this.responseFormat);
            LiteRtLmJni liteRtLmJni = LiteRtLmJni.INSTANCE;
            long j = this.this$0.handle;
            String string = zu2Var.toString();
            Integer visualTokenBudget = ExperimentalFlags.INSTANCE.getVisualTokenBudget();
            RepetitionPenaltyConfig repetitionPenaltyConfig = this.repetitionPenaltyConfig;
            NoRepeatNgramConfig noRepeatNgramConfig = this.noRepeatNgramConfig;
            SuppressTokensConfig suppressTokensConfig = this.suppressTokensConfig;
            int[] iArrI1 = (suppressTokensConfig == null || (suppressTokens = suppressTokensConfig.getSuppressTokens()) == null) ? null : is0.i1(suppressTokens);
            Integer num = this.maxOutputToken;
            liteRtLmJni.nativeSendMessageAsync(j, string, "{}", this, visualTokenBudget, repetitionPenaltyConfig, noRepeatNgramConfig, iArrI1, num != null ? num.intValue() : -1, null, (responseFormatResolveResponseFormat == null || (type = responseFormatResolveResponseFormat.getType()) == null) ? 0 : type.getValue(), responseFormatResolveResponseFormat != null ? responseFormatResolveResponseFormat.getSchemaOrPattern() : null);
            this.pendingToolResponseJSONMessage = null;
        }

        @Override // com.google.ai.edge.litertlm.LiteRtLmJni.JniMessageCallback
        public void onError(int statusCode, String message) {
            message.getClass();
            MessageCallback messageCallback = this.callback;
            if (statusCode == 1) {
                messageCallback.onError(new CancellationException(message));
                return;
            }
            messageCallback.onError(new LiteRtLmJniException("Status Code: " + statusCode + ". Message: " + message));
        }

        @Override // com.google.ai.edge.litertlm.LiteRtLmJni.JniMessageCallback
        public void onMessage(String messageJsonString) {
            messageJsonString.getClass();
            zu2 zu2VarA = sm8.b(messageJsonString).a();
            af3 af3Var = zu2VarA.k;
            if (!af3Var.containsKey("tool_calls")) {
                if (af3Var.containsKey("channels") || af3Var.containsKey("content")) {
                    this.callback.onMessage(Conversation.INSTANCE.jsonToMessage(zu2VarA));
                    return;
                }
                return;
            }
            if (!this.this$0.getAutomaticToolCalling()) {
                this.callback.onMessage(Conversation.INSTANCE.jsonToMessage(zu2VarA));
                return;
            }
            int i = this.toolCallCount;
            if (i >= Conversation.RECURRING_TOOL_CALL_LIMIT) {
                this.callback.onError(new IllegalStateException("Exceeded recurring tool call limit of 25"));
            } else {
                this.toolCallCount = i + 1;
                this.pendingToolResponseJSONMessage = this.this$0.handleToolCalls(zu2VarA);
            }
        }

        public JniMessageCallbackImpl(Conversation conversation, MessageCallback messageCallback, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ResponseFormat responseFormat) {
            messageCallback.getClass();
            this.this$0 = conversation;
            this.callback = messageCallback;
            this.repetitionPenaltyConfig = repetitionPenaltyConfig;
            this.noRepeatNgramConfig = noRepeatNgramConfig;
            this.suppressTokensConfig = suppressTokensConfig;
            this.maxOutputToken = num;
            this.responseFormat = responseFormat;
        }
    }

    public Conversation(long j, ToolManager toolManager, boolean z, boolean z2) {
        toolManager.getClass();
        this.handle = j;
        this.toolManager = toolManager;
        this.automaticToolCalling = z;
        this.enableResponseFormat = z2;
        this._isAlive = new AtomicBoolean(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message sendMessage$default(Conversation conversation, Contents contents, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessage(contents, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessageAsync$default(Conversation conversation, Contents contents, MessageCallback messageCallback, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            map = mq1.k;
        }
        conversation.sendMessageAsync(contents, messageCallback, (Map<String, ? extends Object>) map, (i & 8) != 0 ? null : repetitionPenaltyConfig, (i & 16) != 0 ? null : noRepeatNgramConfig, (i & 32) != 0 ? null : suppressTokensConfig, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : thinkingConfig, (i & 256) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Message sendMessage$default(Conversation conversation, String str, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessage(str, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessageAsync$default(Conversation conversation, String str, MessageCallback messageCallback, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            map = mq1.k;
        }
        conversation.sendMessageAsync(str, messageCallback, (Map<String, ? extends Object>) map, (i & 8) != 0 ? null : repetitionPenaltyConfig, (i & 16) != 0 ? null : noRepeatNgramConfig, (i & 32) != 0 ? null : suppressTokensConfig, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : thinkingConfig, (i & 256) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessageAsync$default(Conversation conversation, Message message, MessageCallback messageCallback, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        if ((i & 4) != 0) {
            map = mq1.k;
        }
        conversation.sendMessageAsync(message, messageCallback, (Map<String, ? extends Object>) map, (i & 8) != 0 ? null : repetitionPenaltyConfig, (i & 16) != 0 ? null : noRepeatNgramConfig, (i & 32) != 0 ? null : suppressTokensConfig, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : thinkingConfig, (i & 256) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e12 sendMessageAsync$default(Conversation conversation, Contents contents, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessageAsync(contents, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ e12 sendMessageAsync$default(Conversation conversation, String str, Map map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig, ResponseFormat responseFormat, int i, Object obj) {
        return conversation.sendMessageAsync(str, (Map<String, ? extends Object>) ((i & 2) != 0 ? mq1.k : map), (i & 4) != 0 ? null : repetitionPenaltyConfig, (i & 8) != 0 ? null : noRepeatNgramConfig, (i & 16) != 0 ? null : suppressTokensConfig, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : thinkingConfig, (i & 128) != 0 ? null : responseFormat);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        contents.getClass();
        map.getClass();
        return sendMessageAsync$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final e12 sendMessageAsync(Message message) {
        message.getClass();
        return sendMessageAsync$default(this, message, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        message.getClass();
        map.getClass();
        return sendMessageAsync$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final e12 sendMessageAsync(String str) {
        str.getClass();
        return sendMessageAsync$default(this, str, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final e12 sendMessageAsync(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        str.getClass();
        map.getClass();
        return sendMessageAsync$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback) {
        contents.getClass();
        messageCallback.getClass();
        sendMessageAsync$default(this, contents, messageCallback, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 508, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 504, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 496, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 480, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 448, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 384, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        contents.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, contents, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 256, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback) {
        message.getClass();
        messageCallback.getClass();
        sendMessageAsync$default(this, message, messageCallback, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 508, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 504, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 496, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 480, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 448, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 384, (Object) null);
    }

    public final void sendMessageAsync(Message message, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        message.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, message, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 256, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback) {
        str.getClass();
        messageCallback.getClass();
        sendMessageAsync$default(this, str, messageCallback, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 508, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 504, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 496, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 480, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 448, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 384, (Object) null);
    }

    public final void sendMessageAsync(String str, MessageCallback messageCallback, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        str.getClass();
        messageCallback.getClass();
        map.getClass();
        sendMessageAsync$default(this, str, messageCallback, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 256, (Object) null);
    }

    public final e12 sendMessageAsync(Contents contents) {
        contents.getClass();
        return sendMessageAsync$default(this, contents, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final void sendMessageAsync(Contents contents, MessageCallback callback, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        contents.getClass();
        callback.getClass();
        extraContext.getClass();
        sendMessageAsync(Message.INSTANCE.user(contents), callback, extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }

    public final void sendMessageAsync(String text, MessageCallback callback, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        text.getClass();
        callback.getClass();
        extraContext.getClass();
        sendMessageAsync(Contents.INSTANCE.of(text), callback, extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }

    public final e12 sendMessageAsync(Message message, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        message.getClass();
        extraContext.getClass();
        return new ik0(new AnonymousClass1(message, extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat, null), iq1.k, -2, kd0.k);
    }

    public final e12 sendMessageAsync(Contents contents, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        contents.getClass();
        extraContext.getClass();
        return sendMessageAsync(Message.INSTANCE.user(contents), extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }

    public final e12 sendMessageAsync(String text, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        text.getClass();
        extraContext.getClass();
        return sendMessageAsync(Contents.INSTANCE.of(text), extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        contents.getClass();
        map.getClass();
        return sendMessage$default(this, contents, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final Message sendMessage(Message message) {
        message.getClass();
        return sendMessage$default(this, message, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final Message sendMessage(Message message, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        message.getClass();
        map.getClass();
        return sendMessage$default(this, message, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final Message sendMessage(String str) {
        str.getClass();
        return sendMessage$default(this, str, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 252, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, repetitionPenaltyConfig, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 248, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 240, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 224, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, (ThinkingConfig) null, (ResponseFormat) null, 192, (Object) null);
    }

    public final Message sendMessage(String str, Map<String, ? extends Object> map, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer num, ThinkingConfig thinkingConfig) {
        str.getClass();
        map.getClass();
        return sendMessage$default(this, str, map, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, num, thinkingConfig, (ResponseFormat) null, 128, (Object) null);
    }

    public final Message sendMessage(Contents contents) {
        contents.getClass();
        return sendMessage$default(this, contents, (Map) null, (RepetitionPenaltyConfig) null, (NoRepeatNgramConfig) null, (SuppressTokensConfig) null, (Integer) null, (ThinkingConfig) null, (ResponseFormat) null, 254, (Object) null);
    }

    public final Message sendMessage(Contents contents, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        contents.getClass();
        extraContext.getClass();
        return sendMessage(Message.INSTANCE.user(contents), extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }

    public final Message sendMessage(String text, Map<String, ? extends Object> extraContext, RepetitionPenaltyConfig repetitionPenaltyConfig, NoRepeatNgramConfig noRepeatNgramConfig, SuppressTokensConfig suppressTokensConfig, Integer maxOutputToken, ThinkingConfig thinkingConfig, ResponseFormat responseFormat) {
        text.getClass();
        extraContext.getClass();
        return sendMessage(Contents.INSTANCE.of(text), extraContext, repetitionPenaltyConfig, noRepeatNgramConfig, suppressTokensConfig, maxOutputToken, thinkingConfig, responseFormat);
    }
}
