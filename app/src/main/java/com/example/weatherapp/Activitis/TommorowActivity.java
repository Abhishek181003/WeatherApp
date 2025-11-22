package com.example.weatherapp.Activitis;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.weatherapp.Adapters.TommorowAdapter;
import com.example.weatherapp.Domains.TommorowDomain;
import com.example.weatherapp.R;

import java.util.ArrayList;

public class TommorowActivity extends AppCompatActivity {
    private RecyclerView.Adapter adapterTommorow;
    private RecyclerView recyclerView;

    @Override
    public void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tommorow);
        initRecyclerView();
        setVariable();
    }

    private void setVariable() {
        ConstraintLayout backBtn = findViewById(R.id.back_btn);
        backBtn.setOnClickListener(v-> startActivity(new Intent(TommorowActivity.this , MainActivity.class)));
    }

    private void initRecyclerView(){
        ArrayList<TommorowDomain> items = new ArrayList<>();
        items.add(new TommorowDomain("Sat", "storm" , "Storm", 25 , 10));
        items.add(new TommorowDomain("Sun", "cloudy" , "Rainy_Sunny", 24 , 16));
        items.add(new TommorowDomain("Mon", "cloudy_3" , "Cloudy", 29 , 15));
        items.add(new TommorowDomain("Tue", "cloudy_sunny" , "Cloudy_Sunny", 25 , 13));
        items.add(new TommorowDomain("Wed", "sun" , "Sunny", 28 , 11));
        items.add(new TommorowDomain("Thu", "rainy" , "Rainy", 23 , 12));

        recyclerView = findViewById(R.id.view2);
        recyclerView.setLayoutManager(new LinearLayoutManager(this , LinearLayoutManager.VERTICAL , false));

        adapterTommorow = new TommorowAdapter(items);
        recyclerView.setAdapter(adapterTommorow);

    }
}
