package com.example.e_book.dependancyInjection;

import com.example.e_book.repo.repo;
import com.google.firebase.database.FirebaseDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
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
public final class HiltModule_ProvideRepoFactory implements Factory<repo> {
  private final Provider<FirebaseDatabase> firebaseDatabaseProvider;

  public HiltModule_ProvideRepoFactory(Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    this.firebaseDatabaseProvider = firebaseDatabaseProvider;
  }

  @Override
  public repo get() {
    return provideRepo(firebaseDatabaseProvider.get());
  }

  public static HiltModule_ProvideRepoFactory create(
      Provider<FirebaseDatabase> firebaseDatabaseProvider) {
    return new HiltModule_ProvideRepoFactory(firebaseDatabaseProvider);
  }

  public static repo provideRepo(FirebaseDatabase firebaseDatabase) {
    return Preconditions.checkNotNullFromProvides(HiltModule.INSTANCE.provideRepo(firebaseDatabase));
  }
}
