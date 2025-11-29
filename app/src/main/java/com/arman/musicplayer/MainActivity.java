package com.arman.musicplayer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    GridView gridView;
    ImageSlider imageslider;


    ArrayList<HashMap<String,String>> albumList = new ArrayList<>(); // gridview items
    HashMap<String,String> albumMap;// gridview items
    ArrayList<HashMap<String,String>> ghazalList = new ArrayList<>(); // GhazalActivity class Listview items
    HashMap<String,String> ghazalMap;// GhazalActivity class Listview items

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

        gridView = findViewById(R.id.gridview);
        imageslider = findViewById(R.id.imageslider);


        // ✅ Image Slider setup
        ArrayList<SlideModel> imagelist = new ArrayList<>();
        imagelist.add(new SlideModel("https://cdn.wallpapersafari.com/0/24/K2PjvO.jpg","Islamic Ghazal", ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://img.freepik.com/premium-photo/islamic-background-with-colorful-lantern-light-ramadan-background-eid-background_514619-2038.jpg","Islamic Ghazal", ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://getwallpapers.com/wallpaper/full/5/b/6/1117238-cool-islamic-wallpapers-hd-2018-1920x1080.jpg","Islamic Ghazal", ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://static.vecteezy.com/system/resources/thumbnails/040/993/837/small/ai-generated-ramadan-lamp-and-dates-still-life-photo.jpg","Islamic Ghazal", ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRbtG4KkvjsU1oZMuk0Z6Oqgi_eI9hScvpsmA&s.jpg","Islamic Ghazal",ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://cdn.marmot-cloud.com/worldfirst/sites/15/2024/12/eid-moon-scaled-1.jpg","Islamic Ghazal",ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://i.pinimg.com/564x/41/12/7f/41127f9f394016b5289c9752843620f8.jpg","Islamic Ghazal",ScaleTypes.CENTER_CROP));
        imagelist.add(new SlideModel("https://photos.hamariweb.com/photos/Islamic-and-Religious-Ramzaan-Mubarak-To-All-Muslims-Around-The-World-17069.jpg","Islamic Ghazal",ScaleTypes.CENTER_CROP));
        imageslider.setImageList(imagelist);

        //✅ imageSlider Photo onClick in Android Studio in Java Programme

        imageslider.setItemClickListener(new ItemClickListener() {
            @Override
            public void onItemSelected(int possition) {
                if (possition == 0){
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 1){
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 2) {
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 3){
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 4) {
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 5) {
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 6) {
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
                } else if (possition == 7) {
                    Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();

                } else Toast.makeText(MainActivity.this,"Islamic Ghazal "+possition,Toast.LENGTH_SHORT).show();
            }
            @Override
            public void doubleClick(int i) {}

        }); // ImageSlider setOnClickListener end

        // ✅ Load all data
          LoadDataAlbum();

        // ✅ Set adapter
        MyAdapter myAdapter = new MyAdapter();
        gridView.setAdapter(myAdapter);
    }

    @Override
    protected void onPause() {
        super.onPause();
        imageslider.stopSliding();
    }

    // ✅ Adapter class
    protected class MyAdapter extends BaseAdapter {


        @Override
        public int getCount() {
            return albumList.size();
        }

        @Override
        public Object getItem(int i) {
            return albumList.get(i);
        }

        @Override
        public long getItemId(int i) {
            return i;
        }

        @Override
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater inflater = (LayoutInflater) getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            View myView = inflater.inflate(R.layout.grid_album_items, viewGroup, false);

            //  All Grid Wedgets Item  Item Start
            ImageView image_view = myView.findViewById(R.id.image_view); // music_item Wedgets
            TextView text_view = myView.findViewById(R.id.text_view); // music_item Wedgets
            CardView cardView = myView.findViewById(R.id.cardView); // music_item Wedgets
            //  All Grid Wedgets Item  Item End

            //  All Grid Item For Album show in Image and Name Item Start
            HashMap<String,String> hashMap_album_item = albumList.get(i);
            String name = hashMap_album_item.get("name");
            String album_image = hashMap_album_item.get("album_image");
            String album_type = hashMap_album_item.get("album_type");
            //  All Grid Item For Album show in Image and Name Item End



           //✅ Grid Item Image Set in online imageView  setImageView with in useing Glide ImageLoader Library in Android Studio Start

            Glide.with(getApplicationContext())
                    .load(album_image)
                    .placeholder(R.drawable.image_placeholder)
                    .centerCrop()
                    .error(R.drawable.image_placeholder)
                    .into(image_view);
                   text_view.setText(name);
        //✅ Grid Item Image Set in online imageView  setImageView with in useing Glide ImageLoader Library in Android Studio End




           // ✅CardView OnClick in Android Studio in Java Programme
           cardView.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View view) {

                  if (album_type.contains("A")){
                      // Mizanur Rahman Azhari Ghazal All List


                      GhazalActivity.Received_ghazalList = Mizanur_Rahman_LoadGhazalList();
                      startActivity(new Intent(MainActivity.this,GhazalActivity.class));

                    } else if (album_type.contains("B")) {
                      // Sayed Ahmad Ghazal All List


                      GhazalActivity.Received_ghazalList = Sayed_Ahmad_LoadGhazalList();
                      startActivity(new Intent(MainActivity.this,GhazalActivity.class));


                    } else if (album_type.contains("C")) {
                      //Abu Rayhan Ghazal All List

                     GhazalActivity.Received_ghazalList = Abu_Rayhan_LoadGhazalList();
                     startActivity(new Intent(MainActivity.this,GhazalActivity.class));

                    } else if (album_type.contains("D")) {
                      //Naimul Haque Shihoron Ghazal All List

                      GhazalActivity.Received_ghazalList = Naimul_Haque_Shihoron_LoadGhazalList();
                    startActivity(new Intent(MainActivity.this,GhazalActivity.class));


                    } else if (album_type.contains("E")) {
                      //Muhib Khan Ghazal All List


                      GhazalActivity.Received_ghazalList = Muhib_Khan_LoadGhazalList();

                      startActivity(new Intent(MainActivity.this,GhazalActivity.class));


                    } else if (album_type.contains("F")) {
                      //Noman Raiyan Ghazal All List


                      GhazalActivity.Received_ghazalList = Noman_Raiyan_LoadGhazalList();

                      startActivity(new Intent(MainActivity.this,GhazalActivity.class));


                    }


               }
           }); // CardView onClick end



            return myView;
        }
    } // MyAdapter class end Android Studio

    //============================================<<<<<<<<<<<<<<=================>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>============================================
    // LoadData Album for albumList

   void LoadDataAlbum(){
   //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

        // First Album Mizanur Rahman Azhari Start_________________________________
        albumMap = new HashMap<>();
        albumMap.put("name","Mizanur Rahman Azhari");
        albumMap.put("album_image","https://m.media-amazon.com/images/I/41wm2Ym6+6L._UXNaN_FMjpg_QL85_.jpg");
        albumMap.put("album_type","A");
        albumList.add(albumMap);
        // First Album Mizanur Rahman Azhari End________________________________

    //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

      // Secound Album Sayed Ahmad Start_________________________________________
        albumMap = new HashMap<>();
        albumMap.put("name","Sayed Ahmad");
        albumMap.put("album_image","https://i1.sndcdn.com/artworks-VUkeFQGw3b8VvX1I-JayBkg-t500x500.jpg");
        albumMap.put("album_type","B");
        albumList.add(albumMap);
       // Secound Album Sayed Ahmad End___________________________________________

   //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

        // Third Album Abu Rayhan Start__________________________________________
        albumMap = new HashMap<>();
        albumMap.put("name","Abu Rayhan");
        albumMap.put("album_image","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcS7kXrVwPyf_zDiRidbh4i0KmqvOQ_0W6XTPQ&s.jpg");
       albumMap.put("album_type","C");
        albumList.add(albumMap);
        // Third Album Abu Rayhan End________________________________________

  //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

        // Fourth Album Naimul Haque Shihoron Start __________________________________
       albumMap = new HashMap<>();
       albumMap.put("name","Naimul Haque Shihoron");
       albumMap.put("album_image","https://i.ytimg.com/vi/LZECLzLfSYY/hq720.jpg");
       albumMap.put("album_type","D");
       albumList.add(albumMap);
       // Fourth Album Naimul Haque Shihoron End ____________________________________

 //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

       // Fifth Album Muhib Khan Start __________________________________
       albumMap = new HashMap<>();
       albumMap.put("name","Muhib Khan");
       albumMap.put("album_image","https://i1.sndcdn.com/artworks-PO2gUydB4oIwkCX9-Mt1UPw-t500x500.jpg");
       albumMap.put("album_type","E");
       albumList.add(albumMap);
       // Fifth Album Muhib Khan End ____________________________________

  //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

       // Sixth Album Noman Raiyan Start __________________________________
       albumMap = new HashMap<>();
       albumMap.put("name","Noman Raiyan");
       albumMap.put("album_image","https://cdn-images.dzcdn.net/images/cover/74842938522ffbe7a6337c04155d0c4b/0x1900-000000-80-0-0.jpg");
       albumMap.put("album_type","F");
       albumList.add(albumMap);
       // Sixth Album Noman Raiyan End ____________________________________

       //=====================<<<<<<<<<<<<<<<<++++++++++++++++++>>>>>>>>>>>>>>>>============================================

   } // LoadDataAlbum Method end for MainActivity

 //====================================<<<<<<<<<<<<<<<<<<============>>>>>>>>>>>>>>>>>>==========================================

    // LoadGhazal_Item_All_Down list ______________________________________________________________________________________________

 //=======================================<<<<<<<<<<<<<<<<================>>>>>>>>>>>>>>>>>>>>=======================================

    ArrayList<HashMap<String,String>> Mizanur_Rahman_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
      //  ghazalList.clear();
      // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTq-Sr1TfN6KRBVSHJVOVDDUE9X0MWdLVsq5A&s.jpg");
        ghazalMap.put("title","English islamic song।।  Every night & everyday by Mizanur Rahman azhari");
        ghazalMap.put("ghazal_link","https://dl.dropboxusercontent.com/scl/fi/2cl5yhkiavaf2ojkwh0nc/English-islamic-song-Every-night-everyday-by-Mizanur-Rahman-azhari-128kbit_AAC.m4a?rlkey=jppgc4ca9jx6jo9w9bfhdqst5");
        ghazalMap.put("duration","Duration: 02:35");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end
    //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/23z2YlrCuHQ/maxresdefault.jpg");
        ghazalMap.put("title","Insha Allah with Lyrics ¦¦ Mizanur Rahman Azhari ¦¦ ইংলিশ গজল");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/dowsxhzbrewmyd8632z91/Insha-Allah-with-Lyrics-Mizanur-Rahman-Azhari-128kbit_AAC.m4a?rlkey=d2d9djjs35pwmqh047rlfjay8");
        ghazalMap.put("duration","Duration: 01:38");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end
 //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSqjcaArBMLVDklaWVMgywUg1X37P_yj2I3qw&s.jpg");
        ghazalMap.put("title","YA NOOR YA NOOR ¦¦ ইয়া নুর ইয়া নুর ¦¦ বাংলা অর্থসহ");
        ghazalMap.put("ghazal_link","https://dl.dropboxusercontent.com/scl/fi/inpirme89q5dllgh913w7/YA-NOOR-YA-NOOR-heart-touching-Islamicblossom-128kbit_AAC.m4a?rlkey=d7prolqhkn33fzpiw58xzw2kc");
        ghazalMap.put("duration","Duration: 01:44");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end
 //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/r7fFZmHryQQ/maxresdefault.jpg");
        ghazalMap.put("title","Ekdin-matir-vitore-hobe-ghor-Mizanur-Rahman-Azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/l2og0jyfhy3q3iiqsr22r/Ekdin-matir-vitore-hobe-ghor-Mizanur-Rahman-Azhari.-128kbit_AAC.m4a?rlkey=8mtu980ni177cd6wuk1hhbog5");
        ghazalMap.put("duration","Duration: 02:40");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end
 //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/1joutcAOUts/maxresdefault.jpg");
        ghazalMap.put("title","Tumi-Asmane-Thako-Provu-Mizanur-Rahman-Azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/7ncvzb4ikziu3bwtgthii/Tumi-Asmane-Thako-Provu-Mizanur-Rahman-Azhari-Best-Nasheed-128kbit_AAC-Bangla.m4a?rlkey=95s13e57rrbftsdafc8b7b0ix");
        ghazalMap.put("duration","Duration: 03:34");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/wFRjXyogqbo/maxresdefault.jpg");
        ghazalMap.put("title","Amader-Provu-Ek-Gojol-Azhari-Gojol-Mizanur-Rahman-Azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/lj1dd1ezivlgffixyu5pr/Amader-Provu-Ek-Gojol-Azhari-Gojol-Mizanur-Rahman-Azhari-Gojol-128kbit_AAC.m4a?rlkey=48muwmc99up3usorab9k9w0cj");
        ghazalMap.put("duration","Duration: 03:48");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/fWIKXvGHhYY/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLBpmG14YJOnKI3dHm0W81svo9bt7g.jpg");
        ghazalMap.put("title","Dukher-Adhar-Sheshe-Mizanur-Rahman-Azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/g96qx1azx3mot5berikyg/Dukher-Adhar-Sheshe-Mizanur-Rahman-Azhari-Song-1.m4a?rlkey=n13y91gx4crkt2kmo7s95fca3");
        ghazalMap.put("duration","Duration: 03:06");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/HrKMg5ExWbc/maxresdefault.jpg");
        ghazalMap.put("title","Allah-r-Voy-Mizanur-Rahman-Azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/89co4azftf001xdz596rj/Allah-r-Voy-Mizanur-Rahman-Azhari-Best-Nasheed-96kbit_AAC.m4a?rlkey=g1r6jro6ocjgs20e7l5lpxukg");
        ghazalMap.put("duration","Duration: 04:08");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
 //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/cpFcPJvBOxg/maxresdefault.jpg");
        ghazalMap.put("title","Mizanur-Rahman-Azhari-English-Islmaic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/85l0avx8foeku4vmjoh14/Mizanur-Rahman-Azhari-English-Islmaic-Song-160kbit_Opus.m4a?rlkey=vwea87wggxihvjn4h6h4jhfag");
        ghazalMap.put("duration","Duration: 04:08");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/FZSDn8qg0K0/maxresdefault.jpg");
        ghazalMap.put("title","আমরা হক্কল সিলোটি। Mizanur Rahman azhari");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/xksn0jszpxans266c7ki9/Mizanur-Rahman-azhari-128kbit_AAC.m4a?rlkey=v10ym32f3uhaq3g0s9za21r6p");
        ghazalMap.put("duration","Duration: 03:14");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

       return currentGhazalList;

    } // Mizanur Rahman Ghazal List End

  //============================<<<<<<<<<=================>>>>>>>>>>>==================================================================

    // Sayed_Ahmad_LoadGhazalList Start
    ArrayList<HashMap<String,String>> Sayed_Ahmad_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
       // ghazalList.clear();

        // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/CVt2IzznouI/maxresdefault.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Kalarab-Gojol-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/q2zmpa7skn1661gn7l6zf/2024-Sayed-Ahmad-Kalarab-Kalarab-Gojol-Islamic-Song-Kolorob-Ghazal-128kbit_AAC-Bangla.m4a?rlkey=mwghjeyw57lrxtijzuyasbi50");
        ghazalMap.put("duration","Duration: 02:34");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end

        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Bi6hPyqEW9Q/maxresdefault.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Ghazal-Jihadi");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/tl2i7jly4hcvm2ao5cilu/Sayed-Ahmad-Kalarab-Kolorob-Ghazal-Kalarab-Ghazal-Jihadi-Song-128kbit_AAC-Bangla.m4a?rlkey=02uxypp6vc819gl45dgb359xx");
        ghazalMap.put("duration","Duration: 03:03");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end

        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/MY3KQG1UzLI/maxresdefault.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Kalarab-Gojol-Bangla");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/y6t3yd3sscuvt7q790iuo/Sayed-Ahmad-Kalarab-Kalarab-Gojol-Bangla-Ghazal-128kbit_AAC.m4a?rlkey=8yieym5dg2ovyk82lw5nu1cm6");
        ghazalMap.put("duration","Duration: 03:07");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end

        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/nHjtxsg16Gk/hq720.jpg?sqp=-oaymwEXCNAFEJQDSFryq4qpAwkIARUAAIhCGAE=&rs=AOn4CLDpwHL6scUS_5pqKfHuymemLCjU3g.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Ghazal-Kolorob");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/u58lz15yniytguusivjiu/Sayed-Ahmad-Kalarab-Ghazal-Kolorob-Gojol-Islamic-Song-Ghazal-Gazal-128kbit_AAC-Bangla.m4a?rlkey=9wvxeqr5yi6olulb21m2gq7ph");
        ghazalMap.put("duration","Duration: 04:06");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end

        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/EUaW3jL1OLM/maxresdefault.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Kolorob-Gojol-Bangla-Ghazal-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/fgcfprwnoyjcczq75ryay/25-Sayed-Ahmad-Kalarab-Kolorob-Gojol-Bangla-Ghazal-Islamic-Gojol-bangla-128kbit_AAC.m4a?rlkey=qxgrus30gdcrsui5whx8atv1h");
        ghazalMap.put("duration","Duration: 03:36");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/gegsZwu1bds/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLD7xeNBkgMVf7uNXmKyMKLJrizQ0A.jpg");
        ghazalMap.put("title","Sayed-Ahmad-Kalarab-Kalarab-Gojol-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/xu6n92s1rsn3eg1xqkgd0/Sayed-Ahmad-Kalarab-Kalarab-Gojol-Islamic-Bangla-Ghazal-128kbit_AAC-Bangla.m4a?rlkey=xs0ozjyddv0of0b4askq0dahz");
        ghazalMap.put("duration","Duration: 02:49");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/jATLk7KU4rM/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLC0uYny6lv362XcWd9d69YVHrXm7A.jpg");
        ghazalMap.put("title","Kalarab-Ghazal-Kolorob-Gojol-Gojol-Ghazal-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/dg3lr4sc2as4p0dmm2jb1/Kalarab-Ghazal-Kolorob-Gojol-Gojol-Ghazal-Islamic-Song-Notun-G-128kbit_AAC.m4a?rlkey=tbn0jfi3qe2jm283yyk5ru9fj");
        ghazalMap.put("duration","Duration: 03:33");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/L0hNTHSRSAo/mqdefault.jpg");
        ghazalMap.put("title","Nobijir-Dushmon-Sayed-Ahmad-Kalarab");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/i2y7tq7gblq5tvaokq4ic/Nobijir-Dushmon-Sayed-Ahmad-Kalarab-128kbit_AAC.m4a?rlkey=x7qg2qnszimsrz0o7vnqxme7o");
        ghazalMap.put("duration","Duration: 03:20");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/VSiIcLF_rTQ/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLDDWMNcyHoILATqxPbm7hO00XGrbQ.jpg");
        ghazalMap.put("title","Facebook-Sayed-Ahmad-Kalarab");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/zw0h0lvwti7exmyr9bzq6/Facebook-Sayed-Ahmad-Kalarab-2020-128kbit_AAC.m4a?rlkey=8ndo3ly6o2qf376n7xivgm16k");
        ghazalMap.put("duration","Duration: 04:20");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/QZNsQjB3HIg/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLAUhm0bTRGsFDVq3N6Co5c40W84uQ.jpg");
        ghazalMap.put("title","Koire-Khalid-Koire-Omor-Sayed-Ahmad-Kalarab");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/ouwwq2qurp5uzyfou5kgg/Koire-Khalid-Koire-Omor-Sayed-Ahmad-Kalarab-96kbit_AAC.m4a?rlkey=xuihlr511s06k2smhmmzcz0y9");
        ghazalMap.put("duration","Duration: 04:06");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

     return currentGhazalList;
    } // Sayed_Ahmad_LoadGhazalList End

