package com.example.sportsnewsfeed.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.adapter.FeaturedAdapter;
import com.example.sportsnewsfeed.adapter.NewsAdapter;
import com.example.sportsnewsfeed.data.DummyData;
import com.example.sportsnewsfeed.model.NewsItem;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView rvFeatured, rvLatestNews;
    private NewsAdapter newsAdapter;
    private FeaturedAdapter featuredAdapter;
    private List<NewsItem> allNews;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        rvFeatured = view.findViewById(R.id.rv_featured);
        rvLatestNews = view.findViewById(R.id.rv_latest_news);
        SearchView searchView = view.findViewById(R.id.search_view);
        Button btnBookmarks = view.findViewById(R.id.btn_bookmarks);

        allNews = DummyData.getNews();
        List<NewsItem> featuredNews = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (item.isFeatured()) featuredNews.add(item);
        }

        featuredAdapter = new FeaturedAdapter(featuredNews, this::openDetail);
        rvFeatured.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatured.setAdapter(featuredAdapter);

        newsAdapter = new NewsAdapter(allNews, this::openDetail);
        rvLatestNews.setLayoutManager(new LinearLayoutManager(getContext()));
        rvLatestNews.setAdapter(newsAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return false;
            }
        });

        btnBookmarks.setOnClickListener(v -> {
            getParentFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new BookmarksFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

    private void filter(String text) {
        List<NewsItem> filteredList = new ArrayList<>();
        for (NewsItem item : allNews) {
            if (item.getCategory().toLowerCase().contains(text.toLowerCase()) ||
                item.getTitle().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        newsAdapter.updateList(filteredList);
    }

    private void openDetail(NewsItem item) {
        DetailFragment detailFragment = new DetailFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("news_item", item);
        detailFragment.setArguments(bundle);

        getParentFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .addToBackStack(null)
                .commit();
    }
}
