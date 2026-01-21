/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl.cloudrun;

import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.EventDescriptions;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.PromptHandler;
import io.vertx.core.json.JsonObject;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0002\u0010\u0007J8\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0015J,\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00152\u0006\u0010\u0011\u001a\u00020\u0003R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/PromptHandler;", "", "instructions", "", "examples", "delimiter", "Lkotlin/Pair;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/Pair;)V", "getDelimiter", "()Lkotlin/Pair;", "getExamples", "()Ljava/lang/String;", "setExamples", "(Ljava/lang/String;)V", "getInstructions", "setInstructions", "generatePrompt", "externalField", "payload", "Lio/vertx/core/json/JsonObject;", "internalFields", "", "generateQueryFromPayload", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPromptHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PromptHandler.kt\ncom/facebook/business/cloudbridge/infra/core/impl/cloudrun/PromptHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class PromptHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private String instructions;
    @NotNull
    private String examples;
    @NotNull
    private final Pair<String, String> delimiter;
    @NotNull
    private static final String DEFAULT_INSTRUCTIONS = (String)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(null){
        int label;

        /*
         * WARNING - void declaration
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final Object invokeSuspend(Object object) {
            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)object);
                    this.label = 1;
                    Object object3 = com.facebook.business.cloudbridge.infra.core.impl.cloudrun.PromptHandler$Companion.access$loadFile(PromptHandler.Companion, "/instructions.txt", (Continuation)this);
                    if (object3 != object2) return object3;
                    return object2;
                }
                case 1: {
                    void $result;
                    ResultKt.throwOnFailure((Object)$result);
                    Object object3 = $result;
                    return object3;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)new /* invalid duplicate definition of identical inner class */;
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
        }
    }), (int)1, null);
    @NotNull
    private static final String DEFAULT_EXAMPLES = (String)BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(null){
        int label;

        /*
         * WARNING - void declaration
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public final Object invokeSuspend(Object object) {
            Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)object);
                    this.label = 1;
                    Object object3 = com.facebook.business.cloudbridge.infra.core.impl.cloudrun.PromptHandler$Companion.access$loadFile(PromptHandler.Companion, "/examples.txt", (Continuation)this);
                    if (object3 != object2) return object3;
                    return object2;
                }
                case 1: {
                    void $result;
                    ResultKt.throwOnFailure((Object)$result);
                    Object object3 = $result;
                    return object3;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)new /* invalid duplicate definition of identical inner class */;
        }

        public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
        }
    }), (int)1, null);

    public PromptHandler(@NotNull String instructions, @NotNull String examples, @NotNull Pair<String, String> delimiter) {
        CharSequence charSequence;
        CharSequence charSequence2;
        PromptHandler promptHandler;
        Intrinsics.checkNotNullParameter((Object)instructions, (String)"instructions");
        Intrinsics.checkNotNullParameter((Object)examples, (String)"examples");
        Intrinsics.checkNotNullParameter(delimiter, (String)"delimiter");
        this.instructions = instructions;
        this.examples = examples;
        this.delimiter = delimiter;
        PromptHandler promptHandler2 = this;
        CharSequence charSequence3 = this.instructions;
        if (charSequence3.length() == 0) {
            promptHandler = promptHandler2;
            boolean bl = false;
            charSequence2 = DEFAULT_INSTRUCTIONS;
            promptHandler2 = promptHandler;
        } else {
            charSequence2 = charSequence3;
        }
        promptHandler2.instructions = (String)charSequence2;
        PromptHandler promptHandler3 = this;
        charSequence3 = this.examples;
        if (charSequence3.length() == 0) {
            promptHandler = promptHandler3;
            boolean bl = false;
            charSequence = DEFAULT_EXAMPLES;
            promptHandler3 = promptHandler;
        } else {
            charSequence = charSequence3;
        }
        promptHandler3.examples = (String)charSequence;
        if (!StringsKt.contains$default((CharSequence)this.examples, (CharSequence)((CharSequence)this.delimiter.getFirst()), (boolean)false, (int)2, null) || !StringsKt.contains$default((CharSequence)this.examples, (CharSequence)((CharSequence)this.delimiter.getSecond()), (boolean)false, (int)2, null)) {
            throw new IllegalArgumentException("Error: Start and end of response must be shown in examples to ensure correct parsing of responses.");
        }
    }

    public /* synthetic */ PromptHandler(String string, String string2, Pair pair, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            pair = new Pair((Object)"FIELD", (Object)"END FIELD");
        }
        this(string, string2, (Pair<String, String>)pair);
    }

    @NotNull
    public final String getInstructions() {
        return this.instructions;
    }

    public final void setInstructions(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.instructions = string;
    }

    @NotNull
    public final String getExamples() {
        return this.examples;
    }

    public final void setExamples(@NotNull String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"<set-?>");
        this.examples = string;
    }

    @NotNull
    public final Pair<String, String> getDelimiter() {
        return this.delimiter;
    }

    @NotNull
    public final String generateQueryFromPayload(@NotNull JsonObject payload, @NotNull Map<String, String> internalFields, @NotNull String externalField) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        Intrinsics.checkNotNullParameter(internalFields, (String)"internalFields");
        Intrinsics.checkNotNullParameter((Object)externalField, (String)"externalField");
        String payloadString = payload.encodePrettily();
        String internalFieldsString2 = CollectionsKt.joinToString$default((Iterable)internalFields.entrySet(), (CharSequence)",\n", (CharSequence)"[", (CharSequence)"]", (int)0, null, (Function1)generateQueryFromPayload.internalFieldsString.1.INSTANCE, (int)24, null);
        Intrinsics.checkNotNull((Object)payloadString);
        if (!StringsKt.contains$default((CharSequence)payloadString, (CharSequence)externalField, (boolean)false, (int)2, null)) {
            throw new IllegalArgumentException("External field " + externalField + " is not present in example payload.");
        }
        String query = "Example Payload:\n" + payloadString + "\nInternal Fields: " + internalFieldsString2 + "\nExternal Field: \"" + externalField + "\"\nAnswer: Let's think step by step. ";
        return query;
    }

    public static /* synthetic */ String generateQueryFromPayload$default(PromptHandler promptHandler, JsonObject jsonObject, Map map, String string, int n, Object object) {
        if ((n & 2) != 0) {
            map = EventDescriptions.Companion.getPURCHASE_PARAMS();
        }
        return promptHandler.generateQueryFromPayload(jsonObject, map, string);
    }

    @NotNull
    public final Pair<String, String> generatePrompt(@NotNull String externalField, @NotNull JsonObject payload, @NotNull Map<String, String> internalFields) {
        Intrinsics.checkNotNullParameter((Object)externalField, (String)"externalField");
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        Intrinsics.checkNotNullParameter(internalFields, (String)"internalFields");
        if (payload.isEmpty()) {
            throw new IllegalArgumentException("Error: empty payload.");
        }
        try {
            String query = this.generateQueryFromPayload(payload, internalFields, externalField);
            String systemInfo = this.instructions;
            String prompt = this.examples + "\n\n" + query;
            return new Pair((Object)systemInfo, (Object)prompt);
        }
        catch (Exception e) {
            throw new Exception("Error generating prompt from payload: " + e.getMessage());
        }
    }

    public static /* synthetic */ Pair generatePrompt$default(PromptHandler promptHandler, String string, JsonObject jsonObject, Map map, int n, Object object) {
        if ((n & 4) != 0) {
            map = EventDescriptions.Companion.getPURCHASE_PARAMS();
        }
        return promptHandler.generatePrompt(string, jsonObject, map);
    }

    public PromptHandler() {
        this(null, null, null, 7, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0082@\u00a2\u0006\u0002\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/PromptHandler$Companion;", "", "()V", "DEFAULT_EXAMPLES", "", "getDEFAULT_EXAMPLES", "()Ljava/lang/String;", "DEFAULT_INSTRUCTIONS", "getDEFAULT_INSTRUCTIONS", "loadFile", "path", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        private final Object loadFile(String path, Continuation<? super String> $completion) {
            return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(path, null){
                int label;
                private /* synthetic */ Object L$0;
                final /* synthetic */ String $path;
                {
                    this.$path = $path;
                    super(2, $completion);
                }

                public final Object invokeSuspend(Object object) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            Object object2;
                            ResultKt.throwOnFailure((Object)object);
                            CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
                            Object object3 = this.$path;
                            try {
                                boolean bl = false;
                                String resourcePath = "/cloudrun";
                                URL txtFile = $this$withContext.getClass().getResource(resourcePath + (String)object3);
                                Intrinsics.checkNotNull((Object)txtFile);
                                URL uRL = txtFile;
                                Charset charset = Charsets.UTF_8;
                                byte[] byArray = TextStreamsKt.readBytes((URL)uRL);
                                String text = new String(byArray, charset);
                                object2 = Result.constructor-impl((Object)text);
                            }
                            catch (Throwable throwable) {
                                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                            }
                            object3 = object2;
                            object2 = this.$path;
                            if (Result.exceptionOrNull-impl((Object)object3) != null) {
                                boolean bl = false;
                                throw new Exception("Cannot load file " + (String)object2 + ".");
                            }
                            return object3;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    var var3_3 = new /* invalid duplicate definition of identical inner class */;
                    var3_3.L$0 = value;
                    return (Continuation)var3_3;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), $completion);
        }

        @NotNull
        public final String getDEFAULT_INSTRUCTIONS() {
            return DEFAULT_INSTRUCTIONS;
        }

        @NotNull
        public final String getDEFAULT_EXAMPLES() {
            return DEFAULT_EXAMPLES;
        }

        public static final /* synthetic */ Object access$loadFile(Companion $this, String path, Continuation $completion) {
            return $this.loadFile(path, (Continuation<? super String>)$completion);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

