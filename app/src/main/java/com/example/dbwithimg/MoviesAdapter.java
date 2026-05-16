package com.example.dbwithimg;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class MoviesAdapter extends ArrayAdapter<Movies> {

    private LayoutInflater inflater;
    private int layout;
    private List<Movies> movies;

    public MoviesAdapter (Context context, int resource, List<Movies> movies) {
        super(context, resource, movies);
        this.movies = movies;
        this.layout = resource;
        this.inflater = LayoutInflater.from(context);
    }

    public View getView(int position, View convertView, ViewGroup parent) {
        View view = inflater.inflate(this.layout, parent, false);

        ImageView movieView = view.findViewById(R.id.film);
        TextView nameView = view.findViewById(R.id.name);
        TextView ratingView = view.findViewById(R.id.rating);
        TextView censorView = view.findViewById(R.id.censor);
        TextView descriptionView = view.findViewById(R.id.description);

        Movies movie = movies.get(position);

        movieView.setImageResource(movie.getImgResource());
        nameView.setText(movie.getName());
        ratingView.setText(String.valueOf(movie.getRating()));
        censorView.setText(String.valueOf(movie.getCensor()));
        descriptionView.setText(movie.getDescription());

        return view;
    }
}

