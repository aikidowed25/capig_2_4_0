/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper;
import com.facebook.business.cloudbridge.metrics.impl.FlagsBasedCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImplBootstrapper;", "", "binding", "Lcom/facebook/business/cloudbridge/metrics/impl/LateBindingCloudbridgeMetricsEnabledChecker;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/metrics/impl/LateBindingCloudbridgeMetricsEnabledChecker;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "finishBootstrapping", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class CloudbridgeMetricsImplBootstrapper {
    @NotNull
    private final LateBindingCloudbridgeMetricsEnabledChecker binding;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final CloudBridgeScopes scopes;

    @Inject
    public CloudbridgeMetricsImplBootstrapper(@NotNull LateBindingCloudbridgeMetricsEnabledChecker binding, @NotNull ConfigAccessor configAccessor, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)binding, (String)"binding");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.binding = binding;
        this.configAccessor = configAccessor;
        this.scopes = scopes;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object finishBootstrapping(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof finishBootstrapping.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeMetricsImplBootstrapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.finishBootstrapping((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = FlagsBasedCloudbridgeMetricsEnabledChecker.Companion.createAsync(this.configAccessor, this.scopes, (Continuation<? super FlagsBasedCloudbridgeMetricsEnabledChecker>)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudbridgeMetricsImplBootstrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                checker = (FlagsBasedCloudbridgeMetricsEnabledChecker)v0;
                this.binding.setChecker(checker);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

