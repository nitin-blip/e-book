package com.example.e_book.dependancyInjection;

import com.google.firebase.database.FirebaseDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class HiltModule_ProvideFirebaseRealtimeDatabaseFactory implements Factory<FirebaseDatabase> {
  @Override
  public FirebaseDatabase get() {
    return provideFirebaseRealtimeDatabase();
  }

  public static HiltModule_ProvideFirebaseRealtimeDatabaseFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FirebaseDatabase provideFirebaseRealtimeDatabase() {
    return Preconditions.checkNotNullFromProvides(HiltModule.INSTANCE.provideFirebaseRealtimeDatabase());
  }

  private static final class InstanceHolder {
    static final HiltModule_ProvideFirebaseRealtimeDatabaseFactory INSTANCE = new HiltModule_ProvideFirebaseRealtimeDatabaseFactory();
  }
}
