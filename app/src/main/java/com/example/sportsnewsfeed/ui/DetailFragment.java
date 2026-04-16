package com.example.sportsnewsfeed.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.adapter.NewsAdapter;
import com.example.sportsnewsfeed.data.DummyData;
import com.example.sportsnewsfeed.model.NewsItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DetailFragment extends Fragment {

    private NewsItem newsItem;
    private SharedPreferences sharedPreferences;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        if (getArguments() != null) {
            newsItem = (NewsItem) getArguments().getSerializable("news_item");
        }

        ImageView image = view.findViewById(R.id.detail_image);
        TextView title = view.findViewById(R.id.detail_title);
        TextView category = view.findViewById(R.id.detail_category);
        TextView description = view.findViewById(R.id.detail_description);
        Button btnBookmark = view.findViewById(R.id.btn_bookmark);
        RecyclerView rvRelated = view.findViewById(R.id.rv_related_stories);

        sharedPreferences = requireActivity().getSharedPreferences("bookmarks", Context.MODE_PRIVATE);

        if (newsItem != null) {
            image.setImageResource(newsItem.getImageResId());
            title.setText(newsItem.getTitle());
            category.setText(newsItem.getCategory());
            description.setText(newsItem.getDescription());

            updateBookmarkButton(btnBookmark);

            btnBookmark.setOnClickListener(v -> toggleBookmark(btnBookmark));

            // Related Stories: Filter by same category
            List<NewsItem> relatedList = new ArrayList<>();
            for (NewsItem item : DummyData.getNews()) {
                if (item.getCategory().equals(newsItem.getCategory()) && item.getId() != newsItem.getId()) {
                    relatedList.add(item);
                }
            }

            rvRelated.setLayoutManager(new LinearLayoutManager(getContext()));
            rvRelated.setAdapter(new NewsAdapter(relatedList, this::openDetail));
        }

        return view;
    }

    private void toggleBookmark(Button btn) {
        Set<String> bookmarks = new HashSet<>(sharedPreferences.getStringSet("ids", new HashSet<>()));
        String idStr = String.valueOf(newsItem.getId());

        if (bookmarks.contains(idStr)) {
            bookmarks.remove(idStr);
            Toast.makeText(getContext(), "Removed from bookmarks", Toast.LENGTH_SHORT).show();
        } else {
            bookmarks.add(idStr);
            Toast.makeText(getContext(), "Added to bookmarks", Toast.LENGTH_SHORT).show();
        }

        sharedPreferences.edit().putStringSet("ids", bookmarks).apply();
        updateBookmarkButton(btn);
    }

    private void updateBookmarkButton(Button btn) {
        Set<String> bookmarks = sharedPreferences.getStringSet("ids", new HashSet<>());
        if (bookmarks.contains(String.valueOf(newsItem.getId()))) {
            btn.setText("Bookmarked");
        } else {
            btn.setText("Bookmark");
        }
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
