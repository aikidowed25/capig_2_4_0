/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.executor.CloudExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.executor.LocalExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.aws.AWSExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.dual.DualExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.gcp.GCPExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.local.LongRunJobExecutor;
import com.facebook.business.cloudbridge.infra.solutions.impl.AddonSolutionsInstallationImpl;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsListImpl;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbAddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.noop.NoopAddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.JobExecuteUpdateImp;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.eks.EKSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.lcs.LCSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPAutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPSolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GKESolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.noop.NoOpSolutionUpdates;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00c4\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J:\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J,\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\bH\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0007J\u0016\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\bH\u0007J\u0016\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\bH\u0007J:\u0010.\u001a\u00020/2\u0006\u0010\u0005\u001a\u00020\u00062\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\b2\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\b2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\bH\u0007J,\u00106\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u0002090\b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\bH\u0007J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0007\u00a8\u0006@"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsModule;", "", "()V", "addonSolutionsInstallation", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "addonSolutionsInstallationImpl", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/infra/solutions/impl/AddonSolutionsInstallationImpl;", "noopAddonSolutionsInstallation", "Lcom/facebook/business/cloudbridge/infra/solutions/impl/noop/NoopAddonSolutionsInstallation;", "addonSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "dbAddonSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbAddonSolutionsManager;", "automaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/AutomaticUpdateManager;", "gcpAutomaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPAutomaticUpdateManager;", "eksAutomaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/eks/EKSAutomaticUpdateManager;", "lcsAutomaticUpdateManager", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/lcs/LCSAutomaticUpdateManager;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "dbBuiltinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/impl/db/DbBuiltinSolutionsManager;", "cloudExecutorProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/CloudExecutor;", "gcpExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/gcp/GCPExecutor;", "awsExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/aws/AWSExecutor;", "executeUpdate", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/JobExecuteUpdateService;", "jobExecuteUpdateImp", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/JobExecuteUpdateImp;", "executorProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/Executor;", "dualExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/dual/DualExecutor;", "localExecutorProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/LocalExecutor;", "longRunJobExecutor", "Lcom/facebook/business/cloudbridge/infra/solutions/executor/local/LongRunJobExecutor;", "solutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdates;", "gkeSolutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GKESolutionUpdates;", "awsSolutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionUpdates;", "noOpSolutionUpdates", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/noop/NoOpSolutionUpdates;", "solutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersionsResolver;", "gcpSolutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPSolutionVersionsResolver;", "awsSolutionVersionsResolver", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/aws/AWSSolutionVersionsResolver;", "solutionsList", "Lcom/facebook/business/cloudbridge/infra/solutions/SolutionsList;", "solutionsListImpl", "Lcom/facebook/business/cloudbridge/infra/solutions/impl/SolutionsListImpl;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public final class SolutionsModule {
    @Singleton
    @Provides
    @NotNull
    public final BuiltinSolutionsManager builtinSolutionsManager(@NotNull DbBuiltinSolutionsManager dbBuiltinSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)dbBuiltinSolutionsManager, (String)"dbBuiltinSolutionsManager");
        return dbBuiltinSolutionsManager;
    }

    @Singleton
    @Provides
    @NotNull
    public final AutomaticUpdateManager automaticUpdateManager(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<GCPAutomaticUpdateManager> gcpAutomaticUpdateManager, @NotNull Provider<EKSAutomaticUpdateManager> eksAutomaticUpdateManager, @NotNull Provider<LCSAutomaticUpdateManager> lcsAutomaticUpdateManager) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(gcpAutomaticUpdateManager, (String)"gcpAutomaticUpdateManager");
        Intrinsics.checkNotNullParameter(eksAutomaticUpdateManager, (String)"eksAutomaticUpdateManager");
        Intrinsics.checkNotNullParameter(lcsAutomaticUpdateManager, (String)"lcsAutomaticUpdateManager");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gcpAutomaticUpdateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (AutomaticUpdateManager)v0;
            }
            case 2 -> {
                Object v2 = lcsAutomaticUpdateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (AutomaticUpdateManager)v2;
            }
            default -> {
                Object v3 = eksAutomaticUpdateManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (AutomaticUpdateManager)v3;
            }
        };
    }

    @Singleton
    @Provides
    @NotNull
    public final SolutionUpdates solutionUpdates(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<GKESolutionUpdates> gkeSolutionUpdates, @NotNull Provider<AWSSolutionUpdates> awsSolutionUpdates, @NotNull Provider<NoOpSolutionUpdates> noOpSolutionUpdates) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(gkeSolutionUpdates, (String)"gkeSolutionUpdates");
        Intrinsics.checkNotNullParameter(awsSolutionUpdates, (String)"awsSolutionUpdates");
        Intrinsics.checkNotNullParameter(noOpSolutionUpdates, (String)"noOpSolutionUpdates");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gkeSolutionUpdates.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (SolutionUpdates)v0;
            }
            case 2, 3 -> {
                Object v2 = awsSolutionUpdates.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (SolutionUpdates)v2;
            }
            default -> {
                Object v3 = noOpSolutionUpdates.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (SolutionUpdates)v3;
            }
        };
    }

    @Singleton
    @Provides
    @NotNull
    public final SolutionVersionsResolver solutionVersionsResolver(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<GCPSolutionVersionsResolver> gcpSolutionVersionsResolver, @NotNull Provider<AWSSolutionVersionsResolver> awsSolutionVersionsResolver) {
        SolutionVersionsResolver solutionVersionsResolver;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(gcpSolutionVersionsResolver, (String)"gcpSolutionVersionsResolver");
        Intrinsics.checkNotNullParameter(awsSolutionVersionsResolver, (String)"awsSolutionVersionsResolver");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 1) {
            Object object = gcpSolutionVersionsResolver.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            solutionVersionsResolver = (SolutionVersionsResolver)object;
        } else {
            Object object = awsSolutionVersionsResolver.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            solutionVersionsResolver = (SolutionVersionsResolver)object;
        }
        return solutionVersionsResolver;
    }

    @Singleton
    @Provides
    @NotNull
    public final SolutionsList solutionsList(@NotNull SolutionsListImpl solutionsListImpl) {
        Intrinsics.checkNotNullParameter((Object)solutionsListImpl, (String)"solutionsListImpl");
        return solutionsListImpl;
    }

    @Singleton
    @Provides
    @NotNull
    public final JobExecuteUpdateService executeUpdate(@NotNull JobExecuteUpdateImp jobExecuteUpdateImp) {
        Intrinsics.checkNotNullParameter((Object)jobExecuteUpdateImp, (String)"jobExecuteUpdateImp");
        return jobExecuteUpdateImp;
    }

    @Singleton
    @Provides
    @NotNull
    public final Executor executorProvider(@NotNull Provider<DualExecutor> dualExecutor) {
        Intrinsics.checkNotNullParameter(dualExecutor, (String)"dualExecutor");
        Object object = dualExecutor.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (Executor)object;
    }

    @Singleton
    @Provides
    @NotNull
    public final CloudExecutor cloudExecutorProvider(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<GCPExecutor> gcpExecutor, @NotNull Provider<AWSExecutor> awsExecutor) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(gcpExecutor, (String)"gcpExecutor");
        Intrinsics.checkNotNullParameter(awsExecutor, (String)"awsExecutor");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gcpExecutor.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (CloudExecutor)v0;
            }
            case 2, 3 -> {
                Object v2 = awsExecutor.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (CloudExecutor)v2;
            }
            default -> throw new IllegalStateException("No CloudExecutor available for cluster type: " + clusterMetadata.getClusterType());
        };
    }

    @Singleton
    @Provides
    @NotNull
    public final LocalExecutor localExecutorProvider(@NotNull Provider<LongRunJobExecutor> longRunJobExecutor) {
        Intrinsics.checkNotNullParameter(longRunJobExecutor, (String)"longRunJobExecutor");
        Object object = longRunJobExecutor.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (LocalExecutor)object;
    }

    @Singleton
    @Provides
    @NotNull
    public final AddonSolutionsManager addonSolutionsManager(@NotNull DbAddonSolutionsManager dbAddonSolutionsManager) {
        Intrinsics.checkNotNullParameter((Object)dbAddonSolutionsManager, (String)"dbAddonSolutionsManager");
        return dbAddonSolutionsManager;
    }

    @Singleton
    @Provides
    @NotNull
    public final AddonSolutionsInstallation addonSolutionsInstallation(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<AddonSolutionsInstallationImpl> addonSolutionsInstallationImpl, @NotNull Provider<NoopAddonSolutionsInstallation> noopAddonSolutionsInstallation) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(addonSolutionsInstallationImpl, (String)"addonSolutionsInstallationImpl");
        Intrinsics.checkNotNullParameter(noopAddonSolutionsInstallation, (String)"noopAddonSolutionsInstallation");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 3 -> {
                Object v0 = addonSolutionsInstallationImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (AddonSolutionsInstallation)v0;
            }
            case 1 -> {
                Object v2 = addonSolutionsInstallationImpl.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (AddonSolutionsInstallation)v2;
            }
            default -> {
                Object v3 = noopAddonSolutionsInstallation.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (AddonSolutionsInstallation)v3;
            }
        };
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

