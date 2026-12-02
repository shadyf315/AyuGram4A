package com.quantumgram.prank;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        );
        setContentView(new PrankView());
    }

    private class PrankView extends View {
        private final Paint p = new Paint(3);
        PrankView() { super(MainActivity.this); setLayerType(View.LAYER_TYPE_SOFTWARE, null); }

        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();
            c.drawColor(0xFFFFD84D);

            p.setColor(0xFF171717); p.setTypeface(Typeface.create("sans-serif-black", Typeface.BOLD));
            p.setTextAlign(Paint.Align.CENTER); p.setTextSize(w*0.105f);
            c.drawText("АХАХАХА", w/2, h*0.16f, p);
            p.setTextSize(w*0.072f); c.drawText("ПОПАЛСЯ, ЛОХ!", w/2, h*0.23f, p);

            // Silly cartoon face
            float cx=w/2, cy=h*0.48f, r=Math.min(w,h)*0.205f;
            p.setColor(0xFFFFF2D0); c.drawCircle(cx,cy,r,p);
            p.setColor(0xFF171717); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(r*0.045f);
            c.drawCircle(cx,cy,r,p); p.setStyle(Paint.Style.FILL);
            p.setColor(0xFF171717); c.drawCircle(cx-r*0.34f,cy-r*0.12f,r*0.075f,p); c.drawCircle(cx+r*0.34f,cy-r*0.12f,r*0.075f,p);
            p.setColor(0xFFE94B5B); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(r*0.09f);
            c.drawArc(cx-r*0.42f,cy-r*0.02f,cx+r*0.42f,cy+r*0.62f,15,150,false,p); p.setStyle(Paint.Style.FILL);
            p.setColor(0xFF171717); p.setTextSize(w*0.055f); p.setTypeface(Typeface.DEFAULT_BOLD);
            c.drawText("Это просто шутка 😭",cx,h*0.72f,p);

            float bw=w*0.72f, bh=h*0.085f, left=(w-bw)/2, top=h*0.80f;
            p.setColor(0xFF171717); c.drawRoundRect(left,top,left+bw,top+bh,bh/2,bh/2,p);
            p.setColor(0xFFFFFFFF); p.setTextSize(w*0.052f); c.drawText("Я ПОНЯЛ 😭",w/2,top+bh*0.64f,p);
            p.setTextSize(w*0.033f); p.setColor(0xFF5C4A18); c.drawText("Никаких скрытых действий. Просто прикол.",w/2,h*0.94f,p);
        }

        @Override public boolean onTouchEvent(android.view.MotionEvent e) {
            if(e.getAction()==android.view.MotionEvent.ACTION_UP) {
                float y=e.getY();
                if(y>getHeight()*0.78f && y<getHeight()*0.91f) {
                    Toast.makeText(MainActivity.this,"Ладно, прощаю 😂",Toast.LENGTH_SHORT).show();
                    finish();
                    return true;
                }
            }
            return true;
        }
    }
}
