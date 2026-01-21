/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.DownloadSystemLogsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.SignalsGatewayInstanceMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.SolutionsVersionsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement.CostManagementMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler.ChangeSchedulerTaskFrequencyMutations
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.CertMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.DownloadSystemLogsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SignalsGatewayInstanceMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SolutionsVersionsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement.CostManagementMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler.ChangeSchedulerTaskFrequencyMutations;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bw\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\u0002\u0010\u001eJ\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0015H\u00c6\u0003J\t\u0010=\u001a\u00020\u0017H\u00c6\u0003J\t\u0010>\u001a\u00020\u0019H\u00c6\u0003J\t\u0010?\u001a\u00020\u001bH\u00c6\u0003J\t\u0010@\u001a\u00020\u001dH\u00c6\u0003J\t\u0010A\u001a\u00020\u0005H\u00c6\u0003J\t\u0010B\u001a\u00020\u0007H\u00c6\u0003J\t\u0010C\u001a\u00020\tH\u00c6\u0003J\t\u0010D\u001a\u00020\u000bH\u00c6\u0003J\t\u0010E\u001a\u00020\rH\u00c6\u0003J\t\u0010F\u001a\u00020\u000fH\u00c6\u0003J\t\u0010G\u001a\u00020\u0011H\u00c6\u0003J\t\u0010H\u001a\u00020\u0013H\u00c6\u0003J\u0095\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u00c6\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010M\u001a\u00020NH\u00d6\u0001J\t\u0010O\u001a\u00020PH\u00d6\u0001R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:\u00a8\u0006Q"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Mutations;", "", "solutionsVersionsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SolutionsVersionsMutations;", "partnerMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations;", "tenantMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;", "userMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations;", "certMutations", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/CertMutations;", "automaticSystemOptimizationsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/AutomaticSystemOptimizationsMutations;", "infraMigrationDataMutations", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataMutations;", "downloadSystemLogsMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/DownloadSystemLogsMutations;", "metricMutations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations;", "ingressDomainMutation", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/IngressDomainMutation;", "fileEventSourceMutator", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/FileEventSourceMutator;", "signalsGatewayInstanceMutation", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SignalsGatewayInstanceMutation;", "costManagementMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/costmanagement/CostManagementMutation;", "changeSchedulerTaskFrequencyMutations", "Lcom/facebook/business/cloudbridge/hub/graphql/mutators/scheduler/ChangeSchedulerTaskFrequencyMutations;", "(Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SolutionsVersionsMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/CertMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/AutomaticSystemOptimizationsMutations;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/DownloadSystemLogsMutations;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/IngressDomainMutation;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/FileEventSourceMutator;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SignalsGatewayInstanceMutation;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/costmanagement/CostManagementMutation;Lcom/facebook/business/cloudbridge/hub/graphql/mutators/scheduler/ChangeSchedulerTaskFrequencyMutations;)V", "getAutomaticSystemOptimizationsMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/AutomaticSystemOptimizationsMutations;", "getCertMutations", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/CertMutations;", "getChangeSchedulerTaskFrequencyMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/scheduler/ChangeSchedulerTaskFrequencyMutations;", "getCostManagementMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/costmanagement/CostManagementMutation;", "getDownloadSystemLogsMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/DownloadSystemLogsMutations;", "getFileEventSourceMutator", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/FileEventSourceMutator;", "getInfraMigrationDataMutations", "()Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/InfraMigrationDataMutations;", "getIngressDomainMutation", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/IngressDomainMutation;", "getMetricMutations", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/MetricMutations;", "getPartnerMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/PartnerMutations;", "getSignalsGatewayInstanceMutation", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SignalsGatewayInstanceMutation;", "getSolutionsVersionsMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/SolutionsVersionsMutations;", "getTenantMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/TenantMutations;", "getUserMutations", "()Lcom/facebook/business/cloudbridge/hub/graphql/mutators/account/UserMutations;", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class Mutations {
    @NotNull
    private final SolutionsVersionsMutations solutionsVersionsMutations;
    @NotNull
    private final PartnerMutations partnerMutations;
    @NotNull
    private final TenantMutations tenantMutations;
    @NotNull
    private final UserMutations userMutations;
    @NotNull
    private final CertMutations certMutations;
    @NotNull
    private final AutomaticSystemOptimizationsMutations automaticSystemOptimizationsMutations;
    @NotNull
    private final InfraMigrationDataMutations infraMigrationDataMutations;
    @NotNull
    private final DownloadSystemLogsMutations downloadSystemLogsMutations;
    @NotNull
    private final MetricMutations metricMutations;
    @NotNull
    private final IngressDomainMutation ingressDomainMutation;
    @NotNull
    private final FileEventSourceMutator fileEventSourceMutator;
    @NotNull
    private final SignalsGatewayInstanceMutation signalsGatewayInstanceMutation;
    @NotNull
    private final CostManagementMutation costManagementMutations;
    @NotNull
    private final ChangeSchedulerTaskFrequencyMutations changeSchedulerTaskFrequencyMutations;

    @Inject
    public Mutations(@NotNull SolutionsVersionsMutations solutionsVersionsMutations, @NotNull PartnerMutations partnerMutations, @NotNull TenantMutations tenantMutations, @NotNull UserMutations userMutations, @NotNull CertMutations certMutations, @NotNull AutomaticSystemOptimizationsMutations automaticSystemOptimizationsMutations, @NotNull InfraMigrationDataMutations infraMigrationDataMutations, @NotNull DownloadSystemLogsMutations downloadSystemLogsMutations, @NotNull MetricMutations metricMutations, @NotNull IngressDomainMutation ingressDomainMutation, @NotNull FileEventSourceMutator fileEventSourceMutator, @NotNull SignalsGatewayInstanceMutation signalsGatewayInstanceMutation, @NotNull CostManagementMutation costManagementMutations, @NotNull ChangeSchedulerTaskFrequencyMutations changeSchedulerTaskFrequencyMutations) {
        Intrinsics.checkNotNullParameter((Object)solutionsVersionsMutations, (String)"solutionsVersionsMutations");
        Intrinsics.checkNotNullParameter((Object)partnerMutations, (String)"partnerMutations");
        Intrinsics.checkNotNullParameter((Object)tenantMutations, (String)"tenantMutations");
        Intrinsics.checkNotNullParameter((Object)userMutations, (String)"userMutations");
        Intrinsics.checkNotNullParameter((Object)certMutations, (String)"certMutations");
        Intrinsics.checkNotNullParameter((Object)automaticSystemOptimizationsMutations, (String)"automaticSystemOptimizationsMutations");
        Intrinsics.checkNotNullParameter((Object)infraMigrationDataMutations, (String)"infraMigrationDataMutations");
        Intrinsics.checkNotNullParameter((Object)downloadSystemLogsMutations, (String)"downloadSystemLogsMutations");
        Intrinsics.checkNotNullParameter((Object)metricMutations, (String)"metricMutations");
        Intrinsics.checkNotNullParameter((Object)ingressDomainMutation, (String)"ingressDomainMutation");
        Intrinsics.checkNotNullParameter((Object)fileEventSourceMutator, (String)"fileEventSourceMutator");
        Intrinsics.checkNotNullParameter((Object)signalsGatewayInstanceMutation, (String)"signalsGatewayInstanceMutation");
        Intrinsics.checkNotNullParameter((Object)costManagementMutations, (String)"costManagementMutations");
        Intrinsics.checkNotNullParameter((Object)changeSchedulerTaskFrequencyMutations, (String)"changeSchedulerTaskFrequencyMutations");
        this.solutionsVersionsMutations = solutionsVersionsMutations;
        this.partnerMutations = partnerMutations;
        this.tenantMutations = tenantMutations;
        this.userMutations = userMutations;
        this.certMutations = certMutations;
        this.automaticSystemOptimizationsMutations = automaticSystemOptimizationsMutations;
        this.infraMigrationDataMutations = infraMigrationDataMutations;
        this.downloadSystemLogsMutations = downloadSystemLogsMutations;
        this.metricMutations = metricMutations;
        this.ingressDomainMutation = ingressDomainMutation;
        this.fileEventSourceMutator = fileEventSourceMutator;
        this.signalsGatewayInstanceMutation = signalsGatewayInstanceMutation;
        this.costManagementMutations = costManagementMutations;
        this.changeSchedulerTaskFrequencyMutations = changeSchedulerTaskFrequencyMutations;
    }

    @NotNull
    public final SolutionsVersionsMutations getSolutionsVersionsMutations() {
        return this.solutionsVersionsMutations;
    }

    @NotNull
    public final PartnerMutations getPartnerMutations() {
        return this.partnerMutations;
    }

    @NotNull
    public final TenantMutations getTenantMutations() {
        return this.tenantMutations;
    }

    @NotNull
    public final UserMutations getUserMutations() {
        return this.userMutations;
    }

    @NotNull
    public final CertMutations getCertMutations() {
        return this.certMutations;
    }

    @NotNull
    public final AutomaticSystemOptimizationsMutations getAutomaticSystemOptimizationsMutations() {
        return this.automaticSystemOptimizationsMutations;
    }

    @NotNull
    public final InfraMigrationDataMutations getInfraMigrationDataMutations() {
        return this.infraMigrationDataMutations;
    }

    @NotNull
    public final DownloadSystemLogsMutations getDownloadSystemLogsMutations() {
        return this.downloadSystemLogsMutations;
    }

    @NotNull
    public final MetricMutations getMetricMutations() {
        return this.metricMutations;
    }

    @NotNull
    public final IngressDomainMutation getIngressDomainMutation() {
        return this.ingressDomainMutation;
    }

    @NotNull
    public final FileEventSourceMutator getFileEventSourceMutator() {
        return this.fileEventSourceMutator;
    }

    @NotNull
    public final SignalsGatewayInstanceMutation getSignalsGatewayInstanceMutation() {
        return this.signalsGatewayInstanceMutation;
    }

    @NotNull
    public final CostManagementMutation getCostManagementMutations() {
        return this.costManagementMutations;
    }

    @NotNull
    public final ChangeSchedulerTaskFrequencyMutations getChangeSchedulerTaskFrequencyMutations() {
        return this.changeSchedulerTaskFrequencyMutations;
    }

    @NotNull
    public final SolutionsVersionsMutations component1() {
        return this.solutionsVersionsMutations;
    }

    @NotNull
    public final PartnerMutations component2() {
        return this.partnerMutations;
    }

    @NotNull
    public final TenantMutations component3() {
        return this.tenantMutations;
    }

    @NotNull
    public final UserMutations component4() {
        return this.userMutations;
    }

    @NotNull
    public final CertMutations component5() {
        return this.certMutations;
    }

    @NotNull
    public final AutomaticSystemOptimizationsMutations component6() {
        return this.automaticSystemOptimizationsMutations;
    }

    @NotNull
    public final InfraMigrationDataMutations component7() {
        return this.infraMigrationDataMutations;
    }

    @NotNull
    public final DownloadSystemLogsMutations component8() {
        return this.downloadSystemLogsMutations;
    }

    @NotNull
    public final MetricMutations component9() {
        return this.metricMutations;
    }

    @NotNull
    public final IngressDomainMutation component10() {
        return this.ingressDomainMutation;
    }

    @NotNull
    public final FileEventSourceMutator component11() {
        return this.fileEventSourceMutator;
    }

    @NotNull
    public final SignalsGatewayInstanceMutation component12() {
        return this.signalsGatewayInstanceMutation;
    }

    @NotNull
    public final CostManagementMutation component13() {
        return this.costManagementMutations;
    }

    @NotNull
    public final ChangeSchedulerTaskFrequencyMutations component14() {
        return this.changeSchedulerTaskFrequencyMutations;
    }

    @NotNull
    public final Mutations copy(@NotNull SolutionsVersionsMutations solutionsVersionsMutations, @NotNull PartnerMutations partnerMutations, @NotNull TenantMutations tenantMutations, @NotNull UserMutations userMutations, @NotNull CertMutations certMutations, @NotNull AutomaticSystemOptimizationsMutations automaticSystemOptimizationsMutations, @NotNull InfraMigrationDataMutations infraMigrationDataMutations, @NotNull DownloadSystemLogsMutations downloadSystemLogsMutations, @NotNull MetricMutations metricMutations, @NotNull IngressDomainMutation ingressDomainMutation, @NotNull FileEventSourceMutator fileEventSourceMutator, @NotNull SignalsGatewayInstanceMutation signalsGatewayInstanceMutation, @NotNull CostManagementMutation costManagementMutations, @NotNull ChangeSchedulerTaskFrequencyMutations changeSchedulerTaskFrequencyMutations) {
        Intrinsics.checkNotNullParameter((Object)solutionsVersionsMutations, (String)"solutionsVersionsMutations");
        Intrinsics.checkNotNullParameter((Object)partnerMutations, (String)"partnerMutations");
        Intrinsics.checkNotNullParameter((Object)tenantMutations, (String)"tenantMutations");
        Intrinsics.checkNotNullParameter((Object)userMutations, (String)"userMutations");
        Intrinsics.checkNotNullParameter((Object)certMutations, (String)"certMutations");
        Intrinsics.checkNotNullParameter((Object)automaticSystemOptimizationsMutations, (String)"automaticSystemOptimizationsMutations");
        Intrinsics.checkNotNullParameter((Object)infraMigrationDataMutations, (String)"infraMigrationDataMutations");
        Intrinsics.checkNotNullParameter((Object)downloadSystemLogsMutations, (String)"downloadSystemLogsMutations");
        Intrinsics.checkNotNullParameter((Object)metricMutations, (String)"metricMutations");
        Intrinsics.checkNotNullParameter((Object)ingressDomainMutation, (String)"ingressDomainMutation");
        Intrinsics.checkNotNullParameter((Object)fileEventSourceMutator, (String)"fileEventSourceMutator");
        Intrinsics.checkNotNullParameter((Object)signalsGatewayInstanceMutation, (String)"signalsGatewayInstanceMutation");
        Intrinsics.checkNotNullParameter((Object)costManagementMutations, (String)"costManagementMutations");
        Intrinsics.checkNotNullParameter((Object)changeSchedulerTaskFrequencyMutations, (String)"changeSchedulerTaskFrequencyMutations");
        return new Mutations(solutionsVersionsMutations, partnerMutations, tenantMutations, userMutations, certMutations, automaticSystemOptimizationsMutations, infraMigrationDataMutations, downloadSystemLogsMutations, metricMutations, ingressDomainMutation, fileEventSourceMutator, signalsGatewayInstanceMutation, costManagementMutations, changeSchedulerTaskFrequencyMutations);
    }

    public static /* synthetic */ Mutations copy$default(Mutations mutations, SolutionsVersionsMutations solutionsVersionsMutations, PartnerMutations partnerMutations, TenantMutations tenantMutations, UserMutations userMutations, CertMutations certMutations, AutomaticSystemOptimizationsMutations automaticSystemOptimizationsMutations, InfraMigrationDataMutations infraMigrationDataMutations, DownloadSystemLogsMutations downloadSystemLogsMutations, MetricMutations metricMutations, IngressDomainMutation ingressDomainMutation, FileEventSourceMutator fileEventSourceMutator, SignalsGatewayInstanceMutation signalsGatewayInstanceMutation, CostManagementMutation costManagementMutation, ChangeSchedulerTaskFrequencyMutations changeSchedulerTaskFrequencyMutations, int n, Object object) {
        if ((n & 1) != 0) {
            solutionsVersionsMutations = mutations.solutionsVersionsMutations;
        }
        if ((n & 2) != 0) {
            partnerMutations = mutations.partnerMutations;
        }
        if ((n & 4) != 0) {
            tenantMutations = mutations.tenantMutations;
        }
        if ((n & 8) != 0) {
            userMutations = mutations.userMutations;
        }
        if ((n & 0x10) != 0) {
            certMutations = mutations.certMutations;
        }
        if ((n & 0x20) != 0) {
            automaticSystemOptimizationsMutations = mutations.automaticSystemOptimizationsMutations;
        }
        if ((n & 0x40) != 0) {
            infraMigrationDataMutations = mutations.infraMigrationDataMutations;
        }
        if ((n & 0x80) != 0) {
            downloadSystemLogsMutations = mutations.downloadSystemLogsMutations;
        }
        if ((n & 0x100) != 0) {
            metricMutations = mutations.metricMutations;
        }
        if ((n & 0x200) != 0) {
            ingressDomainMutation = mutations.ingressDomainMutation;
        }
        if ((n & 0x400) != 0) {
            fileEventSourceMutator = mutations.fileEventSourceMutator;
        }
        if ((n & 0x800) != 0) {
            signalsGatewayInstanceMutation = mutations.signalsGatewayInstanceMutation;
        }
        if ((n & 0x1000) != 0) {
            costManagementMutation = mutations.costManagementMutations;
        }
        if ((n & 0x2000) != 0) {
            changeSchedulerTaskFrequencyMutations = mutations.changeSchedulerTaskFrequencyMutations;
        }
        return mutations.copy(solutionsVersionsMutations, partnerMutations, tenantMutations, userMutations, certMutations, automaticSystemOptimizationsMutations, infraMigrationDataMutations, downloadSystemLogsMutations, metricMutations, ingressDomainMutation, fileEventSourceMutator, signalsGatewayInstanceMutation, costManagementMutation, changeSchedulerTaskFrequencyMutations);
    }

    @NotNull
    public String toString() {
        return "Mutations(solutionsVersionsMutations=" + this.solutionsVersionsMutations + ", partnerMutations=" + this.partnerMutations + ", tenantMutations=" + this.tenantMutations + ", userMutations=" + this.userMutations + ", certMutations=" + this.certMutations + ", automaticSystemOptimizationsMutations=" + this.automaticSystemOptimizationsMutations + ", infraMigrationDataMutations=" + this.infraMigrationDataMutations + ", downloadSystemLogsMutations=" + this.downloadSystemLogsMutations + ", metricMutations=" + this.metricMutations + ", ingressDomainMutation=" + this.ingressDomainMutation + ", fileEventSourceMutator=" + this.fileEventSourceMutator + ", signalsGatewayInstanceMutation=" + this.signalsGatewayInstanceMutation + ", costManagementMutations=" + this.costManagementMutations + ", changeSchedulerTaskFrequencyMutations=" + this.changeSchedulerTaskFrequencyMutations + ")";
    }

    public int hashCode() {
        int result = this.solutionsVersionsMutations.hashCode();
        result = result * 31 + this.partnerMutations.hashCode();
        result = result * 31 + this.tenantMutations.hashCode();
        result = result * 31 + this.userMutations.hashCode();
        result = result * 31 + this.certMutations.hashCode();
        result = result * 31 + this.automaticSystemOptimizationsMutations.hashCode();
        result = result * 31 + this.infraMigrationDataMutations.hashCode();
        result = result * 31 + this.downloadSystemLogsMutations.hashCode();
        result = result * 31 + this.metricMutations.hashCode();
        result = result * 31 + this.ingressDomainMutation.hashCode();
        result = result * 31 + this.fileEventSourceMutator.hashCode();
        result = result * 31 + this.signalsGatewayInstanceMutation.hashCode();
        result = result * 31 + this.costManagementMutations.hashCode();
        result = result * 31 + this.changeSchedulerTaskFrequencyMutations.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Mutations)) {
            return false;
        }
        Mutations mutations = (Mutations)other;
        if (!Intrinsics.areEqual((Object)this.solutionsVersionsMutations, (Object)mutations.solutionsVersionsMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerMutations, (Object)mutations.partnerMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantMutations, (Object)mutations.tenantMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.userMutations, (Object)mutations.userMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.certMutations, (Object)mutations.certMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.automaticSystemOptimizationsMutations, (Object)mutations.automaticSystemOptimizationsMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.infraMigrationDataMutations, (Object)mutations.infraMigrationDataMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.downloadSystemLogsMutations, (Object)mutations.downloadSystemLogsMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.metricMutations, (Object)mutations.metricMutations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.ingressDomainMutation, (Object)mutations.ingressDomainMutation)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fileEventSourceMutator, (Object)mutations.fileEventSourceMutator)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.signalsGatewayInstanceMutation, (Object)mutations.signalsGatewayInstanceMutation)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.costManagementMutations, (Object)mutations.costManagementMutations)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.changeSchedulerTaskFrequencyMutations, (Object)mutations.changeSchedulerTaskFrequencyMutations);
    }
}

