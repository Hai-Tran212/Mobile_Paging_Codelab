package com.example.pagingai.api;

import com.example.pagingai.model.Repo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class RepoSearchResponse {
    @SerializedName("total_count")
    public int total = 0;
    @SerializedName("items")
    public List<Repo> items;
}
