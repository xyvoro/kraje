package com.example.kraje;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView countryRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Znajdź RecyclerView w layoucie
        countryRecyclerView = findViewById(R.id.countryRecyclerView);

        // 2. Przygotuj źródło danych
        List<Country> countries = new ArrayList<>();
        countries.add(new Country("Polska"));
        countries.add(new Country("Francja"));
        countries.add(new Country("Portualia"));
        countries.add(new Country("Czechy"));
        countries.add(new Country("Szwecja"));
        countries.add(new Country("Chorwacja"));
        countries.add(new Country("Cypr"));
        countries.add(new Country("Estonia"));
        countries.add(new Country("Rosja"));
        countries.add(new Country("Niemcy"));


        // 3. Stwórz Adapter i przekaż mu dane
        CountryAdapter adapter = new CountryAdapter(countries);

        // 4. Ustaw Adapter i LayoutManager dla RecyclerView
        countryRecyclerView.setAdapter(adapter);
        countryRecyclerView.setLayoutManager(new LinearLayoutManager(this));
    }
}