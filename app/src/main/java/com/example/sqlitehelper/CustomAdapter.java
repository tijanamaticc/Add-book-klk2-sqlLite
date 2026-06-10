package com.example.sqlitehelper;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class CustomAdapter extends RecyclerView.Adapter<CustomAdapter.MyViewHolder> {

    private final Context context;
    private final ArrayList<String> book_id, book_title, book_author, book_pages, book_price;

    CustomAdapter(Context context,
                  ArrayList<String> book_id,
                  ArrayList<String> book_title,
                  ArrayList<String> book_author,
                  ArrayList<String> book_pages,
                  ArrayList<String> book_price){
        this.context = context;
        this.book_id = book_id;
        this.book_title = book_title;
        this.book_author = book_author;
        this.book_pages = book_pages;
        this.book_price = book_price;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.row_item, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.idText.setText(book_id.get(position));
        holder.titleText.setText(book_title.get(position));
        holder.authorText.setText(book_author.get(position));
        holder.pagesText.setText(book_pages.get(position));
        holder.priceText.setText(book_price.get(position));
    }

    @Override
    public int getItemCount() {
        return book_id != null ? book_id.size() : 0;
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView idText, titleText, authorText, pagesText, priceText;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            idText = itemView.findViewById(R.id.row_id);
            titleText = itemView.findViewById(R.id.row_title);
            authorText = itemView.findViewById(R.id.row_author);
            pagesText = itemView.findViewById(R.id.row_pages);
            priceText = itemView.findViewById(R.id.row_price);
        }
    }
}
