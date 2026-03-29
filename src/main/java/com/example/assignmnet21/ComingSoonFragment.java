package com.example.assignmnet21;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public class ComingSoonFragment extends Fragment {

    RecyclerView recView;
    MovieAdapter adapter;
    ArrayList<Movie> movieList;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_coming_soon, container, false);

        recView = view.findViewById(R.id.rvMovies);
        recView.setLayoutManager(new LinearLayoutManager(getContext()));
        recView.setHasFixedSize(true);

        movieList = new ArrayList<>();
        movieList.add(new Movie(R.drawable.avatar1, "Avatar", "Action ", "https://www.youtube.com/watch?v=nb_fFj_0rq8"));
        movieList.add(new Movie(R.drawable.joker1, "Joker", "Thriller", "https://www.youtube.com/watch?v=zAGVQLHvwOY"));
        movieList.add(new Movie(R.drawable.dune_background, "Dune", "Sci-Fi", "https://www.youtube.com/watch?v=n9xhJrPXop4"));


        adapter = new MovieAdapter(getContext(), movieList, new MovieAdapter.OnMovieClickListener() {
            @Override
            public void onBookClick(Movie movie) {
                SeatSelectionFragment fragment = new SeatSelectionFragment();
                Bundle bundle = new Bundle();
                bundle.putString("movie_name", movie.getName());
                bundle.putString("trailer_url", movie.getTrailerUrl());
                bundle.putString("movie_type", "Coming Soon");
                fragment.setArguments(bundle);

                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        recView.setAdapter(adapter);

        return view;
    }
}