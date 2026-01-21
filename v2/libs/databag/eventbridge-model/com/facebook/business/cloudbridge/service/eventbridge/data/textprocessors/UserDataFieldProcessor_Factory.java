/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserDataFieldProcessor_Factory
implements Factory<UserDataFieldProcessor> {
    private final Provider<TextHasher> textHasherProvider;

    public UserDataFieldProcessor_Factory(Provider<TextHasher> textHasherProvider) {
        this.textHasherProvider = textHasherProvider;
    }

    public UserDataFieldProcessor get() {
        return UserDataFieldProcessor_Factory.newInstance((TextHasher)this.textHasherProvider.get());
    }

    public static UserDataFieldProcessor_Factory create(Provider<TextHasher> textHasherProvider) {
        return new UserDataFieldProcessor_Factory(textHasherProvider);
    }

    public static UserDataFieldProcessor newInstance(TextHasher textHasher) {
        return new UserDataFieldProcessor(textHasher);
    }
}

