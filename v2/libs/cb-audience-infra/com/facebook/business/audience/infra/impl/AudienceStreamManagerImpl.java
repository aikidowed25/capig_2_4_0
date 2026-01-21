/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  com.facebook.business.audience.infra.AudienceStreamResponseStatus
 *  com.facebook.business.cloudbridge.Firehose
 *  com.facebook.business.cloudbridge.FirehoseResponseStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.infra.AudienceStreamResponseStatus;
import com.facebook.business.audience.infra.impl.AudienceStreamManagerImpl;
import com.facebook.business.cloudbridge.Firehose;
import com.facebook.business.cloudbridge.FirehoseResponseStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/audience/infra/impl/AudienceStreamManagerImpl;", "Lcom/facebook/business/audience/infra/AudienceStreamManager;", "firehose", "Lcom/facebook/business/cloudbridge/Firehose;", "(Lcom/facebook/business/cloudbridge/Firehose;)V", "ingestAudience", "Lcom/facebook/business/audience/infra/AudienceStreamResponseStatus;", "audienceJson", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AudienceStreamManagerImpl
implements AudienceStreamManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Firehose firehose;
    public static final int RETRY_COUNT = 2;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AudienceStreamManagerImpl(@NotNull Firehose firehose) {
        Intrinsics.checkNotNullParameter((Object)firehose, (String)"firehose");
        this.firehose = firehose;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object ingestAudience(@NotNull String var1_1, @NotNull Continuation<? super AudienceStreamResponseStatus> $completion) {
        if (!($completion instanceof ingestAudience.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                final /* synthetic */ AudienceStreamManagerImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.ingestAudience(null, (Continuation<? super AudienceStreamResponseStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                AudienceStreamManagerImpl.logger.debug((Function0)new Function0<Object>(audienceJson){
                    final /* synthetic */ String $audienceJson;
                    {
                        this.$audienceJson = $audienceJson;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Ingesting audience data of length " + this.$audienceJson.length() + " characters";
                    }
                });
                AudienceStreamManagerImpl.logger.info((Function0)new Function0<Object>(audienceJson){
                    final /* synthetic */ String $audienceJson;
                    {
                        this.$audienceJson = $audienceJson;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Audience data being ingested  " + StringsKt.take((String)this.$audienceJson, (int)200) + "...";
                    }
                });
                var3_6 = 2;
                var4_7 = 0;
lbl16:
                // 2 sources

                while (var4_7 < var3_6) {
                    attemptNumber = var4_7;
                    $i$a$-repeat-AudienceStreamManagerImpl$ingestAudience$4 = false;
                    AudienceStreamManagerImpl.logger.debug((Function0)new Function0<Object>(attemptNumber){
                        final /* synthetic */ int $attemptNumber;
                        {
                            this.$attemptNumber = $attemptNumber;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Attempt " + (this.$attemptNumber + 1) + "/2 to ingest audience data";
                        }
                    });
                    $continuation.L$0 = this;
                    $continuation.L$1 = audienceJson;
                    $continuation.I$0 = var3_6;
                    $continuation.I$1 = var4_7;
                    $continuation.I$2 = attemptNumber;
                    $continuation.label = 1;
                    v0 = this.firehose.putRecord(audienceJson, (Continuation)$continuation);
                    if (v0 == var10_5) {
                        return var10_5;
                    }
                    ** GOTO lbl40
                }
                break;
            }
            case 1: {
                $i$a$-repeat-AudienceStreamManagerImpl$ingestAudience$4 = false;
                attemptNumber = $continuation.I$2;
                var4_7 = $continuation.I$1;
                var3_6 = $continuation.I$0;
                audienceJson = (String)$continuation.L$1;
                this = (AudienceStreamManagerImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                if ((firehoseResult = (FirehoseResponseStatus)v0) == FirehoseResponseStatus.SUCCESS) {
                    AudienceStreamManagerImpl.logger.info((Function0)new Function0<Object>(attemptNumber){
                        final /* synthetic */ int $attemptNumber;
                        {
                            this.$attemptNumber = $attemptNumber;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully ingested audience data on attempt " + (this.$attemptNumber + 1);
                        }
                    });
                    return AudienceStreamResponseStatus.SUCCESS;
                }
                AudienceStreamManagerImpl.logger.warn((Function0)new Function0<Object>(attemptNumber){
                    final /* synthetic */ int $attemptNumber;
                    {
                        this.$attemptNumber = $attemptNumber;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Failed to ingest audience data on attempt " + (this.$attemptNumber + 1) + "/2";
                    }
                });
                ++var4_7;
                ** GOTO lbl16
            }
        }
        AudienceStreamManagerImpl.logger.error((Function0)ingestAudience.5.INSTANCE);
        return AudienceStreamResponseStatus.FAILED;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/infra/impl/AudienceStreamManagerImpl$Companion;", "", "()V", "RETRY_COUNT", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