//============================<<<<<<<<<=================>>>>>>>>>>>==================================================================

    // Abu_Rayhan_LoadGhazalList Start
    ArrayList<HashMap<String,String>>Abu_Rayhan_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
      //  ghazalList.clear();

        // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/fiftGvN8Z10/maxresdefault.jpg");
        ghazalMap.put("title","Dil-Pe-Kalme-Ki-Abu-Rayhan-Kalarab-Heart-Touching-Hamd-2024");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/2vl57yupogerhqr5sbh46/Dil-Pe-Kalme-Ki-Abu-Rayhan-Kalarab-Heart-Touching-Hamd-2024-128kbit_AAC.m4a?rlkey=dhryn2t7qfubpdyke4ngu4f0k");
        ghazalMap.put("duration","Duration: 03:57");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Sbm8uzwyi40/maxresdefault.jpg");
        ghazalMap.put("title","Ma-Song-Bangla-Islamic-Song-2018-Ma-Gojol-Abu-Rayhan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/zu776ug923fcq1bpuj240/Ma-Song-Bangla-Islamic-Song-2018-Ma-Gojol-Abu-Rayhan-128kbit_AAC.m4a?rlkey=gsdyaks9qeejvrk5p2l3gs2vy");
        ghazalMap.put("duration","Duration: 06:12");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/DEsOyq8ZurE/maxresdefault.jpg");
        ghazalMap.put("title","Naate-Sarkar-Beutiful-Urdu-Naat-Qari-Abu-Rayhan-Ashik-Shakir");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/2ker2vo74uj9bgrc51v3c/Naate-Sarkar-Beutiful-Urdu-Naat-Qari-Abu-Rayhan-Ashik-Shakir-128kbit_AAC.m4a?rlkey=8nhdncryudd4o1s7cl1zim4zx");
        ghazalMap.put("duration","Duration: 05:15");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/BB_oYl-mPSU/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLBzwoG1er3BoBYYG3m8J8CF13d_uQ.jpg");
        ghazalMap.put("title","New-Islamic-Song-Mashup-2021-Abu-Rayhan-Husain-Adnan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/f9fxqbpyirtdf1ijaannm/New-Islamic-Song-Mashup-2021-Abu-Rayhan-Husain-Adnan-152kbit_Opus.m4a?rlkey=gdt23hxkjjtytdnm9in1vmfo5");
        ghazalMap.put("duration","Duration: 05:34");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/R5zn-647G0I/hq720.jpg?sqp=-oaymwEXCK4FEIIDSFryq4qpAwkIARUAAIhCGAE=&rs=AOn4CLCeYWK2Rd3-8JEe9_j8DZJTMhkIuA.jpg");
        ghazalMap.put("title","Abu-Rayhan-Ghazal-2022-Kalarab-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/6njgilh0aoxh2u1pztal3/Abu-Rayhan-Ghazal-2022-Kalarab-Islamic-Song-2022-Tune-of-Muslim-96kbit_AAC.m4a?rlkey=8k019hp87xq4gvmtbw8k1hi7j");
        ghazalMap.put("duration","Duration: 02:57");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Fx3zA38Wteo/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLB_tTLHFmj_YgjfpkAX5grDrFqKfA.jpg");
        ghazalMap.put("title","2023-New-Islamic-song-Trivuboner");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/y6u01kb9v87zl1wocihae/2023-New-Islamic-song-Trivuboner-4K-152kbit_Opus.m4a?rlkey=847afmuj9bl7rqllb77vwel2z");
        ghazalMap.put("duration","Duration: 03:42");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/saWAwBw-NqQ/maxresdefault.jpg");
        ghazalMap.put("title","SAFAR-Abu-Rayhan-Kalarab-4K-Video");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/1ax596zqox4s9gep3d2qf/SAFAR-Abu-Rayhan-Kalarab-4K-Video-128kbit_AAC.m4a?rlkey=nmh11tgo7e5d7of8ke9jk32mt");
        ghazalMap.put("duration","Duration: 04:29");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/nvY4v8m4gGI/maxresdefault.jpg");
        ghazalMap.put("title","Jodi-Naat-Likhte-Likhte-Qari-Abu-Rayhan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/9dwpny0f3l3a6x2pzlclv/Jodi-Naat-Likhte-Likhte-Qari-Abu-Rayhan-New-Song-128kbit_AAC.m4a?rlkey=1thunjyynhjfflzjovntmfqxl");
        ghazalMap.put("duration","Duration: 04:45");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/pd0nogrj-38/maxresdefault.jpg");
        ghazalMap.put("title","Eto-Bhalobaso-Keno-Malik-Qari-Abu-Rayhan-Bangla-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/iyentkui928i1p89preq6/Eto-Bhalobaso-Keno-Malik-Qari-Abu-Rayhan-Bangla-Islamic-Song-2022-128kbit_AAC.m4a?rlkey=vwhtj6g01304g57p9n8lew4ox");
        ghazalMap.put("duration","Duration: 04:53");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/KBo8UD-XK4Q/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLADr14cvKpFYPgK3SjPTbX6ftvafQ.jpg");
        ghazalMap.put("title","Biday-Bela-Qari-Abu-Rayhan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/cf9dqt7msrxlg24c2m6sw/Biday-Bela-Qari-Abu-Rayhan-152kbit_Opus.m4a?rlkey=2t68xwekunzglzv5h2ke3ooba");
        ghazalMap.put("duration","Duration: 05:33");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

       return currentGhazalList;
    } // Abu_Rayhan_LoadGhazalList End

