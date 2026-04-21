package com.example.pagingai.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.ListenableFuturePagingSource;
import androidx.paging.PagingSource;
import androidx.paging.PagingState;
import com.example.pagingai.api.GithubService;
import com.example.pagingai.api.RepoSearchResponse;
import com.example.pagingai.model.Repo;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GithubPagingSource extends ListenableFuturePagingSource<Integer, Repo> {

    private final GithubService service;
    private final String query;

    public GithubPagingSource(GithubService service, String query) {
        this.service = service;
        this.query = query;
    }

    @Nullable
    @Override
    public Integer getRefreshKey(@NonNull PagingState<Integer, Repo> state) {
        Integer anchorPosition = state.getAnchorPosition();
        if (anchorPosition == null) {
            return null;
        }
        PagingSource.LoadResult.Page<Integer, Repo> anchorPage = state.closestPageToPosition(anchorPosition);
        if (anchorPage == null) {
            return null;
        }
        if (anchorPage.getPrevKey() != null) {
            return anchorPage.getPrevKey() + 1;
        } else if (anchorPage.getNextKey() != null) {
            return anchorPage.getNextKey() - 1;
        }
        return null;
    }

    @NonNull
    @Override
    public ListenableFuture<PagingSource.LoadResult<Integer, Repo>> loadFuture(@NonNull PagingSource.LoadParams<Integer> params) {
        SettableFuture<PagingSource.LoadResult<Integer, Repo>> future = SettableFuture.create();
        
        int pageIndex = params.getKey() != null ? params.getKey() : 1;
        
        service.searchRepos(query, pageIndex, params.getLoadSize()).enqueue(new Callback<>() {
            @Override
            public void onResponse(@NonNull Call<RepoSearchResponse> call, @NonNull Response<RepoSearchResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<Repo> repos = response.body().items;
                    Integer nextKey = (repos == null || repos.isEmpty()) ? null : pageIndex + 1;
                    Integer prevKey = pageIndex == 1 ? null : pageIndex - 1;
                    future.set(new PagingSource.LoadResult.Page<>(repos, prevKey, nextKey));
                } else {
                    future.set(new PagingSource.LoadResult.Error<>(new Exception("API Error: " + response.code())));
                }
            }

            @Override
            public void onFailure(@NonNull Call<RepoSearchResponse> call, @NonNull Throwable t) {
                future.set(new PagingSource.LoadResult.Error<>(t));
            }
        });
        
        return future;
    }
}
