package com.example.ex5_073;

import android.graphics.drawable.AnimationDrawable;

import android.media.MediaPlayer;

import android.os.Bundle;

import android.view.View;

import android.widget.Button;

import android.widget.ImageView;


import androidx.activity.EdgeToEdge;

import androidx.appcompat.app.AppCompatActivity;

import androidx.core.graphics.Insets;

import androidx.core.view.ViewCompat;

import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {


    Button b;

    ImageView im;

    MediaPlayer m;

    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {

            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            b=(Button)findViewById(R.id.button);

            im=(ImageView)findViewById(R.id.imageView);

            m=MediaPlayer.create(MainActivity.this,R.raw.leo);

            b.setOnClickListener(new View.OnClickListener() {

                @Override

                public void onClick(View view) {

                    new Thread(new Runnable() {

                        @Override

                        public void run() {

                            im.post(new Runnable() {

                                @Override

                                public void run() {

                                    AnimationDrawable a = new AnimationDrawable();

                                    a.addFrame(getResources().getDrawable(R.drawable.f1),1500);

                                    a.addFrame(getResources().getDrawable(R.drawable.f2),1500);

                                    a.addFrame(getResources().getDrawable(R.drawable.f3),1500);


                                    a.setOneShot(false);

                                    im.setBackgroundDrawable(a);

                                    a.start();

                                }

                            });

                        }

                    }).start();

                    new Thread(new Runnable() {

                        @Override

                        public void run() {

                            im.post(new Runnable() {

                                @Override

                                public void run() {

                                    m.start();

                                }

                            });


                        }

                    }).start();

                }

            });

            return insets;

        });

    }

}