package com.fskvll.asteroid;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.util.Random;

public class Astroid {

    Context context ;
    Bitmap astroid;
    int x,y,velocity,screen_width,screen_height;
    boolean destroied =false;
    Random random;

    public Astroid (Context context,int Screen_width ,int Screen_height){
        this.context=context;
        this.screen_width=Screen_width;
        this.screen_height=Screen_height;
        astroid = BitmapFactory.decodeResource(context.getResources(),R.drawable.astroid);
        astroid = Bitmap.createScaledBitmap(astroid, Screen_width/15,2*Screen_width/15,true);
        random =new Random();
        Restart();}

    public Bitmap Get_astroidpic(){
        return astroid;
    }
    public int Astroid_width(){return astroid.getWidth();}
    public int Astroid_height(){return astroid.getHeight();}
    public int Astroid_posx(){return x;}
    public int Astroid_posy(){return y;}

    public void Move(){y+=velocity;}

    private void Restart(){
        x= random.nextInt(this.screen_width-this.Astroid_width());
        velocity=screen_height/200+random.nextInt(screen_height/200);;
        y= (int) (-1*Astroid_height());
    }

    public boolean Check_destroy(int bullet_posx,int bullet_posy,int bullet_hegiht,int bullet_width){
        boolean x_intersected=false;
        boolean y_intersected=false;

        if((x<=bullet_posx && x+this.Astroid_width()>bullet_posx) ||
                (x>=bullet_posx && x<=bullet_posx+bullet_width)){
            x_intersected=true;}

        if((y<=bullet_posy && y+this.Astroid_height()>bullet_posy) ||
                (y>=bullet_posy && y<=bullet_posy+bullet_hegiht)){
            y_intersected=true;}

        if(x_intersected && y_intersected){
            return true;}

        else{return false;}
    }
}
