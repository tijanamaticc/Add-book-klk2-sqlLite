package com.example.sqlitehelper;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView   ;
    FloatingActionButton add_button;
    MyDatabaseHelper myDB;

    ArrayList<String> book_id, book_title, book_author, book_pages, book_price;

    CustomAdapter customAdapter ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView=findViewById(R.id.recyclerView);
        add_button=findViewById(R.id.add_button);
        add_button.setOnClickListener(v -> {;
            startActivity(new android.content.Intent(MainActivity.this, AddActivity.class));
        });

        myDB = new MyDatabaseHelper(MainActivity.this);
        book_id = new ArrayList<>();
        book_title = new ArrayList<>();
        book_author = new ArrayList<>();
        book_pages = new ArrayList<>();
        book_price = new ArrayList<>();

        displayData();

        customAdapter = new CustomAdapter(MainActivity.this, book_id, book_title, book_author, book_pages, book_price);
        recyclerView.setAdapter(customAdapter);
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(MainActivity.this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Osvežavanje podataka svaki put kad se korisnik vrati na MainActivity
        book_id.clear();
        book_title.clear();
        book_author.clear();
        book_pages.clear();
        book_price.clear();
        displayData();
        customAdapter.notifyDataSetChanged(); // Obavešta adapter da su podaci promenjeni
    }

    void displayData(){
        android.database.Cursor cursor = myDB.readAllData();
        if(cursor.getCount() == 0){
            Toast.makeText(this, "No data.", Toast.LENGTH_SHORT).show();
        }else{
            while (cursor.moveToNext()){
                book_id.add(cursor.getString(0));
                book_title.add(cursor.getString(1));
                book_author.add(cursor.getString(2));
                book_pages.add(cursor.getString(3));
                book_price.add(cursor.getString(4));
            }
        }
    }
}