/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.google.api.gax.longrunning.OperationFuture
 *  com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient
 *  com.google.cloudbuild.v1.Build
 *  com.google.cloudbuild.v1.Build$Status
 *  com.google.cloudbuild.v1.BuildOperationMetadata
 *  com.google.cloudbuild.v1.BuildTrigger
 *  com.google.cloudbuild.v1.BuildTrigger$Builder
 *  com.google.cloudbuild.v1.ListBuildTriggersRequest
 *  com.google.cloudbuild.v1.ListBuildsRequest
 *  com.google.cloudbuild.v1.LocationName
 *  com.google.cloudbuild.v1.RepoSource
 *  com.google.cloudbuild.v1.RepoSource$Builder
 *  com.google.cloudbuild.v1.RunBuildTriggerRequest
 *  com.google.cloudbuild.v1.UpdateBuildTriggerRequest
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.jdk7.AutoCloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTrigger;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateVersionLabel;
import com.google.api.gax.longrunning.OperationFuture;
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.Build;
import com.google.cloudbuild.v1.BuildOperationMetadata;
import com.google.cloudbuild.v1.BuildTrigger;
import com.google.cloudbuild.v1.ListBuildTriggersRequest;
import com.google.cloudbuild.v1.ListBuildsRequest;
import com.google.cloudbuild.v1.LocationName;
import com.google.cloudbuild.v1.RepoSource;
import com.google.cloudbuild.v1.RunBuildTriggerRequest;
import com.google.cloudbuild.v1.UpdateBuildTriggerRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0001.B'\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0006\u0010!\u001a\u00020\u000bJ\u0006\u0010\"\u001a\u00020\u000bJ0\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u000bJ\u000e\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u0003J\u000e\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0003R\u0011\u0010\n\u001a\u00020\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0018\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010\u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger;", "", "projectId", "", "location", "name", "inst", "Lcom/google/cloudbuild/v1/BuildTrigger;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/cloudbuild/v1/BuildTrigger;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "disabled", "", "getDisabled", "()Z", "filter", "getFilter", "()Ljava/lang/String;", "id", "getId", "getLocation", "getName", "getProjectId", "resourceName", "getResourceName", "subscription", "getSubscription", "topic", "getTopic", "disableTrigger", "", "getBuilds", "", "Lcom/google/cloudbuild/v1/Build;", "hasRunningBuilds", "isEmpty", "runBuild", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "baseVersion", "updateVersion", "updateUrl", "addUpdateLabel", "updateFilter", "newFilter", "updateTopic", "newTopic", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBuildTrigger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildTrigger.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n774#2:258\n865#2,2:259\n1755#2,3:261\n*S KotlinDebug\n*F\n+ 1 BuildTrigger.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger\n*L\n153#1:258\n153#1:259,2\n161#1:261,3\n*E\n"})
public final class BuildTrigger {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String projectId;
    @NotNull
    private final String location;
    @NotNull
    private final String name;
    @Nullable
    private com.google.cloudbuild.v1.BuildTrigger inst;
    @NotNull
    private static final String TRIGGER_NAME_SUFFIX = "-build";
    private static final int LIST_BUILD_PAGE_SIZE = 500;
    private static final long RUN_BUILD_WAIT = 5000L;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Set<Build.Status> BUILD_RUNNING_STATUS;

