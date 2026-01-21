/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns$DefaultImpls
 *  com.facebook.business.cloudbridge.config.access.BootstrapActionConfigKey
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  dagger.assisted.Assisted
 *  dagger.assisted.AssistedInject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns;
import com.facebook.business.cloudbridge.config.access.BootstrapActionConfigKey;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0002J4\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppBootstrapService;", "", "bootstrapActionAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/BootstrapActionAccessPatterns;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/config/access/BootstrapActionAccessPatterns;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;)V", "isActionApplied", "", "action", "", "markActionApplied", "", "perform", "job", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class CloudbridgeAppBootstrapService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BootstrapActionAccessPatterns bootstrapActionAccessPatterns;
    @NotNull
    private final BuiltinSolution solution;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @AssistedInject
    public CloudbridgeAppBootstrapService(@NotNull BootstrapActionAccessPatterns bootstrapActionAccessPatterns, @Assisted @NotNull BuiltinSolution solution) {
        Intrinsics.checkNotNullParameter((Object)bootstrapActionAccessPatterns, (String)"bootstrapActionAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)solution, (String)"solution");
        this.bootstrapActionAccessPatterns = bootstrapActionAccessPatterns;
        this.solution = solution;
    }

    private final boolean isActionApplied(String action) {
        BootstrapActionConfigKey key = new BootstrapActionConfigKey(this.solution.name(), action);
        return this.bootstrapActionAccessPatterns.hasBootstrapAction(key);
    }

    private final void markActionApplied(String action) {
        BootstrapActionConfigKey key = new BootstrapActionConfigKey(this.solution.name(), action);
        BootstrapActionAccessPatterns.DefaultImpls.newBootstrapAction$default((BootstrapActionAccessPatterns)this.bootstrapActionAccessPatterns, (BootstrapActionConfigKey)key, null, (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object perform(@NotNull String var1_1, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> var2_2, @NotNull Continuation<? super CloudbridgeAppBootstrapService> $completion) {
        if (!($completion instanceof perform.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeAppBootstrapService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.perform(null, null, (Continuation<? super CloudbridgeAppBootstrapService>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (this.isActionApplied(action)) ** GOTO lbl27
                CloudbridgeAppBootstrapService.logger.info((Function0)new Function0<Object>(this, action){
                    final /* synthetic */ CloudbridgeAppBootstrapService this$0;
                    final /* synthetic */ String $action;
                    {
                        this.this$0 = $receiver;
                        this.$action = $action;
                        super(0);
                    }

                    public final Object invoke() {
                        return "perform bootstrap action " + CloudbridgeAppBootstrapService.access$getSolution$p(this.this$0).name() + ":" + this.$action;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = action;
                $continuation.label = 1;
                v0 = job.invoke((Object)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                action = (String)$continuation.L$1;
                this = (CloudbridgeAppBootstrapService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                this.markActionApplied(action);
lbl27:
                // 2 sources

                return this;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ BuiltinSolution access$getSolution$p(CloudbridgeAppBootstrapService $this) {
        return $this.solution;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppBootstrapService$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

