package com.example.practice3part1;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerDemoActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_demo);

        RecyclerView recyclerView = findViewById(R.id.productRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<ProductCard> cards = new ArrayList<>();
        cards.add(new ProductCard("Карточка 1", "Изображение + TextView (обязательно по заданию)", R.drawable.bob_geek));
        cards.add(new ProductCard("Карточка 2", "Тот же image resource с другим описанием", R.drawable.bob_geek));
        cards.add(new ProductCard("Карточка 3", "RecyclerView отображает список элементов", R.drawable.bob_geek));
        cards.add(new ProductCard("Карточка 4", "Каждый элемент содержит картинку и текст", R.drawable.bob_geek));

        ProductCardAdapter adapter = new ProductCardAdapter(cards);
        recyclerView.setAdapter(adapter);
    }
}
