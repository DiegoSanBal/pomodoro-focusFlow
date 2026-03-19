package com.focusflow.app.data.local.datastore;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class TimerDataStore_Factory implements Factory<TimerDataStore> {
  private final Provider<Context> contextProvider;

  public TimerDataStore_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public TimerDataStore get() {
    return newInstance(contextProvider.get());
  }

  public static TimerDataStore_Factory create(Provider<Context> contextProvider) {
    return new TimerDataStore_Factory(contextProvider);
  }

  public static TimerDataStore newInstance(Context context) {
    return new TimerDataStore(context);
  }
}