    public BuildTrigger(@NotNull String projectId, @NotNull String location, @NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)projectId, (String)"projectId");
        Intrinsics.checkNotNullParameter((Object)location, (String)"location");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.projectId = projectId;
        this.location = location;
        this.name = name;
    }

    @NotNull
    public final String getProjectId() {
        return this.projectId;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private BuildTrigger(String projectId, String location, String name, com.google.cloudbuild.v1.BuildTrigger inst) {
        this(projectId, location, name);
        this.inst = inst;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void updateFilter(@NotNull String newFilter) {
        Intrinsics.checkNotNullParameter((Object)newFilter, (String)"newFilter");
        if (!(this.inst != null)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        Throwable throwable = null;
        try {
            CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
            boolean bl = false;
            com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger);
            com.google.cloudbuild.v1.BuildTrigger updatedTrigger = buildTrigger.toBuilder().setFilter(newFilter).build();
            UpdateBuildTriggerRequest updateTriggerRequest = UpdateBuildTriggerRequest.newBuilder().setProjectId(this.projectId).setTriggerId(this.getResourceName()).setTrigger(updatedTrigger).build();
            this.inst = cloudBuildClient2.updateBuildTrigger(updateTriggerRequest);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void disableTrigger(boolean disabled) {
        if (!(this.inst != null)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        Throwable throwable = null;
        try {
            CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
            boolean bl = false;
            com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger);
            com.google.cloudbuild.v1.BuildTrigger updatedTrigger = buildTrigger.toBuilder().setDisabled(disabled).build();
            UpdateBuildTriggerRequest updateTriggerRequest = UpdateBuildTriggerRequest.newBuilder().setTrigger(updatedTrigger).build();
            this.inst = cloudBuildClient2.updateBuildTrigger(updateTriggerRequest);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void updateTopic(@NotNull String newTopic) {
        Intrinsics.checkNotNullParameter((Object)newTopic, (String)"newTopic");
        if (!(this.inst != null)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        Intrinsics.checkNotNull((Object)buildTrigger);
        if (!buildTrigger.hasPubsubConfig()) {
            return;
        }
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        Throwable throwable = null;
        try {
            CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
            boolean bl = false;
            com.google.cloudbuild.v1.BuildTrigger buildTrigger2 = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger2);
            BuildTrigger.Builder builder = buildTrigger2.toBuilder();
            com.google.cloudbuild.v1.BuildTrigger buildTrigger3 = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger3);
            com.google.cloudbuild.v1.BuildTrigger updatedTrigger = builder.setPubsubConfig(buildTrigger3.getPubsubConfig().toBuilder().setTopic(newTopic).build()).build();
            UpdateBuildTriggerRequest updateTriggerRequest = UpdateBuildTriggerRequest.newBuilder().setTrigger(updatedTrigger).build();
            this.inst = cloudBuildClient2.updateBuildTrigger(updateTriggerRequest);
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    @NotNull
    public final List<Build> getBuilds() {
        List list;
        if (!(this.inst != null)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        Throwable throwable = null;
        try {
            void $this$filterTo$iv$iv;
            CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
            boolean bl = false;
            ListBuildsRequest listBuildsRequest = ListBuildsRequest.newBuilder().setParent(LocationName.of((String)this.projectId, (String)this.location).toString()).setProjectId(this.projectId).setPageSize(500).build();
            Iterable iterable = cloudBuildClient2.listBuilds(listBuildsRequest).iterateAll();
            Intrinsics.checkNotNullExpressionValue((Object)iterable, (String)"iterateAll(...)");
            Iterable $this$filter$iv = iterable;
            boolean $i$f$filter = false;
            Iterable iterable2 = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                Build build2 = (Build)element$iv$iv;
                boolean bl2 = false;
                if (!(Intrinsics.areEqual((Object)build2.getBuildTriggerId(), (Object)this.getId()) && build2.containsSubstitutions("_UPDATE_VERSION"))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            list = (List)destination$iv$iv;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
        return list;
    }

    public final boolean hasRunningBuilds() {
        boolean bl;
        block3: {
            Iterable $this$any$iv = this.getBuilds();
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Build build2 = (Build)element$iv;
                    boolean bl2 = false;
                    if (!BUILD_RUNNING_STATUS.contains(build2.getStatus())) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final String runBuild(@NotNull BuiltinSolution solution, @NotNull String baseVersion, @NotNull String updateVersion, @NotNull String updateUrl, boolean addUpdateLabel) {
        Intrinsics.checkNotNullParameter((Object)solution, (String)"solution");
        Intrinsics.checkNotNullParameter((Object)baseVersion, (String)"baseVersion");
        Intrinsics.checkNotNullParameter((Object)updateVersion, (String)"updateVersion");
        Intrinsics.checkNotNullParameter((Object)updateUrl, (String)"updateUrl");
        if (!(this.inst != null)) {
            String string = "Check failed.";
            throw new IllegalStateException(string.toString());
        }
        AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
        Throwable throwable = null;
        try {
            Object $this$runBuild_u24lambda_u248_u24lambda_u246;
            CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
            boolean bl = false;
            RepoSource.Builder sourceBuilder = RepoSource.newBuilder();
            if (addUpdateLabel) {
                sourceBuilder.putSubstitutions("_UPDATE_VERSION", new UpdateVersionLabel(solution, baseVersion, updateVersion).buildLabel());
            }
            sourceBuilder.putSubstitutions("_UPDATE_PLAN_URL", updateUrl).putSubstitutions("_UPDATE_SCOPE", "ALL").putSubstitutions("_UPDATE_ALLOW_LIST", "").putSubstitutions("_UPDATE_BLOCK_LIST", "");
            RepoSource source = sourceBuilder.build();
            RunBuildTriggerRequest runBuildTriggerRequest = RunBuildTriggerRequest.newBuilder().setName(this.getResourceName()).setProjectId(this.projectId).setTriggerId(this.getId()).setSource(source).build();
            Object object = this;
            try {
                $this$runBuild_u24lambda_u248_u24lambda_u246 = object;
                boolean bl2 = false;
                OperationFuture result = cloudBuildClient2.runBuildTriggerAsync(runBuildTriggerRequest);
                BuildOperationMetadata metadata = (BuildOperationMetadata)result.getMetadata().get();
                Build build2 = metadata.getBuild();
                String buildId = build2.getId();
                logger.info((Function0)new Function0<Object>(buildId){
                    final /* synthetic */ String $buildId;
                    {
                        this.$buildId = $buildId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "New build initialized with ID: " + this.$buildId;
                    }
                });
                $this$runBuild_u24lambda_u248_u24lambda_u246 = Result.constructor-impl((Object)buildId);
            }
            catch (Throwable bl2) {
                $this$runBuild_u24lambda_u248_u24lambda_u246 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
            }
            object = $this$runBuild_u24lambda_u248_u24lambda_u246;
            Throwable throwable2 = Result.exceptionOrNull-impl((Object)object);
            if (throwable2 != null) {
                Throwable ex = throwable2;
                boolean bl3 = false;
                logger.error(ex, (Function0)new Function0<Object>(ex){
                    final /* synthetic */ Throwable $ex;
                    {
                        this.$ex = $ex;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Failed to trigger build: " + this.$ex.getMessage();
                    }
                });
                throw new RuntimeException("Failed to trigger build: " + ex.getMessage());
            }
            Object object2 = object;
            Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"getOrElse(...)");
            String string = (String)object2;
            return string;
        }
        catch (Throwable throwable3) {
            throwable = throwable3;
            throw throwable3;
        }
        finally {
            AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
        }
    }

    public static /* synthetic */ String runBuild$default(BuildTrigger buildTrigger, BuiltinSolution builtinSolution, String string, String string2, String string3, boolean bl, int n, Object object) {
        if ((n & 0x10) != 0) {
            bl = true;
        }
        return buildTrigger.runBuild(builtinSolution, string, string2, string3, bl);
    }

    public final boolean isEmpty() {
        return this.inst == null;
    }

    @NotNull
    public final String getId() {
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        String string = buildTrigger != null ? buildTrigger.getId() : null;
        if (string == null) {
            string = "";
        }
        return string;
    }

    public final boolean getDisabled() {
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        return buildTrigger != null ? buildTrigger.getDisabled() : true;
    }

    @NotNull
    public final String getResourceName() {
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        String string = buildTrigger != null ? buildTrigger.getResourceName() : null;
        if (string == null) {
            string = "";
        }
        return string;
    }

    @NotNull
    public final String getFilter() {
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        String string = buildTrigger != null ? buildTrigger.getFilter() : null;
        if (string == null) {
            string = "";
        }
        return string;
    }

    @NotNull
    public final String getTopic() {
        String string;
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        boolean bl = buildTrigger != null ? buildTrigger.hasPubsubConfig() : false;
        if (bl) {
            com.google.cloudbuild.v1.BuildTrigger buildTrigger2 = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger2);
            String string2 = buildTrigger2.getPubsubConfig().getTopic();
            Intrinsics.checkNotNull((Object)string2);
            string = string2;
        } else {
            string = "";
        }
        return string;
    }

    @NotNull
    public final String getSubscription() {
        String string;
        com.google.cloudbuild.v1.BuildTrigger buildTrigger = this.inst;
        boolean bl = buildTrigger != null ? buildTrigger.hasPubsubConfig() : false;
        if (bl) {
            com.google.cloudbuild.v1.BuildTrigger buildTrigger2 = this.inst;
            Intrinsics.checkNotNull((Object)buildTrigger2);
            String string2 = buildTrigger2.getPubsubConfig().getSubscription();
            Intrinsics.checkNotNull((Object)string2);
            string = string2;
        } else {
            string = "";
        }
        return string;
    }

    public /* synthetic */ BuildTrigger(String projectId, String location, String name, com.google.cloudbuild.v1.BuildTrigger inst, DefaultConstructorMarker $constructor_marker) {
        this(projectId, location, name, inst);
    }

    static {
        Object[] objectArray = new Build.Status[]{Build.Status.PENDING, Build.Status.QUEUED, Build.Status.WORKING};
        BUILD_RUNNING_STATUS = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rJ\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rJ\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger$Companion;", "", "()V", "BUILD_RUNNING_STATUS", "", "Lcom/google/cloudbuild/v1/Build$Status;", "getBUILD_RUNNING_STATUS", "()Ljava/util/Set;", "LIST_BUILD_PAGE_SIZE", "", "RUN_BUILD_WAIT", "", "TRIGGER_NAME_SUFFIX", "", "logger", "Lmu/KLogger;", "clusterNameToTriggerName", "clusterName", "exists", "", "projectId", "location", "name", "get", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nBuildTrigger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuildTrigger.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1#2:258\n230#3,2:259\n*S KotlinDebug\n*F\n+ 1 BuildTrigger.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTrigger$Companion\n*L\n78#1:259,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<Build.Status> getBUILD_RUNNING_STATUS() {
            return BUILD_RUNNING_STATUS;
        }

        @NotNull
        public final String clusterNameToTriggerName(@NotNull String clusterName) {
            Intrinsics.checkNotNullParameter((Object)clusterName, (String)"clusterName");
            return StringsKt.substringBeforeLast$default((String)clusterName, (String)"-", null, (int)2, null) + BuildTrigger.TRIGGER_NAME_SUFFIX;
        }

        public final boolean exists(@NotNull String projectId, @NotNull String location, @NotNull String name) {
            Object object;
            Object $this$exists_u24lambda_u240;
            Intrinsics.checkNotNullParameter((Object)projectId, (String)"projectId");
            Intrinsics.checkNotNullParameter((Object)location, (String)"location");
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            Object object2 = this;
            try {
                $this$exists_u24lambda_u240 = object2;
                boolean bl = false;
                ((Companion)$this$exists_u24lambda_u240).get(projectId, location, name);
                $this$exists_u24lambda_u240 = Result.constructor-impl((Object)true);
            }
            catch (Throwable bl) {
                $this$exists_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object2 = $this$exists_u24lambda_u240;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
            if (throwable == null) {
                object = object2;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                object = false;
            }
            return (Boolean)object;
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @NotNull
        public final BuildTrigger get(@NotNull String projectId, @NotNull String location, @NotNull String name) {
            Intrinsics.checkNotNullParameter((Object)projectId, (String)"projectId");
            Intrinsics.checkNotNullParameter((Object)location, (String)"location");
            Intrinsics.checkNotNullParameter((Object)name, (String)"name");
            AutoCloseable autoCloseable = (AutoCloseable)CloudBuildClient.create();
            Throwable throwable = null;
            try {
                Object element$iv2;
                block6: {
                    CloudBuildClient cloudBuildClient2 = (CloudBuildClient)autoCloseable;
                    boolean bl = false;
                    ListBuildTriggersRequest listBuildTriggersRequest = ListBuildTriggersRequest.newBuilder().setParent(LocationName.of((String)projectId, (String)location).toString()).build();
                    Iterable iterable = cloudBuildClient2.listBuildTriggers(listBuildTriggersRequest).iterateAll();
                    Intrinsics.checkNotNullExpressionValue((Object)iterable, (String)"iterateAll(...)");
                    Iterable $this$first$iv = iterable;
                    boolean $i$f$first = false;
                    for (Object element$iv2 : $this$first$iv) {
                        com.google.cloudbuild.v1.BuildTrigger it = (com.google.cloudbuild.v1.BuildTrigger)element$iv2;
                        boolean bl2 = false;
                        if (!Intrinsics.areEqual((Object)it.getName(), (Object)name)) continue;
                        break block6;
                    }
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                com.google.cloudbuild.v1.BuildTrigger trigger = (com.google.cloudbuild.v1.BuildTrigger)element$iv2;
                Intrinsics.checkNotNull((Object)trigger);
                BuildTrigger buildTrigger = new BuildTrigger(projectId, location, name, trigger, null);
                return buildTrigger;
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                AutoCloseableKt.closeFinally((AutoCloseable)autoCloseable, (Throwable)throwable);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

