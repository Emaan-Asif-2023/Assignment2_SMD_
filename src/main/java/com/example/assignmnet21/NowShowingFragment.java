package com.example.assignmnet21;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public class NowShowingFragment extends Fragment {

    RecyclerView rvMovies;
    MovieAdapter adapter;
    ArrayList<Movie> movieList;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_now_showing, container, false);

        rvMovies = view.findViewById(R.id.rvMovies);
        rvMovies.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMovies.setHasFixedSize(true);

        movieList = new ArrayList<>();
        movieList.add(new Movie(R.drawable.inter, "Interstellar", "Sci Fi", "https://www.youtube.com/watch?v=zSWdZVtXT7E&t=2s"));
        movieList.add(new Movie(R.drawable.inception, "Inception", "Action ", "https://www.youtube.com/watch?v=YoHD9XEInc0&t=2s"));
        movieList.add(new Movie(R.drawable.scream, "Scream", "Horror ", "https://www.youtube.com/watch?v=beToTslH17s"));


        adapter = new MovieAdapter(getContext(), movieList, new MovieAdapter.OnMovieClickListener() {
            @Override
            public void onBookClick(Movie movie) {
                SeatSelectionFragment fragment = new SeatSelectionFragment();
                Bundle bundle = new Bundle();
                bundle.putString("movie_name", movie.getName());
                bundle.putString("trailer_url", movie.getTrailerUrl());
                bundle.putString("movie_type", "Now Showing");
                fragment.setArguments(bundle);

                getActivity().getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment)
                        .addToBackStack(null)
                        .commit();
            }
        });

        rvMovies.setAdapter(adapter);

        return view;
    }
}