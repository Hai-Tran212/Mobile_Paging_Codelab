package com.example.pagingai.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.example.pagingai.data.GithubRepository;

public class GithubViewModelFactory implements ViewModelProvider.Factory {
    private final GithubRepository repository;

    public GithubViewModelFactory(GithubRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(GithubViewModel.class)) {
            return (T) new GithubViewModel(repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
