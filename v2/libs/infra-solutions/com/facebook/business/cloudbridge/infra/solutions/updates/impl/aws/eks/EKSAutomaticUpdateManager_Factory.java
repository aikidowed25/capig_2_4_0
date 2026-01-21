/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.eks;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.eks.EKSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSAutomaticUpdateManager_Factory
implements Factory<EKSAutomaticUpdateManager> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<KubernetesClient> kubeClientProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;

    public EKSAutomaticUpdateManager_Factory(Provider<ConfigDao> configDaoProvider, Provider<KubernetesClient> kubeClientProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        this.configDaoProvider = configDaoProvider;
        this.kubeClientProvider = kubeClientProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
    }

    public EKSAutomaticUpdateManager get() {
        return EKSAutomaticUpdateManager_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (KubernetesClient)this.kubeClientProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get());
    }

    public static EKSAutomaticUpdateManager_Factory create(Provider<ConfigDao> configDaoProvider, Provider<KubernetesClient> kubeClientProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        return new EKSAutomaticUpdateManager_Factory(configDaoProvider, kubeClientProvider, builtinSolutionsManagerProvider);
    }

    public static EKSAutomaticUpdateManager newInstance(ConfigDao configDao, KubernetesClient kubeClient, BuiltinSolutionsManager builtinSolutionsManager) {
        return new EKSAutomaticUpdateManager(configDao, kubeClient, builtinSolutionsManager);
    }
}