//============================<<<<<<<<<=================>>>>>>>>>>>==================================================================

    // Naimul_Haque_Shihoron_LoadGhazalList Start
    ArrayList<HashMap<String,String>> Naimul_Haque_Shihoron_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
       // ghazalList.clear();

        // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/l59tSyHK4mE/maxresdefault.jpg");
        ghazalMap.put("title","Shundor-Duniya-Shihoron-Officia");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/mza1w6zf8r5k6bm25nrjw/Shundor-Duniya-Shihoron-Official-Video-152kbit_Opus.m4a?rlkey=olp5qoin9y0g3m9di2hamlqiu");
        ghazalMap.put("duration","Duration: 04:12");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/YJmuBxSGDKA/hqdefault.jpg?v=637095b8.jpg");
        ghazalMap.put("title","Tu-Amire-Haram-Naimul-Haque-Shihoron");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/t0nk487p5xik0n2d2b537/Tu-Amire-Haram-Naimul-Haque-Shihoron-160kbit_Opus.m4a?rlkey=ga4l0j0fdqbj87hah9piesmqi");
        ghazalMap.put("duration","Duration: 03:45");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/lFnDahnZ50c/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLAQhDfboqqN5ybDI-QwhbDxgZx9-w.jpg");
        ghazalMap.put("title","চমৎকার নাতে রাসূল সঃ¦ ফুল এসেছে সোনার মদীনায়");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/89ik803i2vfamzdu3lzlk/Official-Video-Naimul-Haque-New-Gojol-Shihoron-128kbit_AAC.m4a?rlkey=8bvjgm1i6d6qfaryn3az5g309");
        ghazalMap.put("duration","Duration: 03:15");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/78MGpioboJ4/maxresdefault.jpg");
        ghazalMap.put("title","নবী প্রেমের কান্নামাখা গজল ¦ মন যে আমার টেকে নারে");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/3bf5prxsuu0w82rtslhyz/Naimul-Haque-Shihoron-New-Gojol-2024-152kbit_Opus.m4a?rlkey=62rcnjtjsjn22b4opgiqqpvh8");
        ghazalMap.put("duration","Duration: 05:30");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/hAqiEzNTq2w/maxresdefault.jpg");
        ghazalMap.put("title","না'স্তিকদের বিরুদ্ধে দাত ভা'ঙ্গা জবাব ¦¦ আমি মোহাম্মদের লোক");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/0nksfi0rp89vpei5k9j7f/Shihoron-Official-Video-128kbit_AAC.m4a?rlkey=5oq3enc4mmaj7ews273bsc7y3");
        ghazalMap.put("duration","Duration: 01:58");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/a93w2qtf9A4/sddefault.jpg");
        ghazalMap.put("title","পর্দা নিয়ে সেরা গজল ¦¦ পর্দা মোদের ঈমান");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/p8xxuf4kk68q8njvtc68x/Naimul-Haque-Official-Video-128kbit_AAC.m4a?rlkey=nvevgu93za7yi6ab4ou6i38fr");
        ghazalMap.put("duration","Duration: 03:18");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Zzp4Rd3bRuA/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLDOpZdrZmXwXj8WUZkN5MZ-KLmTlA.jpg");
        ghazalMap.put("title","মন মাতানো গজল ¦ তুমি তো জানো না মন");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/vhvd0jfj6nnfwkk7exgxr/Naimul-Haque-Shihoron-Official-Video-96kbit_AAC.m4a?rlkey=9ywd32r57fexxyl92spp5lom2");
        ghazalMap.put("duration","Duration: 03:24");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/s7ZcpsJ4HLM/maxresdefault.jpg");
        ghazalMap.put("title","মায়ের গর্ভে থাকা সন্তানের ভাষা ¦ আঁধারে বসোবাস");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/q9k8y29k95oajfega0v9y/Naimul-Haque-Emotional-Gojol-128kbit_AAC.m4a?rlkey=xbxuch9wjxak5j8vw0j5tj6si");
        ghazalMap.put("duration","Duration: 03:20");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSJQigTcHMnai07E56TTfUhStI9yO5es97IZA&s.jpg");
        ghazalMap.put("title","রবিউল আওয়ালের সেরা আয়োজন ¦ ও মাদীনাওয়ালা");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/46dx0fg2hwvyqfjlb794u/Naimul-Haque-Official-Video-128kbit_AAC.m4a?rlkey=2oe0rz8962mef5lpmcjtpc0tw");
        ghazalMap.put("duration","Duration: 02:31");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/G5HsXDeVbwA/maxresdefault.jpg");
        ghazalMap.put("title","শুরু হয়েছে হাজীদের সফর ¦ মাদীনার মায়া");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/8lesy01lyj3cgshdmqj6j/Madinar-Maya-Naimul-Haque-Official-video-128kbit_AAC.m4a?rlkey=fzvivlev8k9chra9ibr4mxbzh");
        ghazalMap.put("duration","Duration: 03:54");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

          return currentGhazalList;
    } // Naimul_Haque_Shihoron_LoadGhazalList End

