/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate$Status
 *  com.google.auth.oauth2.GoogleCredentials
 *  com.google.cloudbuild.v1.Build
 *  com.google.cloudbuild.v1.Build$Status
 *  com.google.protobuf.Timestamp
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionVersion;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionUpdate;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateException;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateVersion;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTrigger;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateVersionLabel;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloudbuild.v1.Build;
import com.google.protobuf.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0086@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "versionResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/VersionResolver;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "formatBuildTimestamp", "Ljava/time/Instant;", "kotlin.jvm.PlatformType", "timestamp", "Lcom/google/protobuf/Timestamp;", "getTrigger", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger;", "getUpdates", "", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate;", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasRunningUpdates", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runUpdate", "", "targetVersion", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toVersionUpdateStatus", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionUpdate$Status;", "status", "Lcom/google/cloudbuild/v1/Build$Status;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class UpdateRunner {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final VersionResolver versionResolver;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public UpdateRunner(@NotNull ClusterMetadata clusterMetadata, @NotNull VersionResolver versionResolver, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)versionResolver, (String)"versionResolver");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.clusterMetadata = clusterMetadata;
        this.versionResolver = versionResolver;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.scopes = scopes;
    }

    private final BuildTrigger getTrigger() {
        String[] stringArray = new String[]{"https://www.googleapis.com/auth/cloud-platform"};
        GoogleCredentials googleCredentials = GoogleCredentials.getApplicationDefault().createScoped(stringArray);
        Intrinsics.checkNotNullExpressionValue((Object)googleCredentials, (String)"createScoped(...)");
        GoogleCredentials credentials = googleCredentials;
        credentials.refreshIfExpired();
        return BuildTrigger.Companion.get(this.clusterMetadata.getProjectID(), this.clusterMetadata.getClusterRegion(), BuildTrigger.Companion.clusterNameToTriggerName(this.clusterMetadata.getClusterName()));
    }

    @Nullable
    public final Object hasRunningUpdates(@NotNull Continuation<? super Boolean> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<Boolean>(this){
            final /* synthetic */ UpdateRunner this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Boolean invoke() {
                Object $this$invoke_u24lambda_u240;
                Object object = this.this$0;
                try {
                    $this$invoke_u24lambda_u240 = object;
                    boolean bl = false;
                    $this$invoke_u24lambda_u240 = Result.constructor-impl((Object)UpdateRunner.access$getTrigger((UpdateRunner)$this$invoke_u24lambda_u240).hasRunningBuilds());
                }
                catch (Throwable bl) {
                    $this$invoke_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
                }
                object = $this$invoke_u24lambda_u240;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object);
                if (throwable != null) {
                    Throwable ex = throwable;
                    boolean bl = false;
                    throw new UpdateException("Failed to retrieve existing updates", ex);
                }
                return (Boolean)object;
            }
        }, $completion);
    }

    private final SolutionVersionUpdate.Status toVersionUpdateStatus(Build.Status status) {
        Build.Status status2 = status;
        return BuildTrigger.Companion.getBUILD_RUNNING_STATUS().contains(status2) ? SolutionVersionUpdate.Status.PENDING : (status2 == Build.Status.SUCCESS ? SolutionVersionUpdate.Status.SUCCEEDED : SolutionVersionUpdate.Status.FAILED);
    }

    private final Instant formatBuildTimestamp(Timestamp timestamp) {
        return Instant.ofEpochSecond(timestamp.getSeconds());
    }

    @Nullable
    public final Object getUpdates(@NotNull BuiltinSolution solution, @NotNull Continuation<? super List<SolutionVersionUpdate>> $completion) {
        return this.scopes.runBlocking((Function0)new Function0<List<SolutionVersionUpdate>>(this, solution){
            final /* synthetic */ UpdateRunner this$0;
            final /* synthetic */ BuiltinSolution $solution;
            {
                this.this$0 = $receiver;
                this.$solution = $solution;
                super(0);
            }

            public final List<SolutionVersionUpdate> invoke() {
                List updates = new ArrayList<E>();
                UpdateRunner updateRunner = this.this$0;
                BuiltinSolution builtinSolution = this.$solution;
                try {
                    UpdateRunner $this$invoke_u24lambda_u242 = updateRunner;
                    boolean bl = false;
                    Iterable $this$forEach$iv = UpdateRunner.access$getTrigger($this$invoke_u24lambda_u242).getBuilds();
                    boolean $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        Instant instant;
                        Instant instant2;
                        Build build2 = (Build)element$iv;
                        boolean bl2 = false;
                        String string = build2.getSubstitutionsOrDefault("_UPDATE_VERSION", "");
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSubstitutionsOrDefault(...)");
                        UpdateVersionLabel updateVersionLabel = UpdateVersionLabel.Companion.parseLabel(string);
                        if (updateVersionLabel == null) continue;
                        UpdateVersionLabel label = updateVersionLabel;
                        boolean bl3 = false;
                        if (label.getSolution() != builtinSolution) continue;
                        String string2 = build2.getId();
                        Build.Status status = build2.getStatus();
                        Intrinsics.checkNotNullExpressionValue((Object)status, (String)"getStatus(...)");
                        SolutionVersionUpdate.Status status2 = UpdateRunner.access$toVersionUpdateStatus($this$invoke_u24lambda_u242, status);
                        BuiltinSolutionVersion builtinSolutionVersion = new BuiltinSolutionVersion(label.getSolution().getSolutionType(), label.getBaseVersion(), null, null, null, 28, null);
                        BuiltinSolutionVersion builtinSolutionVersion2 = new BuiltinSolutionVersion(label.getSolution().getSolutionType(), label.getUpdateVersion(), null, null, null, 28, null);
                        if (build2.hasStartTime()) {
                            Timestamp timestamp = build2.getStartTime();
                            Intrinsics.checkNotNullExpressionValue((Object)timestamp, (String)"getStartTime(...)");
                            v3 = UpdateRunner.access$formatBuildTimestamp($this$invoke_u24lambda_u242, timestamp);
                        } else {
                            Timestamp timestamp = build2.getCreateTime();
                            Intrinsics.checkNotNullExpressionValue((Object)timestamp, (String)"getCreateTime(...)");
                            v3 = instant2 = UpdateRunner.access$formatBuildTimestamp($this$invoke_u24lambda_u242, timestamp);
                        }
                        if (build2.hasFinishTime()) {
                            Timestamp timestamp = build2.getFinishTime();
                            Intrinsics.checkNotNullExpressionValue((Object)timestamp, (String)"getFinishTime(...)");
                            instant = UpdateRunner.access$formatBuildTimestamp($this$invoke_u24lambda_u242, timestamp);
                        } else {
                            instant = null;
                        }
                        Instant instant3 = instant;
                        Intrinsics.checkNotNull((Object)string2);
                        updates.add(new SolutionVersionUpdate(status2, string2, builtinSolutionVersion, builtinSolutionVersion2, instant2, instant3, null, 64, null));
                    }
                    Object object = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable throwable) {
                    Object object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                }
                return updates;
            }
        }, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object runUpdate(@NotNull BuiltinSolution var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof runUpdate.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ UpdateRunner this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.runUpdate(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = targetVersion;
                $continuation.label = 1;
                v0 = this.builtinSolutionsManager.getSolutionCurrentVersion(solution, (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                targetVersion = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (UpdateRunner)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                baseVersion = ((BuiltinSolutionVersion)v0).getVersionNumber();
                $continuation.L$0 = this;
                $continuation.L$1 = solution;
                $continuation.L$2 = targetVersion;
                $continuation.L$3 = baseVersion;
                $continuation.label = 2;
                v1 = VersionResolver.getUpdateVersion$default(this.versionResolver, solution, baseVersion, false, (Continuation)$continuation, 4, null);
                if (v1 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                baseVersion = (String)$continuation.L$3;
                targetVersion = (String)$continuation.L$2;
                solution = (BuiltinSolution)$continuation.L$1;
                this = (UpdateRunner)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                if ((v2 = (UpdateVersion)CollectionsKt.firstOrNull((List)((List)v1))) == null) {
                    v2 = VersionResolver.Companion.getEMPTY_UPDATE_VERSION();
                }
                updateVersion = v2;
                UpdateRunner.logger.info((Function0)new Function0<Object>(solution, baseVersion, updateVersion){
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ String $baseVersion;
                    final /* synthetic */ UpdateVersion $updateVersion;
                    {
                        this.$solution = $solution;
                        this.$baseVersion = $baseVersion;
                        this.$updateVersion = $updateVersion;
                        super(0);
                    }

                    public final Object invoke() {
                        return "solution " + this.$solution.getSolutionName() + ": current_version=" + this.$baseVersion + ", update_version=" + this.$updateVersion.getVersion();
                    }
                });
                if (updateVersion.isEmpty()) {
                    throw new UpdateException("No applicable update");
                }
                if (!Intrinsics.areEqual((Object)updateVersion.getVersion(), (Object)targetVersion)) {
                    throw new UpdateException("Update version is not available");
                }
                if (((CharSequence)updateVersion.getLocation()).length() == 0) {
                    throw new UpdateException("Invalid update plan");
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.scopes.runBlocking((Function0)new Function0<Result<? extends Unit>>(this, solution, baseVersion, updateVersion){
                    final /* synthetic */ UpdateRunner this$0;
                    final /* synthetic */ BuiltinSolution $solution;
                    final /* synthetic */ String $baseVersion;
                    final /* synthetic */ UpdateVersion $updateVersion;
                    {
                        this.this$0 = $receiver;
                        this.$solution = $solution;
                        this.$baseVersion = $baseVersion;
                        this.$updateVersion = $updateVersion;
                        super(0);
                    }

                    public final Object invoke-d1pmJ48() {
                        Object $this$invoke_d1pmJ48_u24lambda_u240;
                        Object object = this.this$0;
                        Object object2 = this.$solution;
                        String string = this.$baseVersion;
                        Object object3 = this.$updateVersion;
                        try {
                            $this$invoke_d1pmJ48_u24lambda_u240 = object;
                            boolean bl = false;
                            BuildTrigger.runBuild$default(UpdateRunner.access$getTrigger((UpdateRunner)$this$invoke_d1pmJ48_u24lambda_u240), object2, string, ((UpdateVersion)object3).getVersion(), ((UpdateVersion)object3).getLocation(), false, 16, null);
                            UpdateRunner.access$getLogger$cp().info((Function0)runUpdate.1.1.INSTANCE);
                            $this$invoke_d1pmJ48_u24lambda_u240 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable bl) {
                            $this$invoke_d1pmJ48_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
                        }
                        object = $this$invoke_d1pmJ48_u24lambda_u240;
                        object2 = this.$updateVersion;
                        string = this.$solution;
                        Throwable throwable = Result.exceptionOrNull-impl((Object)object);
                        if (throwable != null) {
                            Object ex = object3 = throwable;
                            boolean bl = false;
                            UpdateRunner.access$getLogger$cp().error((Throwable)ex, (Function0)new Function0<Object>((UpdateVersion)object2, (BuiltinSolution)string){
                                final /* synthetic */ UpdateVersion $updateVersion;
                                final /* synthetic */ BuiltinSolution $solution;
                                {
                                    this.$updateVersion = $updateVersion;
                                    this.$solution = $solution;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "failed to run update " + this.$updateVersion.getVersion() + " for solution " + this.$solution.getSolutionName();
                                }
                            });
                            throw new UpdateException("Failed to start update process");
                        }
                        return object;
                    }
                }, (Continuation)$continuation);
                if (v3 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl65
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl65:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ BuildTrigger access$getTrigger(UpdateRunner $this) {
        return $this.getTrigger();
    }

    public static final /* synthetic */ SolutionVersionUpdate.Status access$toVersionUpdateStatus(UpdateRunner $this, Build.Status status) {
        return $this.toVersionUpdateStatus(status);
    }

    public static final /* synthetic */ Instant access$formatBuildTimestamp(UpdateRunner $this, Timestamp timestamp) {
        return $this.formatBuildTimestamp(timestamp);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/UpdateRunner$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

