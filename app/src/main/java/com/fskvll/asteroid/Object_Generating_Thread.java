package com.fskvll.asteroid;

import android.content.Context;

import java.util.concurrent.CopyOnWriteArrayList;

public class Object_Generating_Thread extends Thread{
    CopyOnWriteArrayList<Astroid> astroids;
    CopyOnWriteArrayList<Bullet> bullets;
    Context context;
    int Screen_width ,Screen_height;
    int bullet_posx,bullet_posy;
    boolean create_astroid,create_bullet=false;

    public  Object_Generating_Thread(Context context, CopyOnWriteArrayList<Astroid> astroids,CopyOnWriteArrayList<Bullet> bullets, int Screen_width , int Screen_height){
        this.astroids= astroids;
        this.bullets=bullets;
        this.context=context;
        this.Screen_height=Screen_height;
        this.Screen_width=Screen_width;
    }

    public void trigger_astroid(){
        create_astroid=true;
    }

    public void trigger_bullet(int bullet_posx,int bullet_posy){
        this.bullet_posx=bullet_posx;
        this.bullet_posy=bullet_posy;
        create_bullet=true;
    }

    public void run(){
        while (true){
            if(create_astroid){
                astroids.add(new Astroid(context,Screen_width,Screen_height));
            create_astroid=false;}
            if(create_bullet){
                bullets.add(new Bullet(context,Screen_width,Screen_height,bullet_posx,bullet_posy));
                create_bullet=false;
            }
        }
    }
}
