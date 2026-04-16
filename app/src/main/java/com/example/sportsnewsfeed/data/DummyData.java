package com.example.sportsnewsfeed.data;

import com.example.sportsnewsfeed.R;
import com.example.sportsnewsfeed.model.NewsItem;
import java.util.ArrayList;
import java.util.List;

public class DummyData {
    public static List<NewsItem> getNews() {
        List<NewsItem> list = new ArrayList<>();
        list.add(new NewsItem(1, "Champions League Final", "Real Madrid wins again in a thrilling final against Dortmund.", "Football", android.R.drawable.ic_menu_gallery, true));
        list.add(new NewsItem(2, "NBA Playoffs Update", "The Celtics take a commanding lead in the series.", "Basketball", android.R.drawable.ic_menu_gallery, true));
        list.add(new NewsItem(3, "T20 World Cup Begins", "The highly anticipated cricket tournament kicks off today.", "Cricket", android.R.drawable.ic_menu_gallery, true));
        list.add(new NewsItem(4, "Transfer News: Mbappe to Madrid", "Kylian Mbappe has finally signed his contract with Real Madrid.", "Football", android.R.drawable.ic_menu_gallery, false));
        list.add(new NewsItem(5, "Lakers Searching for New Coach", "Following a disappointing season, the Lakers are on the hunt.", "Basketball", android.R.drawable.ic_menu_gallery, false));
        list.add(new NewsItem(6, "Kohli's Masterclass", "Virat Kohli scores a century in a high-pressure chase.", "Cricket", android.R.drawable.ic_menu_gallery, false));
        list.add(new NewsItem(7, "French Open Highlights", "Alcaraz advances to the semifinals after a five-set marathon.", "Tennis", android.R.drawable.ic_menu_gallery, false));
        list.add(new NewsItem(8, "F1: Verstappen Wins Again", "Max Verstappen continues his dominance in the Canadian GP.", "F1", android.R.drawable.ic_menu_gallery, false));
        return list;
    }
}
