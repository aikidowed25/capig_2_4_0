/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.UrlValidator
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperation
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns$Entry
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationKey
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationKey$OperationType
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation$RESULT
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$DefaultImpls
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor$ExecutionResult$RESULT
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.commons.web.UrlValidator;
import com.facebook.business.cloudbridge.config.access.AddonSolutionOperation;
import com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AddonSolutionOperationKey;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.impl.AddonSolutionsInstallationImpl;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationApplication;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationChannel;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 )2\u00020\u0001:\u0001)B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J&\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010!J\u0018\u0010\"\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010#\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010$\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010%J.\u0010&\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/AddonSolutionsInstallationImpl;", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "solutionsOperationAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/AddonSolutionOperationAccessPatterns;", "solutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "urlProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider;", "urlValidator", "Lcom/facebook/business/cloudbridge/commons/web/UrlValidator;", "executor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/config/access/AddonSolutionOperationAccessPatterns;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/UpdateUrlProvider;Lcom/facebook/business/cloudbridge/commons/web/UrlValidator;Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "clearInstallationResult", "", "solutionId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genNotification", "solutionName", "result", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInstallationResult", "getInstallations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleExecutionResult", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor$ExecutionResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveInstallerLocation", "setInstallationComplete", "startInstallation", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateInstallationResult", "executionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation$RESULT;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAddonSolutionsInstallationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddonSolutionsInstallationImpl.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/AddonSolutionsInstallationImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,283:1\n295#2,2:284\n1557#2:286\n1628#2,3:287\n*S KotlinDebug\n*F\n+ 1 AddonSolutionsInstallationImpl.kt\ncom/facebook/business/cloudbridge/infra/solutions/impl/AddonSolutionsInstallationImpl\n*L\n62#1:284,2\n90#1:286\n90#1:287,3\n*E\n"})
public final class AddonSolutionsInstallationImpl
implements AddonSolutionsInstallation {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AddonSolutionOperationAccessPatterns solutionsOperationAccessPatterns;
    @NotNull
    private final AddonSolutionsManager solutionsManager;
    @NotNull
    private final UpdateUrlProvider urlProvider;
    @NotNull
    private final UrlValidator urlValidator;
    @NotNull
    private final Executor executor;
    @NotNull
    private final NotificationService notificationService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private static final java.time.Duration TIME_TO_EXPIRE;
    @NotNull
    private static final java.time.Duration TIME_TO_TIMEOUT;
    @NotNull
    public static final String NOTIFICATION_TYPE = "AddonSolutionManagementNotification";
    @NotNull
    private static final KLogger logger;

    @Inject
    public AddonSolutionsInstallationImpl(@NotNull AddonSolutionOperationAccessPatterns solutionsOperationAccessPatterns, @NotNull AddonSolutionsManager solutionsManager, @NotNull UpdateUrlProvider urlProvider, @NotNull UrlValidator urlValidator, @NotNull Executor executor, @NotNull NotificationService notificationService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)solutionsOperationAccessPatterns, (String)"solutionsOperationAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)solutionsManager, (String)"solutionsManager");
        Intrinsics.checkNotNullParameter((Object)urlProvider, (String)"urlProvider");
        Intrinsics.checkNotNullParameter((Object)urlValidator, (String)"urlValidator");
        Intrinsics.checkNotNullParameter((Object)executor, (String)"executor");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.solutionsOperationAccessPatterns = solutionsOperationAccessPatterns;
        this.solutionsManager = solutionsManager;
        this.urlProvider = urlProvider;
        this.urlValidator = urlValidator;
        this.executor = executor;
        this.notificationService = notificationService;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object resolveInstallerLocation(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        block12: {
            if (!($completion instanceof resolveInstallerLocation.1)) ** GOTO lbl-1000
            var12_3 = $completion;
            if ((var12_3.label & -2147483648) != 0) {
                var12_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ AddonSolutionsInstallationImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.resolveInstallerLocation(null, (Continuation<? super String>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = solutionId;
                    $continuation.label = 1;
                    v0 = UpdateUrlProvider.getSolutionInstallUrl$default(this.urlProvider, solutionId, null, (Continuation)$continuation, 2, null);
                    if (v0 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    solutionId = (String)$continuation.L$1;
                    this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    availableUrls = CollectionsKt.toMutableList((Collection)CollectionsKt.listOf((Object)v0));
                    var4_7 = new BuildType[]{BuildType.ALPHA, BuildType.BETA};
                    if (!CollectionsKt.listOf((Object[])var4_7).contains(this.clusterMetadata.getBuildType())) ** GOTO lbl44
                    var10_8 = availableUrls;
                    $continuation.L$0 = this;
                    $continuation.L$1 = availableUrls;
                    $continuation.L$2 = var10_8;
                    $continuation.label = 2;
                    v1 = this.urlProvider.getSolutionInstallUrl(solutionId, BuildType.PROD, (Continuation<? super String>)$continuation);
                    if (v1 == var13_5) {
                        return var13_5;
                    }
                    ** GOTO lbl42
                }
                case 2: {
                    var10_8 = (List)$continuation.L$2;
                    availableUrls = (List)$continuation.L$1;
                    this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl42:
                    // 2 sources

                    var10_8.add(v1);
lbl44:
                    // 2 sources

                    $this$firstOrNull$iv = availableUrls;
                    $i$f$firstOrNull = false;
                    var6_10 = $this$firstOrNull$iv.iterator();
lbl47:
                    // 2 sources

                    while (var6_10.hasNext()) {
                        element$iv = var6_10.next();
                        it = (String)element$iv;
                        $i$a$-firstOrNull-AddonSolutionsInstallationImpl$resolveInstallerLocation$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = var6_10;
                        $continuation.L$2 = element$iv;
                        $continuation.label = 3;
                        v2 = this.urlValidator.isUrlAccessible(it, (Continuation)$continuation);
                        if (v2 == var13_5) {
                            return var13_5;
                        }
                        ** GOTO lbl68
                    }
                    break;
                }
                case 3: {
                    $i$f$firstOrNull = false;
                    $i$a$-firstOrNull-AddonSolutionsInstallationImpl$resolveInstallerLocation$2 = false;
                    element$iv = $continuation.L$2;
                    var6_10 = (Iterator<T>)$continuation.L$1;
                    this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl68:
                    // 2 sources

                    if (!((Boolean)v2).booleanValue()) ** GOTO lbl47
                    v3 = element$iv;
                    break block12;
                }
            }
            v3 = null;
        }
        return v3;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object startInstallation(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super AddonSolutionsInstallation.RESULT> $completion) {
        if (!($completion instanceof startInstallation.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AddonSolutionsInstallationImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.startInstallation(null, null, (Continuation<? super AddonSolutionsInstallation.RESULT>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = solutionName;
                $continuation.label = 1;
                v0 = this.solutionsManager.isSolutionInstalled(solutionId, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                solutionName = (String)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                if (((Boolean)v0).booleanValue()) {
                    throw new UnsupportedOperationException("addon solution is already installed");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = solutionName;
                $continuation.label = 2;
                v1 = this.isSolutionInstallable(solutionId, (Continuation<? super Boolean>)$continuation);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl42
            }
            case 2: {
                solutionName = (String)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    throw new UnsupportedOperationException("install addon solution is not available");
                }
                taskId = "installation/" + solutionId + "/" + Instant.now().getEpochSecond();
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = solutionName;
                $continuation.L$3 = taskId;
                $continuation.label = 3;
                v2 = this.resolveInstallerLocation(solutionId, (Continuation<? super String>)$continuation);
                if (v2 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl61
            }
            case 3: {
                taskId = (String)$continuation.L$3;
                solutionName = (String)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl61:
                // 2 sources

                if ((url = (String)v2) == null) {
                    throw new UnsupportedOperationException("installer url for addon solution is null");
                }
                AddonSolutionsInstallationImpl.logger.info((Function0)new Function0<Object>(solutionId, url){
                    final /* synthetic */ String $solutionId;
                    final /* synthetic */ String $url;
                    {
                        this.$solutionId = $solutionId;
                        this.$url = $url;
                        super(0);
                    }

                    public final Object invoke() {
                        return "installer url for addon solution " + this.$solutionId + " is " + this.$url;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = solutionName;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = Executor.DefaultImpls.runNoWait$default((Executor)this.executor, (String)taskId, (String)url, null, null, (Continuation)$continuation, (int)12, null);
                if (v3 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl79
            }
            case 4: {
                solutionName = (String)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl79:
                // 2 sources

                executionResult = (Executor.ExecutionResult)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = solutionName;
                $continuation.L$3 = executionResult;
                $continuation.label = 5;
                v4 = this.handleExecutionResult(solutionId, executionResult, (Continuation<? super AddonSolutionsInstallation.RESULT>)$continuation);
                if (v4 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl96
            }
            case 5: {
                executionResult = (Executor.ExecutionResult)$continuation.L$3;
                solutionName = (String)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl96:
                // 2 sources

                result = (AddonSolutionsInstallation.RESULT)v4;
                $continuation.L$0 = result;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 6;
                v5 = this.updateInstallationResult(solutionId, solutionName, executionResult.getExecutionId(), result, (Continuation<? super Unit>)$continuation);
                if (v5 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl110
            }
            case 6: {
                result = (AddonSolutionsInstallation.RESULT)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl110:
                // 2 sources

                return result;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object getInstallations(@NotNull Continuation<? super List<String>> $completion) {
        void $this$mapTo$iv$iv;
        List entries = this.solutionsOperationAccessPatterns.all(AddonSolutionOperationKey.OperationType.INSTALLATION);
        Iterable $this$map$iv = entries;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void entry;
            AddonSolutionOperationAccessPatterns.Entry entry2 = (AddonSolutionOperationAccessPatterns.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(entry.getKey().getId());
        }
        return (List)destination$iv$iv;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getInstallationResult(@NotNull String var1_1, @NotNull Continuation<? super AddonSolutionsInstallation.RESULT> $completion) {
        block15: {
            block14: {
                if (!($completion instanceof getInstallationResult.1)) ** GOTO lbl-1000
                var11_3 = $completion;
                if ((var11_3.label & -2147483648) != 0) {
                    var11_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        /* synthetic */ Object result;
                        final /* synthetic */ AddonSolutionsInstallationImpl this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.getInstallationResult(null, (Continuation<? super AddonSolutionsInstallation.RESULT>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = entry = this.solutionsOperationAccessPatterns.get(new AddonSolutionOperationKey(solutionId, AddonSolutionOperationKey.OperationType.INSTALLATION));
                        if ((v0 != null ? v0.getData() : null) == null) {
                            AddonSolutionsInstallationImpl.logger.info((Function0)new Function0<Object>(solutionId){
                                final /* synthetic */ String $solutionId;
                                {
                                    this.$solutionId = $solutionId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "No installation record for addon solution " + this.$solutionId;
                                }
                            });
                            return null;
                        }
                        data = entry.getData();
                        lastResult = AddonSolutionsInstallation.RESULT.Companion.parse(data.getResult());
                        if (java.time.Duration.between(data.getStartTime(), Instant.now()).compareTo(AddonSolutionsInstallationImpl.TIME_TO_EXPIRE) <= 0) break;
                        AddonSolutionsInstallationImpl.logger.info((Function0)new Function0<Object>(solutionId){
                            final /* synthetic */ String $solutionId;
                            {
                                this.$solutionId = $solutionId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Installation for addon solution " + this.$solutionId + " is expired";
                            }
                        });
                        $continuation.label = 1;
                        v1 = this.clearInstallationResult(solutionId, (Continuation<? super Unit>)$continuation);
                        if (v1 == var12_5) {
                            return var12_5;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl28:
                        // 2 sources

                        v2 = null;
                        ** GOTO lbl91
                    }
                }
                if (lastResult == AddonSolutionsInstallation.RESULT.RUNNING) break block14;
                AddonSolutionsInstallationImpl.logger.info((Function0)new Function0<Object>(solutionId, lastResult){
                    final /* synthetic */ String $solutionId;
                    final /* synthetic */ AddonSolutionsInstallation.RESULT $lastResult;
                    {
                        this.$solutionId = $solutionId;
                        this.$lastResult = $lastResult;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Installation for addon solution " + this.$solutionId + " is already " + this.$lastResult.name();
                    }
                });
                v2 = lastResult;
                ** GOTO lbl91
            }
            if (java.time.Duration.between(data.getStartTime(), Instant.now()).compareTo(AddonSolutionsInstallationImpl.TIME_TO_TIMEOUT) <= 0) break block15;
            v3 = AddonSolutionsInstallation.RESULT.TIMEOUT;
            ** GOTO lbl77
        }
        var8_9 = solutionId;
        var7_10 = this;
        $continuation.L$0 = this;
        $continuation.L$1 = solutionId;
        $continuation.L$2 = data;
        $continuation.L$3 = var7_10;
        $continuation.L$4 = var8_9;
        $continuation.label = 2;
        v4 = this.executor.result(data.getId(), (Continuation)$continuation);
        if (v4 == var12_5) {
            return var12_5;
        }
        ** GOTO lbl59
        {
            case 2: {
                var8_9 = (String)$continuation.L$4;
                var7_10 = (AddonSolutionsInstallationImpl)$continuation.L$3;
                data = (AddonSolutionOperation)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl59:
                // 2 sources

                var9_11 = v4;
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = data;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v5 = var7_10.handleExecutionResult(var8_9, (Executor.ExecutionResult)var9_11, (Continuation<? super AddonSolutionsInstallation.RESULT>)$continuation);
                if (v5 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl76
            }
            case 3: {
                data = (AddonSolutionOperation)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl76:
                // 2 sources

                v3 = (AddonSolutionsInstallation.RESULT)v5;
lbl77:
                // 2 sources

                result = v3;
                $continuation.L$0 = result;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v6 = this.updateInstallationResult(solutionId, data.getSolutionName(), data.getId(), result, (Continuation<? super Unit>)$continuation);
                if (v6 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl90
            }
            case 4: {
                result = (AddonSolutionsInstallation.RESULT)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl90:
                // 2 sources

                v2 = result;
lbl91:
                // 3 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object clearInstallationResult(@NotNull String solutionId, @NotNull Continuation<? super Unit> $completion) {
        this.solutionsOperationAccessPatterns.delete(new AddonSolutionOperationKey(solutionId, AddonSolutionOperationKey.OperationType.INSTALLATION));
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object setInstallationComplete(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof setInstallationComplete.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AddonSolutionsInstallationImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setInstallationComplete(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = entry = this.solutionsOperationAccessPatterns.get(new AddonSolutionOperationKey(solutionId, AddonSolutionOperationKey.OperationType.INSTALLATION));
                if ((v0 != null ? v0.getData() : null) == null) {
                    AddonSolutionsInstallationImpl.logger.info((Function0)new Function0<Object>(solutionId){
                        final /* synthetic */ String $solutionId;
                        {
                            this.$solutionId = $solutionId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "No installation record for addon solution " + this.$solutionId;
                        }
                    });
                    return Unit.INSTANCE;
                }
                data = entry.getData();
                $continuation.L$0 = this;
                $continuation.L$1 = solutionId;
                $continuation.L$2 = data;
                $continuation.label = 1;
                v1 = this.handleExecutionResult(solutionId, new Executor.ExecutionResult(data.getId(), Executor.ExecutionResult.RESULT.SUCCEEDED, null, 4, null), (Continuation<? super AddonSolutionsInstallation.RESULT>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl31
            }
            case 1: {
                data = (AddonSolutionOperation)$continuation.L$2;
                solutionId = (String)$continuation.L$1;
                this = (AddonSolutionsInstallationImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                result = (AddonSolutionsInstallation.RESULT)v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = this.updateInstallationResult(solutionId, data.getSolutionName(), data.getId(), result, (Continuation<? super Unit>)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl43
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl43:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object handleExecutionResult(String var1_1, Executor.ExecutionResult var2_2, Continuation<? super AddonSolutionsInstallation.RESULT> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 4[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final Object updateInstallationResult(String solutionId, String solutionName, String executionId, AddonSolutionsInstallation.RESULT result, Continuation<? super Unit> $completion) {
        AddonSolutionOperationAccessPatterns.Entry entry;
        AddonSolutionOperationAccessPatterns.Entry entry2 = entry = this.solutionsOperationAccessPatterns.get(new AddonSolutionOperationKey(solutionId, AddonSolutionOperationKey.OperationType.INSTALLATION));
        AddonSolutionOperation opData = (entry2 != null ? entry2.getData() : null) != null ? AddonSolutionOperation.copy$default((AddonSolutionOperation)entry.getData(), null, null, (String)result.name(), null, (int)11, null) : new AddonSolutionOperation(executionId, solutionName, result.name(), null, 8, null);
        this.solutionsOperationAccessPatterns.save(new AddonSolutionOperationKey(solutionId, AddonSolutionOperationKey.OperationType.INSTALLATION), opData);
        if (result != AddonSolutionsInstallation.RESULT.RUNNING) {
            Object object = this.genNotification(solutionId, solutionName, result, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    private final Object genNotification(String solutionId, String solutionName, AddonSolutionsInstallation.RESULT result, Continuation<? super Unit> $completion) {
        Object message = switch (WhenMappings.$EnumSwitchMapping$1[result.ordinal()]) {
            case 1 -> solutionName + " is installed.";
            case 2 -> "Failed to install " + solutionName + ".";
            case 3 -> "Timeout when installing " + solutionName + ".";
            default -> "This is not a valid scenario.";
        };
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"solutionId", (Object)solutionId), TuplesKt.to((Object)"solutionName", (Object)solutionName), TuplesKt.to((Object)"result", (Object)result.name()), TuplesKt.to((Object)"message", (Object)message)};
        Map payload = MapsKt.mapOf((Pair[])pairArray);
        Notification notification = new Notification("SYSTEM", NotificationApplication.HUB, "", NOTIFICATION_TYPE, CollectionsKt.listOf((Object)NotificationChannel.MESSAGE_CENTER), result == AddonSolutionsInstallation.RESULT.COMPLETE ? NotificationSeverity.NOTIFICATION : NotificationSeverity.ERROR, NotificationSubjectType.INSTANCE, CollectionsKt.listOf((Object)result.name()), payload, 0L, 0L, 1536, null);
        Object object = this.notificationService.triggerNotification(notification, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public Object isSolutionInstallable(@NotNull String solutionId, @NotNull Continuation<? super Boolean> $completion) {
        return AddonSolutionsInstallation.DefaultImpls.isSolutionInstallable((AddonSolutionsInstallation)this, (String)solutionId, $completion);
    }

    public static final /* synthetic */ Object access$handleExecutionResult(AddonSolutionsInstallationImpl $this, String solutionId, Executor.ExecutionResult result, Continuation $completion) {
        return $this.handleExecutionResult(solutionId, result, (Continuation<? super AddonSolutionsInstallation.RESULT>)$completion);
    }

    public static final /* synthetic */ Object access$updateInstallationResult(AddonSolutionsInstallationImpl $this, String solutionId, String solutionName, String executionId, AddonSolutionsInstallation.RESULT result, Continuation $completion) {
        return $this.updateInstallationResult(solutionId, solutionName, executionId, result, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$genNotification(AddonSolutionsInstallationImpl $this, String solutionId, String solutionName, AddonSolutionsInstallation.RESULT result, Continuation $completion) {
        return $this.genNotification(solutionId, solutionName, result, (Continuation<? super Unit>)$completion);
    }

    static {
        long l = DurationKt.toDuration((int)30, (DurationUnit)DurationUnit.MINUTES);
        int n = Duration.getNanosecondsComponent-impl((long)l);
        long l2 = Duration.getInWholeSeconds-impl((long)l);
        java.time.Duration duration = java.time.Duration.ofSeconds(l2, n);
        Intrinsics.checkNotNullExpressionValue((Object)duration, (String)"toComponents-impl(...)");
        TIME_TO_EXPIRE = duration;
        l = DurationKt.toDuration((int)20, (DurationUnit)DurationUnit.MINUTES);
        n = Duration.getNanosecondsComponent-impl((long)l);
        l2 = Duration.getInWholeSeconds-impl((long)l);
        java.time.Duration duration2 = java.time.Duration.ofSeconds(l2, n);
        Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"toComponents-impl(...)");
        TIME_TO_TIMEOUT = duration2;
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/AddonSolutionsInstallationImpl$Companion;", "", "()V", "NOTIFICATION_TYPE", "", "TIME_TO_EXPIRE", "Ljava/time/Duration;", "getTIME_TO_EXPIRE", "()Ljava/time/Duration;", "TIME_TO_TIMEOUT", "getTIME_TO_TIMEOUT", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final java.time.Duration getTIME_TO_EXPIRE() {
            return TIME_TO_EXPIRE;
        }

        @NotNull
        public final java.time.Duration getTIME_TO_TIMEOUT() {
            return TIME_TO_TIMEOUT;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] nArray = new int[Executor.ExecutionResult.RESULT.values().length];
            try {
                nArray[Executor.ExecutionResult.RESULT.SUCCEEDED.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[Executor.ExecutionResult.RESULT.IN_PROGRESS.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
            nArray = new int[AddonSolutionsInstallation.RESULT.values().length];
            try {
                nArray[AddonSolutionsInstallation.RESULT.COMPLETE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AddonSolutionsInstallation.RESULT.ERROR.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AddonSolutionsInstallation.RESULT.TIMEOUT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$1 = nArray;
        }
    }
}

