/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AddonSolutionsProvider;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AddonSolutionsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "solutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "(Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAddonSolutionsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddonSolutionsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AddonSolutionsProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1557#2:29\n1628#2,3:30\n*S KotlinDebug\n*F\n+ 1 AddonSolutionsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AddonSolutionsProvider\n*L\n17#1:29\n17#1:30,3\n*E\n"})
public final class AddonSolutionsProvider
implements MetricsProvider {
    @NotNull
    private final AddonSolutionsManager solutionsManager;

    @Inject
    public AddonSolutionsProvider(@NotNull AddonSolutionsManager solutionsManager) {
        Intrinsics.checkNotNullParameter((Object)solutionsManager, (String)"solutionsManager");
        this.solutionsManager = solutionsManager;
    }

    @NotNull
    public String getName() {
        return "addon_solutions_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var14_2 = $completion;
        if ((var14_2.label & -2147483648) != 0) {
            var14_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AddonSolutionsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.solutionsManager.getInstalledSolutions((Continuation)$continuation);
                if (v0 == var15_4) {
                    return var15_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var5_7 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var10_12 = (AddonSolutionVersion)item$iv$iv;
                    var12_14 = destination$iv$iv;
                    $i$a$-map-AddonSolutionsProvider$getMetrics$solutions$1 = false;
                    var12_14.add(AddonSolutionVersion.copy$default((AddonSolutionVersion)solution, null, null, null, null, (int)7, null));
                }
                solutions = (List)destination$iv$iv;
                if (((Collection)solutions).isEmpty() == false) {
                    var3_5 = JsonObject.of((String)"addon_solutions", (Object)solutions);
                    Intrinsics.checkNotNull((Object)var3_5);
                    v1 = var3_5;
                } else {
                    v1 = new JsonObject();
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