//============================<<<<<<<<<=================>>>>>>>>>>>==================================================================

    // Muhib_Khan_LoadGhazalList Start
    ArrayList<HashMap<String,String>> Muhib_Khan_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
       // ghazalList.clear();

        // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/sQfe0IHD_ck/maxresdefault.jpg");
        ghazalMap.put("title","Abar-juddho-hobe-by-Muhib-khan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/wdrmpa86bhtgek9k76ocp/Best-song-Abar-juddho-hobe-by-Muhib-khan-128kbit_AAC.m4a?rlkey=lc8ofwx0gg1f4cnl2lykqhcda");
        ghazalMap.put("duration","Duration: 04:47");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/lL-6_bovY9U/maxresdefault.jpg");
        ghazalMap.put("title","Islam-Chilo-Ase-Thakbe-Islamic-Ghazal");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/qsrkhffl8jhpmz8vpdc60/Muhib-Khan-Gojol-Islam-Chilo-Ase-Thakbe-Islamic-Song-Bangla-ghazal-128kbit_AAC.m4a?rlkey=ws87boh28wlndog91anvj43ge");
        ghazalMap.put("duration","Duration: 03:34");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Avf3QwAkztM/maxresdefault.jpg");
        ghazalMap.put("title","Nastik-I-by-Muhib-Khan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/tt2r098d30ijci4upqdkj/Nastik-I-by-Muhib-Khan-128kbit_AAC.m4a?rlkey=zekcyk59minpr607sqd8m0s4r");
        ghazalMap.put("duration","Duration: 04:42");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/hHPByNWakyo/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLD7zzrhWtP6fAUh4_MFp6N5zYpfJw.jpg");
        ghazalMap.put("title","Inchi-Inchi-Mati-Muhib-Khan-Desher-Gaan-Remake-2022");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/4vyrbwu3abf7eh5k0lj2d/Inchi-Inchi-Mati-Muhib-Khan-Desher-Gaan-Remake-2022-128kbit_AAC.m4a?rlkey=tpa14nere1pmq28y80r4bb3ku");
        ghazalMap.put("duration","Duration: 04:18");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/Z3sE94zw_j0/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLAVI7t8xu3QOsJ2sBFqaiBxyEw2_w.jpg");
        ghazalMap.put("title","Islami-Biplob-Muhib-Khan-New-Ghazal-2022");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/geu1z5pct6qxmbrkegf80/Islami-Biplob-Muhib-Khan-New-Song-2022-128kbit_AAC.m4a?rlkey=pdb3dg8fdi6wado2akbg7h4rr");
        ghazalMap.put("duration","Duration: 05:38");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/sQxVN0gY_VU/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLAG6nBkNvqj18k4qBPWWJEv4MVELA.jpg");
        ghazalMap.put("title","Uthbe-Notun-Jhor-Muhibe-Khan-Holy-Media");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/rpd8587j3j5syzpf95nod/Uthbe-Notun-Jhor-Muhibe-Khan-Holy-Media-128kbit_AAC.m4a?rlkey=3gr8bukhgcucg3scw1xzvjyn1");
        ghazalMap.put("duration","Duration: 03:00");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/WZ_Epffakx8/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLDgDO0XgWVQ-Xm2rmLLzu-Kd5b6-A.jpg");
        ghazalMap.put("title","Ek-Hou-Muhib-Khan-2020");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/bzt5w31cascjuyh59rbpe/Ek-Hou-Muhib-Khan-2020-Holy-Media-152kbit_Opus.m4a?rlkey=2qo37ih9e7de5rrja59u4gyfb");
        ghazalMap.put("duration","Duration: 04:00");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/bF4rCcYfZxk/maxresdefault.jpg");
        ghazalMap.put("title","Eta-Bangladesh-Muhib-Khan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/98j1lz30wfu0finx6rl3i/Eta-Bangladesh-Muhib-Khan-Holy-FM-128kbit_AAC.m4a?rlkey=mq443iey1wmqp5pxnpwm59zp0");
        ghazalMap.put("duration","Duration: 07:44");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/YpX5CIrShOE/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLDiQ8tN6DowLF2PYcNtVW0_yAIKFg.jpg");
        ghazalMap.put("title","Keno-3-Muhib-Khan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/hyl950mca85znoa4z1xb0/Keno-3-Muhib-Khan-New-Bangla-Song-2023-128kbit_AAC.m4a?rlkey=223xnzudeok58jw3nid3mgg6v");
        ghazalMap.put("duration","Duration: 05:40");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/FDD10YMvufg/hq720.jpg?sqp=-oaymwEhCK4FEIIDSFryq4qpAxMIARUAAAAAGAElAADIQj0AgKJD&rs=AOn4CLBXh-T4OPbp92R71Vd4z88WujkBJg.jpg");
        ghazalMap.put("title","Oikker-Kotha-Muhib-Khan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/6nq0j4qinnql7v6512yex/Oikker-Kotha-Muhib-Khan-new-song-2025-128kbit_AAC.m4a?rlkey=uinw0kef5wkf670rark5wbruy");
        ghazalMap.put("duration","Duration: 03:11");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

       return currentGhazalList;
    } // Muhib_Khan_LoadGhazalList End

    //============================<<<<<<<<<=================>>>>>>>>>>>==================================================================

    // Noman_Raiyan_LoadGhazalList Start
    ArrayList<HashMap<String,String>> Noman_Raiyan_LoadGhazalList(){

        ArrayList<HashMap<String,String>> currentGhazalList = new ArrayList<>();

        //✅ghazalList old data all clear
       // ghazalList.clear();

        // 1st ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/TqYyetCGfrk/maxresdefault.jpg");
        ghazalMap.put("title","Ya-Ilahi-Islamic-Ghazal-Noman-Raiyan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/g042lscmlp324iwfikbea/Ya-Ilahi-128kbit_AAC.m4a?rlkey=1bhr34adv43nakary682t5fph");
        ghazalMap.put("duration","Duration: 03:39");
        currentGhazalList.add(ghazalMap);
        // 1st ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 2nd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/uNsWbQxLfAk/maxresdefault.jpg");
        ghazalMap.put("title","Dosta-ki-Amar-Hamza-X-Sadik-X-Noman-Quota-Gojol");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/p08y7gy4tx7u88xxhca7e/Dosta-ki-Amar-Hamza-X-Sadik-X-Noman-Quota-Gojol-128kbit_AAC.m4a?rlkey=a30vz8ymtloiec0l6slur6gdy");
        ghazalMap.put("duration","Duration: 02:14");
        currentGhazalList.add(ghazalMap);
        // 2nd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 3rd ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/xeo9njDO9iI/maxresdefault.jpg");
        ghazalMap.put("title","Josna-Rater-Chad-Islamic-Bangla-Gojol-Bangla-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/cdr36cla8que9jh1ji183/2025-Josna-Rater-Chad-Islamic-Bangla-Gojol-Bangla-Islamic-Song-Tune-Hut-128kbit_AAC.m4a?rlkey=6kft26u8jr4uq932d2s4689s7");
        ghazalMap.put("duration","Duration: 02:49");
        currentGhazalList.add(ghazalMap);
        // 3rd ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 4th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/xx5n87xcxQ4/maxresdefault.jpg");
        ghazalMap.put("title","2025-Allah-Mohan-gojol-Bangla-Islamic-Song-Gojol");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/tjn75t3xstsm3rqpu8wg9/2025-Allah-Mohan-gojol-Bangla-Islamic-Song-Gojol-Tune-hut-128kbit_AAC.m4a?rlkey=hjk83bc2i8ww1pm3ls99i9xz6");
        ghazalMap.put("duration","Duration: 03:24");
        currentGhazalList.add(ghazalMap);
        // 4th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 5th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/VsosVYNR6Bs/mqdefault.jpg");
        ghazalMap.put("title","2025-Vasailam-Noyon-Tori-Bangla-Islamic-Song-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/e7fl7vxggotxlk70jqa2c/2025-Vasailam-Noyon-Tori-Bangla-Islamic-Song-Islamic-song-Notun-Gojol-2025-128kbit_AAC.m4a?rlkey=gkis431e86md4v5jw3uxcnmba");
        ghazalMap.put("duration","Duration: 03:01");
        currentGhazalList.add(ghazalMap);
        // 5th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>=====================================
        // 6th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/7LD6RlJXGVQ/sddefault.jpg");
        ghazalMap.put("title","Namaji-Noman-Raiyan-Tune-Hut");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/b2kgvnens4lrjlejf7x8q/Namaji-Noman-Raiyan-Tune-Hut-Iqra-Shilpigosthi-128kbit_AAC.m4a?rlkey=vj5t0oguaz7ejlv1hceeu5ok3");
        ghazalMap.put("duration","Duration: 03:15");
        currentGhazalList.add(ghazalMap);
        // 6th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 7th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/WnuWwclcjzA/mqdefault.jpg");
        ghazalMap.put("title","Mon-Majhi-khobordar-song-Noman-Raiyan-Bangla-Gojol-Islamic");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/k1wy3hi7r237fg5x625d0/Mon-Majhi-khobordar-song-Noman-Raiyan-Bangla-Gojol-Islamic-song-Tune-hut-152kbit_Opus.m4a?rlkey=pji49wintcnc09n0c7qgh7fbx");
        ghazalMap.put("duration","Duration: 03:27");
        currentGhazalList.add(ghazalMap);
        // 7th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 8th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/5jYYOpOWyo4/maxresdefault.jpg");
        ghazalMap.put("title","Mayer-Achol-Noman-Raiyan-Iqra-Shilpigoshthi");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/vuc2mklggp1hit55k1fnv/Mayer-Achol-Noman-Raiyan-Iqra-Shilpigoshthi-Tune-Hut-128kbit_AAC.m4a?rlkey=sufdsdsl6cdfplb2rtpyns21a");
        ghazalMap.put("duration","Duration: 03:00");
        currentGhazalList.add(ghazalMap);
        // 8th ghazal end
        //=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 9th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSfcXEEJUJTZGHcgxgcSF2uDdALnb38JEO8tA&s.jpg");
        ghazalMap.put("title","Sei-Tumi-Aj-Ei-Duniyay-Nai-Noman-Raiyan-Gojol");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/9g3ryb9pogwiu48wf0lp6/Sei-Tumi-Aj-Ei-Duniyay-Nai-Noman-Raiyan-Gojol-128kbit_AAC.m4a?rlkey=gu4ryf7nzxwap9qypgphbr2im");
        ghazalMap.put("duration","Duration: 02:46");
        currentGhazalList.add(ghazalMap);
        // 9th ghazal end
//=========================<<<<<<<<<<<<<==============>>>>>>>>>>>>>>>>>>>>>=====================================
        // 10th ghazal Start
        ghazalMap = new HashMap<>();
        ghazalMap.put("ghazal_image","https://i.ytimg.com/vi/poEK6TxfJJA/maxresdefault.jpg");
        ghazalMap.put("title","Kobor-Holo-Khub-Andhokar-By-Noman-Raiyan");
        ghazalMap.put("ghazal_link","https://dl.dropbox.com/scl/fi/vhvjxz0xyxqzhk8ghidyz/Kobor-Holo-Khub-Andhokar-By-Noman-Raiyan-Iqra-Shilpigosthi-128kbit_AAC.m4a?rlkey=wze2spka1poaskgwlb1w14ywo");
        ghazalMap.put("duration","Duration: 04:21");
        currentGhazalList.add(ghazalMap);
        // 10th ghazal end

      return currentGhazalList;
    } // Noman_Raiyan_LoadGhazalList End

//====================================================================================================================================================
    //============================<<<<<<<<<=================>>>>>>>>>>>==================================================================
//====================================================================================================================================================
    //============================<<<<<<<<<=================>>>>>>>>>>>==================================================================
 //====================================================================================================================================================
   //============================<<<<<<<<<=================>>>>>>>>>>>==================================================================









} // MainActivity class end ________________________________________________________________________________
