/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TextHasher_Factory
implements Factory<TextHasher> {
    public TextHasher get() {
        return TextHasher_Factory.newInstance();
    }

    public static TextHasher_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TextHasher newInstance() {
        return new TextHasher();
    }

    private static final class InstanceHolder {
        private static final TextHasher_Factory INSTANCE = new TextHasher_Factory();

        private InstanceHolder() {
        }
    }
}

