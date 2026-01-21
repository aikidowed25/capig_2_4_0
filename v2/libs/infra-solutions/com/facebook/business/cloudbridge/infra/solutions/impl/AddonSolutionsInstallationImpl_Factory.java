/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.UrlValidator
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.commons.web.UrlValidator;
import com.facebook.business.cloudbridge.config.access.AddonSolutionOperationAccessPatterns;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.impl.AddonSolutionsInstallationImpl;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdateUrlProvider;
import com.facebook.business.cloudbridge.notification.NotificationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AddonSolutionsInstallationImpl_Factory
implements Factory<AddonSolutionsInstallationImpl> {
    private final Provider<AddonSolutionOperationAccessPatterns> solutionsOperationAccessPatternsProvider;
    private final Provider<AddonSolutionsManager> solutionsManagerProvider;
    private final Provider<UpdateUrlProvider> urlProvider;
    private final Provider<UrlValidator> urlValidatorProvider;
    private final Provider<Executor> executorProvider;
    private final Provider<NotificationService> notificationServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public AddonSolutionsInstallationImpl_Factory(Provider<AddonSolutionOperationAccessPatterns> solutionsOperationAccessPatternsProvider, Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<UpdateUrlProvider> urlProvider, Provider<UrlValidator> urlValidatorProvider, Provider<Executor> executorProvider, Provider<NotificationService> notificationServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.solutionsOperationAccessPatternsProvider = solutionsOperationAccessPatternsProvider;
        this.solutionsManagerProvider = solutionsManagerProvider;
        this.urlProvider = urlProvider;
        this.urlValidatorProvider = urlValidatorProvider;
        this.executorProvider = executorProvider;
        this.notificationServiceProvider = notificationServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public AddonSolutionsInstallationImpl get() {
        return AddonSolutionsInstallationImpl_Factory.newInstance((AddonSolutionOperationAccessPatterns)this.solutionsOperationAccessPatternsProvider.get(), (AddonSolutionsManager)this.solutionsManagerProvider.get(), (UpdateUrlProvider)this.urlProvider.get(), (UrlValidator)this.urlValidatorProvider.get(), (Executor)this.executorProvider.get(), (NotificationService)this.notificationServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static AddonSolutionsInstallationImpl_Factory create(Provider<AddonSolutionOperationAccessPatterns> solutionsOperationAccessPatternsProvider, Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<UpdateUrlProvider> urlProvider, Provider<UrlValidator> urlValidatorProvider, Provider<Executor> executorProvider, Provider<NotificationService> notificationServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new AddonSolutionsInstallationImpl_Factory(solutionsOperationAccessPatternsProvider, solutionsManagerProvider, urlProvider, urlValidatorProvider, executorProvider, notificationServiceProvider, clusterMetadataProvider);
    }

    public static AddonSolutionsInstallationImpl newInstance(AddonSolutionOperationAccessPatterns solutionsOperationAccessPatterns, AddonSolutionsManager solutionsManager, UpdateUrlProvider urlProvider, UrlValidator urlValidator, Executor executor, NotificationService notificationService, ClusterMetadata clusterMetadata) {
        return new AddonSolutionsInstallationImpl(solutionsOperationAccessPatterns, solutionsManager, urlProvider, urlValidator, executor, notificationService, clusterMetadata);
    }
}

