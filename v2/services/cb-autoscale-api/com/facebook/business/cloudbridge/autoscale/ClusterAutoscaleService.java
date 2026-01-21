/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000bJB\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000eH\u00a6@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0013JH\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u00a6@\u00a2\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u001c\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "", "enableVPAForGMP", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeploymentResourceLimit", "deploymentName", "", "containerName", "cpuLimit", "memoryLimit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeploymentResourceLimitandAntiAffinity", "label", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMetricIngesterLambdaMemory", "lambdaArn", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateReplicas", "resourceName", "autoscaleMaxInstances", "autoscaleMinInstances", "concurrencyLimit", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStsCPULimit", "statefulSetName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
public interface ClusterAutoscaleService {
    @Nullable
    public Object updateReplicas(@NotNull String var1, @Nullable Integer var2, @Nullable Integer var3, @Nullable String var4, @Nullable String var5, @Nullable Integer var6, @NotNull Continuation<? super Unit> var7);

    @Nullable
    public Object updateDeploymentResourceLimit(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super Unit> var5);

    @Nullable
    public Object updateStsCPULimit(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super Unit> var4);

    @Nullable
    public Object updateDeploymentResourceLimitandAntiAffinity(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull Map<String, String> var5, @NotNull Continuation<? super Unit> var6);

    @Nullable
    public Object updateMetricIngesterLambdaMemory(@NotNull String var1, int var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object enableVPAForGMP(@NotNull Continuation<? super Unit> var1);
}

