/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTEndpointHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserESTEndpointHandler_Factory
implements Factory<BrowserESTEndpointHandler> {
    private final Provider<UserTokenManager> userTokenManagerProvider;

    public BrowserESTEndpointHandler_Factory(Provider<UserTokenManager> userTokenManagerProvider) {
        this.userTokenManagerProvider = userTokenManagerProvider;
    }

    public BrowserESTEndpointHandler get() {
        return BrowserESTEndpointHandler_Factory.newInstance((UserTokenManager)this.userTokenManagerProvider.get());
    }

    public static BrowserESTEndpointHandler_Factory create(Provider<UserTokenManager> userTokenManagerProvider) {
        return new BrowserESTEndpointHandler_Factory(userTokenManagerProvider);
    }

    public static BrowserESTEndpointHandler newInstance(UserTokenManager userTokenManager) {
        return new BrowserESTEndpointHandler(userTokenManager);
    }
}

