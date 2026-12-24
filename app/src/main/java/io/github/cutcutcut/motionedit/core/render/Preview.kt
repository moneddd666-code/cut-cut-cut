package io.github.cutcutcut.motionedit.core.render

import android.content.Context
import android.graphics.*
import android.media.MediaMetadataRetriever
import android.view.View
import io.github.cutcutcut.motionedit.core.keys.Curves
import io.github.cutcutcut.motionedit.core.model.*
import java.io.File
import kotlin.math.*

object Shapes {
    val names=listOf("rectangle","roundedRect","circle","ellipse","triangle","polygon","star","heart","line","arrow","ring")
    fun path(name:String):Path=Path().apply {
        val r=RectF(-100f,-100f,100f,100f)
        when(name) {
            "rectangle" -> addRect(r,Path.Direction.CW)
            "roundedRect" -> addRoundRect(r,25f,25f,Path.Direction.CW)
            "circle" -> addCircle(0f,0f,100f,Path.Direction.CW)
            "ellipse" -> addOval(RectF(-100f,-65f,100f,65f),Path.Direction.CW)
            "triangle","polygon","star" -> { val count=when(name){"triangle"->3;"polygon"->6;else->10}; for(i in 0 until count){val a=2*PI*i/count-PI/2; val d=if(name=="star" && i%2==1)45 else 100; val x=(cos(a)*d).toFloat();val y=(sin(a)*d).toFloat();if(i==0)moveTo(x,y)else lineTo(x,y)};close() }
            "heart" -> {moveTo(0f,95f);cubicTo(-190f,-35f,-75f,-150f,0f,-65f);cubicTo(75f,-150f,190f,-35f,0f,95f);close()}
            "line" -> addRect(RectF(-100f,-5f,100f,5f),Path.Direction.CW)
            "arrow" -> {moveTo(-100f,-25f);lineTo(25f,-25f);lineTo(25f,-65f);lineTo(100f,0f);lineTo(25f,65f);lineTo(25f,25f);lineTo(-100f,25f);close()}
            "ring" -> {fillType=Path.FillType.EVEN_ODD;addCircle(0f,0f,100f,Path.Direction.CW);addCircle(0f,0f,70f,Path.Direction.CW)}
        }
    }
}
class Preview(context:Context):View(context) {
    var project:Project?=null; var directory:File?=null; var time:Long=0; var selected:String?=null
    private val paint=Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
    private val images=object:android.util.LruCache<String,Bitmap>(24*1024*1024){override fun sizeOf(key:String,value:Bitmap)=value.byteCount}
    private val fonts=mutableMapOf<String,Typeface>()
    private var videoPath=""; private var videoTime=-1L; private var videoFrame:Bitmap?=null
    private fun image(f:File):Bitmap? { images.get(f.path)?.let{return it}; val b=BitmapFactory.Options().apply{inJustDecodeBounds=true};BitmapFactory.decodeFile(f.path,b);var sample=1;while(max(b.outWidth,b.outHeight)/sample>2048)sample*=2;return BitmapFactory.decodeFile(f.path,BitmapFactory.Options().apply{inSampleSize=sample})?.also{images.put(f.path,it)} }
    private fun video(f:File,t:Long):Bitmap? { val q=t/200*200; if(videoPath==f.path && videoTime==q)return videoFrame; val r=MediaMetadataRetriever();return try{r.setDataSource(f.path); val frame=r.getScaledFrameAtTime(q*1000,MediaMetadataRetriever.OPTION_CLOSEST_SYNC,540,960);videoPath=f.path;videoTime=q;videoFrame=frame;frame}catch(e:Exception){null}finally{r.release()} }
    override fun onDraw(canvas:Canvas){super.onDraw(canvas);canvas.drawColor(0xff202027.toInt());val p=project?:return;val dir=directory?:return;val s=min(width.toFloat()/p.width,height.toFloat()/p.height);if(s<=0)return;val dx=(width-p.width*s)/2;val dy=(height-p.height*s)/2;canvas.save();canvas.translate(dx,dy);canvas.scale(s,s);canvas.clipRect(0f,0f,p.width.toFloat(),p.height.toFloat());canvas.drawColor(Color.BLACK)
        for(l in p.layers){if(!l.visible || time<l.startMs || time>=l.endMs || l.type=="audio")continue;canvas.save();val x=Curves.value(l,"x",time,l.x);val y=Curves.value(l,"y",time,l.y);val scale=Curves.value(l,"scale",time,l.scale).coerceIn(.01f,20f);canvas.translate(x*p.width,y*p.height);canvas.rotate(Curves.value(l,"rotation",time,l.rotation));canvas.scale(scale,scale);paint.color=l.color;paint.alpha=(Curves.value(l,"opacity",time,l.opacity).coerceIn(0f,1f)*255).toInt();paint.style=Paint.Style.FILL
            var bounds=RectF(-100f,-100f,100f,100f)
            when(l.type){"shape"->canvas.drawPath(Shapes.path(l.shape),paint);"text"->{paint.typeface=if(l.font.isBlank())Typeface.DEFAULT else fonts.getOrPut(l.font){runCatching{Typeface.createFromFile(File(dir,l.font))}.getOrDefault(Typeface.DEFAULT)};paint.textSize=l.fontSize;paint.textAlign=Paint.Align.CENTER;canvas.drawText(l.text,0f,-(paint.ascent()+paint.descent())/2,paint);bounds=RectF(-paint.measureText(l.text)/2,-l.fontSize/2,paint.measureText(l.text)/2,l.fontSize/2)};"image","video"->{val f=File(dir,l.asset);val b=runCatching{if(l.type=="image")image(f)else video(f,time-l.startMs+l.offsetMs)}.getOrNull();if(b!=null){val k=min(p.width.toFloat()/b.width,p.height.toFloat()/b.height);bounds=RectF(-b.width*k/2,-b.height*k/2,b.width*k/2,b.height*k/2);canvas.drawBitmap(b,null,bounds,paint)}}}
            if(selected==l.id){paint.color=0xffb4a7ff.toInt();paint.style=Paint.Style.STROKE;paint.strokeWidth=3/s/scale;canvas.drawRect(bounds,paint);paint.style=Paint.Style.FILL};canvas.restore()
        };canvas.restore()
    }
}
