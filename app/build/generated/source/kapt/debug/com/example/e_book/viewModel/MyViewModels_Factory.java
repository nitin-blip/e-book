package com.example.e_book.viewModel;

import com.example.e_book.repo.repo;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class MyViewModels_Factory implements Factory<MyViewModels> {
  private final Provider<repo> repoProvider;

  public MyViewModels_Factory(Provider<repo> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public MyViewModels get() {
    return newInstance(repoProvider.get());
  }

  public static MyViewModels_Factory create(Provider<repo> repoProvider) {
    return new MyViewModels_Factory(repoProvider);
  }

  public static MyViewModels newInstance(repo repo) {
    return new MyViewModels(repo);
  }
}
