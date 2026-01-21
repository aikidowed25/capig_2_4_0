/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.client.handler;

import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.hub.web.client.handler.ClientTokenHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ClientTokenHandler_Factory
implements Factory<ClientTokenHandler> {
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;

    public ClientTokenHandler_Factory(Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
    }

    public ClientTokenHandler get() {
        return ClientTokenHandler_Factory.newInstance((HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get());
    }

    public static ClientTokenHandler_Factory create(Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        return new ClientTokenHandler_Factory(headlessClientManagementServiceProvider);
    }

    public static ClientTokenHandler newInstance(HeadlessClientManagementService headlessClientManagementService) {
        return new ClientTokenHandler(headlessClientManagementService);
    }
}

