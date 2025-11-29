package com.arman.musicplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class GhazalActivity extends AppCompatActivity {


    ImageSlider imageSlider_ghazal;
    MediaPlayer mediaPlayer = null;
    int currentPlayingPosition = -1;
    MyAdapter myAdapter;
    ListView list_item;
    boolean isPreparing = false;
    protected static ArrayList<HashMap<String,String>> Received_ghazalList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ghazal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // ডেটা লোড হয়েছে কিনা, এখানে চেক করুন
        if (Received_ghazalList == null || Received_ghazalList.isEmpty()) {

            Toast.makeText(this, "ডData not loaded! Item count: " + (Received_ghazalList != null ? Received_ghazalList.size() : 0), Toast.LENGTH_LONG).show();
        } else {

            Toast.makeText(this, "Data loaded! Item count: " + (Received_ghazalList != null ? Received_ghazalList.size() : 0), Toast.LENGTH_LONG).show();
        }


     //✅Ghazal XML All Wedgets Identity in Android Studio in Java Programme Start
         imageSlider_ghazal = findViewById(R.id.imageslider_ghazal);
         list_item = findViewById(R.id.list_item);
     //✅Ghazal XML All Wedgets Identity in Android Studio in Java Programme End

        //✅MyAdapter class object create Start
         myAdapter = new MyAdapter();
        list_item.setAdapter(myAdapter);
        //✅MyAdapter class object create End

    // ==================================<<<<<<<<<<<=============>>>>>>>>>>>>>>>>>>>>>=================================================

     //✅ImageSlider setimage Ghazal_Item_.xml check All Data Null or isEmpty if Statment in Android Studio Start
        if (Received_ghazalList != null && !Received_ghazalList.isEmpty()){

            ArrayList<SlideModel> imagelist = new ArrayList<>();

            for ( HashMap<String,String> image_Set : Received_ghazalList){ // for each loop start

                String ghazal_image = image_Set.get("ghazal_image");
                String title = image_Set.get("title");

                if (ghazal_image != null && !ghazal_image.isEmpty()){

                    if (title != null && title.length()>40){

                        title = title.substring(0, 35)+"...";

                    }

                    imagelist.add(new SlideModel(ghazal_image, title, ScaleTypes.CENTER_CROP));



                } else {

                    imagelist.add(new SlideModel(R.drawable.image_placeholder,title,ScaleTypes.CENTER_CROP));


                } // check ghazal_image_url if Statment Android Studio


            } //✅for each loop end

            imageSlider_ghazal.setImageList(imagelist);


        } // if statment end

   //✅ImageSlider setimage Ghazal_Item_.xml check All Data Null or isEmpty if Statment in Android Studio End

  //=========================================<<<<<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>>=============================================================
   //=========================================<<<<<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>>=============================================================
    //=========================================<<<<<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>>=============================================================



//=========================================<<<<<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>>=============================================================
        //=========================================<<<<<<<<<<<<<<<<<<======>>>>>>>>>>>>>>>>=============================================================


    } // onCreate main Method end android Studio

  //==============================_______________----------------------------------------------===========================================

    // ... GhazalActivity.java এর ভেতরের MyAdapter ক্লাস
// ... (আপনার MyAdapter ক্লাস এখানে শেষ হয়েছে)

    @Override
    protected void onPause() {
        super.onPause();
        // যখন Activity ব্যাকগ্রাউন্ডে যায়, তখন গানটি পজ করে দিন
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            // UI আপডেট করার প্রয়োজন হলে এখানে notifyDataSetChanged() কল করতে পারেন,
            // তবে সাধারণত onPause এ UI আপডেট হয় না।
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // যখন Activity সম্পূর্ণরূপে বন্ধ হয়, তখন প্লেয়ারটিকে রিলিজ করে দিন
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
            currentPlayingPosition = -1;
        }
    }


