package com.example.assignmnet21;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.io.InputStream;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    Context context;
    List<MyBooking> bookingList;
    DatabaseReference databaseRef;

    public BookingAdapter(Context context, List<MyBooking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
        this.databaseRef = FirebaseDatabase.getInstance().getReference("bookings");
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        MyBooking booking = bookingList.get(position);

        holder.tvMovieName.setText(booking.getMovieName());
        holder.tvTickets.setText(booking.getTickets() + " Tickets");

        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy, HH:mm", Locale.getDefault());
        String date = sdf.format(new Date(booking.getTimestamp()));
        holder.tvDate.setText(date);


        loadImageFromUrl(booking.getPoster(), holder.imgPoster);

        holder.btnCancel.setOnClickListener(v -> {

            int currentPosition = holder.getAdapterPosition();
            if (currentPosition == RecyclerView.NO_POSITION) return;

            MyBooking currentBooking = bookingList.get(currentPosition);

            new AlertDialog.Builder(context)
                    .setTitle("Cancel Booking")
                    .setMessage("Are you sure you want to cancel this booking?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        long currentTime = System.currentTimeMillis();

                        if (currentBooking.getTimestamp() > currentTime) {

                            databaseRef.child(currentBooking.getId()).removeValue();

                            bookingList.remove(currentPosition);
                            notifyItemRemoved(currentPosition);

                            Toast.makeText(context, "Booking Cancelled Successfully", Toast.LENGTH_SHORT).show();

                        } else {
                            Toast.makeText(context, "Cannot cancel past bookings", Toast.LENGTH_SHORT).show();
                        }

                    })
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    private void loadImageFromUrl(String urlString, ImageView imageView) {

        new Thread(() -> {
            try {
                URL url = new URL(urlString);
                InputStream inputStream = url.openStream();
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);

                ((android.app.Activity) context).runOnUiThread(() -> {
                    imageView.setImageBitmap(bitmap);
                });

            } catch (Exception e) {
                e.printStackTrace();

                ((android.app.Activity) context).runOnUiThread(() ->
                        imageView.setImageResource(R.drawable.ic_launcher_background)
                );
            }
        }).start();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgPoster, btnCancel;
        TextView tvMovieName, tvDate, tvTickets;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPoster = itemView.findViewById(R.id.imgPoster);
            btnCancel = itemView.findViewById(R.id.btnCancel);
            tvMovieName = itemView.findViewById(R.id.tvMovieName);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvTickets = itemView.findViewById(R.id.tvTickets);
        }
    }
}