//=============================================================================================================================================
    // ✅ MyAdapter Class Start in here______________________________

    protected class MyAdapter extends BaseAdapter{

        @Override
        public int getCount() {
            return Received_ghazalList.size();
        }

        @Override
        public Object getItem(int i) {
            return null;
        }

        @Override
        public long getItemId(int i) {
            return 0;
        }

        @SuppressLint("ResourceType")
        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {

            LayoutInflater layoutInflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
           View myview = layoutInflater.inflate(R.layout.list_ghazal_items,viewGroup,false);


            ImageView image_cover = myview.findViewById(R.id.image_cover);
            ImageView image_play = myview.findViewById(R.id.image_play);
            TextView txt_title = myview.findViewById(R.id.txt_title);
            TextView txt_duration = myview.findViewById(R.id.txt_duration);
            ProgressBar progressBar = myview.findViewById(R.id.progress_loading);

            //✅ txt_title set title Start
            String title = Received_ghazalList.get(i).get("title");
            String duration = Received_ghazalList.get(i).get("duration");
            txt_title.setText(title);
            txt_duration.setText(duration);
            //✅ txt_title set title End


           //✅ghazal_image set Glide imageLoader Library Start
              String ghazal_image = Received_ghazalList.get(i).get("ghazal_image");
              if (ghazal_image != null && !ghazal_image.isEmpty()){

                  Glide.with(getApplicationContext())
                          .load(ghazal_image)
                          .placeholder(R.drawable.image_placeholder)
                          .centerCrop()
                          .into(image_cover);

              } else {

                  Toast.makeText(getApplicationContext(),"Image Loading Failed",Toast.LENGTH_SHORT).show();

              }

          //✅ghazal_image set Glide imageLoader Library End

 //=============================_________________________======================================================

            // ✅ CORE FIX: Handle View Recycling and Global State
            if (i == currentPlayingPosition) {
                if (isPreparing) {
                    // 1. Loading State (Preparing)
                    image_play.setVisibility(View.GONE);
                    progressBar.setVisibility(View.VISIBLE);
                } else if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    // 2. Playing State
                    image_play.setVisibility(View.VISIBLE);
                    progressBar.setVisibility(View.GONE);
                    image_play.setImageResource(R.drawable.pause_music);
                    image_play.setTag("playing");
                } else {
                    // 3. Paused State
                    image_play.setVisibility(View.VISIBLE);
                    progressBar.setVisibility(View.GONE);
                    image_play.setImageResource(R.drawable.play_music);
                    image_play.setTag("pause");
                }
            } else {
                // 4. Default State (All other items)
                progressBar.setVisibility(View.GONE);
                image_play.setVisibility(View.VISIBLE);
                image_play.setImageResource(R.drawable.play_music);
                image_play.setTag("pause");
            }

            // =======================================================
            // ✅ OnClickListener (Playback Logic)
            // =======================================================

//===============================_______________________________========================================


            //✅ image_play on Click Start



            image_play.setOnClickListener(view1 -> {

                String ghazalLink = Received_ghazalList.get(i).get("ghazal_link");

                if (ghazalLink == null || ghazalLink.isEmpty()) {
                    Toast.makeText(view1.getContext(), "The link to this ghazal could not be found", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 1. Pause Logic: Same song is playing -> PAUSE
                if (currentPlayingPosition == i && mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    isPreparing = false;
                    myAdapter.notifyDataSetChanged();

                    // 2. Resume Logic: Same song is paused -> RESUME
                } else if (currentPlayingPosition == i && mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                    isPreparing = false;
                    myAdapter.notifyDataSetChanged();

                    // 3. Play New Track Logic: Switch to a different song or first play
                } else {

                    // A. Release the currently playing player (if any)
                    if (mediaPlayer != null) {
                        mediaPlayer.stop();
                        mediaPlayer.release();
                        mediaPlayer = null;
                    }

                    // B. Initialize new player and set global states
                    mediaPlayer = new MediaPlayer();
                    currentPlayingPosition = i;
                    isPreparing = true;
                    // Start loading animation immediately
                    myAdapter.notifyDataSetChanged();

                    try {
                        mediaPlayer.setAudioStreamType(AudioManager.STREAM_MUSIC);
                        mediaPlayer.setDataSource(ghazalLink);
                        mediaPlayer.prepareAsync(); // Non-blocking preparation

                        Toast.makeText(view1.getContext(), "Loading ghazals...", Toast.LENGTH_SHORT).show();

                    } catch (IOException e) {
                      //  e.printStackTrace();
                        Toast.makeText(view1.getContext(), "Error Message : "+e, Toast.LENGTH_LONG).show();

                        // C. On failure, reset states and UI
                        if (mediaPlayer != null) {
                            mediaPlayer.release();
                            mediaPlayer = null;
                        }
                        currentPlayingPosition = -1;
                        isPreparing = false;
                        myAdapter.notifyDataSetChanged();
                        return;
                    }

                    // D. OnPrepared Listener (Fires when loading is complete)
                    mediaPlayer.setOnPreparedListener(mp -> {
                        mp.start();
                        isPreparing = false; // Loading finished, playing now
                        myAdapter.notifyDataSetChanged(); // UI update (Play -> Pause)
                    });

                    // E. OnCompletion Listener (Fires when song ends)
                    mediaPlayer.setOnCompletionListener(mp -> {
                        mp.release();
                        mediaPlayer = null;
                        currentPlayingPosition = -1;
                        isPreparing = false; // Reset status
                        myAdapter.notifyDataSetChanged(); // UI update (Pause -> Play)
                    });
                }
            });


            //✅ image_play on Click End






            return myview;
        }
    }

 // ✅ MyAdapter Class End in here______________________________





} // Ghazal Activity calss End in Android Studio in java programme